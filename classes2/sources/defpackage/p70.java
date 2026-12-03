package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class p70 implements mh0 {
    public final mh0 a;
    public final nm0 b;
    public final bn0 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements nh0 {
        public final /* synthetic */ e12 b;
        public final /* synthetic */ nh0 c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: p70$a$a, reason: collision with other inner class name */
        public static final class C0037a extends s10 {
            public /* synthetic */ Object t;
            public int v;

            public C0037a(r10 r10Var) {
                super(r10Var);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) {
                this.t = obj;
                this.v |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(e12 e12Var, nh0 nh0Var) {
            this.b = e12Var;
            this.c = nh0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.nh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, r10 r10Var) throws Throwable {
            C0037a c0037a;
            if (r10Var instanceof C0037a) {
                c0037a = (C0037a) r10Var;
                int i = c0037a.v;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0037a.v = i - Integer.MIN_VALUE;
                } else {
                    c0037a = new C0037a(r10Var);
                }
            }
            Object obj2 = c0037a.t;
            Object objF = xz0.f();
            int i2 = c0037a.v;
            if (i2 == 0) {
                n32.b(obj2);
                Object objInvoke = p70.this.b.invoke(obj);
                Object obj3 = this.b.a;
                if (obj3 != ql1.a && ((Boolean) p70.this.c.invoke(obj3, objInvoke)).booleanValue()) {
                    return j03.a;
                }
                this.b.a = objInvoke;
                nh0 nh0Var = this.c;
                c0037a.v = 1;
                if (nh0Var.emit(obj, c0037a) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj2);
            }
            return j03.a;
        }
    }

    public p70(mh0 mh0Var, nm0 nm0Var, bn0 bn0Var) {
        this.a = mh0Var;
        this.b = nm0Var;
        this.c = bn0Var;
    }

    @Override // defpackage.mh0
    public Object collect(nh0 nh0Var, r10 r10Var) {
        e12 e12Var = new e12();
        e12Var.a = ql1.a;
        Object objCollect = this.a.collect(new a(e12Var, nh0Var), r10Var);
        return objCollect == xz0.f() ? objCollect : j03.a;
    }
}
