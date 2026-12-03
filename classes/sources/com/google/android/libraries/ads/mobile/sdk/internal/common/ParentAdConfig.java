package com.google.android.libraries.ads.mobile.sdk.internal.common;

import android.os.Bundle;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import defpackage.eq3;
import defpackage.of4;
import defpackage.r14;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ParentAdConfig {

    @SerializedName("initial_ad_unit_id")
    public final String a;

    @SerializedName("ad_source_name")
    public final String b;

    @SerializedName("click_urls")
    public final List<String> c;

    @SerializedName("imp_urls")
    public final List<String> d;

    @SerializedName("manual_tracking_urls")
    public final List<String> e;

    @SerializedName("fill_urls")
    public final List<String> f;

    @SerializedName("video_start_urls")
    public final List<String> g;

    @SerializedName("video_reward_urls")
    public final List<String> h;

    @SerializedName("video_complete_urls")
    public final List<String> i;

    @SerializedName("is_closable_area_disabled")
    public final boolean j;

    @SerializedName("recursive_request_parameters")
    public final JsonObject k;

    @SerializedName("is_analytics_logging_enabled")
    public final boolean l;

    @SerializedName("rewards")
    public List<Bundle> m;

    @SerializedName("recursive_signal_collection")
    public final JsonArray n;

    public ParentAdConfig(String str, String str2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, boolean z, JsonObject jsonObject, boolean z2, List list, JsonArray jsonArray) {
        str.getClass();
        str2.getClass();
        arrayList.getClass();
        arrayList2.getClass();
        arrayList3.getClass();
        arrayList4.getClass();
        arrayList5.getClass();
        arrayList6.getClass();
        arrayList7.getClass();
        jsonObject.getClass();
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = arrayList4;
        this.g = arrayList5;
        this.h = arrayList6;
        this.i = arrayList7;
        this.j = z;
        this.k = jsonObject;
        this.l = z2;
        this.m = list;
        this.n = jsonArray;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParentAdConfig)) {
            return false;
        }
        ParentAdConfig parentAdConfig = (ParentAdConfig) obj;
        return vz0.a(this.a, parentAdConfig.a) && vz0.a(this.b, parentAdConfig.b) && vz0.a(this.c, parentAdConfig.c) && vz0.a(this.d, parentAdConfig.d) && vz0.a(this.e, parentAdConfig.e) && vz0.a(this.f, parentAdConfig.f) && vz0.a(this.g, parentAdConfig.g) && vz0.a(this.h, parentAdConfig.h) && vz0.a(this.i, parentAdConfig.i) && this.j == parentAdConfig.j && vz0.a(this.k, parentAdConfig.k) && this.l == parentAdConfig.l && vz0.a(this.m, parentAdConfig.m) && vz0.a(this.n, parentAdConfig.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = eq3.a(this.i, eq3.a(this.h, eq3.a(this.g, eq3.a(this.f, eq3.a(this.e, eq3.a(this.d, eq3.a(this.c, r14.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
        boolean z = this.j;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iA2 = of4.a(this.k, (iA + i) * 31, 31);
        boolean z2 = this.l;
        int i2 = (iA2 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        List<Bundle> list = this.m;
        int iHashCode = (i2 + (list == null ? 0 : list.hashCode())) * 31;
        JsonArray jsonArray = this.n;
        return iHashCode + (jsonArray != null ? jsonArray.hashCode() : 0);
    }

    public final String toString() {
        return "ParentAdConfig(innerAdUnitId=" + this.a + ", adSourceName=" + this.b + ", clickUrls=" + this.c + ", impressionUrls=" + this.d + ", manualTrackingUrls=" + this.e + ", fillUrls=" + this.f + ", videoStartUrls=" + this.g + ", videoRewardsUrls=" + this.h + ", videoCompleteUrls=" + this.i + ", isClosableAreaDisabled=" + this.j + ", recursiveRequestParameters=" + this.k + ", isAnalyticsLoggingEnabled=" + this.l + ", rewardsBundles=" + this.m + ", recursiveSignalCollectionConfig=" + this.n + ")";
    }
}
