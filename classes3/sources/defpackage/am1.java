package defpackage;

import defpackage.ds1;
import defpackage.or;
import defpackage.pc0;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class am1 implements Cloneable, a {
    public static final b E = new b(null);
    public static final List F = l23.w(ny1.HTTP_2, ny1.HTTP_1_1);
    public static final List G = l23.w(bz.i, bz.k);
    public final int A;
    public final int B;
    public final long C;
    public final r42 D;
    public final a70 a;
    public final zy b;
    public final List c;
    public final List d;
    public final pc0.c e;
    public final boolean f;
    public final uj g;
    public final boolean h;
    public final boolean i;
    public final w10 j;
    public final wo k;
    public final q70 l;
    public final Proxy m;
    public final ProxySelector n;
    public final uj o;
    public final SocketFactory p;
    public final SSLSocketFactory q;
    public final X509TrustManager r;
    public final List s;
    public final List t;
    public final HostnameVerifier u;
    public final pr v;
    public final or w;
    public final int x;
    public final int y;
    public final int z;

    public am1(a aVar) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelectorG;
        aVar.getClass();
        this.a = aVar.t();
        this.b = aVar.q();
        this.c = l23.T(aVar.z());
        this.d = l23.T(aVar.B());
        this.e = aVar.v();
        this.f = aVar.I();
        this.g = aVar.k();
        this.h = aVar.w();
        this.i = aVar.x();
        this.j = aVar.s();
        this.k = aVar.l();
        this.l = aVar.u();
        this.m = aVar.E();
        if (aVar.E() != null) {
            proxySelectorG = pl1.a;
        } else {
            proxySelectorG = aVar.G();
            proxySelectorG = proxySelectorG == null ? ProxySelector.getDefault() : proxySelectorG;
            if (proxySelectorG == null) {
                proxySelectorG = pl1.a;
            }
        }
        this.n = proxySelectorG;
        this.o = aVar.F();
        this.p = aVar.K();
        List listR = aVar.r();
        this.s = listR;
        this.t = aVar.D();
        this.u = aVar.y();
        this.x = aVar.m();
        this.y = aVar.p();
        this.z = aVar.H();
        this.A = aVar.M();
        this.B = aVar.C();
        this.C = aVar.A();
        r42 r42VarJ = aVar.J();
        this.D = r42VarJ == null ? new r42() : r42VarJ;
        List list = listR;
        if ((list instanceof Collection) && list.isEmpty()) {
            this.q = null;
            this.w = null;
            this.r = null;
            this.v = pr.d;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((bz) it.next()).f()) {
                    if (aVar.L() != null) {
                        this.q = aVar.L();
                        or orVarN = aVar.n();
                        orVarN.getClass();
                        this.w = orVarN;
                        X509TrustManager x509TrustManagerN = aVar.N();
                        x509TrustManagerN.getClass();
                        this.r = x509TrustManagerN;
                        pr prVarO = aVar.o();
                        orVarN.getClass();
                        this.v = prVarO.e(orVarN);
                    } else {
                        ds1.a aVar2 = ds1.a;
                        X509TrustManager x509TrustManagerP = aVar2.g().p();
                        this.r = x509TrustManagerP;
                        ds1 ds1VarG = aVar2.g();
                        x509TrustManagerP.getClass();
                        this.q = ds1VarG.o(x509TrustManagerP);
                        or.a aVar3 = or.a;
                        x509TrustManagerP.getClass();
                        or orVarA = aVar3.a(x509TrustManagerP);
                        this.w = orVarA;
                        pr prVarO2 = aVar.o();
                        orVarA.getClass();
                        this.v = prVarO2.e(orVarA);
                    }
                }
            }
            this.q = null;
            this.w = null;
            this.r = null;
            this.v = pr.d;
        }
        M();
    }

    public final List A() {
        return this.d;
    }

    public a B() {
        return new a(this);
    }

    public final int C() {
        return this.B;
    }

    public final List D() {
        return this.t;
    }

    public final Proxy E() {
        return this.m;
    }

    public final uj F() {
        return this.o;
    }

    public final ProxySelector G() {
        return this.n;
    }

    public final int H() {
        return this.z;
    }

    public final boolean I() {
        return this.f;
    }

    public final SocketFactory J() {
        return this.p;
    }

    public final SSLSocketFactory K() {
        SSLSocketFactory sSLSocketFactory = this.q;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        t72.a("CLEARTEXT-only client");
        return null;
    }

    public final void M() {
        if (this.c.contains(null)) {
            zl1.a(vz0.h("Null interceptor: ", y()));
            return;
        }
        if (this.d.contains(null)) {
            zl1.a(vz0.h("Null network interceptor: ", A()));
            return;
        }
        List list = this.s;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((bz) it.next()).f()) {
                    if (this.q == null) {
                        t72.a("sslSocketFactory == null");
                        return;
                    } else if (this.w == null) {
                        t72.a("certificateChainCleaner == null");
                        return;
                    } else {
                        if (this.r != null) {
                            return;
                        }
                        t72.a("x509TrustManager == null");
                        return;
                    }
                }
            }
        }
        if (this.q != null) {
            t72.a("Check failed.");
            return;
        }
        if (this.w != null) {
            t72.a("Check failed.");
        } else if (this.r != null) {
            t72.a("Check failed.");
        } else {
            if (vz0.a(this.v, pr.d)) {
                return;
            }
            t72.a("Check failed.");
        }
    }

    public final int N() {
        return this.A;
    }

    public final X509TrustManager O() {
        return this.r;
    }

    public gp a(t22 t22Var) {
        t22Var.getClass();
        return new t02(this, t22Var, false);
    }

    public Object clone() {
        return super.clone();
    }

    public final uj g() {
        return this.g;
    }

    public final wo h() {
        return this.k;
    }

    public final int i() {
        return this.x;
    }

    public final or j() {
        return this.w;
    }

    public final pr l() {
        return this.v;
    }

    public final int m() {
        return this.y;
    }

    public final zy n() {
        return this.b;
    }

    public final List p() {
        return this.s;
    }

    public final w10 q() {
        return this.j;
    }

    public final a70 r() {
        return this.a;
    }

    public final q70 s() {
        return this.l;
    }

    public final pc0.c t() {
        return this.e;
    }

    public final boolean u() {
        return this.h;
    }

    public final boolean v() {
        return this.i;
    }

    public final r42 w() {
        return this.D;
    }

    public final HostnameVerifier x() {
        return this.u;
    }

    public final List y() {
        return this.c;
    }

    public final long z() {
        return this.C;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final List a() {
            return am1.G;
        }

        public final List b() {
            return am1.F;
        }

        public b() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public int A;
        public int B;
        public long C;
        public r42 D;
        public a70 a;
        public zy b;
        public final List c;
        public final List d;
        public pc0.c e;
        public boolean f;
        public uj g;
        public boolean h;
        public boolean i;
        public w10 j;
        public wo k;
        public q70 l;
        public Proxy m;
        public ProxySelector n;
        public uj o;
        public SocketFactory p;
        public SSLSocketFactory q;
        public X509TrustManager r;
        public List s;
        public List t;
        public HostnameVerifier u;
        public pr v;
        public or w;
        public int x;
        public int y;
        public int z;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(am1 am1Var) {
            this();
            am1Var.getClass();
            this.a = am1Var.r();
            this.b = am1Var.n();
            yv.B(this.c, am1Var.y());
            yv.B(this.d, am1Var.A());
            this.e = am1Var.t();
            this.f = am1Var.I();
            this.g = am1Var.g();
            this.h = am1Var.u();
            this.i = am1Var.v();
            this.j = am1Var.q();
            this.k = am1Var.h();
            this.l = am1Var.s();
            this.m = am1Var.E();
            this.n = am1Var.G();
            this.o = am1Var.F();
            this.p = am1Var.J();
            this.q = am1Var.q;
            this.r = am1Var.O();
            this.s = am1Var.p();
            this.t = am1Var.D();
            this.u = am1Var.x();
            this.v = am1Var.l();
            this.w = am1Var.j();
            this.x = am1Var.i();
            this.y = am1Var.m();
            this.z = am1Var.H();
            this.A = am1Var.N();
            this.B = am1Var.C();
            this.C = am1Var.z();
            this.D = am1Var.w();
        }

        public final long A() {
            return this.C;
        }

        public final List B() {
            return this.d;
        }

        public final int C() {
            return this.B;
        }

        public final List D() {
            return this.t;
        }

        public final Proxy E() {
            return this.m;
        }

        public final uj F() {
            return this.o;
        }

        public final ProxySelector G() {
            return this.n;
        }

        public final int H() {
            return this.z;
        }

        public final boolean I() {
            return this.f;
        }

        public final r42 J() {
            return this.D;
        }

        public final SocketFactory K() {
            return this.p;
        }

        public final SSLSocketFactory L() {
            return this.q;
        }

        public final int M() {
            return this.A;
        }

        public final X509TrustManager N() {
            return this.r;
        }

        public final a O(ProxySelector proxySelector) {
            proxySelector.getClass();
            if (!vz0.a(proxySelector, G())) {
                Z(null);
            }
            X(proxySelector);
            return this;
        }

        public final a P(long j, TimeUnit timeUnit) {
            timeUnit.getClass();
            Y(l23.k("timeout", j, timeUnit));
            return this;
        }

        public final void Q(wo woVar) {
            this.k = woVar;
        }

        public final void R(int i) {
            this.x = i;
        }

        public final void S(int i) {
            this.y = i;
        }

        public final void T(zy zyVar) {
            zyVar.getClass();
            this.b = zyVar;
        }

        public final void U(a70 a70Var) {
            a70Var.getClass();
            this.a = a70Var;
        }

        public final void V(boolean z) {
            this.h = z;
        }

        public final void W(boolean z) {
            this.i = z;
        }

        public final void X(ProxySelector proxySelector) {
            this.n = proxySelector;
        }

        public final void Y(int i) {
            this.z = i;
        }

        public final void Z(r42 r42Var) {
            this.D = r42Var;
        }

        public final a a(tz0 tz0Var) {
            tz0Var.getClass();
            z().add(tz0Var);
            return this;
        }

        public final void a0(int i) {
            this.A = i;
        }

        public final a b(tz0 tz0Var) {
            tz0Var.getClass();
            B().add(tz0Var);
            return this;
        }

        public final a b0(long j, TimeUnit timeUnit) {
            timeUnit.getClass();
            a0(l23.k("timeout", j, timeUnit));
            return this;
        }

        public final am1 c() {
            return new am1(this);
        }

        public final a d(wo woVar) {
            Q(woVar);
            return this;
        }

        public final a e(long j, TimeUnit timeUnit) {
            timeUnit.getClass();
            R(l23.k("timeout", j, timeUnit));
            return this;
        }

        public final a f(long j, TimeUnit timeUnit) {
            timeUnit.getClass();
            S(l23.k("timeout", j, timeUnit));
            return this;
        }

        public final a g(zy zyVar) {
            zyVar.getClass();
            T(zyVar);
            return this;
        }

        public final a h(a70 a70Var) {
            a70Var.getClass();
            U(a70Var);
            return this;
        }

        public final a i(boolean z) {
            V(z);
            return this;
        }

        public final a j(boolean z) {
            W(z);
            return this;
        }

        public final uj k() {
            return this.g;
        }

        public final wo l() {
            return this.k;
        }

        public final int m() {
            return this.x;
        }

        public final or n() {
            return this.w;
        }

        public final pr o() {
            return this.v;
        }

        public final int p() {
            return this.y;
        }

        public final zy q() {
            return this.b;
        }

        public final List r() {
            return this.s;
        }

        public final w10 s() {
            return this.j;
        }

        public final a70 t() {
            return this.a;
        }

        public final q70 u() {
            return this.l;
        }

        public final pc0.c v() {
            return this.e;
        }

        public final boolean w() {
            return this.h;
        }

        public final boolean x() {
            return this.i;
        }

        public final HostnameVerifier y() {
            return this.u;
        }

        public final List z() {
            return this.c;
        }

        public a() {
            this.a = new a70();
            this.b = new zy();
            this.c = new ArrayList();
            this.d = new ArrayList();
            this.e = l23.g(pc0.b);
            this.f = true;
            uj ujVar = uj.b;
            this.g = ujVar;
            this.h = true;
            this.i = true;
            this.j = w10.b;
            this.l = q70.b;
            this.o = ujVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            socketFactory.getClass();
            this.p = socketFactory;
            b bVar = am1.E;
            this.s = bVar.a();
            this.t = bVar.b();
            this.u = yl1.a;
            this.v = pr.d;
            this.y = 10000;
            this.z = 10000;
            this.A = 10000;
            this.C = 1024L;
        }
    }

    public am1() {
        this(new a());
    }
}
