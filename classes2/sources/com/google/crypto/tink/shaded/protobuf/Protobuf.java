package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class Protobuf {
    public static final Protobuf c = new Protobuf();
    public static boolean d = false;
    public final ConcurrentMap b = new ConcurrentHashMap();
    public final SchemaFactory a = new ManifestSchemaFactory();

    private Protobuf() {
    }

    public static Protobuf a() {
        return c;
    }

    public Schema b(Class cls, Schema schema) {
        Internal.b(cls, "messageType");
        Internal.b(schema, "schema");
        return (Schema) this.b.putIfAbsent(cls, schema);
    }

    public Schema c(Class cls) {
        Schema schemaB;
        Internal.b(cls, "messageType");
        Schema schemaA = (Schema) this.b.get(cls);
        return (schemaA != null || (schemaB = b(cls, (schemaA = this.a.a(cls)))) == null) ? schemaA : schemaB;
    }

    public Schema d(Object obj) {
        return c(obj.getClass());
    }

    public void e(Object obj, Writer writer) {
        d(obj).i(obj, writer);
    }
}
