package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DeviceSignals {

    @SerializedName("battery")
    public final BatterySignals a;

    @SerializedName("browser")
    public final BrowserSignals b;

    @SerializedName("android_mem_info")
    public MemorySignals c;

    @SerializedName("device_tier")
    public final DeviceTierSignals d;

    @SerializedName("network")
    public final NetworkSignals e;

    @SerializedName("play_store")
    public final PlayStoreSignals f;

    @SerializedName("build")
    public String g;

    @SerializedName("remaining_data_partition_space")
    public Long h;

    public DeviceSignals(BatterySignals batterySignals, BrowserSignals browserSignals, MemorySignals memorySignals, DeviceTierSignals deviceTierSignals, NetworkSignals networkSignals, PlayStoreSignals playStoreSignals, String str, Long l) {
        batterySignals.getClass();
        browserSignals.getClass();
        memorySignals.getClass();
        deviceTierSignals.getClass();
        networkSignals.getClass();
        playStoreSignals.getClass();
        this.a = batterySignals;
        this.b = browserSignals;
        this.c = memorySignals;
        this.d = deviceTierSignals;
        this.e = networkSignals;
        this.f = playStoreSignals;
        this.g = str;
        this.h = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSignals)) {
            return false;
        }
        DeviceSignals deviceSignals = (DeviceSignals) obj;
        return vz0.a(this.a, deviceSignals.a) && vz0.a(this.b, deviceSignals.b) && vz0.a(this.c, deviceSignals.c) && vz0.a(this.d, deviceSignals.d) && vz0.a(this.e, deviceSignals.e) && vz0.a(this.f, deviceSignals.f) && vz0.a(this.g, deviceSignals.g) && vz0.a(this.h, deviceSignals.h);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.h;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "DeviceSignals(batterySignals=" + this.a + ", browserSignals=" + this.b + ", memorySignals=" + this.c + ", deviceTierSignals=" + this.d + ", networkSignals=" + this.e + ", playStoreSignals=" + this.f + ", buildName=" + this.g + ", remainingDataPartitionSpaceKilobytes=" + this.h + ")";
    }

    public DeviceSignals() {
        this(0);
    }

    public /* synthetic */ DeviceSignals(int i) {
        this(new BatterySignals(0), new BrowserSignals(0), new MemorySignals(0), new DeviceTierSignals(0), new NetworkSignals(0), new PlayStoreSignals(0), null, null);
    }
}
