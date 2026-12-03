package defpackage;

import defpackage.l32;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class x60 extends nu2 {
    public int c;

    public x60(int i) {
        this.c = i;
    }

    public abstract r10 d();

    public Throwable e(Object obj) {
        gx gxVar = obj instanceof gx ? (gx) obj : null;
        if (gxVar != null) {
            return gxVar.a;
        }
        return null;
    }

    public final void g(Throwable th) {
        l20.a(d().getContext(), new t20("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            r10 r10VarD = d();
            r10VarD.getClass();
            u60 u60Var = (u60) r10VarD;
            r10 r10Var = u60Var.e;
            Object obj = u60Var.g;
            a20 context = r10Var.getContext();
            Object objF = lv2.f(context, obj);
            b21 b21Var = null;
            f03 f03VarJ = objF != lv2.a ? e20.j(r10Var, context, objF) : null;
            try {
                a20 context2 = r10Var.getContext();
                Object objH = h();
                Throwable thE = e(objH);
                if (thE == null && y60.b(this.c)) {
                    b21Var = (b21) context2.get(b21.So);
                }
                if (b21Var != null && !b21Var.isActive()) {
                    CancellationException cancellationExceptionL = b21Var.l();
                    c(objH, cancellationExceptionL);
                    l32.a aVar = l32.b;
                    r10Var.resumeWith(l32.b(n32.a(cancellationExceptionL)));
                } else if (thE != null) {
                    l32.a aVar2 = l32.b;
                    r10Var.resumeWith(l32.b(n32.a(thE)));
                } else {
                    l32.a aVar3 = l32.b;
                    r10Var.resumeWith(l32.b(f(objH)));
                }
                j03 j03Var = j03.a;
                if (f03VarJ == null || f03VarJ.Y0()) {
                    lv2.d(context, objF);
                }
            } catch (Throwable th) {
                if (f03VarJ == null || f03VarJ.Y0()) {
                    lv2.d(context, objF);
                }
                throw th;
            }
        } catch (t60 e) {
            l20.a(d().getContext(), e.getCause());
        } catch (Throwable th2) {
            g(th2);
        }
    }

    public Object f(Object obj) {
        return obj;
    }

    public void c(Object obj, Throwable th) {
    }
}
