package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class w52 extends s10 implements nh0, r20 {
    public final nh0 t;
    public final a20 u;
    public final int v;
    public a20 w;
    public r10 x;

    public w52(nh0 nh0Var, a20 a20Var) {
        super(lk1.a, sb0.a);
        this.t = nh0Var;
        this.u = a20Var;
        this.v = ((Number) a20Var.fold(0, new bn0() { // from class: v52
            @Override // defpackage.bn0
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(w52.f(((Integer) obj).intValue(), (a20.b) obj2));
            }
        })).intValue();
    }

    public static int f(int i, a20.b bVar) {
        return i + 1;
    }

    @Override // defpackage.nh0
    public Object emit(Object obj, r10 r10Var) {
        try {
            Object objH = h(r10Var, obj);
            if (objH == xz0.f()) {
                t40.c(r10Var);
            }
            return objH == xz0.f() ? objH : j03.a;
        } catch (Throwable th) {
            this.w = new i80(th, r10Var.getContext());
            throw th;
        }
    }

    public final void g(a20 a20Var, a20 a20Var2, Object obj) {
        if (a20Var2 instanceof i80) {
            j((i80) a20Var2, obj);
        }
        z52.b(this, a20Var);
    }

    @Override // defpackage.ok, defpackage.r20
    public r20 getCallerFrame() {
        r10 r10Var = this.x;
        if (r10Var instanceof r20) {
            return (r20) r10Var;
        }
        return null;
    }

    @Override // defpackage.s10, defpackage.r10
    public a20 getContext() {
        a20 a20Var = this.w;
        return a20Var == null ? sb0.a : a20Var;
    }

    @Override // defpackage.ok
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public final Object h(r10 r10Var, Object obj) {
        a20 context = r10Var.getContext();
        j21.f(context);
        a20 a20Var = this.w;
        if (a20Var != context) {
            g(context, a20Var, obj);
            this.w = context;
        }
        this.x = r10Var;
        cn0 cn0Var = x52.a;
        nh0 nh0Var = this.t;
        nh0Var.getClass();
        Object objInvoke = cn0Var.invoke(nh0Var, obj, this);
        if (!vz0.a(objInvoke, xz0.f())) {
            this.x = null;
        }
        return objInvoke;
    }

    @Override // defpackage.ok
    public Object invokeSuspend(Object obj) {
        Throwable thE = l32.e(obj);
        if (thE != null) {
            this.w = new i80(thE, getContext());
        }
        r10 r10Var = this.x;
        if (r10Var != null) {
            r10Var.resumeWith(obj);
        }
        return xz0.f();
    }

    public final void j(i80 i80Var, Object obj) {
        throw new IllegalStateException(tr2.j("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + i80Var.b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // defpackage.s10, defpackage.ok
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
