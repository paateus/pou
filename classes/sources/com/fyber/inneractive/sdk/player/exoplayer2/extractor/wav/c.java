package com.fyber.inneractive.sdk.player.exoplayer2.extractor.wav;

import com.fyber.inneractive.sdk.player.exoplayer2.util.n;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c {
    public final int a;
    public final long b;

    public c(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static c a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, n nVar) {
        bVar.a(nVar.a, 0, 8, false);
        nVar.e(0);
        return new c(nVar.b(), nVar.e());
    }
}
