package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class wz0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends j32 {
        public int t;
        public final /* synthetic */ bn0 u;
        public final /* synthetic */ Object v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r10 r10Var, bn0 bn0Var, Object obj) {
            super(r10Var);
            this.u = bn0Var;
            this.v = obj;
            r10Var.getClass();
        }

        @Override // defpackage.ok
        public Object invokeSuspend(Object obj) throws Throwable {
            int i = this.t;
            if (i == 0) {
                this.t = 1;
                n32.b(obj);
                this.u.getClass();
                return ((bn0) ey2.c(this.u, 2)).invoke(this.v, this);
            }
            if (i != 1) {
                t72.a("This coroutine had already completed");
                return null;
            }
            this.t = 2;
            n32.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends s10 {
        public int t;
        public final /* synthetic */ bn0 u;
        public final /* synthetic */ Object v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(r10 r10Var, a20 a20Var, bn0 bn0Var, Object obj) {
            super(r10Var, a20Var);
            this.u = bn0Var;
            this.v = obj;
            r10Var.getClass();
        }

        @Override // defpackage.ok
        public Object invokeSuspend(Object obj) throws Throwable {
            int i = this.t;
            if (i == 0) {
                this.t = 1;
                n32.b(obj);
                this.u.getClass();
                return ((bn0) ey2.c(this.u, 2)).invoke(this.v, this);
            }
            if (i != 1) {
                t72.a("This coroutine had already completed");
                return null;
            }
            this.t = 2;
            n32.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends j32 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(r10 r10Var) {
            super(r10Var);
            r10Var.getClass();
        }

        @Override // defpackage.ok
        public Object invokeSuspend(Object obj) throws Throwable {
            n32.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d extends s10 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(r10 r10Var, a20 a20Var) {
            super(r10Var, a20Var);
            r10Var.getClass();
        }

        @Override // defpackage.ok
        public Object invokeSuspend(Object obj) throws Throwable {
            n32.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static r10 a(bn0 bn0Var, Object obj, r10 r10Var) {
        bn0Var.getClass();
        r10Var.getClass();
        r10 r10VarA = t40.a(r10Var);
        if (bn0Var instanceof ok) {
            return ((ok) bn0Var).create(obj, r10VarA);
        }
        a20 context = r10VarA.getContext();
        return context == sb0.a ? new a(r10VarA, bn0Var, obj) : new b(r10VarA, context, bn0Var, obj);
    }

    public static final r10 b(r10 r10Var) {
        a20 context = r10Var.getContext();
        return context == sb0.a ? new c(r10Var) : new d(r10Var, context);
    }

    public static r10 c(r10 r10Var) {
        r10 r10VarIntercepted;
        r10Var.getClass();
        s10 s10Var = r10Var instanceof s10 ? (s10) r10Var : null;
        return (s10Var == null || (r10VarIntercepted = s10Var.intercepted()) == null) ? r10Var : r10VarIntercepted;
    }

    public static Object d(bn0 bn0Var, Object obj, r10 r10Var) {
        bn0Var.getClass();
        r10Var.getClass();
        return ((bn0) ey2.c(bn0Var, 2)).invoke(obj, b(t40.a(r10Var)));
    }

    public static Object e(cn0 cn0Var, Object obj, Object obj2, r10 r10Var) {
        cn0Var.getClass();
        r10Var.getClass();
        return ((cn0) ey2.c(cn0Var, 3)).invoke(obj, obj2, b(t40.a(r10Var)));
    }
}
