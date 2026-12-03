package defpackage;

import defpackage.s50;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class rc0 extends sc0 implements s50 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(rc0.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(rc0.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(rc0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class a extends c {
        public final xp c;

        public a(long j, xp xpVar) {
            super(j);
            this.c = xpVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.n(rc0.this, j03.a);
        }

        @Override // rc0.c
        public String toString() {
            return super.toString() + this.c;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends c {
        public final Runnable c;

        public b(long j, Runnable runnable) {
            super(j);
            this.c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.run();
        }

        @Override // rc0.c
        public String toString() {
            return super.toString() + this.c;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class c implements Runnable, Comparable, h70, pv2 {
        private volatile Object _heap;
        public long a;
        public int b = -1;

        public c(long j) {
            this.a = j;
        }

        @Override // java.lang.Comparable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j = this.a - cVar.a;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        @Override // defpackage.pv2
        public ov2 d() {
            Object obj = this._heap;
            if (obj instanceof ov2) {
                return (ov2) obj;
            }
            return null;
        }

        @Override // defpackage.h70
        public final void e() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == uc0.a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.h(this);
                    }
                    this._heap = uc0.a;
                    j03 j03Var = j03.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.pv2
        public void f(ov2 ov2Var) {
            if (this._heap != uc0.a) {
                this._heap = ov2Var;
            } else {
                kn.a("Failed requirement.");
            }
        }

        @Override // defpackage.pv2
        public int getIndex() {
            return this.b;
        }

        public final int i(long j, d dVar, rc0 rc0Var) {
            synchronized (this) {
                if (this._heap == uc0.a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVar = (c) dVar.b();
                        if (rc0Var.b()) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.c = j;
                        } else {
                            long j2 = cVar.a;
                            if (j2 - j < 0) {
                                j = j2;
                            }
                            if (j - dVar.c > 0) {
                                dVar.c = j;
                            }
                        }
                        long j3 = this.a;
                        long j4 = dVar.c;
                        if (j3 - j4 < 0) {
                            this.a = j4;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean j(long j) {
            return j - this.a >= 0;
        }

        @Override // defpackage.pv2
        public void setIndex(int i) {
            this.b = i;
        }

        public String toString() {
            return "Delayed[nanos=" + this.a + ']';
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d extends ov2 {
        public long c;

        public d(long j) {
            this.c = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b() {
        return h.get(this) == 1;
    }

    @Override // defpackage.qc0
    public long C0() {
        if (F0()) {
            return 0L;
        }
        U0();
        Runnable runnableS0 = S0();
        if (runnableS0 == null) {
            return q0();
        }
        runnableS0.run();
        return 0L;
    }

    public final void R0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (i0.a(f, this, (Object) null, uc0.b)) {
                    return;
                }
            } else if (obj instanceof ua1) {
                ((ua1) obj).d();
                return;
            } else {
                if (obj == uc0.b) {
                    return;
                }
                ua1 ua1Var = new ua1(8, true);
                ua1Var.a((Runnable) obj);
                if (i0.a(f, this, obj, ua1Var)) {
                    return;
                }
            }
        }
    }

    public final Runnable S0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof ua1) {
                ua1 ua1Var = (ua1) obj;
                Object objM = ua1Var.m();
                if (objM != ua1.h) {
                    return (Runnable) objM;
                }
                i0.a(f, this, obj, ua1Var.l());
            } else {
                if (obj == uc0.b) {
                    return null;
                }
                if (i0.a(f, this, obj, (Object) null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    public void T0(Runnable runnable) {
        U0();
        if (V0(runnable)) {
            P0();
        } else {
            e50.i.T0(runnable);
        }
    }

    public final void U0() {
        pv2 pv2VarI;
        d dVar = (d) g.get(this);
        if (dVar == null || dVar.e()) {
            return;
        }
        n0.a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    pv2 pv2VarB = dVar.b();
                    if (pv2VarB != null) {
                        c cVar = (c) pv2VarB;
                        pv2VarI = cVar.j(jNanoTime) ? V0(cVar) : false ? dVar.i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((c) pv2VarI) != null);
    }

    public final boolean V0(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (b()) {
                return false;
            }
            if (obj == null) {
                if (i0.a(f, this, (Object) null, runnable)) {
                    return true;
                }
            } else if (obj instanceof ua1) {
                ua1 ua1Var = (ua1) obj;
                int iA = ua1Var.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    i0.a(f, this, obj, ua1Var.l());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == uc0.b) {
                    return false;
                }
                ua1 ua1Var2 = new ua1(8, true);
                ua1Var2.a((Runnable) obj);
                ua1Var2.a(runnable);
                if (i0.a(f, this, obj, ua1Var2)) {
                    return true;
                }
            }
        }
    }

    public boolean Z0() {
        if (!B0()) {
            return false;
        }
        d dVar = (d) g.get(this);
        if (dVar != null && !dVar.e()) {
            return false;
        }
        Object obj = f.get(this);
        if (obj == null) {
            return true;
        }
        return obj instanceof ua1 ? ((ua1) obj).j() : obj == uc0.b;
    }

    public final void a1() {
        c cVar;
        n0.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) g.get(this);
            if (dVar == null || (cVar = (c) dVar.j()) == null) {
                return;
            } else {
                O0(jNanoTime, cVar);
            }
        }
    }

    public final void b1() {
        f.set(this, null);
        g.set(this, null);
    }

    public final void c1(long j, c cVar) {
        int iD1 = d1(j, cVar);
        if (iD1 == 0) {
            if (g1(cVar)) {
                P0();
            }
        } else if (iD1 == 1) {
            O0(j, cVar);
        } else {
            if (iD1 == 2) {
                return;
            }
            t72.a("unexpected result");
        }
    }

    public h70 d(long j, Runnable runnable, a20 a20Var) {
        return s50.a.a(this, j, runnable, a20Var);
    }

    public final int d1(long j, c cVar) {
        if (b()) {
            return 1;
        }
        d dVar = (d) g.get(this);
        if (dVar == null) {
            i0.a(g, this, (Object) null, new d(j));
            Object obj = g.get(this);
            obj.getClass();
            dVar = (d) obj;
        }
        return cVar.i(j, dVar, this);
    }

    public final h70 e1(long j, Runnable runnable) {
        long jC = uc0.c(j);
        if (jC >= 4611686018427387903L) {
            return sk1.a;
        }
        n0.a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jC + jNanoTime, runnable);
        c1(jNanoTime, bVar);
        return bVar;
    }

    public final void f1(boolean z) {
        h.set(this, z ? 1 : 0);
    }

    public final boolean g1(c cVar) {
        d dVar = (d) g.get(this);
        return (dVar != null ? (c) dVar.f() : null) == cVar;
    }

    @Override // defpackage.s50
    public void h(long j, xp xpVar) {
        long jC = uc0.c(j);
        if (jC < 4611686018427387903L) {
            n0.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, xpVar);
            c1(jNanoTime, aVar);
            bq.a(xpVar, aVar);
        }
    }

    @Override // defpackage.h20
    public final void j(a20 a20Var, Runnable runnable) {
        T0(runnable);
    }

    @Override // defpackage.qc0
    public long q0() {
        c cVar;
        if (super.q0() == 0) {
            return 0L;
        }
        Object obj = f.get(this);
        if (obj != null) {
            if (!(obj instanceof ua1)) {
                return obj == uc0.b ? Long.MAX_VALUE : 0L;
            }
            if (!((ua1) obj).j()) {
                return 0L;
            }
        }
        d dVar = (d) g.get(this);
        if (dVar == null || (cVar = (c) dVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j = cVar.a;
        n0.a();
        return h02.d(j - System.nanoTime(), 0L);
    }

    @Override // defpackage.qc0
    public void shutdown() {
        mv2.a.c();
        f1(true);
        R0();
        while (C0() <= 0) {
        }
        a1();
    }
}
