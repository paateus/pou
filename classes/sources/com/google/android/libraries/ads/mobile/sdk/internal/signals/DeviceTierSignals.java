package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DeviceTierSignals {

    @SerializedName("ad_mem_tier")
    public Integer a;

    @SerializedName("avai_mem_tier")
    public Integer b;

    @SerializedName("avai_proc_tier")
    public Integer c;

    public DeviceTierSignals(Integer num, Integer num2, Integer num3) {
        this.a = num;
        this.b = num2;
        this.c = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceTierSignals)) {
            return false;
        }
        DeviceTierSignals deviceTierSignals = (DeviceTierSignals) obj;
        return vz0.a(this.a, deviceTierSignals.a) && vz0.a(this.b, deviceTierSignals.b) && vz0.a(this.c, deviceTierSignals.c);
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
        return "DeviceTierSignals(advertisedMemoryTier=" + this.a + ", availableMemoryTier=" + this.b + ", availableProcessorsTier=" + this.c + ")";
    }

    public DeviceTierSignals() {
        this(0);
    }

    public /* synthetic */ DeviceTierSignals(int i) {
        this(null, null, null);
    }
}
