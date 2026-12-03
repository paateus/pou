package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class g03 {
    public static final Void a(a72 a72Var, t60 t60Var) throws Throwable {
        a72Var.u0(new gx(t60Var.getCause(), false, 2, null));
        throw t60Var.getCause();
    }

    public static final boolean b(a72 a72Var, Throwable th) {
        return ((th instanceof dw2) && ((dw2) th).a == a72Var) ? false : true;
    }

    public static final void c(bn0 bn0Var, Object obj, r10 r10Var) {
        r10 r10VarA = t40.a(r10Var);
        try {
            a20 context = r10VarA.getContext();
            Object objF = lv2.f(context, null);
            try {
                t40.b(r10VarA);
                Object objD = !(bn0Var instanceof ok) ? wz0.d(bn0Var, obj, r10VarA) : ((bn0) ey2.c(bn0Var, 2)).invoke(obj, r10VarA);
                lv2.d(context, objF);
                if (objD != xz0.f()) {
                    r10VarA.resumeWith(l32.b(objD));
                }
            } catch (Throwable th) {
                lv2.d(context, objF);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof t60) {
                th = ((t60) th).getCause();
            }
            l32.a aVar = l32.b;
            r10VarA.resumeWith(l32.b(n32.a(th)));
        }
    }

    public static final Object d(a72 a72Var, Object obj, bn0 bn0Var) {
        return f(a72Var, true, obj, bn0Var);
    }

    public static final Object e(a72 a72Var, Object obj, bn0 bn0Var) {
        return f(a72Var, false, obj, bn0Var);
    }

    public static final Object f(a72 a72Var, boolean z, Object obj, bn0 bn0Var) throws Throwable {
        Object gxVar;
        try {
            gxVar = !(bn0Var instanceof ok) ? wz0.d(bn0Var, obj, a72Var) : ((bn0) ey2.c(bn0Var, 2)).invoke(obj, a72Var);
        } catch (t60 e) {
            a(a72Var, e);
            jb4.a();
            return null;
        } catch (Throwable th) {
            gxVar = new gx(th, false, 2, null);
        }
        if (gxVar == xz0.f()) {
            return xz0.f();
        }
        Object objV0 = a72Var.v0(gxVar);
        if (objV0 == p21.b) {
            return xz0.f();
        }
        a72Var.X0();
        if (!(objV0 instanceof gx)) {
            return p21.h(objV0);
        }
        if (z || b(a72Var, ((gx) objV0).a)) {
            throw ((gx) objV0).a;
        }
        if (gxVar instanceof gx) {
            throw ((gx) gxVar).a;
        }
        return gxVar;
    }
}
