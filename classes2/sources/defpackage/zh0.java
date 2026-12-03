package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class zh0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends s10 {
        public Object t;
        public /* synthetic */ Object u;
        public int v;

        public a(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.u = obj;
            this.v |= Integer.MIN_VALUE;
            return zh0.c(null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements mh0 {
        public final /* synthetic */ mh0 a;
        public final /* synthetic */ cn0 b;

        public static final class a extends s10 {
            public /* synthetic */ Object t;
            public int u;
            public Object w;
            public Object x;

            public a(r10 r10Var) {
                super(r10Var);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) {
                this.t = obj;
                this.u |= Integer.MIN_VALUE;
                return b.this.collect(null, this);
            }
        }

        public b(mh0 mh0Var, cn0 cn0Var) {
            this.a = mh0Var;
            this.b = cn0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.mh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(nh0 nh0Var, r10 r10Var) throws Throwable {
            a aVar;
            w52 w52Var;
            w52 w52Var2;
            if (r10Var instanceof a) {
                aVar = (a) r10Var;
                int i = aVar.u;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.u = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(r10Var);
                }
            }
            Object obj = aVar.t;
            Object objF = xz0.f();
            int i2 = aVar.u;
            try {
            } catch (Throwable th) {
                b bVar = this;
                rv2 rv2Var = new rv2(th);
                cn0 cn0Var = bVar.b;
                aVar.w = th;
                aVar.x = null;
                aVar.u = 2;
                if (zh0.c(rv2Var, cn0Var, th, aVar) != objF) {
                    throw th;
                }
            }
            try {
                if (i2 == 0) {
                    n32.b(obj);
                    mh0 mh0Var = this.a;
                    aVar.w = this;
                    aVar.x = nh0Var;
                    aVar.u = 1;
                    if (mh0Var.collect(nh0Var, aVar) != objF) {
                    }
                    return objF;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        Throwable th2 = (Throwable) aVar.w;
                        n32.b(obj);
                        throw th2;
                    }
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w52Var2 = (w52) aVar.w;
                    try {
                        n32.b(obj);
                        w52Var2.releaseIntercepted();
                        return j03.a;
                    } catch (Throwable th3) {
                        th = th3;
                        w52Var2.releaseIntercepted();
                        throw th;
                    }
                }
                nh0Var = (nh0) aVar.x;
                this = (b) aVar.w;
                n32.b(obj);
                cn0 cn0Var2 = this.b;
                aVar.w = w52Var;
                aVar.x = null;
                aVar.u = 3;
                zy0.a(6);
                Object objInvoke = cn0Var2.invoke(w52Var, null, aVar);
                zy0.a(7);
                if (objInvoke != objF) {
                    w52Var2 = w52Var;
                    w52Var2.releaseIntercepted();
                    return j03.a;
                }
                return objF;
            } catch (Throwable th4) {
                th = th4;
                w52Var2 = w52Var;
                w52Var2.releaseIntercepted();
                throw th;
            }
            w52Var = new w52(nh0Var, aVar.getContext());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements mh0 {
        public final /* synthetic */ bn0 a;
        public final /* synthetic */ mh0 b;

        public static final class a extends s10 {
            public /* synthetic */ Object t;
            public int u;
            public Object w;
            public Object x;
            public Object y;

            public a(r10 r10Var) {
                super(r10Var);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) {
                this.t = obj;
                this.u |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(bn0 bn0Var, mh0 mh0Var) {
            this.a = bn0Var;
            this.b = mh0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
        
            if (r6.collect(r7, r0) != r1) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.mh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(nh0 nh0Var, r10 r10Var) throws Throwable {
            a aVar;
            w52 w52Var;
            c cVar;
            if (r10Var instanceof a) {
                aVar = (a) r10Var;
                int i = aVar.u;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.u = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(r10Var);
                }
            }
            Object obj = aVar.t;
            Object objF = xz0.f();
            int i2 = aVar.u;
            if (i2 == 0) {
                n32.b(obj);
                w52 w52Var2 = new w52(nh0Var, aVar.getContext());
                try {
                    bn0 bn0Var = this.a;
                    aVar.w = this;
                    aVar.x = nh0Var;
                    aVar.y = w52Var2;
                    aVar.u = 1;
                    zy0.a(6);
                    Object objInvoke = bn0Var.invoke(w52Var2, aVar);
                    zy0.a(7);
                    if (objInvoke != objF) {
                        cVar = this;
                        w52Var = w52Var2;
                        w52Var.releaseIntercepted();
                        mh0 mh0Var = cVar.b;
                        aVar.w = null;
                        aVar.x = null;
                        aVar.y = null;
                        aVar.u = 2;
                    }
                    return objF;
                } catch (Throwable th) {
                    th = th;
                    w52Var = w52Var2;
                    w52Var.releaseIntercepted();
                    throw th;
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w52Var = (w52) aVar.y;
            nh0Var = (nh0) aVar.x;
            cVar = (c) aVar.w;
            try {
                n32.b(obj);
                w52Var.releaseIntercepted();
                mh0 mh0Var2 = cVar.b;
                aVar.w = null;
                aVar.x = null;
                aVar.y = null;
                aVar.u = 2;
            } catch (Throwable th2) {
                th = th2;
                w52Var.releaseIntercepted();
                throw th;
            }
        }
    }

    public static final void b(nh0 nh0Var) {
        if (nh0Var instanceof rv2) {
            throw ((rv2) nh0Var).a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(nh0 nh0Var, cn0 cn0Var, Throwable th, r10 r10Var) throws Throwable {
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
        Object obj = aVar.u;
        Object objF = xz0.f();
        int i2 = aVar.v;
        try {
            if (i2 == 0) {
                n32.b(obj);
                aVar.t = th;
                aVar.v = 1;
                if (cn0Var.invoke(nh0Var, th, aVar) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = (Throwable) aVar.t;
                n32.b(obj);
            }
            return j03.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                xc0.a(th2, th);
            }
            throw th2;
        }
    }

    public static final mh0 d(mh0 mh0Var, cn0 cn0Var) {
        return new b(mh0Var, cn0Var);
    }

    public static final mh0 e(mh0 mh0Var, bn0 bn0Var) {
        return new c(bn0Var, mh0Var);
    }
}
