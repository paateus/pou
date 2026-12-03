package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class cq {
    public static final void a(r10 r10Var, Throwable th) throws Throwable {
        if (th instanceof t60) {
            th = ((t60) th).getCause();
        }
        l32.a aVar = l32.b;
        r10Var.resumeWith(l32.b(n32.a(th)));
        throw th;
    }

    public static final void b(r10 r10Var, r10 r10Var2) throws Throwable {
        try {
            r10 r10VarC = wz0.c(r10Var);
            l32.a aVar = l32.b;
            v60.b(r10VarC, l32.b(j03.a));
        } catch (Throwable th) {
            a(r10Var2, th);
        }
    }

    public static final void c(bn0 bn0Var, Object obj, r10 r10Var) {
        try {
            r10 r10VarC = wz0.c(wz0.a(bn0Var, obj, r10Var));
            l32.a aVar = l32.b;
            v60.b(r10VarC, l32.b(j03.a));
        } catch (Throwable th) {
            a(r10Var, th);
        }
    }
}
