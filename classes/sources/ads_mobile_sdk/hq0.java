package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hq0 implements z54 {
    public final g30 a;

    public hq0(g30 g30Var) {
        g30Var.getClass();
        this.a = g30Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.EOID;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        gq0 gq0Var;
        if (r10Var instanceof gq0) {
            gq0Var = (gq0) r10Var;
            int i = gq0Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                gq0Var.c = i - Integer.MIN_VALUE;
            } else {
                gq0Var = new gq0(this, r10Var);
            }
        }
        Object objG = gq0Var.a;
        Object objF = xz0.f();
        int i2 = gq0Var.c;
        if (i2 == 0) {
            n32.b(objG);
            g30 g30Var = this.a;
            gq0Var.c = 1;
            g30Var.getClass();
            objG = g30.g(g30Var, gq0Var);
            if (objG == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objG);
        }
        xp0 xp0Var = (xp0) objG;
        return new q01(new fq0(xp0Var != null ? xp0Var.w() : null, xp0Var != null ? fn.d(xp0Var.x()) : null));
    }
}
