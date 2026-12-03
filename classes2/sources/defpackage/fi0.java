package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class fi0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements mh0 {
        public final /* synthetic */ mh0 a;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: fi0$a$a, reason: collision with other inner class name */
        public static final class C0022a implements nh0 {
            public final /* synthetic */ nh0 a;

            /* renamed from: fi0$a$a$a, reason: collision with other inner class name */
            public static final class C0023a extends s10 {
                public /* synthetic */ Object t;
                public int u;

                public C0023a(r10 r10Var) {
                    super(r10Var);
                }

                @Override // defpackage.ok
                public final Object invokeSuspend(Object obj) {
                    this.t = obj;
                    this.u |= Integer.MIN_VALUE;
                    return C0022a.this.emit(null, this);
                }
            }

            public C0022a(nh0 nh0Var) {
                this.a = nh0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // defpackage.nh0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, r10 r10Var) throws Throwable {
                C0023a c0023a;
                if (r10Var instanceof C0023a) {
                    c0023a = (C0023a) r10Var;
                    int i = c0023a.u;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0023a.u = i - Integer.MIN_VALUE;
                    } else {
                        c0023a = new C0023a(r10Var);
                    }
                }
                Object obj2 = c0023a.t;
                Object objF = xz0.f();
                int i2 = c0023a.u;
                if (i2 == 0) {
                    n32.b(obj2);
                    nh0 nh0Var = this.a;
                    if (obj != null) {
                        c0023a.u = 1;
                        if (nh0Var.emit(obj, c0023a) == objF) {
                            return objF;
                        }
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

        public a(mh0 mh0Var) {
            this.a = mh0Var;
        }

        @Override // defpackage.mh0
        public Object collect(nh0 nh0Var, r10 r10Var) {
            Object objCollect = this.a.collect(new C0022a(nh0Var), r10Var);
            return objCollect == xz0.f() ? objCollect : j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements mh0 {
        public final /* synthetic */ mh0 a;
        public final /* synthetic */ bn0 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a implements nh0 {
            public final /* synthetic */ nh0 a;
            public final /* synthetic */ bn0 b;

            /* renamed from: fi0$b$a$a, reason: collision with other inner class name */
            public static final class C0024a extends s10 {
                public /* synthetic */ Object t;
                public int u;
                public Object w;
                public Object x;

                public C0024a(r10 r10Var) {
                    super(r10Var);
                }

                @Override // defpackage.ok
                public final Object invokeSuspend(Object obj) {
                    this.t = obj;
                    this.u |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(nh0 nh0Var, bn0 bn0Var) {
                this.a = nh0Var;
                this.b = bn0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
            
                if (r6.emit(r7, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // defpackage.nh0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, r10 r10Var) throws Throwable {
                C0024a c0024a;
                nh0 nh0Var;
                if (r10Var instanceof C0024a) {
                    c0024a = (C0024a) r10Var;
                    int i = c0024a.u;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0024a.u = i - Integer.MIN_VALUE;
                    } else {
                        c0024a = new C0024a(r10Var);
                    }
                }
                Object obj2 = c0024a.t;
                Object objF = xz0.f();
                int i2 = c0024a.u;
                if (i2 == 0) {
                    n32.b(obj2);
                    nh0 nh0Var2 = this.a;
                    bn0 bn0Var = this.b;
                    c0024a.w = obj;
                    c0024a.x = nh0Var2;
                    c0024a.u = 1;
                    zy0.a(6);
                    Object objInvoke = bn0Var.invoke(obj, c0024a);
                    zy0.a(7);
                    if (objInvoke != objF) {
                        nh0Var = nh0Var2;
                    }
                    return objF;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        n32.b(obj2);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                nh0Var = (nh0) c0024a.x;
                obj = c0024a.w;
                n32.b(obj2);
                c0024a.w = null;
                c0024a.x = null;
                c0024a.u = 2;
            }
        }

        public b(mh0 mh0Var, bn0 bn0Var) {
            this.a = mh0Var;
            this.b = bn0Var;
        }

        @Override // defpackage.mh0
        public Object collect(nh0 nh0Var, r10 r10Var) {
            Object objCollect = this.a.collect(new a(nh0Var, this.b), r10Var);
            return objCollect == xz0.f() ? objCollect : j03.a;
        }
    }

    public static final mh0 a(mh0 mh0Var) {
        return new a(mh0Var);
    }

    public static final mh0 b(mh0 mh0Var, bn0 bn0Var) {
        return new b(mh0Var, bn0Var);
    }
}
