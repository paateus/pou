package ads_mobile_sdk;

import defpackage.a64;
import defpackage.pu3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xj3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;

    public xj3(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
        this.d = vl3Var4;
        this.e = vl3Var5;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new wj3((na) this.a.get(), (tj3) this.b.get(), (a64) this.c.get(), (ExecutorService) this.d.get(), (ts3) this.e.get());
    }
}
