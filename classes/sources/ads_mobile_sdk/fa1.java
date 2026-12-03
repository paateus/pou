package ads_mobile_sdk;

import defpackage.pu3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fa1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public fa1(vh1 vh1Var, defpackage.vl3 vl3Var) {
        this.a = vh1Var;
        this.b = vl3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new ea1((ExecutorService) this.a.get(), (ts3) this.b.get());
    }
}
