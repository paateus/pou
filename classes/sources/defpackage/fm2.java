package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fm2 {
    public final o20 a;
    public final bn0 b;
    public final zr c;
    public final AtomicInteger d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements nm0 {
        public final /* synthetic */ nm0 i;
        public final /* synthetic */ fm2 j;
        public final /* synthetic */ bn0 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nm0 nm0Var, fm2 fm2Var, bn0 bn0Var) {
            super(1);
            this.i = nm0Var;
            this.j = fm2Var;
            this.k = bn0Var;
        }

        public final void a(Throwable th) {
            j03 j03Var;
            this.i.invoke(th);
            this.j.c.r(th);
            do {
                Object objF = ls.f(this.j.c.m());
                if (objF == null) {
                    j03Var = null;
                } else {
                    this.k.invoke(objF, th);
                    j03Var = j03.a;
                }
            } while (j03Var != null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends lt2 implements bn0 {
        public Object t;
        public int u;

        public b(r10 r10Var) {
            super(2, r10Var);
        }

        public final r10 create(Object obj, r10 r10Var) {
            return fm2.this.new b(r10Var);
        }

        public final Object invoke(o20 o20Var, r10 r10Var) {
            return create(o20Var, r10Var).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        
            if (r1.invoke(r6, r5) != r0) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0055 A[PHI: r1 r6
          0x0055: PHI (r1v1 bn0) = (r1v2 bn0), (r1v4 bn0) binds: [B:17:0x0052, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]
          0x0055: PHI (r6v7 java.lang.Object) = (r6v14 java.lang.Object), (r6v0 java.lang.Object) binds: [B:17:0x0052, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005e -> B:22:0x0061). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            bn0 bn0Var;
            Object objF = xz0.f();
            int i = this.u;
            if (i == 0) {
                n32.b(obj);
                if (!(fm2.this.d.get() > 0)) {
                    t72.a("Check failed.");
                    return null;
                }
                p20.f(fm2.this.a);
                bn0Var = fm2.this.b;
                zr zrVar = fm2.this.c;
                this.t = bn0Var;
                this.u = 1;
                obj = zrVar.o(this);
                if (obj != objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                if (fm2.this.d.decrementAndGet() == 0) {
                    return j03.a;
                }
                p20.f(fm2.this.a);
                bn0Var = fm2.this.b;
                zr zrVar2 = fm2.this.c;
                this.t = bn0Var;
                this.u = 1;
                obj = zrVar2.o(this);
                if (obj != objF) {
                    this.t = null;
                    this.u = 2;
                }
                return objF;
            }
            bn0Var = (bn0) this.t;
            n32.b(obj);
            this.t = null;
            this.u = 2;
        }
    }

    public fm2(o20 o20Var, nm0 nm0Var, bn0 bn0Var, bn0 bn0Var2) {
        o20Var.getClass();
        nm0Var.getClass();
        bn0Var.getClass();
        bn0Var2.getClass();
        this.a = o20Var;
        this.b = bn0Var2;
        this.c = js.b(Integer.MAX_VALUE, (qn) null, (nm0) null, 6, (Object) null);
        this.d = new AtomicInteger(0);
        b21 b21Var = o20Var.getCoroutineContext().get(b21.So);
        if (b21Var == null) {
            return;
        }
        b21Var.a0(new a(nm0Var, this, bn0Var));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: iu */
    public final void e(Object obj) throws Throwable {
        Object objU = this.c.u(obj);
        if (objU instanceof a) {
            Throwable thE = ls.e(objU);
            if (thE != null) {
                throw thE;
            }
            throw new iu("Channel was closed normally");
        }
        if (!ls.i(objU)) {
            t72.a("Check failed.");
        } else if (this.d.getAndIncrement() == 0) {
            zn.d(this.a, (a20) null, (s20) null, new b(null), 3, (Object) null);
        }
    }
}
