package androidx.lifecycle;

import androidx.lifecycle.d;
import defpackage.e91;
import defpackage.ng1;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements f {
    public final /* synthetic */ d.a a;
    public final /* synthetic */ e12 b;
    public final /* synthetic */ o20 c;
    public final /* synthetic */ d.a d;
    public final /* synthetic */ xp e;
    public final /* synthetic */ ng1 f;
    public final /* synthetic */ bn0 g;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public Object t;
        public Object u;
        public int v;
        public final /* synthetic */ ng1 w;
        public final /* synthetic */ bn0 x;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$a$a, reason: collision with other inner class name */
        public static final class C0015a extends lt2 implements bn0 {
            public int t;
            public /* synthetic */ Object u;
            public final /* synthetic */ bn0 v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0015a(bn0 bn0Var, r10 r10Var) {
                super(2, r10Var);
                this.v = bn0Var;
            }

            public final r10 create(Object obj, r10 r10Var) {
                C0015a c0015a = new C0015a(this.v, r10Var);
                c0015a.u = obj;
                return c0015a;
            }

            public final Object invoke(o20 o20Var, r10 r10Var) {
                return create(o20Var, r10Var).invokeSuspend(j03.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = xz0.f();
                int i = this.t;
                if (i == 0) {
                    n32.b(obj);
                    o20 o20Var = (o20) this.u;
                    bn0 bn0Var = this.v;
                    this.t = 1;
                    if (bn0Var.invoke(o20Var, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                }
                return j03.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ng1 ng1Var, bn0 bn0Var, r10 r10Var) {
            super(2, r10Var);
            this.w = ng1Var;
            this.x = bn0Var;
        }

        public final r10 create(Object obj, r10 r10Var) {
            return new a(this.w, this.x, r10Var);
        }

        public final Object invoke(o20 o20Var, r10 r10Var) {
            return create(o20Var, r10Var).invokeSuspend(j03.a);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            ng1 ng1Var;
            bn0 bn0Var;
            Throwable th;
            ng1 ng1Var2;
            Object objF = xz0.f();
            int i = this.v;
            try {
                if (i == 0) {
                    n32.b(obj);
                    ng1Var = this.w;
                    bn0Var = this.x;
                    this.t = ng1Var;
                    this.u = bn0Var;
                    this.v = 1;
                    if (ng1Var.c(null, this) != objF) {
                    }
                    return objF;
                }
                if (i != 1) {
                    if (i != 2) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1Var2 = (ng1) this.t;
                    try {
                        n32.b(obj);
                        j03 j03Var = j03.a;
                        ng1Var2.b(null);
                        return j03.a;
                    } catch (Throwable th2) {
                        th = th2;
                        ng1Var2.b(null);
                        throw th;
                    }
                }
                bn0Var = (bn0) this.u;
                ng1 ng1Var3 = (ng1) this.t;
                n32.b(obj);
                ng1Var = ng1Var3;
                C0015a c0015a = new C0015a(bn0Var, null);
                this.t = ng1Var;
                this.u = null;
                this.v = 2;
                if (p20.e(c0015a, this) != objF) {
                    ng1Var2 = ng1Var;
                    j03 j03Var2 = j03.a;
                    ng1Var2.b(null);
                    return j03.a;
                }
                return objF;
            } catch (Throwable th3) {
                ng1 ng1Var4 = ng1Var;
                th = th3;
                ng1Var2 = ng1Var4;
                ng1Var2.b(null);
                throw th;
            }
        }
    }

    @Override // androidx.lifecycle.f
    public final void onStateChanged(e91 e91Var, d.a aVar) {
        e91Var.getClass();
        aVar.getClass();
        if (aVar == this.a) {
            this.b.a = zn.d(this.c, (a20) null, (s20) null, new a(this.f, this.g, null), 3, (Object) null);
            return;
        }
        if (aVar == this.d) {
            b21 b21Var = (b21) this.b.a;
            if (b21Var != null) {
                a.a(b21Var, (CancellationException) null, 1, (Object) null);
            }
            this.b.a = null;
        }
        if (aVar == d.a.ON_DESTROY) {
            xp xpVar = this.e;
            a aVar2 = l32.b;
            xpVar.resumeWith(l32.b(j03.a));
        }
    }
}
