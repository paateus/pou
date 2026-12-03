package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class l implements mh0 {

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
            return l.this.collect(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.mh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(nh0 nh0Var, r10 r10Var) throws Throwable {
        a aVar;
        w52 w52Var;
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
        if (i2 != 0) {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w52Var = (w52) aVar.t;
            try {
                n32.b(obj);
                w52Var.releaseIntercepted();
                return j03.a;
            } catch (Throwable th) {
                th = th;
                w52Var.releaseIntercepted();
                throw th;
            }
        }
        n32.b(obj);
        w52 w52Var2 = new w52(nh0Var, aVar.getContext());
        try {
            aVar.t = w52Var2;
            aVar.w = 1;
            if (f(w52Var2, aVar) == objF) {
                return objF;
            }
            w52Var = w52Var2;
            w52Var.releaseIntercepted();
            return j03.a;
        } catch (Throwable th2) {
            th = th2;
            w52Var = w52Var2;
            w52Var.releaseIntercepted();
            throw th;
        }
    }

    public abstract Object f(nh0 nh0Var, r10 r10Var);
}
