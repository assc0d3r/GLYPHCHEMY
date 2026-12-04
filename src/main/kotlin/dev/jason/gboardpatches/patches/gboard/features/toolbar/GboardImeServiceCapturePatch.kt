package dev.jason.gboardpatches.patches.gboard.features.toolbar

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import com.android.tools.smali.dexlib2.iface.instruction.Instruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import dev.jason.gboardpatches.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import dev.jason.gboardpatches.patches.gboard.shared.mutableClass
import dev.jason.gboardpatches.patches.shared.Constants.COMPATIBILITY_GBOARD

// 18.8 renamed the Latin IME service to Lafae;. It still directly extends InputMethodService and
// declares a single public final onCreate()V, which is where the extension learns the live service.
private const val LATIN_IME_SERVICE_CLASS = "Lafae;"
private const val INPUT_METHOD_SERVICE_CLASS = "Landroid/inputmethodservice/InputMethodService;"
private const val TARGET_DESCRIPTOR = "$LATIN_IME_SERVICE_CLASS->onCreate()V"
private const val IME_SERVICE_CLASS = "Ldev/jason/gboardpatches/extension/ime/ImeService;"
private const val SET_SERVICE_DESCRIPTOR =
    "$IME_SERVICE_CLASS->setService(Landroid/inputmethodservice/InputMethodService;)V"

@Suppress("unused")
internal val gboardImeServiceCapturePatch = bytecodePatch(
    name = "Toolbar Text Action Service Capture",
    description = "Bind Gboard's InputMethodService instance to the extension so toolbar text actions " +
        "can operate on the current input connection.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)

    execute {
        val owner = mutableClass(LATIN_IME_SERVICE_CLASS)
        check(owner.superclass == INPUT_METHOD_SERVICE_CLASS) {
            "Expected $LATIN_IME_SERVICE_CLASS to directly extend $INPUT_METHOD_SERVICE_CLASS, " +
                "found ${owner.superclass}"
        }

        val matches = owner.methods.filter { method ->
            method.name == "onCreate" &&
                method.parameterTypes.isEmpty() &&
                method.returnType == "V"
        }
        check(matches.size == 1) {
            "Expected exactly one $TARGET_DESCRIPTOR, found ${matches.size}"
        }
        val target = matches.single()
        val implementation = target.implementation
            ?: error("$TARGET_DESCRIPTOR has no implementation")
        check(implementation.registerCount > 0) {
            "$TARGET_DESCRIPTOR has no receiver register"
        }
        if (implementation.instructions.any(Instruction::isSetServiceCall)) return@execute

        target.addInstructions(0, "invoke-static { p0 }, $SET_SERVICE_DESCRIPTOR")
    }
}

private fun Instruction.isSetServiceCall(): Boolean {
    val reference = (this as? ReferenceInstruction)?.reference as? MethodReference ?: return false
    return reference.definingClass == IME_SERVICE_CLASS && reference.name == "setService"
}