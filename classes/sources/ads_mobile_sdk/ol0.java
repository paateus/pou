package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ol0 implements pu3 {
    public defpackage.vl3 a;

    public static void a(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        ol0 ol0Var = (ol0) vl3Var;
        if (ol0Var.a == null) {
            ol0Var.a = vl3Var2;
        } else {
            defpackage.zr3.a();
        }
    }

    @Override // defpackage.kj3
    public final Object get() {
        defpackage.vl3 vl3Var = this.a;
        if (vl3Var != null) {
            return vl3Var.get();
        }
        defpackage.zr3.a();
        return null;
    }
}
