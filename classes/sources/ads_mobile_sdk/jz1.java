package ads_mobile_sdk;

import ads_mobile_sdk.jz1;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jz1 extends lt2 implements bn0 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ mz1 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;
    public final /* synthetic */ r31 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz1(Activity activity, String str, String str2, String str3, String str4, mz1 mz1Var, String str5, String str6, String str7, r31 r31Var, r10 r10Var) {
        super(2, r10Var);
        this.a = activity;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = mz1Var;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = r31Var;
    }

    public static final void a(mz1 mz1Var, String str, String str2, String str3, Activity activity, r31 r31Var, DialogInterface dialogInterface, int i) {
        zn.d(mz1Var.d, (a20) null, (s20) null, new lz1(mz1Var, str, r31Var, str2, str3, activity, null), 3, (Object) null);
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new jz1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        AlertDialog.Builder message = new AlertDialog.Builder(this.a, R.style.Theme.Material.Dialog.Alert).setTitle(this.b).setMessage(this.c);
        String str = this.d;
        final mz1 mz1Var = this.f;
        final String str2 = this.g;
        final String str3 = this.h;
        final String str4 = this.i;
        final Activity activity = this.a;
        final r31 r31Var = this.j;
        AlertDialog.Builder positiveButton = message.setPositiveButton(str, new DialogInterface.OnClickListener() { // from class: dv3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                jz1.a(mz1Var, str2, str3, str4, activity, r31Var, dialogInterface, i);
            }
        });
        String str5 = this.e;
        final mz1 mz1Var2 = this.f;
        final r31 r31Var2 = this.j;
        positiveButton.setNegativeButton(str5, new DialogInterface.OnClickListener() { // from class: ev3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                jz1.a(mz1Var2, r31Var2, dialogInterface, i);
            }
        }).create().show();
        return j03.a;
    }

    public static final void a(mz1 mz1Var, r31 r31Var, DialogInterface dialogInterface, int i) {
        i12 i12Var = mz1.i;
        mz1Var.a("User canceled the download.", r31Var, false);
    }
}
