package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nj2 implements z54 {
    public final g30 a;

    public nj2(g30 g30Var) {
        g30Var.getClass();
        this.a = g30Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.PER_APP_ID_V1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        mj2 mj2Var;
        if (r10Var instanceof mj2) {
            mj2Var = (mj2) r10Var;
            int i = mj2Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                mj2Var.c = i - Integer.MIN_VALUE;
            } else {
                mj2Var = new mj2(this, r10Var);
            }
        }
        Object objI = mj2Var.a;
        Object objF = xz0.f();
        int i2 = mj2Var.c;
        u41 u41Var = null;
        if (i2 == 0) {
            n32.b(objI);
            g30 g30Var = this.a;
            mj2Var.c = 1;
            objI = g30Var.I(mj2Var);
            if (objI == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objI);
        }
        ja4 ja4Var = (ja4) objI;
        if (ja4Var != null) {
            if (ja4Var instanceof i01) {
                return (i01) ja4Var;
            }
            u41Var = (u41) ((q01) ja4Var).b;
        }
        return new q01(new lj2(u41Var));
    }
}
