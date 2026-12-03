package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class j82 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(j82.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(j82.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(j82.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(j82.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(j82.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a;
    public final cn0 b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a extends nn0 implements bn0 {
        public static final a b = new a();

        public a() {
            super(2, k82.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final l82 f(long j, l82 l82Var) {
            return k82.h(j, l82Var);
        }

        @Override // defpackage.bn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return f(((Number) obj).longValue(), (l82) obj2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class b extends nn0 implements bn0 {
        public static final b b = new b();

        public b() {
            super(2, k82.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final l82 f(long j, l82 l82Var) {
            return k82.h(j, l82Var);
        }

        @Override // defpackage.bn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return f(((Number) obj).longValue(), (l82) obj2);
        }
    }

    public j82(int i, int i2) {
        this.a = i;
        if (i <= 0) {
            d23.a("Semaphore should have at least 1 permit, but had ", i);
            throw null;
        }
        if (i2 < 0 || i2 > i) {
            d23.a("The number of acquired permits should be in 0..", i);
            throw null;
        }
        l82 l82Var = new l82(0L, null, 2);
        this.head$volatile = l82Var;
        this.tail$volatile = l82Var;
        this._availablePermits$volatile = i - i2;
        this.b = new cn0() { // from class: i82
            @Override // defpackage.cn0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return j82.d(this.a, (Throwable) obj, (j03) obj2, (a20) obj3);
            }
        };
    }

    public static j03 d(j82 j82Var, Throwable th, j03 j03Var, a20 a20Var) {
        j82Var.o();
        return j03.a;
    }

    public final void e(xp xpVar) {
        while (h() <= 0) {
            xpVar.getClass();
            if (f((p43) xpVar)) {
                return;
            }
        }
        xpVar.s(j03.a, this.b);
    }

    public final boolean f(p43 p43Var) {
        Object objC;
        l82 l82Var = (l82) e.get(this);
        long andIncrement = f.getAndIncrement(this);
        a aVar = a.b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        long j = andIncrement / k82.f;
        loop0: while (true) {
            objC = hy.c(l82Var, j, aVar);
            if (!w72.c(objC)) {
                v72 v72VarB = w72.b(objC);
                while (true) {
                    v72 v72Var = (v72) atomicReferenceFieldUpdater.get(this);
                    if (v72Var.c >= v72VarB.c) {
                        break loop0;
                    }
                    if (!v72VarB.u()) {
                        break;
                    }
                    if (i0.a(atomicReferenceFieldUpdater, this, v72Var, v72VarB)) {
                        if (v72Var.p()) {
                            v72Var.n();
                        }
                    } else if (v72VarB.p()) {
                        v72VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        l82 l82Var2 = (l82) w72.b(objC);
        int i = (int) (andIncrement % k82.f);
        if (ms.a(l82Var2.v(), i, null, p43Var)) {
            p43Var.a(l82Var2, i);
            return true;
        }
        if (ms.a(l82Var2.v(), i, k82.b, k82.c)) {
            if (p43Var instanceof xp) {
                p43Var.getClass();
                ((xp) p43Var).s(j03.a, this.b);
            } else if (p43Var instanceof g82) {
                ((g82) p43Var).g(j03.a);
            } else {
                n21.a("unexpected: ", p43Var);
            }
            return true;
        }
        return false;
    }

    public final void g() {
        int i;
        do {
            i = g.get(this);
            if (i <= this.a) {
                return;
            }
        } while (!g.compareAndSet(this, i, this.a));
    }

    public final int h() {
        int andDecrement;
        do {
            andDecrement = g.getAndDecrement(this);
        } while (andDecrement > this.a);
        return andDecrement;
    }

    public final int i() {
        return Math.max(g.get(this), 0);
    }

    public final void o() {
        do {
            int andIncrement = g.getAndIncrement(this);
            if (andIncrement >= this.a) {
                g();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!r());
    }

    public final boolean p() {
        while (true) {
            int i = g.get(this);
            if (i > this.a) {
                g();
            } else {
                if (i <= 0) {
                    return false;
                }
                if (g.compareAndSet(this, i, i - 1)) {
                    return true;
                }
            }
        }
    }

    public final boolean q(Object obj) {
        if (!(obj instanceof xp)) {
            if (obj instanceof g82) {
                return ((g82) obj).c(this, j03.a);
            }
            n21.a("unexpected: ", obj);
            return false;
        }
        xp xpVar = (xp) obj;
        Object objQ = xpVar.q(j03.a, null, this.b);
        if (objQ == null) {
            return false;
        }
        xpVar.x(objQ);
        return true;
    }

    public final boolean r() {
        Object objC;
        l82 l82Var = (l82) c.get(this);
        long andIncrement = d.getAndIncrement(this);
        long j = andIncrement / k82.f;
        b bVar = b.b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        loop0: while (true) {
            objC = hy.c(l82Var, j, bVar);
            if (w72.c(objC)) {
                break;
            }
            v72 v72VarB = w72.b(objC);
            while (true) {
                v72 v72Var = (v72) atomicReferenceFieldUpdater.get(this);
                if (v72Var.c >= v72VarB.c) {
                    break loop0;
                }
                if (!v72VarB.u()) {
                    break;
                }
                if (i0.a(atomicReferenceFieldUpdater, this, v72Var, v72VarB)) {
                    if (v72Var.p()) {
                        v72Var.n();
                    }
                } else if (v72VarB.p()) {
                    v72VarB.n();
                }
            }
        }
        l82 l82Var2 = (l82) w72.b(objC);
        l82Var2.b();
        if (l82Var2.c > j) {
            return false;
        }
        int i = (int) (andIncrement % k82.f);
        Object andSet = l82Var2.v().getAndSet(i, k82.b);
        if (andSet != null) {
            if (andSet == k82.e) {
                return false;
            }
            return q(andSet);
        }
        int i2 = k82.a;
        for (int i3 = 0; i3 < i2; i3++) {
            if (l82Var2.v().get(i) == k82.c) {
                return true;
            }
        }
        return !ms.a(l82Var2.v(), i, k82.b, k82.d);
    }
}
