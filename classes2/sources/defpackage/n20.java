package defpackage;

import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class n20 implements Executor, Closeable {
    public static final a h = new a(null);
    public static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(n20.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater j = AtomicLongFieldUpdater.newUpdater(n20.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(n20.class, "_isTerminated$volatile");
    public static final ot2 l = new ot2("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final pp0 e;
    public final pp0 f;
    public final y22 g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d {
        public static final d a = new d("CPU_ACQUIRED", 0);
        public static final d b = new d("BLOCKING", 1);
        public static final d c = new d("PARKING", 2);
        public static final d d = new d("DORMANT", 3);
        public static final d e = new d("TERMINATED", 4);
        public static final /* synthetic */ d[] f;
        public static final /* synthetic */ ic0 g;

        static {
            d[] dVarArrD = d();
            f = dVarArrD;
            g = jc0.a(dVarArrD);
        }

        public d(String str, int i) {
        }

        public static final /* synthetic */ d[] d() {
            return new d[]{a, b, c, d, e};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f.clone();
        }
    }

    public n20(int i2, int i3, long j2, String str) {
        this.a = i2;
        this.b = i3;
        this.c = j2;
        this.d = str;
        if (i2 < 1) {
            gs2.a("Core pool size ", i2, " should be at least 1");
            throw null;
        }
        if (i3 < i2) {
            c23.a("Max pool size ", i3, " should be greater than or equals to core pool size ", i2);
            throw null;
        }
        if (i3 > 2097150) {
            gs2.a("Max pool size ", i3, " should not exceed maximal supported number of threads 2097150");
            throw null;
        }
        if (j2 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
        this.e = new pp0();
        this.f = new pp0();
        this.g = new y22((i2 + 1) * 2);
        this.controlState$volatile = i2 << 42;
    }

    public static /* synthetic */ boolean O(n20 n20Var, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = j.get(n20Var);
        }
        return n20Var.M(j2);
    }

    public static /* synthetic */ void g(n20 n20Var, Runnable runnable, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        n20Var.f(runnable, z, z2);
    }

    public static final /* synthetic */ AtomicLongFieldUpdater h() {
        return j;
    }

    public final void A(long j2) {
        if (Q() || M(j2)) {
            return;
        }
        Q();
    }

    public final void G() {
        if (Q() || O(this, 0L, 1, null)) {
            return;
        }
        Q();
    }

    public final nu2 L(c cVar, nu2 nu2Var, boolean z) {
        d dVar;
        if (cVar == null || (dVar = cVar.c) == d.e) {
            return nu2Var;
        }
        if (!nu2Var.b && dVar == d.b) {
            return nu2Var;
        }
        cVar.g = true;
        return cVar.a.a(nu2Var, z);
    }

    public final boolean M(long j2) {
        if (h02.c(((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21)), 0) < this.a) {
            int iC = c();
            if (iC == 1 && this.a > 1) {
                c();
            }
            if (iC > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q() {
        c cVarN;
        do {
            cVarN = n();
            if (cVarN == null) {
                return false;
            }
        } while (!c.i.compareAndSet(cVarN, -1, 0));
        LockSupport.unpark(cVarN);
        return true;
    }

    public final boolean b(nu2 nu2Var) {
        return nu2Var.b ? this.f.a(nu2Var) : this.e.a(nu2Var);
    }

    public final int c() {
        synchronized (this.g) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j2 = j.get(this);
                int i2 = (int) (j2 & 2097151);
                int iC = h02.c(i2 - ((int) ((j2 & 4398044413952L) >> 21)), 0);
                if (iC >= this.a) {
                    return 0;
                }
                if (i2 >= this.b) {
                    return 0;
                }
                int i3 = ((int) (h().get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.g.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i3);
                this.g.c(i3, cVar);
                if (i3 != ((int) (2097151 & j.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = iC + 1;
                cVar.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        u(10000L);
    }

    public final nu2 d(Runnable runnable, boolean z) {
        long jA = wu2.f.a();
        if (!(runnable instanceof nu2)) {
            return wu2.b(runnable, jA, z);
        }
        nu2 nu2Var = (nu2) runnable;
        nu2Var.a = jA;
        nu2Var.b = z;
        return nu2Var;
    }

    public final c e() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !vz0.a(n20.this, this)) {
            return null;
        }
        return cVar;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        g(this, runnable, false, false, 6, null);
    }

    public final void f(Runnable runnable, boolean z, boolean z2) {
        n0.a();
        nu2 nu2VarD = d(runnable, z);
        boolean z3 = nu2VarD.b;
        long jAddAndGet = z3 ? j.addAndGet(this, 2097152L) : 0L;
        nu2 nu2VarL = L(e(), nu2VarD, z2);
        if (nu2VarL == null || b(nu2VarL)) {
            if (z3) {
                A(jAddAndGet);
                return;
            } else {
                G();
                return;
            }
        }
        throw new RejectedExecutionException(this.d + " was terminated");
    }

    public final boolean isTerminated() {
        return k.get(this) == 1;
    }

    public final int m(c cVar) {
        Object objG = cVar.g();
        while (objG != l) {
            if (objG == null) {
                return 0;
            }
            c cVar2 = (c) objG;
            int iF = cVar2.f();
            if (iF != 0) {
                return iF;
            }
            objG = cVar2.g();
        }
        return -1;
    }

    public final c n() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.g.b((int) (2097151 & j2));
            if (cVar == null) {
                return null;
            }
            long j3 = (2097152 + j2) & (-2097152);
            int iM = this.m(cVar);
            if (iM >= 0) {
                n20 n20Var = this;
                if (i.compareAndSet(n20Var, j2, iM | j3)) {
                    cVar.o(l);
                    return cVar;
                }
                this = n20Var;
            }
        }
    }

    public final boolean o(c cVar) {
        if (cVar.g() != l) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            int iF = cVar.f();
            cVar.o(this.g.b((int) (2097151 & j2)));
            long j3 = ((2097152 + j2) & (-2097152)) | iF;
            n20 n20Var = this;
            if (i.compareAndSet(n20Var, j2, j3)) {
                return true;
            }
            this = n20Var;
        }
    }

    public final void p(c cVar, int i2, int i3) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            int iM = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (iM == i2) {
                iM = i3 == 0 ? this.m(cVar) : i3;
            }
            if (iM >= 0) {
                n20 n20Var = this;
                if (i.compareAndSet(n20Var, j2, j3 | iM)) {
                    return;
                } else {
                    this = n20Var;
                }
            }
        }
    }

    public final void t(nu2 nu2Var) {
        try {
            nu2Var.run();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                n0.a();
            }
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.g.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            c cVar = (c) this.g.b(i7);
            if (cVar != null) {
                int i8 = cVar.a.i();
                int i9 = b.a[cVar.c.ordinal()];
                if (i9 == 1) {
                    i4++;
                } else if (i9 == 2) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i8);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i9 == 3) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i8);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i9 == 4) {
                    i5++;
                    if (i8 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i8);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i9 != 5) {
                        iq3.a();
                        return null;
                    }
                    i6++;
                }
            }
        }
        long j2 = j.get(this);
        return this.d + '@' + u40.b(this) + "[Pool Size {core = " + this.a + ", max = " + this.b + "}, Worker States {CPU = " + i2 + ", blocking = " + i3 + ", parked = " + i4 + ", dormant = " + i5 + ", terminated = " + i6 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.e.c() + ", global blocking queue size = " + this.f.c() + ", Control State {created workers= " + ((int) (2097151 & j2)) + ", blocking tasks = " + ((int) ((4398044413952L & j2) >> 21)) + ", CPUs acquired = " + (this.a - ((int) ((9223367638808264704L & j2) >> 42))) + "}]";
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(long j2) throws InterruptedException {
        int i2;
        nu2 nu2VarE;
        if (k.compareAndSet(this, 0, 1)) {
            c cVarE = e();
            synchronized (this.g) {
                i2 = (int) (h().get(this) & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    Object objB = this.g.b(i3);
                    objB.getClass();
                    c cVar = (c) objB;
                    if (cVar != cVarE) {
                        while (cVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar);
                            cVar.join(j2);
                        }
                        cVar.a.j(this.f);
                    }
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.f.b();
            this.e.b();
            while (true) {
                if (cVarE == null) {
                    nu2VarE = (nu2) this.e.e();
                    if (nu2VarE == null && (nu2VarE = (nu2) this.f.e()) == null) {
                        break;
                    }
                } else {
                    nu2VarE = cVarE.e(true);
                    if (nu2VarE != null) {
                        continue;
                    }
                }
                t(nu2VarE);
            }
            if (cVarE != null) {
                cVarE.r(d.e);
            }
            i.set(this, 0L);
            j.set(this, 0L);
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

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class c extends Thread {
        public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");
        public final ia3 a;
        public final e12 b;
        public d c;
        public long d;
        public long e;
        public int f;
        public boolean g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        public c() {
            setDaemon(true);
            setContextClassLoader(n20.this.getClass().getClassLoader());
            this.a = new ia3();
            this.b = new e12();
            this.c = d.d;
            this.nextParkedWorker = n20.l;
            int iNanoTime = (int) System.nanoTime();
            this.f = iNanoTime == 0 ? 42 : iNanoTime;
        }

        public final void b(nu2 nu2Var) {
            this.d = 0L;
            if (this.c == d.c) {
                this.c = d.b;
            }
            if (!nu2Var.b) {
                n20.this.t(nu2Var);
                return;
            }
            if (r(d.b)) {
                n20.this.G();
            }
            n20.this.t(nu2Var);
            n20.h().addAndGet(n20.this, -2097152L);
            if (this.c != d.e) {
                this.c = d.d;
            }
        }

        public final nu2 c(boolean z) {
            nu2 nu2VarL;
            nu2 nu2VarL2;
            if (z) {
                boolean z2 = j(n20.this.a * 2) == 0;
                if (z2 && (nu2VarL2 = l()) != null) {
                    return nu2VarL2;
                }
                nu2 nu2VarK = this.a.k();
                if (nu2VarK != null) {
                    return nu2VarK;
                }
                if (!z2 && (nu2VarL = l()) != null) {
                    return nu2VarL;
                }
            } else {
                nu2 nu2VarL3 = l();
                if (nu2VarL3 != null) {
                    return nu2VarL3;
                }
            }
            return s(3);
        }

        public final nu2 d() {
            nu2 nu2VarL = this.a.l();
            return (nu2VarL == null && (nu2VarL = (nu2) n20.this.f.e()) == null) ? s(1) : nu2VarL;
        }

        public final nu2 e(boolean z) {
            return p() ? c(z) : d();
        }

        public final int f() {
            return this.indexInArray;
        }

        public final Object g() {
            return this.nextParkedWorker;
        }

        public final boolean i() {
            return this.nextParkedWorker != n20.l;
        }

        public final int j(int i2) {
            int i3 = this.f;
            int i4 = i3 ^ (i3 << 13);
            int i5 = i4 ^ (i4 >> 17);
            int i6 = i5 ^ (i5 << 5);
            this.f = i6;
            int i7 = i2 - 1;
            return (i7 & i2) == 0 ? i7 & i6 : (Integer.MAX_VALUE & i6) % i2;
        }

        public final void k() {
            if (this.d == 0) {
                this.d = System.nanoTime() + n20.this.c;
            }
            LockSupport.parkNanos(n20.this.c);
            if (System.nanoTime() - this.d >= 0) {
                this.d = 0L;
                t();
            }
        }

        public final nu2 l() {
            int iJ = j(2);
            n20 n20Var = n20.this;
            if (iJ == 0) {
                nu2 nu2Var = (nu2) n20Var.e.e();
                return nu2Var != null ? nu2Var : (nu2) n20.this.f.e();
            }
            nu2 nu2Var2 = (nu2) n20Var.f.e();
            return nu2Var2 != null ? nu2Var2 : (nu2) n20.this.e.e();
        }

        public final void m() {
            loop0: while (true) {
                boolean z = false;
                while (!n20.this.isTerminated() && this.c != d.e) {
                    nu2 nu2VarE = e(this.g);
                    if (nu2VarE != null) {
                        this.e = 0L;
                        b(nu2VarE);
                    } else {
                        this.g = false;
                        if (this.e == 0) {
                            q();
                        } else if (z) {
                            r(d.c);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.e);
                            this.e = 0L;
                        } else {
                            z = true;
                        }
                    }
                }
                break loop0;
            }
            r(d.e);
        }

        public final void n(int i2) {
            StringBuilder sb = new StringBuilder();
            sb.append(n20.this.d);
            sb.append("-worker-");
            sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
            setName(sb.toString());
            this.indexInArray = i2;
        }

        public final void o(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean p() {
            long j;
            if (this.c == d.a) {
                return true;
            }
            n20 n20Var = n20.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterH = n20.h();
            do {
                j = atomicLongFieldUpdaterH.get(n20Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    return false;
                }
            } while (!n20.h().compareAndSet(n20Var, j, j - 4398046511104L));
            this.c = d.a;
            return true;
        }

        public final void q() {
            if (!i()) {
                n20.this.o(this);
                return;
            }
            i.set(this, -1);
            while (i() && i.get(this) == -1 && !n20.this.isTerminated() && this.c != d.e) {
                r(d.c);
                Thread.interrupted();
                k();
            }
        }

        public final boolean r(d dVar) {
            d dVar2 = this.c;
            boolean z = dVar2 == d.a;
            if (z) {
                n20.h().addAndGet(n20.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.c = dVar;
            }
            return z;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m();
        }

        public final nu2 s(int i2) {
            int i3 = (int) (n20.h().get(n20.this) & 2097151);
            if (i3 < 2) {
                return null;
            }
            int iJ = j(i3);
            n20 n20Var = n20.this;
            long jMin = Long.MAX_VALUE;
            for (int i4 = 0; i4 < i3; i4++) {
                iJ++;
                if (iJ > i3) {
                    iJ = 1;
                }
                c cVar = (c) n20Var.g.b(iJ);
                if (cVar != null && cVar != this) {
                    long jR = cVar.a.r(i2, this.b);
                    if (jR == -1) {
                        e12 e12Var = this.b;
                        nu2 nu2Var = (nu2) e12Var.a;
                        e12Var.a = null;
                        return nu2Var;
                    }
                    if (jR > 0) {
                        jMin = Math.min(jMin, jR);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.e = jMin;
            return null;
        }

        public final void t() {
            n20 n20Var = n20.this;
            synchronized (n20Var.g) {
                try {
                    if (n20Var.isTerminated()) {
                        return;
                    }
                    if (((int) (n20.h().get(n20Var) & 2097151)) <= n20Var.a) {
                        return;
                    }
                    if (i.compareAndSet(this, -1, 1)) {
                        int i2 = this.indexInArray;
                        n(0);
                        n20Var.p(this, i2, 0);
                        int andDecrement = (int) (n20.h().getAndDecrement(n20Var) & 2097151);
                        if (andDecrement != i2) {
                            Object objB = n20Var.g.b(andDecrement);
                            objB.getClass();
                            c cVar = (c) objB;
                            n20Var.g.c(i2, cVar);
                            cVar.n(i2);
                            n20Var.p(cVar, andDecrement, i2);
                        }
                        n20Var.g.c(andDecrement, null);
                        j03 j03Var = j03.a;
                        this.c = d.e;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public c(n20 n20Var, int i2) {
            this();
            n(i2);
        }
    }
}
