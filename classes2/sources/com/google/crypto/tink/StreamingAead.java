package com.google.crypto.tink;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface StreamingAead {
    ReadableByteChannel a(ReadableByteChannel readableByteChannel, byte[] bArr);

    SeekableByteChannel b(SeekableByteChannel seekableByteChannel, byte[] bArr);

    InputStream c(InputStream inputStream, byte[] bArr);
}
