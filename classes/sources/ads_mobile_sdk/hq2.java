package ads_mobile_sdk;

import defpackage.cn3;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hq2 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public hq2(defpackage.vl3 vl3Var) {
        cn3 cn3Var = defpackage.tl3.a;
        this.a = vl3Var;
        this.b = cn3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        i2 i2Var = (i2) this.a.get();
        defpackage.jj3 jj3Var = (defpackage.jj3) this.b.get();
        i2Var.getClass();
        jj3Var.getClass();
        return new eq2(i2Var, jj3Var);
    }
}
