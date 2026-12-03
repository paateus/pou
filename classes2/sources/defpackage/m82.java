package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface m82 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static /* synthetic */ boolean a(m82 m82Var, Throwable th, int i, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: close");
                return false;
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return m82Var.r(th);
        }
    }

    void d(nm0 nm0Var);

    Object k(Object obj, r10 r10Var);

    boolean r(Throwable th);

    Object u(Object obj);

    boolean w();
}
