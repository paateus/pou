package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class fp2 {
    public static final Object a = new Object();

    public static final Object c(ep2 ep2Var, int i) {
        Object obj;
        ep2Var.getClass();
        int iA = w00.a(ep2Var.b, ep2Var.d, i);
        if (iA < 0 || (obj = ep2Var.c[iA]) == a) {
            return null;
        }
        return obj;
    }

    public static final void d(ep2 ep2Var) {
        int i = ep2Var.d;
        int[] iArr = ep2Var.b;
        Object[] objArr = ep2Var.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        ep2Var.a = false;
        ep2Var.d = i2;
    }
}
