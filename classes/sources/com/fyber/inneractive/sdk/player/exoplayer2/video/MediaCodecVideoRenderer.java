package com.fyber.inneractive.sdk.player.exoplayer2.video;

import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.fyber.inneractive.sdk.player.exoplayer2.decoder.DecoderCounters;
import com.fyber.inneractive.sdk.player.exoplayer2.util.w;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.fyber.inneractive.sdk.player.exoplayer2.video.VideoRendererEventListener;
import com.unity3d.services.core.device.MimeTypes;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class MediaCodecVideoRenderer extends com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c {
    public static final int[] q0 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public final h P;
    public final VideoRendererEventListener.EventDispatcher Q;
    public final long R;
    public final int S;
    public final boolean T;
    public com.fyber.inneractive.sdk.player.exoplayer2.o[] U;
    public e V;
    public Surface W;
    public int X;
    public boolean Y;
    public long Z;
    public long a0;
    public int b0;
    public int c0;
    public int d0;
    public float e0;
    public int f0;
    public int g0;
    public int h0;
    public float i0;
    public int j0;
    public int k0;
    public int l0;
    public float m0;
    public boolean n0;
    public int o0;
    public f p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCodecVideoRenderer(Handler handler, VideoRendererEventListener videoRendererEventListener) {
        super(2, false);
        boolean z = false;
        this.R = 5000L;
        this.S = -1;
        this.P = new h();
        this.Q = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        if (z.a <= 22 && "foster".equals(z.b) && "NVIDIA".equals(z.c)) {
            z = true;
        }
        this.T = z;
        this.Z = -9223372036854775807L;
        this.f0 = -1;
        this.g0 = -1;
        this.i0 = -1.0f;
        this.e0 = -1.0f;
        this.X = 1;
        this.j0 = -1;
        this.k0 = -1;
        this.m0 = -1.0f;
        this.l0 = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018c  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, long j3, boolean z) throws InterruptedException {
        String str;
        long j4;
        long j5;
        g gVar;
        long j6;
        long j7;
        long j8;
        if (z) {
            w.a("skipVideoBuffer");
            mediaCodec.releaseOutputBuffer(i, false);
            w.a();
            this.N.skippedOutputBufferCount++;
            return true;
        }
        if (!this.Y) {
            if (z.a >= 21) {
                long jNanoTime = System.nanoTime();
                s();
                w.a("releaseOutputBuffer");
                mediaCodec.releaseOutputBuffer(i, jNanoTime);
                w.a();
                this.N.renderedOutputBufferCount++;
                this.c0 = 0;
                if (!this.Y) {
                    this.Y = true;
                    this.Q.renderedFirstFrame(this.W);
                }
            } else {
                s();
                w.a("releaseOutputBuffer");
                mediaCodec.releaseOutputBuffer(i, true);
                w.a();
                this.N.renderedOutputBufferCount++;
                this.c0 = 0;
                if (!this.Y) {
                    this.Y = true;
                    this.Q.renderedFirstFrame(this.W);
                }
            }
            return true;
        }
        if (this.c != 2) {
            return false;
        }
        long jElapsedRealtime = (j3 - j) - ((SystemClock.elapsedRealtime() * 1000) - j2);
        long jNanoTime2 = System.nanoTime();
        long j9 = (jElapsedRealtime * 1000) + jNanoTime2;
        h hVar = this.P;
        long j10 = j3 * 1000;
        if (hVar.h) {
            if (j3 != hVar.e) {
                hVar.k++;
                hVar.f = hVar.g;
            }
            long j11 = hVar.k;
            str = "releaseOutputBuffer";
            long j12 = hVar.j;
            if (j11 >= 6) {
                long j13 = hVar.f + ((j10 - j12) / j11);
                if (Math.abs((j9 - hVar.i) - (j13 - j12)) <= 20000000) {
                    j4 = (hVar.i + j13) - hVar.j;
                    j5 = j13;
                    if (!hVar.h) {
                        hVar.j = j10;
                        hVar.i = j9;
                        hVar.k = 0L;
                        hVar.h = true;
                    }
                    hVar.e = j3;
                    hVar.g = j5;
                    gVar = hVar.a;
                    if (gVar != null && gVar.a != 0) {
                        long j14 = hVar.a.a;
                        long j15 = hVar.c;
                        j7 = (((j4 - j14) / j15) * j15) + j14;
                        if (j4 > j7) {
                            j8 = j7 - j15;
                        } else {
                            j8 = j7;
                            j7 = j15 + j7;
                        }
                        if (j7 - j4 >= j4 - j8) {
                            j7 = j8;
                        }
                        j4 = j7 - hVar.d;
                    }
                    long j16 = j4;
                    j6 = (j16 - jNanoTime2) / 1000;
                    if (j6 >= -30000) {
                        w.a("dropVideoBuffer");
                        mediaCodec.releaseOutputBuffer(i, false);
                        w.a();
                        DecoderCounters decoderCounters = this.N;
                        decoderCounters.droppedOutputBufferCount++;
                        this.b0++;
                        int i2 = this.c0 + 1;
                        this.c0 = i2;
                        decoderCounters.maxConsecutiveDroppedOutputBufferCount = Math.max(i2, decoderCounters.maxConsecutiveDroppedOutputBufferCount);
                        int i3 = this.b0;
                        if (i3 != this.S || i3 <= 0) {
                            return true;
                        }
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        this.Q.droppedFrames(this.b0, jElapsedRealtime2 - this.a0);
                        this.b0 = 0;
                        this.a0 = jElapsedRealtime2;
                        return true;
                    }
                    if (z.a >= 21) {
                        if (j6 >= 50000) {
                            return false;
                        }
                        s();
                        w.a(str);
                        mediaCodec.releaseOutputBuffer(i, j16);
                        w.a();
                        this.N.renderedOutputBufferCount++;
                        this.c0 = 0;
                        if (!this.Y) {
                            this.Y = true;
                            this.Q.renderedFirstFrame(this.W);
                        }
                        return true;
                    }
                    if (j6 >= 30000) {
                        return false;
                    }
                    if (j6 > 11000) {
                        try {
                            Thread.sleep((j6 - 10000) / 1000);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    s();
                    w.a(str);
                    mediaCodec.releaseOutputBuffer(i, true);
                    w.a();
                    this.N.renderedOutputBufferCount++;
                    this.c0 = 0;
                    if (!this.Y) {
                        this.Y = true;
                        this.Q.renderedFirstFrame(this.W);
                    }
                    return true;
                }
                hVar.h = false;
            } else {
                if (Math.abs((j9 - hVar.i) - (j10 - j12)) > 20000000) {
                    hVar.h = false;
                }
            }
        } else {
            str = "releaseOutputBuffer";
        }
        j5 = j10;
        j4 = j9;
        if (!hVar.h) {
        }
        hVar.e = j3;
        hVar.g = j5;
        gVar = hVar.a;
        if (gVar != null) {
            long j142 = hVar.a.a;
            long j152 = hVar.c;
            j7 = (((j4 - j142) / j152) * j152) + j142;
            if (j4 > j7) {
            }
            if (j7 - j4 >= j4 - j8) {
            }
            j4 = j7 - hVar.d;
        }
        long j162 = j4;
        j6 = (j162 - jNanoTime2) / 1000;
        if (j6 >= -30000) {
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final int b(com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.d dVar, com.fyber.inneractive.sdk.player.exoplayer2.o oVar) {
        boolean z;
        int i;
        int i2;
        String str = oVar.f;
        if (!MimeTypes.BASE_TYPE_VIDEO.equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(str))) {
            return 0;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar2 = oVar.i;
        if (dVar2 != null) {
            z = false;
            for (int i3 = 0; i3 < dVar2.c; i3++) {
                z |= dVar2.a[i3].e;
            }
        } else {
            z = false;
        }
        dVar.getClass();
        com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.a aVarA = com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.j.a(z, str);
        if (aVarA == null) {
            return 1;
        }
        boolean zA = aVarA.a(oVar.c);
        if (zA && (i = oVar.j) > 0 && (i2 = oVar.k) > 0) {
            if (z.a >= 21) {
                zA = aVarA.a(i, i2, oVar.l);
            } else {
                boolean z2 = i * i2 <= com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.j.a();
                if (!z2) {
                    Log.d("MediaCodecVideoRenderer", "FalseCheck [legacyFrameSize, " + oVar.j + "x" + oVar.k + "] [" + z.e + "]");
                }
                zA = z2;
            }
        }
        return (zA ? 3 : 2) | (aVarA.b ? 8 : 4) | (aVarA.c ? 16 : 0);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c, com.fyber.inneractive.sdk.player.exoplayer2.a
    public final boolean f() {
        if ((this.Y || super.q()) && super.f()) {
            this.Z = -9223372036854775807L;
            return true;
        }
        if (this.Z == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.Z) {
            return true;
        }
        this.Z = -9223372036854775807L;
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void g() {
        this.f0 = -1;
        this.g0 = -1;
        this.i0 = -1.0f;
        this.e0 = -1.0f;
        this.j0 = -1;
        this.k0 = -1;
        this.m0 = -1.0f;
        this.l0 = -1;
        r();
        h hVar = this.P;
        if (hVar.b) {
            hVar.a.b.sendEmptyMessage(2);
        }
        this.p0 = null;
        try {
            this.n = null;
            o();
        } finally {
            this.N.ensureUpdated();
            this.Q.disabled(this.N);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void h() {
        DecoderCounters decoderCounters = new DecoderCounters();
        this.N = decoderCounters;
        int i = this.b.a;
        this.o0 = i;
        this.n0 = i != 0;
        this.Q.enabled(decoderCounters);
        h hVar = this.P;
        hVar.h = false;
        if (hVar.b) {
            hVar.a.b.sendEmptyMessage(1);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void i() {
        this.b0 = 0;
        this.a0 = SystemClock.elapsedRealtime();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void j() {
        this.Z = -9223372036854775807L;
        if (this.b0 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.Q.droppedFrames(this.b0, jElapsedRealtime - this.a0);
            this.b0 = 0;
            this.a0 = jElapsedRealtime;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final void m() {
        if (z.a >= 23 || !this.n0 || this.Y) {
            return;
        }
        this.Y = true;
        this.Q.renderedFirstFrame(this.W);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final boolean q() {
        Surface surface;
        return super.q() && (surface = this.W) != null && surface.isValid();
    }

    public final void r() {
        MediaCodec mediaCodec;
        this.Y = false;
        if (z.a < 23 || !this.n0 || (mediaCodec = this.o) == null) {
            return;
        }
        this.p0 = new f(this, mediaCodec);
    }

    public final void s() {
        int i = this.f0;
        if (i == -1 && this.g0 == -1) {
            return;
        }
        if (this.j0 == i && this.k0 == this.g0 && this.l0 == this.h0 && this.m0 == this.i0) {
            return;
        }
        this.Q.videoSizeChanged(i, this.g0, this.h0, this.i0);
        this.j0 = this.f0;
        this.k0 = this.g0;
        this.l0 = this.h0;
        this.m0 = this.i0;
    }

    public static boolean b(boolean z, com.fyber.inneractive.sdk.player.exoplayer2.o oVar, com.fyber.inneractive.sdk.player.exoplayer2.o oVar2) {
        if (oVar.f.equals(oVar2.f)) {
            int i = oVar.m;
            if (i == -1) {
                i = 0;
            }
            int i2 = oVar2.m;
            if (i2 == -1) {
                i2 = 0;
            }
            if (i == i2) {
                if (z) {
                    return true;
                }
                if (oVar.j == oVar2.j && oVar.k == oVar2.k) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c, com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void a(boolean z, long j) throws com.fyber.inneractive.sdk.player.exoplayer2.d {
        super.a(z, j);
        r();
        this.c0 = 0;
        if (z) {
            this.Z = this.R > 0 ? SystemClock.elapsedRealtime() + this.R : -9223372036854775807L;
        } else {
            this.Z = -9223372036854775807L;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void a(int i, Object obj) throws com.fyber.inneractive.sdk.player.exoplayer2.d {
        if (i != 1) {
            if (i == 4) {
                int iIntValue = ((Integer) obj).intValue();
                this.X = iIntValue;
                MediaCodec mediaCodec = this.o;
                if (mediaCodec != null) {
                    mediaCodec.setVideoScalingMode(iIntValue);
                    return;
                }
                return;
            }
            return;
        }
        Surface surface = (Surface) obj;
        if (this.W == surface) {
            if (surface != null) {
                int i2 = this.j0;
                if (i2 != -1 || this.k0 != -1) {
                    this.Q.videoSizeChanged(i2, this.k0, this.l0, this.m0);
                }
                if (this.Y) {
                    this.Q.renderedFirstFrame(this.W);
                    return;
                }
                return;
            }
            return;
        }
        this.W = surface;
        int i3 = this.c;
        if (i3 == 1 || i3 == 2) {
            MediaCodec mediaCodec2 = this.o;
            if (z.a >= 23 && mediaCodec2 != null && surface != null) {
                mediaCodec2.setOutputSurface(surface);
            } else {
                o();
                l();
            }
        }
        if (surface != null) {
            int i4 = this.j0;
            if (i4 != -1 || this.k0 != -1) {
                this.Q.videoSizeChanged(i4, this.k0, this.l0, this.m0);
            }
            r();
            if (i3 == 2) {
                this.Z = this.R > 0 ? SystemClock.elapsedRealtime() + this.R : -9223372036854775807L;
                return;
            }
            return;
        }
        this.j0 = -1;
        this.k0 = -1;
        this.m0 = -1.0f;
        this.l0 = -1;
        r();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.a aVar, MediaCodec mediaCodec, com.fyber.inneractive.sdk.player.exoplayer2.o oVar) {
        e eVar;
        Point point;
        float f;
        boolean z;
        int i;
        int i2;
        com.fyber.inneractive.sdk.player.exoplayer2.o[] oVarArr = this.U;
        int iMax = oVar.j;
        int iMax2 = oVar.k;
        int iMax3 = oVar.g;
        if (iMax3 == -1) {
            iMax3 = a(oVar.f, iMax, iMax2);
        }
        if (oVarArr.length == 1) {
            eVar = new e(iMax, iMax2, iMax3);
        } else {
            boolean z2 = false;
            for (com.fyber.inneractive.sdk.player.exoplayer2.o oVar2 : oVarArr) {
                if (b(aVar.b, oVar, oVar2)) {
                    int i3 = oVar2.j;
                    z2 |= i3 == -1 || oVar2.k == -1;
                    iMax = Math.max(iMax, i3);
                    iMax2 = Math.max(iMax2, oVar2.k);
                    int iA = oVar2.g;
                    if (iA == -1) {
                        iA = a(oVar2.f, oVar2.j, oVar2.k);
                    }
                    iMax3 = Math.max(iMax3, iA);
                }
            }
            if (z2) {
                Log.w("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                int i4 = oVar.k;
                int i5 = oVar.j;
                boolean z3 = i4 > i5;
                int i6 = z3 ? i4 : i5;
                if (z3) {
                    i4 = i5;
                }
                float f2 = i4 / i6;
                int[] iArr = q0;
                int i7 = 0;
                while (i7 < 9) {
                    int i8 = iArr[i7];
                    int i9 = i7;
                    int i10 = (int) (i8 * f2);
                    if (i8 <= i6 || i10 <= i4) {
                        break;
                    }
                    int i11 = i4;
                    if (z.a >= 21) {
                        point = aVar.a(z3 ? i10 : i8, z3 ? i8 : i10);
                        f = f2;
                        z = z3;
                        i = i6;
                        if (aVar.a(point.x, point.y, oVar.l)) {
                            break;
                        }
                        i7 = i9 + 1;
                        i4 = i11;
                        f2 = f;
                        z3 = z;
                        i6 = i;
                    } else {
                        f = f2;
                        z = z3;
                        i = i6;
                        int i12 = ((i8 + 15) / 16) * 16;
                        int i13 = ((i10 + 15) / 16) * 16;
                        if (i12 * i13 <= com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.j.a()) {
                            int i14 = z ? i13 : i12;
                            if (!z) {
                                i12 = i13;
                            }
                            point = new Point(i14, i12);
                        } else {
                            i7 = i9 + 1;
                            i4 = i11;
                            f2 = f;
                            z3 = z;
                            i6 = i;
                        }
                    }
                }
                point = null;
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    iMax3 = Math.max(iMax3, a(oVar.f, iMax, iMax2));
                    Log.w("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                }
            }
            eVar = new e(iMax, iMax2, iMax3);
        }
        this.V = eVar;
        boolean z4 = this.T;
        int i15 = this.o0;
        MediaFormat mediaFormatA = oVar.a();
        mediaFormatA.setInteger("max-width", eVar.a);
        mediaFormatA.setInteger("max-height", eVar.b);
        int i16 = eVar.c;
        if (i16 != -1) {
            mediaFormatA.setInteger("max-input-size", i16);
        }
        if (z4) {
            i2 = 0;
            mediaFormatA.setInteger("auto-frc", 0);
        } else {
            i2 = 0;
        }
        if (i15 != 0) {
            mediaFormatA.setFeatureEnabled("tunneled-playback", true);
            mediaFormatA.setInteger("audio-session-id", i15);
        }
        mediaCodec.configure(mediaFormatA, this.W, (MediaCrypto) null, i2);
        if (z.a < 23 || !this.n0) {
            return;
        }
        this.p0 = new f(this, mediaCodec);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final void a(String str, long j, long j2) {
        this.Q.decoderInitialized(str, j, j2);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.o oVar) throws com.fyber.inneractive.sdk.player.exoplayer2.d {
        super.a(oVar);
        this.Q.inputFormatChanged(oVar);
        float f = oVar.n;
        if (f == -1.0f) {
            f = 1.0f;
        }
        this.e0 = f;
        int i = oVar.m;
        if (i == -1) {
            i = 0;
        }
        this.d0 = i;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        if (z) {
            integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        this.f0 = integer;
        if (z) {
            integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            integer2 = mediaFormat.getInteger("height");
        }
        this.g0 = integer2;
        float f = this.e0;
        this.i0 = f;
        int i = z.a;
        int i2 = this.d0;
        if (i < 21) {
            this.h0 = i2;
        } else if (i2 == 90 || i2 == 270) {
            int i3 = this.f0;
            this.f0 = integer2;
            this.g0 = i3;
            this.i0 = 1.0f / f;
        }
        mediaCodec.setVideoScalingMode(this.X);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c
    public final boolean a(boolean z, com.fyber.inneractive.sdk.player.exoplayer2.o oVar, com.fyber.inneractive.sdk.player.exoplayer2.o oVar2) {
        if (!b(z, oVar, oVar2)) {
            return false;
        }
        int i = oVar2.j;
        e eVar = this.V;
        return i <= eVar.a && oVar2.k <= eVar.b && oVar2.g <= eVar.c;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.a
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.o[] oVarArr) {
        this.U = oVarArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(String str, int i, int i2) {
        int i3;
        int i4;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        str.getClass();
        i3 = 4;
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                i4 = i2 * i;
                i3 = 2;
                break;
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                i4 = i2 * i;
                break;
            case "video/avc":
                if (!"BRAVIA 4K 2015".equals(z.d)) {
                    i4 = ((i2 + 15) / 16) * ((i + 15) / 16) * 256;
                    i3 = 2;
                    break;
                }
                break;
        }
        return -1;
    }
}
