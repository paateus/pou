package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.ArrayDecoders;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
interface Schema<T> {
    void a(Object obj, Object obj2);

    void b(Object obj);

    boolean c(Object obj);

    boolean d(Object obj, Object obj2);

    int e(Object obj);

    Object f();

    int g(Object obj);

    void h(Object obj, byte[] bArr, int i, int i2, ArrayDecoders.Registers registers);

    void i(Object obj, Writer writer);

    void j(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite);
}
