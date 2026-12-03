package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdUnitQualitySignals {

    @SerializedName("pcc")
    public final Integer a;

    @SerializedName("dload")
    public final Long b;

    public AdUnitQualitySignals(Integer num, Long l) {
        this.a = num;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdUnitQualitySignals)) {
            return false;
        }
        AdUnitQualitySignals adUnitQualitySignals = (AdUnitQualitySignals) obj;
        return vz0.a(this.a, adUnitQualitySignals.a) && vz0.a(this.b, adUnitQualitySignals.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "AdUnitQualitySignals(priorClickCount=" + this.a + ", loadDuration=" + this.b + ")";
    }
}
