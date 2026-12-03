package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ClientRequestBuildingData {

    @SerializedName("signals")
    public Signals a;

    @SerializedName("url")
    public String b;

    @SerializedName("post_body")
    public String c;

    @SerializedName("error")
    public String d;

    @SerializedName("cookies_include")
    public Boolean e;

    @SerializedName("request_id")
    public String f;

    @SerializedName("params")
    public String g;

    @SerializedName("c_params")
    public String h;

    public /* synthetic */ ClientRequestBuildingData(String str, String str2, String str3, Boolean bool, String str4, String str5, int i) {
        this(null, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : str4, null, (i & 128) != 0 ? null : str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientRequestBuildingData)) {
            return false;
        }
        ClientRequestBuildingData clientRequestBuildingData = (ClientRequestBuildingData) obj;
        return vz0.a(this.a, clientRequestBuildingData.a) && vz0.a(this.b, clientRequestBuildingData.b) && vz0.a(this.c, clientRequestBuildingData.c) && vz0.a(this.d, clientRequestBuildingData.d) && vz0.a(this.e, clientRequestBuildingData.e) && vz0.a(this.f, clientRequestBuildingData.f) && vz0.a(this.g, clientRequestBuildingData.g) && vz0.a(this.h, clientRequestBuildingData.h);
    }

    public final int hashCode() {
        Signals signals = this.a;
        int iHashCode = (signals == null ? 0 : signals.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "ClientRequestBuildingData(signals=" + this.a + ", url=" + this.b + ", postBody=" + this.c + ", error=" + this.d + ", cookiesInclude=" + this.e + ", requestId=" + this.f + ", params=" + this.g + ", cParams=" + this.h + ")";
    }

    public ClientRequestBuildingData(Signals signals, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6) {
        this.a = signals;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bool;
        this.f = str4;
        this.g = str5;
        this.h = str6;
    }

    public ClientRequestBuildingData() {
        this(null, null, null, null, null, null, 255);
    }
}
