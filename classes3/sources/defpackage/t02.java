package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class t02 implements gp {
    public final am1 a;
    public final t22 b;
    public final boolean c;
    public final v02 d;
    public final pc0 e;
    public final c f;
    public final AtomicBoolean g;
    public Object h;
    public ad0 i;
    public u02 j;
    public boolean k;
    public yc0 l;
    public boolean m;
    public boolean n;
    public boolean o;
    public volatile boolean p;
    public volatile yc0 q;
    public volatile u02 r;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class a implements Runnable {
        public final lp a;
        public volatile AtomicInteger b;
        public final /* synthetic */ t02 c;

        public a(t02 t02Var, lp lpVar) {
            t02Var.getClass();
            lpVar.getClass();
            this.c = t02Var;
            this.a = lpVar;
            this.b = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            executorService.getClass();
            a70 a70VarR = this.c.m().r();
            if (l23.h && Thread.holdsLock(a70VarR)) {
                z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", a70VarR);
                return;
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    this.c.x(interruptedIOException);
                    this.a.onFailure(this.c, interruptedIOException);
                    this.c.m().r().f(this);
                }
            } catch (Throwable th) {
                this.c.m().r().f(this);
                throw th;
            }
        }

        public final t02 b() {
            return this.c;
        }

        public final AtomicInteger c() {
            return this.b;
        }

        public final String d() {
            return this.c.s().j().h();
        }

        public final void e(a aVar) {
            aVar.getClass();
            this.b = aVar.b;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            Throwable th;
            IOException e;
            am1 am1VarM;
            String strH = vz0.h("OkHttp ", this.c.y());
            t02 t02Var = this.c;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(strH);
            try {
                t02Var.f.t();
                try {
                    try {
                        z = true;
                        try {
                            this.a.onResponse(t02Var, t02Var.t());
                            am1VarM = t02Var.m();
                        } catch (IOException e2) {
                            e = e2;
                            if (z) {
                                ds1.a.g().k(vz0.h("Callback failure for ", t02Var.E()), 4, e);
                            } else {
                                this.a.onFailure(t02Var, e);
                            }
                            am1VarM = t02Var.m();
                            am1VarM.r().f(this);
                        } catch (Throwable th2) {
                            th = th2;
                            t02Var.cancel();
                            if (!z) {
                                IOException iOException = new IOException(vz0.h("canceled due to ", th));
                                xc0.a(iOException, th);
                                this.a.onFailure(t02Var, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        t02Var.m().r().f(this);
                        throw th3;
                    }
                } catch (IOException e3) {
                    z = false;
                    e = e3;
                } catch (Throwable th4) {
                    z = false;
                    th = th4;
                }
                am1VarM.r().f(this);
            } finally {
                threadCurrentThread.setName(name);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends WeakReference {
        public final Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t02 t02Var, Object obj) {
            super(t02Var);
            t02Var.getClass();
            this.a = obj;
        }

        public final Object a() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends rj {
        public c() {
        }

        @Override // defpackage.rj
        public void z() {
            t02.this.cancel();
        }
    }

    public t02(am1 am1Var, t22 t22Var, boolean z) {
        am1Var.getClass();
        t22Var.getClass();
        this.a = am1Var;
        this.b = t22Var;
        this.c = z;
        this.d = am1Var.n().b();
        this.e = am1Var.t().a(this);
        c cVar = new c();
        cVar.g(m().i(), TimeUnit.MILLISECONDS);
        this.f = cVar;
        this.g = new AtomicBoolean();
        this.o = true;
    }

    public final boolean A() {
        ad0 ad0Var = this.i;
        ad0Var.getClass();
        return ad0Var.e();
    }

    public final void B(u02 u02Var) {
        this.r = u02Var;
    }

    public final void C() {
        if (this.k) {
            t72.a("Check failed.");
        } else {
            this.k = true;
            this.f.u();
        }
    }

    public final IOException D(IOException iOException) {
        if (this.k || !this.f.u()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final String E() {
        StringBuilder sb = new StringBuilder();
        sb.append(v() ? "canceled " : "");
        sb.append(this.c ? "web socket" : "call");
        sb.append(" to ");
        sb.append(y());
        return sb.toString();
    }

    public void L(lp lpVar) {
        lpVar.getClass();
        if (!this.g.compareAndSet(false, true)) {
            t72.a("Already Executed");
        } else {
            g();
            this.a.r().a(new a(this, lpVar));
        }
    }

    public void cancel() {
        if (this.p) {
            return;
        }
        this.p = true;
        yc0 yc0Var = this.q;
        if (yc0Var != null) {
            yc0Var.b();
        }
        u02 u02Var = this.r;
        if (u02Var != null) {
            u02Var.d();
        }
        this.e.g(this);
    }

    public final void d(u02 u02Var) {
        u02Var.getClass();
        if (l23.h && !Thread.holdsLock(u02Var)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", u02Var);
        } else if (this.j != null) {
            t72.a("Check failed.");
        } else {
            this.j = u02Var;
            u02Var.n().add(new b(this, this.h));
        }
    }

    public final IOException f(IOException iOException) throws IOException {
        Socket socketZ;
        boolean z = l23.h;
        if (z && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return null;
        }
        u02 u02Var = this.j;
        if (u02Var != null) {
            if (z && Thread.holdsLock(u02Var)) {
                z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", u02Var);
                return null;
            }
            synchronized (u02Var) {
                socketZ = z();
            }
            if (this.j == null) {
                if (socketZ != null) {
                    l23.n(socketZ);
                }
                this.e.l(this, u02Var);
            } else if (socketZ != null) {
                t72.a("Check failed.");
                return null;
            }
        }
        IOException iOExceptionD = D(iOException);
        pc0 pc0Var = this.e;
        if (iOException == null) {
            pc0Var.d(this);
            return iOExceptionD;
        }
        iOExceptionD.getClass();
        pc0Var.e(this, iOExceptionD);
        return iOExceptionD;
    }

    public final void g() {
        this.h = ds1.a.g().i("response.body().close()");
        this.e.f(this);
    }

    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public t02 clone() {
        return new t02(this.a, this.b, this.c);
    }

    public final u3 i(ex0 ex0Var) {
        SSLSocketFactory sSLSocketFactoryK;
        HostnameVerifier hostnameVerifierX;
        pr prVarL;
        if (ex0Var.i()) {
            sSLSocketFactoryK = this.a.K();
            hostnameVerifierX = this.a.x();
            prVarL = this.a.l();
        } else {
            sSLSocketFactoryK = null;
            hostnameVerifierX = null;
            prVarL = null;
        }
        return new u3(ex0Var.h(), ex0Var.l(), this.a.s(), this.a.J(), sSLSocketFactoryK, hostnameVerifierX, prVarL, this.a.F(), this.a.E(), this.a.D(), this.a.p(), this.a.G());
    }

    public final void j(t22 t22Var, boolean z) {
        t22Var.getClass();
        if (this.l != null) {
            t72.a("Check failed.");
            return;
        }
        synchronized (this) {
            if (this.n) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.m) {
                throw new IllegalStateException("Check failed.");
            }
            j03 j03Var = j03.a;
        }
        if (z) {
            this.i = new ad0(this.d, i(t22Var.j()), this, this.e);
        }
    }

    public h32 k() {
        if (!this.g.compareAndSet(false, true)) {
            t72.a("Already Executed");
            return null;
        }
        this.f.t();
        g();
        try {
            this.a.r().b(this);
            return t();
        } finally {
            this.a.r().g(this);
        }
    }

    public final void l(boolean z) {
        yc0 yc0Var;
        synchronized (this) {
            if (!this.o) {
                throw new IllegalStateException("released");
            }
            j03 j03Var = j03.a;
        }
        if (z && (yc0Var = this.q) != null) {
            yc0Var.d();
        }
        this.l = null;
    }

    public final am1 m() {
        return this.a;
    }

    public final u02 n() {
        return this.j;
    }

    public final pc0 p() {
        return this.e;
    }

    public final boolean q() {
        return this.c;
    }

    public final yc0 r() {
        return this.l;
    }

    public final t22 s() {
        return this.b;
    }

    public final h32 t() {
        ArrayList arrayList = new ArrayList();
        yv.B(arrayList, this.a.y());
        arrayList.add(new s32(this.a));
        arrayList.add(new gn(this.a.q()));
        arrayList.add(new ap(this.a.h()));
        arrayList.add(vy.a);
        if (!this.c) {
            yv.B(arrayList, this.a.A());
        }
        arrayList.add(new hp(this.c));
        try {
            try {
                h32 h32VarA = new w02(this, arrayList, 0, null, this.b, this.a.m(), this.a.H(), this.a.N()).a(this.b);
                if (v()) {
                    l23.m(h32VarA);
                    throw new IOException("Canceled");
                }
                x(null);
                return h32VarA;
            } catch (IOException e) {
                IOException iOExceptionX = x(e);
                if (iOExceptionX == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw iOExceptionX;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                x(null);
            }
            throw th;
        }
    }

    public final yc0 u(w02 w02Var) throws IOException {
        w02Var.getClass();
        synchronized (this) {
            if (!this.o) {
                throw new IllegalStateException("released");
            }
            if (this.n) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.m) {
                throw new IllegalStateException("Check failed.");
            }
            j03 j03Var = j03.a;
        }
        ad0 ad0Var = this.i;
        ad0Var.getClass();
        yc0 yc0Var = new yc0(this, this.e, ad0Var, ad0Var.a(this.a, w02Var));
        this.l = yc0Var;
        this.q = yc0Var;
        synchronized (this) {
            this.m = true;
            this.n = true;
        }
        if (!this.p) {
            return yc0Var;
        }
        uq0.a("Canceled");
        return null;
    }

    public boolean v() {
        return this.p;
    }

    public final IOException w(yc0 yc0Var, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        yc0Var.getClass();
        if (vz0.a(yc0Var, this.q)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (!this.m) {
                            if (z2 || !this.n) {
                                z4 = false;
                            }
                            j03 j03Var = j03.a;
                        }
                        if (z) {
                            this.m = false;
                        }
                        if (z2) {
                            this.n = false;
                        }
                        boolean z5 = this.m;
                        boolean z6 = (z5 || this.n) ? false : true;
                        if (!z5 && !this.n && !this.o) {
                            z3 = true;
                        }
                        z4 = z3;
                        z3 = z6;
                        j03 j03Var2 = j03.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                    j03 j03Var22 = j03.a;
                }
            }
            if (z3) {
                this.q = null;
                u02 u02Var = this.j;
                if (u02Var != null) {
                    u02Var.s();
                }
            }
            if (z4) {
                return f(iOException);
            }
        }
        return iOException;
    }

    public final IOException x(IOException iOException) {
        boolean z;
        synchronized (this) {
            try {
                z = false;
                if (this.o) {
                    this.o = false;
                    if (!this.m && !this.n) {
                        z = true;
                    }
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z ? f(iOException) : iOException;
    }

    public final String y() {
        return this.b.j().n();
    }

    public final Socket z() {
        u02 u02Var = this.j;
        u02Var.getClass();
        if (l23.h && !Thread.holdsLock(u02Var)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", u02Var);
            return null;
        }
        List listN = u02Var.n();
        Iterator it = listN.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (vz0.a(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            t72.a("Check failed.");
            return null;
        }
        listN.remove(i);
        this.j = null;
        if (listN.isEmpty()) {
            u02Var.B(System.nanoTime());
            if (this.d.c(u02Var)) {
                return u02Var.D();
            }
        }
        return null;
    }
}
