package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jz implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public jz(defpackage.vl3 vl3Var, ol0 ol0Var) {
        this.a = vl3Var;
        this.b = ol0Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        sz szVar = (sz) this.a.get();
        c01 c01Var = (c01) this.b.get();
        szVar.getClass();
        c01Var.getClass();
        return (a20) defpackage.xv3.c(fd0.b(szVar.f).plus(c01Var).plus(new rs3()));
    }
}
