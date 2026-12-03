package com.google.crypto.tink;

import com.google.crypto.tink.proto.Keyset;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class BinaryKeysetWriter implements KeysetWriter {
    public final OutputStream a;

    public BinaryKeysetWriter(OutputStream outputStream) {
        this.a = outputStream;
    }

    public static KeysetWriter b(OutputStream outputStream) {
        return new BinaryKeysetWriter(outputStream);
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void a(Keyset keyset) throws IOException {
        try {
            keyset.j(this.a);
        } finally {
            this.a.close();
        }
    }
}
