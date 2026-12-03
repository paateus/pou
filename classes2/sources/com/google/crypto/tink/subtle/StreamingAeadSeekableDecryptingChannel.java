package com.google.crypto.tink.subtle;

import defpackage.cr2;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class StreamingAeadSeekableDecryptingChannel implements SeekableByteChannel {
    public final SeekableByteChannel a;
    public final ByteBuffer b;
    public final ByteBuffer c;
    public final ByteBuffer d;
    public final long e;
    public final int f;
    public final int g;
    public final byte[] h;
    public final StreamSegmentDecrypter i;
    public long j;
    public long k;
    public boolean l;
    public boolean m;
    public int n;
    public boolean o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;

    public StreamingAeadSeekableDecryptingChannel(NonceBasedStreamingAead nonceBasedStreamingAead, SeekableByteChannel seekableByteChannel, byte[] bArr) throws IOException {
        this.i = nonceBasedStreamingAead.i();
        this.a = seekableByteChannel;
        this.d = ByteBuffer.allocate(nonceBasedStreamingAead.g());
        int iF = nonceBasedStreamingAead.f();
        this.q = iF;
        this.b = ByteBuffer.allocate(iF);
        int iH = nonceBasedStreamingAead.h();
        this.p = iH;
        this.c = ByteBuffer.allocate(iH + 16);
        this.j = 0L;
        this.l = false;
        this.n = -1;
        this.m = false;
        long size = seekableByteChannel.size();
        this.e = size;
        this.h = Arrays.copyOf(bArr, bArr.length);
        this.o = seekableByteChannel.isOpen();
        int i = (int) (size / iF);
        int i2 = (int) (size % iF);
        int iE = nonceBasedStreamingAead.e();
        if (i2 > 0) {
            this.f = i + 1;
            if (i2 < iE) {
                uq0.a("Invalid ciphertext size");
                throw null;
            }
            this.g = i2;
        } else {
            this.f = i;
            this.g = iF;
        }
        int iD = nonceBasedStreamingAead.d();
        this.r = iD;
        int iG = iD - nonceBasedStreamingAead.g();
        this.s = iG;
        if (iG < 0) {
            uq0.a("Invalid ciphertext offset or header length");
            throw null;
        }
        long j = (this.f * iE) + iD;
        if (j <= size) {
            this.k = size - j;
        } else {
            uq0.a("Ciphertext is too short");
            throw null;
        }
    }

    public final int a(long j) {
        return (int) ((j + this.r) / this.p);
    }

    public final boolean b() {
        return this.j == this.k && this.m && this.n == this.f - 1 && this.c.remaining() == 0;
    }

    public final boolean c(int i) throws IOException {
        int i2;
        if (i < 0 || i >= (i2 = this.f)) {
            uq0.a("Invalid position");
            return false;
        }
        boolean z = i == i2 - 1;
        if (i != this.n) {
            int i3 = this.q;
            long j = i * i3;
            if (z) {
                i3 = this.g;
            }
            if (i == 0) {
                int i4 = this.r;
                i3 -= i4;
                j = i4;
            }
            this.a.position(j);
            this.b.clear();
            this.b.limit(i3);
            this.n = i;
            this.m = false;
        } else if (this.m) {
            return true;
        }
        if (this.b.remaining() > 0) {
            int iRemaining = this.b.remaining();
            int i5 = this.a.read(this.b);
            if (i5 == -1) {
                uq0.a("Unexpected end-of-stream: ciphertextChannel.read(ciphertextSegment) returned -1");
                return false;
            }
            if (i5 != iRemaining - this.b.remaining()) {
                cr2.a("Unexpected return value from ciphertextChannel.read(ciphertextSegment). remainingDataBeforeRead = ", iRemaining, ", ciphertextSegment.remaining() = ", this.b.remaining(), ", but read returned ", i5);
                return false;
            }
        }
        if (this.b.remaining() > 0) {
            return false;
        }
        this.b.flip();
        this.c.clear();
        try {
            this.i.b(this.b, i, z, this.c);
            this.c.flip();
            this.m = true;
            return true;
        } catch (GeneralSecurityException e) {
            this.n = -1;
            throw new IOException("Failed to decrypt", e);
        }
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.a.close();
        this.o = false;
    }

    public final boolean d() throws IOException {
        this.a.position(this.d.position() + this.s);
        int iRemaining = this.d.remaining();
        int i = this.a.read(this.d);
        if (i == -1) {
            uq0.a("Unexpected end-of-stream: ciphertextChannel.read(header) returned -1");
            return false;
        }
        if (i != iRemaining - this.d.remaining()) {
            cr2.a("Unexpected return value from ciphertextChannel.read(header). headerSize = ", iRemaining, ", header.remaining() = ", this.d.remaining(), ", but read returned ", i);
            return false;
        }
        if (this.d.remaining() > 0) {
            return false;
        }
        this.d.flip();
        try {
            this.i.a(this.d, this.h);
            this.l = true;
            return true;
        } catch (GeneralSecurityException e) {
            throw new IOException(e);
        }
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        return this.o;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized long position() {
        return this.j;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer byteBuffer) {
        if (!this.o) {
            throw new ClosedChannelException();
        }
        if (!this.l && !d()) {
            return 0;
        }
        int iPosition = byteBuffer.position();
        while (byteBuffer.remaining() > 0) {
            long j = this.j;
            if (j >= this.k) {
                break;
            }
            int iA = a(j);
            long j2 = this.j;
            if (iA != 0) {
                j2 = (j2 + this.r) % this.p;
            }
            int i = (int) j2;
            if (!c(iA)) {
                break;
            }
            this.c.position(i);
            if (this.c.remaining() <= byteBuffer.remaining()) {
                this.j += this.c.remaining();
                byteBuffer.put(this.c);
            } else {
                int iRemaining = byteBuffer.remaining();
                ByteBuffer byteBufferDuplicate = this.c.duplicate();
                byteBufferDuplicate.limit(byteBufferDuplicate.position() + iRemaining);
                byteBuffer.put(byteBufferDuplicate);
                this.j += iRemaining;
                ByteBuffer byteBuffer2 = this.c;
                byteBuffer2.position(byteBuffer2.position() + iRemaining);
            }
        }
        int iPosition2 = byteBuffer.position() - iPosition;
        if (iPosition2 == 0 && b()) {
            return -1;
        }
        return iPosition2;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long size() {
        return this.k;
    }

    public synchronized String toString() {
        StringBuilder sb;
        String str;
        sb = new StringBuilder();
        try {
            str = "position:" + this.a.position();
        } catch (IOException unused) {
            str = "position: n/a";
        }
        sb.append("StreamingAeadSeekableDecryptingChannel\nciphertextChannel");
        sb.append(str);
        sb.append("\nciphertextChannelSize:");
        sb.append(this.e);
        sb.append("\nplaintextSize:");
        sb.append(this.k);
        sb.append("\nciphertextSegmentSize:");
        sb.append(this.q);
        sb.append("\nnumberOfSegments:");
        sb.append(this.f);
        sb.append("\nheaderRead:");
        sb.append(this.l);
        sb.append("\nplaintextPosition:");
        sb.append(this.j);
        sb.append("\nHeader position:");
        sb.append(this.d.position());
        sb.append(" limit:");
        sb.append(this.d.limit());
        sb.append("\ncurrentSegmentNr:");
        sb.append(this.n);
        sb.append("\nciphertextSgement position:");
        sb.append(this.b.position());
        sb.append(" limit:");
        sb.append(this.b.limit());
        sb.append("\nisCurrentSegmentDecrypted:");
        sb.append(this.m);
        sb.append("\nplaintextSegment position:");
        sb.append(this.c.position());
        sb.append(" limit:");
        sb.append(this.c.limit());
        return sb.toString();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public SeekableByteChannel truncate(long j) {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized SeekableByteChannel position(long j) {
        this.j = j;
        return this;
    }
}
