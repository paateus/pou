package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.StreamingAead;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class SeekableByteChannelDecrypter implements SeekableByteChannel {
    public SeekableByteChannel c;
    public long d;
    public long e;
    public byte[] g;
    public SeekableByteChannel a = null;
    public SeekableByteChannel b = null;
    public Deque f = new ArrayDeque();

    public SeekableByteChannelDecrypter(List list, SeekableByteChannel seekableByteChannel, byte[] bArr) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f.add((StreamingAead) it.next());
        }
        this.c = seekableByteChannel;
        this.d = -1L;
        this.e = seekableByteChannel.position();
        this.g = (byte[]) bArr.clone();
    }

    public final synchronized SeekableByteChannel a() {
        SeekableByteChannel seekableByteChannelB;
        while (!this.f.isEmpty()) {
            this.c.position(this.e);
            try {
                seekableByteChannelB = ((StreamingAead) this.f.removeFirst()).b(this.c, this.g);
                long j = this.d;
                if (j >= 0) {
                    seekableByteChannelB.position(j);
                }
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new IOException("No matching key found for the ciphertext in the stream.");
        return seekableByteChannelB;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.c.close();
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        return this.c.isOpen();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized SeekableByteChannel position(long j) {
        try {
            SeekableByteChannel seekableByteChannel = this.b;
            if (seekableByteChannel != null) {
                seekableByteChannel.position(j);
            } else {
                if (j < 0) {
                    throw new IllegalArgumentException("Position must be non-negative");
                }
                this.d = j;
                SeekableByteChannel seekableByteChannel2 = this.a;
                if (seekableByteChannel2 != null) {
                    seekableByteChannel2.position(j);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() == 0) {
            return 0;
        }
        SeekableByteChannel seekableByteChannel = this.b;
        if (seekableByteChannel != null) {
            return seekableByteChannel.read(byteBuffer);
        }
        if (this.a == null) {
            this.a = a();
        }
        while (true) {
            try {
                int i = this.a.read(byteBuffer);
                if (i == 0) {
                    return 0;
                }
                this.b = this.a;
                this.a = null;
                return i;
            } catch (IOException unused) {
                this.a = a();
            }
        }
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized long size() {
        SeekableByteChannel seekableByteChannel;
        seekableByteChannel = this.b;
        if (seekableByteChannel == null) {
            throw new IOException("Cannot determine size before first read()-call.");
        }
        return seekableByteChannel.size();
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
    public synchronized long position() {
        SeekableByteChannel seekableByteChannel = this.b;
        if (seekableByteChannel != null) {
            return seekableByteChannel.position();
        }
        return this.d;
    }
}
