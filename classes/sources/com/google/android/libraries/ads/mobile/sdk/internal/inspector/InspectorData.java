package com.google.android.libraries.ads.mobile.sdk.internal.inspector;

import android.os.Build;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import defpackage.of4;
import defpackage.r14;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class InspectorData {

    @SerializedName("appInfo")
    public final JsonObject a;

    @SerializedName("sdkVersion")
    public final String b;

    @SerializedName("gesture")
    public final String c;

    @SerializedName("isGamRegisteredTestDevice")
    public final boolean d;

    @SerializedName("isSimulator")
    public final boolean e;

    @SerializedName("adapters")
    public final JsonArray f;

    @SerializedName("networkExtras")
    public final String g;

    @SerializedName("serverData")
    public final JsonObject h;

    @SerializedName("cld")
    public final JsonObject i;

    @SerializedName("uiStorage")
    public final JsonObject j;

    @SerializedName("userDisk")
    public final JsonObject k;

    @SerializedName("openAction")
    public final String l;

    @SerializedName("adSlots")
    public final JsonObject m;

    @SerializedName("applicationVolume")
    public final float n;

    @SerializedName("applicationMuted")
    public final boolean o;

    @SerializedName("maxAdContentRating")
    public final String p;

    @SerializedName("publisherFirstPartyIdEnabled")
    public final int q;

    @SerializedName("privacy")
    public final JsonObject r;

    @SerializedName("plugin")
    public final String s;

    @SerializedName("internalSdkVersion")
    public final String t;

    @SerializedName("decagonVersion")
    public final String u;

    @SerializedName("platform")
    public final String v;

    @SerializedName("osVersion")
    public final String w;

    public InspectorData(JsonObject jsonObject, String str, String str2, boolean z, boolean z2, JsonArray jsonArray, String str3, JsonObject jsonObject2, JsonObject jsonObject3, JsonObject jsonObject4, JsonObject jsonObject5, String str4, JsonObject jsonObject6, float f, boolean z3, String str5, int i, JsonObject jsonObject7, String str6) {
        jsonObject.getClass();
        str.getClass();
        str2.getClass();
        jsonArray.getClass();
        str3.getClass();
        jsonObject2.getClass();
        jsonObject3.getClass();
        jsonObject4.getClass();
        jsonObject5.getClass();
        str4.getClass();
        jsonObject6.getClass();
        str5.getClass();
        jsonObject7.getClass();
        str6.getClass();
        this.a = jsonObject;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = z2;
        this.f = jsonArray;
        this.g = str3;
        this.h = jsonObject2;
        this.i = jsonObject3;
        this.j = jsonObject4;
        this.k = jsonObject5;
        this.l = str4;
        this.m = jsonObject6;
        this.n = f;
        this.o = z3;
        this.p = str5;
        this.q = i;
        this.r = jsonObject7;
        this.s = str6;
        this.t = str;
        this.u = str;
        this.v = "ANDROID";
        String str7 = Build.VERSION.RELEASE;
        str7.getClass();
        this.w = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InspectorData)) {
            return false;
        }
        InspectorData inspectorData = (InspectorData) obj;
        return vz0.a(this.a, inspectorData.a) && vz0.a(this.b, inspectorData.b) && vz0.a(this.c, inspectorData.c) && this.d == inspectorData.d && this.e == inspectorData.e && vz0.a(this.f, inspectorData.f) && vz0.a(this.g, inspectorData.g) && vz0.a(this.h, inspectorData.h) && vz0.a(this.i, inspectorData.i) && vz0.a(this.j, inspectorData.j) && vz0.a(this.k, inspectorData.k) && vz0.a(this.l, inspectorData.l) && vz0.a(this.m, inspectorData.m) && Float.compare(this.n, inspectorData.n) == 0 && this.o == inspectorData.o && vz0.a(this.p, inspectorData.p) && this.q == inspectorData.q && vz0.a(this.r, inspectorData.r) && vz0.a(this.s, inspectorData.s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = r14.a(this.c, r14.a(this.b, this.a.hashCode() * 31, 31), 31);
        boolean z = this.d;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iA + i) * 31;
        boolean z2 = this.e;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int iHashCode = (Float.hashCode(this.n) + of4.a(this.m, r14.a(this.l, of4.a(this.k, of4.a(this.j, of4.a(this.i, of4.a(this.h, r14.a(this.g, (this.f.hashCode() + ((i2 + i3) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31)) * 31;
        boolean z3 = this.o;
        return this.s.hashCode() + of4.a(this.r, ud4.a(this.q, r14.a(this.p, (iHashCode + (z3 ? 1 : z3 ? 1 : 0)) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "InspectorData(appInfo=" + this.a + ", sdkVersion=" + this.b + ", gesture=" + this.c + ", isGamRegisteredTestDevice=" + this.d + ", isSimulator=" + this.e + ", adapterData=" + this.f + ", networkExtras=" + this.g + ", serverData=" + this.h + ", cldData=" + this.i + ", uiStorage=" + this.j + ", userStorage=" + this.k + ", openAction=" + this.l + ", adSlotData=" + this.m + ", applicationVolume=" + this.n + ", applicationMuted=" + this.o + ", maxAdContentRating=" + this.p + ", publisherFirstPartyIdEnabled=" + this.q + ", privacy=" + this.r + ", plugin=" + this.s + ")";
    }
}
