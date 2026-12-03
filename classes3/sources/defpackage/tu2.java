package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class tu2 {
    public final uu2 a;
    public final String b;
    public boolean c;
    public mu2 d;
    public final List e;
    public boolean f;

    public tu2(uu2 uu2Var, String str) {
        uu2Var.getClass();
        str.getClass();
        this.a = uu2Var;
        this.b = str;
        this.e = new ArrayList();
    }

    public static /* synthetic */ void j(tu2 tu2Var, mu2 mu2Var, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        tu2Var.i(mu2Var, j);
    }

    public final void a() {
        if (l23.h && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return;
        }
        synchronized (this.a) {
            try {
                if (b()) {
                    h().h(this);
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        mu2 mu2Var = this.d;
        if (mu2Var != null) {
            mu2Var.getClass();
            if (mu2Var.a()) {
                this.f = true;
            }
        }
        int size = this.e.size() - 1;
        boolean z = false;
        if (size < 0) {
            return false;
        }
        while (true) {
            int i = size - 1;
            if (((mu2) this.e.get(size)).a()) {
                mu2 mu2Var2 = (mu2) this.e.get(size);
                if (uu2.h.a().isLoggable(Level.FINE)) {
                    ru2.c(mu2Var2, this, "canceled");
                }
                this.e.remove(size);
                z = true;
            }
            if (i < 0) {
                return z;
            }
            size = i;
        }
    }

    public final mu2 c() {
        return this.d;
    }

    public final boolean d() {
        return this.f;
    }

    public final List e() {
        return this.e;
    }

    public final String f() {
        return this.b;
    }

    public final boolean g() {
        return this.c;
    }

    public final uu2 h() {
        return this.a;
    }

    public final void i(mu2 mu2Var, long j) {
        mu2Var.getClass();
        synchronized (this.a) {
            if (!g()) {
                if (k(mu2Var, j, false)) {
                    h().h(this);
                }
                j03 j03Var = j03.a;
            } else if (mu2Var.a()) {
                if (uu2.h.a().isLoggable(Level.FINE)) {
                    ru2.c(mu2Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (uu2.h.a().isLoggable(Level.FINE)) {
                    ru2.c(mu2Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean k(mu2 mu2Var, long j, boolean z) {
        mu2Var.getClass();
        mu2Var.e(this);
        long jB = this.a.g().b();
        long j2 = jB + j;
        int iIndexOf = this.e.indexOf(mu2Var);
        if (iIndexOf != -1) {
            if (mu2Var.c() <= j2) {
                if (uu2.h.a().isLoggable(Level.FINE)) {
                    ru2.c(mu2Var, this, "already scheduled");
                }
                return false;
            }
            this.e.remove(iIndexOf);
        }
        mu2Var.g(j2);
        if (uu2.h.a().isLoggable(Level.FINE)) {
            ru2.c(mu2Var, this, z ? vz0.h("run again after ", ru2.b(j2 - jB)) : vz0.h("scheduled after ", ru2.b(j2 - jB)));
        }
        Iterator it = this.e.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((mu2) it.next()).c() - jB > j) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.e.size();
        }
        this.e.add(size, mu2Var);
        return size == 0;
    }

    public final void l(mu2 mu2Var) {
        this.d = mu2Var;
    }

    public final void m(boolean z) {
        this.f = z;
    }

    public final void n(boolean z) {
        this.c = z;
    }

    public final void o() {
        if (l23.h && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return;
        }
        synchronized (this.a) {
            try {
                n(true);
                if (b()) {
                    h().h(this);
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return this.b;
    }
}
