package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class y60 {
    public static final void a(x60 x60Var, int i) {
        r10 r10VarD = x60Var.d();
        boolean z = i == 4;
        if (z || !(r10VarD instanceof u60) || b(i) != b(x60Var.c)) {
            d(x60Var, r10VarD, z);
            return;
        }
        u60 u60Var = (u60) r10VarD;
        h20 h20Var = u60Var.d;
        a20 context = u60Var.getContext();
        if (v60.d(h20Var, context)) {
            v60.c(h20Var, context, x60Var);
        } else {
            e(x60Var);
        }
    }

    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean c(int i) {
        return i == 2;
    }

    public static final void d(x60 x60Var, r10 r10Var, boolean z) {
        Object objF;
        Object objH = x60Var.h();
        Throwable thE = x60Var.e(objH);
        if (thE != null) {
            l32.a aVar = l32.b;
            objF = n32.a(thE);
        } else {
            l32.a aVar2 = l32.b;
            objF = x60Var.f(objH);
        }
        Object objB = l32.b(objF);
        if (!z) {
            r10Var.resumeWith(objB);
            return;
        }
        r10Var.getClass();
        u60 u60Var = (u60) r10Var;
        r10 r10Var2 = u60Var.e;
        Object obj = u60Var.g;
        a20 context = r10Var2.getContext();
        Object objF2 = lv2.f(context, obj);
        f03 f03VarJ = objF2 != lv2.a ? e20.j(r10Var2, context, objF2) : null;
        try {
            u60Var.e.resumeWith(objB);
            j03 j03Var = j03.a;
            if (f03VarJ == null || f03VarJ.Y0()) {
                lv2.d(context, objF2);
            }
        } catch (Throwable th) {
            if (f03VarJ == null || f03VarJ.Y0()) {
                lv2.d(context, objF2);
            }
            throw th;
        }
    }

    public static final void e(x60 x60Var) {
        qc0 qc0VarB = mv2.a.b();
        if (qc0VarB.z0()) {
            qc0VarB.p0(x60Var);
            return;
        }
        qc0VarB.w0(true);
        try {
            d(x60Var, x60Var.d(), true);
            do {
            } while (qc0VarB.F0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
