package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class sm1 {
    public final long a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a extends nn0 implements cn0 {
        public static final a b = new a();

        public a() {
            super(3, sm1.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void f(sm1 sm1Var, g82 g82Var, Object obj) {
            sm1Var.d(g82Var, obj);
        }

        @Override // defpackage.cn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            f((sm1) obj, (g82) obj2, obj3);
            return j03.a;
        }
    }

    public sm1(long j) {
        this.a = j;
    }

    public static void a(g82 g82Var, sm1 sm1Var) {
        g82Var.c(sm1Var, j03.a);
    }

    public final a82 c() {
        a aVar = a.b;
        aVar.getClass();
        return new b82(this, (cn0) ey2.c(aVar, 3), null, 4, null);
    }

    public final void d(final g82 g82Var, Object obj) {
        if (this.a <= 0) {
            g82Var.g(j03.a);
            return;
        }
        Runnable runnable = new Runnable() { // from class: rm1
            @Override // java.lang.Runnable
            public final void run() {
                sm1.a(g82Var, this);
            }
        };
        g82Var.getClass();
        f82 f82Var = (f82) g82Var;
        a20 context = f82Var.getContext();
        f82Var.d(t50.c(context).d(this.a, runnable, context));
    }
}
