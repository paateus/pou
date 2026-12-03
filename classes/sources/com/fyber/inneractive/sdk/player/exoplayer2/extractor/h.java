package com.fyber.inneractive.sdk.player.exoplayer2.extractor;

import java.io.EOFException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h implements r {
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final int a(b bVar, int i, boolean z) throws InterruptedException, EOFException {
        b bVar2;
        int iMin = Math.min(bVar.f, i);
        bVar.b(iMin);
        if (iMin == 0) {
            bVar2 = bVar;
            iMin = bVar2.a(b.g, 0, Math.min(i, 4096), 0, true);
        } else {
            bVar2 = bVar;
        }
        if (iMin != -1) {
            bVar2.c += iMin;
        }
        if (iMin != -1) {
            return iMin;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.o oVar) {
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final void a(int i, com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        nVar.e(nVar.b + i);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final void a(long j, int i, int i2, int i3, byte[] bArr) {
    }
}
