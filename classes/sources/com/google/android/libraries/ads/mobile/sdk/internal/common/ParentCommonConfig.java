package com.google.android.libraries.ads.mobile.sdk.internal.common;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import defpackage.r14;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ParentCommonConfig {

    @SerializedName("nofill_urls")
    public final List<String> a;

    @SerializedName("refresh_interval")
    public final long b;

    @SerializedName("gws_query_id")
    public final String c;

    @SerializedName("response_info_extras")
    public final JsonObject d;

    public ParentCommonConfig(ArrayList arrayList, long j, String str, JsonObject jsonObject) {
        arrayList.getClass();
        str.getClass();
        jsonObject.getClass();
        this.a = arrayList;
        this.b = j;
        this.c = str;
        this.d = jsonObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParentCommonConfig)) {
            return false;
        }
        ParentCommonConfig parentCommonConfig = (ParentCommonConfig) obj;
        return vz0.a(this.a, parentCommonConfig.a) && this.b == parentCommonConfig.b && vz0.a(this.c, parentCommonConfig.c) && vz0.a(this.d, parentCommonConfig.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + r14.a(this.c, (Long.hashCode(this.b) + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "ParentCommonConfig(noFillUrls=" + this.a + ", refreshIntervalInSeconds=" + this.b + ", gwsQueryId=" + this.c + ", responseInfoExtras=" + this.d + ")";
    }
}
