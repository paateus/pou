package com.google.protobuf.kotlin;

import com.google.protobuf.ByteString;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ByteStringsKt {
    public static final byte get(ByteString byteString, int i) {
        byteString.getClass();
        return byteString.byteAt(i);
    }

    public static final boolean isNotEmpty(ByteString byteString) {
        byteString.getClass();
        return !byteString.isEmpty();
    }

    public static final ByteString plus(ByteString byteString, ByteString byteString2) {
        byteString.getClass();
        byteString2.getClass();
        ByteString byteStringConcat = byteString.concat(byteString2);
        byteStringConcat.getClass();
        return byteStringConcat;
    }

    public static final ByteString toByteString(byte[] bArr) {
        bArr.getClass();
        ByteString byteStringCopyFrom = ByteString.copyFrom(bArr);
        byteStringCopyFrom.getClass();
        return byteStringCopyFrom;
    }

    public static final ByteString toByteStringUtf8(String str) {
        str.getClass();
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(str);
        byteStringCopyFromUtf8.getClass();
        return byteStringCopyFromUtf8;
    }

    public static final ByteString toByteString(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        ByteString byteStringCopyFrom = ByteString.copyFrom(byteBuffer);
        byteStringCopyFrom.getClass();
        return byteStringCopyFrom;
    }
}
