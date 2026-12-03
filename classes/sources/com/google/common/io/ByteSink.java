package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ByteSink {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class AsCharSink extends CharSink {
        public final Charset a;
        public final /* synthetic */ ByteSink b;

        @Override // com.google.common.io.CharSink
        public Writer a() {
            return new OutputStreamWriter(this.b.a(), this.a);
        }

        public String toString() {
            return this.b.toString() + ".asCharSink(" + this.a + ")";
        }
    }

    public abstract OutputStream a();

    public void b(byte[] bArr) throws Throwable {
        Preconditions.r(bArr);
        try {
            OutputStream outputStream = (OutputStream) Closer.a().b(a());
            outputStream.write(bArr);
            outputStream.flush();
        } finally {
        }
    }
}
