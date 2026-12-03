package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg;

import defpackage.s72;
import defpackage.zr3;
import java.io.EOFException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b implements h {
    public final g a = new g();
    public final long b;
    public final long c;
    public final l d;
    public int e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    public b(long j, long j2, l lVar, int i, long j3) {
        if (j < 0 || j2 <= j) {
            s72.a();
            throw null;
        }
        this.d = lVar;
        this.b = j;
        this.c = j2;
        if (i != j2 - j) {
            this.e = 0;
        } else {
            this.f = j3;
            this.e = 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d1  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) throws InterruptedException, com.fyber.inneractive.sdk.player.exoplayer2.r, EOFException {
        long j;
        g gVar;
        long j2;
        long jMin;
        long j3;
        long j4;
        int i;
        int i2 = this.e;
        long j5 = 0;
        if (i2 == 0) {
            j = 0;
            long j6 = bVar.c;
            this.g = j6;
            this.e = 1;
            long j7 = this.c - 65307;
            if (j7 > j6) {
                return j7;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        return -1L;
                    }
                    zr3.a();
                    return 0L;
                }
                long j8 = this.h;
                if (j8 == 0) {
                    i = 3;
                    j2 = 2;
                } else {
                    long j9 = this.i;
                    long j10 = this.j;
                    if (j9 == j10) {
                        j4 = this.k;
                    } else {
                        long j11 = bVar.c;
                        if (a(bVar, j10)) {
                            this.a.a(bVar, false);
                            bVar.e = 0;
                            g gVar2 = this.a;
                            long j12 = gVar2.b;
                            long j13 = j8 - j12;
                            int i3 = gVar2.d + gVar2.e;
                            if (j13 < 0 || j13 > 72000) {
                                if (j13 < 0) {
                                    this.j = j11;
                                    this.l = j12;
                                    j2 = 2;
                                } else {
                                    j2 = 2;
                                    long j14 = i3;
                                    long j15 = bVar.c + j14;
                                    this.i = j15;
                                    this.k = j12;
                                    if ((this.j - j15) + j14 < 100000) {
                                        bVar.a(i3);
                                        jMin = -(this.k + 2);
                                        j3 = 0;
                                    }
                                    if (jMin < j3) {
                                    }
                                }
                                long j16 = this.j;
                                long j17 = this.i;
                                long j18 = j16 - j17;
                                if (j18 < 100000) {
                                    this.j = j17;
                                    j3 = 0;
                                    jMin = j17;
                                } else {
                                    j3 = 0;
                                    jMin = Math.min(Math.max(((j18 * j13) / (this.l - this.k)) + (bVar.c - (i3 * (j13 <= 0 ? 2 : 1))), j17), this.j - 1);
                                }
                                if (jMin < j3) {
                                }
                            } else {
                                bVar.a(i3);
                                j4 = this.a.b;
                            }
                        } else {
                            jMin = this.i;
                            if (jMin == j11) {
                                uq0.a("No ogg page can be found.");
                                return 0L;
                            }
                            j3 = 0;
                            j2 = 2;
                            if (jMin < j3) {
                                return jMin;
                            }
                            long j19 = this.h;
                            j5 = -(jMin + j2);
                            this.a.a(bVar, false);
                            while (true) {
                                g gVar3 = this.a;
                                if (gVar3.b >= j19) {
                                    break;
                                }
                                bVar.a(gVar3.d + gVar3.e);
                                g gVar4 = this.a;
                                long j20 = gVar4.b;
                                gVar4.a(bVar, false);
                                j5 = j20;
                            }
                            bVar.e = 0;
                            i = 3;
                        }
                    }
                    jMin = -(j4 + 2);
                    j3 = 0;
                    j2 = 2;
                    if (jMin < j3) {
                    }
                }
                this.e = i;
                return -(j5 + j2);
            }
            j = 0;
        }
        if (!a(bVar, this.c)) {
            throw new EOFException();
        }
        g gVar5 = this.a;
        gVar5.a = 0;
        gVar5.b = j;
        gVar5.c = 0;
        gVar5.d = 0;
        gVar5.e = 0;
        while (true) {
            gVar = this.a;
            if ((gVar.a & 4) == 4 || bVar.c >= this.c) {
                break;
            }
            gVar.a(bVar, false);
            g gVar6 = this.a;
            bVar.a(gVar6.d + gVar6.e);
        }
        this.f = gVar.b;
        this.e = 3;
        return this.g;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.h
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.q b() {
        if (this.f != 0) {
            return new a(this);
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.h
    public final long c(long j) {
        int i = this.e;
        if (i != 3 && i != 2) {
            s72.a();
            return 0L;
        }
        long j2 = j == 0 ? 0L : (this.d.i * j) / 1000000;
        this.h = j2;
        this.e = 2;
        this.i = this.b;
        this.j = this.c;
        this.k = 0L;
        this.l = this.f;
        return j2;
    }

    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, long j) throws InterruptedException, EOFException {
        int i;
        long jMin = Math.min(j + 3, this.c);
        int i2 = 2048;
        byte[] bArr = new byte[2048];
        while (true) {
            long j2 = bVar.c;
            int i3 = 0;
            if (i2 + j2 > jMin && (i2 = (int) (jMin - j2)) < 4) {
                return false;
            }
            bVar.a(bArr, 0, i2, false);
            while (true) {
                i = i2 - 3;
                if (i3 < i) {
                    if (bArr[i3] == 79 && bArr[i3 + 1] == 103 && bArr[i3 + 2] == 103 && bArr[i3 + 3] == 83) {
                        bVar.a(i3);
                        return true;
                    }
                    i3++;
                }
            }
            bVar.a(i);
        }
    }
}
