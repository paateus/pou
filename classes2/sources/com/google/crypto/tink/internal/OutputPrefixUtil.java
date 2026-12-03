package com.google.crypto.tink.internal;

import com.google.crypto.tink.util.Bytes;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class OutputPrefixUtil {
    public static final Bytes a = Bytes.a(new byte[0]);

    private OutputPrefixUtil() {
    }

    public static final Bytes a(int i) {
        return Bytes.a(ByteBuffer.allocate(5).put((byte) 0).putInt(i).array());
    }

    public static final Bytes b(int i) {
        return Bytes.a(ByteBuffer.allocate(5).put((byte) 1).putInt(i).array());
    }
}
