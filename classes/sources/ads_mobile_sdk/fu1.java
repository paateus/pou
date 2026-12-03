package ads_mobile_sdk;

import defpackage.o64;
import defpackage.w74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class fu1 {
    private final w74 a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zv2.values().length];
            a = iArr;
            try {
                iArr[zv2.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private fu1(w74 w74Var) {
        this.a = (w74) yh1.a(w74Var, "messageInfoFactory");
    }

    private static boolean b(Class<?> cls) {
        return gi.b || vz0.class.isAssignableFrom(cls);
    }

    public <T> vc a(Class<T> cls) {
        if (b(cls)) {
            o64 o64VarA = this.a.a(cls);
            return o64VarA.c() ? xw1.a(ma3.a(), hr0.a(), o64VarA.b()) : a(cls, o64VarA);
        }
        kn.a("Full runtime messages are not supported by this schema factory: ".concat(cls.getName()));
        return null;
    }

    public fu1() {
        this(a());
    }

    private static <T> vc a(Class<T> cls, o64 o64Var) {
        return ww1.a(cls, o64Var, gb2.a(), ps1.a(), ma3.a(), a(o64Var) ? hr0.a() : null, mu1.a());
    }

    private static boolean a(o64 o64Var) {
        return a.a[o64Var.a().ordinal()] != 1;
    }

    private static w74 a() {
        return uz0.a();
    }
}
