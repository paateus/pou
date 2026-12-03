package ads_mobile_sdk;

import defpackage.pu3;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fc1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public fc1(defpackage.vl3 vl3Var, sc3 sc3Var) {
        this.a = vl3Var;
        this.b = sc3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        f0 f0Var = (f0) this.a.get();
        Set set = (Set) this.b.get();
        f0Var.getClass();
        set.getClass();
        return new oa1(f0Var, set);
    }
}
