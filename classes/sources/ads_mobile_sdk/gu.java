package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.d94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class gu {
    public final d94 a;
    public final long b;

    public gu(d94 d94Var, long j) {
        d94Var.getClass();
        this.a = d94Var;
        this.b = j;
    }

    public final boolean a() {
        a aVar = s80.b;
        this.a.getClass();
        return s80.o(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), this.b) >= 0;
    }

    public /* synthetic */ gu(d94 d94Var, long j, int i) {
        this(d94Var, j);
    }
}
