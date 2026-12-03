package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class bx1 {
    public static /* synthetic */ void c(bx1 bx1Var, int i, int i2, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: ensureCapacity");
            return;
        }
        if ((i2 & 1) != 0) {
            i = bx1Var.d() + 1;
        }
        bx1Var.b(i);
    }

    public abstract Object a();

    public abstract void b(int i);

    public abstract int d();
}
