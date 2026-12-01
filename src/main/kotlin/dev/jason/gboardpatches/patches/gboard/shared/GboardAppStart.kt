package dev.jason.gboardpatches.patches.gboard.shared

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import com.android.tools.smali.dexlib2.AccessFlags

fun applyPreferenceValuesFingerprint() = Fingerprint(
    definingClass = "Lcom/google/android/apps/inputmethod/latin/LatinApp;",
    name = "d",
    parameters = listOf(PREFERENCE_STORE_TYPE),
    returnType = "V",
)

internal fun MutableMethod.callAtAppStart(descriptor: String) {
    val registerCount = assertRegisterCount(
        APPLY_PREFERENCES_REGISTER_COUNT,
        APPLY_PREFERENCES,
    )
    check(parameterTypes.map(Any::toString) == listOf(PREFERENCE_STORE_TYPE)) {
        "$APPLY_PREFERENCES takes $parameterTypes, expected a single $PREFERENCE_STORE_TYPE"
    }
    check(!AccessFlags.STATIC.isSet(accessFlags)) {
        "$APPLY_PREFERENCES became static"
    }

    val receiver = registerCount - APPLY_PREFERENCES_PARAMETER_WORDS
    check(receiver < PACKED_INVOKE_REGISTER_LIMIT) {
        "p0 of $APPLY_PREFERENCES is v$receiver, which a 35c invoke cannot address"
    }

    addInstructions(0, "invoke-static { p0 }, $descriptor")
}

private fun assertRegisterCount(expected: Int, label: String): Int {
    val actual = implementation?.registerCount ?: error("No implementation in $label")
    check(actual == expected) { "$label register count $actual != $expected" }
    return actual
}

private const val APPLY_PREFERENCES = "Lcom/google/android/apps/inputmethod/latin/LatinApp;->d(Lqhy;)V"
internal const val PREFERENCE_STORE_TYPE = "Lqhy;"
private const val APPLY_PREFERENCES_REGISTER_COUNT = 13
private const val APPLY_PREFERENCES_PARAMETER_WORDS = 2
private const val PACKED_INVOKE_REGISTER_LIMIT = 16