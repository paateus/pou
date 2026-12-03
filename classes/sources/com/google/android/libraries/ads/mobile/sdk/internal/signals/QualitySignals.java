package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class QualitySignals {

    @SerializedName("app")
    public final AppStats a;

    public QualitySignals(AppStats appStats) {
        appStats.getClass();
        this.a = appStats;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QualitySignals) && vz0.a(this.a, ((QualitySignals) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "QualitySignals(appStats=" + this.a + ")";
    }
}
