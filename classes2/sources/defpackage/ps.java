package defpackage;

import defpackage.l32;
import defpackage.ls;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class ps {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;
        public final /* synthetic */ m82 v;
        public final /* synthetic */ Object w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m82 m82Var, Object obj, r10 r10Var) {
            super(2, r10Var);
            this.v = m82Var;
            this.w = obj;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            a aVar = new a(this.v, this.w, r10Var);
            aVar.u = obj;
            return aVar;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((a) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objB;
            Object objF = xz0.f();
            int i = this.t;
            try {
                if (i == 0) {
                    n32.b(obj);
                    m82 m82Var = this.v;
                    Object obj2 = this.w;
                    l32.a aVar = l32.b;
                    this.t = 1;
                    if (m82Var.k(obj2, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                }
                objB = l32.b(j03.a);
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                objB = l32.b(n32.a(th));
            }
            return ls.b(l32.h(objB) ? ls.b.c(j03.a) : ls.b.a(l32.e(objB)));
        }
    }

    public static final Object a(m82 m82Var, Object obj) {
        Object objU = m82Var.u(obj);
        if (objU instanceof ls.c) {
            return ((ls) ao.b(null, new a(m82Var, obj, null), 1, null)).k();
        }
        return ls.b.c(j03.a);
    }
}
