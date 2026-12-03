package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class NetworkSignals {

    @SerializedName("active_network_state")
    public Integer a;

    @SerializedName("active_network_metered")
    public Boolean b;

    public NetworkSignals(Integer num, Boolean bool) {
        this.a = num;
        this.b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkSignals)) {
            return false;
        }
        NetworkSignals networkSignals = (NetworkSignals) obj;
        return vz0.a(this.a, networkSignals.a) && vz0.a(this.b, networkSignals.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkSignals(activeNetworkState=" + this.a + ", isActiveNetworkMetered=" + this.b + ")";
    }

    public NetworkSignals() {
        this(0);
    }

    public /* synthetic */ NetworkSignals(int i) {
        this(null, null);
    }
}
