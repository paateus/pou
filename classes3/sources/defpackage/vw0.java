package defpackage;

import defpackage.ew0;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class vw0 implements Closeable {
    public static final a g = new a(null);
    public static final Logger h = Logger.getLogger(qw0.class.getName());
    public final wn a;
    public final boolean b;
    public final pn c;
    public int d;
    public boolean e;
    public final ew0.b f;

    public vw0(wn wnVar, boolean z) {
        wnVar.getClass();
        this.a = wnVar;
        this.b = z;
        pn pnVar = new pn();
        this.c = pnVar;
        this.d = 16384;
        this.f = new ew0.b(0, false, pnVar, 3, null);
    }

    public final synchronized void a(yj2 yj2Var) {
        try {
            yj2Var.getClass();
            if (this.e) {
                throw new IOException("closed");
            }
            this.d = yj2Var.e(this.d);
            if (yj2Var.b() != -1) {
                this.f.e(yj2Var.b());
            }
            e(0, 0, 4, 1);
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            if (this.e) {
                throw new IOException("closed");
            }
            if (this.b) {
                Logger logger = h;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(l23.t(vz0.h(">> CONNECTION ", qw0.b.q()), new Object[0]));
                }
                this.a.i0(qw0.b);
                this.a.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(boolean z, int i, pn pnVar, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        d(i, z ? 1 : 0, pnVar, i2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.e = true;
        this.a.close();
    }

    public final void d(int i, int i2, pn pnVar, int i3) {
        e(i, i3, 0, i2);
        if (i3 > 0) {
            wn wnVar = this.a;
            pnVar.getClass();
            wnVar.m0(pnVar, i3);
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        Logger logger = h;
        if (logger.isLoggable(Level.FINE)) {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
            logger.fine(qw0.a.c(false, i5, i6, i7, i8));
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        if (i6 > this.d) {
            c23.a("FRAME_SIZE_ERROR length > ", this.d, ": ", i6);
            return;
        }
        if ((Integer.MIN_VALUE & i5) != 0) {
            i23.a(vz0.h("reserved bit set: ", Integer.valueOf(i5)));
            return;
        }
        l23.a0(this.a, i6);
        this.a.writeByte(i7 & 255);
        this.a.writeByte(i8 & 255);
        this.a.writeInt(Integer.MAX_VALUE & i5);
    }

    public final synchronized void f(int i, nc0 nc0Var, byte[] bArr) {
        try {
            nc0Var.getClass();
            bArr.getClass();
            if (this.e) {
                throw new IOException("closed");
            }
            if (nc0Var.e() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            e(0, bArr.length + 8, 7, 0);
            this.a.writeInt(i);
            this.a.writeInt(nc0Var.e());
            if (!(bArr.length == 0)) {
                this.a.write(bArr);
            }
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void flush() {
        if (this.e) {
            throw new IOException("closed");
        }
        this.a.flush();
    }

    public final synchronized void g(boolean z, int i, List list) {
        list.getClass();
        if (this.e) {
            throw new IOException("closed");
        }
        this.f.g(list);
        long size = this.c.size();
        long jMin = Math.min(this.d, size);
        int i2 = size == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        e(i, (int) jMin, 1, i2);
        this.a.m0(this.c, jMin);
        if (size > jMin) {
            o(i, size - jMin);
        }
    }

    public final int h() {
        return this.d;
    }

    public final synchronized void j(boolean z, int i, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        e(0, 8, 6, z ? 1 : 0);
        this.a.writeInt(i);
        this.a.writeInt(i2);
        this.a.flush();
    }

    public final synchronized void k(int i, int i2, List list) {
        list.getClass();
        if (this.e) {
            throw new IOException("closed");
        }
        this.f.g(list);
        long size = this.c.size();
        int iMin = (int) Math.min(this.d - 4, size);
        long j = iMin;
        e(i, iMin + 4, 5, size == j ? 4 : 0);
        this.a.writeInt(i2 & Integer.MAX_VALUE);
        this.a.m0(this.c, j);
        if (size > j) {
            o(i, size - j);
        }
    }

    public final synchronized void l(int i, nc0 nc0Var) {
        nc0Var.getClass();
        if (this.e) {
            throw new IOException("closed");
        }
        if (nc0Var.e() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        e(i, 4, 3, 0);
        this.a.writeInt(nc0Var.e());
        this.a.flush();
    }

    public final synchronized void m(yj2 yj2Var) {
        try {
            yj2Var.getClass();
            if (this.e) {
                throw new IOException("closed");
            }
            int i = 0;
            e(0, yj2Var.i() * 6, 4, 0);
            while (i < 10) {
                int i2 = i + 1;
                if (yj2Var.f(i)) {
                    this.a.writeShort(i != 4 ? i != 7 ? i : 4 : 3);
                    this.a.writeInt(yj2Var.a(i));
                }
                i = i2;
            }
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void n(int i, long j) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(vz0.h("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ", Long.valueOf(j)).toString());
        }
        e(i, 4, 8, 0);
        this.a.writeInt((int) j);
        this.a.flush();
    }

    public final void o(int i, long j) {
        while (j > 0) {
            long jMin = Math.min(this.d, j);
            j -= jMin;
            e(i, (int) jMin, 9, j == 0 ? 4 : 0);
            this.a.m0(this.c, jMin);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }
}
