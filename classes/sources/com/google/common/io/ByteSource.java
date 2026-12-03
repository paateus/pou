package com.google.common.io;

import com.google.common.base.Ascii;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ByteSource {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class AsCharSource extends CharSource {
        public final Charset a;
        public final /* synthetic */ ByteSource b;

        @Override // com.google.common.io.CharSource
        public Reader a() {
            return new InputStreamReader(this.b.a(), this.a);
        }

        public String toString() {
            return this.b.toString() + ".asCharSource(" + this.a + ")";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ConcatenatedByteSource extends ByteSource {
        public final Iterable a;

        @Override // com.google.common.io.ByteSource
        public InputStream a() {
            return new MultiInputStream(this.a.iterator());
        }

        public String toString() {
            return "ByteSource.concat(" + this.a + ")";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class EmptyByteSource extends ByteArrayByteSource {
        public static final EmptyByteSource d = new EmptyByteSource();

        public EmptyByteSource() {
            super(new byte[0]);
        }

        @Override // com.google.common.io.ByteSource.ByteArrayByteSource
        public String toString() {
            return "ByteSource.empty()";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class SlicedByteSource extends ByteSource {
        public final long a;
        public final long b;
        public final /* synthetic */ ByteSource c;

        @Override // com.google.common.io.ByteSource
        public InputStream a() {
            return b(this.c.a());
        }

        public final InputStream b(InputStream inputStream) throws Throwable {
            long j = this.a;
            if (j > 0) {
                try {
                    if (ByteStreams.i(inputStream, j) < this.a) {
                        inputStream.close();
                        return new ByteArrayInputStream(new byte[0]);
                    }
                } finally {
                }
            }
            return ByteStreams.d(inputStream, this.b);
        }

        public String toString() {
            return this.c.toString() + ".slice(" + this.a + ", " + this.b + ")";
        }
    }

    public abstract InputStream a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ByteArrayByteSource extends ByteSource {
        public final byte[] a;
        public final int b;
        public final int c;

        public ByteArrayByteSource(byte[] bArr, int i, int i2) {
            this.a = bArr;
            this.b = i;
            this.c = i2;
        }

        @Override // com.google.common.io.ByteSource
        public InputStream a() {
            return new ByteArrayInputStream(this.a, this.b, this.c);
        }

        public String toString() {
            return "ByteSource.wrap(" + Ascii.g(BaseEncoding.a().i(this.a, this.b, this.c), 30, "...") + ")";
        }

        public ByteArrayByteSource(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }
    }
}
