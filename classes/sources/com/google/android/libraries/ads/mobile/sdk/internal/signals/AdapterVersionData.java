package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdapterVersionData {

    @SerializedName("adapter_version")
    public final String a;

    @SerializedName("sdk_version")
    public final String b;

    public AdapterVersionData(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdapterVersionData)) {
            return false;
        }
        AdapterVersionData adapterVersionData = (AdapterVersionData) obj;
        return vz0.a(this.a, adapterVersionData.a) && vz0.a(this.b, adapterVersionData.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "AdapterVersionData(adapterVersion=" + this.a + ", sdkVersion=" + this.b + ")";
    }
}
