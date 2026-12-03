package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pc3 implements z54 {
    public final g30 a;

    public pc3(g30 g30Var) {
        g30Var.getClass();
        this.a = g30Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.SESSION_ID;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        oc3 oc3Var;
        if (r10Var instanceof oc3) {
            oc3Var = (oc3) r10Var;
            int i = oc3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                oc3Var.c = i - Integer.MIN_VALUE;
            } else {
                oc3Var = new oc3(this, r10Var);
            }
        }
        Object objI = oc3Var.a;
        Object objF = xz0.f();
        int i2 = oc3Var.c;
        if (i2 == 0) {
            n32.b(objI);
            g30 g30Var = this.a;
            oc3Var.c = 1;
            g30Var.getClass();
            objI = g30.i(g30Var, oc3Var);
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
        return new q01(new nc3((String) objI));
    }
}
