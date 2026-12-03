package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class u31 {
    public static final v21 a(v21 v21Var, nm0 nm0Var) {
        v21Var.getClass();
        nm0Var.getClass();
        y21 y21Var = new y21(v21Var);
        nm0Var.invoke(y21Var);
        return new s31(y21Var.a(), y21Var.b());
    }

    public static /* synthetic */ v21 b(v21 v21Var, nm0 nm0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            v21Var = v21.d;
        }
        return a(v21Var, nm0Var);
    }
}
