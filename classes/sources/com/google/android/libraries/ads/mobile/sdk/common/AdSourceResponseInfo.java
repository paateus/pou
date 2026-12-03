package com.google.android.libraries.ads.mobile.sdk.common;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.internal.util.AndroidBundleTypeAdapterFactory;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import defpackage.r14;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdSourceResponseInfo {

    @SerializedName("Adapter")
    private final String a;

    @SerializedName("Latency")
    private final long b;

    @SerializedName("Error")
    private final MediationAdError c;

    @SerializedName("Credentials")
    private final Bundle d;

    @SerializedName("Ad Source Name")
    private final String e;

    @SerializedName("Ad Source ID")
    private final String f;

    @SerializedName("Ad Source Instance Name")
    private final String g;

    @SerializedName("Ad Source Instance ID")
    private final String h;

    public AdSourceResponseInfo(String str, long j, MediationAdError mediationAdError, Bundle bundle, String str2, String str3, String str4, String str5) {
        str.getClass();
        bundle.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = j;
        this.c = mediationAdError;
        this.d = bundle;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
    }

    public final MediationAdError a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final Bundle c() {
        return this.d;
    }

    public final String d() {
        return this.f;
    }

    public final String e() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdSourceResponseInfo)) {
            return false;
        }
        AdSourceResponseInfo adSourceResponseInfo = (AdSourceResponseInfo) obj;
        return vz0.a(this.a, adSourceResponseInfo.a) && this.b == adSourceResponseInfo.b && vz0.a(this.c, adSourceResponseInfo.c) && vz0.a(this.d, adSourceResponseInfo.d) && vz0.a(this.e, adSourceResponseInfo.e) && vz0.a(this.f, adSourceResponseInfo.f) && vz0.a(this.g, adSourceResponseInfo.g) && vz0.a(this.h, adSourceResponseInfo.h);
    }

    public final String f() {
        return this.g;
    }

    public final long g() {
        return this.b;
    }

    public final String h() {
        return this.e;
    }

    public int hashCode() {
        int iHashCode = (Long.hashCode(this.b) + (this.a.hashCode() * 31)) * 31;
        MediationAdError mediationAdError = this.c;
        return this.h.hashCode() + r14.a(this.g, r14.a(this.f, r14.a(this.e, (this.d.hashCode() + ((iHashCode + (mediationAdError == null ? 0 : mediationAdError.hashCode())) * 31)) * 31, 31), 31), 31);
    }

    public String toString() {
        String json = new GsonBuilder().registerTypeAdapterFactory(new AndroidBundleTypeAdapterFactory()).setPrettyPrinting().serializeNulls().create().toJson(this);
        json.getClass();
        return json;
    }
}
