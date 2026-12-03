package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class e03 implements nh0 {
    public final a20 a;
    public final Object b;
    public final bn0 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;
        public final /* synthetic */ nh0 v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nh0 nh0Var, r10 r10Var) {
            super(2, r10Var);
            this.v = nh0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            a aVar = new a(this.v, r10Var);
            aVar.u = obj;
            return aVar;
        }

        @Override // defpackage.bn0
        public final Object invoke(Object obj, r10 r10Var) {
            return ((a) create(obj, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.t;
            if (i == 0) {
                n32.b(obj);
                Object obj2 = this.u;
                nh0 nh0Var = this.v;
                this.t = 1;
                if (nh0Var.emit(obj2, this) == objF) {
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

    public e03(nh0 nh0Var, a20 a20Var) {
        this.a = a20Var;
        this.b = lv2.e(a20Var);
        this.c = new a(nh0Var, null);
    }

    @Override // defpackage.nh0
    public Object emit(Object obj, r10 r10Var) {
        Object objB = es.b(this.a, obj, this.b, this.c, r10Var);
        return objB == xz0.f() ? objB : j03.a;
    }
}
