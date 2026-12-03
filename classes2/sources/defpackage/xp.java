package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface xp extends r10 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static /* synthetic */ boolean a(xp xpVar, Throwable th, int i, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: cancel");
                return false;
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return xpVar.v(th);
        }
    }

    boolean b();

    void i(nm0 nm0Var);

    boolean isActive();

    void n(h20 h20Var, Object obj);

    Object p(Throwable th);

    Object q(Object obj, Object obj2, cn0 cn0Var);

    void s(Object obj, cn0 cn0Var);

    boolean v(Throwable th);

    void x(Object obj);
}
