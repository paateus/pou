package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class uu2 {
    public static final b h = new b(null);
    public static final uu2 i = new uu2(new c(l23.N(vz0.h(l23.i, " TaskRunner"), true)));
    public static final Logger j;
    public final a a;
    public int b;
    public boolean c;
    public long d;
    public final List e;
    public final List f;
    public final Runnable g;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface a {
        void a(uu2 uu2Var);

        long b();

        void c(uu2 uu2Var, long j);

        void execute(Runnable runnable);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements a {
        public final ThreadPoolExecutor a;

        public c(ThreadFactory threadFactory) {
            threadFactory.getClass();
            this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // uu2.a
        public void a(uu2 uu2Var) {
            uu2Var.getClass();
            uu2Var.notify();
        }

        @Override // uu2.a
        public long b() {
            return System.nanoTime();
        }

        @Override // uu2.a
        public void c(uu2 uu2Var, long j) throws InterruptedException {
            uu2Var.getClass();
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                uu2Var.wait(j2, (int) j3);
            }
        }

        @Override // uu2.a
        public void execute(Runnable runnable) {
            runnable.getClass();
            this.a.execute(runnable);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mu2 mu2VarD;
            long jB;
            while (true) {
                uu2 uu2Var = uu2.this;
                synchronized (uu2Var) {
                    mu2VarD = uu2Var.d();
                }
                if (mu2VarD == null) {
                    return;
                }
                tu2 tu2VarD = mu2VarD.d();
                tu2VarD.getClass();
                uu2 uu2Var2 = uu2.this;
                boolean zIsLoggable = uu2.h.a().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jB = tu2VarD.h().g().b();
                    ru2.c(mu2VarD, tu2VarD, "starting");
                } else {
                    jB = -1;
                }
                try {
                    try {
                        uu2Var2.j(mu2VarD);
                        j03 j03Var = j03.a;
                        if (zIsLoggable) {
                            ru2.c(mu2VarD, tu2VarD, vz0.h("finished run in ", ru2.b(tu2VarD.h().g().b() - jB)));
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    if (zIsLoggable) {
                        ru2.c(mu2VarD, tu2VarD, vz0.h("failed a run in ", ru2.b(tu2VarD.h().g().b() - jB)));
                    }
                    throw th;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(uu2.class.getName());
        logger.getClass();
        j = logger;
    }

    public uu2(a aVar) {
        aVar.getClass();
        this.a = aVar;
        this.b = 10000;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new d();
    }

    public final void c(mu2 mu2Var, long j2) {
        if (l23.h && !Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", this);
            return;
        }
        tu2 tu2VarD = mu2Var.d();
        tu2VarD.getClass();
        if (tu2VarD.c() != mu2Var) {
            t72.a("Check failed.");
            return;
        }
        boolean zD = tu2VarD.d();
        tu2VarD.m(false);
        tu2VarD.l(null);
        this.e.remove(tu2VarD);
        if (j2 != -1 && !zD && !tu2VarD.g()) {
            tu2VarD.k(mu2Var, j2, true);
        }
        if (tu2VarD.e().isEmpty()) {
            return;
        }
        this.f.add(tu2VarD);
    }

    public final mu2 d() {
        boolean z;
        if (l23.h && !Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", this);
            return null;
        }
        while (!this.f.isEmpty()) {
            long jB = this.a.b();
            Iterator it = this.f.iterator();
            long jMin = Long.MAX_VALUE;
            mu2 mu2Var = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                mu2 mu2Var2 = (mu2) ((tu2) it.next()).e().get(0);
                long jMax = Math.max(0L, mu2Var2.c() - jB);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (mu2Var != null) {
                        z = true;
                        break;
                    }
                    mu2Var = mu2Var2;
                }
            }
            if (mu2Var != null) {
                e(mu2Var);
                if (z || (!this.c && !this.f.isEmpty())) {
                    this.a.execute(this.g);
                }
                return mu2Var;
            }
            if (this.c) {
                if (jMin < this.d - jB) {
                    this.a.a(this);
                }
                return null;
            }
            this.c = true;
            this.d = jB + jMin;
            try {
                try {
                    this.a.c(this, jMin);
                } catch (InterruptedException unused) {
                    f();
                }
            } finally {
                this.c = false;
            }
        }
        return null;
    }

    public final void e(mu2 mu2Var) {
        if (l23.h && !Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", this);
            return;
        }
        mu2Var.g(-1L);
        tu2 tu2VarD = mu2Var.d();
        tu2VarD.getClass();
        tu2VarD.e().remove(mu2Var);
        this.f.remove(tu2VarD);
        tu2VarD.l(mu2Var);
        this.e.add(tu2VarD);
    }

    public final void f() {
        int size = this.e.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                ((tu2) this.e.get(size)).b();
                if (i2 < 0) {
                    break;
                } else {
                    size = i2;
                }
            }
        }
        int size2 = this.f.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i3 = size2 - 1;
            tu2 tu2Var = (tu2) this.f.get(size2);
            tu2Var.b();
            if (tu2Var.e().isEmpty()) {
                this.f.remove(size2);
            }
            if (i3 < 0) {
                return;
            } else {
                size2 = i3;
            }
        }
    }

    public final a g() {
        return this.a;
    }

    public final void h(tu2 tu2Var) {
        tu2Var.getClass();
        if (l23.h && !Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", this);
            return;
        }
        if (tu2Var.c() == null) {
            boolean zIsEmpty = tu2Var.e().isEmpty();
            List list = this.f;
            if (zIsEmpty) {
                list.remove(tu2Var);
            } else {
                l23.c(list, tu2Var);
            }
        }
        boolean z = this.c;
        a aVar = this.a;
        if (z) {
            aVar.a(this);
        } else {
            aVar.execute(this.g);
        }
    }

    public final tu2 i() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new tu2(this, vz0.h("Q", Integer.valueOf(i2)));
    }

    public final void j(mu2 mu2Var) {
        if (l23.h && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(mu2Var.b());
        try {
            long jF = mu2Var.f();
            synchronized (this) {
                c(mu2Var, jF);
                j03 j03Var = j03.a;
            }
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                c(mu2Var, -1L);
                j03 j03Var2 = j03.a;
                threadCurrentThread.setName(name);
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final Logger a() {
            return uu2.j;
        }

        public b() {
        }
    }
}
