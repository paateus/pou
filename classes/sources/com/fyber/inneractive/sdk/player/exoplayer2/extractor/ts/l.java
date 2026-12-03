package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

import android.util.SparseArray;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l {
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.r a;
    public final boolean b;
    public final boolean c;
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.o f;
    public byte[] g;
    public int h;
    public int i;
    public long j;
    public long l;
    public long p;
    public long q;
    public boolean r;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public k m = new k();
    public k n = new k();
    public boolean k = false;
    public boolean o = false;

    public l(com.fyber.inneractive.sdk.player.exoplayer2.extractor.r rVar, boolean z, boolean z2) {
        this.a = rVar;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f = new com.fyber.inneractive.sdk.player.exoplayer2.util.o(bArr, 0, 0);
        k kVar = this.n;
        kVar.b = false;
        kVar.a = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(byte[] bArr, int i, int i2) {
        boolean zC;
        boolean zC2;
        boolean z;
        boolean z2;
        int iD;
        int i3;
        int iE;
        int iE2;
        int i4;
        if (this.k) {
            int i5 = i2 - i;
            byte[] bArr2 = this.g;
            int length = bArr2.length;
            int i6 = this.h + i5;
            if (length < i6) {
                this.g = Arrays.copyOf(bArr2, i6 * 2);
            }
            System.arraycopy(bArr, i, this.g, this.h, i5);
            int i7 = this.h + i5;
            this.h = i7;
            com.fyber.inneractive.sdk.player.exoplayer2.util.o oVar = this.f;
            oVar.a = this.g;
            int i8 = 0;
            oVar.c = 0;
            oVar.b = i7;
            oVar.d = 0;
            oVar.a();
            if (this.f.a(8)) {
                this.f.f();
                int iB = this.f.b(2);
                this.f.d(5);
                if (this.f.b()) {
                    this.f.d();
                    if (this.f.b()) {
                        int iD2 = this.f.d();
                        if (!this.c) {
                            this.k = false;
                            k kVar = this.n;
                            kVar.e = iD2;
                            kVar.b = true;
                            return;
                        }
                        if (this.f.b()) {
                            int iD3 = this.f.d();
                            if (this.e.indexOfKey(iD3) < 0) {
                                this.k = false;
                                return;
                            }
                            com.fyber.inneractive.sdk.player.exoplayer2.util.j jVar = (com.fyber.inneractive.sdk.player.exoplayer2.util.j) this.e.get(iD3);
                            com.fyber.inneractive.sdk.player.exoplayer2.util.k kVar2 = (com.fyber.inneractive.sdk.player.exoplayer2.util.k) this.d.get(jVar.a);
                            if (kVar2.e) {
                                if (!this.f.a(2)) {
                                    return;
                                } else {
                                    this.f.d(2);
                                }
                            }
                            if (this.f.a(kVar2.g)) {
                                int iB2 = this.f.b(kVar2.g);
                                if (kVar2.f) {
                                    zC = false;
                                    zC2 = false;
                                } else {
                                    if (!this.f.a(1)) {
                                        return;
                                    }
                                    zC = this.f.c();
                                    if (zC) {
                                        if (this.f.a(1)) {
                                            zC2 = this.f.c();
                                            z = true;
                                            z2 = this.i != 5;
                                            if (z2) {
                                                iD = 0;
                                            } else if (!this.f.b()) {
                                                return;
                                            } else {
                                                iD = this.f.d();
                                            }
                                            i3 = kVar2.h;
                                            if (i3 != 0) {
                                                if (!this.f.a(kVar2.i)) {
                                                    return;
                                                }
                                                int iB3 = this.f.b(kVar2.i);
                                                if (!jVar.b || zC) {
                                                    iE = 0;
                                                    i4 = iB3;
                                                    iE2 = 0;
                                                } else {
                                                    if (!this.f.b()) {
                                                        return;
                                                    }
                                                    iE = this.f.e();
                                                    i4 = iB3;
                                                    iE2 = 0;
                                                }
                                            } else if (i3 != 1 || kVar2.j) {
                                                iE = 0;
                                                iE2 = 0;
                                                i4 = 0;
                                            } else {
                                                if (!this.f.b()) {
                                                    return;
                                                }
                                                int iE3 = this.f.e();
                                                if (!jVar.b || zC) {
                                                    iE = 0;
                                                    i4 = 0;
                                                    i8 = iE3;
                                                    iE2 = 0;
                                                } else {
                                                    if (!this.f.b()) {
                                                        return;
                                                    }
                                                    i4 = 0;
                                                    i8 = iE3;
                                                    iE2 = this.f.e();
                                                    iE = 0;
                                                }
                                            }
                                            k kVar3 = this.n;
                                            kVar3.c = kVar2;
                                            kVar3.d = iB;
                                            kVar3.e = iD2;
                                            kVar3.f = iB2;
                                            kVar3.g = iD3;
                                            kVar3.h = zC;
                                            kVar3.i = z;
                                            kVar3.j = zC2;
                                            kVar3.k = z2;
                                            kVar3.l = iD;
                                            kVar3.m = i4;
                                            kVar3.n = iE;
                                            kVar3.o = i8;
                                            kVar3.p = iE2;
                                            kVar3.a = true;
                                            kVar3.b = true;
                                            this.k = false;
                                        }
                                        return;
                                    }
                                    zC2 = false;
                                }
                                z = zC2;
                                if (this.i != 5) {
                                }
                                if (z2) {
                                }
                                i3 = kVar2.h;
                                if (i3 != 0) {
                                }
                                k kVar32 = this.n;
                                kVar32.c = kVar2;
                                kVar32.d = iB;
                                kVar32.e = iD2;
                                kVar32.f = iB2;
                                kVar32.g = iD3;
                                kVar32.h = zC;
                                kVar32.i = z;
                                kVar32.j = zC2;
                                kVar32.k = z2;
                                kVar32.l = iD;
                                kVar32.m = i4;
                                kVar32.n = iE;
                                kVar32.o = i8;
                                kVar32.p = iE2;
                                kVar32.a = true;
                                kVar32.b = true;
                                this.k = false;
                            }
                        }
                    }
                }
            }
        }
    }
}
