package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class ExtensionSchemas {
    public static final ExtensionSchema a = new ExtensionSchemaLite();
    public static final ExtensionSchema b = c();

    private ExtensionSchemas() {
    }

    public static ExtensionSchema a() {
        ExtensionSchema extensionSchema = b;
        if (extensionSchema != null) {
            return extensionSchema;
        }
        t72.a("Protobuf runtime is not correctly loaded.");
        return null;
    }

    public static ExtensionSchema b() {
        return a;
    }

    public static ExtensionSchema c() {
        if (Protobuf.d) {
            return null;
        }
        try {
            return (ExtensionSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
