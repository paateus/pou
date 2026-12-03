package defpackage;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class di0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements nh0 {
        public final /* synthetic */ e12 a;

        public a(e12 e12Var) {
            this.a = e12Var;
        }

        @Override // defpackage.nh0
        public Object emit(Object obj, r10 r10Var) {
            this.a.a = obj;
            throw new defpackage.b(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements nh0 {
        public final /* synthetic */ bn0 a;
        public final /* synthetic */ e12 b;

        public static final class a extends s10 {
            public Object t;
            public /* synthetic */ Object u;
            public int v;
            public Object x;

            public a(r10 r10Var) {
                super(r10Var);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) {
                this.u = obj;
                this.v |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        public b(bn0 bn0Var, e12 e12Var) {
            this.a = bn0Var;
            this.b = e12Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.nh0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object emit(Object obj, r10 r10Var) throws Throwable {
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
            Object objInvoke = aVar.u;
            Object objF = xz0.f();
            int i2 = aVar.v;
            if (i2 == 0) {
                n32.b(objInvoke);
                bn0 bn0Var = this.a;
                aVar.t = this;
                aVar.x = obj;
                aVar.v = 1;
                zy0.a(6);
                objInvoke = bn0Var.invoke(obj, aVar);
                zy0.a(7);
                if (objInvoke == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = aVar.x;
                this = (b) aVar.t;
                n32.b(objInvoke);
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return j03.a;
            }
            this.b.a = obj;
            throw new defpackage.b(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends s10 {
        public Object t;
        public Object u;
        public /* synthetic */ Object v;
        public int w;

        public c(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.v = obj;
            this.w |= Integer.MIN_VALUE;
            return rh0.r(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d extends s10 {
        public Object t;
        public Object u;
        public /* synthetic */ Object v;
        public int w;

        public d(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.v = obj;
            this.w |= Integer.MIN_VALUE;
            return rh0.s(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class e implements nh0 {
        public final /* synthetic */ e12 a;

        public e(e12 e12Var) {
            this.a = e12Var;
        }

        @Override // defpackage.nh0
        public Object emit(Object obj, r10 r10Var) {
            this.a.a = obj;
            throw new defpackage.b(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class f extends s10 {
        public Object t;
        public Object u;
        public /* synthetic */ Object v;
        public int w;

        public f(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.v = obj;
            this.w |= Integer.MIN_VALUE;
            return rh0.t(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class g extends s10 {
        public Object t;
        public /* synthetic */ Object u;
        public int v;

        public g(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.u = obj;
            this.v |= Integer.MIN_VALUE;
            return rh0.I(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class h implements nh0 {
        public final /* synthetic */ e12 a;

        public h(e12 e12Var) {
            this.a = e12Var;
        }

        @Override // defpackage.nh0
        public final Object emit(Object obj, r10 r10Var) {
            e12 e12Var = this.a;
            if (e12Var.a == ql1.a) {
                e12Var.a = obj;
                return j03.a;
            }
            kn.a("Flow has more than one element");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(mh0 mh0Var, r10 r10Var) throws Throwable {
        c cVar;
        e12 e12Var;
        defpackage.b e2;
        nh0 nh0Var;
        Object obj;
        if (r10Var instanceof c) {
            cVar = (c) r10Var;
            int i = cVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.w = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(r10Var);
            }
        }
        Object obj2 = cVar.v;
        Object objF = xz0.f();
        int i2 = cVar.w;
        if (i2 == 0) {
            n32.b(obj2);
            e12 e12Var2 = new e12();
            e12Var2.a = ql1.a;
            nh0 aVar = new a(e12Var2);
            try {
                cVar.t = e12Var2;
                cVar.u = aVar;
                cVar.w = 1;
                if (mh0Var.collect(aVar, cVar) == objF) {
                    return objF;
                }
                e12Var = e12Var2;
            } catch (defpackage.b e3) {
                e12Var = e12Var2;
                e2 = e3;
                nh0Var = aVar;
                qh0.a(e2, nh0Var);
                j21.f(cVar.getContext());
                obj = e12Var.a;
                if (obj != ql1.a) {
                }
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nh0Var = (a) cVar.u;
            e12Var = (e12) cVar.t;
            try {
                n32.b(obj2);
            } catch (defpackage.b e4) {
                e2 = e4;
                qh0.a(e2, nh0Var);
                j21.f(cVar.getContext());
                obj = e12Var.a;
                if (obj != ql1.a) {
                }
            }
        }
        obj = e12Var.a;
        if (obj != ql1.a) {
            return obj;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(mh0 mh0Var, bn0 bn0Var, r10 r10Var) throws Throwable {
        d dVar;
        e12 e12Var;
        defpackage.b e2;
        nh0 nh0Var;
        Object obj;
        if (r10Var instanceof d) {
            dVar = (d) r10Var;
            int i = dVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.w = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(r10Var);
            }
        }
        Object obj2 = dVar.v;
        Object objF = xz0.f();
        int i2 = dVar.w;
        if (i2 == 0) {
            n32.b(obj2);
            e12 e12Var2 = new e12();
            e12Var2.a = ql1.a;
            nh0 bVar = new b(bn0Var, e12Var2);
            try {
                dVar.t = e12Var2;
                dVar.u = bVar;
                dVar.w = 1;
                if (mh0Var.collect(bVar, dVar) == objF) {
                    return objF;
                }
                e12Var = e12Var2;
            } catch (defpackage.b e3) {
                e12Var = e12Var2;
                e2 = e3;
                nh0Var = bVar;
                qh0.a(e2, nh0Var);
                j21.f(dVar.getContext());
                obj = e12Var.a;
                if (obj != ql1.a) {
                }
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nh0Var = (b) dVar.u;
            e12Var = (e12) dVar.t;
            try {
                n32.b(obj2);
            } catch (defpackage.b e4) {
                e2 = e4;
                qh0.a(e2, nh0Var);
                j21.f(dVar.getContext());
                obj = e12Var.a;
                if (obj != ql1.a) {
                }
            }
        }
        obj = e12Var.a;
        if (obj != ql1.a) {
            return obj;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(mh0 mh0Var, r10 r10Var) throws Throwable {
        f fVar;
        e12 e12Var;
        defpackage.b e2;
        nh0 nh0Var;
        if (r10Var instanceof f) {
            fVar = (f) r10Var;
            int i = fVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.w = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(r10Var);
            }
        }
        Object obj = fVar.v;
        Object objF = xz0.f();
        int i2 = fVar.w;
        if (i2 == 0) {
            n32.b(obj);
            e12 e12Var2 = new e12();
            nh0 eVar = new e(e12Var2);
            try {
                fVar.t = e12Var2;
                fVar.u = eVar;
                fVar.w = 1;
                if (mh0Var.collect(eVar, fVar) == objF) {
                    return objF;
                }
                e12Var = e12Var2;
            } catch (defpackage.b e3) {
                e12Var = e12Var2;
                e2 = e3;
                nh0Var = eVar;
                qh0.a(e2, nh0Var);
                j21.f(fVar.getContext());
                return e12Var.a;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nh0Var = (e) fVar.u;
            e12Var = (e12) fVar.t;
            try {
                n32.b(obj);
            } catch (defpackage.b e4) {
                e2 = e4;
                qh0.a(e2, nh0Var);
                j21.f(fVar.getContext());
                return e12Var.a;
            }
        }
        return e12Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(mh0 mh0Var, r10 r10Var) throws Throwable {
        g gVar;
        e12 e12Var;
        if (r10Var instanceof g) {
            gVar = (g) r10Var;
            int i = gVar.v;
            if ((i & Integer.MIN_VALUE) != 0) {
                gVar.v = i - Integer.MIN_VALUE;
            } else {
                gVar = new g(r10Var);
            }
        }
        Object obj = gVar.u;
        Object objF = xz0.f();
        int i2 = gVar.v;
        if (i2 == 0) {
            n32.b(obj);
            e12 e12Var2 = new e12();
            e12Var2.a = ql1.a;
            nh0 hVar = new h(e12Var2);
            gVar.t = e12Var2;
            gVar.v = 1;
            if (mh0Var.collect(hVar, gVar) == objF) {
                return objF;
            }
            e12Var = e12Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e12Var = (e12) gVar.t;
            n32.b(obj);
        }
        Object obj2 = e12Var.a;
        if (obj2 != ql1.a) {
            return obj2;
        }
        throw new NoSuchElementException("Flow is empty");
    }
}
