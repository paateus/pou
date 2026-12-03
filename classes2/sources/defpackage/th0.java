package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class th0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends s10 {
        public Object t;
        public Object u;
        public Object v;
        public boolean w;
        public /* synthetic */ Object x;
        public int y;

        public a(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.x = obj;
            this.y |= Integer.MIN_VALUE;
            return th0.c(null, null, false, this);
        }
    }

    public static final Object b(nh0 nh0Var, z02 z02Var, r10 r10Var) throws Throwable {
        Object objC = c(nh0Var, z02Var, true, r10Var);
        return objC == xz0.f() ? objC : j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        if (r2.emit(r10, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:13:0x0037, B:24:0x0061, B:28:0x0076, B:30:0x007e, B:20:0x0053, B:23:0x005d), top: B:44:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0090 -> B:14:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(nh0 nh0Var, z02 z02Var, boolean z, r10 r10Var) throws Throwable {
        a aVar;
        is it;
        is isVar;
        nh0 nh0Var2;
        Object objB;
        if (r10Var instanceof a) {
            aVar = (a) r10Var;
            int i = aVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.y = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(r10Var);
            }
        }
        Object obj = aVar.x;
        Object objF = xz0.f();
        int i2 = aVar.y;
        try {
            if (i2 == 0) {
                n32.b(obj);
                rh0.p(nh0Var);
                it = z02Var.iterator();
                aVar.t = nh0Var;
                aVar.u = z02Var;
                aVar.v = it;
                aVar.w = z;
                aVar.y = 1;
                objB = it.b(aVar);
                if (objB != objF) {
                }
            } else if (i2 == 1) {
                z = aVar.w;
                isVar = (is) aVar.v;
                z02Var = (z02) aVar.u;
                nh0Var2 = (nh0) aVar.t;
                n32.b(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = aVar.w;
                isVar = (is) aVar.v;
                z02Var = (z02) aVar.u;
                nh0Var2 = (nh0) aVar.t;
                n32.b(obj);
                it = isVar;
                nh0Var = nh0Var2;
                aVar.t = nh0Var;
                aVar.u = z02Var;
                aVar.v = it;
                aVar.w = z;
                aVar.y = 1;
                objB = it.b(aVar);
                if (objB != objF) {
                    return objF;
                }
                nh0Var2 = nh0Var;
                isVar = it;
                obj = objB;
                if (((Boolean) obj).booleanValue()) {
                    if (z) {
                        os.a(z02Var, null);
                    }
                    return j03.a;
                }
                Object next = isVar.next();
                aVar.t = nh0Var2;
                aVar.u = z02Var;
                aVar.v = isVar;
                aVar.w = z;
                aVar.y = 2;
            }
        } finally {
        }
    }

    public static final mh0 d(z02 z02Var) {
        return new as(z02Var, false, null, 0, null, 28, null);
    }
}
