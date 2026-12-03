package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface hv2 extends a20.b {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static Object a(hv2 hv2Var, Object obj, bn0 bn0Var) {
            return a20.b.a.a(hv2Var, obj, bn0Var);
        }

        public static a20.b b(hv2 hv2Var, a20.c cVar) {
            return a20.b.a.b(hv2Var, cVar);
        }

        public static a20 c(hv2 hv2Var, a20.c cVar) {
            return a20.b.a.c(hv2Var, cVar);
        }

        public static a20 d(hv2 hv2Var, a20 a20Var) {
            return a20.b.a.d(hv2Var, a20Var);
        }
    }

    void restoreThreadContext(a20 a20Var, Object obj);

    Object updateThreadContext(a20 a20Var);
}
