package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdSizeBundle {

    @SerializedName("width")
    public final int a;

    @SerializedName("height")
    public final int b;

    @SerializedName("is_fluid_height")
    public final boolean c;

    public AdSizeBundle(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdSizeBundle)) {
            return false;
        }
        AdSizeBundle adSizeBundle = (AdSizeBundle) obj;
        return this.a == adSizeBundle.a && this.b == adSizeBundle.b && this.c == adSizeBundle.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = ud4.a(this.b, Integer.hashCode(this.a) * 31, 31);
        boolean z = this.c;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iA + i;
    }

    public final String toString() {
        return "AdSizeBundle(width=" + this.a + ", height=" + this.b + ", isFluid=" + this.c + ")";
    }
}
