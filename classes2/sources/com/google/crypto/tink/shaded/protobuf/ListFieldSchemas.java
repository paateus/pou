package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class ListFieldSchemas {
    public static final ListFieldSchema a = c();
    public static final ListFieldSchema b = new ListFieldSchemaLite();

    private ListFieldSchemas() {
    }

    public static ListFieldSchema a() {
        return a;
    }

    public static ListFieldSchema b() {
        return b;
    }

    public static ListFieldSchema c() {
        if (Protobuf.d) {
            return null;
        }
        try {
            return (ListFieldSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
