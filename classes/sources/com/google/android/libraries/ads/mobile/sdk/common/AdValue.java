package com.google.android.libraries.ads.mobile.sdk.common;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdValue {
    public final PrecisionType a;
    public final long b;
    public final String c;

    public AdValue(PrecisionType precisionType, long j, String str) {
        precisionType.getClass();
        str.getClass();
        this.a = precisionType;
        this.b = j;
        this.c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdValue)) {
            return false;
        }
        AdValue adValue = (AdValue) obj;
        return this.a == adValue.a && this.b == adValue.b && vz0.a(this.c, adValue.c);
    }

    public int hashCode() {
        return this.c.hashCode() + ((Long.hashCode(this.b) + (this.a.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "AdValue(precisionType=" + this.a + ", valueMicros=" + this.b + ", currencyCode=" + this.c + ")";
    }
}
