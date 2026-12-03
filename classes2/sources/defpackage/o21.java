package defpackage;

import defpackage.a20;
import defpackage.b21;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class o21 implements b21, gt, ro1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(o21.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(o21.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends zp {
        public final o21 i;

        public a(r10 r10Var, o21 o21Var) {
            super(r10Var, 1);
            this.i = o21Var;
        }

        @Override // defpackage.zp
        public String M() {
            return "AwaitContinuation";
        }

        @Override // defpackage.zp
        public Throwable y(b21 b21Var) {
            Throwable thE;
            Object objJ0 = this.i.j0();
            return (!(objJ0 instanceof c) || (thE = ((c) objJ0).e()) == null) ? objJ0 instanceof gx ? ((gx) objJ0).a : b21Var.l() : thE;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends m21 {
        public final o21 e;
        public final c f;
        public final ft g;
        public final Object h;

        public b(o21 o21Var, c cVar, ft ftVar, Object obj) {
            this.e = o21Var;
            this.f = cVar;
            this.g = ftVar;
            this.h = obj;
        }

        @Override // defpackage.m21
        public boolean v() {
            return false;
        }

        @Override // defpackage.m21
        public void w(Throwable th) {
            this.e.T(this.f, this.g, this.h);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements iy0 {
        public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;
        public final pk1 a;

        public c(pk1 pk1Var, boolean z, Throwable th) {
            this.a = pk1Var;
            this._isCompleting$volatile = z ? 1 : 0;
            this._rootCause$volatile = th;
        }

        public final void a(Throwable th) {
            Throwable thE = e();
            if (thE == null) {
                o(th);
                return;
            }
            if (th == thE) {
                return;
            }
            Object objD = d();
            if (objD == null) {
                n(th);
                return;
            }
            if (!(objD instanceof Throwable)) {
                if (objD instanceof ArrayList) {
                    ((ArrayList) objD).add(th);
                    return;
                } else {
                    n21.a("State is ", objD);
                    return;
                }
            }
            if (th == objD) {
                return;
            }
            ArrayList arrayListC = c();
            arrayListC.add(objD);
            arrayListC.add(th);
            n(arrayListC);
        }

        @Override // defpackage.iy0
        public pk1 b() {
            return this.a;
        }

        public final ArrayList c() {
            return new ArrayList(4);
        }

        public final Object d() {
            return d.get(this);
        }

        public final Throwable e() {
            return (Throwable) c.get(this);
        }

        public final boolean i() {
            return e() != null;
        }

        @Override // defpackage.iy0
        public boolean isActive() {
            return e() == null;
        }

        public final boolean j() {
            return b.get(this) == 1;
        }

        public final boolean k() {
            return d() == p21.e;
        }

        public final List l(Throwable th) {
            ArrayList arrayListC;
            Object objD = d();
            if (objD == null) {
                arrayListC = c();
            } else if (objD instanceof Throwable) {
                ArrayList arrayListC2 = c();
                arrayListC2.add(objD);
                arrayListC = arrayListC2;
            } else {
                if (!(objD instanceof ArrayList)) {
                    n21.a("State is ", objD);
                    return null;
                }
                arrayListC = (ArrayList) objD;
            }
            Throwable thE = e();
            if (thE != null) {
                arrayListC.add(0, thE);
            }
            if (th != null && !vz0.a(th, thE)) {
                arrayListC.add(th);
            }
            n(p21.e);
            return arrayListC;
        }

        public final void m(boolean z) {
            b.set(this, z ? 1 : 0);
        }

        public final void n(Object obj) {
            d.set(this, obj);
        }

        public final void o(Throwable th) {
            c.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + i() + ", completing=" + j() + ", rootCause=" + e() + ", exceptions=" + d() + ", list=" + b() + ']';
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class d extends m21 {
        public final g82 e;

        public d(g82 g82Var) {
            this.e = g82Var;
        }

        @Override // defpackage.m21
        public boolean v() {
            return false;
        }

        @Override // defpackage.m21
        public void w(Throwable th) {
            Object objJ0 = o21.this.j0();
            if (!(objJ0 instanceof gx)) {
                objJ0 = p21.h(objJ0);
            }
            this.e.c(o21.this, objJ0);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class e extends nn0 implements cn0 {
        public static final e b = new e();

        public e() {
            super(3, o21.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void f(o21 o21Var, g82 g82Var, Object obj) {
            o21Var.B0(g82Var, obj);
        }

        @Override // defpackage.cn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            f((o21) obj, (g82) obj2, obj3);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class f extends nn0 implements cn0 {
        public static final f b = new f();

        public f() {
            super(3, o21.class, "onAwaitInternalProcessResFunc", "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.cn0
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Object invoke(o21 o21Var, Object obj, Object obj2) {
            return o21Var.A0(obj, obj2);
        }
    }

    public o21(boolean z) {
        this._state$volatile = z ? p21.g : p21.f;
    }

    public static /* synthetic */ CancellationException M0(o21 o21Var, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: toCancellationException");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return o21Var.L0(th, str);
    }

    public final Object A0(Object obj, Object obj2) throws Throwable {
        if (obj2 instanceof gx) {
            throw ((gx) obj2).a;
        }
        return obj2;
    }

    public final void B0(g82 g82Var, Object obj) {
        Object objJ0;
        do {
            objJ0 = j0();
            if (!(objJ0 instanceof iy0)) {
                if (!(objJ0 instanceof gx)) {
                    objJ0 = p21.h(objJ0);
                }
                g82Var.g(objJ0);
                return;
            }
        } while (J0(objJ0) < 0);
        g82Var.d(k21.j(this, false, new d(g82Var), 1, null));
    }

    public final void D(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                xc0.a(th, th2);
            }
        }
    }

    public final Object F(r10 r10Var) throws Throwable {
        Object objJ0;
        do {
            objJ0 = j0();
            if (!(objJ0 instanceof iy0)) {
                if (objJ0 instanceof gx) {
                    throw ((gx) objJ0).a;
                }
                return p21.h(objJ0);
            }
        } while (J0(objJ0) < 0);
        return H(r10Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [gy0] */
    public final void F0(qb0 qb0Var) {
        pk1 pk1Var = new pk1();
        if (!qb0Var.isActive()) {
            pk1Var = new gy0(pk1Var);
        }
        i0.a(a, this, qb0Var, pk1Var);
    }

    public final void G0(m21 m21Var) {
        m21Var.f(new pk1());
        i0.a(a, this, m21Var, m21Var.l());
    }

    public final Object H(r10 r10Var) {
        a aVar = new a(wz0.c(r10Var), this);
        aVar.G();
        bq.a(aVar, k21.j(this, false, new o32(aVar), 1, null));
        Object objA = aVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA;
    }

    public final void H0(m21 m21Var) {
        Object objJ0;
        do {
            objJ0 = j0();
            if (!(objJ0 instanceof m21)) {
                if (!(objJ0 instanceof iy0) || ((iy0) objJ0).b() == null) {
                    return;
                }
                m21Var.r();
                return;
            }
            if (objJ0 != m21Var) {
                return;
            }
        } while (!i0.a(a, this, objJ0, p21.g));
    }

    public final boolean I(Throwable th) {
        return J(th);
    }

    public final void I0(et etVar) {
        b.set(this, etVar);
    }

    public final boolean J(Object obj) throws Throwable {
        Object objT0 = p21.a;
        if (e0() && (objT0 = N(obj)) == p21.b) {
            return true;
        }
        if (objT0 == p21.a) {
            objT0 = t0(obj);
        }
        if (objT0 == p21.a || objT0 == p21.b) {
            return true;
        }
        if (objT0 == p21.d) {
            return false;
        }
        E(objT0);
        return true;
    }

    public final int J0(Object obj) {
        if (obj instanceof qb0) {
            if (((qb0) obj).isActive()) {
                return 0;
            }
            if (!i0.a(a, this, obj, p21.g)) {
                return -1;
            }
            E0();
            return 1;
        }
        if (!(obj instanceof gy0)) {
            return 0;
        }
        if (!i0.a(a, this, obj, ((gy0) obj).b())) {
            return -1;
        }
        E0();
        return 1;
    }

    public void K(Throwable th) throws Throwable {
        J(th);
    }

    public final String K0(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof iy0 ? ((iy0) obj).isActive() ? "Active" : "New" : obj instanceof gx ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.i() ? "Cancelling" : cVar.j() ? "Completing" : "Active";
    }

    public final CancellationException L0(Throwable th, String str) {
        CancellationException c21Var = th instanceof CancellationException ? (CancellationException) th : null;
        if (c21Var == null) {
            if (str == null) {
                str = P();
            }
            c21Var = new c21(str, th, this);
        }
        return c21Var;
    }

    public final Object N(Object obj) {
        Object objQ0;
        do {
            Object objJ0 = j0();
            if (!(objJ0 instanceof iy0) || ((objJ0 instanceof c) && ((c) objJ0).j())) {
                return p21.a;
            }
            objQ0 = Q0(objJ0, new gx(U(obj), false, 2, null));
        } while (objQ0 == p21.c);
        return objQ0;
    }

    public final String N0() {
        return w0() + '{' + K0(j0()) + '}';
    }

    public final boolean O(Throwable th) {
        if (q0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        et etVarI0 = i0();
        return (etVarI0 == null || etVarI0 == sk1.a) ? z : etVarI0.a(th) || z;
    }

    public final boolean O0(iy0 iy0Var, Object obj) throws Throwable {
        if (!i0.a(a, this, iy0Var, p21.g(obj))) {
            return false;
        }
        C0(null);
        D0(obj);
        S(iy0Var, obj);
        return true;
    }

    public String P() {
        return "Job was cancelled";
    }

    public final boolean P0(iy0 iy0Var, Throwable th) throws Throwable {
        pk1 pk1VarF0 = f0(iy0Var);
        if (pk1VarF0 == null) {
            return false;
        }
        if (!i0.a(a, this, iy0Var, new c(pk1VarF0, false, th))) {
            return false;
        }
        y0(pk1VarF0, th);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Throwable] */
    @Override // defpackage.ro1
    public CancellationException Q() {
        CancellationException cancellationExceptionE;
        Object objJ0 = j0();
        if (objJ0 instanceof c) {
            cancellationExceptionE = ((c) objJ0).e();
        } else if (objJ0 instanceof gx) {
            cancellationExceptionE = ((gx) objJ0).a;
        } else {
            if (objJ0 instanceof iy0) {
                n21.a("Cannot be cancelling child in this state: ", objJ0);
                return null;
            }
            cancellationExceptionE = null;
        }
        CancellationException cancellationException = cancellationExceptionE instanceof CancellationException ? cancellationExceptionE : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new c21("Parent job is " + K0(objJ0), cancellationExceptionE, this);
    }

    public final Object Q0(Object obj, Object obj2) {
        return !(obj instanceof iy0) ? p21.a : ((!(obj instanceof qb0) && !(obj instanceof m21)) || (obj instanceof ft) || (obj2 instanceof gx)) ? R0((iy0) obj, obj2) : O0((iy0) obj, obj2) ? obj2 : p21.c;
    }

    public boolean R(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return J(th) && b0();
    }

    public final Object R0(iy0 iy0Var, Object obj) throws Throwable {
        pk1 pk1VarF0 = f0(iy0Var);
        if (pk1VarF0 == null) {
            return p21.c;
        }
        c cVar = iy0Var instanceof c ? (c) iy0Var : null;
        if (cVar == null) {
            cVar = new c(pk1VarF0, false, null);
        }
        e12 e12Var = new e12();
        synchronized (cVar) {
            if (cVar.j()) {
                return p21.a;
            }
            cVar.m(true);
            if (cVar != iy0Var && !i0.a(a, this, iy0Var, cVar)) {
                return p21.c;
            }
            boolean zI = cVar.i();
            gx gxVar = obj instanceof gx ? (gx) obj : null;
            if (gxVar != null) {
                cVar.a(gxVar.a);
            }
            Throwable thE = zI ? null : cVar.e();
            e12Var.a = thE;
            j03 j03Var = j03.a;
            if (thE != null) {
                y0(pk1VarF0, thE);
            }
            ft ftVarX0 = x0(pk1VarF0);
            if (ftVarX0 != null && S0(cVar, ftVarX0, obj)) {
                return p21.b;
            }
            pk1VarF0.g(2);
            ft ftVarX02 = x0(pk1VarF0);
            return (ftVarX02 == null || !S0(cVar, ftVarX02, obj)) ? V(cVar, obj) : p21.b;
        }
    }

    public final void S(iy0 iy0Var, Object obj) throws Throwable {
        et etVarI0 = i0();
        if (etVarI0 != null) {
            etVarI0.e();
            I0(sk1.a);
        }
        gx gxVar = obj instanceof gx ? (gx) obj : null;
        Throwable th = gxVar != null ? gxVar.a : null;
        if (!(iy0Var instanceof m21)) {
            pk1 pk1VarB = iy0Var.b();
            if (pk1VarB != null) {
                z0(pk1VarB, th);
                return;
            }
            return;
        }
        try {
            ((m21) iy0Var).w(th);
        } catch (Throwable th2) {
            n0(new hx("Exception in completion handler " + iy0Var + " for " + this, th2));
        }
    }

    public final boolean S0(c cVar, ft ftVar, Object obj) {
        while (j21.i(ftVar.e, false, new b(this, cVar, ftVar, obj)) == sk1.a) {
            ftVar = x0(ftVar);
            if (ftVar == null) {
                return false;
            }
        }
        return true;
    }

    public final void T(c cVar, ft ftVar, Object obj) {
        ft ftVarX0 = x0(ftVar);
        if (ftVarX0 == null || !S0(cVar, ftVarX0, obj)) {
            cVar.b().g(2);
            ft ftVarX02 = x0(ftVar);
            if (ftVarX02 == null || !S0(cVar, ftVarX02, obj)) {
                E(V(cVar, obj));
            }
        }
    }

    public final Throwable U(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new c21(P(), null, this) : th;
        }
        obj.getClass();
        return ((ro1) obj).Q();
    }

    public final Object V(c cVar, Object obj) throws Throwable {
        boolean zI;
        Throwable thZ;
        gx gxVar = obj instanceof gx ? (gx) obj : null;
        Throwable th = gxVar != null ? gxVar.a : null;
        synchronized (cVar) {
            zI = cVar.i();
            List listL = cVar.l(th);
            thZ = Z(cVar, listL);
            if (thZ != null) {
                D(thZ, listL);
            }
        }
        if (thZ != null && thZ != th) {
            obj = new gx(thZ, false, 2, null);
        }
        if (thZ != null && (O(thZ) || m0(thZ))) {
            obj.getClass();
            ((gx) obj).c();
        }
        if (!zI) {
            C0(thZ);
        }
        D0(obj);
        i0.a(a, this, cVar, p21.g(obj));
        S(cVar, obj);
        return obj;
    }

    @Override // defpackage.b21
    public final et W(gt gtVar) {
        ft ftVar = new ft(gtVar);
        ftVar.x(this);
        while (true) {
            Object objJ0 = j0();
            if (objJ0 instanceof qb0) {
                qb0 qb0Var = (qb0) objJ0;
                if (!qb0Var.isActive()) {
                    F0(qb0Var);
                } else if (i0.a(a, this, objJ0, ftVar)) {
                    return ftVar;
                }
            } else {
                if (!(objJ0 instanceof iy0)) {
                    Object objJ02 = j0();
                    gx gxVar = objJ02 instanceof gx ? (gx) objJ02 : null;
                    ftVar.w(gxVar != null ? gxVar.a : null);
                    return sk1.a;
                }
                pk1 pk1VarB = ((iy0) objJ0).b();
                if (pk1VarB != null) {
                    if (!pk1VarB.c(ftVar, 7)) {
                        boolean zC = pk1VarB.c(ftVar, 3);
                        Object objJ03 = j0();
                        if (objJ03 instanceof c) {
                            thE = ((c) objJ03).e();
                        } else {
                            gx gxVar2 = objJ03 instanceof gx ? (gx) objJ03 : null;
                            if (gxVar2 != null) {
                                thE = gxVar2.a;
                            }
                        }
                        ftVar.w(thE);
                        if (!zC) {
                            return sk1.a;
                        }
                    }
                    return ftVar;
                }
                G0((m21) objJ0);
            }
        }
    }

    public final Object X() throws Throwable {
        Object objJ0 = j0();
        if (objJ0 instanceof iy0) {
            t72.a("This job has not completed yet");
            return null;
        }
        if (objJ0 instanceof gx) {
            throw ((gx) objJ0).a;
        }
        return p21.h(objJ0);
    }

    public final Throwable Y(Object obj) {
        gx gxVar = obj instanceof gx ? (gx) obj : null;
        if (gxVar != null) {
            return gxVar.a;
        }
        return null;
    }

    public final Throwable Z(c cVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.i()) {
                return new c21(P(), null, this);
            }
            return null;
        }
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof dw2) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th3 = (Throwable) next2;
                if (th3 != th2 && (th3 instanceof dw2)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // defpackage.b21
    public final h70 a0(nm0 nm0Var) {
        return p0(true, new a01(nm0Var));
    }

    @Override // defpackage.b21
    public final boolean b() {
        return !(j0() instanceof iy0);
    }

    public boolean b0() {
        return true;
    }

    @Override // defpackage.b21, defpackage.z02
    public void c(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new c21(P(), null, this);
        }
        K(cancellationException);
    }

    public final c82 d0() {
        e eVar = e.b;
        eVar.getClass();
        cn0 cn0Var = (cn0) ey2.c(eVar, 3);
        f fVar = f.b;
        fVar.getClass();
        return new d82(this, cn0Var, (cn0) ey2.c(fVar, 3), null, 8, null);
    }

    public boolean e0() {
        return false;
    }

    @Override // defpackage.b21
    public final h70 f(boolean z, boolean z2, nm0 nm0Var) {
        return p0(z2, z ? new zz0(nm0Var) : new a01(nm0Var));
    }

    public final pk1 f0(iy0 iy0Var) {
        pk1 pk1VarB = iy0Var.b();
        if (pk1VarB != null) {
            return pk1VarB;
        }
        if (iy0Var instanceof qb0) {
            return new pk1();
        }
        if (iy0Var instanceof m21) {
            G0((m21) iy0Var);
            return null;
        }
        n21.a("State should have list: ", iy0Var);
        return null;
    }

    @Override // defpackage.a20
    public Object fold(Object obj, bn0 bn0Var) {
        return b21.a.b(this, obj, bn0Var);
    }

    public b21 g0() {
        et etVarI0 = i0();
        if (etVarI0 != null) {
            return etVarI0.getParent();
        }
        return null;
    }

    @Override // a20.b, defpackage.a20
    public a20.b get(a20.c cVar) {
        return b21.a.c(this, cVar);
    }

    @Override // a20.b
    public final a20.c getKey() {
        return b21.So;
    }

    @Override // defpackage.b21
    public final Object h0(r10 r10Var) {
        if (r0()) {
            Object objS0 = s0(r10Var);
            return objS0 == xz0.f() ? objS0 : j03.a;
        }
        j21.f(r10Var.getContext());
        return j03.a;
    }

    public final et i0() {
        return (et) b.get(this);
    }

    @Override // defpackage.b21
    public boolean isActive() {
        Object objJ0 = j0();
        return (objJ0 instanceof iy0) && ((iy0) objJ0).isActive();
    }

    @Override // defpackage.b21
    public final boolean isCancelled() {
        Object objJ0 = j0();
        if (objJ0 instanceof gx) {
            return true;
        }
        return (objJ0 instanceof c) && ((c) objJ0).i();
    }

    public final Object j0() {
        return a.get(this);
    }

    @Override // defpackage.b21
    public final CancellationException l() {
        Object objJ0 = j0();
        if (!(objJ0 instanceof c)) {
            if (objJ0 instanceof iy0) {
                n21.a("Job is still new or active: ", this);
                return null;
            }
            if (objJ0 instanceof gx) {
                return M0(this, ((gx) objJ0).a, null, 1, null);
            }
            return new c21(u40.a(this) + " has completed normally", null, this);
        }
        Throwable thE = ((c) objJ0).e();
        if (thE != null) {
            CancellationException cancellationExceptionL0 = L0(thE, u40.a(this) + " is cancelling");
            if (cancellationExceptionL0 != null) {
                return cancellationExceptionL0;
            }
        }
        n21.a("Job is still new or active: ", this);
        return null;
    }

    public boolean m0(Throwable th) {
        return false;
    }

    @Override // defpackage.a20
    public a20 minusKey(a20.c cVar) {
        return b21.a.d(this, cVar);
    }

    public final void o0(b21 b21Var) {
        if (b21Var == null) {
            I0(sk1.a);
            return;
        }
        b21Var.start();
        et etVarW = b21Var.W(this);
        I0(etVarW);
        if (b()) {
            etVarW.e();
            I0(sk1.a);
        }
    }

    public final h70 p0(boolean z, m21 m21Var) {
        boolean zC;
        m21Var.x(this);
        while (true) {
            Object objJ0 = j0();
            if (objJ0 instanceof qb0) {
                qb0 qb0Var = (qb0) objJ0;
                if (!qb0Var.isActive()) {
                    F0(qb0Var);
                } else if (i0.a(a, this, objJ0, m21Var)) {
                    return m21Var;
                }
            } else {
                if (!(objJ0 instanceof iy0)) {
                    if (z) {
                        Object objJ02 = j0();
                        gx gxVar = objJ02 instanceof gx ? (gx) objJ02 : null;
                        m21Var.w(gxVar != null ? gxVar.a : null);
                    }
                    return sk1.a;
                }
                iy0 iy0Var = (iy0) objJ0;
                pk1 pk1VarB = iy0Var.b();
                if (pk1VarB == null) {
                    G0((m21) objJ0);
                } else {
                    if (m21Var.v()) {
                        c cVar = iy0Var instanceof c ? (c) iy0Var : null;
                        Throwable thE = cVar != null ? cVar.e() : null;
                        if (thE != null) {
                            if (z) {
                                m21Var.w(thE);
                            }
                            return sk1.a;
                        }
                        zC = pk1VarB.c(m21Var, 5);
                    } else {
                        zC = pk1VarB.c(m21Var, 1);
                    }
                    if (zC) {
                        return m21Var;
                    }
                }
            }
        }
    }

    @Override // defpackage.a20
    public a20 plus(a20 a20Var) {
        return b21.a.e(this, a20Var);
    }

    public boolean q0() {
        return false;
    }

    public final boolean r0() {
        Object objJ0;
        do {
            objJ0 = j0();
            if (!(objJ0 instanceof iy0)) {
                return false;
            }
        } while (J0(objJ0) < 0);
        return true;
    }

    public final Object s0(r10 r10Var) {
        zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        bq.a(zpVar, k21.j(this, false, new p32(zpVar), 1, null));
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.b21
    public final boolean start() {
        int iJ0;
        do {
            iJ0 = J0(j0());
            if (iJ0 == 0) {
                return false;
            }
        } while (iJ0 != 1);
        return true;
    }

    @Override // defpackage.gt
    public final void t(ro1 ro1Var) throws Throwable {
        J(ro1Var);
    }

    public final Object t0(Object obj) throws Throwable {
        Throwable thU = null;
        while (true) {
            Object objJ0 = j0();
            if (objJ0 instanceof c) {
                synchronized (objJ0) {
                    if (((c) objJ0).k()) {
                        return p21.d;
                    }
                    boolean zI = ((c) objJ0).i();
                    if (obj != null || !zI) {
                        if (thU == null) {
                            thU = U(obj);
                        }
                        ((c) objJ0).a(thU);
                    }
                    Throwable thE = zI ? null : ((c) objJ0).e();
                    if (thE != null) {
                        y0(((c) objJ0).b(), thE);
                    }
                    return p21.a;
                }
            }
            if (!(objJ0 instanceof iy0)) {
                return p21.d;
            }
            if (thU == null) {
                thU = U(obj);
            }
            iy0 iy0Var = (iy0) objJ0;
            if (!iy0Var.isActive()) {
                Object objQ0 = Q0(objJ0, new gx(thU, false, 2, null));
                if (objQ0 == p21.a) {
                    n21.a("Cannot happen in ", objJ0);
                    return null;
                }
                if (objQ0 != p21.c) {
                    return objQ0;
                }
            } else if (P0(iy0Var, thU)) {
                return p21.a;
            }
        }
    }

    public String toString() {
        return N0() + '@' + u40.b(this);
    }

    public final boolean u0(Object obj) {
        Object objQ0;
        do {
            objQ0 = Q0(j0(), obj);
            if (objQ0 == p21.a) {
                return false;
            }
            if (objQ0 == p21.b) {
                return true;
            }
        } while (objQ0 == p21.c);
        E(objQ0);
        return true;
    }

    public final Object v0(Object obj) {
        Object objQ0;
        do {
            objQ0 = Q0(j0(), obj);
            if (objQ0 == p21.a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, Y(obj));
            }
        } while (objQ0 == p21.c);
        return objQ0;
    }

    public String w0() {
        return u40.a(this);
    }

    public final ft x0(sa1 sa1Var) {
        while (sa1Var.q()) {
            sa1Var = sa1Var.m();
        }
        while (true) {
            sa1Var = sa1Var.l();
            if (!sa1Var.q()) {
                if (sa1Var instanceof ft) {
                    return (ft) sa1Var;
                }
                if (sa1Var instanceof pk1) {
                    return null;
                }
            }
        }
    }

    public final void y0(pk1 pk1Var, Throwable th) throws Throwable {
        C0(th);
        pk1Var.g(4);
        Object objK = pk1Var.k();
        objK.getClass();
        hx hxVar = null;
        for (sa1 sa1VarL = (sa1) objK; !vz0.a(sa1VarL, pk1Var); sa1VarL = sa1VarL.l()) {
            if ((sa1VarL instanceof m21) && ((m21) sa1VarL).v()) {
                try {
                    ((m21) sa1VarL).w(th);
                } catch (Throwable th2) {
                    if (hxVar != null) {
                        xc0.a(hxVar, th2);
                    } else {
                        hxVar = new hx("Exception in completion handler " + sa1VarL + " for " + this, th2);
                        j03 j03Var = j03.a;
                    }
                }
            }
        }
        if (hxVar != null) {
            n0(hxVar);
        }
        O(th);
    }

    public final void z0(pk1 pk1Var, Throwable th) throws Throwable {
        pk1Var.g(1);
        Object objK = pk1Var.k();
        objK.getClass();
        hx hxVar = null;
        for (sa1 sa1VarL = (sa1) objK; !vz0.a(sa1VarL, pk1Var); sa1VarL = sa1VarL.l()) {
            if (sa1VarL instanceof m21) {
                try {
                    ((m21) sa1VarL).w(th);
                } catch (Throwable th2) {
                    if (hxVar != null) {
                        xc0.a(hxVar, th2);
                    } else {
                        hxVar = new hx("Exception in completion handler " + sa1VarL + " for " + this, th2);
                        j03 j03Var = j03.a;
                    }
                }
            }
        }
        if (hxVar != null) {
            n0(hxVar);
        }
    }

    public void E0() {
    }

    public void C0(Throwable th) {
    }

    public void D0(Object obj) {
    }

    public void E(Object obj) {
    }

    public void n0(Throwable th) throws Throwable {
        throw th;
    }
}
