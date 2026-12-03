package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class p21 {
    public static final ot2 a = new ot2("COMPLETING_ALREADY");
    public static final ot2 b = new ot2("COMPLETING_WAITING_CHILDREN");
    public static final ot2 c = new ot2("COMPLETING_RETRY");
    public static final ot2 d = new ot2("TOO_LATE_TO_CANCEL");
    public static final ot2 e = new ot2("SEALED");
    public static final qb0 f = new qb0(false);
    public static final qb0 g = new qb0(true);

    public static final Object g(Object obj) {
        return obj instanceof iy0 ? new jy0((iy0) obj) : obj;
    }

    public static final Object h(Object obj) {
        iy0 iy0Var;
        jy0 jy0Var = obj instanceof jy0 ? (jy0) obj : null;
        return (jy0Var == null || (iy0Var = jy0Var.a) == null) ? obj : iy0Var;
    }
}
