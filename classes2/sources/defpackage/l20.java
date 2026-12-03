package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class l20 {
    public static final void a(a20 a20Var, Throwable th) {
        if (th instanceof t60) {
            th = ((t60) th).getCause();
        }
        try {
            i20 i20Var = (i20) a20Var.get(i20.Ro);
            if (i20Var != null) {
                i20Var.handleException(a20Var, th);
            } else {
                k20.a(a20Var, th);
            }
        } catch (Throwable th2) {
            k20.a(a20Var, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        xc0.a(runtimeException, th);
        return runtimeException;
    }
}
