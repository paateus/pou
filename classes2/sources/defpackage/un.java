package defpackage;

import defpackage.l32;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class un implements zr {
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(un.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(un.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(un.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(un.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(un.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(un.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(un.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(un.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(un.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    public final int a;
    public final nm0 b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    public final cn0 c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class a implements is, p43 {
        public Object a = vn.p;
        public zp b;

        public a() {
        }

        @Override // defpackage.p43
        public void a(v72 v72Var, int i) {
            zp zpVar = this.b;
            if (zpVar != null) {
                zpVar.a(v72Var, i);
            }
        }

        @Override // defpackage.is
        public Object b(r10 r10Var) throws Throwable {
            ns nsVarY;
            boolean zG = true;
            if (this.a == vn.p || this.a == vn.z()) {
                un unVar = un.this;
                ns nsVar = (ns) un.h0().get(unVar);
                while (true) {
                    if (unVar.v0()) {
                        zG = g();
                        break;
                    }
                    long andIncrement = un.i0().getAndIncrement(unVar);
                    int i = vn.b;
                    long j = andIncrement / i;
                    int i2 = (int) (andIncrement % i);
                    if (nsVar.c != j) {
                        nsVarY = unVar.Y(j, nsVar);
                        if (nsVarY == null) {
                            continue;
                        }
                    } else {
                        nsVarY = nsVar;
                    }
                    Object objJ1 = unVar.j1(nsVarY, i2, andIncrement, null);
                    if (objJ1 == vn.m) {
                        t72.a("unreachable");
                        return null;
                    }
                    if (objJ1 == vn.o) {
                        if (andIncrement < unVar.n0()) {
                            nsVarY.b();
                        }
                        nsVar = nsVarY;
                    } else {
                        if (objJ1 == vn.n) {
                            return f(nsVarY, i2, andIncrement, r10Var);
                        }
                        nsVarY.b();
                        this.a = objJ1;
                    }
                }
            }
            return fn.a(zG);
        }

        public final Object f(ns nsVar, int i, long j, r10 r10Var) {
            Boolean boolA;
            nm0 nm0Var;
            ns nsVar2;
            un unVar = un.this;
            zp zpVarB = bq.b(wz0.c(r10Var));
            try {
                this.b = zpVarB;
                Object objJ1 = unVar.j1(nsVar, i, j, this);
                if (objJ1 == vn.m) {
                    unVar.P0(this, nsVar, i);
                } else {
                    cn0 cn0VarK = null;
                    if (objJ1 == vn.o) {
                        if (j < unVar.n0()) {
                            nsVar.b();
                        }
                        ns nsVar3 = (ns) un.h0().get(unVar);
                        while (true) {
                            if (unVar.v0()) {
                                h();
                                break;
                            }
                            long andIncrement = un.i0().getAndIncrement(unVar);
                            int i2 = vn.b;
                            long j2 = andIncrement / i2;
                            int i3 = (int) (andIncrement % i2);
                            if (nsVar3.c != j2) {
                                ns nsVarY = unVar.Y(j2, nsVar3);
                                if (nsVarY != null) {
                                    nsVar2 = nsVarY;
                                }
                            } else {
                                nsVar2 = nsVar3;
                            }
                            objJ1 = unVar.j1(nsVar2, i3, andIncrement, this);
                            ns nsVar4 = nsVar2;
                            if (objJ1 == vn.m) {
                                unVar.P0(this, nsVar4, i3);
                                break;
                            }
                            if (objJ1 == vn.o) {
                                if (andIncrement < unVar.n0()) {
                                    nsVar4.b();
                                }
                                nsVar3 = nsVar4;
                            } else {
                                if (objJ1 == vn.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                nsVar4.b();
                                this.a = objJ1;
                                this.b = null;
                                boolA = fn.a(true);
                                nm0Var = unVar.b;
                                if (nm0Var != null) {
                                }
                            }
                        }
                        zpVarB.s(boolA, cn0VarK);
                    } else {
                        nsVar.b();
                        this.a = objJ1;
                        this.b = null;
                        boolA = fn.a(true);
                        nm0Var = unVar.b;
                        if (nm0Var != null) {
                            cn0VarK = unVar.K(nm0Var, objJ1);
                        }
                        zpVarB.s(boolA, cn0VarK);
                    }
                }
                Object objA = zpVarB.A();
                if (objA == xz0.f()) {
                    t40.c(r10Var);
                }
                return objA;
            } catch (Throwable th) {
                zpVarB.O();
                throw th;
            }
        }

        public final boolean g() throws Throwable {
            this.a = vn.z();
            Throwable thD0 = un.this.d0();
            if (thD0 == null) {
                return false;
            }
            throw op2.a(thD0);
        }

        public final void h() {
            zp zpVar = this.b;
            zpVar.getClass();
            this.b = null;
            this.a = vn.z();
            Throwable thD0 = un.this.d0();
            if (thD0 == null) {
                l32.a aVar = l32.b;
                zpVar.resumeWith(l32.b(Boolean.FALSE));
            } else {
                l32.a aVar2 = l32.b;
                zpVar.resumeWith(l32.b(n32.a(thD0)));
            }
        }

        public final boolean i(Object obj) {
            zp zpVar = this.b;
            zpVar.getClass();
            this.b = null;
            this.a = obj;
            Boolean bool = Boolean.TRUE;
            un unVar = un.this;
            nm0 nm0Var = unVar.b;
            return vn.B(zpVar, bool, nm0Var != null ? unVar.K(nm0Var, obj) : null);
        }

        public final void j() {
            zp zpVar = this.b;
            zpVar.getClass();
            this.b = null;
            this.a = vn.z();
            Throwable thD0 = un.this.d0();
            if (thD0 == null) {
                l32.a aVar = l32.b;
                zpVar.resumeWith(l32.b(Boolean.FALSE));
            } else {
                l32.a aVar2 = l32.b;
                zpVar.resumeWith(l32.b(n32.a(thD0)));
            }
        }

        @Override // defpackage.is
        public Object next() throws Throwable {
            Object obj = this.a;
            if (obj == vn.p) {
                t72.a("`hasNext()` has not been invoked");
                return null;
            }
            this.a = vn.p;
            if (obj != vn.z()) {
                return obj;
            }
            throw op2.a(un.this.g0());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class b extends nn0 implements cn0 {
        public b(Object obj) {
            super(3, obj, un.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void f(Throwable th, Object obj, a20 a20Var) {
            ((un) this.receiver).G0(th, obj, a20Var);
        }

        @Override // defpackage.cn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            f((Throwable) obj, obj2, (a20) obj3);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class c extends nn0 implements cn0 {
        public c(Object obj) {
            super(3, obj, un.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void f(Throwable th, Object obj, a20 a20Var) {
            ((un) this.receiver).F0(th, obj, a20Var);
        }

        @Override // defpackage.cn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            f((Throwable) obj, ((ls) obj2).k(), (a20) obj3);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class d extends nn0 implements cn0 {
        public static final d b = new d();

        public d() {
            super(3, un.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void f(un unVar, g82 g82Var, Object obj) {
            unVar.W0(g82Var, obj);
        }

        @Override // defpackage.cn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            f((un) obj, (g82) obj2, obj3);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class e extends nn0 implements cn0 {
        public static final e b = new e();

        public e() {
            super(3, un.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.cn0
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Object invoke(un unVar, Object obj, Object obj2) {
            return unVar.R0(obj, obj2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class f extends s10 {
        public /* synthetic */ Object t;
        public int v;

        public f(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            Object objT0 = un.T0(un.this, this);
            return objT0 == xz0.f() ? objT0 : ls.b(objT0);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class g extends s10 {
        public Object t;
        public Object u;
        public int v;
        public long w;
        public /* synthetic */ Object x;
        public int z;

        public g(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.x = obj;
            this.z |= Integer.MIN_VALUE;
            Object objU0 = un.this.U0(null, 0, 0L, this);
            return objU0 == xz0.f() ? objU0 : ls.b(objU0);
        }
    }

    public un(int i2, nm0 nm0Var) {
        this.a = i2;
        this.b = nm0Var;
        if (i2 < 0) {
            gs2.a("Invalid channel capacity: ", i2, ", should be >=0");
            throw null;
        }
        this.bufferEnd$volatile = vn.A(i2);
        this.completedExpandBuffersAndPauseFlag$volatile = b0();
        ns nsVar = new ns(0L, null, this, 3);
        this.sendSegment$volatile = nsVar;
        this.receiveSegment$volatile = nsVar;
        if (z0()) {
            nsVar = vn.a;
            nsVar.getClass();
        }
        this.bufferEndSegment$volatile = nsVar;
        this.c = nm0Var != null ? new cn0() { // from class: rn
            @Override // defpackage.cn0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return un.b(this.a, (g82) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = vn.s;
    }

    public static /* synthetic */ Object S0(un unVar, r10 r10Var) throws Throwable {
        ns nsVar;
        ns nsVar2 = (ns) h0().get(unVar);
        while (!unVar.v0()) {
            long andIncrement = i0().getAndIncrement(unVar);
            int i2 = vn.b;
            long j2 = andIncrement / i2;
            int i3 = (int) (andIncrement % i2);
            if (nsVar2.c != j2) {
                ns nsVarY = unVar.Y(j2, nsVar2);
                if (nsVarY == null) {
                    continue;
                } else {
                    nsVar = nsVarY;
                }
            } else {
                nsVar = nsVar2;
            }
            un unVar2 = unVar;
            Object objJ1 = unVar2.j1(nsVar, i3, andIncrement, null);
            if (objJ1 == vn.m) {
                t72.a("unexpected");
                return null;
            }
            if (objJ1 != vn.o) {
                if (objJ1 == vn.n) {
                    return unVar2.V0(nsVar, i3, andIncrement, r10Var);
                }
                nsVar.b();
                return objJ1;
            }
            if (andIncrement < unVar2.n0()) {
                nsVar.b();
            }
            unVar = unVar2;
            nsVar2 = nsVar;
        }
        throw op2.a(unVar.g0());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object T0(un unVar, r10 r10Var) throws Throwable {
        f fVar;
        ns nsVar;
        if (r10Var instanceof f) {
            fVar = (f) r10Var;
            int i2 = fVar.v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.v = i2 - Integer.MIN_VALUE;
            } else {
                fVar = unVar.new f(r10Var);
            }
        }
        f fVar2 = fVar;
        Object obj = fVar2.t;
        Object objF = xz0.f();
        int i3 = fVar2.v;
        if (i3 != 0) {
            if (i3 == 1) {
                n32.b(obj);
                return ((ls) obj).k();
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        ns nsVar2 = (ns) h0().get(unVar);
        while (!unVar.v0()) {
            long andIncrement = i0().getAndIncrement(unVar);
            int i4 = vn.b;
            long j2 = andIncrement / i4;
            int i5 = (int) (andIncrement % i4);
            if (nsVar2.c != j2) {
                ns nsVarY = unVar.Y(j2, nsVar2);
                if (nsVarY == null) {
                    continue;
                } else {
                    nsVar = nsVarY;
                }
            } else {
                nsVar = nsVar2;
            }
            un unVar2 = unVar;
            Object objJ1 = unVar2.j1(nsVar, i5, andIncrement, null);
            if (objJ1 == vn.m) {
                t72.a("unexpected");
                return null;
            }
            if (objJ1 != vn.o) {
                if (objJ1 != vn.n) {
                    nsVar.b();
                    return ls.b.c(objJ1);
                }
                fVar2.v = 1;
                Object objU0 = unVar2.U0(nsVar, i5, andIncrement, fVar2);
                return objU0 == objF ? objF : objU0;
            }
            if (andIncrement < unVar2.n0()) {
                nsVar.b();
            }
            unVar = unVar2;
            nsVar2 = nsVar;
        }
        return ls.b.a(unVar.d0());
    }

    public static j03 a(Object obj, un unVar, g82 g82Var, Throwable th, Object obj2, a20 a20Var) {
        if (obj != vn.z()) {
            vm1.a(unVar.b, obj, g82Var.getContext());
        }
        return j03.a;
    }

    public static cn0 b(final un unVar, final g82 g82Var, Object obj, final Object obj2) {
        return new cn0() { // from class: tn
            @Override // defpackage.cn0
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return un.a(obj2, unVar, g82Var, (Throwable) obj3, obj4, (a20) obj5);
            }
        };
    }

    public static /* synthetic */ Object b1(un unVar, Object obj, r10 r10Var) {
        ns nsVar;
        ns nsVar2 = (ns) l0().get(unVar);
        while (true) {
            long andIncrement = m0().getAndIncrement(unVar);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zX0 = unVar.x0(andIncrement);
            int i2 = vn.b;
            long j3 = j2 / i2;
            int i3 = (int) (j2 % i2);
            if (nsVar2.c != j3) {
                ns nsVarZ = unVar.Z(j3, nsVar2);
                if (nsVarZ != null) {
                    nsVar = nsVarZ;
                } else if (zX0) {
                    Object objL0 = unVar.L0(obj, r10Var);
                    if (objL0 == xz0.f()) {
                        return objL0;
                    }
                }
            } else {
                nsVar = nsVar2;
            }
            un unVar2 = unVar;
            Object obj2 = obj;
            int iL1 = unVar2.l1(nsVar, i3, obj2, j2, null, zX0);
            if (iL1 == 0) {
                nsVar.b();
                break;
            }
            if (iL1 == 1) {
                break;
            }
            if (iL1 != 2) {
                if (iL1 == 3) {
                    Object objC1 = unVar2.c1(nsVar, i3, obj2, j2, r10Var);
                    if (objC1 == xz0.f()) {
                        return objC1;
                    }
                } else if (iL1 != 4) {
                    if (iL1 == 5) {
                        nsVar.b();
                    }
                    unVar = unVar2;
                    nsVar2 = nsVar;
                    obj = obj2;
                } else {
                    if (j2 < unVar2.j0()) {
                        nsVar.b();
                    }
                    Object objL02 = unVar2.L0(obj2, r10Var);
                    if (objL02 == xz0.f()) {
                        return objL02;
                    }
                }
            } else if (zX0) {
                nsVar.t();
                Object objL03 = unVar2.L0(obj2, r10Var);
                if (objL03 == xz0.f()) {
                    return objL03;
                }
            }
        }
        return j03.a;
    }

    public static j03 e(nm0 nm0Var, Object obj, Throwable th, Object obj2, a20 a20Var) {
        vm1.a(nm0Var, obj, a20Var);
        return j03.a;
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater h0() {
        return i;
    }

    public static final /* synthetic */ AtomicLongFieldUpdater i0() {
        return e;
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater l0() {
        return h;
    }

    public static final /* synthetic */ AtomicLongFieldUpdater m0() {
        return d;
    }

    public static /* synthetic */ void r0(un unVar, long j2, int i2, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
            return;
        }
        if ((i2 & 1) != 0) {
            j2 = 1;
        }
        unVar.q0(j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r8 = (defpackage.ns) r8.h();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long A0(ns nsVar) {
        do {
            int i2 = vn.b;
            while (true) {
                i2--;
                if (-1 >= i2) {
                    break;
                }
                long j2 = (nsVar.c * vn.b) + i2;
                if (j2 < j0()) {
                    return -1L;
                }
                while (true) {
                    Object objB = nsVar.B(i2);
                    if (objB == null || objB == vn.e) {
                        if (nsVar.v(i2, objB, vn.z())) {
                            nsVar.t();
                            break;
                        }
                    } else if (objB == vn.d) {
                        return j2;
                    }
                }
            }
        } while (nsVar != null);
        return -1L;
    }

    public final void B0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if (((int) (j2 >> 60)) != 0) {
                return;
            }
            un unVar = this;
            if (atomicLongFieldUpdater.compareAndSet(unVar, j2, vn.w(1152921504606846975L & j2, 1))) {
                return;
            } else {
                this = unVar;
            }
        }
    }

    public final void C0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            un unVar = this;
            if (atomicLongFieldUpdater.compareAndSet(unVar, j2, vn.w(1152921504606846975L & j2, 3))) {
                return;
            } else {
                this = unVar;
            }
        }
    }

    public final void D0() {
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            int i2 = (int) (j2 >> 60);
            if (i2 == 0) {
                jW = vn.w(1152921504606846975L & j2, 2);
            } else if (i2 != 1) {
                return;
            } else {
                jW = vn.w(1152921504606846975L & j2, 3);
            }
            un unVar = this;
            if (atomicLongFieldUpdater.compareAndSet(unVar, j2, jW)) {
                return;
            } else {
                this = unVar;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0(long j2, ns nsVar) {
        ns nsVar2;
        ns nsVar3;
        while (nsVar.c < j2 && (nsVar3 = (ns) nsVar.e()) != null) {
            nsVar = nsVar3;
        }
        while (true) {
            if (!nsVar.k() || (nsVar2 = (ns) nsVar.e()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
                while (true) {
                    v72 v72Var = (v72) atomicReferenceFieldUpdater.get(this);
                    if (v72Var.c >= nsVar.c) {
                        return;
                    }
                    if (!nsVar.u()) {
                        break;
                    }
                    if (i0.a(atomicReferenceFieldUpdater, this, v72Var, nsVar)) {
                        if (v72Var.p()) {
                            v72Var.n();
                            return;
                        }
                        return;
                    } else if (nsVar.p()) {
                        nsVar.n();
                    }
                }
            } else {
                nsVar = nsVar2;
            }
        }
    }

    public final void F0(Throwable th, Object obj, a20 a20Var) {
        nm0 nm0Var = this.b;
        nm0Var.getClass();
        Object objF = ls.f(obj);
        objF.getClass();
        vm1.a(nm0Var, objF, a20Var);
    }

    public final void G0(Throwable th, Object obj, a20 a20Var) {
        nm0 nm0Var = this.b;
        nm0Var.getClass();
        vm1.a(nm0Var, obj, a20Var);
    }

    public final void I0(xp xpVar) {
        l32.a aVar = l32.b;
        xpVar.resumeWith(l32.b(ls.b(ls.b.a(d0()))));
    }

    public final void J0(xp xpVar) {
        l32.a aVar = l32.b;
        xpVar.resumeWith(l32.b(n32.a(g0())));
    }

    public final cn0 K(final nm0 nm0Var, final Object obj) {
        return new cn0() { // from class: sn
            @Override // defpackage.cn0
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return un.e(nm0Var, obj, (Throwable) obj2, obj3, (a20) obj4);
            }
        };
    }

    public final void K0(g82 g82Var) {
        g82Var.g(vn.z());
    }

    public final o61 L(nm0 nm0Var) {
        return new b(this);
    }

    public final Object L0(Object obj, r10 r10Var) {
        d03 d03VarC;
        zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        nm0 nm0Var = this.b;
        if (nm0Var == null || (d03VarC = vm1.c(nm0Var, obj, null, 2, null)) == null) {
            Throwable thK0 = k0();
            l32.a aVar = l32.b;
            zpVar.resumeWith(l32.b(n32.a(thK0)));
        } else {
            xc0.a(d03VarC, k0());
            l32.a aVar2 = l32.b;
            zpVar.resumeWith(l32.b(n32.a(d03VarC)));
        }
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA == xz0.f() ? objA : j03.a;
    }

    public final o61 M(nm0 nm0Var) {
        return new c(this);
    }

    public final void M0(Object obj, xp xpVar) {
        nm0 nm0Var = this.b;
        if (nm0Var != null) {
            vm1.a(nm0Var, obj, xpVar.getContext());
        }
        Throwable thK0 = k0();
        l32.a aVar = l32.b;
        xpVar.resumeWith(l32.b(n32.a(thK0)));
    }

    public final boolean N(long j2) {
        return j2 < b0() || j2 < j0() + ((long) this.a);
    }

    public boolean O(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return R(th, true);
    }

    public final void P(ns nsVar, long j2) {
        Object objB = yy0.b(null, 1, null);
        loop0: while (nsVar != null) {
            for (int i2 = vn.b - 1; -1 < i2; i2--) {
                if ((nsVar.c * vn.b) + i2 < j2) {
                    break loop0;
                }
                while (true) {
                    Object objB2 = nsVar.B(i2);
                    if (objB2 != null && objB2 != vn.e) {
                        if (!(objB2 instanceof q43)) {
                            if (!(objB2 instanceof p43)) {
                                break;
                            }
                            if (nsVar.v(i2, objB2, vn.z())) {
                                objB = yy0.c(objB, objB2);
                                nsVar.C(i2, true);
                                break;
                            }
                        } else {
                            if (nsVar.v(i2, objB2, vn.z())) {
                                objB = yy0.c(objB, ((q43) objB2).a);
                                nsVar.C(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (nsVar.v(i2, objB2, vn.z())) {
                            nsVar.t();
                            break;
                        }
                    }
                }
            }
            nsVar = (ns) nsVar.h();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                Y0((p43) objB);
                return;
            }
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                Y0((p43) arrayList.get(size));
            }
        }
    }

    public final void P0(p43 p43Var, ns nsVar, int i2) {
        O0();
        p43Var.a(nsVar, i2);
    }

    public final ns Q() {
        Object obj = j.get(this);
        ns nsVar = (ns) h.get(this);
        if (nsVar.c > ((ns) obj).c) {
            obj = nsVar;
        }
        ns nsVar2 = (ns) i.get(this);
        if (nsVar2.c > ((ns) obj).c) {
            obj = nsVar2;
        }
        return (ns) hy.b((iy) obj);
    }

    public final void Q0(p43 p43Var, ns nsVar, int i2) {
        p43Var.a(nsVar, i2 + vn.b);
    }

    public boolean R(Throwable th, boolean z) {
        if (z) {
            B0();
        }
        boolean zA = i0.a(k, this, vn.s, th);
        if (z) {
            C0();
        } else {
            D0();
        }
        U();
        H0();
        if (zA) {
            s0();
        }
        return zA;
    }

    public final Object R0(Object obj, Object obj2) throws Throwable {
        if (obj2 != vn.z()) {
            return obj2;
        }
        throw g0();
    }

    public final void S(long j2) {
        X0(T(j2));
    }

    public final ns T(long j2) {
        ns nsVarQ = Q();
        if (y0()) {
            long jA0 = A0(nsVarQ);
            if (jA0 != -1) {
                V(jA0);
            }
        }
        P(nsVarQ, j2);
        return nsVarQ;
    }

    public final void U() {
        w();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object U0(ns nsVar, int i2, long j2, r10 r10Var) throws Throwable {
        g gVar;
        ls lsVarB;
        ns nsVarY;
        if (r10Var instanceof g) {
            gVar = (g) r10Var;
            int i3 = gVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gVar.z = i3 - Integer.MIN_VALUE;
            } else {
                gVar = new g(r10Var);
            }
        }
        g gVar2 = gVar;
        Object objA = gVar2.x;
        Object objF = xz0.f();
        int i4 = gVar2.z;
        o61 o61VarM = null;
        if (i4 == 0) {
            n32.b(objA);
            gVar2.t = this;
            gVar2.u = nsVar;
            gVar2.v = i2;
            gVar2.w = j2;
            gVar2.z = 1;
            zp zpVarB = bq.b(wz0.c(gVar2));
            try {
                zpVarB.getClass();
                y02 y02Var = new y02(zpVarB);
                Object objJ1 = j1(nsVar, i2, j2, y02Var);
                if (objJ1 == vn.m) {
                    P0(y02Var, nsVar, i2);
                } else {
                    if (objJ1 == vn.o) {
                        if (j2 < n0()) {
                            nsVar.b();
                        }
                        ns nsVar2 = (ns) h0().get(this);
                        while (true) {
                            if (v0()) {
                                I0(zpVarB);
                                break;
                            }
                            long andIncrement = i0().getAndIncrement(this);
                            int i5 = vn.b;
                            long j3 = andIncrement / i5;
                            int i6 = (int) (andIncrement % i5);
                            if (nsVar2.c != j3) {
                                nsVarY = Y(j3, nsVar2);
                                if (nsVarY == null) {
                                }
                            } else {
                                nsVarY = nsVar2;
                            }
                            Object objJ12 = j1(nsVarY, i6, andIncrement, y02Var);
                            if (objJ12 == vn.m) {
                                P0(y02Var, nsVarY, i6);
                                break;
                            }
                            if (objJ12 == vn.o) {
                                if (andIncrement < n0()) {
                                    nsVarY.b();
                                }
                                nsVar2 = nsVarY;
                            } else {
                                if (objJ12 == vn.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                nsVarY.b();
                                lsVarB = ls.b(ls.b.c(objJ12));
                                nm0 nm0Var = this.b;
                                if (nm0Var != null) {
                                    o61VarM = M(nm0Var);
                                }
                            }
                        }
                    } else {
                        nsVar.b();
                        lsVarB = ls.b(ls.b.c(objJ1));
                        nm0 nm0Var2 = this.b;
                        if (nm0Var2 != null) {
                            o61VarM = M(nm0Var2);
                        }
                    }
                    zpVarB.s(lsVarB, (cn0) o61VarM);
                }
                objA = zpVarB.A();
                if (objA == xz0.f()) {
                    t40.c(gVar2);
                }
                if (objA == objF) {
                    return objF;
                }
            } catch (Throwable th) {
                zpVarB.O();
                throw th;
            }
        } else {
            if (i4 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA);
        }
        return ((ls) objA).k();
    }

    public final void V(long j2) {
        ns nsVar;
        d03 d03VarC;
        ns nsVar2 = (ns) i.get(this);
        while (true) {
            long j3 = e.get(this);
            if (j2 < Math.max(this.a + j3, this.b0())) {
                return;
            }
            un unVar = this;
            if (e.compareAndSet(unVar, j3, 1 + j3)) {
                int i2 = vn.b;
                long j4 = j3 / i2;
                int i3 = (int) (j3 % i2);
                if (nsVar2.c != j4) {
                    ns nsVarY = unVar.Y(j4, nsVar2);
                    if (nsVarY != null) {
                        nsVar = nsVarY;
                    }
                } else {
                    nsVar = nsVar2;
                }
                Object objJ1 = unVar.j1(nsVar, i3, j3, null);
                if (objJ1 != vn.o) {
                    nsVar.b();
                    nm0 nm0Var = unVar.b;
                    if (nm0Var != null && (d03VarC = vm1.c(nm0Var, objJ1, null, 2, null)) != null) {
                        throw d03VarC;
                    }
                } else if (j3 < unVar.n0()) {
                    nsVar.b();
                }
                this = unVar;
                nsVar2 = nsVar;
            }
            this = unVar;
        }
    }

    public final Object V0(ns nsVar, int i2, long j2, r10 r10Var) {
        ns nsVar2;
        zp zpVarB = bq.b(wz0.c(r10Var));
        try {
            Object objJ1 = j1(nsVar, i2, j2, zpVarB);
            if (objJ1 == vn.m) {
                P0(zpVarB, nsVar, i2);
            } else {
                o61 o61VarL = null;
                o61VarL = null;
                if (objJ1 == vn.o) {
                    if (j2 < n0()) {
                        nsVar.b();
                    }
                    ns nsVar3 = (ns) h0().get(this);
                    while (true) {
                        if (v0()) {
                            J0(zpVarB);
                            break;
                        }
                        long andIncrement = i0().getAndIncrement(this);
                        int i3 = vn.b;
                        long j3 = andIncrement / i3;
                        int i4 = (int) (andIncrement % i3);
                        if (nsVar3.c != j3) {
                            ns nsVarY = Y(j3, nsVar3);
                            if (nsVarY != null) {
                                nsVar2 = nsVarY;
                            }
                        } else {
                            nsVar2 = nsVar3;
                        }
                        objJ1 = j1(nsVar2, i4, andIncrement, zpVarB);
                        ns nsVar4 = nsVar2;
                        if (objJ1 == vn.m) {
                            zp zpVar = zpVarB != null ? zpVarB : null;
                            if (zpVar != null) {
                                P0(zpVar, nsVar4, i4);
                            }
                        } else if (objJ1 == vn.o) {
                            if (andIncrement < n0()) {
                                nsVar4.b();
                            }
                            nsVar3 = nsVar4;
                        } else {
                            if (objJ1 == vn.n) {
                                throw new IllegalStateException("unexpected");
                            }
                            nsVar4.b();
                            nm0 nm0Var = this.b;
                            if (nm0Var != null) {
                                o61VarL = L(nm0Var);
                            }
                        }
                    }
                } else {
                    nsVar.b();
                    nm0 nm0Var2 = this.b;
                    if (nm0Var2 != null) {
                        o61VarL = L(nm0Var2);
                    }
                }
                zpVarB.s(objJ1, (cn0) o61VarL);
            }
            Object objA = zpVarB.A();
            if (objA == xz0.f()) {
                t40.c(r10Var);
            }
            return objA;
        } catch (Throwable th) {
            zpVarB.O();
            throw th;
        }
    }

    public final void W() {
        un unVar;
        if (z0()) {
            return;
        }
        ns nsVar = (ns) j.get(this);
        while (true) {
            long andIncrement = f.getAndIncrement(this);
            int i2 = vn.b;
            long j2 = andIncrement / i2;
            if (this.n0() <= andIncrement) {
                if (nsVar.c < j2 && nsVar.e() != null) {
                    this.E0(j2, nsVar);
                }
                r0(this, 0L, 1, null);
                return;
            }
            if (nsVar.c != j2) {
                unVar = this;
                ns nsVarX = unVar.X(j2, nsVar, andIncrement);
                if (nsVarX == null) {
                    continue;
                    this = unVar;
                } else {
                    nsVar = nsVarX;
                }
            } else {
                unVar = this;
            }
            if (unVar.h1(nsVar, (int) (andIncrement % i2), andIncrement)) {
                r0(unVar, 0L, 1, null);
                return;
            } else {
                r0(unVar, 0L, 1, null);
                this = unVar;
            }
        }
    }

    public final void W0(g82 g82Var, Object obj) {
        ns nsVar;
        ns nsVar2 = (ns) h0().get(this);
        while (!this.v0()) {
            long andIncrement = i0().getAndIncrement(this);
            int i2 = vn.b;
            long j2 = andIncrement / i2;
            int i3 = (int) (andIncrement % i2);
            if (nsVar2.c != j2) {
                ns nsVarY = this.Y(j2, nsVar2);
                if (nsVarY == null) {
                    continue;
                } else {
                    nsVar = nsVarY;
                }
            } else {
                nsVar = nsVar2;
            }
            un unVar = this;
            g82 g82Var2 = g82Var;
            Object objJ1 = unVar.j1(nsVar, i3, andIncrement, g82Var2);
            nsVar2 = nsVar;
            if (objJ1 == vn.m) {
                p43 p43Var = g82Var2 instanceof p43 ? (p43) g82Var2 : null;
                if (p43Var != null) {
                    unVar.P0(p43Var, nsVar2, i3);
                    return;
                }
                return;
            }
            if (objJ1 != vn.o) {
                if (objJ1 == vn.n) {
                    t72.a("unexpected");
                    return;
                } else {
                    nsVar2.b();
                    g82Var2.g(objJ1);
                    return;
                }
            }
            if (andIncrement < unVar.n0()) {
                nsVar2.b();
            }
            this = unVar;
            g82Var = g82Var2;
        }
        this.K0(g82Var);
    }

    public final ns X(long j2, ns nsVar, long j3) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        bn0 bn0Var = (bn0) vn.y();
        loop0: while (true) {
            objC = hy.c(nsVar, j2, bn0Var);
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
        if (w72.c(objC)) {
            U();
            E0(j2, nsVar);
            r0(this, 0L, 1, null);
            return null;
        }
        ns nsVar2 = (ns) w72.b(objC);
        if (nsVar2.c <= j2) {
            return nsVar2;
        }
        long j4 = nsVar2.c;
        int i2 = vn.b;
        if (f.compareAndSet(this, j3 + 1, j4 * i2)) {
            q0((nsVar2.c * i2) - j3);
        } else {
            r0(this, 0L, 1, null);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
    
        r12 = (defpackage.ns) r12.h();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(ns nsVar) {
        nm0 nm0Var = this.b;
        d03 d03VarB = null;
        Object objB = yy0.b(null, 1, null);
        loop0: do {
            int i2 = vn.b - 1;
            while (true) {
                if (-1 >= i2) {
                    break;
                }
                long j2 = (nsVar.c * vn.b) + i2;
                while (true) {
                    Object objB2 = nsVar.B(i2);
                    if (objB2 == vn.i) {
                        break loop0;
                    }
                    if (objB2 != vn.d) {
                        if (objB2 != vn.e && objB2 != null) {
                            if (!(objB2 instanceof p43) && !(objB2 instanceof q43)) {
                                if (objB2 != vn.g && objB2 != vn.f) {
                                    if (objB2 != vn.g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j2 < j0()) {
                                    break loop0;
                                }
                                p43 p43Var = objB2 instanceof q43 ? ((q43) objB2).a : (p43) objB2;
                                if (nsVar.v(i2, objB2, vn.z())) {
                                    if (nm0Var != null) {
                                        d03VarB = vm1.b(nm0Var, nsVar.A(i2), d03VarB);
                                    }
                                    objB = yy0.c(objB, p43Var);
                                    nsVar.w(i2);
                                    nsVar.t();
                                }
                            }
                        } else {
                            if (nsVar.v(i2, objB2, vn.z())) {
                                nsVar.t();
                                break;
                            }
                        }
                    } else {
                        if (j2 < j0()) {
                            break loop0;
                        }
                        if (nsVar.v(i2, objB2, vn.z())) {
                            if (nm0Var != null) {
                                d03VarB = vm1.b(nm0Var, nsVar.A(i2), d03VarB);
                            }
                            nsVar.w(i2);
                            nsVar.t();
                        }
                    }
                }
                i2--;
            }
        } while (nsVar != null);
        if (objB != null) {
            if (objB instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    Z0((p43) arrayList.get(size));
                }
            } else {
                Z0((p43) objB);
            }
        }
        if (d03VarB != null) {
            throw d03VarB;
        }
    }

    public final ns Y(long j2, ns nsVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
        bn0 bn0Var = (bn0) vn.y();
        loop0: while (true) {
            objC = hy.c(nsVar, j2, bn0Var);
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
        if (w72.c(objC)) {
            U();
            if (nsVar.c * vn.b < n0()) {
                nsVar.b();
            }
            return null;
        }
        ns nsVar2 = (ns) w72.b(objC);
        if (!z0() && j2 <= b0() / vn.b) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
            while (true) {
                v72 v72Var2 = (v72) atomicReferenceFieldUpdater2.get(this);
                if (v72Var2.c >= nsVar2.c || !nsVar2.u()) {
                    break;
                }
                if (i0.a(atomicReferenceFieldUpdater2, this, v72Var2, nsVar2)) {
                    if (v72Var2.p()) {
                        v72Var2.n();
                    }
                } else if (nsVar2.p()) {
                    nsVar2.n();
                }
            }
        }
        long j3 = nsVar2.c;
        if (j3 <= j2) {
            return nsVar2;
        }
        int i2 = vn.b;
        n1(j3 * i2);
        if (nsVar2.c * i2 < n0()) {
            nsVar2.b();
        }
        return null;
    }

    public final void Y0(p43 p43Var) {
        a1(p43Var, true);
    }

    public final ns Z(long j2, ns nsVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        bn0 bn0Var = (bn0) vn.y();
        loop0: while (true) {
            objC = hy.c(nsVar, j2, bn0Var);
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
        if (w72.c(objC)) {
            U();
            if (nsVar.c * vn.b < j0()) {
                nsVar.b();
            }
            return null;
        }
        ns nsVar2 = (ns) w72.b(objC);
        long j3 = nsVar2.c;
        if (j3 <= j2) {
            return nsVar2;
        }
        int i2 = vn.b;
        o1(j3 * i2);
        if (nsVar2.c * i2 < j0()) {
            nsVar2.b();
        }
        return null;
    }

    public final void Z0(p43 p43Var) {
        a1(p43Var, false);
    }

    public final void a1(p43 p43Var, boolean z) {
        if (p43Var instanceof xp) {
            r10 r10Var = (r10) p43Var;
            l32.a aVar = l32.b;
            r10Var.resumeWith(l32.b(n32.a(z ? g0() : k0())));
        } else if (p43Var instanceof y02) {
            zp zpVar = ((y02) p43Var).a;
            l32.a aVar2 = l32.b;
            zpVar.resumeWith(l32.b(ls.b(ls.b.a(d0()))));
        } else if (p43Var instanceof a) {
            ((a) p43Var).j();
        } else if (p43Var instanceof g82) {
            ((g82) p43Var).c(this, vn.z());
        } else {
            n21.a("Unexpected waiter: ", p43Var);
        }
    }

    public final long b0() {
        return f.get(this);
    }

    @Override // defpackage.z02
    public final void c(CancellationException cancellationException) {
        O(cancellationException);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c1(ns nsVar, int i2, Object obj, long j2, r10 r10Var) {
        j03 j03Var;
        Object objA;
        zp zpVarB = bq.b(wz0.c(r10Var));
        try {
            int iL1 = l1(nsVar, i2, obj, j2, zpVarB, false);
            if (iL1 == 0) {
                nsVar.b();
                l32.a aVar = l32.b;
                j03Var = j03.a;
            } else {
                if (iL1 != 1) {
                    if (iL1 != 2) {
                        if (iL1 != 4) {
                            if (iL1 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            nsVar.b();
                            ns nsVar2 = (ns) l0().get(this);
                            while (true) {
                                long andIncrement = m0().getAndIncrement(this);
                                long j3 = 1152921504606846975L & andIncrement;
                                boolean zX0 = x0(andIncrement);
                                int i3 = vn.b;
                                long j4 = j3 / i3;
                                int i4 = (int) (j3 % i3);
                                if (nsVar2.c != j4) {
                                    ns nsVarZ = Z(j4, nsVar2);
                                    if (nsVarZ != null) {
                                        nsVar2 = nsVarZ;
                                    } else if (zX0) {
                                        break;
                                    }
                                }
                                int iL12 = l1(nsVar2, i4, obj, j3, zpVarB, zX0);
                                if (iL12 == 0) {
                                    nsVar2.b();
                                    l32.a aVar2 = l32.b;
                                    j03Var = j03.a;
                                    break;
                                }
                                if (iL12 == 1) {
                                    l32.a aVar3 = l32.b;
                                    j03Var = j03.a;
                                    break;
                                }
                                if (iL12 != 2) {
                                    if (iL12 == 3) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    if (iL12 != 4) {
                                        if (iL12 == 5) {
                                            nsVar2.b();
                                        }
                                    } else if (j3 < j0()) {
                                        nsVar2.b();
                                    }
                                } else if (zX0) {
                                    nsVar2.t();
                                } else {
                                    zp zpVar = zpVarB != null ? zpVarB : null;
                                    if (zpVar != null) {
                                        Q0(zpVar, nsVar2, i4);
                                    }
                                }
                            }
                        } else if (j2 < j0()) {
                            nsVar.b();
                        }
                        M0(obj, zpVarB);
                    } else {
                        Q0(zpVarB, nsVar, i2);
                    }
                    objA = zpVarB.A();
                    if (objA == xz0.f()) {
                        t40.c(r10Var);
                    }
                    return objA != xz0.f() ? objA : j03.a;
                }
                l32.a aVar4 = l32.b;
                j03Var = j03.a;
            }
            zpVarB.resumeWith(l32.b(j03Var));
            objA = zpVarB.A();
            if (objA == xz0.f()) {
            }
            if (objA != xz0.f()) {
            }
        } catch (Throwable th) {
            zpVarB.O();
            throw th;
        }
    }

    @Override // defpackage.m82
    public void d(nm0 nm0Var) {
        if (i0.a(l, this, (Object) null, nm0Var)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != vn.q) {
                if (obj == vn.r) {
                    t72.a("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    n21.a("Another handler is already registered: ", obj);
                    return;
                }
            }
        } while (!i0.a(l, this, vn.q, vn.r));
        nm0Var.invoke(d0());
    }

    public final Throwable d0() {
        return (Throwable) k.get(this);
    }

    public final boolean d1(long j2) {
        if (x0(j2)) {
            return false;
        }
        return !N(j2 & 1152921504606846975L);
    }

    public final boolean e1(Object obj, Object obj2) {
        if (obj instanceof g82) {
            return ((g82) obj).c(this, obj2);
        }
        if (obj instanceof y02) {
            zp zpVar = ((y02) obj).a;
            ls lsVarB = ls.b(ls.b.c(obj2));
            nm0 nm0Var = this.b;
            return vn.B(zpVar, lsVarB, (cn0) (nm0Var != null ? M(nm0Var) : null));
        }
        if (obj instanceof a) {
            return ((a) obj).i(obj2);
        }
        if (!(obj instanceof xp)) {
            n21.a("Unexpected receiver type: ", obj);
            return false;
        }
        xp xpVar = (xp) obj;
        nm0 nm0Var2 = this.b;
        return vn.B(xpVar, obj2, (cn0) (nm0Var2 != null ? L(nm0Var2) : null));
    }

    public final boolean f1(Object obj, ns nsVar, int i2) {
        if (obj instanceof xp) {
            return vn.C((xp) obj, j03.a, null, 2, null);
        }
        if (!(obj instanceof g82)) {
            n21.a("Unexpected waiter: ", obj);
            return false;
        }
        px2 px2VarX = ((f82) obj).x(this, j03.a);
        if (px2VarX == px2.b) {
            nsVar.w(i2);
        }
        return px2VarX == px2.a;
    }

    public final Throwable g0() {
        Throwable thD0 = d0();
        return thD0 == null ? new hu("Channel was closed") : thD0;
    }

    public final Object g1(Object obj) {
        ns nsVarZ;
        int i2;
        un unVar;
        Object obj2 = vn.d;
        ns nsVar = (ns) l0().get(this);
        while (true) {
            long andIncrement = m0().getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zX0 = this.x0(andIncrement);
            int i3 = vn.b;
            long j3 = j2 / i3;
            int i4 = (int) (j2 % i3);
            if (nsVar.c != j3) {
                nsVarZ = this.Z(j3, nsVar);
                if (nsVarZ != null) {
                    unVar = this;
                    i2 = i4;
                } else if (zX0) {
                    return ls.b.a(this.k0());
                }
            } else {
                nsVarZ = nsVar;
                i2 = i4;
                unVar = this;
            }
            Object obj3 = obj;
            int iL1 = unVar.l1(nsVarZ, i2, obj3, j2, obj2, zX0);
            un unVar2 = unVar;
            nsVar = nsVarZ;
            if (iL1 == 0) {
                nsVar.b();
                return ls.b.c(j03.a);
            }
            if (iL1 == 1) {
                return ls.b.c(j03.a);
            }
            if (iL1 == 2) {
                if (zX0) {
                    nsVar.t();
                    return ls.b.a(unVar2.k0());
                }
                p43 p43Var = obj2 instanceof p43 ? (p43) obj2 : null;
                if (p43Var != null) {
                    unVar2.Q0(p43Var, nsVar, i2);
                }
                unVar2.V((nsVar.c * i3) + i2);
                return ls.b.c(j03.a);
            }
            if (iL1 == 3) {
                t72.a("unexpected");
                return null;
            }
            if (iL1 == 4) {
                if (j2 < unVar2.j0()) {
                    nsVar.b();
                }
                return ls.b.a(unVar2.k0());
            }
            if (iL1 == 5) {
                nsVar.b();
            }
            this = unVar2;
            obj = obj3;
        }
    }

    @Override // defpackage.z02
    public c82 h() {
        d dVar = d.b;
        dVar.getClass();
        cn0 cn0Var = (cn0) ey2.c(dVar, 3);
        e eVar = e.b;
        eVar.getClass();
        return new d82(this, cn0Var, (cn0) ey2.c(eVar, 3), this.c);
    }

    public final boolean h1(ns nsVar, int i2, long j2) {
        Object objB = nsVar.B(i2);
        if (!(objB instanceof p43) || j2 < e.get(this) || !nsVar.v(i2, objB, vn.g)) {
            return i1(nsVar, i2, j2);
        }
        if (f1(objB, nsVar, i2)) {
            nsVar.F(i2, vn.d);
            return true;
        }
        nsVar.F(i2, vn.j);
        nsVar.C(i2, false);
        return false;
    }

    public final boolean i1(ns nsVar, int i2, long j2) {
        while (true) {
            Object objB = nsVar.B(i2);
            if (objB instanceof p43) {
                if (j2 < e.get(this)) {
                    if (nsVar.v(i2, objB, new q43((p43) objB))) {
                        return true;
                    }
                } else if (nsVar.v(i2, objB, vn.g)) {
                    if (f1(objB, nsVar, i2)) {
                        nsVar.F(i2, vn.d);
                        return true;
                    }
                    nsVar.F(i2, vn.j);
                    nsVar.C(i2, false);
                    return false;
                }
            } else {
                if (objB == vn.j) {
                    return false;
                }
                if (objB == null) {
                    if (nsVar.v(i2, objB, vn.e)) {
                        return true;
                    }
                } else {
                    if (objB == vn.d || objB == vn.h || objB == vn.i || objB == vn.k || objB == vn.z()) {
                        return true;
                    }
                    if (objB != vn.f) {
                        n21.a("Unexpected cell state: ", objB);
                        return false;
                    }
                }
            }
        }
    }

    @Override // defpackage.z02
    public is iterator() {
        return new a();
    }

    @Override // defpackage.z02
    public Object j(r10 r10Var) {
        return T0(this, r10Var);
    }

    public final long j0() {
        return e.get(this);
    }

    public final Object j1(ns nsVar, int i2, long j2, Object obj) {
        Object objB = nsVar.B(i2);
        if (objB == null) {
            if (j2 >= (d.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return vn.n;
                }
                if (nsVar.v(i2, objB, obj)) {
                    W();
                    return vn.m;
                }
            }
        } else if (objB == vn.d && nsVar.v(i2, objB, vn.i)) {
            W();
            return nsVar.D(i2);
        }
        return k1(nsVar, i2, j2, obj);
    }

    @Override // defpackage.m82
    public Object k(Object obj, r10 r10Var) {
        return b1(this, obj, r10Var);
    }

    public final Throwable k0() {
        Throwable thD0 = d0();
        return thD0 == null ? new iu("Channel was closed") : thD0;
    }

    public final Object k1(ns nsVar, int i2, long j2, Object obj) {
        while (true) {
            Object objB = nsVar.B(i2);
            if (objB == null || objB == vn.e) {
                if (j2 < (d.get(this) & 1152921504606846975L)) {
                    if (nsVar.v(i2, objB, vn.h)) {
                        W();
                        return vn.o;
                    }
                } else {
                    if (obj == null) {
                        return vn.n;
                    }
                    if (nsVar.v(i2, objB, obj)) {
                        W();
                        return vn.m;
                    }
                }
            } else {
                if (objB != vn.d) {
                    if (objB != vn.j && objB != vn.h) {
                        if (objB == vn.z()) {
                            W();
                            return vn.o;
                        }
                        if (objB != vn.g && nsVar.v(i2, objB, vn.f)) {
                            boolean z = objB instanceof q43;
                            if (z) {
                                objB = ((q43) objB).a;
                            }
                            if (f1(objB, nsVar, i2)) {
                                nsVar.F(i2, vn.i);
                                W();
                                return nsVar.D(i2);
                            }
                            nsVar.F(i2, vn.j);
                            nsVar.C(i2, false);
                            if (z) {
                                W();
                            }
                            return vn.o;
                        }
                    }
                    return vn.o;
                }
                if (nsVar.v(i2, objB, vn.i)) {
                    W();
                    return nsVar.D(i2);
                }
            }
        }
    }

    public final int l1(ns nsVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        nsVar.G(i2, obj);
        if (z) {
            return m1(nsVar, i2, obj, j2, obj2, z);
        }
        Object objB = nsVar.B(i2);
        if (objB == null) {
            if (N(j2)) {
                if (nsVar.v(i2, null, vn.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (nsVar.v(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objB instanceof p43) {
            nsVar.w(i2);
            if (e1(objB, obj)) {
                nsVar.F(i2, vn.i);
                N0();
                return 0;
            }
            if (nsVar.x(i2, vn.k) == vn.k) {
                return 5;
            }
            nsVar.C(i2, true);
            return 5;
        }
        return m1(nsVar, i2, obj, j2, obj2, z);
    }

    @Override // defpackage.z02
    public Object m() {
        ns nsVarY;
        long j2 = e.get(this);
        long j3 = d.get(this);
        if (w0(j3)) {
            return ls.b.a(d0());
        }
        if (j2 >= (j3 & 1152921504606846975L)) {
            return ls.b.b();
        }
        Object obj = vn.k;
        ns nsVar = (ns) h0().get(this);
        while (!this.v0()) {
            long andIncrement = i0().getAndIncrement(this);
            int i2 = vn.b;
            long j4 = andIncrement / i2;
            int i3 = (int) (andIncrement % i2);
            if (nsVar.c != j4) {
                nsVarY = this.Y(j4, nsVar);
                if (nsVarY == null) {
                    continue;
                }
            } else {
                nsVarY = nsVar;
            }
            un unVar = this;
            Object objJ1 = unVar.j1(nsVarY, i3, andIncrement, obj);
            nsVar = nsVarY;
            if (objJ1 == vn.m) {
                p43 p43Var = obj instanceof p43 ? (p43) obj : null;
                if (p43Var != null) {
                    unVar.P0(p43Var, nsVar, i3);
                }
                unVar.p1(andIncrement);
                nsVar.t();
                return ls.b.b();
            }
            if (objJ1 != vn.o) {
                if (objJ1 != vn.n) {
                    nsVar.b();
                    return ls.b.c(objJ1);
                }
                t72.a("unexpected");
                return null;
            }
            if (andIncrement < unVar.n0()) {
                nsVar.b();
            }
            this = unVar;
        }
        return ls.b.a(this.d0());
    }

    public final int m1(ns nsVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        while (true) {
            Object objB = nsVar.B(i2);
            if (objB == null) {
                if (!N(j2) || z) {
                    if (z) {
                        if (nsVar.v(i2, null, vn.j)) {
                            nsVar.C(i2, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (nsVar.v(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (nsVar.v(i2, null, vn.d)) {
                    return 1;
                }
            } else {
                if (objB != vn.e) {
                    if (objB == vn.k) {
                        nsVar.w(i2);
                        return 5;
                    }
                    if (objB == vn.h) {
                        nsVar.w(i2);
                        return 5;
                    }
                    if (objB == vn.z()) {
                        nsVar.w(i2);
                        U();
                        return 4;
                    }
                    nsVar.w(i2);
                    if (objB instanceof q43) {
                        objB = ((q43) objB).a;
                    }
                    if (e1(objB, obj)) {
                        nsVar.F(i2, vn.i);
                        N0();
                        return 0;
                    }
                    if (nsVar.x(i2, vn.k) != vn.k) {
                        nsVar.C(i2, true);
                    }
                    return 5;
                }
                if (nsVar.v(i2, objB, vn.d)) {
                    return 1;
                }
            }
        }
    }

    public final long n0() {
        return d.get(this) & 1152921504606846975L;
    }

    public final void n1(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        while (true) {
            long j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= j2) {
                return;
            }
            un unVar = this;
            long j4 = j2;
            if (e.compareAndSet(unVar, j3, j4)) {
                return;
            }
            this = unVar;
            j2 = j4;
        }
    }

    @Override // defpackage.z02
    public Object o(r10 r10Var) {
        return S0(this, r10Var);
    }

    public final void o1(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j3 = atomicLongFieldUpdater.get(this);
            long j4 = 1152921504606846975L & j3;
            if (j4 >= j2) {
                return;
            }
            un unVar = this;
            if (d.compareAndSet(unVar, j3, vn.w(j4, (int) (j3 >> 60)))) {
                return;
            } else {
                this = unVar;
            }
        }
    }

    public final boolean p0() {
        while (true) {
            ns nsVarY = (ns) i.get(this);
            long jJ0 = j0();
            if (n0() <= jJ0) {
                return false;
            }
            int i2 = vn.b;
            long j2 = jJ0 / i2;
            if (nsVarY.c == j2 || (nsVarY = Y(j2, nsVarY)) != null) {
                nsVarY.b();
                if (t0(nsVarY, (int) (jJ0 % i2), jJ0)) {
                    return true;
                }
                e.compareAndSet(this, jJ0, 1 + jJ0);
            } else if (((ns) i.get(this)).c < j2) {
                return false;
            }
        }
    }

    public final void p1(long j2) {
        un unVar = this;
        if (unVar.z0()) {
            return;
        }
        while (unVar.b0() <= j2) {
            unVar = this;
        }
        int i2 = vn.c;
        for (int i3 = 0; i3 < i2; i3++) {
            long jB0 = unVar.b0();
            if (jB0 == (4611686018427387903L & g.get(unVar)) && jB0 == unVar.b0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        while (true) {
            long j3 = atomicLongFieldUpdater.get(unVar);
            if (atomicLongFieldUpdater.compareAndSet(unVar, j3, vn.v(j3 & 4611686018427387903L, true))) {
                break;
            } else {
                unVar = this;
            }
        }
        while (true) {
            long jB02 = unVar.b0();
            long j4 = g.get(unVar);
            long j5 = j4 & 4611686018427387903L;
            boolean z = (4611686018427387904L & j4) != 0;
            if (jB02 == j5 && jB02 == unVar.b0()) {
                break;
            }
            if (z) {
                unVar = this;
            } else {
                unVar = this;
                g.compareAndSet(unVar, j4, vn.v(j5, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = g;
        while (true) {
            long j6 = atomicLongFieldUpdater2.get(unVar);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(unVar, j6, vn.v(j6 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            unVar = this;
        }
    }

    public final void q0(long j2) {
        if ((g.addAndGet(this, j2) & 4611686018427387904L) != 0) {
            while ((g.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    @Override // defpackage.m82
    public boolean r(Throwable th) {
        return R(th, false);
    }

    public final void s0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!i0.a(atomicReferenceFieldUpdater, this, obj, obj == null ? vn.q : vn.r));
        if (obj == null) {
            return;
        }
        ((nm0) obj).invoke(d0());
    }

    public final boolean t0(ns nsVar, int i2, long j2) {
        Object objB;
        do {
            objB = nsVar.B(i2);
            if (objB != null && objB != vn.e) {
                if (objB == vn.d) {
                    return true;
                }
                if (objB == vn.j || objB == vn.z() || objB == vn.i || objB == vn.h) {
                    return false;
                }
                if (objB == vn.g) {
                    return true;
                }
                return objB != vn.f && j2 == j0();
            }
        } while (!nsVar.v(i2, objB, vn.h));
        W();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x01c5, code lost:
    
        r3 = (defpackage.ns) r3.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01cc, code lost:
    
        if (r3 != null) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (d.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i3 = 0;
        List listO = tv.o(i.get(this), h.get(this), j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((ns) obj) != vn.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            nl3.a();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((ns) next).c;
            do {
                Object next2 = it.next();
                long j3 = ((ns) next2).c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        ns nsVar = (ns) next;
        long jJ0 = j0();
        long jN0 = n0();
        loop2: while (true) {
            int i4 = vn.b;
            int i5 = i3;
            while (true) {
                if (i5 >= i4) {
                    break;
                }
                long j4 = (nsVar.c * vn.b) + i5;
                if (j4 >= jN0 && j4 >= jJ0) {
                    break loop2;
                }
                Object objB = nsVar.B(i5);
                Object objA = nsVar.A(i5);
                if (objB instanceof xp) {
                    string = (j4 >= jJ0 || j4 < jN0) ? (j4 >= jN0 || j4 < jJ0) ? "cont" : "send" : "receive";
                } else if (objB instanceof g82) {
                    string = (j4 >= jJ0 || j4 < jN0) ? (j4 >= jN0 || j4 < jJ0) ? "select" : "onSend" : "onReceive";
                } else if (objB instanceof y02) {
                    string = "receiveCatching";
                } else if (objB instanceof q43) {
                    string = "EB(" + objB + ')';
                } else if (vz0.a(objB, vn.f) || vz0.a(objB, vn.g)) {
                    string = "resuming_sender";
                } else if (objB == null || vz0.a(objB, vn.e) || vz0.a(objB, vn.i) || vz0.a(objB, vn.h) || vz0.a(objB, vn.k) || vz0.a(objB, vn.j) || vz0.a(objB, vn.z())) {
                    i5++;
                } else {
                    string = objB.toString();
                }
                if (objA != null) {
                    sb.append("(" + string + ',' + objA + "),");
                } else {
                    sb.append(string + ',');
                }
                i5++;
            }
            i3 = 0;
        }
        if (hs2.d1(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // defpackage.m82
    public Object u(Object obj) {
        Object obj2;
        int i2;
        ns nsVar;
        un unVar;
        if (d1(d.get(this))) {
            return ls.b.b();
        }
        Object obj3 = vn.j;
        ns nsVar2 = (ns) l0().get(this);
        while (true) {
            long andIncrement = m0().getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zX0 = this.x0(andIncrement);
            int i3 = vn.b;
            long j3 = j2 / i3;
            int i4 = (int) (j2 % i3);
            if (nsVar2.c != j3) {
                ns nsVarZ = this.Z(j3, nsVar2);
                if (nsVarZ != null) {
                    i2 = i4;
                    nsVar = nsVarZ;
                    unVar = this;
                    obj2 = obj;
                } else if (zX0) {
                    return ls.b.a(this.k0());
                }
            } else {
                obj2 = obj;
                i2 = i4;
                nsVar = nsVar2;
                unVar = this;
            }
            int iL1 = unVar.l1(nsVar, i2, obj2, j2, obj3, zX0);
            un unVar2 = unVar;
            nsVar2 = nsVar;
            if (iL1 == 0) {
                nsVar2.b();
                return ls.b.c(j03.a);
            }
            if (iL1 == 1) {
                return ls.b.c(j03.a);
            }
            if (iL1 == 2) {
                if (zX0) {
                    nsVar2.t();
                    return ls.b.a(unVar2.k0());
                }
                p43 p43Var = obj3 instanceof p43 ? (p43) obj3 : null;
                if (p43Var != null) {
                    unVar2.Q0(p43Var, nsVar2, i2);
                }
                nsVar2.t();
                return ls.b.b();
            }
            if (iL1 == 3) {
                t72.a("unexpected");
                return null;
            }
            if (iL1 == 4) {
                if (j2 < unVar2.j0()) {
                    nsVar2.b();
                }
                return ls.b.a(unVar2.k0());
            }
            if (iL1 == 5) {
                nsVar2.b();
            }
            this = unVar2;
            obj = obj2;
        }
    }

    public final boolean u0(long j2, boolean z) {
        int i2 = (int) (j2 >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        if (i2 == 2) {
            T(j2 & 1152921504606846975L);
            return (z && p0()) ? false : true;
        }
        if (i2 == 3) {
            S(j2 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i2).toString());
    }

    public boolean v0() {
        return w0(d.get(this));
    }

    @Override // defpackage.m82
    public boolean w() {
        return x0(d.get(this));
    }

    public final boolean w0(long j2) {
        return u0(j2, true);
    }

    public final boolean x0(long j2) {
        return u0(j2, false);
    }

    public boolean y0() {
        return false;
    }

    public final boolean z0() {
        long jB0 = b0();
        return jB0 == 0 || jB0 == Long.MAX_VALUE;
    }

    public void H0() {
    }

    public void N0() {
    }

    public void O0() {
    }
}
