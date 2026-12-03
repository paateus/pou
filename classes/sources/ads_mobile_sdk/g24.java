package ads_mobile_sdk;

import defpackage.pu3;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g24 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public g24(defpackage.vl3 vl3Var, sh0 sh0Var, vh1 vh1Var, defpackage.vl3 vl3Var2) {
        this.a = vl3Var;
        this.b = sh0Var;
        this.c = vh1Var;
        this.d = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new f24((o20) this.a.get(), (Optional) this.b.get(), (zy) this.c.get(), (String) this.d.get());
    }
}
