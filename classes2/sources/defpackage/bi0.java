package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class bi0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements mh0 {
        public final /* synthetic */ mh0 a;
        public final /* synthetic */ int b;

        public a(mh0 mh0Var, int i) {
            this.a = mh0Var;
            this.b = i;
        }

        @Override // defpackage.mh0
        public Object collect(nh0 nh0Var, r10 r10Var) {
            Object objCollect = this.a.collect(new b(new c12(), this.b, nh0Var), r10Var);
            return objCollect == xz0.f() ? objCollect : j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements nh0 {
        public final /* synthetic */ c12 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ nh0 c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends s10 {
            public /* synthetic */ Object t;
            public int v;

            public a(r10 r10Var) {
                super(r10Var);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) {
                this.t = obj;
                this.v |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        public b(c12 c12Var, int i, nh0 nh0Var) {
            this.a = c12Var;
            this.b = i;
            this.c = nh0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.nh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, r10 r10Var) throws Throwable {
            a aVar;
            if (r10Var instanceof a) {
                aVar = (a) r10Var;
                int i = aVar.v;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.v = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(r10Var);
                }
            }
            Object obj2 = aVar.t;
            Object objF = xz0.f();
            int i2 = aVar.v;
            if (i2 == 0) {
                n32.b(obj2);
                c12 c12Var = this.a;
                int i3 = c12Var.a;
                if (i3 < this.b) {
                    c12Var.a = i3 + 1;
                    return j03.a;
                }
                nh0 nh0Var = this.c;
                aVar.v = 1;
                if (nh0Var.emit(obj, aVar) == objF) {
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

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements mh0 {
        public final /* synthetic */ mh0 a;
        public final /* synthetic */ bn0 b;

        public c(mh0 mh0Var, bn0 bn0Var) {
            this.a = mh0Var;
            this.b = bn0Var;
        }

        @Override // defpackage.mh0
        public Object collect(nh0 nh0Var, r10 r10Var) {
            Object objCollect = this.a.collect(new d(new a12(), nh0Var, this.b), r10Var);
            return objCollect == xz0.f() ? objCollect : j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d implements nh0 {
        public final /* synthetic */ a12 a;
        public final /* synthetic */ nh0 b;
        public final /* synthetic */ bn0 c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends s10 {
            public Object t;
            public Object u;
            public /* synthetic */ Object v;
            public int x;

            public a(r10 r10Var) {
                super(r10Var);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) {
                this.v = obj;
                this.x |= Integer.MIN_VALUE;
                return d.this.emit(null, this);
            }
        }

        public d(a12 a12Var, nh0 nh0Var, bn0 bn0Var) {
            this.a = a12Var;
            this.b = nh0Var;
            this.c = bn0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
        
            if (r7.emit(r8, r0) == r1) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
        
            if (r7.emit(r8, r0) == r1) goto L32;
         */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.nh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, r10 r10Var) throws Throwable {
            a aVar;
            if (r10Var instanceof a) {
                aVar = (a) r10Var;
                int i = aVar.x;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.x = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(r10Var);
                }
            }
            Object objInvoke = aVar.v;
            Object objF = xz0.f();
            int i2 = aVar.x;
            if (i2 == 0) {
                n32.b(objInvoke);
                if (this.a.a) {
                    nh0 nh0Var = this.b;
                    aVar.x = 1;
                } else {
                    bn0 bn0Var = this.c;
                    aVar.t = this;
                    aVar.u = obj;
                    aVar.x = 2;
                    objInvoke = bn0Var.invoke(obj, aVar);
                    if (objInvoke != objF) {
                        if (!((Boolean) objInvoke).booleanValue()) {
                        }
                    }
                }
                return objF;
            }
            if (i2 == 1) {
                n32.b(objInvoke);
                return j03.a;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(objInvoke);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = aVar.u;
            this = (d) aVar.t;
            n32.b(objInvoke);
            if (!((Boolean) objInvoke).booleanValue()) {
                return j03.a;
            }
            this.a.a = true;
            nh0 nh0Var2 = this.b;
            aVar.t = null;
            aVar.u = null;
            aVar.x = 3;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class e extends s10 {
        public Object t;
        public /* synthetic */ Object u;
        public int v;

        public e(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.u = obj;
            this.v |= Integer.MIN_VALUE;
            return bi0.d(null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class f implements mh0 {
        public final /* synthetic */ mh0 a;
        public final /* synthetic */ int b;

        public static final class a extends s10 {
            public /* synthetic */ Object t;
            public int u;
            public Object w;

            public a(r10 r10Var) {
                super(r10Var);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) {
                this.t = obj;
                this.u |= Integer.MIN_VALUE;
                return f.this.collect(null, this);
            }
        }

        public f(mh0 mh0Var, int i) {
            this.a = mh0Var;
            this.b = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.mh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(nh0 nh0Var, r10 r10Var) throws Throwable {
            a aVar;
            Object obj;
            if (r10Var instanceof a) {
                aVar = (a) r10Var;
                int i = aVar.u;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.u = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(r10Var);
                }
            }
            Object obj2 = aVar.t;
            Object objF = xz0.f();
            int i2 = aVar.u;
            if (i2 == 0) {
                n32.b(obj2);
                Object obj3 = new Object();
                c12 c12Var = new c12();
                try {
                    mh0 mh0Var = this.a;
                    g gVar = new g(c12Var, this.b, nh0Var, obj3);
                    aVar.w = obj3;
                    aVar.u = 1;
                    if (mh0Var.collect(gVar, aVar) == objF) {
                        return objF;
                    }
                } catch (defpackage.b e) {
                    e = e;
                    obj = obj3;
                    qh0.a(e, obj);
                    return j03.a;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = aVar.w;
                try {
                    n32.b(obj2);
                } catch (defpackage.b e2) {
                    e = e2;
                    qh0.a(e, obj);
                    return j03.a;
                }
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class g implements nh0 {
        public final /* synthetic */ c12 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ nh0 c;
        public final /* synthetic */ Object d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends s10 {
            public /* synthetic */ Object t;
            public int v;

            public a(r10 r10Var) {
                super(r10Var);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) {
                this.t = obj;
                this.v |= Integer.MIN_VALUE;
                return g.this.emit(null, this);
            }
        }

        public g(c12 c12Var, int i, nh0 nh0Var, Object obj) {
            this.a = c12Var;
            this.b = i;
            this.c = nh0Var;
            this.d = obj;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
        
            if (r5.emit(r7, r0) == r1) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
        
            if (defpackage.bi0.d(r5, r7, r6, r0) == r1) goto L25;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.nh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, r10 r10Var) throws Throwable {
            a aVar;
            if (r10Var instanceof a) {
                aVar = (a) r10Var;
                int i = aVar.v;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.v = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(r10Var);
                }
            }
            Object obj2 = aVar.t;
            Object objF = xz0.f();
            int i2 = aVar.v;
            if (i2 != 0) {
                if (i2 == 1) {
                    n32.b(obj2);
                    return j03.a;
                }
                if (i2 == 2) {
                    n32.b(obj2);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj2);
            c12 c12Var = this.a;
            int i3 = c12Var.a + 1;
            c12Var.a = i3;
            int i4 = this.b;
            nh0 nh0Var = this.c;
            if (i3 < i4) {
                aVar.v = 1;
            } else {
                Object obj3 = this.d;
                aVar.v = 2;
            }
            return objF;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class h extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;
        public final /* synthetic */ mh0 v;
        public final /* synthetic */ cn0 w;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a implements nh0 {
            public final /* synthetic */ cn0 a;
            public final /* synthetic */ nh0 b;

            /* renamed from: bi0$h$a$a, reason: collision with other inner class name */
            public static final class C0003a extends s10 {
                public Object t;
                public /* synthetic */ Object u;
                public int v;

                public C0003a(r10 r10Var) {
                    super(r10Var);
                }

                @Override // defpackage.ok
                public final Object invokeSuspend(Object obj) {
                    this.u = obj;
                    this.v |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(cn0 cn0Var, nh0 nh0Var) {
                this.a = cn0Var;
                this.b = nh0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // defpackage.nh0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Object emit(Object obj, r10 r10Var) throws Throwable {
                C0003a c0003a;
                if (r10Var instanceof C0003a) {
                    c0003a = (C0003a) r10Var;
                    int i = c0003a.v;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0003a.v = i - Integer.MIN_VALUE;
                    } else {
                        c0003a = new C0003a(r10Var);
                    }
                }
                Object objInvoke = c0003a.u;
                Object objF = xz0.f();
                int i2 = c0003a.v;
                if (i2 == 0) {
                    n32.b(objInvoke);
                    cn0 cn0Var = this.a;
                    nh0 nh0Var = this.b;
                    c0003a.t = this;
                    c0003a.v = 1;
                    zy0.a(6);
                    objInvoke = cn0Var.invoke(nh0Var, obj, c0003a);
                    zy0.a(7);
                    if (objInvoke == objF) {
                        return objF;
                    }
                } else {
                    if (i2 != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = (a) c0003a.t;
                    n32.b(objInvoke);
                }
                if (((Boolean) objInvoke).booleanValue()) {
                    return j03.a;
                }
                throw new defpackage.b(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(mh0 mh0Var, cn0 cn0Var, r10 r10Var) {
            super(2, r10Var);
            this.v = mh0Var;
            this.w = cn0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            h hVar = new h(this.v, this.w, r10Var);
            hVar.u = obj;
            return hVar;
        }

        @Override // defpackage.bn0
        public final Object invoke(nh0 nh0Var, r10 r10Var) {
            return ((h) create(nh0Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            a aVar;
            Object objF = xz0.f();
            int i = this.t;
            if (i == 0) {
                n32.b(obj);
                nh0 nh0Var = (nh0) this.u;
                mh0 mh0Var = this.v;
                a aVar2 = new a(this.w, nh0Var);
                try {
                    this.u = aVar2;
                    this.t = 1;
                    if (mh0Var.collect(aVar2, this) == objF) {
                        return objF;
                    }
                } catch (defpackage.b e) {
                    e = e;
                    aVar = aVar2;
                    qh0.a(e, aVar);
                    j21.f(this.getContext());
                    return j03.a;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar = (a) this.u;
                try {
                    n32.b(obj);
                } catch (defpackage.b e2) {
                    e = e2;
                    qh0.a(e, aVar);
                    j21.f(this.getContext());
                    return j03.a;
                }
            }
            return j03.a;
        }
    }

    public static final mh0 b(mh0 mh0Var, int i) {
        if (i >= 0) {
            return new a(mh0Var, i);
        }
        d23.a("Drop count should be non-negative, but had ", i);
        return null;
    }

    public static final mh0 c(mh0 mh0Var, bn0 bn0Var) {
        return new c(mh0Var, bn0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(nh0 nh0Var, Object obj, Object obj2, r10 r10Var) throws Throwable {
        e eVar;
        if (r10Var instanceof e) {
            eVar = (e) r10Var;
            int i = eVar.v;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.v = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(r10Var);
            }
        }
        Object obj3 = eVar.u;
        Object objF = xz0.f();
        int i2 = eVar.v;
        if (i2 == 0) {
            n32.b(obj3);
            eVar.t = obj2;
            eVar.v = 1;
            if (nh0Var.emit(obj, eVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = eVar.t;
            n32.b(obj3);
        }
        throw new defpackage.b(obj2);
    }

    public static final mh0 e(mh0 mh0Var, int i) {
        if (i > 0) {
            return new f(mh0Var, i);
        }
        gs2.a("Requested element count ", i, " should be positive");
        return null;
    }

    public static final mh0 f(mh0 mh0Var, cn0 cn0Var) {
        return rh0.u(new h(mh0Var, cn0Var, null));
    }
}
