package com.google.android.libraries.ads.mobile.sdk.common;

import defpackage.od4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class VideoOptions {
    public static final od4 d = new od4();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public boolean a = true;
        public boolean b;
        public boolean c;

        public final VideoOptions a() {
            return new VideoOptions(this.a, this.b, this.c, 0);
        }

        public final Builder b(boolean z) {
            this.c = z;
            return this;
        }

        public final Builder c(boolean z) {
            this.b = z;
            return this;
        }

        public final Builder d(boolean z) {
            this.a = z;
            return this;
        }
    }

    public VideoOptions(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean a() {
        return this.c;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.a;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public /* synthetic */ VideoOptions(boolean z, boolean z2, boolean z3, int i) {
        this(z, z2, z3);
    }
}
