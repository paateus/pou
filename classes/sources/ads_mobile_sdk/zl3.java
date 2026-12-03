package ads_mobile_sdk;

import defpackage.pu3;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zl3 implements pu3 {
    public final defpackage.vl3 a;

    public zl3(vh1 vh1Var) {
        this.a = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new xr0((ExecutorService) this.a.get());
    }
}
