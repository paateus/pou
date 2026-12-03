package ads_mobile_sdk;

import defpackage.fb4;
import defpackage.ib4;
import defpackage.pu3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jf3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;

    public jf3(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, vh1 vh1Var, vh1 vh1Var2) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
        this.d = vl3Var4;
        this.e = vh1Var;
        this.f = vh1Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new if3((ny3) this.a.get(), (fb4) this.b.get(), (ib4) this.c.get(), (ts3) this.d.get(), (ExecutorService) this.e.get(), (na) this.f.get());
    }
}
