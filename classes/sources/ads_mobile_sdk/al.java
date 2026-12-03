package ads_mobile_sdk;

import defpackage.in3;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class al implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public al(tf0 tf0Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3) {
        this.a = tf0Var;
        this.b = vl3Var;
        this.c = vl3Var2;
        this.d = vl3Var3;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new zk(this.a, (nd1) this.b.get(), (in3) this.c.get(), (ex0) this.d.get());
    }
}
