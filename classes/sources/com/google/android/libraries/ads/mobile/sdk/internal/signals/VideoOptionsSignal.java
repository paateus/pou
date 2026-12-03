package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class VideoOptionsSignal {

    @SerializedName("startMuted")
    public boolean a;

    @SerializedName("clickToExpandRequested")
    public boolean b;

    @SerializedName("customControlsRequested")
    public boolean c;

    public VideoOptionsSignal(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoOptionsSignal)) {
            return false;
        }
        VideoOptionsSignal videoOptionsSignal = (VideoOptionsSignal) obj;
        return this.a == videoOptionsSignal.a && this.b == videoOptionsSignal.b && this.c == videoOptionsSignal.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r2 = this.b;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        boolean z2 = this.c;
        return i3 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public final String toString() {
        return "VideoOptionsSignal(startMuted=" + this.a + ", clickToExpandRequested=" + this.b + ", customControlsRequested=" + this.c + ")";
    }

    public VideoOptionsSignal() {
        this(0);
    }

    public /* synthetic */ VideoOptionsSignal(int i) {
        this(true, false, false);
    }
}
