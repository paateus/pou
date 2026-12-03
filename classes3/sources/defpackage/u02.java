package defpackage;

import defpackage.h32;
import defpackage.ht0;
import defpackage.rw0;
import defpackage.t22;
import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class u02 extends rw0.c implements xy {
    public static final a t = new a(null);
    public final v02 c;
    public final q42 d;
    public Socket e;
    public Socket f;
    public ht0 g;
    public ny1 h;
    public rw0 i;
    public xn j;
    public wn k;
    public boolean l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public int q;
    public final List r;
    public long s;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            iArr[Proxy.Type.HTTP.ordinal()] = 2;
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends t71 implements lm0 {
        public final /* synthetic */ pr i;
        public final /* synthetic */ ht0 j;
        public final /* synthetic */ u3 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(pr prVar, ht0 ht0Var, u3 u3Var) {
            super(0);
            this.i = prVar;
            this.j = ht0Var;
            this.k = u3Var;
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            or orVarD = this.i.d();
            orVarD.getClass();
            return orVarD.a(this.j.d(), this.k.l().h());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d extends t71 implements lm0 {
        public d() {
            super(0);
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            ht0 ht0Var = u02.this.g;
            ht0Var.getClass();
            List listD = ht0Var.d();
            ArrayList arrayList = new ArrayList(uv.w(listD, 10));
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                arrayList.add((X509Certificate) ((Certificate) it.next()));
            }
            return arrayList;
        }
    }

    public u02(v02 v02Var, q42 q42Var) {
        v02Var.getClass();
        q42Var.getClass();
        this.c = v02Var;
        this.d = q42Var;
        this.q = 1;
        this.r = new ArrayList();
        this.s = Long.MAX_VALUE;
    }

    public final boolean A(List list) {
        List<q42> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (q42 q42Var : list2) {
            Proxy.Type type = q42Var.b().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.d.b().type() == type2 && vz0.a(this.d.d(), q42Var.d())) {
                return true;
            }
        }
        return false;
    }

    public final void B(long j) {
        this.s = j;
    }

    public final void C(boolean z) {
        this.l = z;
    }

    public Socket D() {
        Socket socket = this.f;
        socket.getClass();
        return socket;
    }

    public final void E(int i) throws SocketException {
        Socket socket = this.f;
        socket.getClass();
        xn xnVar = this.j;
        xnVar.getClass();
        wn wnVar = this.k;
        wnVar.getClass();
        socket.setSoTimeout(0);
        rw0 rw0VarA = new rw0.a(true, uu2.i).s(socket, this.d.a().l().h(), xnVar, wnVar).k(this).l(i).a();
        this.i = rw0VarA;
        this.q = rw0.C.a().d();
        rw0.X0(rw0VarA, false, null, 3, null);
    }

    public final boolean F(ex0 ex0Var) {
        ht0 ht0Var;
        if (l23.h && !Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", this);
            return false;
        }
        ex0 ex0VarL = this.d.a().l();
        if (ex0Var.l() != ex0VarL.l()) {
            return false;
        }
        if (vz0.a(ex0Var.h(), ex0VarL.h())) {
            return true;
        }
        if (!this.m && (ht0Var = this.g) != null) {
            ht0Var.getClass();
            if (e(ex0Var, ht0Var)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void G(t02 t02Var, IOException iOException) {
        try {
            t02Var.getClass();
            if (iOException instanceof br2) {
                if (((br2) iOException).a == nc0.REFUSED_STREAM) {
                    int i = this.p + 1;
                    this.p = i;
                    if (i > 1) {
                        this.l = true;
                        this.n++;
                    }
                } else if (((br2) iOException).a != nc0.CANCEL || !t02Var.v()) {
                    this.l = true;
                    this.n++;
                }
            } else if (!v() || (iOException instanceof az)) {
                this.l = true;
                if (this.o == 0) {
                    if (iOException != null) {
                        g(t02Var.m(), this.d, iOException);
                    }
                    this.n++;
                }
            }
        } finally {
        }
    }

    @Override // rw0.c
    public synchronized void a(rw0 rw0Var, yj2 yj2Var) {
        rw0Var.getClass();
        yj2Var.getClass();
        this.q = yj2Var.d();
    }

    @Override // rw0.c
    public void b(uw0 uw0Var) {
        uw0Var.getClass();
        uw0Var.d(nc0.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.e;
        if (socket == null) {
            return;
        }
        l23.n(socket);
    }

    public final boolean e(ex0 ex0Var, ht0 ht0Var) {
        List listD = ht0Var.d();
        return !listD.isEmpty() && yl1.a.e(ex0Var.h(), (X509Certificate) listD.get(0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013e A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, ny1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, int i2, int i3, int i4, boolean z, gp gpVar, pc0 pc0Var) throws Throwable {
        pc0 pc0Var2;
        gp gpVar2;
        IOException iOException;
        Socket socket;
        Socket socket2;
        gpVar.getClass();
        pc0Var.getClass();
        if (this.h != null) {
            t72.a("already connected");
            return;
        }
        List listB = this.d.a().b();
        cz czVar = new cz(listB);
        if (this.d.a().k() != null) {
            ?? F = this.d.a().f();
            ?? r1 = ny1.H2_PRIOR_KNOWLEDGE;
            boolean zContains = F.contains(r1);
            pc0Var2 = r1;
            if (zContains) {
                throw new s42(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
            }
        } else {
            if (!listB.contains(bz.k)) {
                throw new s42(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strH = this.d.a().l().h();
            ?? J = ds1.a.g().j(strH);
            pc0Var2 = J;
            if (J == 0) {
                throw new s42(new UnknownServiceException("CLEARTEXT communication to " + strH + " not permitted by network security policy"));
            }
        }
        s42 s42Var = null;
        do {
            try {
                try {
                } catch (IOException e) {
                    e = e;
                }
            } catch (IOException e2) {
                e = e2;
                gpVar2 = gpVar;
                pc0Var2 = pc0Var;
            }
            try {
                if (this.d.c()) {
                    try {
                        j(i, i2, i3, gpVar, pc0Var);
                        gpVar2 = gpVar;
                        pc0Var2 = pc0Var;
                        if (this.e == null) {
                        }
                        if (!this.d.c() && this.e == null) {
                            throw new s42(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.s = System.nanoTime();
                        return;
                    } catch (IOException e3) {
                        e = e3;
                        gpVar2 = gpVar;
                        pc0Var2 = pc0Var;
                        iOException = e;
                        socket = this.f;
                        if (socket != null) {
                            l23.n(socket);
                        }
                        socket2 = this.e;
                        if (socket2 != null) {
                            l23.n(socket2);
                        }
                        this.f = null;
                        this.e = null;
                        this.j = null;
                        this.k = null;
                        this.g = null;
                        this.h = null;
                        this.i = null;
                        this.q = 1;
                        pc0Var2.i(gpVar2, this.d.d(), this.d.b(), null, iOException);
                        if (s42Var != null) {
                            s42Var = new s42(iOException);
                        } else {
                            s42Var.a(iOException);
                        }
                        if (z) {
                            throw s42Var;
                        }
                    }
                } else {
                    gpVar2 = gpVar;
                    pc0 pc0Var3 = pc0Var;
                    h(i, i2, gpVar2, pc0Var3);
                    pc0Var2 = pc0Var3;
                }
                m(czVar, i4, gpVar2, pc0Var2);
                pc0Var2.h(gpVar2, this.d.d(), this.d.b(), this.h);
                if (!this.d.c()) {
                }
                this.s = System.nanoTime();
                return;
            } catch (IOException e4) {
                e = e4;
                iOException = e;
                socket = this.f;
                if (socket != null) {
                }
                socket2 = this.e;
                if (socket2 != null) {
                }
                this.f = null;
                this.e = null;
                this.j = null;
                this.k = null;
                this.g = null;
                this.h = null;
                this.i = null;
                this.q = 1;
                pc0Var2.i(gpVar2, this.d.d(), this.d.b(), null, iOException);
                if (s42Var != null) {
                }
                if (z) {
                }
            }
        } while (czVar.b(iOException));
        throw s42Var;
    }

    public final void g(am1 am1Var, q42 q42Var, IOException iOException) {
        am1Var.getClass();
        q42Var.getClass();
        iOException.getClass();
        if (q42Var.b().type() != Proxy.Type.DIRECT) {
            u3 u3VarA = q42Var.a();
            u3VarA.i().connectFailed(u3VarA.l().q(), q42Var.b().address(), iOException);
        }
        am1Var.w().b(q42Var);
    }

    public final void h(int i, int i2, gp gpVar, pc0 pc0Var) throws IOException {
        Socket socketCreateSocket;
        Proxy proxyB = this.d.b();
        u3 u3VarA = this.d.a();
        Proxy.Type type = proxyB.type();
        int i3 = type == null ? -1 : b.a[type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            socketCreateSocket = u3VarA.j().createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(proxyB);
        }
        this.e = socketCreateSocket;
        pc0Var.j(gpVar, this.d.d(), proxyB);
        socketCreateSocket.setSoTimeout(i2);
        try {
            ds1.a.g().f(socketCreateSocket, this.d.d(), i);
            try {
                this.j = bm1.d(bm1.l(socketCreateSocket));
                this.k = bm1.c(bm1.h(socketCreateSocket));
            } catch (NullPointerException e) {
                if (vz0.a(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException(vz0.h("Failed to connect to ", this.d.d()));
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void i(cz czVar) throws Throwable {
        u3 u3VarA = this.d.a();
        SSLSocketFactory sSLSocketFactoryK = u3VarA.k();
        SSLSocket sSLSocket = null;
        try {
            sSLSocketFactoryK.getClass();
            Socket socketCreateSocket = sSLSocketFactoryK.createSocket(this.e, u3VarA.l().h(), u3VarA.l().l(), true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                bz bzVarA = czVar.a(sSLSocket2);
                if (bzVarA.h()) {
                    ds1.a.g().e(sSLSocket2, u3VarA.l().h(), u3VarA.f());
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                ht0.a aVar = ht0.e;
                session.getClass();
                ht0 ht0VarB = aVar.b(session);
                HostnameVerifier hostnameVerifierE = u3VarA.e();
                hostnameVerifierE.getClass();
                if (hostnameVerifierE.verify(u3VarA.l().h(), session)) {
                    pr prVarA = u3VarA.a();
                    prVarA.getClass();
                    this.g = new ht0(ht0VarB.e(), ht0VarB.a(), ht0VarB.c(), new c(prVarA, ht0VarB, u3VarA));
                    prVarA.b(u3VarA.l().h(), new d());
                    String strH = bzVarA.h() ? ds1.a.g().h(sSLSocket2) : null;
                    this.f = sSLSocket2;
                    this.j = bm1.d(bm1.l(sSLSocket2));
                    this.k = bm1.c(bm1.h(sSLSocket2));
                    this.h = strH != null ? ny1.b.a(strH) : ny1.HTTP_1_1;
                    ds1.a.g().b(sSLSocket2);
                    return;
                }
                List listD = ht0VarB.d();
                if (listD.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + u3VarA.l().h() + " not verified (no certificates)");
                }
                X509Certificate x509Certificate = (X509Certificate) listD.get(0);
                throw new SSLPeerUnverifiedException(tr2.l("\n              |Hostname " + u3VarA.l().h() + " not verified:\n              |    certificate: " + pr.c.a(x509Certificate) + "\n              |    DN: " + ((Object) x509Certificate.getSubjectDN().getName()) + "\n              |    subjectAltNames: " + yl1.a.a(x509Certificate) + "\n              ", (String) null, 1, (Object) null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    ds1.a.g().b(sSLSocket);
                }
                if (sSLSocket != null) {
                    l23.n(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void j(int i, int i2, int i3, gp gpVar, pc0 pc0Var) throws IOException {
        t22 t22VarL = l();
        ex0 ex0VarJ = t22VarL.j();
        int i4 = 0;
        while (i4 < 21) {
            i4++;
            h(i, i2, gpVar, pc0Var);
            t22VarL = k(i2, i3, t22VarL, ex0VarJ);
            if (t22VarL == null) {
                return;
            }
            Socket socket = this.e;
            if (socket != null) {
                l23.n(socket);
            }
            this.e = null;
            this.k = null;
            this.j = null;
            pc0Var.h(gpVar, this.d.d(), this.d.b(), null);
        }
    }

    public final t22 k(int i, int i2, t22 t22Var, ex0 ex0Var) throws IOException {
        String str = "CONNECT " + l23.R(ex0Var, true) + " HTTP/1.1";
        while (true) {
            xn xnVar = this.j;
            xnVar.getClass();
            wn wnVar = this.k;
            wnVar.getClass();
            pw0 pw0Var = new pw0(null, this, xnVar, wnVar);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xnVar.timeout().g(i, timeUnit);
            wnVar.timeout().g(i2, timeUnit);
            pw0Var.A(t22Var.e(), str);
            pw0Var.b();
            h32.a aVarE = pw0Var.e(false);
            aVarE.getClass();
            h32 h32VarC = aVarE.s(t22Var).c();
            pw0Var.z(h32VarC);
            int iE = h32VarC.e();
            if (iE == 200) {
                if (xnVar.i().K() && wnVar.i().K()) {
                    return null;
                }
                uq0.a("TLS tunnel buffered too many bytes!");
                return null;
            }
            if (iE != 407) {
                uq0.a(vz0.h("Unexpected response code for CONNECT: ", Integer.valueOf(h32VarC.e())));
                return null;
            }
            t22 t22VarA = this.d.a().h().a(this.d, h32VarC);
            if (t22VarA == null) {
                uq0.a("Failed to authenticate with proxy");
                return null;
            }
            if (as2.z("close", h32.k(h32VarC, "Connection", null, 2, null), true)) {
                return t22VarA;
            }
            t22Var = t22VarA;
        }
    }

    public final t22 l() {
        t22 t22VarB = new t22.a().o(this.d.a().l()).h("CONNECT", null).f("Host", l23.R(this.d.a().l(), true)).f("Proxy-Connection", "Keep-Alive").f("User-Agent", "okhttp/4.11.0").b();
        t22 t22VarA = this.d.a().h().a(this.d, new h32.a().s(t22VarB).q(ny1.HTTP_1_1).g(407).n("Preemptive Authenticate").b(l23.c).t(-1L).r(-1L).k("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return t22VarA == null ? t22VarB : t22VarA;
    }

    public final void m(cz czVar, int i, gp gpVar, pc0 pc0Var) throws Throwable {
        if (this.d.a().k() != null) {
            pc0Var.C(gpVar);
            i(czVar);
            pc0Var.B(gpVar, this.g);
            if (this.h == ny1.HTTP_2) {
                E(i);
                return;
            }
            return;
        }
        List listF = this.d.a().f();
        ny1 ny1Var = ny1.H2_PRIOR_KNOWLEDGE;
        boolean zContains = listF.contains(ny1Var);
        Socket socket = this.e;
        if (!zContains) {
            this.f = socket;
            this.h = ny1.HTTP_1_1;
        } else {
            this.f = socket;
            this.h = ny1Var;
            E(i);
        }
    }

    public final List n() {
        return this.r;
    }

    public final long o() {
        return this.s;
    }

    public final boolean p() {
        return this.l;
    }

    public final int q() {
        return this.n;
    }

    public ht0 r() {
        return this.g;
    }

    public final synchronized void s() {
        this.o++;
    }

    public final boolean t(u3 u3Var, List list) {
        u3Var.getClass();
        if (l23.h && !Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", this);
            return false;
        }
        if (this.r.size() >= this.q || this.l || !this.d.a().d(u3Var)) {
            return false;
        }
        if (vz0.a(u3Var.l().h(), z().a().l().h())) {
            return true;
        }
        if (this.i == null || list == null || !A(list) || u3Var.e() != yl1.a || !F(u3Var.l())) {
            return false;
        }
        try {
            pr prVarA = u3Var.a();
            prVarA.getClass();
            String strH = u3Var.l().h();
            ht0 ht0VarR = r();
            ht0VarR.getClass();
            prVarA.a(strH, ht0VarR.d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public String toString() {
        jt jtVarA;
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.d.a().l().h());
        sb.append(':');
        sb.append(this.d.a().l().l());
        sb.append(", proxy=");
        sb.append(this.d.b());
        sb.append(" hostAddress=");
        sb.append(this.d.d());
        sb.append(" cipherSuite=");
        ht0 ht0Var = this.g;
        Object obj = "none";
        if (ht0Var != null && (jtVarA = ht0Var.a()) != null) {
            obj = jtVarA;
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.h);
        sb.append('}');
        return sb.toString();
    }

    public final boolean u(boolean z) {
        long jO;
        if (l23.h && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return false;
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.e;
        socket.getClass();
        Socket socket2 = this.f;
        socket2.getClass();
        xn xnVar = this.j;
        xnVar.getClass();
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        rw0 rw0Var = this.i;
        if (rw0Var != null) {
            return rw0Var.z0(jNanoTime);
        }
        synchronized (this) {
            jO = jNanoTime - o();
        }
        if (jO < 10000000000L || !z) {
            return true;
        }
        return l23.G(socket2, xnVar);
    }

    public final boolean v() {
        return this.i != null;
    }

    public final zc0 w(am1 am1Var, w02 w02Var) throws SocketException {
        am1Var.getClass();
        w02Var.getClass();
        Socket socket = this.f;
        socket.getClass();
        xn xnVar = this.j;
        xnVar.getClass();
        wn wnVar = this.k;
        wnVar.getClass();
        rw0 rw0Var = this.i;
        if (rw0Var != null) {
            return new sw0(am1Var, this, w02Var, rw0Var);
        }
        socket.setSoTimeout(w02Var.k());
        cw2 cw2VarTimeout = xnVar.timeout();
        long jH = w02Var.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cw2VarTimeout.g(jH, timeUnit);
        wnVar.timeout().g(w02Var.j(), timeUnit);
        return new pw0(am1Var, this, xnVar, wnVar);
    }

    public final synchronized void x() {
        this.m = true;
    }

    public final synchronized void y() {
        this.l = true;
    }

    public q42 z() {
        return this.d;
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
