package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.DeviceTierSignals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class en0 implements defpackage.v14 {
    public final Integer a;
    public final Integer b;
    public final Integer c;

    public en0(Integer num, Integer num2, Integer num3) {
        this.a = num;
        this.b = num2;
        this.c = num3;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        DeviceTierSignals deviceTierSignals = signals.g0.d;
        deviceTierSignals.a = this.a;
        deviceTierSignals.b = this.b;
        deviceTierSignals.c = this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof en0)) {
            return false;
        }
        en0 en0Var = (en0) obj;
        return vz0.a(this.a, en0Var.a) && vz0.a(this.b, en0Var.b) && vz0.a(this.c, en0Var.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "DeviceTierSignal(advertisedMemoryTier=" + this.a + ", availableMemoryTier=" + this.b + ", availableProcessorsTier=" + this.c + ")";
    }
}
