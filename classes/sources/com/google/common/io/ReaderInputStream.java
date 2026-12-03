package com.google.common.io;

import com.google.common.base.Preconditions;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class ReaderInputStream extends InputStream {
    public final Reader a;
    public final CharsetEncoder b;
    public final byte[] c;
    public CharBuffer d;
    public ByteBuffer e;
    public boolean f;
    public boolean g;
    public boolean h;

    public ReaderInputStream(Reader reader, CharsetEncoder charsetEncoder, int i) {
        this.c = new byte[1];
        this.a = (Reader) Preconditions.r(reader);
        this.b = (CharsetEncoder) Preconditions.r(charsetEncoder);
        Preconditions.g(i > 0, "bufferSize must be positive: %s", i);
        charsetEncoder.reset();
        CharBuffer charBufferAllocate = CharBuffer.allocate(i);
        this.d = charBufferAllocate;
        Java8Compatibility.b(charBufferAllocate);
        this.e = ByteBuffer.allocate(i);
    }

    public static int a(Buffer buffer) {
        return buffer.capacity() - buffer.limit();
    }

    public static CharBuffer c(CharBuffer charBuffer) {
        CharBuffer charBufferWrap = CharBuffer.wrap(Arrays.copyOf(charBuffer.array(), charBuffer.capacity() * 2));
        Java8Compatibility.d(charBufferWrap, charBuffer.position());
        Java8Compatibility.c(charBufferWrap, charBuffer.limit());
        return charBufferWrap;
    }

    public final int b(byte[] bArr, int i, int i2) {
        int iMin = Math.min(i2, this.e.remaining());
        this.e.get(bArr, i, iMin);
        return iMin;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public final void d() throws IOException {
        if (a(this.d) == 0) {
            int iPosition = this.d.position();
            CharBuffer charBuffer = this.d;
            if (iPosition > 0) {
                Java8Compatibility.b(charBuffer.compact());
            } else {
                this.d = c(charBuffer);
            }
        }
        int iLimit = this.d.limit();
        int i = this.a.read(this.d.array(), iLimit, a(this.d));
        if (i == -1) {
            this.f = true;
        } else {
            Java8Compatibility.c(this.d, iLimit + i);
        }
    }

    public final void e(boolean z) {
        Java8Compatibility.b(this.e);
        if (z && this.e.remaining() == 0) {
            this.e = ByteBuffer.allocate(this.e.capacity() * 2);
        } else {
            this.g = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r2 <= 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        return -1;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int read(byte[] bArr, int i, int i2) throws IOException {
        CoderResult coderResultFlush;
        Preconditions.w(i, i + i2, bArr.length);
        if (i2 == 0) {
            return 0;
        }
        boolean z = this.f;
        int iB = 0;
        while (true) {
            if (this.g) {
                iB += b(bArr, i + iB, i2 - iB);
                if (iB == i2 || this.h) {
                    break;
                }
                this.g = false;
                Java8Compatibility.a(this.e);
            }
            while (true) {
                if (this.h) {
                    coderResultFlush = CoderResult.UNDERFLOW;
                } else {
                    CharsetEncoder charsetEncoder = this.b;
                    coderResultFlush = z ? charsetEncoder.flush(this.e) : charsetEncoder.encode(this.d, this.e, this.f);
                }
                if (coderResultFlush.isOverflow()) {
                    e(true);
                    break;
                }
                if (coderResultFlush.isUnderflow()) {
                    if (z) {
                        this.h = true;
                        e(false);
                        break;
                    }
                    if (this.f) {
                        z = true;
                    } else {
                        d();
                    }
                } else if (coderResultFlush.isError()) {
                    coderResultFlush.throwException();
                    return 0;
                }
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReaderInputStream(Reader reader, Charset charset, int i) {
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this(reader, charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction), i);
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.c) == 1) {
            return UnsignedBytes.c(this.c[0]);
        }
        return -1;
    }
}
