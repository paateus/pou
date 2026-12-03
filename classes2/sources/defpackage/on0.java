package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface on0 extends mh0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static /* synthetic */ mh0 a(on0 on0Var, a20 a20Var, int i, qn qnVar, int i2, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: fuse");
                return null;
            }
            if ((i2 & 1) != 0) {
                a20Var = sb0.a;
            }
            if ((i2 & 2) != 0) {
                i = -3;
            }
            if ((i2 & 4) != 0) {
                qnVar = qn.a;
            }
            return on0Var.b(a20Var, i, qnVar);
        }
    }

    mh0 b(a20 a20Var, int i, qn qnVar);
}
