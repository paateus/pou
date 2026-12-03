package defpackage;

import defpackage.h32;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class pw0 implements zc0 {
    public static final d h = new d(null);
    public final am1 a;
    public final u02 b;
    public final xn c;
    public final wn d;
    public int e;
    public final qu0 f;
    public pu0 g;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class a implements cp2 {
        public final bk0 a;
        public boolean b;
        public final /* synthetic */ pw0 c;

        public a(pw0 pw0Var) {
            pw0Var.getClass();
            this.c = pw0Var;
            this.a = new bk0(pw0Var.c.timeout());
        }

        public final boolean a() {
            return this.b;
        }

        public final void b() {
            if (this.c.e == 6) {
                return;
            }
            int i = this.c.e;
            pw0 pw0Var = this.c;
            if (i != 5) {
                t72.a(vz0.h("state: ", Integer.valueOf(pw0Var.e)));
            } else {
                pw0Var.r(this.a);
                this.c.e = 6;
            }
        }

        public final void c(boolean z) {
            this.b = z;
        }

        @Override // defpackage.cp2
        public long read(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            try {
                return this.c.c.read(pnVar, j);
            } catch (IOException e) {
                this.c.f().y();
                this.b();
                throw e;
            }
        }

        @Override // defpackage.cp2
        public cw2 timeout() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class b implements jm2 {
        public final bk0 a;
        public boolean b;
        public final /* synthetic */ pw0 c;

        public b(pw0 pw0Var) {
            pw0Var.getClass();
            this.c = pw0Var;
            this.a = new bk0(pw0Var.d.timeout());
        }

        @Override // defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.c.d.d0("0\r\n\r\n");
            this.c.r(this.a);
            this.c.e = 3;
        }

        @Override // defpackage.jm2, java.io.Flushable
        public synchronized void flush() {
            if (this.b) {
                return;
            }
            this.c.d.flush();
        }

        @Override // defpackage.jm2
        public void m0(pn pnVar, long j) {
            pnVar.getClass();
            if (this.b) {
                t72.a("closed");
            } else {
                if (j == 0) {
                    return;
                }
                this.c.d.n0(j);
                this.c.d.d0("\r\n");
                this.c.d.m0(pnVar, j);
                this.c.d.d0("\r\n");
            }
        }

        @Override // defpackage.jm2
        public cw2 timeout() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class c extends a {
        public final ex0 d;
        public long e;
        public boolean f;
        public final /* synthetic */ pw0 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(pw0 pw0Var, ex0 ex0Var) {
            super(pw0Var);
            pw0Var.getClass();
            ex0Var.getClass();
            this.g = pw0Var;
            this.d = ex0Var;
            this.e = -1L;
            this.f = true;
        }

        @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f && !l23.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.g.f().y();
                b();
            }
            c(true);
        }

        public final void d() throws ProtocolException {
            if (this.e != -1) {
                this.g.c.t0();
            }
            try {
                this.e = this.g.c.L0();
                String string = es2.a1(this.g.c.t0()).toString();
                if (this.e < 0 || (string.length() > 0 && !as2.L(string, ";", false, 2, (Object) null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.e + string + '\"');
                }
                if (this.e == 0) {
                    this.f = false;
                    pw0 pw0Var = this.g;
                    pw0Var.g = pw0Var.f.a();
                    am1 am1Var = this.g.a;
                    am1Var.getClass();
                    w10 w10VarQ = am1Var.q();
                    ex0 ex0Var = this.d;
                    pu0 pu0Var = this.g.g;
                    pu0Var.getClass();
                    ax0.f(w10VarQ, ex0Var, pu0Var);
                    b();
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // pw0.a, defpackage.cp2
        public long read(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            if (j < 0) {
                i23.a(vz0.h("byteCount < 0: ", Long.valueOf(j)));
                return 0L;
            }
            if (a()) {
                t72.a("closed");
                return 0L;
            }
            if (!this.f) {
                return -1L;
            }
            long j2 = this.e;
            if (j2 == 0 || j2 == -1) {
                d();
                if (!this.f) {
                    return -1L;
                }
            }
            long j3 = super.read(pnVar, Math.min(j, this.e));
            if (j3 != -1) {
                this.e -= j3;
                return j3;
            }
            this.g.f().y();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class e extends a {
        public long d;
        public final /* synthetic */ pw0 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(pw0 pw0Var, long j) {
            super(pw0Var);
            pw0Var.getClass();
            this.e = pw0Var;
            this.d = j;
            if (j == 0) {
                b();
            }
        }

        @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.d != 0 && !l23.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.e.f().y();
                b();
            }
            c(true);
        }

        @Override // pw0.a, defpackage.cp2
        public long read(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            if (j < 0) {
                i23.a(vz0.h("byteCount < 0: ", Long.valueOf(j)));
                return 0L;
            }
            if (a()) {
                t72.a("closed");
                return 0L;
            }
            long j2 = this.d;
            if (j2 == 0) {
                return -1L;
            }
            long j3 = super.read(pnVar, Math.min(j2, j));
            if (j3 == -1) {
                this.e.f().y();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                b();
                throw protocolException;
            }
            long j4 = this.d - j3;
            this.d = j4;
            if (j4 == 0) {
                b();
            }
            return j3;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class f implements jm2 {
        public final bk0 a;
        public boolean b;
        public final /* synthetic */ pw0 c;

        public f(pw0 pw0Var) {
            pw0Var.getClass();
            this.c = pw0Var;
            this.a = new bk0(pw0Var.d.timeout());
        }

        @Override // defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.c.r(this.a);
            this.c.e = 3;
        }

        @Override // defpackage.jm2, java.io.Flushable
        public void flush() {
            if (this.b) {
                return;
            }
            this.c.d.flush();
        }

        @Override // defpackage.jm2
        public void m0(pn pnVar, long j) {
            pnVar.getClass();
            if (this.b) {
                t72.a("closed");
            } else {
                l23.l(pnVar.size(), 0L, j);
                this.c.d.m0(pnVar, j);
            }
        }

        @Override // defpackage.jm2
        public cw2 timeout() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class g extends a {
        public boolean d;
        public final /* synthetic */ pw0 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(pw0 pw0Var) {
            super(pw0Var);
            pw0Var.getClass();
            this.e = pw0Var;
        }

        @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (!this.d) {
                b();
            }
            c(true);
        }

        @Override // pw0.a, defpackage.cp2
        public long read(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            if (j < 0) {
                i23.a(vz0.h("byteCount < 0: ", Long.valueOf(j)));
                return 0L;
            }
            if (a()) {
                t72.a("closed");
                return 0L;
            }
            if (this.d) {
                return -1L;
            }
            long j2 = super.read(pnVar, j);
            if (j2 != -1) {
                return j2;
            }
            this.d = true;
            b();
            return -1L;
        }
    }

    public pw0(am1 am1Var, u02 u02Var, xn xnVar, wn wnVar) {
        u02Var.getClass();
        xnVar.getClass();
        wnVar.getClass();
        this.a = am1Var;
        this.b = u02Var;
        this.c = xnVar;
        this.d = wnVar;
        this.f = new qu0(xnVar);
    }

    public final void A(pu0 pu0Var, String str) {
        pu0Var.getClass();
        str.getClass();
        int i = this.e;
        if (i != 0) {
            zl1.a(vz0.h("state: ", Integer.valueOf(i)));
            return;
        }
        this.d.d0(str).d0("\r\n");
        int size = pu0Var.size();
        int i2 = 0;
        while (true) {
            wn wnVar = this.d;
            if (i2 >= size) {
                wnVar.d0("\r\n");
                this.e = 1;
                return;
            } else {
                wnVar.d0(pu0Var.d(i2)).d0(": ").d0(pu0Var.g(i2)).d0("\r\n");
                i2++;
            }
        }
    }

    @Override // defpackage.zc0
    public cp2 a(h32 h32Var) {
        h32Var.getClass();
        if (!ax0.b(h32Var)) {
            return w(0L);
        }
        if (t(h32Var)) {
            return v(h32Var.G().j());
        }
        long jV = l23.v(h32Var);
        return jV != -1 ? w(jV) : y();
    }

    @Override // defpackage.zc0
    public void b() {
        this.d.flush();
    }

    @Override // defpackage.zc0
    public jm2 c(t22 t22Var, long j) throws ProtocolException {
        t22Var.getClass();
        if (t22Var.a() != null && t22Var.a().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (s(t22Var)) {
            return u();
        }
        if (j != -1) {
            return x();
        }
        t72.a("Cannot stream a request body without chunked encoding or a known content length!");
        return null;
    }

    @Override // defpackage.zc0
    public void cancel() {
        f().d();
    }

    @Override // defpackage.zc0
    public long d(h32 h32Var) {
        h32Var.getClass();
        if (!ax0.b(h32Var)) {
            return 0L;
        }
        if (t(h32Var)) {
            return -1L;
        }
        return l23.v(h32Var);
    }

    @Override // defpackage.zc0
    public h32.a e(boolean z) {
        int i = this.e;
        if (i != 1 && i != 2 && i != 3) {
            zl1.a(vz0.h("state: ", Integer.valueOf(i)));
            return null;
        }
        try {
            hq2 hq2VarA = hq2.d.a(this.f.b());
            h32.a aVarL = new h32.a().q(hq2VarA.a).g(hq2VarA.b).n(hq2VarA.c).l(this.f.a());
            if (z && hq2VarA.b == 100) {
                return null;
            }
            int i2 = hq2VarA.b;
            if (i2 == 100) {
                this.e = 3;
                return aVarL;
            }
            if (102 > i2 || i2 >= 200) {
                this.e = 4;
                return aVarL;
            }
            this.e = 3;
            return aVarL;
        } catch (EOFException e2) {
            throw new IOException(vz0.h("unexpected end of stream on ", f().z().a().l().n()), e2);
        }
    }

    @Override // defpackage.zc0
    public u02 f() {
        return this.b;
    }

    @Override // defpackage.zc0
    public void g(t22 t22Var) {
        t22Var.getClass();
        x22 x22Var = x22.a;
        Proxy.Type type = f().z().b().type();
        type.getClass();
        A(t22Var.e(), x22Var.a(t22Var, type));
    }

    @Override // defpackage.zc0
    public void h() {
        this.d.flush();
    }

    public final void r(bk0 bk0Var) {
        cw2 cw2VarI = bk0Var.i();
        bk0Var.j(cw2.e);
        cw2VarI.a();
        cw2VarI.b();
    }

    public final boolean s(t22 t22Var) {
        return as2.z("chunked", t22Var.d("Transfer-Encoding"), true);
    }

    public final boolean t(h32 h32Var) {
        return as2.z("chunked", h32.k(h32Var, "Transfer-Encoding", null, 2, null), true);
    }

    public final jm2 u() {
        int i = this.e;
        if (i == 1) {
            this.e = 2;
            return new b(this);
        }
        zl1.a(vz0.h("state: ", Integer.valueOf(i)));
        return null;
    }

    public final cp2 v(ex0 ex0Var) {
        int i = this.e;
        if (i == 4) {
            this.e = 5;
            return new c(this, ex0Var);
        }
        zl1.a(vz0.h("state: ", Integer.valueOf(i)));
        return null;
    }

    public final cp2 w(long j) {
        int i = this.e;
        if (i == 4) {
            this.e = 5;
            return new e(this, j);
        }
        zl1.a(vz0.h("state: ", Integer.valueOf(i)));
        return null;
    }

    public final jm2 x() {
        int i = this.e;
        if (i == 1) {
            this.e = 2;
            return new f(this);
        }
        zl1.a(vz0.h("state: ", Integer.valueOf(i)));
        return null;
    }

    public final cp2 y() {
        int i = this.e;
        if (i != 4) {
            zl1.a(vz0.h("state: ", Integer.valueOf(i)));
            return null;
        }
        this.e = 5;
        f().y();
        return new g(this);
    }

    public final void z(h32 h32Var) {
        h32Var.getClass();
        long jV = l23.v(h32Var);
        if (jV == -1) {
            return;
        }
        cp2 cp2VarW = w(jV);
        l23.M(cp2VarW, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        cp2VarW.close();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d {
        public /* synthetic */ d(d50 d50Var) {
            this();
        }

        public d() {
        }
    }
}
