package com.google.android.libraries.ads.mobile.sdk.internal.initialization;

import com.google.gson.annotations.SerializedName;
import defpackage.r14;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ConfigLoaderRequest {

    @SerializedName("app_id")
    public final String a;

    @SerializedName("ad_unit_id")
    public final String b;

    @SerializedName("is_init")
    public final boolean c;

    @SerializedName("pn")
    public final String d;

    @SerializedName("version")
    public final Integer e;

    @SerializedName("js")
    public final String f;

    @SerializedName("experiment_ids")
    public final String g;

    public ConfigLoaderRequest(String str, String str2, boolean z, String str3, Integer num, String str4, String str5) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
        this.e = num;
        this.f = str4;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigLoaderRequest)) {
            return false;
        }
        ConfigLoaderRequest configLoaderRequest = (ConfigLoaderRequest) obj;
        return vz0.a(this.a, configLoaderRequest.a) && vz0.a(this.b, configLoaderRequest.b) && this.c == configLoaderRequest.c && vz0.a(this.d, configLoaderRequest.d) && vz0.a(this.e, configLoaderRequest.e) && vz0.a(this.f, configLoaderRequest.f) && vz0.a(this.g, configLoaderRequest.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.c;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iA = r14.a(this.d, (iHashCode2 + i) * 31, 31);
        Integer num = this.e;
        return this.g.hashCode() + r14.a(this.f, (iA + (num != null ? num.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "ConfigLoaderRequest(appId=" + this.a + ", adUnitId=" + this.b + ", isCalledFromInit=" + this.c + ", packageName=" + this.d + ", versionCode=" + this.e + ", afmaVersion=" + this.f + ", experimentIds=" + this.g + ")";
    }
}
