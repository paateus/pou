package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c50 extends b50 implements r10 {
    public cn0 a;
    public Object b;
    public r10 c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c50(cn0 cn0Var, Object obj) {
        super(null);
        cn0Var.getClass();
        this.a = cn0Var;
        this.b = obj;
        this.c = this;
        this.d = a50.a;
    }

    @Override // defpackage.b50
    public Object a(Object obj, r10 r10Var) {
        r10Var.getClass();
        this.c = r10Var;
        this.b = obj;
        Object objF = xz0.f();
        if (objF == xz0.f()) {
            t40.c(r10Var);
        }
        return objF;
    }

    public final Object c() throws Throwable {
        while (true) {
            Object obj = this.d;
            r10 r10Var = this.c;
            if (r10Var == null) {
                n32.b(obj);
                return obj;
            }
            if (l32.d(a50.a, obj)) {
                try {
                    cn0 cn0Var = this.a;
                    Object obj2 = this.b;
                    Object objE = !(cn0Var instanceof ok) ? wz0.e(cn0Var, this, obj2, r10Var) : ((cn0) ey2.c(cn0Var, 3)).invoke(this, obj2, r10Var);
                    if (objE != xz0.f()) {
                        r10Var.resumeWith(l32.b(objE));
                    }
                } catch (Throwable th) {
                    l32.a aVar = l32.b;
                    r10Var.resumeWith(l32.b(n32.a(th)));
                }
            } else {
                this.d = a50.a;
                r10Var.resumeWith(obj);
            }
        }
    }

    @Override // defpackage.r10
    public a20 getContext() {
        return sb0.a;
    }

    @Override // defpackage.r10
    public void resumeWith(Object obj) {
        this.c = null;
        this.d = obj;
    }
}
