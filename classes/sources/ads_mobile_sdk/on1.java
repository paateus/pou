package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.d94;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class on1 implements pu3 {
    public final defpackage.vl3 a;

    public on1(defpackage.vl3 vl3Var) {
        this.a = vl3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        d94 d94Var = (d94) this.a.get();
        d94Var.getClass();
        d94Var.getClass();
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}
