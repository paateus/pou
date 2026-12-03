package com.google.crypto.tink.subtle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RewindableReadableByteChannel implements ReadableByteChannel {
    public final ReadableByteChannel a;
    public ByteBuffer b = null;
    public boolean c = true;
    public boolean d = false;

    public RewindableReadableByteChannel(ReadableByteChannel readableByteChannel) {
        this.a = readableByteChannel;
    }

    public synchronized void a() {
        this.c = false;
    }

    public synchronized void b() {
        if (!this.c) {
            throw new IOException("Cannot rewind anymore.");
        }
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
    }

    public final synchronized void c(int i) {
        try {
            if (this.b.capacity() < i) {
                int iPosition = this.b.position();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Math.max(this.b.capacity() * 2, i));
                this.b.rewind();
                byteBufferAllocate.put(this.b);
                byteBufferAllocate.position(iPosition);
                this.b = byteBufferAllocate;
            }
            this.b.limit(i);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.c = false;
        this.d = true;
        this.a.close();
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer byteBuffer) {
        if (this.d) {
            return this.a.read(byteBuffer);
        }
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return 0;
        }
        ByteBuffer byteBuffer2 = this.b;
        if (byteBuffer2 == null) {
            if (!this.c) {
                this.d = true;
                return this.a.read(byteBuffer);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iRemaining);
            this.b = byteBufferAllocate;
            int i = this.a.read(byteBufferAllocate);
            this.b.flip();
            if (i > 0) {
                byteBuffer.put(this.b);
            }
            return i;
        }
        int iRemaining2 = byteBuffer2.remaining();
        ByteBuffer byteBuffer3 = this.b;
        if (iRemaining2 >= iRemaining) {
            int iLimit = byteBuffer3.limit();
            ByteBuffer byteBuffer4 = this.b;
            byteBuffer4.limit(byteBuffer4.position() + iRemaining);
            byteBuffer.put(this.b);
            this.b.limit(iLimit);
            if (!this.c && !this.b.hasRemaining()) {
                this.b = null;
                this.d = true;
            }
            return iRemaining;
        }
        int iRemaining3 = byteBuffer3.remaining();
        int iPosition = this.b.position();
        int iLimit2 = this.b.limit();
        c((iRemaining - iRemaining3) + iLimit2);
        this.b.position(iLimit2);
        int i2 = this.a.read(this.b);
        this.b.flip();
        this.b.position(iPosition);
        byteBuffer.put(this.b);
        if (iRemaining3 == 0 && i2 < 0) {
            return -1;
        }
        int iPosition2 = this.b.position() - iPosition;
        if (!this.c && !this.b.hasRemaining()) {
            this.b = null;
            this.d = true;
        }
        return iPosition2;
    }
}
