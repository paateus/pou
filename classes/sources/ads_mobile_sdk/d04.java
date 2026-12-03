package ads_mobile_sdk;

import defpackage.rk3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d04 implements defpackage.wd3 {
    public final r31 a;
    public final rk3 b;

    public d04(r31 r31Var, rk3 rk3Var) {
        r31Var.getClass();
        rk3Var.getClass();
        this.a = r31Var;
        this.b = rk3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if (r7.a(r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (r7.a((r10) r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        c04 c04Var;
        if (r10Var instanceof c04) {
            c04Var = (c04) r10Var;
            int i = c04Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04Var.d = i - Integer.MIN_VALUE;
            } else {
                c04Var = new c04(this, r10Var);
            }
        }
        Object objM = c04Var.b;
        Object objF = xz0.f();
        int i2 = c04Var.d;
        if (i2 == 0) {
            n32.b(objM);
            rk3 rk3Var = this.b;
            c04Var.a = this;
            c04Var.d = 1;
            objM = rk3Var.m(c04Var);
            if (objM != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objM);
                return j03.a;
            }
            if (i2 == 3) {
                n32.b(objM);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = c04Var.a;
        n32.b(objM);
        if (((Boolean) objM).booleanValue()) {
            rk3 rk3Var2 = this.b;
            c04Var.a = null;
            c04Var.d = 2;
        } else {
            r31 r31Var = this.a;
            c04Var.a = null;
            c04Var.d = 3;
        }
        return objF;
    }
}
