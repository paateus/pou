package defpackage;

import defpackage.pu0;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class h32 implements Closeable {
    public final t22 a;
    public final ny1 b;
    public final String c;
    public final int d;
    public final ht0 e;
    public final pu0 f;
    public final i32 g;
    public final h32 h;
    public final h32 i;
    public final h32 j;
    public final long k;
    public final long l;
    public final yc0 m;
    public yo n;

    public h32(t22 t22Var, ny1 ny1Var, String str, int i, ht0 ht0Var, pu0 pu0Var, i32 i32Var, h32 h32Var, h32 h32Var2, h32 h32Var3, long j, long j2, yc0 yc0Var) {
        t22Var.getClass();
        ny1Var.getClass();
        str.getClass();
        pu0Var.getClass();
        this.a = t22Var;
        this.b = ny1Var;
        this.c = str;
        this.d = i;
        this.e = ht0Var;
        this.f = pu0Var;
        this.g = i32Var;
        this.h = h32Var;
        this.i = h32Var2;
        this.j = h32Var3;
        this.k = j;
        this.l = j2;
        this.m = yc0Var;
    }

    public static /* synthetic */ String k(h32 h32Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return h32Var.j(str, str2);
    }

    public final long A() {
        return this.l;
    }

    public final t22 G() {
        return this.a;
    }

    public final long L() {
        return this.k;
    }

    public final i32 a() {
        return this.g;
    }

    public final yo b() {
        yo yoVar = this.n;
        if (yoVar != null) {
            return yoVar;
        }
        yo yoVarB = yo.n.b(this.f);
        this.n = yoVarB;
        return yoVarB;
    }

    public final h32 c() {
        return this.i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        i32 i32Var = this.g;
        if (i32Var != null) {
            i32Var.close();
        } else {
            t72.a("response is not eligible for a body and must not be closed");
        }
    }

    public final List d() {
        String str;
        pu0 pu0Var = this.f;
        int i = this.d;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i != 407) {
                return tv.l();
            }
            str = "Proxy-Authenticate";
        }
        return ax0.a(pu0Var, str);
    }

    public final int e() {
        return this.d;
    }

    public final yc0 f() {
        return this.m;
    }

    public final ht0 g() {
        return this.e;
    }

    public final String h(String str) {
        str.getClass();
        return k(this, str, null, 2, null);
    }

    public final String j(String str, String str2) {
        str.getClass();
        String strA = this.f.a(str);
        return strA == null ? str2 : strA;
    }

    public final pu0 l() {
        return this.f;
    }

    public final boolean m() {
        int i = this.d;
        return 200 <= i && i < 300;
    }

    public final String n() {
        return this.c;
    }

    public final h32 o() {
        return this.h;
    }

    public final a p() {
        return new a(this);
    }

    public final h32 t() {
        return this.j;
    }

    public String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.d + ", message=" + this.c + ", url=" + this.a.j() + '}';
    }

    public final ny1 u() {
        return this.b;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public t22 a;
        public ny1 b;
        public int c;
        public String d;
        public ht0 e;
        public pu0.a f;
        public i32 g;
        public h32 h;
        public h32 i;
        public h32 j;
        public long k;
        public long l;
        public yc0 m;

        public a(h32 h32Var) {
            h32Var.getClass();
            this.c = -1;
            this.a = h32Var.G();
            this.b = h32Var.u();
            this.c = h32Var.e();
            this.d = h32Var.n();
            this.e = h32Var.g();
            this.f = h32Var.l().e();
            this.g = h32Var.a();
            this.h = h32Var.o();
            this.i = h32Var.c();
            this.j = h32Var.t();
            this.k = h32Var.L();
            this.l = h32Var.A();
            this.m = h32Var.f();
        }

        public final void A(h32 h32Var) {
            this.h = h32Var;
        }

        public final void B(h32 h32Var) {
            this.j = h32Var;
        }

        public final void C(ny1 ny1Var) {
            this.b = ny1Var;
        }

        public final void D(long j) {
            this.l = j;
        }

        public final void E(t22 t22Var) {
            this.a = t22Var;
        }

        public final void F(long j) {
            this.k = j;
        }

        public a a(String str, String str2) {
            str.getClass();
            str2.getClass();
            i().a(str, str2);
            return this;
        }

        public a b(i32 i32Var) {
            u(i32Var);
            return this;
        }

        public h32 c() {
            int i = this.c;
            if (i < 0) {
                zl1.a(vz0.h("code < 0: ", Integer.valueOf(h())));
                return null;
            }
            t22 t22Var = this.a;
            if (t22Var == null) {
                t72.a("request == null");
                return null;
            }
            ny1 ny1Var = this.b;
            if (ny1Var == null) {
                t72.a("protocol == null");
                return null;
            }
            String str = this.d;
            if (str != null) {
                return new h32(t22Var, ny1Var, str, i, this.e, this.f.d(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
            }
            t72.a("message == null");
            return null;
        }

        public a d(h32 h32Var) {
            f("cacheResponse", h32Var);
            v(h32Var);
            return this;
        }

        public final void e(h32 h32Var) {
            if (h32Var == null || h32Var.a() == null) {
                return;
            }
            kn.a("priorResponse.body != null");
        }

        public final void f(String str, h32 h32Var) {
            if (h32Var == null) {
                return;
            }
            if (h32Var.a() != null) {
                i23.a(vz0.h(str, ".body != null"));
                return;
            }
            if (h32Var.o() != null) {
                i23.a(vz0.h(str, ".networkResponse != null"));
            } else if (h32Var.c() != null) {
                i23.a(vz0.h(str, ".cacheResponse != null"));
            } else {
                if (h32Var.t() == null) {
                    return;
                }
                i23.a(vz0.h(str, ".priorResponse != null"));
            }
        }

        public a g(int i) {
            w(i);
            return this;
        }

        public final int h() {
            return this.c;
        }

        public final pu0.a i() {
            return this.f;
        }

        public a j(ht0 ht0Var) {
            x(ht0Var);
            return this;
        }

        public a k(String str, String str2) {
            str.getClass();
            str2.getClass();
            i().h(str, str2);
            return this;
        }

        public a l(pu0 pu0Var) {
            pu0Var.getClass();
            y(pu0Var.e());
            return this;
        }

        public final void m(yc0 yc0Var) {
            yc0Var.getClass();
            this.m = yc0Var;
        }

        public a n(String str) {
            str.getClass();
            z(str);
            return this;
        }

        public a o(h32 h32Var) {
            f("networkResponse", h32Var);
            A(h32Var);
            return this;
        }

        public a p(h32 h32Var) {
            e(h32Var);
            B(h32Var);
            return this;
        }

        public a q(ny1 ny1Var) {
            ny1Var.getClass();
            C(ny1Var);
            return this;
        }

        public a r(long j) {
            D(j);
            return this;
        }

        public a s(t22 t22Var) {
            t22Var.getClass();
            E(t22Var);
            return this;
        }

        public a t(long j) {
            F(j);
            return this;
        }

        public final void u(i32 i32Var) {
            this.g = i32Var;
        }

        public final void v(h32 h32Var) {
            this.i = h32Var;
        }

        public final void w(int i) {
            this.c = i;
        }

        public final void x(ht0 ht0Var) {
            this.e = ht0Var;
        }

        public final void y(pu0.a aVar) {
            aVar.getClass();
            this.f = aVar;
        }

        public final void z(String str) {
            this.d = str;
        }

        public a() {
            this.c = -1;
            this.f = new pu0.a();
        }
    }
}
