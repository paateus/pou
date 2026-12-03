package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface ng1 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static /* synthetic */ Object a(ng1 ng1Var, Object obj, r10 r10Var, int i, Object obj2) {
            if (obj2 != null) {
                nk.a("Super calls with default arguments not supported in this target, function: lock");
                return null;
            }
            if ((i & 1) != 0) {
                obj = null;
            }
            return ng1Var.c(obj, r10Var);
        }

        public static /* synthetic */ boolean b(ng1 ng1Var, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                nk.a("Super calls with default arguments not supported in this target, function: tryLock");
                return false;
            }
            if ((i & 1) != 0) {
                obj = null;
            }
            return ng1Var.a(obj);
        }

        public static /* synthetic */ void c(ng1 ng1Var, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                nk.a("Super calls with default arguments not supported in this target, function: unlock");
                return;
            }
            if ((i & 1) != 0) {
                obj = null;
            }
            ng1Var.b(obj);
        }
    }

    boolean a(Object obj);

    void b(Object obj);

    Object c(Object obj, r10 r10Var);
}
