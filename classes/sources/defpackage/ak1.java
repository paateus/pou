package defpackage;

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ak1 extends kz {
    public static final String e = wa1.f("NetworkMeteredCtrlr");

    public ak1(Context context, ou2 ou2Var) {
        super(bx2.c(context, ou2Var).d());
    }

    @Override // defpackage.kz
    public boolean b(ka3 ka3Var) {
        return ka3Var.j.b() == ek1.METERED;
    }

    @Override // defpackage.kz
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(ck1 ck1Var) {
        if (Build.VERSION.SDK_INT >= 26) {
            return (ck1Var.a() && ck1Var.b()) ? false : true;
        }
        wa1.c().a(e, "Metered network constraint is not supported before API 26, only checking for connected state.", new Throwable[0]);
        return !ck1Var.a();
    }
}
