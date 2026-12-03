package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class gi0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements mh0 {
        public final /* synthetic */ mh0 a;
        public final /* synthetic */ mh0 b;
        public final /* synthetic */ cn0 c;

        public a(mh0 mh0Var, mh0 mh0Var2, cn0 cn0Var) {
            this.a = mh0Var;
            this.b = mh0Var2;
            this.c = cn0Var;
        }

        @Override // defpackage.mh0
        public Object collect(nh0 nh0Var, r10 r10Var) {
            Object objA = nw.a(nh0Var, new mh0[]{this.a, this.b}, gi0.c(), new b(this.c, null), r10Var);
            return objA == xz0.f() ? objA : j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends lt2 implements cn0 {
        public int t;
        public /* synthetic */ Object u;
        public /* synthetic */ Object v;
        public final /* synthetic */ cn0 w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(cn0 cn0Var, r10 r10Var) {
            super(3, r10Var);
            this.w = cn0Var;
        }

        @Override // defpackage.cn0
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Object invoke(nh0 nh0Var, Object[] objArr, r10 r10Var) {
            b bVar = new b(this.w, r10Var);
            bVar.u = nh0Var;
            bVar.v = objArr;
            return bVar.invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L15;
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
                Object[] objArr = (Object[]) this.v;
                cn0 cn0Var = this.w;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                this.u = nh0Var;
                this.t = 1;
                obj = cn0Var.invoke(obj2, obj3, this);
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

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements lm0 {
        public static final c a = new c();

        @Override // defpackage.lm0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    public static final mh0 b(mh0 mh0Var, mh0 mh0Var2, cn0 cn0Var) {
        return new a(mh0Var, mh0Var2, cn0Var);
    }

    public static final lm0 c() {
        return c.a;
    }
}
