package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4;

import defpackage.s72;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v {
    public final int a;
    public final long[] b;
    public final int[] c;
    public final int d;
    public final long[] e;
    public final int[] f;

    public v(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2) {
        if (iArr.length != jArr2.length) {
            s72.a();
            throw null;
        }
        if (jArr.length != jArr2.length) {
            s72.a();
            throw null;
        }
        if (iArr2.length != jArr2.length) {
            s72.a();
            throw null;
        }
        this.b = jArr;
        this.c = iArr;
        this.d = i;
        this.e = jArr2;
        this.f = iArr2;
        this.a = jArr.length;
    }
}
