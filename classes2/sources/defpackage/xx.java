package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface xx {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static int a(xx xxVar, y82 y82Var) {
            y82Var.getClass();
            return -1;
        }

        public static boolean b(xx xxVar) {
            return false;
        }

        public static /* synthetic */ Object c(xx xxVar, y82 y82Var, int i, b60 b60Var, Object obj, int i2, Object obj2) {
            if (obj2 != null) {
                nk.a("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
                return null;
            }
            if ((i2 & 8) != 0) {
                obj = null;
            }
            return xxVar.o(y82Var, i, b60Var, obj);
        }
    }

    double B(y82 y82Var, int i);

    char C(y82 y82Var, int i);

    short D(y82 y82Var, int i);

    long G(y82 y82Var, int i);

    u92 a();

    void b(y82 y82Var);

    int e(y82 y82Var);

    float h(y82 y82Var, int i);

    int i(y82 y82Var);

    String k(y82 y82Var, int i);

    w40 l(y82 y82Var, int i);

    byte n(y82 y82Var, int i);

    Object o(y82 y82Var, int i, b60 b60Var, Object obj);

    int s(y82 y82Var, int i);

    Object u(y82 y82Var, int i, b60 b60Var, Object obj);

    boolean y();

    boolean z(y82 y82Var, int i);
}
