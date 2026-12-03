package defpackage;

import defpackage.t10;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class fs extends cs {
    public final mh0 d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;

        public a(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            a aVar = fs.this.new a(r10Var);
            aVar.u = obj;
            return aVar;
        }

        @Override // defpackage.bn0
        public final Object invoke(nh0 nh0Var, r10 r10Var) {
            return ((a) create(nh0Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.t;
            if (i == 0) {
                n32.b(obj);
                nh0 nh0Var = (nh0) this.u;
                fs fsVar = fs.this;
                this.t = 1;
                if (fsVar.q(nh0Var, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return j03.a;
        }
    }

    public fs(mh0 mh0Var, a20 a20Var, int i, qn qnVar) {
        super(a20Var, i, qnVar);
        this.d = mh0Var;
    }

    public static /* synthetic */ Object n(fs fsVar, nh0 nh0Var, r10 r10Var) {
        if (fsVar.b == -3) {
            a20 context = r10Var.getContext();
            a20 a20VarG = e20.g(context, fsVar.a);
            if (vz0.a(a20VarG, context)) {
                Object objQ = fsVar.q(nh0Var, r10Var);
                return objQ == xz0.f() ? objQ : j03.a;
            }
            t10.b bVar = t10.Qo;
            if (vz0.a(a20VarG.get(bVar), context.get(bVar))) {
                Object objP = fsVar.p(nh0Var, a20VarG, r10Var);
                return objP == xz0.f() ? objP : j03.a;
            }
        }
        Object objCollect = super.collect(nh0Var, r10Var);
        return objCollect == xz0.f() ? objCollect : j03.a;
    }

    public static /* synthetic */ Object o(fs fsVar, tx1 tx1Var, r10 r10Var) {
        Object objQ = fsVar.q(new n82(tx1Var), r10Var);
        return objQ == xz0.f() ? objQ : j03.a;
    }

    @Override // defpackage.cs, defpackage.mh0
    public Object collect(nh0 nh0Var, r10 r10Var) {
        return n(this, nh0Var, r10Var);
    }

    @Override // defpackage.cs
    public Object h(tx1 tx1Var, r10 r10Var) {
        return o(this, tx1Var, r10Var);
    }

    public final Object p(nh0 nh0Var, a20 a20Var, r10 r10Var) {
        return es.c(a20Var, es.d(nh0Var, r10Var.getContext()), null, new a(null), r10Var, 4, null);
    }

    public abstract Object q(nh0 nh0Var, r10 r10Var);

    @Override // defpackage.cs
    public String toString() {
        return this.d + " -> " + super.toString();
    }
}
