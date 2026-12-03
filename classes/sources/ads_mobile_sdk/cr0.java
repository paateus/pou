package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class cr0 {
    static final Class<?> a = c();

    private static final er0 a(String str) {
        Class<?> cls = a;
        if (cls == null) {
            return null;
        }
        try {
            return (er0) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static er0 b() {
        er0 er0VarA = a("loadGeneratedRegistry");
        if (er0VarA != null) {
            return er0VarA;
        }
        er0 er0VarD = er0.d();
        return er0VarD != null ? er0VarD : a();
    }

    public static Class<?> c() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static er0 a() {
        er0 er0VarA = a("getEmptyRegistry");
        return er0VarA != null ? er0VarA : er0.f;
    }
}
