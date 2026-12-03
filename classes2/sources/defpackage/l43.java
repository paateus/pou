package defpackage;

import android.media.AudioRecord;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.util.Log;
import java.util.Timer;
import java.util.TimerTask;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class l43 extends Thread {
    public static final String x = "l43";
    public static int[] y = {44100};
    public n43 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public short[] n;
    public boolean o;
    public zo2 p;
    public e q;
    public byte[] r;
    public int s;
    public AudioTrack t;
    public int u;
    public int v;
    public int w;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (l43.this.t != null) {
                try {
                    l43.this.t.pause();
                } catch (Throwable unused) {
                }
                l43.this.t.release();
                l43.this.t = null;
            }
            if (l43.this.p != null) {
                l43.this.p = null;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends TimerTask {
        public int a;
        public int b;
        public int c;
        public int d;
        public final /* synthetic */ Timer e;
        public final /* synthetic */ l43 f;

        public b(l43 l43Var, Timer timer) {
            this.e = timer;
            this.f = l43Var;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() throws IllegalStateException {
            try {
                l43 l43Var = this.f;
                if (!l43Var.b) {
                    l43Var.q(this.e);
                    return;
                }
                int playbackHeadPosition = l43Var.t.getPlaybackHeadPosition();
                this.a = playbackHeadPosition;
                if (playbackHeadPosition == 0) {
                    int i = this.d + 1;
                    this.d = i;
                    if (i > 10) {
                        this.f.q(this.e);
                        return;
                    }
                    return;
                }
                if (playbackHeadPosition >= this.f.w) {
                    return;
                }
                this.c = 0;
                int i2 = this.b;
                while (true) {
                    int i3 = this.a;
                    l43 l43Var2 = this.f;
                    if (i2 > i3) {
                        l43Var2.a.c((this.c - this.f.u) / this.f.v);
                        this.b = this.a + 1;
                        return;
                    } else {
                        if (l43Var2.n[i2] + Short.MAX_VALUE > this.c) {
                            this.c = this.f.n[i2] + Short.MAX_VALUE;
                        }
                        i2++;
                    }
                }
            } catch (Exception unused) {
                this.f.q(this.e);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d extends TimerTask {
        public d() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() throws IllegalStateException {
            try {
                l43.this.t.pause();
            } catch (Exception unused) {
            }
            try {
                l43.this.t.stop();
            } catch (Exception unused2) {
            }
            try {
                l43.this.t.flush();
            } catch (Exception unused3) {
            }
            try {
                l43.this.p.n();
            } catch (Exception unused4) {
            }
            l43 l43Var = l43.this;
            l43Var.d = false;
            l43Var.c = false;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e extends Thread {
        public e() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            l43 l43Var;
            byte[] bArr = new byte[l43.this.r.length];
            while (true) {
                l43 l43Var2 = l43.this;
                if (!l43Var2.b) {
                    return;
                }
                if (l43Var2.s < l43.this.j) {
                    int i = l43.this.j;
                    int i2 = l43.this.s;
                    int i3 = 0;
                    while (true) {
                        l43Var = l43.this;
                        if (i2 >= i) {
                            break;
                        }
                        int i4 = i3 + 1;
                        bArr[i3] = (byte) (l43Var.n[i2] & 255);
                        i3 += 2;
                        bArr[i4] = (byte) ((l43.this.n[i2] >> 8) & 255);
                        i2++;
                    }
                    l43Var.p.D(bArr, i3);
                    l43.this.s = i;
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public l43(n43 n43Var) {
        this.a = n43Var;
    }

    public final void q(Timer timer) throws IllegalStateException {
        if (timer != null) {
            timer.cancel();
        }
        this.a.b();
        this.j = 0;
        this.s = 0;
        try {
            this.t.pause();
        } catch (Exception unused) {
        }
        try {
            this.t.stop();
        } catch (Exception unused2) {
        }
        new Timer().schedule(new d(), 300L);
    }

    public final void r() throws IllegalStateException, InterruptedException {
        int i;
        this.c = false;
        this.d = true;
        this.v = -32768;
        int i2 = 0;
        while (true) {
            i = this.j;
            if (i2 >= i) {
                break;
            }
            short s = this.n[i2];
            if (s > this.v) {
                this.v = s;
            }
            i2++;
        }
        this.v = ((int) (this.v * 0.6f)) + 32767;
        if (i == this.i) {
            this.u = 32767;
            for (int i3 = 0; i3 < this.j; i3++) {
                short s2 = this.n[i3];
                if (s2 < this.u) {
                    this.u = s2;
                }
            }
            this.u = this.u + 32767 + ((int) ((this.v - r1) * 0.4f));
        } else {
            int iMax = Math.max(0, i - this.l);
            int i4 = this.j - iMax;
            double d2 = 0.0d;
            while (iMax < this.j) {
                int i5 = this.n[iMax] + Short.MAX_VALUE;
                d2 += i5 * i5;
                iMax++;
            }
            this.u = (int) Math.sqrt(d2 / i4);
        }
        Timer timer = new Timer();
        b bVar = new b(this, timer);
        if (this.o) {
            this.t.setPlaybackRate((int) (this.e * 1.7f));
        }
        this.t.setNotificationMarkerPosition(this.w);
        this.t.setPlaybackPositionUpdateListener(new c(this, timer));
        try {
            this.t.play();
            if (this.o) {
                this.a.d();
                this.a.e();
                timer.schedule(bVar, 0L, 50L);
                this.t.write(this.n, 0, this.w);
                return;
            }
            while (this.s < this.j) {
                try {
                    Thread.sleep(10L);
                } catch (Exception unused) {
                }
            }
            timer.schedule(bVar, 0L, 50L);
            this.a.d();
            this.a.e();
            this.p.w(this.r, this.w * 2);
            this.t.write(this.r, 0, this.w * 2);
        } catch (Exception unused2) {
            q(timer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7 A[Catch: all -> 0x0031, TryCatch #1 {all -> 0x0031, blocks: (B:4:0x0025, B:6:0x002c, B:9:0x0035, B:14:0x0083, B:16:0x0087, B:19:0x0099, B:20:0x009b, B:21:0x00a4, B:23:0x00a8, B:27:0x00b6, B:29:0x00ba, B:30:0x00be, B:34:0x00ca, B:36:0x00d0, B:38:0x00d8, B:39:0x00db, B:42:0x00e3, B:54:0x013c, B:43:0x00f1, B:45:0x00f7, B:46:0x0108, B:48:0x0110, B:50:0x0116, B:52:0x012e, B:53:0x0136, B:56:0x0142, B:59:0x015f, B:13:0x0081, B:11:0x0074, B:17:0x0095), top: B:86:0x0025, inners: #0, #4 }] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Timer timer;
        a aVar;
        int i;
        AudioRecord audioRecord = null;
        Object[] objArr = 0;
        try {
            this.b = true;
            this.e = 44100;
            this.f = 2;
            AudioRecord audioRecord2 = new AudioRecord(1, this.e, 16, this.f, AudioRecord.getMinBufferSize(44100, 16, 2) * 10);
            try {
                audioRecord2.startRecording();
                if (this.g == 0) {
                    this.g = 32767;
                }
                this.h = 10;
                int i2 = this.e;
                int i3 = i2 * 10;
                this.i = i3;
                this.n = new short[i3];
                this.k = 500;
                this.l = (int) (i2 * 0.4f);
                AudioTrack audioTrack = new AudioTrack(3, this.e, 4, this.f, AudioTrack.getMinBufferSize(i2, 4, this.f) * 10, 1);
                this.t = audioTrack;
                audioTrack.setStereoVolume(2.0f, 2.0f);
                if (!this.o) {
                    try {
                        zo2 zo2Var = new zo2(this.e, 1);
                        this.p = zo2Var;
                        zo2Var.B(2.0f);
                    } catch (Throwable unused) {
                        this.o = true;
                    }
                }
                if (!this.o) {
                    this.r = new byte[this.i * 2];
                    e eVar = new e();
                    this.q = eVar;
                    try {
                        eVar.start();
                    } catch (Throwable unused2) {
                        this.o = true;
                    }
                }
                int i4 = (int) (this.e * 0.5f);
                short[] sArr = new short[i4];
                while (this.b) {
                    int i5 = audioRecord2.read(sArr, 0, i4);
                    if (this.d) {
                        try {
                            Thread.sleep(100L);
                        } catch (Exception unused3) {
                        }
                    } else {
                        double d2 = 0.0d;
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                break;
                            }
                            short s = sArr[i6];
                            if (s != 0) {
                                d2 += s;
                                i7++;
                            }
                            int iAbs = Math.abs((int) s);
                            int i8 = this.g;
                            boolean z = this.c;
                            if (iAbs <= i8) {
                                if (z) {
                                    int i9 = this.j;
                                    if (i9 >= this.i) {
                                        this.w = i9;
                                        r();
                                        break;
                                    }
                                    short[] sArr2 = this.n;
                                    this.j = i9 + 1;
                                    sArr2[i9] = sArr[i6];
                                    if (SystemClock.elapsedRealtime() - this.m > this.k) {
                                        this.w = this.j;
                                        r();
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i6++;
                            } else if (z) {
                                i = this.j;
                                if (i < this.i) {
                                    this.w = i;
                                    r();
                                    break;
                                } else {
                                    short[] sArr3 = this.n;
                                    this.j = i + 1;
                                    sArr3[i] = sArr[i6];
                                    this.m = SystemClock.elapsedRealtime();
                                    i6++;
                                }
                            } else if (App.r1() && this.a.a()) {
                                this.c = true;
                                int i10 = 0;
                                while (true) {
                                    int i11 = this.j;
                                    if (i11 >= this.i || i10 >= i6) {
                                        break;
                                    }
                                    short[] sArr4 = this.n;
                                    this.j = i11 + 1;
                                    sArr4[i11] = sArr[i10];
                                    i10++;
                                }
                                i = this.j;
                                if (i < this.i) {
                                }
                            } else {
                                i6++;
                            }
                        }
                        if (i7 > 1) {
                            this.g += (int) (((Math.abs(d2 / i7) + 1500.0d) - this.g) * 0.75d);
                        }
                    }
                }
                this.b = false;
                try {
                    audioRecord2.stop();
                } catch (Throwable unused4) {
                }
                audioRecord2.release();
                timer = new Timer();
                aVar = new a();
            } catch (Throwable th) {
                th = th;
                audioRecord = audioRecord2;
                try {
                    Log.e(x, "Error reading voice audio", th);
                    this.b = false;
                    if (audioRecord != null) {
                        try {
                            audioRecord.stop();
                        } catch (Throwable unused5) {
                        }
                        audioRecord.release();
                    }
                    timer = new Timer();
                    aVar = new a();
                    timer.schedule(aVar, 1000L);
                } catch (Throwable th2) {
                    this.b = false;
                    if (audioRecord != null) {
                        try {
                            audioRecord.stop();
                        } catch (Throwable unused6) {
                        }
                        audioRecord.release();
                    }
                    new Timer().schedule(new a(), 1000L);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        timer.schedule(aVar, 1000L);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements AudioTrack.OnPlaybackPositionUpdateListener {
        public final /* synthetic */ Timer a;
        public final /* synthetic */ l43 b;

        public c(l43 l43Var, Timer timer) {
            this.a = timer;
            this.b = l43Var;
        }

        @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
        public void onMarkerReached(AudioTrack audioTrack) throws IllegalStateException {
            this.b.q(this.a);
        }

        @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
        public void onPeriodicNotification(AudioTrack audioTrack) {
        }
    }
}
