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

    private val descriptorMethods = listOf(
        GboardMethodTarget("Lmmm;", "c", emptyList(), "Lmmh;") to true,
        GboardMethodTarget("Lmmh;", "l", listOf("Ljava/lang/String;"), "V") to false,
        GboardMethodTarget("Lmmh;", "i", listOf("I"), "V") to false,
        GboardMethodTarget("Lmmh;", "q", listOf("Ljava/lang/Runnable;"), "V") to false,
        GboardMethodTarget("Lmmh;", "a", emptyList(), "Lmmm;") to false,
        GboardMethodTarget("Lmpq;", "g", listOf("Lmmm;", "Z"), "V") to false,
        GboardMethodTarget("Lwim;", "n", listOf("Ljava/util/Collection;"), "Lwim;") to true,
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
        (descriptorMethods + resetMethods.map { it to false }).forEach { (target, isStatic) ->
            val method = target.resolve(context)
            check(AccessFlags.STATIC.isSet(method.accessFlags) == isStatic) {
                "Unexpected static shape: ${target.reference}"
            }
            check(method.implementation != null) { "Missing body: ${target.reference}" }
        }
        listOf("d").forEach { name ->
            val field = GboardFieldTarget("Lmmh;", name, "Ljava/lang/String;").resolve(context)
            check(!AccessFlags.STATIC.isSet(field.accessFlags)) { "Unexpected builder field: $name" }
        }
    }
}
