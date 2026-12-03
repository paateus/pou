package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class rx1 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends s10 {
        public Object t;
        public Object u;
        public /* synthetic */ Object v;
        public int w;

        public a(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.v = obj;
            this.w |= Integer.MIN_VALUE;
            return rx1.a(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements nm0 {
        public final /* synthetic */ xp a;

        public b(xp xpVar) {
            this.a = xpVar;
        }

        public final void a(Throwable th) {
            xp xpVar = this.a;
            l32.a aVar = l32.b;
            xpVar.resumeWith(l32.b(j03.a));
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return j03.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(tx1 tx1Var, lm0 lm0Var, r10 r10Var) throws Throwable {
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
        Object obj = aVar.v;
        Object objF = xz0.f();
        int i2 = aVar.w;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (aVar.getContext().get(b21.So) != tx1Var) {
                    t72.a("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                aVar.t = tx1Var;
                aVar.u = lm0Var;
                aVar.w = 1;
                zp zpVar = new zp(wz0.c(aVar), 1);
                zpVar.G();
                tx1Var.d(new b(zpVar));
                Object objA = zpVar.A();
                if (objA == xz0.f()) {
                    t40.c(aVar);
                }
                if (objA == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lm0Var = (lm0) aVar.u;
                n32.b(obj);
            }
            lm0Var.invoke();
            return j03.a;
        } catch (Throwable th) {
            lm0Var.invoke();
            throw th;
        }
    }

    public static final z02 b(o20 o20Var, a20 a20Var, int i, qn qnVar, s20 s20Var, nm0 nm0Var, bn0 bn0Var) {
        sx1 sx1Var = new sx1(e20.h(o20Var, a20Var), js.b(i, qnVar, null, 4, null));
        if (nm0Var != null) {
            sx1Var.a0(nm0Var);
        }
        sx1Var.W0(s20Var, sx1Var, bn0Var);
        return sx1Var;
    }

    public static final z02 c(o20 o20Var, a20 a20Var, int i, bn0 bn0Var) {
        return b(o20Var, a20Var, i, qn.a, s20.a, null, bn0Var);
    }

    public static /* synthetic */ z02 d(o20 o20Var, a20 a20Var, int i, qn qnVar, s20 s20Var, nm0 nm0Var, bn0 bn0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            a20Var = sb0.a;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            qnVar = qn.a;
        }
        if ((i2 & 8) != 0) {
            s20Var = s20.a;
        }
        if ((i2 & 16) != 0) {
            nm0Var = null;
        }
        nm0 nm0Var2 = nm0Var;
        return b(o20Var, a20Var, i, qnVar, s20Var, nm0Var2, bn0Var);
    }
}
