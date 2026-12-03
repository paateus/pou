package com.google.crypto.tink.subtle;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface StreamSegmentEncrypter {
    void a(ByteBuffer byteBuffer, boolean z, ByteBuffer byteBuffer2);

    void b(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z, ByteBuffer byteBuffer3);
}
