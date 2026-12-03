package defpackage;

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class fk1 extends kz {
    public fk1(Context context, ou2 ou2Var) {
        super(bx2.c(context, ou2Var).d());
    }

    @Override // defpackage.kz
    public boolean b(ka3 ka3Var) {
        if (ka3Var.j.b() != ek1.UNMETERED) {
            return Build.VERSION.SDK_INT >= 30 && ka3Var.j.b() == ek1.TEMPORARILY_UNMETERED;
        }
        return true;
    }

    @Override // defpackage.kz
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(ck1 ck1Var) {
        return !ck1Var.a() || ck1Var.b();
    }
}
