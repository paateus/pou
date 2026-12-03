package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hc1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public hc1(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        this.a = vl3Var;
        this.b = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        uv uvVar = (uv) this.a.get();
        defpackage.dm3 dm3Var = (defpackage.dm3) this.b.get();
        uvVar.getClass();
        dm3Var.getClass();
        return new qa1(dm3Var, uvVar);
    }
}
