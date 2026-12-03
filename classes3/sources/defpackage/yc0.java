package defpackage;

import defpackage.h32;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class yc0 {
    public final t02 a;
    public final pc0 b;
    public final ad0 c;
    public final zc0 d;
    public boolean e;
    public boolean f;
    public final u02 g;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class a extends zj0 {
        public final long b;
        public boolean c;
        public long d;
        public boolean e;
        public final /* synthetic */ yc0 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(yc0 yc0Var, jm2 jm2Var, long j) {
            super(jm2Var);
            yc0Var.getClass();
            jm2Var.getClass();
            this.f = yc0Var;
            this.b = j;
        }

        private final IOException a(IOException iOException) {
            if (this.c) {
                return iOException;
            }
            this.c = true;
            return this.f.a(this.d, false, true, iOException);
        }

        @Override // defpackage.zj0, defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.e) {
                return;
            }
            this.e = true;
            long j = this.b;
            if (j != -1 && this.d != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // defpackage.zj0, defpackage.jm2, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // defpackage.zj0, defpackage.jm2
        public void m0(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            if (this.e) {
                t72.a("closed");
                return;
            }
            long j2 = this.b;
            if (j2 == -1 || this.d + j <= j2) {
                try {
                    super.m0(pnVar, j);
                    this.d += j;
                    return;
                } catch (IOException e) {
                    throw a(e);
                }
            }
            throw new ProtocolException("expected " + this.b + " bytes but received " + (this.d + j));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class b extends ak0 {
        public final long b;
        public long c;
        public boolean d;
        public boolean e;
        public boolean f;
        public final /* synthetic */ yc0 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(yc0 yc0Var, cp2 cp2Var, long j) {
            super(cp2Var);
            yc0Var.getClass();
            cp2Var.getClass();
            this.g = yc0Var;
            this.b = j;
            this.d = true;
            if (j == 0) {
                a(null);
            }
        }

        public final IOException a(IOException iOException) {
            if (this.e) {
                return iOException;
            }
            this.e = true;
            if (iOException == null && this.d) {
                this.d = false;
                this.g.i().w(this.g.g());
            }
            return this.g.a(this.c, true, false, iOException);
        }

        @Override // defpackage.ak0, defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f) {
                return;
            }
            this.f = true;
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // defpackage.ak0, defpackage.cp2
        public long read(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            if (this.f) {
                t72.a("closed");
                return 0L;
            }
            try {
                long j2 = delegate().read(pnVar, j);
                if (this.d) {
                    this.d = false;
                    this.g.i().w(this.g.g());
                }
                if (j2 == -1) {
                    a(null);
                    return -1L;
                }
                long j3 = this.c + j2;
                long j4 = this.b;
                if (j4 != -1 && j3 > j4) {
                    throw new ProtocolException("expected " + this.b + " bytes but received " + j3);
                }
                this.c = j3;
                if (j3 == j4) {
                    a(null);
                }
                return j2;
            } catch (IOException e) {
                throw a(e);
            }
        }
    }

    public yc0(t02 t02Var, pc0 pc0Var, ad0 ad0Var, zc0 zc0Var) {
        t02Var.getClass();
        pc0Var.getClass();
        ad0Var.getClass();
        zc0Var.getClass();
        this.a = t02Var;
        this.b = pc0Var;
        this.c = ad0Var;
        this.d = zc0Var;
        this.g = zc0Var.f();
    }

    public final IOException a(long j, boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            t(iOException);
        }
        if (z2) {
            pc0 pc0Var = this.b;
            if (iOException != null) {
                pc0Var.s(this.a, iOException);
            } else {
                pc0Var.q(this.a, j);
            }
        }
        if (z) {
            pc0 pc0Var2 = this.b;
            if (iOException != null) {
                pc0Var2.x(this.a, iOException);
            } else {
                pc0Var2.v(this.a, j);
            }
        }
        return this.a.w(this, z2, z, iOException);
    }

    public final void b() {
        this.d.cancel();
    }

    public final jm2 c(t22 t22Var, boolean z) {
        t22Var.getClass();
        this.e = z;
        u22 u22VarA = t22Var.a();
        u22VarA.getClass();
        long jContentLength = u22VarA.contentLength();
        this.b.r(this.a);
        return new a(this, this.d.c(t22Var, jContentLength), jContentLength);
    }

    public final void d() {
        this.d.cancel();
        this.a.w(this, true, true, null);
    }

    public final void e() {
        try {
            this.d.b();
        } catch (IOException e) {
            this.b.s(this.a, e);
            t(e);
            throw e;
        }
    }

    public final void f() {
        try {
            this.d.h();
        } catch (IOException e) {
            this.b.s(this.a, e);
            t(e);
            throw e;
        }
    }

    public final t02 g() {
        return this.a;
    }

    public final u02 h() {
        return this.g;
    }

    public final pc0 i() {
        return this.b;
    }

    public final ad0 j() {
        return this.c;
    }

    public final boolean k() {
        return this.f;
    }

    public final boolean l() {
        return !vz0.a(this.c.d().l().h(), this.g.z().a().l().h());
    }

    public final boolean m() {
        return this.e;
    }

    public final void n() {
        this.d.f().y();
    }

    public final void o() {
        this.a.w(this, true, false, null);
    }

    public final i32 p(h32 h32Var) throws IOException {
        h32Var.getClass();
        try {
            String strK = h32.k(h32Var, "Content-Type", null, 2, null);
            long jD = this.d.d(h32Var);
            return new x02(strK, jD, bm1.d(new b(this, this.d.a(h32Var), jD)));
        } catch (IOException e) {
            this.b.x(this.a, e);
            t(e);
            throw e;
        }
    }

    public final h32.a q(boolean z) {
        try {
            h32.a aVarE = this.d.e(z);
            if (aVarE == null) {
                return aVarE;
            }
            aVarE.m(this);
            return aVarE;
        } catch (IOException e) {
            this.b.x(this.a, e);
            t(e);
            throw e;
        }
    }

    public final void r(h32 h32Var) {
        h32Var.getClass();
        this.b.y(this.a, h32Var);
    }

    public final void s() {
        this.b.z(this.a);
    }

    public final void t(IOException iOException) {
        this.f = true;
        this.c.h(iOException);
        this.d.f().G(this.a, iOException);
    }

    public final void u(t22 t22Var) {
        t22Var.getClass();
        try {
            this.b.u(this.a);
            this.d.g(t22Var);
            this.b.t(this.a, t22Var);
        } catch (IOException e) {
            this.b.s(this.a, e);
            t(e);
            throw e;
        }
    }
}
