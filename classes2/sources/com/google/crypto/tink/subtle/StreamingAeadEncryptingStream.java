package com.google.crypto.tink.subtle;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class StreamingAeadEncryptingStream extends FilterOutputStream {
    public StreamSegmentEncrypter a;
    public int b;
    public ByteBuffer c;
    public ByteBuffer d;
    public boolean e;

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.e) {
            try {
                a(this.c).flip();
                a(this.d).clear();
                this.a.a(this.c, true, this.d);
                a(this.d).flip();
                ((FilterOutputStream) this).out.write(this.d.array(), this.d.position(), this.d.remaining());
                this.e = false;
                super.close();
            } catch (GeneralSecurityException e) {
                throw new IOException("ptBuffer.remaining():" + this.c.remaining() + " ctBuffer.remaining():" + this.d.remaining(), e);
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        try {
            if (!this.e) {
                throw new IOException("Trying to write to closed stream");
            }
            while (true) {
                int iRemaining = this.c.remaining();
                ByteBuffer byteBuffer = this.c;
                if (i2 > iRemaining) {
                    int iRemaining2 = byteBuffer.remaining();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, iRemaining2);
                    i += iRemaining2;
                    i2 -= iRemaining2;
                    try {
                        a(this.c).flip();
                        a(this.d).clear();
                        this.a.b(this.c, byteBufferWrap, false, this.d);
                        a(this.d).flip();
                        ((FilterOutputStream) this).out.write(this.d.array(), a(this.d).position(), this.d.remaining());
                        a(this.c).clear();
                        a(this.c).limit(this.b);
                    } catch (GeneralSecurityException e) {
                        throw new IOException(e);
                    }
                } else {
                    byteBuffer.put(bArr, i, i2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static Buffer a(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) {
        write(new byte[]{(byte) i});
    }
}
