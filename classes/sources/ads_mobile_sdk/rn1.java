package ads_mobile_sdk;

import defpackage.cn1;
import defpackage.pu3;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rn1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public rn1(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        this.a = vl3Var;
        this.b = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        Optional optional = (Optional) this.a.get();
        Optional optional2 = (Optional) this.b.get();
        optional.getClass();
        optional2.getClass();
        return new ks3((n03) cn1.a(optional, new n03()), (tn1) cn1.a(optional2, new tn1()), new m33(), new zb());
    }
}
