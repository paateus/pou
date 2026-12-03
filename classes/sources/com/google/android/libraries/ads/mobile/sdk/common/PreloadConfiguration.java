package com.google.android.libraries.ads.mobile.sdk.common;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class PreloadConfiguration {
    public final AdRequest a;
    public final Integer b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadConfiguration)) {
            return false;
        }
        PreloadConfiguration preloadConfiguration = (PreloadConfiguration) obj;
        return vz0.a(this.a, preloadConfiguration.a) && vz0.a(this.b, preloadConfiguration.b);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "PreloadConfiguration(request=" + this.a + ", bufferSize=" + this.b + ")";
    }
}
