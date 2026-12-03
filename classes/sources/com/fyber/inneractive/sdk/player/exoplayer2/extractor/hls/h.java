package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.b0;
import com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.q;
import com.fyber.inneractive.sdk.player.exoplayer2.util.v;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.unity3d.services.core.device.MimeTypes;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h extends com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.b {
    public static final AtomicInteger G = new AtomicInteger();
    public int A;
    public int B;
    public boolean C;
    public n D;
    public volatile boolean E;
    public volatile boolean F;
    public final int j;
    public final int k;
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a l;
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h m;
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.k n;
    public final boolean o;
    public final boolean p;
    public final v q;
    public final String r;
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.i s;
    public final boolean t;
    public final boolean u;
    public final List v;
    public final boolean w;
    public final com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n x;
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n y;
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.i z;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar2, com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a aVar, List list, int i, Object obj, long j, long j2, int i2, int i3, boolean z, v vVar, h hVar2, byte[] bArr, byte[] bArr2) {
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.h aVar2 = (bArr == null || bArr2 == null) ? hVar : new a(hVar, bArr, bArr2);
        super(i, i2, j, j2, aVar.b, aVar2, kVar, obj);
        this.k = i3;
        this.n = kVar2;
        this.l = aVar;
        this.v = list;
        this.p = z;
        this.q = vVar;
        this.o = aVar2 instanceof a;
        String lastPathSegment = kVar.a.getLastPathSegment();
        this.r = lastPathSegment;
        boolean z2 = true;
        boolean z3 = lastPathSegment.endsWith(".aac") || lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3") || lastPathSegment.endsWith(".mp3");
        this.w = z3;
        if (hVar2 != null) {
            this.x = hVar2.x;
            this.y = hVar2.y;
            this.s = hVar2.z;
            boolean z4 = hVar2.l != aVar;
            this.t = z4;
            if (hVar2.k == i3 && !z4) {
                z2 = false;
            }
            this.u = z2;
        } else {
            this.x = z3 ? new com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n() : null;
            this.y = z3 ? new com.fyber.inneractive.sdk.player.exoplayer2.util.n(10) : null;
            this.s = null;
            this.t = false;
            this.u = true;
        }
        this.m = hVar;
        this.j = G.getAndIncrement();
    }

    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.b bVarA;
        bVar.e = 0;
        if (!bVar.a(this.y.a, 0, 10, true)) {
            return -9223372036854775807L;
        }
        this.y.c(10);
        if (this.y.l() != com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n.b) {
            return -9223372036854775807L;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.y;
        nVar.e(nVar.b + 3);
        int i = this.y.i();
        int i2 = i + 10;
        if (i2 > this.y.a()) {
            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.y;
            byte[] bArr = nVar2.a;
            nVar2.c(i2);
            System.arraycopy(bArr, 0, this.y.a, 0, 10);
        }
        if (!bVar.a(this.y.a, 10, i, true) || (bVarA = this.x.a(i, this.y.a)) == null) {
            return -9223372036854775807L;
        }
        int length = bVarA.a.length;
        for (int i3 = 0; i3 < length; i3++) {
            com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.o oVar = bVarA.a[i3];
            if (oVar instanceof q) {
                q qVar = (q) oVar;
                if ("com.apple.streaming.transportStreamTimestamp".equals(qVar.b)) {
                    System.arraycopy(qVar.c, 0, this.y.a, 0, 8);
                    this.y.c(8);
                    return this.y.g();
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final void b() {
        this.E = true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a
    public final long c() {
        return this.B;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01eb A[Catch: all -> 0x01fa, TryCatch #2 {all -> 0x01fa, blocks: (B:127:0x01da, B:129:0x01eb, B:131:0x01f3, B:135:0x01fe, B:134:0x01fc, B:137:0x0206, B:146:0x0224, B:144:0x0219, B:145:0x0223, B:139:0x020d, B:141:0x0211), top: B:156:0x01da, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0206 A[Catch: all -> 0x01fa, TRY_LEAVE, TryCatch #2 {all -> 0x01fa, blocks: (B:127:0x01da, B:129:0x01eb, B:131:0x01f3, B:135:0x01fe, B:134:0x01fc, B:137:0x0206, B:146:0x0224, B:144:0x0219, B:145:0x0223, B:139:0x020d, B:141:0x0211), top: B:156:0x01da, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x020d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f2  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void load() {
        boolean z;
        boolean z2;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.i pVar;
        boolean z3;
        int i;
        String strA;
        String strA2;
        int iA = 0;
        if (this.z == null && !this.w) {
            if ("text/vtt".equals(this.l.b.f) || this.r.endsWith(".webvtt") || this.r.endsWith(".vtt")) {
                pVar = new p(this.c.y, this.q);
            } else {
                if (this.u) {
                    if (!this.r.endsWith(".mp4")) {
                        if (!this.r.startsWith(".m4", r0.length() - 4)) {
                            List list = this.v;
                            if (list != null) {
                                i = 48;
                            } else {
                                list = Collections.EMPTY_LIST;
                                i = 16;
                            }
                            String str = this.c.c;
                            if (!TextUtils.isEmpty(str)) {
                                if (str == null) {
                                    strA = null;
                                    if (!"audio/mp4a-latm".equals(strA)) {
                                        i |= 2;
                                    }
                                    if (str != null) {
                                        strA2 = null;
                                        if (!MimeTypes.VIDEO_H264.equals(strA2)) {
                                            i |= 4;
                                        }
                                    } else {
                                        for (String str2 : str.split(",")) {
                                            strA2 = com.fyber.inneractive.sdk.player.exoplayer2.util.i.a(str2);
                                            if (strA2 != null && MimeTypes.BASE_TYPE_VIDEO.equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(strA2))) {
                                                break;
                                            }
                                        }
                                        strA2 = null;
                                        if (!MimeTypes.VIDEO_H264.equals(strA2)) {
                                        }
                                    }
                                } else {
                                    for (String str3 : str.split(",")) {
                                        strA = com.fyber.inneractive.sdk.player.exoplayer2.util.i.a(str3);
                                        if (strA != null && MimeTypes.BASE_TYPE_AUDIO.equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(strA))) {
                                            break;
                                        }
                                    }
                                    strA = null;
                                    if (!"audio/mp4a-latm".equals(strA)) {
                                    }
                                    if (str != null) {
                                    }
                                }
                            }
                            b0 b0Var = new b0(2, this.q, new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.e(i, list));
                            z3 = true;
                            pVar = b0Var;
                        }
                    }
                    pVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4.m(this.q);
                } else {
                    pVar = this.s;
                    z3 = false;
                }
                if (z3) {
                    pVar.a(this.D);
                }
                this.z = pVar;
            }
            z3 = true;
            if (z3) {
            }
            this.z = pVar;
        }
        if (this.s != this.z && !this.C && (kVar = this.n) != null) {
            int i2 = this.A;
            int i3 = z.a;
            if (i2 != 0) {
                long j = kVar.d;
                long j2 = j == -1 ? -1L : j - i2;
                Uri uri = kVar.a;
                long j3 = i2 + kVar.c;
                kVar = new com.fyber.inneractive.sdk.player.exoplayer2.upstream.k(uri, j3, j3, j2, kVar.e, kVar.f);
            }
            try {
                com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar = this.m;
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.b(hVar, kVar.b, hVar.a(kVar));
                int iA2 = 0;
                while (iA2 == 0) {
                    try {
                        if (this.E) {
                            break;
                        } else {
                            iA2 = this.z.a(bVar, (com.fyber.inneractive.sdk.player.exoplayer2.extractor.o) null);
                        }
                    } finally {
                        this.A = (int) (bVar.c - this.n.b);
                    }
                }
                z.a(this.h);
                this.C = true;
            } finally {
            }
        }
        if (this.E) {
            return;
        }
        boolean z4 = this.o;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar2 = this.a;
        try {
            if (z4) {
                z = this.B != 0;
                z2 = this.p;
                v vVar = this.q;
                if (z2) {
                    synchronized (vVar) {
                        while (vVar.c == -9223372036854775807L) {
                            vVar.wait();
                        }
                    }
                } else if (vVar.a == Long.MAX_VALUE) {
                    vVar.c(this.f);
                }
                com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar2 = this.h;
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar2 = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.b(hVar2, kVar2.b, hVar2.a(kVar2));
                if (this.z == null) {
                    long jA = a(bVar2);
                    this.z = a(jA != -9223372036854775807L ? this.q.b(jA) : this.f);
                }
                if (z) {
                    bVar2.a(this.B);
                }
                while (iA == 0) {
                    try {
                        if (this.E) {
                            break;
                        } else {
                            iA = this.z.a(bVar2, (com.fyber.inneractive.sdk.player.exoplayer2.extractor.o) null);
                        }
                    } finally {
                        this.B = (int) (bVar2.c - this.a.b);
                    }
                }
                z.a(this.h);
                this.F = true;
                return;
            }
            int i4 = this.B;
            int i5 = z.a;
            if (i4 != 0) {
                long j4 = kVar2.d;
                long j5 = j4 != -1 ? j4 - i4 : -1L;
                Uri uri2 = kVar2.a;
                long j6 = i4 + kVar2.c;
                kVar2 = new com.fyber.inneractive.sdk.player.exoplayer2.upstream.k(uri2, j6, j6, j5, kVar2.e, kVar2.f);
            }
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar22 = this.h;
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar22 = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.b(hVar22, kVar2.b, hVar22.a(kVar2));
            if (this.z == null) {
            }
            if (z) {
            }
            while (iA == 0) {
            }
            z.a(this.h);
            this.F = true;
            return;
        } finally {
        }
        z2 = this.p;
        v vVar2 = this.q;
        if (z2) {
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final boolean a() {
        return this.E;
    }

    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.i a(long j) {
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.i aVar;
        if (this.r.endsWith(".aac")) {
            aVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.c(j);
        } else if (!this.r.endsWith(".ac3") && !this.r.endsWith(".ec3")) {
            if (this.r.endsWith(".mp3")) {
                aVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3.c(j);
            } else {
                on.a("Unkown extension for audio file: ", this.r);
                return null;
            }
        } else {
            aVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.a(j);
        }
        aVar.a(this.D);
        return aVar;
    }
}
