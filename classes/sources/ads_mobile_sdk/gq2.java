package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gq2 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public gq2(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        this.a = vl3Var;
        this.b = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        i2 i2Var = (i2) this.a.get();
        av avVar = (av) this.b.get();
        i2Var.getClass();
        avVar.getClass();
        return new eq2(i2Var, avVar);
    }
}
