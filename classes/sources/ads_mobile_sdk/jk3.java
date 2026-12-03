package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jk3 implements defpackage.vl3 {
    public static final Object c = new Object();
    public volatile defpackage.vl3 a;
    public volatile Object b = c;

    public jk3(pu3 pu3Var) {
        this.a = pu3Var;
    }

    public static defpackage.vl3 a(pu3 pu3Var) {
        return ((pu3Var instanceof jk3) || (pu3Var instanceof do0)) ? pu3Var : new jk3(pu3Var);
    }

    @Override // defpackage.kj3
    public final Object get() {
        Object obj = this.b;
        if (obj != c) {
            return obj;
        }
        defpackage.vl3 vl3Var = this.a;
        if (vl3Var == null) {
            return this.b;
        }
        Object obj2 = vl3Var.get();
        this.b = obj2;
        this.a = null;
        return obj2;
    }
}
