package defpackage;

import defpackage.t02;
import java.io.IOException;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class v02 {
    public static final a f = new a(null);
    public final int a;
    public final long b;
    public final tu2 c;
    public final b d;
    public final ConcurrentLinkedQueue e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends mu2 {
        public b(String str) {
            super(str, false, 2, null);
        }

        @Override // defpackage.mu2
        public long f() {
            return v02.this.b(System.nanoTime());
        }
    }

    public v02(uu2 uu2Var, int i, long j, TimeUnit timeUnit) {
        uu2Var.getClass();
        timeUnit.getClass();
        this.a = i;
        this.b = timeUnit.toNanos(j);
        this.c = uu2Var.i();
        this.d = new b(vz0.h(l23.i, " ConnectionPool"));
        this.e = new ConcurrentLinkedQueue();
        if (j > 0) {
            return;
        }
        i23.a(vz0.h("keepAliveDuration <= 0: ", Long.valueOf(j)));
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:8:0x001e, B:15:0x002d, B:13:0x0027, B:18:0x0031), top: B:26:0x001e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(u3 u3Var, t02 t02Var, List list, boolean z) {
        u3Var.getClass();
        t02Var.getClass();
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            u02 u02Var = (u02) it.next();
            u02Var.getClass();
            synchronized (u02Var) {
                if (z) {
                    try {
                        if (u02Var.v()) {
                            if (u02Var.t(u3Var, list)) {
                                t02Var.d(u02Var);
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                j03 j03Var = j03.a;
            }
        }
        return false;
    }

    public final long b(long j) throws IOException {
        Iterator it = this.e.iterator();
        int i = 0;
        long j2 = Long.MIN_VALUE;
        u02 u02Var = null;
        int i2 = 0;
        while (it.hasNext()) {
            u02 u02Var2 = (u02) it.next();
            u02Var2.getClass();
            synchronized (u02Var2) {
                if (e(u02Var2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long jO = j - u02Var2.o();
                    if (jO > j2) {
                        u02Var = u02Var2;
                        j2 = jO;
                    }
                    j03 j03Var = j03.a;
                }
            }
        }
        long j3 = this.b;
        if (j2 < j3 && i <= this.a) {
            if (i > 0) {
                return j3 - j2;
            }
            if (i2 > 0) {
                return j3;
            }
            return -1L;
        }
        u02Var.getClass();
        synchronized (u02Var) {
            if (!u02Var.n().isEmpty()) {
                return 0L;
            }
            if (u02Var.o() + j2 != j) {
                return 0L;
            }
            u02Var.C(true);
            this.e.remove(u02Var);
            l23.n(u02Var.D());
            if (this.e.isEmpty()) {
                this.c.a();
            }
            return 0L;
        }
    }

    public final boolean c(u02 u02Var) {
        u02Var.getClass();
        if (l23.h && !Thread.holdsLock(u02Var)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", u02Var);
            return false;
        }
        if (!u02Var.p() && this.a != 0) {
            tu2.j(this.c, this.d, 0L, 2, null);
            return false;
        }
        u02Var.C(true);
        this.e.remove(u02Var);
        if (this.e.isEmpty()) {
            this.c.a();
        }
        return true;
    }

    public final int d() {
        return this.e.size();
    }

    public final int e(u02 u02Var, long j) {
        if (l23.h && !Thread.holdsLock(u02Var)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", u02Var);
            return 0;
        }
        List listN = u02Var.n();
        int i = 0;
        while (i < listN.size()) {
            Reference reference = (Reference) listN.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                ds1.a.g().m("A connection to " + u02Var.z().a().l() + " was leaked. Did you forget to close a response body?", ((t02.b) reference).a());
                listN.remove(i);
                u02Var.C(true);
                if (listN.isEmpty()) {
                    u02Var.B(j - this.b);
                    return 0;
                }
            }
        }
        return listN.size();
    }

    public final void f(u02 u02Var) {
        u02Var.getClass();
        if (l23.h && !Thread.holdsLock(u02Var)) {
            z60.a(Thread.currentThread().getName(), " MUST hold lock on ", u02Var);
        } else {
            this.e.add(u02Var);
            tu2.j(this.c, this.d, 0L, 2, null);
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
}
