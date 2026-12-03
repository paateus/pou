package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class PlayStoreSignals {

    @SerializedName("package_version")
    public String a;

    public PlayStoreSignals(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PlayStoreSignals) && vz0.a(this.a, ((PlayStoreSignals) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return "PlayStoreSignals(playStoreVersion=" + this.a + ")";
    }

    public PlayStoreSignals() {
        this(0);
    }

    public /* synthetic */ PlayStoreSignals(int i) {
        this((String) null);
    }
}
