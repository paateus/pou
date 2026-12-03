package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class ci0 {
    public static final int a = cu2.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements cn0 {
        public int t;
        public /* synthetic */ Object u;
        public /* synthetic */ Object v;
        public final /* synthetic */ bn0 w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(bn0 bn0Var, r10 r10Var) {
            super(3, r10Var);
            this.w = bn0Var;
        }

        @Override // defpackage.cn0
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Object invoke(nh0 nh0Var, Object obj, r10 r10Var) {
            a aVar = new a(this.w, r10Var);
            aVar.u = nh0Var;
            aVar.v = obj;
            return aVar.invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L15;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            nh0 nh0Var;
            Object objF = xz0.f();
            int i = this.t;
            if (i == 0) {
                n32.b(obj);
                nh0Var = (nh0) this.u;
                Object obj2 = this.v;
                bn0 bn0Var = this.w;
                this.u = nh0Var;
                this.t = 1;
                obj = bn0Var.invoke(obj2, this);
                if (obj != objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nh0Var = (nh0) this.u;
            n32.b(obj);
            this.u = null;
            this.t = 2;
        }
    }

    public static final mh0 a(mh0 mh0Var, bn0 bn0Var) {
        return rh0.K(mh0Var, new a(bn0Var, null));
    }

    public static final mh0 b(Iterable iterable) {
        return new ks(iterable, null, 0, null, 14, null);
    }

    public static final mh0 c(mh0... mh0VarArr) {
        return rh0.z(oj.A(mh0VarArr));
    }

    public static final mh0 d(mh0 mh0Var, cn0 cn0Var) {
        return new hs(cn0Var, mh0Var, null, 0, null, 28, null);
    }
}
