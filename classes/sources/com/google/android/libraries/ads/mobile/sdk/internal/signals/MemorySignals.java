package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class MemorySignals {

    @SerializedName("runtime_free")
    public Long a;

    @SerializedName("runtime_max")
    public Long b;

    @SerializedName("runtime_total")
    public Long c;

    @SerializedName("web_view_count")
    public Integer d;

    public MemorySignals(Long l, Long l2, Long l3, Integer num) {
        this.a = l;
        this.b = l2;
        this.c = l3;
        this.d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemorySignals)) {
            return false;
        }
        MemorySignals memorySignals = (MemorySignals) obj;
        return vz0.a(this.a, memorySignals.a) && vz0.a(this.b, memorySignals.b) && vz0.a(this.c, memorySignals.c) && vz0.a(this.d, memorySignals.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.c;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.d;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "MemorySignals(runtimeFreeMemory=" + this.a + ", runtimeMaxMemory=" + this.b + ", runtimeTotalMemory=" + this.c + ", webviewCount=" + this.d + ")";
    }

    public MemorySignals() {
        this(0);
    }

    public /* synthetic */ MemorySignals(int i) {
        this(null, null, null, null);
    }
}
