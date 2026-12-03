package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import defpackage.ud4;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AppStats {

    @SerializedName("seq_num")
    public final String a;

    @SerializedName("preqs")
    public final int b;

    @SerializedName("preqs_in_session")
    public final int c;

    @SerializedName("time_in_session")
    public final long d;

    @SerializedName("preqs_by_format")
    public final Map<String, Integer> e;

    @SerializedName("consent_form_action_identifier")
    public final int f;

    public AppStats(String str, int i, int i2, long j, Map map, int i3) {
        str.getClass();
        map.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = map;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppStats)) {
            return false;
        }
        AppStats appStats = (AppStats) obj;
        return vz0.a(this.a, appStats.a) && this.b == appStats.b && this.c == appStats.c && this.d == appStats.d && vz0.a(this.e, appStats.e) && this.f == appStats.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ((this.e.hashCode() + ((Long.hashCode(this.d) + ud4.a(this.c, ud4.a(this.b, this.a.hashCode() * 31, 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AppStats(sequenceNumber=" + this.a + ", priorRequestCount=" + this.b + ", priorRequestInSessionCount=" + this.c + ", timeInSessionMilliseconds=" + this.d + ", priorRequestCountByFormat=" + this.e + ", numberOfConsentFormsShown=" + this.f + ")";
    }
}
