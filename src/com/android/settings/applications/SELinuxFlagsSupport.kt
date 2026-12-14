package com.android.settings.applications

import android.content.Context
import com.android.internal.os.SELinuxFlags
import com.android.settings.R
import com.android.settings.core.BasePreferenceController

// Hides settings that are enforced only via SELinux flags when the kernel doesn't support the
// grapheneos_flags process attribute. The per-app switches themselves are reported as immutable
// with AppSwitch.IR_UNSUPPORTED_BY_KERNEL.
fun gateOnSELinuxFlagsSupport(availability: Int): Int =
    if (SELinuxFlags.kernelSupportsSELinuxFlags()) availability
    else BasePreferenceController.UNSUPPORTED_ON_DEVICE

// Memory and storage DCL restrictions are enforced both in ART (Java/DEX code loading) and via
// SELinux flags (native code execution). Without kernel support only the ART part applies.
fun withPartialDclEnforcementNote(ctx: Context, text: CharSequence): CharSequence =
    if (SELinuxFlags.kernelSupportsSELinuxFlags()) text
    else "$text\n\n${ctx.getString(R.string.aep_dcl_partial_enforcement_note)}"
