package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.MemorySignals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ow1 implements defpackage.v14 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;

    public ow1(long j, long j2, long j3, int i) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = i;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        MemorySignals memorySignals = signals.g0.c;
        memorySignals.a = Long.valueOf(this.a);
        memorySignals.b = Long.valueOf(this.b);
        memorySignals.c = Long.valueOf(this.c);
        memorySignals.d = Integer.valueOf(this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ow1)) {
            return false;
        }
        ow1 ow1Var = (ow1) obj;
        return this.a == ow1Var.a && this.b == ow1Var.b && this.c == ow1Var.c && this.d == ow1Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((Long.hashCode(this.c) + ((Long.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MemorySignal(runtimeFreeMemory=" + this.a + ", runtimeMaxMemory=" + this.b + ", runtimeTotalMemory=" + this.c + ", webviewCount=" + this.d + ")";
    }
}
