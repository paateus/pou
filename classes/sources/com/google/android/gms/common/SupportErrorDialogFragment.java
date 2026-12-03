package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.k60;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class SupportErrorDialogFragment extends k60 {
    public Dialog s0;
    public DialogInterface.OnCancelListener t0;
    public Dialog u0;

    public static SupportErrorDialogFragment a2(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        SupportErrorDialogFragment supportErrorDialogFragment = new SupportErrorDialogFragment();
        Dialog dialog2 = (Dialog) Preconditions.j(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        supportErrorDialogFragment.s0 = dialog2;
        if (onCancelListener != null) {
            supportErrorDialogFragment.t0 = onCancelListener;
        }
        return supportErrorDialogFragment;
    }

    @Override // defpackage.k60
    public Dialog T1(Bundle bundle) {
        Dialog dialog = this.s0;
        if (dialog != null) {
            return dialog;
        }
        X1(false);
        if (this.u0 == null) {
            this.u0 = new AlertDialog.Builder((Context) Preconditions.i(o())).create();
        }
        return this.u0;
    }

    @Override // defpackage.k60
    public void Z1(FragmentManager fragmentManager, String str) {
        super.Z1(fragmentManager, str);
    }

    @Override // defpackage.k60, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.t0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
