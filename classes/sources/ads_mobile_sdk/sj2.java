package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sj2 implements z54 {
    public final g30 a;

    public sj2(g30 g30Var) {
        g30Var.getClass();
        this.a = g30Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.PER_APP_ID_V2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        rj2 rj2Var;
        if (r10Var instanceof rj2) {
            rj2Var = (rj2) r10Var;
            int i = rj2Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                rj2Var.c = i - Integer.MIN_VALUE;
            } else {
                rj2Var = new rj2(this, r10Var);
            }
        }
        Object objJ = rj2Var.a;
        Object objF = xz0.f();
        int i2 = rj2Var.c;
        pj2 pj2Var = null;
        if (i2 == 0) {
            n32.b(objJ);
            g30 g30Var = this.a;
            rj2Var.c = 1;
            objJ = g30Var.J(rj2Var);
            if (objJ == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objJ);
        }
        ja4 ja4Var = (ja4) objJ;
        if (ja4Var != null) {
            if (ja4Var instanceof i01) {
                return (i01) ja4Var;
            }
            pj2Var = (pj2) ((q01) ja4Var).b;
        }
        return new q01(new qj2(pj2Var));
    }
}
