package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b82 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public b82(vh1 vh1Var, ol0 ol0Var) {
        this.a = vh1Var;
        this.b = ol0Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        i2 i2Var = (i2) this.a.get();
        h61 h61Var = (h61) this.b.get();
        i2Var.getClass();
        h61Var.getClass();
        return new x72(h61Var);
    }
}
