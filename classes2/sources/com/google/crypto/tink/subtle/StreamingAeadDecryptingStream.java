package com.google.crypto.tink.subtle;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class StreamingAeadDecryptingStream extends FilterInputStream {
    public final ByteBuffer a;
    public final ByteBuffer b;
    public final int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final byte[] h;
    public int i;
    public final StreamSegmentDecrypter j;
    public final int k;
    public final int l;

    public StreamingAeadDecryptingStream(NonceBasedStreamingAead nonceBasedStreamingAead, InputStream inputStream, byte[] bArr) {
        super(inputStream);
        this.j = nonceBasedStreamingAead.i();
        this.c = nonceBasedStreamingAead.g();
        this.h = Arrays.copyOf(bArr, bArr.length);
        int iF = nonceBasedStreamingAead.f();
        this.k = iF;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iF + 1);
        this.a = byteBufferAllocate;
        d(byteBufferAllocate).limit(0);
        this.l = iF - nonceBasedStreamingAead.d();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(nonceBasedStreamingAead.h() + 16);
        this.b = byteBufferAllocate2;
        d(byteBufferAllocate2).limit(0);
        this.d = false;
        this.e = false;
        this.f = false;
        this.i = 0;
        this.g = false;
    }

    public final void a() throws IOException {
        byte b;
        while (!this.e && this.a.remaining() > 0) {
            int i = ((FilterInputStream) this).in.read(this.a.array(), this.a.position(), this.a.remaining());
            if (i > 0) {
                d(this.a).position(d(this.a).position() + i);
            } else {
                if (i != -1) {
                    if (i == 0) {
                        uq0.a("Could not read bytes from the ciphertext stream");
                        return;
                    } else {
                        uq0.a("Unexpected return value from in.read");
                        return;
                    }
                }
                this.e = true;
            }
        }
        if (this.e) {
            b = 0;
        } else {
            ByteBuffer byteBuffer = this.a;
            b = byteBuffer.get(d(byteBuffer).position() - 1);
            d(this.a).position(d(this.a).position() - 1);
        }
        d(this.a).flip();
        d(this.b).clear();
        try {
            this.j.b(this.a, this.i, this.e, this.b);
            this.i++;
            d(this.b).flip();
            d(this.a).clear();
            if (this.e) {
                return;
            }
            d(this.a).clear();
            d(this.a).limit(this.k + 1);
            this.a.put(b);
        } catch (GeneralSecurityException e) {
            c();
            throw new IOException(e.getMessage() + "\n" + toString() + "\nsegmentNr:" + this.i + " endOfCiphertext:" + this.e, e);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return this.b.remaining();
    }

    public final void b() throws IOException {
        if (this.d) {
            c();
            uq0.a("Decryption failed.");
            return;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.c);
        while (byteBufferAllocate.remaining() > 0) {
            int i = ((FilterInputStream) this).in.read(byteBufferAllocate.array(), d(byteBufferAllocate).position(), byteBufferAllocate.remaining());
            if (i < 0) {
                c();
                uq0.a("Ciphertext is too short");
                return;
            } else {
                if (i == 0) {
                    uq0.a("Could not read bytes from the ciphertext stream");
                    return;
                }
                d(byteBufferAllocate).position(d(byteBufferAllocate).position() + i);
            }
        }
        d(byteBufferAllocate).flip();
        try {
            this.j.a(byteBufferAllocate, this.h);
            this.d = true;
        } catch (GeneralSecurityException e) {
            throw new IOException(e);
        }
    }

    public final void c() {
        this.g = true;
        d(this.b).limit(0);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        try {
            if (this.g) {
                throw new IOException("Decryption failed.");
            }
            if (!this.d) {
                b();
                d(this.a).clear();
                d(this.a).limit(this.l + 1);
            }
            if (this.f) {
                return -1;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                if (this.b.remaining() == 0) {
                    if (this.e) {
                        this.f = true;
                        break;
                    }
                    a();
                }
                int iMin = Math.min(this.b.remaining(), i2 - i3);
                this.b.get(bArr, i3 + i, iMin);
                i3 += iMin;
            }
            if (i3 == 0 && this.f) {
                return -1;
            }
            return i3;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        int i;
        long j2 = this.k;
        if (j <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j2, j);
        byte[] bArr = new byte[iMin];
        long j3 = j;
        while (j3 > 0 && (i = read(bArr, 0, (int) Math.min(iMin, j3))) > 0) {
            j3 -= i;
        }
        return j - j3;
    }

    public synchronized String toString() {
        return "StreamingAeadDecryptingStream\nsegmentNr:" + this.i + "\nciphertextSegmentSize:" + this.k + "\nheaderRead:" + this.d + "\nendOfCiphertext:" + this.e + "\nendOfPlaintext:" + this.f + "\ndecryptionErrorOccured:" + this.g + "\nciphertextSgement position:" + this.a.position() + " limit:" + this.a.limit() + "\nplaintextSegment position:" + this.b.position() + " limit:" + this.b.limit();
    }

    public static Buffer d(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        byte[] bArr = new byte[1];
        int i = read(bArr, 0, 1);
        if (i == 1) {
            return bArr[0] & 255;
        }
        if (i == -1) {
            return i;
        }
        uq0.a("Reading failed");
        return 0;
    }
}
