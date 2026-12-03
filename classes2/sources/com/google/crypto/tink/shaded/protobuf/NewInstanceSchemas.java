package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class NewInstanceSchemas {
    public static final NewInstanceSchema a = c();
    public static final NewInstanceSchema b = new NewInstanceSchemaLite();

    private NewInstanceSchemas() {
    }

    public static NewInstanceSchema a() {
        return a;
    }

    public static NewInstanceSchema b() {
        return b;
    }

    public static NewInstanceSchema c() {
        if (Protobuf.d) {
            return null;
        }
        try {
            return (NewInstanceSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
