package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class fw2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends s10 {
        public long t;
        public Object u;
        public Object v;
        public /* synthetic */ Object w;
        public int x;

        public a(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.w = obj;
            this.x |= Integer.MIN_VALUE;
            return fw2.e(0L, null, this);
        }
    }

    public static final dw2 a(long j, s50 s50Var, b21 b21Var) {
        return new dw2("Timed out waiting for " + j + " ms", b21Var);
    }

    public static final Object b(ew2 ew2Var, bn0 bn0Var) {
        j21.e(ew2Var, t50.c(ew2Var.d.getContext()).d(ew2Var.e, ew2Var, ew2Var.getContext()));
        return g03.e(ew2Var, ew2Var, bn0Var);
    }

    public static final Object c(long j, bn0 bn0Var, r10 r10Var) {
        if (j <= 0) {
            throw new dw2("Timed out immediately");
        }
        Object objB = b(new ew2(j, r10Var), bn0Var);
        if (objB == xz0.f()) {
            t40.c(r10Var);
        }
        return objB;
    }

    public static final Object d(long j, bn0 bn0Var, r10 r10Var) {
        return c(t50.d(j), bn0Var, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(long j, bn0 bn0Var, r10 r10Var) throws Throwable {
        a aVar;
        e12 e12Var;
        if (r10Var instanceof a) {
            aVar = (a) r10Var;
            int i = aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.x = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(r10Var);
            }
        }
        Object obj = aVar.w;
        Object objF = xz0.f();
        int i2 = aVar.x;
        if (i2 == 0) {
            n32.b(obj);
            if (j <= 0) {
                return null;
            }
            e12 e12Var2 = new e12();
            try {
                aVar.u = bn0Var;
                aVar.v = e12Var2;
                aVar.t = j;
                aVar.x = 1;
                ew2 ew2Var = new ew2(j, aVar);
                e12Var2.a = ew2Var;
                Object objB = b(ew2Var, bn0Var);
                if (objB == xz0.f()) {
                    t40.c(aVar);
                }
                return objB == objF ? objF : objB;
            } catch (dw2 e) {
                e = e;
                e12Var = e12Var2;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e12Var = (e12) aVar.v;
            try {
                n32.b(obj);
                return obj;
            } catch (dw2 e2) {
                e = e2;
            }
        }
        if (e.a == e12Var.a) {
            return null;
        }
        throw e;
    }

    public static final Object f(long j, bn0 bn0Var, r10 r10Var) {
        return e(t50.d(j), bn0Var, r10Var);
    }
}
