package ads_mobile_sdk;

import defpackage.cn1;
import defpackage.pu3;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m03 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public m03(vh1 vh1Var, vh1 vh1Var2, vh1 vh1Var3) {
        this.a = vh1Var;
        this.b = vh1Var2;
        this.c = vh1Var3;
    }

    @Override // defpackage.kj3
    public final Object get() {
        Optional optional = (Optional) this.a.get();
        Optional optional2 = (Optional) this.b.get();
        Optional optional3 = (Optional) this.c.get();
        optional.getClass();
        optional2.getClass();
        optional3.getClass();
        return new ks3((n03) cn1.a(optional, new n03()), (tn1) cn1.a(optional2, new tn1()), (m33) cn1.a(optional3, new m33()), new zb());
    }
}
