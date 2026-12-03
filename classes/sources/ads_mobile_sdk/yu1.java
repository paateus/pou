package ads_mobile_sdk;

import defpackage.kd4;
import defpackage.pu3;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yu1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public yu1(defpackage.vl3 vl3Var, iu1 iu1Var, defpackage.vl3 vl3Var2) {
        this.a = vl3Var;
        this.b = iu1Var;
        this.c = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new kd4((o20) this.a.get(), (Map) this.b.get(), (ub3) this.c.get());
    }
}
