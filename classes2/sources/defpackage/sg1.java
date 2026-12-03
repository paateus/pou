package defpackage;

import defpackage.sg1;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class sg1 extends j82 implements ng1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(sg1.class, Object.class, "owner$volatile");
    public final cn0 h;
    private volatile /* synthetic */ Object owner$volatile;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class a implements xp, p43 {
        public final zp a;
        public final Object b;

        public a(zp zpVar, Object obj) {
            this.a = zpVar;
            this.b = obj;
        }

        public static j03 c(sg1 sg1Var, a aVar, Throwable th, j03 j03Var, a20 a20Var) {
            sg1.v().set(sg1Var, aVar.b);
            sg1Var.b(aVar.b);
            return j03.a;
        }

        public static j03 d(sg1 sg1Var, a aVar, Throwable th) {
            sg1Var.b(aVar.b);
            return j03.a;
        }

        @Override // defpackage.p43
        public void a(v72 v72Var, int i) {
            this.a.a(v72Var, i);
        }

        @Override // defpackage.xp
        public boolean b() {
            return this.a.b();
        }

        @Override // defpackage.xp
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void s(j03 j03Var, cn0 cn0Var) {
            sg1.v().set(sg1.this, this.b);
            zp zpVar = this.a;
            final sg1 sg1Var = sg1.this;
            zpVar.Q(j03Var, new nm0() { // from class: rg1
                @Override // defpackage.nm0
                public final Object invoke(Object obj) {
                    return sg1.a.d(sg1Var, this, (Throwable) obj);
                }
            });
        }

        @Override // defpackage.xp
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void n(h20 h20Var, j03 j03Var) {
            this.a.n(h20Var, j03Var);
        }

        @Override // defpackage.xp
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Object q(j03 j03Var, Object obj, cn0 cn0Var) {
            zp zpVar = this.a;
            final sg1 sg1Var = sg1.this;
            Object objQ = zpVar.q(j03Var, obj, new cn0() { // from class: qg1
                @Override // defpackage.cn0
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return sg1.a.c(sg1Var, this, (Throwable) obj2, (j03) obj3, (a20) obj4);
                }
            });
            if (objQ != null) {
                sg1.v().set(sg1.this, this.b);
            }
            return objQ;
        }

        @Override // defpackage.r10
        public a20 getContext() {
            return this.a.getContext();
        }

        @Override // defpackage.xp
        public void i(nm0 nm0Var) {
            this.a.i(nm0Var);
        }

        @Override // defpackage.xp
        public boolean isActive() {
            return this.a.isActive();
        }

        @Override // defpackage.xp
        public Object p(Throwable th) {
            return this.a.p(th);
        }

        @Override // defpackage.r10
        public void resumeWith(Object obj) {
            this.a.resumeWith(obj);
        }

        @Override // defpackage.xp
        public boolean v(Throwable th) {
            return this.a.v(th);
        }

        @Override // defpackage.xp
        public void x(Object obj) {
            this.a.x(obj);
        }
    }

    public sg1(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : tg1.a;
        this.h = new cn0() { // from class: og1
            @Override // defpackage.cn0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return sg1.t(this.a, (g82) obj, obj2, obj3);
            }
        };
    }

    public static j03 s(sg1 sg1Var, Object obj, Throwable th, Object obj2, a20 a20Var) {
        sg1Var.b(obj);
        return j03.a;
    }

    public static cn0 t(final sg1 sg1Var, g82 g82Var, final Object obj, Object obj2) {
        return new cn0() { // from class: pg1
            @Override // defpackage.cn0
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return sg1.s(this.a, obj, (Throwable) obj3, obj4, (a20) obj5);
            }
        };
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater v() {
        return i;
    }

    public static /* synthetic */ Object y(sg1 sg1Var, Object obj, r10 r10Var) {
        if (sg1Var.a(obj)) {
            return j03.a;
        }
        Object objZ = sg1Var.z(obj, r10Var);
        return objZ == xz0.f() ? objZ : j03.a;
    }

    public final int A(Object obj) {
        while (!p()) {
            if (obj == null) {
                return 1;
            }
            int iW = w(obj);
            if (iW == 1) {
                return 2;
            }
            if (iW == 2) {
                return 1;
            }
        }
        i.set(this, obj);
        return 0;
    }

    public boolean a(Object obj) {
        int iA = A(obj);
        if (iA == 0) {
            return true;
        }
        if (iA == 1) {
            return false;
        }
        if (iA != 2) {
            t72.a("unexpected");
            return false;
        }
        n21.a("This mutex is already locked by the specified owner: ", obj);
        return false;
    }

    public void b(Object obj) {
        while (x()) {
            Object obj2 = i.get(this);
            if (obj2 != tg1.a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (i0.a(i, this, obj2, tg1.a)) {
                    o();
                    return;
                }
            }
        }
        t72.a("This mutex is not locked");
    }

    public Object c(Object obj, r10 r10Var) {
        return y(this, obj, r10Var);
    }

    public String toString() {
        return "Mutex@" + u40.b(this) + "[isLocked=" + x() + ",owner=" + i.get(this) + ']';
    }

    public final int w(Object obj) {
        while (x()) {
            Object obj2 = i.get(this);
            if (obj2 != tg1.a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    public boolean x() {
        return i() == 0;
    }

    public final Object z(Object obj, r10 r10Var) {
        zp zpVarB = bq.b(wz0.c(r10Var));
        try {
            e(new a(zpVarB, obj));
            Object objA = zpVarB.A();
            if (objA == xz0.f()) {
                t40.c(r10Var);
            }
            return objA == xz0.f() ? objA : j03.a;
        } catch (Throwable th) {
            zpVarB.O();
            throw th;
        }
    }
}
