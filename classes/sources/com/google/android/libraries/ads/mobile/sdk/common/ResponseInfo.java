package com.google.android.libraries.ads.mobile.sdk.common;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.internal.util.AndroidBundleTypeAdapterFactory;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ResponseInfo {

    @SerializedName("Mediation Adapter Class Name")
    private final String a;

    @SerializedName("Response ID")
    private final String b;

    @SerializedName("Response Extras")
    private final Bundle c;

    @SerializedName("Loaded Ad Source Response Info")
    private final AdSourceResponseInfo d;

    @SerializedName("Ad Source Responses")
    private final List<AdSourceResponseInfo> e;

    public ResponseInfo(String str, String str2, Bundle bundle, AdSourceResponseInfo adSourceResponseInfo, List list) {
        bundle.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = bundle;
        this.d = adSourceResponseInfo;
        this.e = list;
    }

    public final List a() {
        return this.e;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResponseInfo)) {
            return false;
        }
        ResponseInfo responseInfo = (ResponseInfo) obj;
        return vz0.a(this.a, responseInfo.a) && vz0.a(this.b, responseInfo.b) && vz0.a(this.c, responseInfo.c) && vz0.a(this.d, responseInfo.d) && vz0.a(this.e, responseInfo.e);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        AdSourceResponseInfo adSourceResponseInfo = this.d;
        return this.e.hashCode() + ((iHashCode2 + (adSourceResponseInfo != null ? adSourceResponseInfo.hashCode() : 0)) * 31);
    }

    public String toString() {
        String json = new GsonBuilder().registerTypeAdapterFactory(new AndroidBundleTypeAdapterFactory()).setPrettyPrinting().serializeNulls().create().toJson(this);
        json.getClass();
        return json;
    }
}
