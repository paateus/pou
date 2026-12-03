package defpackage;

import defpackage.a20;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface b21 extends a20.b {
    public static final b So = b.a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static /* synthetic */ void a(b21 b21Var, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: cancel");
                return;
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            b21Var.c(cancellationException);
        }

        public static Object b(b21 b21Var, Object obj, bn0 bn0Var) {
            return a20.b.a.a(b21Var, obj, bn0Var);
        }

        public static a20.b c(b21 b21Var, a20.c cVar) {
            return a20.b.a.b(b21Var, cVar);
        }

        public static a20 d(b21 b21Var, a20.c cVar) {
            return a20.b.a.c(b21Var, cVar);
        }

        public static a20 e(b21 b21Var, a20 a20Var) {
            return a20.b.a.d(b21Var, a20Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements a20.c {
        public static final /* synthetic */ b a = new b();
    }

    et W(gt gtVar);

    h70 a0(nm0 nm0Var);

    boolean b();

    void c(CancellationException cancellationException);

    h70 f(boolean z, boolean z2, nm0 nm0Var);

    Object h0(r10 r10Var);

    boolean isActive();

    boolean isCancelled();

    CancellationException l();

    boolean start();
}
