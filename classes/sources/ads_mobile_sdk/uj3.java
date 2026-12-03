package ads_mobile_sdk;

import defpackage.pu3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uj3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;

    public uj3(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5, defpackage.vl3 vl3Var6, defpackage.vl3 vl3Var7) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
        this.d = vl3Var4;
        this.e = vl3Var5;
        this.f = vl3Var6;
        this.g = vl3Var7;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new tj3(do0.a(this.a), do0.a(this.b), do0.a(this.c), do0.a(this.d), (na) this.e.get(), (ExecutorService) this.f.get(), (ts3) this.g.get());
    }
}
