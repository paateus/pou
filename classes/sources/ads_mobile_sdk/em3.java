package ads_mobile_sdk;

import defpackage.pu3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class em3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;

    public em3(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, vh1 vh1Var, defpackage.vl3 vl3Var4) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
        this.d = vh1Var;
        this.e = vl3Var4;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new dm3((xl3) this.a.get(), (xl3) this.b.get(), do0.a(this.c), (ExecutorService) this.d.get(), (ts3) this.e.get());
    }
}
