package com.vungle.ads.internal.downloader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c {
    public final int a;
    public final Throwable b;
    public final int c;

    public c(int i, Throwable th, int i2) {
        th.getClass();
        this.a = i;
        this.b = th;
        this.c = i2;
    }

    public final Throwable a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("DownloadError(serverCode=");
        sbA.append(this.a);
        sbA.append(", reason=");
        sbA.append(this.c);
        sbA.append(", cause=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
