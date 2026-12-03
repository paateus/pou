package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ks extends cs {
    public final Iterable d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public int t;
        public final /* synthetic */ mh0 u;
        public final /* synthetic */ n82 v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(mh0 mh0Var, n82 n82Var, r10 r10Var) {
            super(2, r10Var);
            this.u = mh0Var;
            this.v = n82Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new a(this.u, this.v, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((a) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.t;
            if (i == 0) {
                n32.b(obj);
                mh0 mh0Var = this.u;
                n82 n82Var = this.v;
                this.t = 1;
                if (mh0Var.collect(n82Var, this) == objF) {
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

    public /* synthetic */ ks(Iterable iterable, a20 a20Var, int i, qn qnVar, int i2, d50 d50Var) {
        this(iterable, (i2 & 2) != 0 ? sb0.a : a20Var, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? qn.a : qnVar);
    }

    @Override // defpackage.cs
    public Object h(tx1 tx1Var, r10 r10Var) {
        n82 n82Var = new n82(tx1Var);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            bo.d(tx1Var, null, null, new a((mh0) it.next(), n82Var, null), 3, null);
        }
        return j03.a;
    }

    @Override // defpackage.cs
    public cs i(a20 a20Var, int i, qn qnVar) {
        return new ks(this.d, a20Var, i, qnVar);
    }

    @Override // defpackage.cs
    public z02 m(o20 o20Var) {
        return rx1.c(o20Var, this.a, this.b, k());
    }

    public ks(Iterable iterable, a20 a20Var, int i, qn qnVar) {
        super(a20Var, i, qnVar);
        this.d = iterable;
    }
}
