package defpackage;

import defpackage.l32;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class v60 {
    public static final ot2 a = new ot2("UNDEFINED");
    public static final ot2 b = new ot2("REUSABLE_CLAIMED");

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e A[Catch: all -> 0x0067, DONT_GENERATE, TryCatch #0 {all -> 0x0067, blocks: (B:11:0x003e, B:13:0x004c, B:15:0x0052, B:28:0x0091, B:18:0x0069, B:20:0x0079, B:25:0x0088, B:27:0x008e, B:33:0x009e, B:36:0x00a7, B:35:0x00a4, B:23:0x007f), top: B:45:0x003e, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(r10 r10Var, Object obj) {
        b21 b21Var;
        if (!(r10Var instanceof u60)) {
            r10Var.resumeWith(obj);
            return;
        }
        u60 u60Var = (u60) r10Var;
        Object objB = ix.b(obj);
        if (d(u60Var.d, u60Var.getContext())) {
            u60Var.f = objB;
            u60Var.c = 1;
            c(u60Var.d, u60Var.getContext(), u60Var);
            return;
        }
        qc0 qc0VarB = mv2.a.b();
        if (qc0VarB.z0()) {
            u60Var.f = objB;
            u60Var.c = 1;
            qc0VarB.p0(u60Var);
            return;
        }
        qc0VarB.w0(true);
        try {
            b21Var = (b21) u60Var.getContext().get(b21.So);
        } finally {
            try {
            } finally {
            }
        }
        if (b21Var == null || b21Var.isActive()) {
            r10 r10Var2 = u60Var.e;
            Object obj2 = u60Var.g;
            a20 context = r10Var2.getContext();
            Object objF = lv2.f(context, obj2);
            f03 f03VarJ = objF != lv2.a ? e20.j(r10Var2, context, objF) : null;
            try {
                u60Var.e.resumeWith(obj);
                j03 j03Var = j03.a;
            } finally {
                if (f03VarJ == null || f03VarJ.Y0()) {
                    lv2.d(context, objF);
                }
            }
        }
        CancellationException cancellationExceptionL = b21Var.l();
        u60Var.c(objB, cancellationExceptionL);
        l32.a aVar = l32.b;
        u60Var.resumeWith(l32.b(n32.a(cancellationExceptionL)));
        while (qc0VarB.F0()) {
        }
    }

    public static final void c(h20 h20Var, a20 a20Var, Runnable runnable) {
        try {
            h20Var.j(a20Var, runnable);
        } catch (Throwable th) {
            throw new t60(th, h20Var, a20Var);
        }
    }

    public static final boolean d(h20 h20Var, a20 a20Var) throws t60 {
        try {
            return h20Var.n(a20Var);
        } catch (Throwable th) {
            throw new t60(th, h20Var, a20Var);
        }
    }

    public static final boolean e(u60 u60Var) {
        j03 j03Var = j03.a;
        qc0 qc0VarB = mv2.a.b();
        if (qc0VarB.B0()) {
            return false;
        }
        if (qc0VarB.z0()) {
            u60Var.f = j03Var;
            u60Var.c = 1;
            qc0VarB.p0(u60Var);
            return true;
        }
        qc0VarB.w0(true);
        try {
            u60Var.run();
            do {
            } while (qc0VarB.F0());
        } finally {
            try {
                return false;
            } finally {
            }
        }
        return false;
    }
}
