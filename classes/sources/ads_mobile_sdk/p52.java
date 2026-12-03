package ads_mobile_sdk;

import defpackage.in3;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p52 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public p52(qe0 qe0Var, od1 od1Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        this.a = qe0Var;
        this.b = od1Var;
        this.c = vl3Var;
        this.d = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new o52(this.a, (nd1) this.b.get(), (in3) this.c.get(), (ex0) this.d.get());
    }
}
