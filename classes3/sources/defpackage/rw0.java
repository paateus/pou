package defpackage;

import defpackage.tw0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class rw0 implements Closeable {
    public static final b C = new b(null);
    public static final yj2 D;
    public final d A;
    public final Set B;
    public final boolean a;
    public final c b;
    public final Map c;
    public final String d;
    public int e;
    public int f;
    public boolean g;
    public final uu2 h;
    public final tu2 i;
    public final tu2 j;
    public final tu2 k;
    public final wy1 l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public final yj2 s;
    public yj2 t;
    public long u;
    public long v;
    public long w;
    public long x;
    public final Socket y;
    public final vw0 z;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public boolean a;
        public final uu2 b;
        public Socket c;
        public String d;
        public xn e;
        public wn f;
        public c g;
        public wy1 h;
        public int i;

        public a(boolean z, uu2 uu2Var) {
            uu2Var.getClass();
            this.a = z;
            this.b = uu2Var;
            this.g = c.b;
            this.h = wy1.b;
        }

        public final rw0 a() {
            return new rw0(this);
        }

        public final boolean b() {
            return this.a;
        }

        public final String c() {
            String str = this.d;
            if (str != null) {
                return str;
            }
            vz0.l("connectionName");
            return null;
        }

        public final c d() {
            return this.g;
        }

        public final int e() {
            return this.i;
        }

        public final wy1 f() {
            return this.h;
        }

        public final wn g() {
            wn wnVar = this.f;
            if (wnVar != null) {
                return wnVar;
            }
            vz0.l("sink");
            return null;
        }

        public final Socket h() {
            Socket socket = this.c;
            if (socket != null) {
                return socket;
            }
            vz0.l("socket");
            return null;
        }

        public final xn i() {
            xn xnVar = this.e;
            if (xnVar != null) {
                return xnVar;
            }
            vz0.l("source");
            return null;
        }

        public final uu2 j() {
            return this.b;
        }

        public final a k(c cVar) {
            cVar.getClass();
            n(cVar);
            return this;
        }

        public final a l(int i) {
            o(i);
            return this;
        }

        public final void m(String str) {
            str.getClass();
            this.d = str;
        }

        public final void n(c cVar) {
            cVar.getClass();
            this.g = cVar;
        }

        public final void o(int i) {
            this.i = i;
        }

        public final void p(wn wnVar) {
            wnVar.getClass();
            this.f = wnVar;
        }

        public final void q(Socket socket) {
            socket.getClass();
            this.c = socket;
        }

        public final void r(xn xnVar) {
            xnVar.getClass();
            this.e = xnVar;
        }

        public final a s(Socket socket, String str, xn xnVar, wn wnVar) {
            String strH;
            socket.getClass();
            str.getClass();
            xnVar.getClass();
            wnVar.getClass();
            q(socket);
            if (b()) {
                strH = l23.i + ' ' + str;
            } else {
                strH = vz0.h("MockWebServer ", str);
            }
            m(strH);
            r(xnVar);
            p(wnVar);
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class e extends mu2 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ rw0 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ pn i;
        public final /* synthetic */ int j;
        public final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z, rw0 rw0Var, int i, pn pnVar, int i2, boolean z2) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = rw0Var;
            this.h = i;
            this.i = pnVar;
            this.j = i2;
            this.k = z2;
        }

        @Override // defpackage.mu2
        public long f() {
            try {
                boolean zD = this.g.l.d(this.h, this.i, this.j, this.k);
                if (zD) {
                    this.g.y0().l(this.h, nc0.CANCEL);
                }
                if (!zD && !this.k) {
                    return -1L;
                }
                synchronized (this.g) {
                    this.g.B.remove(Integer.valueOf(this.h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class f extends mu2 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ rw0 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ List i;
        public final /* synthetic */ boolean j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z, rw0 rw0Var, int i, List list, boolean z2) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = rw0Var;
            this.h = i;
            this.i = list;
            this.j = z2;
        }

        @Override // defpackage.mu2
        public long f() {
            boolean zC = this.g.l.c(this.h, this.i, this.j);
            if (zC) {
                try {
                    this.g.y0().l(this.h, nc0.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zC && !this.j) {
                return -1L;
            }
            synchronized (this.g) {
                this.g.B.remove(Integer.valueOf(this.h));
            }
            return -1L;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class g extends mu2 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ rw0 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ List i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z, rw0 rw0Var, int i, List list) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = rw0Var;
            this.h = i;
            this.i = list;
        }

        @Override // defpackage.mu2
        public long f() {
            if (!this.g.l.b(this.h, this.i)) {
                return -1L;
            }
            try {
                this.g.y0().l(this.h, nc0.CANCEL);
                synchronized (this.g) {
                    this.g.B.remove(Integer.valueOf(this.h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class h extends mu2 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ rw0 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ nc0 i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z, rw0 rw0Var, int i, nc0 nc0Var) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = rw0Var;
            this.h = i;
            this.i = nc0Var;
        }

        @Override // defpackage.mu2
        public long f() {
            this.g.l.a(this.h, this.i);
            synchronized (this.g) {
                this.g.B.remove(Integer.valueOf(this.h));
                j03 j03Var = j03.a;
            }
            return -1L;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class i extends mu2 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ rw0 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z, rw0 rw0Var) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = rw0Var;
        }

        @Override // defpackage.mu2
        public long f() throws IOException {
            this.g.b1(false, 2, 0);
            return -1L;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class j extends mu2 {
        public final /* synthetic */ String e;
        public final /* synthetic */ rw0 f;
        public final /* synthetic */ long g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, rw0 rw0Var, long j) {
            super(str, false, 2, null);
            this.e = str;
            this.f = rw0Var;
            this.g = j;
        }

        @Override // defpackage.mu2
        public long f() throws IOException {
            boolean z;
            synchronized (this.f) {
                if (this.f.n < this.f.m) {
                    z = true;
                } else {
                    this.f.m++;
                    z = false;
                }
            }
            rw0 rw0Var = this.f;
            if (z) {
                rw0Var.L(null);
                return -1L;
            }
            rw0Var.b1(false, 1, 0);
            return this.g;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class k extends mu2 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ rw0 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ nc0 i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z, rw0 rw0Var, int i, nc0 nc0Var) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = rw0Var;
            this.h = i;
            this.i = nc0Var;
        }

        @Override // defpackage.mu2
        public long f() throws IOException {
            try {
                this.g.c1(this.h, this.i);
                return -1L;
            } catch (IOException e) {
                this.g.L(e);
                return -1L;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class l extends mu2 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ rw0 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ long i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z, rw0 rw0Var, int i, long j) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = rw0Var;
            this.h = i;
            this.i = j;
        }

        @Override // defpackage.mu2
        public long f() throws IOException {
            try {
                this.g.y0().n(this.h, this.i);
                return -1L;
            } catch (IOException e) {
                this.g.L(e);
                return -1L;
            }
        }
    }

    static {
        yj2 yj2Var = new yj2();
        yj2Var.h(7, 65535);
        yj2Var.h(5, 16384);
        D = yj2Var;
    }

    public rw0(a aVar) {
        aVar.getClass();
        boolean zB = aVar.b();
        this.a = zB;
        this.b = aVar.d();
        this.c = new LinkedHashMap();
        String strC = aVar.c();
        this.d = strC;
        this.f = aVar.b() ? 3 : 2;
        uu2 uu2VarJ = aVar.j();
        this.h = uu2VarJ;
        tu2 tu2VarI = uu2VarJ.i();
        this.i = tu2VarI;
        this.j = uu2VarJ.i();
        this.k = uu2VarJ.i();
        this.l = aVar.f();
        yj2 yj2Var = new yj2();
        if (aVar.b()) {
            yj2Var.h(7, 16777216);
        }
        this.s = yj2Var;
        this.t = D;
        this.x = r2.c();
        this.y = aVar.h();
        this.z = new vw0(aVar.g(), zB);
        this.A = new d(this, new tw0(aVar.i(), zB));
        this.B = new LinkedHashSet();
        if (aVar.e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(aVar.e());
            tu2VarI.i(new j(vz0.h(strC, " ping"), this, nanos), nanos);
        }
    }

    public static /* synthetic */ void X0(rw0 rw0Var, boolean z, uu2 uu2Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            uu2Var = uu2.i;
        }
        rw0Var.W0(z, uu2Var);
    }

    public final uw0 B0(int i2, List list, boolean z) {
        rw0 rw0Var;
        Throwable th;
        int iA0;
        uw0 uw0Var;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.z) {
            try {
                synchronized (this) {
                    try {
                        if (a0() > 1073741823) {
                            try {
                                V0(nc0.REFUSED_STREAM);
                            } catch (Throwable th2) {
                                th = th2;
                                rw0Var = this;
                                throw th;
                            }
                        }
                        try {
                            if (this.g) {
                                throw new az();
                            }
                            iA0 = a0();
                            T0(a0() + 2);
                            uw0Var = new uw0(iA0, this, z3, false, null);
                            z2 = !z || w0() >= r0() || uw0Var.r() >= uw0Var.q();
                            if (uw0Var.u()) {
                                q0().put(Integer.valueOf(iA0), uw0Var);
                            }
                            j03 j03Var = j03.a;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        rw0Var = this;
                    }
                }
                if (i2 == 0) {
                    y0().g(z3, iA0, list);
                } else {
                    if (M()) {
                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                    }
                    y0().k(i2, iA0, list);
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        if (z2) {
            this.z.flush();
        }
        return uw0Var;
    }

    public final uw0 C0(List list, boolean z) {
        list.getClass();
        return B0(0, list, z);
    }

    public final void F0(int i2, xn xnVar, int i3, boolean z) {
        xnVar.getClass();
        pn pnVar = new pn();
        long j2 = i3;
        xnVar.H0(j2);
        xnVar.read(pnVar, j2);
        this.j.i(new e(this.d + '[' + i2 + "] onData", true, this, i2, pnVar, i3, z), 0L);
    }

    public final void G(nc0 nc0Var, nc0 nc0Var2, IOException iOException) throws IOException {
        int i2;
        Object[] array;
        nc0Var.getClass();
        nc0Var2.getClass();
        if (l23.h && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return;
        }
        try {
            V0(nc0Var);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (q0().isEmpty()) {
                    array = null;
                } else {
                    array = q0().values().toArray(new uw0[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                    q0().clear();
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        uw0[] uw0VarArr = (uw0[]) array;
        if (uw0VarArr != null) {
            for (uw0 uw0Var : uw0VarArr) {
                try {
                    uw0Var.d(nc0Var2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            y0().close();
        } catch (IOException unused3) {
        }
        try {
            j0().close();
        } catch (IOException unused4) {
        }
        this.i.o();
        this.j.o();
        this.k.o();
    }

    public final void I0(int i2, List list, boolean z) {
        list.getClass();
        this.j.i(new f(this.d + '[' + i2 + "] onHeaders", true, this, i2, list, z), 0L);
    }

    public final void L(IOException iOException) throws IOException {
        nc0 nc0Var = nc0.PROTOCOL_ERROR;
        G(nc0Var, nc0Var, iOException);
    }

    public final boolean M() {
        return this.a;
    }

    public final void N0(int i2, List list) throws Throwable {
        rw0 rw0Var;
        Throwable th;
        list.getClass();
        synchronized (this) {
            try {
                if (this.B.contains(Integer.valueOf(i2))) {
                    try {
                        d1(i2, nc0.PROTOCOL_ERROR);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        rw0Var = this;
                        throw th;
                    }
                }
                this.B.add(Integer.valueOf(i2));
                this.j.i(new g(this.d + '[' + i2 + "] onRequest", true, this, i2, list), 0L);
            } catch (Throwable th3) {
                rw0Var = this;
                th = th3;
            }
        }
    }

    public final String O() {
        return this.d;
    }

    public final void O0(int i2, nc0 nc0Var) {
        nc0Var.getClass();
        this.j.i(new h(this.d + '[' + i2 + "] onReset", true, this, i2, nc0Var), 0L);
    }

    public final boolean P0(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    public final int Q() {
        return this.e;
    }

    public final synchronized uw0 Q0(int i2) {
        uw0 uw0Var;
        uw0Var = (uw0) this.c.remove(Integer.valueOf(i2));
        notifyAll();
        return uw0Var;
    }

    public final void R0() {
        synchronized (this) {
            long j2 = this.p;
            long j3 = this.o;
            if (j2 < j3) {
                return;
            }
            this.o = j3 + 1;
            this.r = System.nanoTime() + 1000000000;
            j03 j03Var = j03.a;
            this.i.i(new i(vz0.h(this.d, " ping"), true, this), 0L);
        }
    }

    public final void S0(int i2) {
        this.e = i2;
    }

    public final void T0(int i2) {
        this.f = i2;
    }

    public final void U0(yj2 yj2Var) {
        yj2Var.getClass();
        this.t = yj2Var;
    }

    public final void V0(nc0 nc0Var) {
        nc0Var.getClass();
        synchronized (this.z) {
            c12 c12Var = new c12();
            synchronized (this) {
                if (this.g) {
                    return;
                }
                this.g = true;
                c12Var.a = Q();
                j03 j03Var = j03.a;
                y0().f(c12Var.a, nc0Var, l23.a);
            }
        }
    }

    public final c W() {
        return this.b;
    }

    public final void W0(boolean z, uu2 uu2Var) {
        uu2Var.getClass();
        if (z) {
            this.z.b();
            this.z.m(this.s);
            if (this.s.c() != 65535) {
                this.z.n(0, r5 - 65535);
            }
        }
        uu2Var.i().i(new su2(this.d, true, this.A), 0L);
    }

    public final synchronized void Y0(long j2) {
        long j3 = this.u + j2;
        this.u = j3;
        long j4 = j3 - this.v;
        if (j4 >= this.s.c() / 2) {
            e1(0, j4);
            this.v += j4;
        }
    }

    public final void Z0(int i2, boolean z, pn pnVar, long j2) {
        int iMin;
        long j3;
        if (j2 == 0) {
            this.z.c(z, i2, pnVar, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (w0() >= r0()) {
                    try {
                        try {
                            if (!q0().containsKey(Integer.valueOf(i2))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j2, r0() - w0()), y0().h());
                j3 = iMin;
                this.w = w0() + j3;
                j03 j03Var = j03.a;
            }
            j2 -= j3;
            this.z.c(z && j2 == 0, i2, pnVar, iMin);
        }
    }

    public final int a0() {
        return this.f;
    }

    public final void a1(int i2, boolean z, List list) {
        list.getClass();
        this.z.g(z, i2, list);
    }

    public final void b1(boolean z, int i2, int i3) throws IOException {
        try {
            this.z.j(z, i2, i3);
        } catch (IOException e2) {
            L(e2);
        }
    }

    public final yj2 c0() {
        return this.s;
    }

    public final void c1(int i2, nc0 nc0Var) {
        nc0Var.getClass();
        this.z.l(i2, nc0Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        G(nc0.NO_ERROR, nc0.CANCEL, null);
    }

    public final void d1(int i2, nc0 nc0Var) {
        nc0Var.getClass();
        this.i.i(new k(this.d + '[' + i2 + "] writeSynReset", true, this, i2, nc0Var), 0L);
    }

    public final void e1(int i2, long j2) {
        this.i.i(new l(this.d + '[' + i2 + "] windowUpdate", true, this, i2, j2), 0L);
    }

    public final void flush() {
        this.z.flush();
    }

    public final yj2 h0() {
        return this.t;
    }

    public final Socket j0() {
        return this.y;
    }

    public final synchronized uw0 p0(int i2) {
        return (uw0) this.c.get(Integer.valueOf(i2));
    }

    public final Map q0() {
        return this.c;
    }

    public final long r0() {
        return this.x;
    }

    public final long w0() {
        return this.w;
    }

    public final vw0 y0() {
        return this.z;
    }

    public final synchronized boolean z0(long j2) {
        if (this.g) {
            return false;
        }
        if (this.p < this.o) {
            if (j2 >= this.r) {
                return false;
            }
        }
        return true;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class c {
        public static final b a = new b(null);
        public static final c b = new a();

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends c {
            @Override // rw0.c
            public void b(uw0 uw0Var) {
                uw0Var.getClass();
                uw0Var.d(nc0.REFUSED_STREAM, null);
            }
        }

        public void a(rw0 rw0Var, yj2 yj2Var) {
            rw0Var.getClass();
            yj2Var.getClass();
        }

        public abstract void b(uw0 uw0Var);

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class b {
            public /* synthetic */ b(d50 d50Var) {
                this();
            }

            public b() {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final yj2 a() {
            return rw0.D;
        }

        public b() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class d implements tw0.c, lm0 {
        public final tw0 a;
        public final /* synthetic */ rw0 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends mu2 {
            public final /* synthetic */ String e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ rw0 g;
            public final /* synthetic */ e12 h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z, rw0 rw0Var, e12 e12Var) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = rw0Var;
                this.h = e12Var;
            }

            @Override // defpackage.mu2
            public long f() {
                this.g.W().a(this.g, (yj2) this.h.a);
                return -1L;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class b extends mu2 {
            public final /* synthetic */ String e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ rw0 g;
            public final /* synthetic */ uw0 h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z, rw0 rw0Var, uw0 uw0Var) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = rw0Var;
                this.h = uw0Var;
            }

            @Override // defpackage.mu2
            public long f() {
                try {
                    this.g.W().b(this.h);
                    return -1L;
                } catch (IOException e) {
                    ds1.a.g().k(vz0.h("Http2Connection.Listener failure for ", this.g.O()), 4, e);
                    try {
                        this.h.d(nc0.PROTOCOL_ERROR, e);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class c extends mu2 {
            public final /* synthetic */ String e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ rw0 g;
            public final /* synthetic */ int h;
            public final /* synthetic */ int i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z, rw0 rw0Var, int i, int i2) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = rw0Var;
                this.h = i;
                this.i = i2;
            }

            @Override // defpackage.mu2
            public long f() throws IOException {
                this.g.b1(true, this.h, this.i);
                return -1L;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: rw0$d$d, reason: collision with other inner class name */
        public static final class C0017d extends mu2 {
            public final /* synthetic */ String e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ d g;
            public final /* synthetic */ boolean h;
            public final /* synthetic */ yj2 i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0017d(String str, boolean z, d dVar, boolean z2, yj2 yj2Var) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = dVar;
                this.h = z2;
                this.i = yj2Var;
            }

            @Override // defpackage.mu2
            public long f() {
                this.g.k(this.h, this.i);
                return -1L;
            }
        }

        public d(rw0 rw0Var, tw0 tw0Var) {
            rw0Var.getClass();
            tw0Var.getClass();
            this.b = rw0Var;
            this.a = tw0Var;
        }

        @Override // tw0.c
        public void a(int i, nc0 nc0Var, uo uoVar) {
            int i2;
            Object[] array;
            nc0Var.getClass();
            uoVar.getClass();
            uoVar.B();
            rw0 rw0Var = this.b;
            synchronized (rw0Var) {
                i2 = 0;
                array = rw0Var.q0().values().toArray(new uw0[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                rw0Var.g = true;
                j03 j03Var = j03.a;
            }
            uw0[] uw0VarArr = (uw0[]) array;
            int length = uw0VarArr.length;
            while (i2 < length) {
                uw0 uw0Var = uw0VarArr[i2];
                i2++;
                if (uw0Var.j() > i && uw0Var.t()) {
                    uw0Var.y(nc0.REFUSED_STREAM);
                    this.b.Q0(uw0Var.j());
                }
            }
        }

        @Override // tw0.c
        public void c(int i, nc0 nc0Var) {
            nc0Var.getClass();
            boolean zP0 = this.b.P0(i);
            rw0 rw0Var = this.b;
            if (zP0) {
                rw0Var.O0(i, nc0Var);
                return;
            }
            uw0 uw0VarQ0 = rw0Var.Q0(i);
            if (uw0VarQ0 == null) {
                return;
            }
            uw0VarQ0.y(nc0Var);
        }

        @Override // tw0.c
        public void d(boolean z, int i, int i2, List list) {
            list.getClass();
            boolean zP0 = this.b.P0(i);
            rw0 rw0Var = this.b;
            if (zP0) {
                rw0Var.I0(i, list, z);
                return;
            }
            synchronized (rw0Var) {
                uw0 uw0VarP0 = rw0Var.p0(i);
                if (uw0VarP0 != null) {
                    j03 j03Var = j03.a;
                    uw0VarP0.x(l23.Q(list), z);
                    return;
                }
                if (rw0Var.g) {
                    return;
                }
                if (i <= rw0Var.Q()) {
                    return;
                }
                if (i % 2 == rw0Var.a0() % 2) {
                    return;
                }
                uw0 uw0Var = new uw0(i, rw0Var, false, z, l23.Q(list));
                rw0Var.S0(i);
                rw0Var.q0().put(Integer.valueOf(i), uw0Var);
                rw0Var.h.i().i(new b(rw0Var.O() + '[' + i + "] onStream", true, rw0Var, uw0Var), 0L);
            }
        }

        @Override // tw0.c
        public void e(boolean z, int i, xn xnVar, int i2) {
            xnVar.getClass();
            boolean zP0 = this.b.P0(i);
            rw0 rw0Var = this.b;
            if (zP0) {
                rw0Var.F0(i, xnVar, i2, z);
                return;
            }
            uw0 uw0VarP0 = rw0Var.p0(i);
            if (uw0VarP0 == null) {
                this.b.d1(i, nc0.PROTOCOL_ERROR);
                long j = i2;
                this.b.Y0(j);
                xnVar.skip(j);
                return;
            }
            uw0VarP0.w(xnVar, i2);
            if (z) {
                uw0VarP0.x(l23.b, true);
            }
        }

        @Override // tw0.c
        public void f(int i, long j) {
            rw0 rw0Var = this.b;
            if (i == 0) {
                synchronized (rw0Var) {
                    rw0Var.x = rw0Var.r0() + j;
                    rw0Var.notifyAll();
                    j03 j03Var = j03.a;
                }
                return;
            }
            uw0 uw0VarP0 = rw0Var.p0(i);
            if (uw0VarP0 != null) {
                synchronized (uw0VarP0) {
                    uw0VarP0.a(j);
                    j03 j03Var2 = j03.a;
                }
            }
        }

        @Override // tw0.c
        public void g(boolean z, int i, int i2) {
            rw0 rw0Var = this.b;
            if (!z) {
                rw0Var.i.i(new c(vz0.h(this.b.O(), " ping"), true, this.b, i, i2), 0L);
                return;
            }
            synchronized (rw0Var) {
                try {
                    if (i == 1) {
                        rw0Var.n++;
                    } else if (i != 2) {
                        if (i == 3) {
                            rw0Var.q++;
                            rw0Var.notifyAll();
                        }
                        j03 j03Var = j03.a;
                    } else {
                        rw0Var.p++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // tw0.c
        public void i(boolean z, yj2 yj2Var) {
            yj2Var.getClass();
            this.b.i.i(new C0017d(vz0.h(this.b.O(), " applyAndAckSettings"), true, this, z, yj2Var), 0L);
        }

        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            l();
            return j03.a;
        }

        @Override // tw0.c
        public void j(int i, int i2, List list) throws Throwable {
            list.getClass();
            this.b.N0(i2, list);
        }

        public final void k(boolean z, yj2 yj2Var) {
            long jC;
            int i;
            uw0[] uw0VarArr;
            yj2Var.getClass();
            e12 e12Var = new e12();
            vw0 vw0VarY0 = this.b.y0();
            rw0 rw0Var = this.b;
            synchronized (vw0VarY0) {
                synchronized (rw0Var) {
                    try {
                        yj2 yj2VarH0 = rw0Var.h0();
                        if (!z) {
                            yj2 yj2Var2 = new yj2();
                            yj2Var2.g(yj2VarH0);
                            yj2Var2.g(yj2Var);
                            yj2Var = yj2Var2;
                        }
                        e12Var.a = yj2Var;
                        jC = yj2Var.c() - yj2VarH0.c();
                        i = 0;
                        if (jC == 0 || rw0Var.q0().isEmpty()) {
                            uw0VarArr = null;
                        } else {
                            Object[] array = rw0Var.q0().values().toArray(new uw0[0]);
                            if (array == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                            }
                            uw0VarArr = (uw0[]) array;
                        }
                        rw0Var.U0((yj2) e12Var.a);
                        rw0Var.k.i(new a(vz0.h(rw0Var.O(), " onSettings"), true, rw0Var, e12Var), 0L);
                        j03 j03Var = j03.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    rw0Var.y0().a((yj2) e12Var.a);
                } catch (IOException e) {
                    rw0Var.L(e);
                }
                j03 j03Var2 = j03.a;
            }
            if (uw0VarArr != null) {
                int length = uw0VarArr.length;
                while (i < length) {
                    uw0 uw0Var = uw0VarArr[i];
                    i++;
                    synchronized (uw0Var) {
                        uw0Var.a(jC);
                        j03 j03Var3 = j03.a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable, tw0] */
        public void l() throws Throwable {
            nc0 nc0Var;
            nc0 nc0Var2 = nc0.INTERNAL_ERROR;
            IOException e = null;
            try {
                try {
                    this.a.c(this);
                    while (this.a.b(false, this)) {
                    }
                    nc0 nc0Var3 = nc0.NO_ERROR;
                    try {
                        nc0Var2 = nc0.CANCEL;
                        this.b.G(nc0Var3, nc0Var2, null);
                        nc0Var = nc0Var3;
                    } catch (IOException e2) {
                        e = e2;
                        nc0Var2 = nc0.PROTOCOL_ERROR;
                        rw0 rw0Var = this.b;
                        rw0Var.G(nc0Var2, nc0Var2, e);
                        nc0Var = rw0Var;
                        this = this.a;
                        l23.m(this);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.b.G(nc0Var, nc0Var2, e);
                    l23.m(this.a);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                nc0Var = nc0Var2;
                this.b.G(nc0Var, nc0Var2, e);
                l23.m(this.a);
                throw th;
            }
            this = this.a;
            l23.m(this);
        }

        @Override // tw0.c
        public void b() {
        }

        @Override // tw0.c
        public void h(int i, int i2, int i3, boolean z) {
        }
    }
}
