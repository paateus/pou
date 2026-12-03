package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class BatterySignals {

    @SerializedName("is_charging")
    public boolean a;

    @SerializedName("battery_level")
    public double b;

    public BatterySignals(double d, boolean z) {
        this.a = z;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatterySignals)) {
            return false;
        }
        BatterySignals batterySignals = (BatterySignals) obj;
        return this.a == batterySignals.a && Double.compare(this.b, batterySignals.b) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return Double.hashCode(this.b) + (r0 * 31);
    }

    public final String toString() {
        return "BatterySignals(isCharging=" + this.a + ", batteryLevel=" + this.b + ")";
    }

    public BatterySignals() {
        this(0);
    }

    public /* synthetic */ BatterySignals(int i) {
        this(0.0d, false);
    }
}
