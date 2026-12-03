package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ka3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public ka3(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, vh1 vh1Var) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return (defpackage.zt3) defpackage.xv3.c(((na) this.c.get()).E() ? (defpackage.zt3) do0.a(this.a).get() : (defpackage.zt3) do0.a(this.b).get());
    }
}
