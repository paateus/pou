package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class ai0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements mh0 {
        public final /* synthetic */ mh0 a;
        public final /* synthetic */ cn0 b;

        /* renamed from: ai0$a$a, reason: collision with other inner class name */
        public static final class C0002a extends s10 {
            public /* synthetic */ Object t;
            public int u;
            public Object w;
            public Object x;

            public C0002a(r10 r10Var) {
                super(r10Var);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) {
                this.t = obj;
                this.u |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(mh0 mh0Var, cn0 cn0Var) {
            this.a = mh0Var;
            this.b = cn0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
        
            if (r6 == r1) goto L23;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.mh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(nh0 nh0Var, r10 r10Var) throws Throwable {
            C0002a c0002a;
            if (r10Var instanceof C0002a) {
                c0002a = (C0002a) r10Var;
                int i = c0002a.u;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0002a.u = i - Integer.MIN_VALUE;
                } else {
                    c0002a = new C0002a(r10Var);
                }
            }
            Object objG = c0002a.t;
            Object objF = xz0.f();
            int i2 = c0002a.u;
            if (i2 == 0) {
                n32.b(objG);
                mh0 mh0Var = this.a;
                c0002a.w = this;
                c0002a.x = nh0Var;
                c0002a.u = 1;
                objG = rh0.g(mh0Var, nh0Var, c0002a);
                if (objG != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(objG);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nh0Var = (nh0) c0002a.x;
            this = (a) c0002a.w;
            n32.b(objG);
            Throwable th = (Throwable) objG;
            if (th != null) {
                cn0 cn0Var = this.b;
                c0002a.w = null;
                c0002a.x = null;
                c0002a.u = 2;
                zy0.a(6);
                Object objInvoke = cn0Var.invoke(nh0Var, th, c0002a);
                zy0.a(7);
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends s10 {
        public Object t;
        public /* synthetic */ Object u;
        public int v;

        public b(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.u = obj;
            this.v |= Integer.MIN_VALUE;
            return rh0.g(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements nh0 {
        public final /* synthetic */ nh0 a;
        public final /* synthetic */ e12 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends s10 {
            public Object t;
            public /* synthetic */ Object u;
            public int w;

            public a(r10 r10Var) {
                super(r10Var);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) {
                this.u = obj;
                this.w |= Integer.MIN_VALUE;
                return c.this.emit(null, this);
            }
        }

        public c(nh0 nh0Var, e12 e12Var) {
            this.a = nh0Var;
            this.b = e12Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r4v4, types: [j03, java.lang.Object] */
        @Override // defpackage.nh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, r10 r10Var) throws Throwable {
            a aVar;
            if (r10Var instanceof a) {
                aVar = (a) r10Var;
                int i = aVar.w;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.w = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(r10Var);
                }
            }
            Object obj2 = aVar.u;
            Object objF = xz0.f();
            int i2 = aVar.w;
            try {
                if (i2 == 0) {
                    n32.b(obj2);
                    nh0 nh0Var = this.a;
                    aVar.t = this;
                    aVar.w = 1;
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
                this = j03.a;
                return this;
            } catch (Throwable th) {
                this.b.a = th;
                throw th;
            }
        }
    }

    public static final mh0 a(mh0 mh0Var, cn0 cn0Var) {
        return new a(mh0Var, cn0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(mh0 mh0Var, nh0 nh0Var, r10 r10Var) throws Throwable {
        b bVar;
        e12 e12Var;
        Throwable th;
        if (r10Var instanceof b) {
            bVar = (b) r10Var;
            int i = bVar.v;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.v = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(r10Var);
            }
        }
        Object obj = bVar.u;
        Object objF = xz0.f();
        int i2 = bVar.v;
        if (i2 == 0) {
            n32.b(obj);
            e12 e12Var2 = new e12();
            try {
                nh0 cVar = new c(nh0Var, e12Var2);
                bVar.t = e12Var2;
                bVar.v = 1;
                if (mh0Var.collect(cVar, bVar) == objF) {
                    return objF;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                e12Var = e12Var2;
                th = (Throwable) e12Var.a;
                if (d(th, th)) {
                }
                throw th;
            }
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        e12Var = (e12) bVar.t;
        try {
            n32.b(obj);
            return null;
        } catch (Throwable th3) {
            th = th3;
            th = (Throwable) e12Var.a;
            if (!d(th, th) || c(th, bVar.getContext())) {
                throw th;
            }
            if (th == null) {
                return th;
            }
            if (th instanceof CancellationException) {
                xc0.a(th, th);
                throw th;
            }
            xc0.a(th, th);
            throw th;
        }
    }

    public static final boolean c(Throwable th, a20 a20Var) {
        b21 b21Var = (b21) a20Var.get(b21.So);
        if (b21Var == null || !b21Var.isCancelled()) {
            return false;
        }
        return d(th, b21Var.l());
    }

    public static final boolean d(Throwable th, Throwable th2) {
        return th2 != null && vz0.a(th2, th);
    }
}
