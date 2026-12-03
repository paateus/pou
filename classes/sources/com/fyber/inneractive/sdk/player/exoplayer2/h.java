package com.fyber.inneractive.sdk.player.exoplayer2;

import android.util.Log;
import com.fyber.inneractive.sdk.player.exoplayer2.source.z;
import defpackage.zr3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h {
    public final com.fyber.inneractive.sdk.player.exoplayer2.source.s a;
    public final Object b;
    public final com.fyber.inneractive.sdk.player.exoplayer2.source.v[] c;
    public final boolean[] d;
    public final long e;
    public int f;
    public long g;
    public boolean h;
    public boolean i;
    public boolean j;
    public h k;
    public boolean l;
    public com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j m;
    public final a[] n;
    public final a[] o;
    public final com.fyber.inneractive.sdk.player.exoplayer2.trackselection.i p;
    public final c q;
    public final com.fyber.inneractive.sdk.player.exoplayer2.source.u r;
    public com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j s;

    public h(a[] aVarArr, a[] aVarArr2, long j, com.fyber.inneractive.sdk.player.exoplayer2.trackselection.i iVar, c cVar, com.fyber.inneractive.sdk.player.exoplayer2.source.u uVar, Object obj, int i, boolean z, long j2) {
        this.n = aVarArr;
        this.o = aVarArr2;
        this.e = j;
        this.p = iVar;
        this.q = cVar;
        this.r = uVar;
        obj.getClass();
        this.b = obj;
        this.f = i;
        this.h = z;
        this.g = j2;
        this.c = new com.fyber.inneractive.sdk.player.exoplayer2.source.v[aVarArr.length];
        this.d = new boolean[aVarArr.length];
        this.a = uVar.a(i, cVar.a, j2);
    }

    public final long a(long j, boolean z, boolean[] zArr) {
        int i;
        com.fyber.inneractive.sdk.player.exoplayer2.trackselection.h hVar = this.m.b;
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= hVar.a) {
                break;
            }
            boolean[] zArr2 = this.d;
            if (z || !this.m.a(this.s, i2)) {
                z2 = false;
            }
            zArr2[i2] = z2;
            i2++;
        }
        long jA = this.a.a((com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b[]) hVar.b.clone(), this.d, this.c, zArr, j);
        this.s = this.m;
        this.j = false;
        int i3 = 0;
        while (true) {
            com.fyber.inneractive.sdk.player.exoplayer2.source.v[] vVarArr = this.c;
            if (i3 >= vVarArr.length) {
                c cVar = this.q;
                a[] aVarArr = this.n;
                z zVar = this.m.a;
                cVar.f = 0;
                for (int i4 = 0; i4 < aVarArr.length; i4++) {
                    if (hVar.b[i4] != null) {
                        int i5 = cVar.f;
                        int i6 = aVarArr[i4].a;
                        int i7 = com.fyber.inneractive.sdk.player.exoplayer2.util.z.a;
                        if (i6 == 0) {
                            i = 16777216;
                        } else if (i6 == 1) {
                            i = 3538944;
                        } else if (i6 == 2) {
                            i = 13107200;
                        } else {
                            if (i6 != 3 && i6 != 4) {
                                zr3.a();
                                return 0L;
                            }
                            i = 131072;
                        }
                        cVar.f = i5 + i;
                    }
                }
                cVar.a.a(cVar.f);
                return jA;
            }
            com.fyber.inneractive.sdk.player.exoplayer2.source.v vVar = vVarArr[i3];
            com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b[] bVarArr = hVar.b;
            if (vVar != null) {
                if (bVarArr[i3] == null) {
                    zr3.a();
                    return 0L;
                }
                this.j = true;
            } else if (bVarArr[i3] != null) {
                zr3.a();
                return 0L;
            }
            i3++;
        }
    }

    public final void a() {
        try {
            this.r.a(this.a);
        } catch (RuntimeException e) {
            Log.e("ExoPlayerImplInternal", "Period release failed.", e);
        }
    }
}
