package defpackage;

import defpackage.ew0;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class tw0 implements Closeable {
    public static final a e = new a(null);
    public static final Logger f;
    public final xn a;
    public final boolean b;
    public final b c;
    public final ew0.a d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface c {
        void a(int i, nc0 nc0Var, uo uoVar);

        void b();

        void c(int i, nc0 nc0Var);

        void d(boolean z, int i, int i2, List list);

        void e(boolean z, int i, xn xnVar, int i2);

        void f(int i, long j);

        void g(boolean z, int i, int i2);

        void h(int i, int i2, int i3, boolean z);

        void i(boolean z, yj2 yj2Var);

        void j(int i, int i2, List list);
    }

    static {
        Logger logger = Logger.getLogger(qw0.class.getName());
        logger.getClass();
        f = logger;
    }

    public tw0(xn xnVar, boolean z) {
        xnVar.getClass();
        this.a = xnVar;
        this.b = z;
        b bVar = new b(xnVar);
        this.c = bVar;
        this.d = new ew0.a(bVar, 4096, 0, 4, null);
    }

    public final boolean b(boolean z, c cVar) throws IOException {
        int iK;
        cVar.getClass();
        try {
            this.a.H0(9L);
            iK = l23.K(this.a);
        } catch (EOFException unused) {
        }
        if (iK > 16384) {
            uq0.a(vz0.h("FRAME_SIZE_ERROR: ", Integer.valueOf(iK)));
            return false;
        }
        int iD = l23.d(this.a.readByte(), 255);
        int iD2 = l23.d(this.a.readByte(), 255);
        int i = this.a.readInt() & Integer.MAX_VALUE;
        Logger logger = f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(qw0.a.c(true, i, iK, iD, iD2));
        }
        if (z && iD != 4) {
            uq0.a(vz0.h("Expected a SETTINGS frame but was ", qw0.a.b(iD)));
            return false;
        }
        switch (iD) {
            case 0:
                d(cVar, iK, iD2, i);
                return true;
            case 1:
                g(cVar, iK, iD2, i);
                return true;
            case 2:
                k(cVar, iK, iD2, i);
                return true;
            case 3:
                m(cVar, iK, iD2, i);
                return true;
            case 4:
                n(cVar, iK, iD2, i);
                return true;
            case 5:
                l(cVar, iK, iD2, i);
                return true;
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                h(cVar, iK, iD2, i);
                return true;
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                e(cVar, iK, iD2, i);
                return true;
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                o(cVar, iK, iD2, i);
                return true;
            default:
                this.a.skip(iK);
                return true;
        }
    }

    public final void c(c cVar) throws IOException {
        cVar.getClass();
        if (this.b) {
            if (b(true, cVar)) {
                return;
            }
            uq0.a("Required SETTINGS preface not received");
            return;
        }
        xn xnVar = this.a;
        uo uoVar = qw0.b;
        uo uoVarX = xnVar.x(uoVar.B());
        Logger logger = f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(l23.t(vz0.h("<< CONNECTION ", uoVarX.q()), new Object[0]));
        }
        if (vz0.a(uoVar, uoVarX)) {
            return;
        }
        uq0.a(vz0.h("Expected a connection header but was ", uoVarX.E()));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    public final void d(c cVar, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            uq0.a("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            uq0.a("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        int iD = (i2 & 8) != 0 ? l23.d(this.a.readByte(), 255) : 0;
        cVar.e(z, i3, this.a, e.b(i, i2, iD));
        this.a.skip(iD);
    }

    public final void e(c cVar, int i, int i2, int i3) throws IOException {
        if (i < 8) {
            uq0.a(vz0.h("TYPE_GOAWAY length < 8: ", Integer.valueOf(i)));
            return;
        }
        if (i3 != 0) {
            uq0.a("TYPE_GOAWAY streamId != 0");
            return;
        }
        int i4 = this.a.readInt();
        int i5 = this.a.readInt();
        int i6 = i - 8;
        nc0 nc0VarA = nc0.b.a(i5);
        if (nc0VarA == null) {
            uq0.a(vz0.h("TYPE_GOAWAY unexpected error code: ", Integer.valueOf(i5)));
            return;
        }
        uo uoVarX = uo.e;
        if (i6 > 0) {
            uoVarX = this.a.x(i6);
        }
        cVar.a(i4, nc0VarA, uoVarX);
    }

    public final List f(int i, int i2, int i3, int i4) throws IOException {
        this.c.d(i);
        b bVar = this.c;
        bVar.e(bVar.a());
        this.c.f(i2);
        this.c.c(i3);
        this.c.g(i4);
        this.d.k();
        return this.d.e();
    }

    public final void g(c cVar, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            uq0.a("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = (i2 & 1) != 0;
        int iD = (i2 & 8) != 0 ? l23.d(this.a.readByte(), 255) : 0;
        if ((i2 & 32) != 0) {
            j(cVar, i3);
            i -= 5;
        }
        cVar.d(z, i3, -1, f(e.b(i, i2, iD), iD, i2, i3));
    }

    public final void h(c cVar, int i, int i2, int i3) throws IOException {
        if (i != 8) {
            uq0.a(vz0.h("TYPE_PING length != 8: ", Integer.valueOf(i)));
        } else {
            if (i3 != 0) {
                uq0.a("TYPE_PING streamId != 0");
                return;
            }
            cVar.g((i2 & 1) != 0, this.a.readInt(), this.a.readInt());
        }
    }

    public final void j(c cVar, int i) {
        int i2 = this.a.readInt();
        cVar.h(i, i2 & Integer.MAX_VALUE, l23.d(this.a.readByte(), 255) + 1, (Integer.MIN_VALUE & i2) != 0);
    }

    public final void k(c cVar, int i, int i2, int i3) throws IOException {
        if (i != 5) {
            throw new IOException("TYPE_PRIORITY length: " + i + " != 5");
        }
        if (i3 != 0) {
            j(cVar, i3);
        } else {
            uq0.a("TYPE_PRIORITY streamId == 0");
        }
    }

    public final void l(c cVar, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            uq0.a("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        } else {
            int iD = (i2 & 8) != 0 ? l23.d(this.a.readByte(), 255) : 0;
            cVar.j(i3, this.a.readInt() & Integer.MAX_VALUE, f(e.b(i - 4, i2, iD), iD, i2, i3));
        }
    }

    public final void m(c cVar, int i, int i2, int i3) throws IOException {
        if (i != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i + " != 4");
        }
        if (i3 == 0) {
            uq0.a("TYPE_RST_STREAM streamId == 0");
            return;
        }
        int i4 = this.a.readInt();
        nc0 nc0VarA = nc0.b.a(i4);
        if (nc0VarA != null) {
            cVar.c(i3, nc0VarA);
        } else {
            uq0.a(vz0.h("TYPE_RST_STREAM unexpected error code: ", Integer.valueOf(i4)));
        }
    }

    public final void n(c cVar, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 != 0) {
            uq0.a("TYPE_SETTINGS streamId != 0");
            return;
        }
        if ((i2 & 1) != 0) {
            if (i == 0) {
                cVar.b();
                return;
            } else {
                uq0.a("FRAME_SIZE_ERROR ack frame should be empty!");
                return;
            }
        }
        if (i % 6 != 0) {
            uq0.a(vz0.h("TYPE_SETTINGS length % 6 != 0: ", Integer.valueOf(i)));
            return;
        }
        yj2 yj2Var = new yj2();
        oz0 oz0VarM = h02.m(h02.n(0, i), 6);
        int iF = oz0VarM.f();
        int iG = oz0VarM.g();
        int iH = oz0VarM.h();
        if ((iH > 0 && iF <= iG) || (iH < 0 && iG <= iF)) {
            while (true) {
                int i5 = iF + iH;
                int iE = l23.e(this.a.readShort(), 65535);
                i4 = this.a.readInt();
                if (iE != 2) {
                    if (iE == 3) {
                        iE = 4;
                    } else if (iE != 4) {
                        if (iE == 5 && (i4 < 16384 || i4 > 16777215)) {
                            break;
                        }
                    } else {
                        if (i4 < 0) {
                            uq0.a("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                            return;
                        }
                        iE = 7;
                    }
                } else if (i4 != 0 && i4 != 1) {
                    uq0.a("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                    return;
                }
                yj2Var.h(iE, i4);
                if (iF == iG) {
                    break;
                } else {
                    iF = i5;
                }
            }
            uq0.a(vz0.h("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", Integer.valueOf(i4)));
            return;
        }
        cVar.i(false, yj2Var);
    }

    public final void o(c cVar, int i, int i2, int i3) throws IOException {
        if (i != 4) {
            uq0.a(vz0.h("TYPE_WINDOW_UPDATE length !=4: ", Integer.valueOf(i)));
            return;
        }
        long jF = l23.f(this.a.readInt(), 2147483647L);
        if (jF != 0) {
            cVar.f(i3, jF);
        } else {
            uq0.a("windowSizeIncrement was 0");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final Logger a() {
            return tw0.f;
        }

        public final int b(int i, int i2, int i3) throws IOException {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i3 + " > remaining length " + i);
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements cp2 {
        public final xn a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;

        public b(xn xnVar) {
            xnVar.getClass();
            this.a = xnVar;
        }

        public final int a() {
            return this.e;
        }

        public final void b() throws IOException {
            int i = this.d;
            int iK = l23.K(this.a);
            this.e = iK;
            this.b = iK;
            int iD = l23.d(this.a.readByte(), 255);
            this.c = l23.d(this.a.readByte(), 255);
            a aVar = tw0.e;
            if (aVar.a().isLoggable(Level.FINE)) {
                aVar.a().fine(qw0.a.c(true, this.d, this.b, iD, this.c));
            }
            int i2 = this.a.readInt() & Integer.MAX_VALUE;
            this.d = i2;
            if (iD == 9) {
                if (i2 == i) {
                    return;
                }
                uq0.a("TYPE_CONTINUATION streamId changed");
            } else {
                throw new IOException(iD + " != TYPE_CONTINUATION");
            }
        }

        public final void c(int i) {
            this.c = i;
        }

        public final void d(int i) {
            this.e = i;
        }

        public final void e(int i) {
            this.b = i;
        }

        public final void f(int i) {
            this.f = i;
        }

        public final void g(int i) {
            this.d = i;
        }

        @Override // defpackage.cp2
        public long read(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            while (true) {
                int i = this.e;
                xn xnVar = this.a;
                if (i != 0) {
                    long j2 = xnVar.read(pnVar, Math.min(j, i));
                    if (j2 == -1) {
                        return -1L;
                    }
                    this.e -= (int) j2;
                    return j2;
                }
                xnVar.skip(this.f);
                this.f = 0;
                if ((this.c & 4) != 0) {
                    return -1L;
                }
                b();
            }
        }

        @Override // defpackage.cp2
        public cw2 timeout() {
            return this.a.timeout();
        }

        @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
