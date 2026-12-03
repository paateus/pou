package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg;

import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import defpackage.z24;
import java.io.EOFException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g {
    public static final int h = z.a("OggS");
    public int a;
    public long b;
    public int c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n g = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(255);

    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, boolean z) throws com.fyber.inneractive.sdk.player.exoplayer2.r, EOFException {
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.g;
        nVar.b = 0;
        nVar.c = 0;
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        long j = bVar.b;
        if ((j != -1 && j - (bVar.c + bVar.e) < 27) || !bVar.a(nVar.a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        }
        if (this.g.k() != h) {
            if (z) {
                return false;
            }
            z24.a("expected OggS capture pattern at begin of page");
            return false;
        }
        if (this.g.j() != 0) {
            if (z) {
                return false;
            }
            z24.a("unsupported bit stream revision");
            return false;
        }
        this.a = this.g.j();
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.g;
        byte[] bArr = nVar2.a;
        int i = nVar2.b;
        nVar2.b = i + 1;
        nVar2.b = i + 2;
        nVar2.b = i + 3;
        long j2 = (bArr[i] & 255) | ((bArr[r4] & 255) << 8) | ((bArr[r9] & 255) << 16);
        nVar2.b = i + 4;
        long j3 = j2 | ((bArr[r10] & 255) << 24);
        nVar2.b = i + 5;
        long j4 = j3 | ((bArr[r9] & 255) << 32);
        nVar2.b = i + 6;
        long j5 = j4 | ((bArr[r10] & 255) << 40);
        nVar2.b = i + 7;
        nVar2.b = i + 8;
        this.b = j5 | ((bArr[r9] & 255) << 48) | ((255 & bArr[r10]) << 56);
        nVar2.e();
        this.g.e();
        this.g.e();
        int iJ = this.g.j();
        this.c = iJ;
        this.d = iJ + 27;
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = this.g;
        nVar3.b = 0;
        nVar3.c = 0;
        bVar.a(nVar3.a, 0, iJ, false);
        for (int i2 = 0; i2 < this.c; i2++) {
            this.f[i2] = this.g.j();
            this.e += this.f[i2];
        }
        return true;
    }
}
