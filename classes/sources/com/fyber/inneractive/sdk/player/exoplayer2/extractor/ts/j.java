package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j implements h {
    public static final double[] n = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r b;
    public boolean c;
    public long d;
    public final boolean[] e = new boolean[4];
    public final i f = new i();
    public boolean g;
    public long h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012c  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2;
        long j;
        int i3 = nVar.b;
        int i4 = nVar.c;
        byte[] bArr = nVar.a;
        int i5 = i4 - i3;
        this.h += i5;
        this.b.a(i5, nVar);
        int i6 = i3;
        while (true) {
            int iA = com.fyber.inneractive.sdk.player.exoplayer2.util.l.a(bArr, i3, i4, this.e);
            if (iA == i4) {
                break;
            }
            int i7 = iA + 3;
            boolean z2 = nVar.a[i7] & 255;
            if (!this.c) {
                int i8 = iA - i6;
                if (i8 > 0) {
                    i iVar = this.f;
                    if (iVar.a) {
                        byte[] bArr2 = iVar.d;
                        int length = bArr2.length;
                        int i9 = iVar.b + i8;
                        if (length < i9) {
                            iVar.d = Arrays.copyOf(bArr2, i9 * 2);
                        }
                        System.arraycopy(bArr, i6, iVar.d, iVar.b, i8);
                        iVar.b += i8;
                    }
                }
                int i10 = i8 < 0 ? -i8 : 0;
                i iVar2 = this.f;
                if (iVar2.a) {
                    if (iVar2.c == 0 && z2 == 181) {
                        iVar2.c = iVar2.b;
                    } else {
                        int i11 = iVar2.b - i10;
                        iVar2.b = i11;
                        iVar2.a = false;
                        String str = this.a;
                        byte[] bArrCopyOf = Arrays.copyOf(iVar2.d, i11);
                        int i12 = bArrCopyOf[4] & 255;
                        byte b = bArrCopyOf[5];
                        int i13 = (i12 << 4) | ((b & 255) >> 4);
                        int i14 = ((b & 15) << 8) | (bArrCopyOf[6] & 255);
                        int i15 = (bArrCopyOf[7] & 240) >> 4;
                        if (i15 == 2) {
                            f = i14 * 4;
                            i = i13 * 3;
                        } else if (i15 == 3) {
                            f = i14 * 16;
                            i = i13 * 9;
                        } else if (i15 != 4) {
                            f2 = 1.0f;
                            com.fyber.inneractive.sdk.player.exoplayer2.o oVarA = com.fyber.inneractive.sdk.player.exoplayer2.o.a(str, "video/mpeg2", -1, i13, i14, Collections.singletonList(bArrCopyOf), -1, f2, null, -1, null, null);
                            i2 = (bArrCopyOf[7] & 15) - 1;
                            if (i2 < 0) {
                                double[] dArr = n;
                                if (i2 < 8) {
                                    double d = dArr[i2];
                                    byte b2 = bArrCopyOf[iVar2.c + 9];
                                    int i16 = (b2 & 96) >> 5;
                                    if (i16 != (b2 & 31)) {
                                        d *= (i16 + 1.0d) / (r5 + 1);
                                    }
                                    j = (long) (1000000.0d / d);
                                } else {
                                    j = 0;
                                }
                                Pair pairCreate = Pair.create(oVarA, Long.valueOf(j));
                                this.b.a((com.fyber.inneractive.sdk.player.exoplayer2.o) pairCreate.first);
                                this.d = ((Long) pairCreate.second).longValue();
                                this.c = true;
                            }
                        } else {
                            f = i14 * 121;
                            i = i13 * 100;
                        }
                        f2 = f / i;
                        com.fyber.inneractive.sdk.player.exoplayer2.o oVarA2 = com.fyber.inneractive.sdk.player.exoplayer2.o.a(str, "video/mpeg2", -1, i13, i14, Collections.singletonList(bArrCopyOf), -1, f2, null, -1, null, null);
                        i2 = (bArrCopyOf[7] & 15) - 1;
                        if (i2 < 0) {
                        }
                    }
                } else if (z2 == 179) {
                    iVar2.a = true;
                }
            }
            if (this.c && (z2 == 184 || z2 == 0)) {
                int i17 = i4 - iA;
                if (this.g) {
                    this.b.a(this.m, this.k ? 1 : 0, ((int) (this.h - this.l)) - i17, i17, null);
                    z = false;
                    this.k = false;
                } else {
                    z = false;
                }
                if (z2 == 184) {
                    this.g = z;
                    this.k = true;
                } else {
                    this.m = this.j ? this.i : this.m + this.d;
                    this.l = this.h - i17;
                    this.j = false;
                    this.g = true;
                }
            }
            i6 = iA;
            i3 = i7;
        }
        if (this.c) {
            return;
        }
        i iVar3 = this.f;
        if (iVar3.a) {
            int i18 = i4 - i6;
            byte[] bArr3 = iVar3.d;
            int length2 = bArr3.length;
            int i19 = iVar3.b + i18;
            if (length2 < i19) {
                iVar3.d = Arrays.copyOf(bArr3, i19 * 2);
            }
            System.arraycopy(bArr, i6, iVar3.d, iVar3.b, i18);
            iVar3.b += i18;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar, e0 e0Var) {
        e0Var.a();
        e0Var.b();
        this.a = e0Var.e;
        e0Var.b();
        this.b = jVar.a(e0Var.d, 2);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(boolean z, long j) {
        boolean z2 = j != -9223372036854775807L;
        this.j = z2;
        if (z2) {
            this.i = j;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a() {
        com.fyber.inneractive.sdk.player.exoplayer2.util.l.a(this.e);
        i iVar = this.f;
        iVar.a = false;
        iVar.b = 0;
        iVar.c = 0;
        this.j = false;
        this.g = false;
        this.h = 0L;
    }
}
