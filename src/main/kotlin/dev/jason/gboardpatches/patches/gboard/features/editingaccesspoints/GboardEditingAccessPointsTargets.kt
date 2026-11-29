package dev.jason.gboardpatches.patches.gboard.features.editingaccesspoints

import app.morphe.patcher.patch.BytecodePatchContext
import com.android.tools.smali.dexlib2.AccessFlags
import dev.jason.gboardpatches.patches.gboard.shared.GboardFieldTarget
import dev.jason.gboardpatches.patches.gboard.shared.GboardMethodTarget
import dev.jason.gboardpatches.patches.gboard.shared.mutableClass

/** Reviewed target shape. No editor policy belongs in this version adapter. */
internal object GboardEditingAccessPointsTargets {
    // 18.6.3's IME was Lpbk;, which on 18.8.1 is an unrelated class: the service is Lafae;. It is the
    // only InputMethodService subclass carrying both input callbacks, which is how the field
    // adaptation patch finds it too.
    private const val OWNER = "Lafae;"

    private const val INPUT_METHOD_SERVICE = "Landroid/inputmethodservice/InputMethodService;"
    private const val OBJECT = "Ljava/lang/Object;"
    val startView = lifecycle("onStartInputView", "Landroid/view/inputmethod/EditorInfo;", "Z")
    val resetMethods = listOf(
        startView,
        lifecycle("onStartInput", "Landroid/view/inputmethod/EditorInfo;", "Z"),
        lifecycle("onFinishInputView", "Z"),
        lifecycle("onFinishInput"),
        lifecycle("onWindowHidden"),
        lifecycle("onDestroy"),
    )
    private fun lifecycle(name: String, vararg parameters: String) =
        GboardMethodTarget(OWNER, name, parameters.toList(), "V")

    /*
     * The access point descriptor pair, matched by shape against the 18.6.3 build.
     *
     * 18.6.3 had Lmmm; (the built descriptor, holding the View the point belongs to) and Lmmh;
     * (its builder). On 18.8.1 that pair is Laadr; and Laadm;.
     *
     * Lmmm;->c()Lmmh; was the static factory with three registers, and Laadr;->m()Laadm; is the
     * only static factory left, with the same three. Its callers are the access point
     * construction sites - Laakd;->d, Laakk;-><init>, Laawt;->b, Labcz;->a - and every one of
     * them calls Laadm;->q(Ljava/lang/String;)V next to set the label, so m() is the factory the
     * keyboard path takes. Of the two instance factories, n() has four registers where 18.6.3's
     * second factory d() had four, so n() is d(); l() with no registers is new in 18.8.1.
     *
     * The builder also stopped being one concrete class: Laadm; is abstract (flags 0x401) and
     * Laaej; is its only subclass, holding the two members 18.6.3 had inline - the label setter
     * q(String) and the build a()Laadr;. v(Runnable), the only Runnable setter, kept its body in
     * the base. The 18.6.3 i(I) setter is deliberately absent: the 18.8.1 builder has six (I)V
     * setters and nothing injects into any of them, so picking one would be a guess.
     */
    private const val DESCRIPTOR = "Laadr;"
    private const val BUILDER = "Laadm;"
    private const val BUILDER_IMPL = "Laaej;"

    private val descriptorMethods = listOf(
        GboardMethodTarget(DESCRIPTOR, "m", emptyList(), BUILDER) to true,
        GboardMethodTarget(BUILDER_IMPL, "q", listOf("Ljava/lang/String;"), "V") to false,
        GboardMethodTarget(BUILDER, "v", listOf("Ljava/lang/Runnable;"), "V") to false,
        GboardMethodTarget(BUILDER_IMPL, "a", emptyList(), DESCRIPTOR) to false,
        GboardMethodTarget("Laajh;", "g", listOf(DESCRIPTOR, "Z"), "V") to false,
    )

    fun validate(context: BytecodePatchContext) {
        var owner: String? = OWNER
        val seen = mutableSetOf<String>()
        // Stop at Object as well as at the service: an owner that is not the IME any more leaves the
        // dex above Object, and asking the patcher for it reports "Could not find class:
        // Ljava/lang/Object;" instead of what is actually wrong.
        while (owner != null && owner != INPUT_METHOD_SERVICE && owner != OBJECT && seen.add(owner)) {
            owner = context.mutableClass(owner).superclass
        }
        check(owner == INPUT_METHOD_SERVICE) {
            "Editing buttons lifecycle owner $OWNER must extend InputMethodService, but its " +
                "superclass chain ended at $owner"
        }
        check(context.mutableClass(BUILDER_IMPL).superclass == BUILDER) {
            "$BUILDER_IMPL must stay the concrete builder for $BUILDER"
        }
        (descriptorMethods + resetMethods.map { it to false }).forEach { (target, isStatic) ->
            val method = target.resolve(context)
            check(AccessFlags.STATIC.isSet(method.accessFlags) == isStatic) {
                "Unexpected static shape: ${target.reference}"
            }
            check(method.implementation != null) { "Missing body: ${target.reference}" }
        }
        // The builder no longer keeps the label in a String field: it keeps two value buckets. The
        // label is therefore validated through its setter above, and the buckets only for shape.
        listOf("a", "b").forEach { name ->
            val field = GboardFieldTarget("Laadm;", name, "Laubf;").resolve(context)
            check(!AccessFlags.STATIC.isSet(field.accessFlags)) { "Unexpected builder field: $name" }
        }
    }
}
