package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.BatterySignals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class os implements defpackage.v14 {
    public final double a;
    public final boolean b;

    public os(double d, boolean z) {
        this.a = d;
        this.b = z;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        BatterySignals batterySignals = signals.g0.a;
        batterySignals.a = this.b;
        batterySignals.b = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof os)) {
            return false;
        }
        os osVar = (os) obj;
        return Double.compare(this.a, osVar.a) == 0 && this.b == osVar.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = Double.hashCode(this.a) * 31;
        boolean z = this.b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final String toString() {
        return "BatterySignal(batteryLevel=" + this.a + ", isCharging=" + this.b + ")";
    }
}
