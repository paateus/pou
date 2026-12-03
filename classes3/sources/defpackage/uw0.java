package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class uw0 {
    public static final a o = new a(null);
    public final int a;
    public final rw0 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final c i;
    public final b j;
    public final d k;
    public final d l;
    public nc0 m;
    public IOException n;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class b implements jm2 {
        public boolean a;
        public final pn b;
        public pu0 c;
        public boolean d;
        public final /* synthetic */ uw0 e;

        public b(uw0 uw0Var, boolean z) {
            uw0Var.getClass();
            this.e = uw0Var;
            this.a = z;
            this.b = new pn();
        }

        /* JADX WARN: Finally extract failed */
        public final void a(boolean z) throws IOException {
            long jMin;
            boolean z2;
            uw0 uw0Var = this.e;
            synchronized (uw0Var) {
                try {
                    uw0Var.s().t();
                    while (uw0Var.r() >= uw0Var.q() && !c() && !b() && uw0Var.h() == null) {
                        try {
                            uw0Var.F();
                        } catch (Throwable th) {
                            uw0Var.s().A();
                            throw th;
                        }
                    }
                    uw0Var.s().A();
                    uw0Var.c();
                    jMin = Math.min(uw0Var.q() - uw0Var.r(), this.b.size());
                    uw0Var.D(uw0Var.r() + jMin);
                    z2 = z && jMin == this.b.size();
                    j03 j03Var = j03.a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.e.s().t();
            try {
                this.e.g().Z0(this.e.j(), z2, this.b, jMin);
            } finally {
                this.e.s().A();
            }
        }

        public final boolean b() {
            return this.d;
        }

        public final boolean c() {
            return this.a;
        }

        @Override // defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            uw0 uw0Var = this.e;
            if (l23.h && Thread.holdsLock(uw0Var)) {
                z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", uw0Var);
                return;
            }
            uw0 uw0Var2 = this.e;
            synchronized (uw0Var2) {
                if (b()) {
                    return;
                }
                boolean z = uw0Var2.h() == null;
                j03 j03Var = j03.a;
                if (!this.e.o().a) {
                    boolean z2 = this.b.size() > 0;
                    if (this.c != null) {
                        while (this.b.size() > 0) {
                            a(false);
                        }
                        rw0 rw0VarG = this.e.g();
                        int iJ = this.e.j();
                        pu0 pu0Var = this.c;
                        pu0Var.getClass();
                        rw0VarG.a1(iJ, z, l23.P(pu0Var));
                    } else if (z2) {
                        while (this.b.size() > 0) {
                            a(true);
                        }
                    } else if (z) {
                        this.e.g().Z0(this.e.j(), true, null, 0L);
                    }
                }
                synchronized (this.e) {
                    d(true);
                    j03 j03Var2 = j03.a;
                }
                this.e.g().flush();
                this.e.b();
            }
        }

        public final void d(boolean z) {
            this.d = z;
        }

        @Override // defpackage.jm2, java.io.Flushable
        public void flush() throws IOException {
            uw0 uw0Var = this.e;
            if (l23.h && Thread.holdsLock(uw0Var)) {
                z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", uw0Var);
                return;
            }
            uw0 uw0Var2 = this.e;
            synchronized (uw0Var2) {
                uw0Var2.c();
                j03 j03Var = j03.a;
            }
            while (this.b.size() > 0) {
                a(false);
                this.e.g().flush();
            }
        }

        @Override // defpackage.jm2
        public void m0(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            uw0 uw0Var = this.e;
            if (l23.h && Thread.holdsLock(uw0Var)) {
                z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", uw0Var);
                return;
            }
            this.b.m0(pnVar, j);
            while (this.b.size() >= 16384) {
                a(false);
            }
        }

        @Override // defpackage.jm2
        public cw2 timeout() {
            return this.e.s();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class c implements cp2 {
        public final long a;
        public boolean b;
        public final pn c;
        public final pn d;
        public pu0 e;
        public boolean f;
        public final /* synthetic */ uw0 g;

        public c(uw0 uw0Var, long j, boolean z) {
            uw0Var.getClass();
            this.g = uw0Var;
            this.a = j;
            this.b = z;
            this.c = new pn();
            this.d = new pn();
        }

        public final boolean a() {
            return this.f;
        }

        public final boolean b() {
            return this.b;
        }

        public final pn c() {
            return this.d;
        }

        @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            uw0 uw0Var = this.g;
            synchronized (uw0Var) {
                f(true);
                size = c().size();
                c().c();
                uw0Var.notifyAll();
                j03 j03Var = j03.a;
            }
            if (size > 0) {
                j(size);
            }
            this.g.b();
        }

        public final pn d() {
            return this.c;
        }

        public final void e(xn xnVar, long j) throws EOFException {
            boolean zB;
            boolean z;
            long size;
            xnVar.getClass();
            uw0 uw0Var = this.g;
            if (l23.h && Thread.holdsLock(uw0Var)) {
                z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", uw0Var);
                return;
            }
            while (j > 0) {
                synchronized (this.g) {
                    zB = b();
                    z = c().size() + j > this.a;
                    j03 j03Var = j03.a;
                }
                if (z) {
                    xnVar.skip(j);
                    this.g.f(nc0.FLOW_CONTROL_ERROR);
                    return;
                }
                if (zB) {
                    xnVar.skip(j);
                    return;
                }
                long j2 = xnVar.read(this.c, j);
                if (j2 == -1) {
                    throw new EOFException();
                }
                j -= j2;
                uw0 uw0Var2 = this.g;
                synchronized (uw0Var2) {
                    try {
                        if (a()) {
                            size = d().size();
                            d().c();
                        } else {
                            boolean z2 = c().size() == 0;
                            c().R(d());
                            if (z2) {
                                uw0Var2.notifyAll();
                            }
                            size = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (size > 0) {
                    j(size);
                }
            }
        }

        public final void f(boolean z) {
            this.f = z;
        }

        public final void g(boolean z) {
            this.b = z;
        }

        public final void h(pu0 pu0Var) {
            this.e = pu0Var;
        }

        public final void j(long j) {
            uw0 uw0Var = this.g;
            if (l23.h && Thread.holdsLock(uw0Var)) {
                z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", uw0Var);
            } else {
                this.g.g().Y0(j);
            }
        }

        /* JADX WARN: Finally extract failed */
        @Override // defpackage.cp2
        public long read(pn pnVar, long j) throws IOException {
            IOException iOExceptionI;
            boolean z;
            long j2;
            long j3;
            pnVar.getClass();
            long j4 = 0;
            if (j < 0) {
                i23.a(vz0.h("byteCount < 0: ", Long.valueOf(j)));
                return 0L;
            }
            while (true) {
                uw0 uw0Var = this.g;
                synchronized (uw0Var) {
                    uw0Var.m().t();
                    try {
                        if (uw0Var.h() == null || b()) {
                            iOExceptionI = null;
                        } else {
                            iOExceptionI = uw0Var.i();
                            if (iOExceptionI == null) {
                                nc0 nc0VarH = uw0Var.h();
                                nc0VarH.getClass();
                                iOExceptionI = new br2(nc0VarH);
                            }
                        }
                        if (a()) {
                            throw new IOException("stream closed");
                        }
                        z = false;
                        if (c().size() > j4) {
                            j3 = c().read(pnVar, Math.min(j, c().size()));
                            uw0Var.C(uw0Var.l() + j3);
                            long jL = uw0Var.l() - uw0Var.k();
                            if (iOExceptionI == null) {
                                j2 = j4;
                                if (jL >= uw0Var.g().c0().c() / 2) {
                                    uw0Var.g().e1(uw0Var.j(), jL);
                                    uw0Var.B(uw0Var.l());
                                }
                            } else {
                                j2 = j4;
                            }
                        } else {
                            j2 = j4;
                            if (!b() && iOExceptionI == null) {
                                uw0Var.F();
                                z = true;
                            }
                            j3 = -1;
                        }
                        uw0Var.m().A();
                        j03 j03Var = j03.a;
                    } catch (Throwable th) {
                        uw0Var.m().A();
                        throw th;
                    }
                }
                if (!z) {
                    if (j3 != -1) {
                        j(j3);
                        return j3;
                    }
                    if (iOExceptionI == null) {
                        return -1L;
                    }
                    throw iOExceptionI;
                }
                j4 = j2;
            }
        }

        @Override // defpackage.cp2
        public cw2 timeout() {
            return this.g.m();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class d extends rj {
        public final /* synthetic */ uw0 m;

        public d(uw0 uw0Var) {
            uw0Var.getClass();
            this.m = uw0Var;
        }

        public final void A() throws IOException {
            if (u()) {
                throw v(null);
            }
        }

        @Override // defpackage.rj
        public IOException v(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // defpackage.rj
        public void z() {
            this.m.f(nc0.CANCEL);
            this.m.g().R0();
        }
    }

    public uw0(int i, rw0 rw0Var, boolean z, boolean z2, pu0 pu0Var) {
        rw0Var.getClass();
        this.a = i;
        this.b = rw0Var;
        this.f = rw0Var.h0().c();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new c(this, rw0Var.c0().c(), z2);
        this.j = new b(this, z);
        this.k = new d(this);
        this.l = new d(this);
        if (pu0Var == null) {
            if (t()) {
                return;
            }
            t72.a("remotely-initiated streams should have headers");
            throw null;
        }
        if (t()) {
            t72.a("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(pu0Var);
    }

    public final void A(IOException iOException) {
        this.n = iOException;
    }

    public final void B(long j) {
        this.d = j;
    }

    public final void C(long j) {
        this.c = j;
    }

    public final void D(long j) {
        this.e = j;
    }

    public final synchronized pu0 E() {
        Object objRemoveFirst;
        this.k.t();
        while (this.g.isEmpty() && this.m == null) {
            try {
                F();
            } catch (Throwable th) {
                this.k.A();
                throw th;
            }
        }
        this.k.A();
        if (this.g.isEmpty()) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            nc0 nc0Var = this.m;
            nc0Var.getClass();
            throw new br2(nc0Var);
        }
        objRemoveFirst = this.g.removeFirst();
        objRemoveFirst.getClass();
        return (pu0) objRemoveFirst;
    }

    public final void F() throws InterruptedException, InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final cw2 G() {
        return this.l;
    }

    public final void a(long j) {
        this.f += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public final void b() {
        boolean z;
        boolean zU;
        if (l23.h && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return;
        }
        synchronized (this) {
            try {
                z = !p().b() && p().a() && (o().c() || o().b());
                zU = u();
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            d(nc0.CANCEL, null);
        } else {
            if (zU) {
                return;
            }
            this.b.Q0(this.a);
        }
    }

    public final void c() throws IOException {
        if (this.j.b()) {
            uq0.a("stream closed");
            return;
        }
        if (this.j.c()) {
            uq0.a("stream finished");
            return;
        }
        nc0 nc0Var = this.m;
        if (nc0Var != null) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            nc0Var.getClass();
            throw new br2(nc0Var);
        }
    }

    public final void d(nc0 nc0Var, IOException iOException) {
        nc0Var.getClass();
        if (e(nc0Var, iOException)) {
            this.b.c1(this.a, nc0Var);
        }
    }

    public final boolean e(nc0 nc0Var, IOException iOException) {
        if (l23.h && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return false;
        }
        synchronized (this) {
            if (h() != null) {
                return false;
            }
            if (p().b() && o().c()) {
                return false;
            }
            z(nc0Var);
            A(iOException);
            notifyAll();
            j03 j03Var = j03.a;
            this.b.Q0(this.a);
            return true;
        }
    }

    public final void f(nc0 nc0Var) {
        nc0Var.getClass();
        if (e(nc0Var, null)) {
            this.b.d1(this.a, nc0Var);
        }
    }

    public final rw0 g() {
        return this.b;
    }

    public final synchronized nc0 h() {
        return this.m;
    }

    public final IOException i() {
        return this.n;
    }

    public final int j() {
        return this.a;
    }

    public final long k() {
        return this.d;
    }

    public final long l() {
        return this.c;
    }

    public final d m() {
        return this.k;
    }

    public final jm2 n() {
        synchronized (this) {
            try {
                if (!this.h && !t()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.j;
    }

    public final b o() {
        return this.j;
    }

    public final c p() {
        return this.i;
    }

    public final long q() {
        return this.f;
    }

    public final long r() {
        return this.e;
    }

    public final d s() {
        return this.l;
    }

    public final boolean t() {
        return this.b.M() == ((this.a & 1) == 1);
    }

    public final synchronized boolean u() {
        try {
            if (this.m != null) {
                return false;
            }
            if (this.i.b() || this.i.a()) {
                if (this.j.c() || this.j.b()) {
                    if (this.h) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final cw2 v() {
        return this.k;
    }

    public final void w(xn xnVar, int i) {
        xnVar.getClass();
        if (l23.h && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
        } else {
            this.i.e(xnVar, i);
        }
    }

    public final void x(pu0 pu0Var, boolean z) {
        boolean zU;
        pu0Var.getClass();
        if (l23.h && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return;
        }
        synchronized (this) {
            try {
                if (this.h && z) {
                    p().h(pu0Var);
                } else {
                    this.h = true;
                    this.g.add(pu0Var);
                }
                if (z) {
                    p().g(true);
                }
                zU = u();
                notifyAll();
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zU) {
            return;
        }
        this.b.Q0(this.a);
    }

    public final synchronized void y(nc0 nc0Var) {
        nc0Var.getClass();
        if (this.m == null) {
            this.m = nc0Var;
            notifyAll();
        }
    }

    public final void z(nc0 nc0Var) {
        this.m = nc0Var;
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
