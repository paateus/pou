package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class np extends ds {
    public final bn0 e;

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
            return np.this.h(null, this);
        }
    }

    public /* synthetic */ np(bn0 bn0Var, a20 a20Var, int i, qn qnVar, int i2, d50 d50Var) {
        this(bn0Var, (i2 & 2) != 0 ? sb0.a : a20Var, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? qn.a : qnVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ds, defpackage.cs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(tx1 tx1Var, r10 r10Var) throws Throwable {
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
        Object obj = aVar.u;
        Object objF = xz0.f();
        int i2 = aVar.w;
        if (i2 == 0) {
            n32.b(obj);
            aVar.t = tx1Var;
            aVar.w = 1;
            if (super.h(tx1Var, aVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tx1Var = (tx1) aVar.t;
            n32.b(obj);
        }
        if (tx1Var.w()) {
            return j03.a;
        }
        t72.a("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // defpackage.ds, defpackage.cs
    public cs i(a20 a20Var, int i, qn qnVar) {
        return new np(this.e, a20Var, i, qnVar);
    }

    public np(bn0 bn0Var, a20 a20Var, int i, qn qnVar) {
        super(bn0Var, a20Var, i, qnVar);
        this.e = bn0Var;
    }
}
