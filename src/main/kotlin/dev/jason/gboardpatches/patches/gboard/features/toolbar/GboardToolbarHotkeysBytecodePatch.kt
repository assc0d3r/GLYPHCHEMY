package dev.jason.gboardpatches.patches.gboard.features.toolbar

import app.morphe.patcher.patch.bytecodePatch
import dev.jason.gboardpatches.patches.gboard.shared.gboardPatchesExtensionCarrierPatch
import dev.jason.gboardpatches.patches.shared.Constants.COMPATIBILITY_GBOARD

@Suppress("unused")
internal val gboardToolbarHotkeysBytecodePatch = bytecodePatch(
    name = "Toolbar Hotkeys",
    description = "Add eight configurable hotkey slots to Gboard's toolbar.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)
    dependsOn(gboardToolbarIdAdmissionPatch)

    execute {
        val builder = resolveAccessPointBuilder()
        emitNativeHotkeys(builder)
        emitHotkeyRefresh(builder)
    }
}