package ads_mobile_sdk;

import ads_mobile_sdk.lx1;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.provider.CalendarContract;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lx1 extends lt2 implements bn0 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Long i;
    public final /* synthetic */ Long j;
    public final /* synthetic */ mx1 k;
    public final /* synthetic */ r31 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx1(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l, Long l2, mx1 mx1Var, r31 r31Var, r10 r10Var) {
        super(2, r10Var);
        this.a = activity;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = l;
        this.j = l2;
        this.k = mx1Var;
        this.l = r31Var;
    }

    public static final void a(String str, String str2, String str3, Long l, Long l2, mx1 mx1Var, DialogInterface dialogInterface, int i) {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.getClass();
        data.putExtra("title", str);
        data.putExtra("eventLocation", str2);
        data.putExtra("description", str3);
        if (l != null) {
            data.putExtra("beginTime", l.longValue());
        }
        if (l2 != null) {
            data.putExtra("endTime", l2.longValue());
        }
        data.setFlags(268435456);
        mx1Var.c.a(data);
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new lx1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.a, R.style.Theme.Material.Dialog.Alert);
        builder.setTitle(this.b);
        builder.setMessage(this.c);
        String str = this.d;
        final String str2 = this.f;
        final String str3 = this.g;
        final String str4 = this.h;
        final Long l = this.i;
        final Long l2 = this.j;
        final mx1 mx1Var = this.k;
        builder.setPositiveButton(str, new DialogInterface.OnClickListener() { // from class: qx3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                lx1.a(str2, str3, str4, l, l2, mx1Var, dialogInterface, i);
            }
        });
        String str5 = this.e;
        final mx1 mx1Var2 = this.k;
        final r31 r31Var = this.l;
        builder.setNegativeButton(str5, new DialogInterface.OnClickListener() { // from class: rx3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                lx1.a(mx1Var2, r31Var, dialogInterface, i);
            }
        });
        builder.create().show();
        return j03.a;
    }

    public static final void a(mx1 mx1Var, r31 r31Var, DialogInterface dialogInterface, int i) {
        zn.d(mx1Var.d, (a20) null, (s20) null, new kx1(mx1Var, r31Var, "Operation denied by user.", null), 3, (Object) null);
    }
}
