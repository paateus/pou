package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ls2 implements nh0 {
    public final nh0 a;
    public final bn0 b;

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
            return ls2.this.b(this);
        }
    }

    public ls2(nh0 nh0Var, bn0 bn0Var) {
        this.a = nh0Var;
        this.b = bn0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (((defpackage.ls2) r8).b(r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) throws Throwable {
        a aVar;
        Throwable th;
        w52 w52Var;
        ls2 ls2Var;
        nh0 nh0Var;
        if (r10Var instanceof a) {
            aVar = (a) r10Var;
            int i = aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.x = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(r10Var);
            }
        }
        Object obj = aVar.v;
        Object objF = xz0.f();
        int i2 = aVar.x;
        if (i2 == 0) {
            n32.b(obj);
            w52 w52Var2 = new w52(this.a, aVar.getContext());
            try {
                bn0 bn0Var = this.b;
                aVar.t = this;
                aVar.u = w52Var2;
                aVar.x = 1;
                if (bn0Var.invoke(w52Var2, aVar) != objF) {
                    ls2Var = this;
                    w52Var = w52Var2;
                    w52Var.releaseIntercepted();
                    nh0Var = ls2Var.a;
                    if (nh0Var instanceof ls2) {
                    }
                }
                return objF;
            } catch (Throwable th2) {
                th = th2;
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
        w52Var = (w52) aVar.u;
        ls2Var = (ls2) aVar.t;
        try {
            n32.b(obj);
            w52Var.releaseIntercepted();
            nh0Var = ls2Var.a;
            if (nh0Var instanceof ls2) {
                return j03.a;
            }
            aVar.t = null;
            aVar.u = null;
            aVar.x = 2;
        } catch (Throwable th3) {
            th = th3;
            w52Var.releaseIntercepted();
            throw th;
        }
    }

    @Override // defpackage.nh0
    public Object emit(Object obj, r10 r10Var) {
        return this.a.emit(obj, r10Var);
    }
}
