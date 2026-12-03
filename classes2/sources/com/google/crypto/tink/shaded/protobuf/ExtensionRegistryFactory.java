package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class ExtensionRegistryFactory {
    public static final Class a = c();

    public static ExtensionRegistryLite a() {
        ExtensionRegistryLite extensionRegistryLiteB = b("getEmptyRegistry");
        return extensionRegistryLiteB != null ? extensionRegistryLiteB : ExtensionRegistryLite.c;
    }

    public static final ExtensionRegistryLite b(String str) {
        Class cls = a;
        if (cls == null) {
            return null;
        }
        try {
            return (ExtensionRegistryLite) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Class c() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
