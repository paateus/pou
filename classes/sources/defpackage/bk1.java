package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class bk1 extends kz {
    public static final String e = wa1.f("NetworkNotRoamingCtrlr");

    public bk1(Context context, ou2 ou2Var) {
        super(bx2.c(context, ou2Var).d());
    }

    @Override // defpackage.kz
    public boolean b(ka3 ka3Var) {
        return ka3Var.j.b() == ek1.NOT_ROAMING;
    }

    @Override // defpackage.kz
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(ck1 ck1Var) {
        return (ck1Var.a() && ck1Var.c()) ? false : true;
    }
}
