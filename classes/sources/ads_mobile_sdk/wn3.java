package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wn3 implements z54 {
    public final ca2 a;

    public wn3(ca2 ca2Var) {
        ca2Var.getClass();
        this.a = ca2Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.TELEPHONY;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        vn3 vn3Var;
        if (r10Var instanceof vn3) {
            vn3Var = (vn3) r10Var;
            int i = vn3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vn3Var.c = i - Integer.MIN_VALUE;
            } else {
                vn3Var = new vn3(this, r10Var);
            }
        }
        Object objA = vn3Var.a;
        Object objF = xz0.f();
        int i2 = vn3Var.c;
        if (i2 == 0) {
            n32.b(objA);
            ca2 ca2Var = this.a;
            vn3Var.c = 1;
            objA = ca2Var.a(vn3Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA);
        }
        return new q01(objA);
    }
}
