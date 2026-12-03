package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class f82 implements up, z72, g82, p43 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(f82.class, Object.class, "state$volatile");
    public final a20 a;
    public Object c;
    private volatile /* synthetic */ Object state$volatile = h82.b;
    public List b = new ArrayList(2);
    public int d = -1;
    public Object e = h82.e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class a {
        public final Object a;
        public final cn0 b;
        public final cn0 c;
        public final Object d;
        public final Object e;
        public final cn0 f;
        public Object g;
        public int h = -1;

        public a(Object obj, cn0 cn0Var, cn0 cn0Var2, Object obj2, Object obj3, cn0 cn0Var3) {
            this.a = obj;
            this.b = cn0Var;
            this.c = cn0Var2;
            this.d = obj2;
            this.e = obj3;
            this.f = cn0Var3;
        }

        public final cn0 a(g82 g82Var, Object obj) {
            cn0 cn0Var = this.f;
            if (cn0Var != null) {
                return (cn0) cn0Var.invoke(g82Var, this.d, obj);
            }
            return null;
        }

        public final void b() {
            Object obj = this.g;
            f82 f82Var = f82.this;
            if (obj instanceof v72) {
                ((v72) obj).s(this.h, null, f82Var.getContext());
                return;
            }
            h70 h70Var = obj instanceof h70 ? (h70) obj : null;
            if (h70Var != null) {
                h70Var.e();
            }
        }

        public final Object c(Object obj, r10 r10Var) {
            Object obj2 = this.e;
            if (this.d == h82.i()) {
                obj2.getClass();
                return ((nm0) obj2).invoke(r10Var);
            }
            obj2.getClass();
            return ((bn0) obj2).invoke(obj, r10Var);
        }

        public final Object d(Object obj) {
            return this.c.invoke(this.a, this.d, obj);
        }

        public final boolean e(f82 f82Var) {
            this.b.invoke(this.a, f82Var, this.d);
            return f82Var.e == h82.e;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends s10 {
        public Object t;
        public /* synthetic */ Object u;
        public int w;

        public b(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.u = obj;
            this.w |= Integer.MIN_VALUE;
            return f82.this.q(this);
        }
    }

    public f82(a20 a20Var) {
        this.a = a20Var;
    }

    public static /* synthetic */ Object p(f82 f82Var, r10 r10Var) {
        return f82Var.t() ? f82Var.n(r10Var) : f82Var.q(r10Var);
    }

    public static /* synthetic */ void v(f82 f82Var, a aVar, boolean z, int i, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: register");
            return;
        }
        if ((i & 1) != 0) {
            z = false;
        }
        f82Var.u(aVar, z);
    }

    @Override // defpackage.p43
    public void a(v72 v72Var, int i) {
        this.c = v72Var;
        this.d = i;
    }

    @Override // defpackage.z72
    public void b(a82 a82Var, nm0 nm0Var) {
        v(this, new a(a82Var.b(), a82Var.a(), a82Var.d(), h82.i(), nm0Var, a82Var.c()), false, 1, null);
    }

    @Override // defpackage.g82
    public boolean c(Object obj, Object obj2) {
        return y(obj, obj2) == 0;
    }

    @Override // defpackage.g82
    public void d(h70 h70Var) {
        this.c = h70Var;
    }

    @Override // defpackage.z72
    public void e(c82 c82Var, bn0 bn0Var) {
        v(this, new a(c82Var.b(), c82Var.a(), c82Var.d(), null, bn0Var, c82Var.c()), false, 1, null);
    }

    @Override // defpackage.up
    public void f(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == h82.c) {
                return;
            }
        } while (!i0.a(atomicReferenceFieldUpdater, this, obj, h82.d));
        List list = this.b;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).b();
        }
        this.e = h82.e;
        this.b = null;
    }

    @Override // defpackage.g82
    public void g(Object obj) {
        this.e = obj;
    }

    @Override // defpackage.g82
    public a20 getContext() {
        return this.a;
    }

    public final void l(Object obj) {
        List list = this.b;
        list.getClass();
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((a) it.next()).a == obj) {
                i62.a("Cannot use select clauses on the same object: ", obj);
                return;
            }
        }
    }

    public final void m(a aVar) {
        List<a> list = this.b;
        if (list == null) {
            return;
        }
        for (a aVar2 : list) {
            if (aVar2 != aVar) {
                aVar2.b();
            }
        }
        f.set(this, h82.c);
        this.e = h82.e;
        this.b = null;
    }

    public final Object n(r10 r10Var) {
        Object obj = f.get(this);
        obj.getClass();
        a aVar = (a) obj;
        Object obj2 = this.e;
        m(aVar);
        return aVar.c(aVar.d(obj2), r10Var);
    }

    public Object o(r10 r10Var) {
        return p(this, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(r10 r10Var) throws Throwable {
        b bVar;
        if (r10Var instanceof b) {
            bVar = (b) r10Var;
            int i = bVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.w = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(r10Var);
            }
        }
        Object obj = bVar.u;
        Object objF = xz0.f();
        int i2 = bVar.w;
        if (i2 == 0) {
            n32.b(obj);
            bVar.t = this;
            bVar.w = 1;
            if (z(bVar) != objF) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = (f82) bVar.t;
        n32.b(obj);
        bVar.t = null;
        bVar.w = 2;
        Object objN = this.n(bVar);
        return objN == objF ? objF : objN;
    }

    public final a r(Object obj) {
        List list = this.b;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((a) next).a == obj) {
                obj2 = next;
                break;
            }
        }
        a aVar = (a) obj2;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final boolean t() {
        return f.get(this) instanceof a;
    }

    public final void u(a aVar, boolean z) {
        if (f.get(this) instanceof a) {
            return;
        }
        if (!z) {
            l(aVar.a);
        }
        if (!aVar.e(this)) {
            f.set(this, aVar);
            return;
        }
        if (!z) {
            List list = this.b;
            list.getClass();
            list.add(aVar);
        }
        aVar.g = this.c;
        aVar.h = this.d;
        this.c = null;
        this.d = -1;
    }

    public final void w(Object obj) {
        a aVarR = r(obj);
        aVarR.getClass();
        aVarR.g = null;
        aVarR.h = -1;
        u(aVarR, true);
    }

    public final px2 x(Object obj, Object obj2) {
        return h82.a(y(obj, obj2));
    }

    public final int y(Object obj, Object obj2) {
        while (true) {
            Object obj3 = f.get(this);
            if (obj3 instanceof xp) {
                a aVarR = r(obj);
                if (aVarR == null) {
                    continue;
                } else {
                    cn0 cn0VarA = aVarR.a(this, obj2);
                    if (i0.a(f, this, obj3, aVarR)) {
                        this.e = obj2;
                        if (h82.j((xp) obj3, cn0VarA)) {
                            return 0;
                        }
                        this.e = h82.e;
                        return 2;
                    }
                }
            } else {
                if (vz0.a(obj3, h82.c) || (obj3 instanceof a)) {
                    return 3;
                }
                if (vz0.a(obj3, h82.d)) {
                    return 2;
                }
                if (vz0.a(obj3, h82.b)) {
                    if (i0.a(f, this, obj3, sv.e(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        n21.a("Unexpected state: ", obj3);
                        return 0;
                    }
                    if (i0.a(f, this, obj3, bw.j0((Collection) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        r5 = r0.A();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r5 != defpackage.xz0.f()) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        defpackage.t40.c(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r5 != defpackage.xz0.f()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        return defpackage.j03.a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(r10 r10Var) {
        zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == h82.b) {
                if (i0.a(f, this, obj, zpVar)) {
                    bq.c(zpVar, this);
                    break;
                }
            } else if (obj instanceof List) {
                if (i0.a(f, this, obj, h82.b)) {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        w(it.next());
                    }
                }
            } else {
                if (!(obj instanceof a)) {
                    n21.a("unexpected state: ", obj);
                    return null;
                }
                zpVar.s(j03.a, ((a) obj).a(this, this.e));
            }
        }
    }
}
