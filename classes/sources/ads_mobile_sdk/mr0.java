package ads_mobile_sdk;

import defpackage.pu3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mr0 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;

    public mr0(vh1 vh1Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, md0 md0Var, vh1 vh1Var2) {
        this.a = vh1Var;
        this.b = vl3Var;
        this.c = vl3Var2;
        this.d = vl3Var3;
        this.e = vl3Var4;
        this.f = md0Var;
        this.g = vh1Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new kr0((ExecutorService) this.a.get(), do0.a(this.b), do0.a(this.c), (hl3) this.d.get(), do0.a(this.e), this.f, (na) this.g.get());
    }
}
