package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xg1 implements z54 {
    public final if1 a;

    public xg1(if1 if1Var) {
        if1Var.getClass();
        this.a = if1Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.INSPECTOR_SIGNAL;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) throws Throwable {
        wg1 wg1Var;
        if (r10Var instanceof wg1) {
            wg1Var = (wg1) r10Var;
            int i = wg1Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wg1Var.c = i - Integer.MIN_VALUE;
            } else {
                wg1Var = new wg1(this, r10Var);
            }
        }
        Object objX = wg1Var.a;
        Object objF = xz0.f();
        int i2 = wg1Var.c;
        if (i2 == 0) {
            n32.b(objX);
            if1 if1Var = this.a;
            wg1Var.c = 1;
            objX = if1Var.x(wg1Var);
            if (objX == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objX);
        }
        return new q01(objX);
    }
}
