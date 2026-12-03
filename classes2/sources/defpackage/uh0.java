package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class uh0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public int t;
        public final /* synthetic */ mh0 u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(mh0 mh0Var, r10 r10Var) {
            super(2, r10Var);
            this.u = mh0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new a(this.u, r10Var);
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
                this.t = 1;
                if (rh0.i(mh0Var, this) == objF) {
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

    public static final Object a(mh0 mh0Var, r10 r10Var) {
        Object objCollect = mh0Var.collect(tk1.a, r10Var);
        return objCollect == xz0.f() ? objCollect : j03.a;
    }

    public static final Object b(mh0 mh0Var, bn0 bn0Var, r10 r10Var) {
        Object objI = rh0.i(vh0.b(rh0.y(mh0Var, bn0Var), 0, null, 2, null), r10Var);
        return objI == xz0.f() ? objI : j03.a;
    }

    public static final Object c(nh0 nh0Var, mh0 mh0Var, r10 r10Var) {
        rh0.p(nh0Var);
        Object objCollect = mh0Var.collect(nh0Var, r10Var);
        return objCollect == xz0.f() ? objCollect : j03.a;
    }

    public static final b21 d(mh0 mh0Var, o20 o20Var) {
        return bo.d(o20Var, null, null, new a(mh0Var, null), 3, null);
    }
}
