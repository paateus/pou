package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h60 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public h60(vh1 vh1Var, defpackage.vl3 vl3Var) {
        this.a = vh1Var;
        this.b = vl3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        i2 i2Var = (i2) this.a.get();
        defpackage.vl3 vl3Var = this.b;
        i2Var.getClass();
        vl3Var.getClass();
        return new v40(i2Var, vl3Var);
    }
}
