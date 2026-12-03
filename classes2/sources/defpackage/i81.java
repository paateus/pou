package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class i81 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[k81.values().length];
            try {
                iArr[k81.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k81.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k81.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static g81 a(lm0 lm0Var) {
        lm0Var.getClass();
        return new pt2(lm0Var, null, 2, null);
    }

    public static g81 b(k81 k81Var, lm0 lm0Var) {
        k81Var.getClass();
        lm0Var.getClass();
        int i = a.a[k81Var.ordinal()];
        if (i == 1) {
            return new pt2(lm0Var, null, 2, null);
        }
        if (i == 2) {
            return new e62(lm0Var);
        }
        if (i == 3) {
            return new e13(lm0Var);
        }
        iq3.a();
        return null;
    }
}
