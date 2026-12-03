package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class hs extends fs {
    public final cn0 e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;
        public final /* synthetic */ nh0 w;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: hs$a$a, reason: collision with other inner class name */
        public static final class C0028a implements nh0 {
            public final /* synthetic */ e12 a;
            public final /* synthetic */ o20 b;
            public final /* synthetic */ hs c;
            public final /* synthetic */ nh0 d;

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: hs$a$a$a, reason: collision with other inner class name */
            public static final class C0029a extends lt2 implements bn0 {
                public int t;
                public final /* synthetic */ hs u;
                public final /* synthetic */ nh0 v;
                public final /* synthetic */ Object w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0029a(hs hsVar, nh0 nh0Var, Object obj, r10 r10Var) {
                    super(2, r10Var);
                    this.u = hsVar;
                    this.v = nh0Var;
                    this.w = obj;
                }

                @Override // defpackage.ok
                public final r10 create(Object obj, r10 r10Var) {
                    return new C0029a(this.u, this.v, this.w, r10Var);
                }

                @Override // defpackage.bn0
                public final Object invoke(o20 o20Var, r10 r10Var) {
                    return ((C0029a) create(o20Var, r10Var)).invokeSuspend(j03.a);
                }

                @Override // defpackage.ok
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objF = xz0.f();
                    int i = this.t;
                    if (i == 0) {
                        n32.b(obj);
                        cn0 cn0Var = this.u.e;
                        nh0 nh0Var = this.v;
                        Object obj2 = this.w;
                        this.t = 1;
                        if (cn0Var.invoke(nh0Var, obj2, this) == objF) {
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

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: hs$a$a$b */
            public static final class b extends s10 {
                public Object t;
                public Object u;
                public Object v;
                public /* synthetic */ Object w;
                public int y;

                public b(r10 r10Var) {
                    super(r10Var);
                }

                @Override // defpackage.ok
                public final Object invokeSuspend(Object obj) {
                    this.w = obj;
                    this.y |= Integer.MIN_VALUE;
                    return C0028a.this.emit(null, this);
                }
            }

            public C0028a(e12 e12Var, o20 o20Var, hs hsVar, nh0 nh0Var) {
                this.a = e12Var;
                this.b = o20Var;
                this.c = hsVar;
                this.d = nh0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // defpackage.nh0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, r10 r10Var) throws Throwable {
                b bVar;
                if (r10Var instanceof b) {
                    bVar = (b) r10Var;
                    int i = bVar.y;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        bVar.y = i - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(r10Var);
                    }
                }
                Object obj2 = bVar.w;
                Object objF = xz0.f();
                int i2 = bVar.y;
                if (i2 == 0) {
                    n32.b(obj2);
                    b21 b21Var = (b21) this.a.a;
                    if (b21Var != null) {
                        b21Var.c(new ct());
                        bVar.t = this;
                        bVar.u = obj;
                        bVar.v = b21Var;
                        bVar.y = 1;
                        if (b21Var.h0(bVar) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = bVar.u;
                    this = (C0028a) bVar.t;
                    n32.b(obj2);
                }
                this.a.a = bo.d(this.b, null, s20.d, new C0029a(this.c, this.d, obj, null), 1, null);
                return j03.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nh0 nh0Var, r10 r10Var) {
            super(2, r10Var);
            this.w = nh0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            a aVar = hs.this.new a(this.w, r10Var);
            aVar.u = obj;
            return aVar;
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
                o20 o20Var = (o20) this.u;
                e12 e12Var = new e12();
                hs hsVar = hs.this;
                mh0 mh0Var = hsVar.d;
                C0028a c0028a = new C0028a(e12Var, o20Var, hsVar, this.w);
                this.t = 1;
                if (mh0Var.collect(c0028a, this) == objF) {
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

    public /* synthetic */ hs(cn0 cn0Var, mh0 mh0Var, a20 a20Var, int i, qn qnVar, int i2, d50 d50Var) {
        this(cn0Var, mh0Var, (i2 & 4) != 0 ? sb0.a : a20Var, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? qn.a : qnVar);
    }

    @Override // defpackage.cs
    public cs i(a20 a20Var, int i, qn qnVar) {
        return new hs(this.e, this.d, a20Var, i, qnVar);
    }

    @Override // defpackage.fs
    public Object q(nh0 nh0Var, r10 r10Var) {
        Object objE = p20.e(new a(nh0Var, null), r10Var);
        return objE == xz0.f() ? objE : j03.a;
    }

    public hs(cn0 cn0Var, mh0 mh0Var, a20 a20Var, int i, qn qnVar) {
        super(mh0Var, a20Var, i, qnVar);
        this.e = cn0Var;
    }
}
