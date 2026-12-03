package ads_mobile_sdk;

import defpackage.pu3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rc1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public rc1(sc3 sc3Var, sc3 sc3Var2, vh1 vh1Var, defpackage.vl3 vl3Var) {
        this.a = sc3Var;
        this.b = sc3Var2;
        this.c = vh1Var;
        this.d = vl3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new qc1(do0.a(this.a), do0.a(this.b), (ExecutorService) this.c.get(), do0.a(this.d));
    }
}
