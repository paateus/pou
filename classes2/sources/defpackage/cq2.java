package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class cq2 extends j0 implements mg1, mh0, on0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(cq2.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends s10 {
        public int A;
        public Object t;
        public Object u;
        public Object v;
        public Object w;
        public Object x;
        public /* synthetic */ Object y;

        public a(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.y = obj;
            this.A |= Integer.MIN_VALUE;
            return cq2.this.collect(null, this);
        }
    }

    public cq2(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.mg1
    public boolean a(Object obj, Object obj2) {
        if (obj == null) {
            obj = ql1.a;
        }
        if (obj2 == null) {
            obj2 = ql1.a;
        }
        return q(obj, obj2);
    }

    @Override // defpackage.on0
    public mh0 b(a20 a20Var, int i, qn qnVar) {
        return dq2.d(this, a20Var, i, qnVar);
    }

    @Override // defpackage.kg1
    public void c() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:37:0x00b1, B:54:0x00eb], limit reached: 62 */
    /* JADX WARN: Path cross not found for [B:54:0x00eb, B:37:0x00b1], limit reached: 62 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb A[Catch: all -> 0x009e, TryCatch #2 {all -> 0x009e, blocks: (B:37:0x00b1, B:39:0x00bb, B:41:0x00c0, B:52:0x00e5, B:54:0x00eb, B:43:0x00c6, B:47:0x00cd, B:36:0x00a2, B:29:0x0087, B:31:0x008b), top: B:62:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c0 A[Catch: all -> 0x009e, TryCatch #2 {all -> 0x009e, blocks: (B:37:0x00b1, B:39:0x00bb, B:41:0x00c0, B:52:0x00e5, B:54:0x00eb, B:43:0x00c6, B:47:0x00cd, B:36:0x00a2, B:29:0x0087, B:31:0x008b), top: B:62:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00eb A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #2 {all -> 0x009e, blocks: (B:37:0x00b1, B:39:0x00bb, B:41:0x00c0, B:52:0x00e5, B:54:0x00eb, B:43:0x00c6, B:47:0x00cd, B:36:0x00a2, B:29:0x0087, B:31:0x008b), top: B:62:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [eq2] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [eq2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3, types: [l0] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [j0] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00e9 -> B:37:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00fb -> B:37:0x00b1). Please report as a decompilation issue!!! */
    @Override // defpackage.fk2, defpackage.mh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(nh0 nh0Var, r10 r10Var) throws Throwable {
        a aVar;
        Throwable th;
        ?? r7;
        b21 b21Var;
        Object obj;
        cq2 cq2Var;
        nh0 nh0Var2;
        eq2 eq2Var;
        Object obj2;
        eq2 eq2Var2;
        boolean zH;
        Object obj3;
        boolean z;
        if (r10Var instanceof a) {
            aVar = (a) r10Var;
            int i = aVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.A = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(r10Var);
            }
        }
        Object obj4 = aVar.y;
        Object objF = xz0.f();
        ?? r2 = aVar.A;
        if (r2 != 0) {
            if (r2 != 1) {
                try {
                    if (r2 == 2) {
                        obj = aVar.x;
                        b21Var = (b21) aVar.w;
                        eq2 eq2Var3 = (eq2) aVar.v;
                        nh0Var2 = (nh0) aVar.u;
                        cq2Var = (cq2) aVar.t;
                        n32.b(obj4);
                        eq2Var = eq2Var3;
                        obj2 = obj;
                        this = cq2Var;
                        eq2Var2 = eq2Var;
                        zH = eq2Var2.h();
                        r2 = eq2Var2;
                        if (!zH) {
                        }
                        Object obj5 = f.get(this);
                        if (b21Var != null) {
                        }
                        if (obj2 != null) {
                        }
                        if (obj5 != ql1.a) {
                        }
                        aVar.t = this;
                        aVar.u = nh0Var2;
                        aVar.v = r2;
                        aVar.w = b21Var;
                        aVar.x = obj5;
                        aVar.A = 2;
                        if (nh0Var2.emit(obj3, aVar) != objF) {
                        }
                    } else {
                        if (r2 != 3) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Object obj6 = aVar.x;
                        b21Var = (b21) aVar.w;
                        eq2 eq2Var4 = (eq2) aVar.v;
                        nh0Var2 = (nh0) aVar.u;
                        cq2 cq2Var2 = (cq2) aVar.t;
                        n32.b(obj4);
                        obj2 = obj6;
                        this = cq2Var2;
                        r2 = eq2Var4;
                        Object obj52 = f.get(this);
                        if (b21Var != null) {
                            j21.g(b21Var);
                        }
                        if (obj2 != null) {
                            eq2Var2 = r2;
                            if (vz0.a(obj2, obj52)) {
                                zH = eq2Var2.h();
                                r2 = eq2Var2;
                                if (!zH) {
                                    aVar.t = this;
                                    aVar.u = nh0Var2;
                                    aVar.v = eq2Var2;
                                    aVar.w = b21Var;
                                    aVar.x = obj2;
                                    aVar.A = 3;
                                    Object objE = eq2Var2.e(aVar);
                                    r2 = eq2Var2;
                                    if (objE != objF) {
                                    }
                                }
                                Object obj522 = f.get(this);
                                if (b21Var != null) {
                                }
                                if (obj2 != null) {
                                }
                            }
                            return objF;
                        }
                        obj3 = obj522 != ql1.a ? null : obj522;
                        aVar.t = this;
                        aVar.u = nh0Var2;
                        aVar.v = r2;
                        aVar.w = b21Var;
                        aVar.x = obj522;
                        aVar.A = 2;
                        if (nh0Var2.emit(obj3, aVar) != objF) {
                            return objF;
                        }
                        cq2Var = this;
                        obj = obj522;
                        eq2Var = r2;
                        obj2 = obj;
                        this = cq2Var;
                        eq2Var2 = eq2Var;
                        zH = eq2Var2.h();
                        r2 = eq2Var2;
                        if (!zH) {
                        }
                        Object obj5222 = f.get(this);
                        if (b21Var != null) {
                        }
                        if (obj2 != null) {
                        }
                        if (obj5222 != ql1.a) {
                        }
                        aVar.t = this;
                        aVar.u = nh0Var2;
                        aVar.v = r2;
                        aVar.w = b21Var;
                        aVar.x = obj5222;
                        aVar.A = 2;
                        if (nh0Var2.emit(obj3, aVar) != objF) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                r2 = (eq2) aVar.v;
                nh0 nh0Var3 = (nh0) aVar.u;
                cq2 cq2Var3 = (cq2) aVar.t;
                try {
                    n32.b(obj4);
                    nh0Var = nh0Var3;
                    this = cq2Var3;
                    z = r2;
                } catch (Throwable th3) {
                    th = th3;
                    r7 = cq2Var3;
                }
            }
            r7.k(r2);
            throw th;
        }
        n32.b(obj4);
        r2 = (eq2) h();
        try {
            z = r2;
            if (nh0Var instanceof ls2) {
                aVar.t = this;
                aVar.u = nh0Var;
                aVar.v = r2;
                aVar.A = 1;
                z = r2;
                if (((ls2) nh0Var).b(aVar) == objF) {
                    return objF;
                }
            }
        } catch (Throwable th4) {
            r7 = this;
            th = th4;
        }
        nh0Var2 = nh0Var;
        b21Var = (b21) aVar.getContext().get(b21.So);
        obj2 = null;
        r2 = z;
        Object obj52222 = f.get(this);
        if (b21Var != null) {
        }
        if (obj2 != null) {
        }
        if (obj52222 != ql1.a) {
        }
        aVar.t = this;
        aVar.u = nh0Var2;
        aVar.v = r2;
        aVar.w = b21Var;
        aVar.x = obj52222;
        aVar.A = 2;
        if (nh0Var2.emit(obj3, aVar) != objF) {
        }
    }

    @Override // defpackage.kg1
    public boolean d(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // defpackage.kg1, defpackage.nh0
    public Object emit(Object obj, r10 r10Var) {
        setValue(obj);
        return j03.a;
    }

    @Override // defpackage.mg1, defpackage.bq2
    public Object getValue() {
        ot2 ot2Var = ql1.a;
        Object obj = f.get(this);
        if (obj == ot2Var) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.j0
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public eq2 i() {
        return new eq2();
    }

    @Override // defpackage.j0
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public eq2[] j(int i) {
        return new eq2[i];
    }

    public final boolean q(Object obj, Object obj2) {
        int i;
        l0[] l0VarArrM;
        synchronized (this) {
            Object obj3 = f.get(this);
            if (obj != null && !vz0.a(obj3, obj)) {
                return false;
            }
            if (vz0.a(obj3, obj2)) {
                return true;
            }
            f.set(this, obj2);
            int i2 = this.e;
            if ((i2 & 1) != 0) {
                this.e = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.e = i3;
            l0[] l0VarArrM2 = m();
            j03 j03Var = j03.a;
            while (true) {
                eq2[] eq2VarArr = (eq2[]) l0VarArrM2;
                if (eq2VarArr != null) {
                    for (eq2 eq2Var : eq2VarArr) {
                        if (eq2Var != null) {
                            eq2Var.g();
                        }
                    }
                }
                synchronized (this) {
                    i = this.e;
                    if (i == i3) {
                        this.e = i3 + 1;
                        return true;
                    }
                    l0VarArrM = m();
                    j03 j03Var2 = j03.a;
                }
                l0VarArrM2 = l0VarArrM;
                i3 = i;
            }
        }
    }

    @Override // defpackage.mg1
    public void setValue(Object obj) {
        if (obj == null) {
            obj = ql1.a;
        }
        q(null, obj);
    }
}
