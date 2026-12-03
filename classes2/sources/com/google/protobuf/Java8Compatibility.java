package com.google.protobuf;

import java.nio.Buffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class Java8Compatibility {
    private Java8Compatibility() {
    }

    public static void a(Buffer buffer) {
        buffer.clear();
    }

    public static void b(Buffer buffer, int i) {
        buffer.limit(i);
    }

    public static void c(Buffer buffer) {
        buffer.mark();
    }

    public static void d(Buffer buffer, int i) {
        buffer.position(i);
    }

    public static void e(Buffer buffer) {
        buffer.reset();
    }
}
