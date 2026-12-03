package com.google.crypto.tink.subtle;

import defpackage.cr2;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.WritableByteChannel;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class StreamingAeadEncryptingChannel implements WritableByteChannel {
    public WritableByteChannel a;
    public StreamSegmentEncrypter b;
    public ByteBuffer c;
    public ByteBuffer d;
    public int e;
    public boolean f;

    public final int a(WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        int iWrite = writableByteChannel.write(byteBuffer);
        if (iWrite >= 0 && iWrite <= iRemaining) {
            if (byteBuffer.remaining() == iRemaining - iWrite) {
                return iWrite;
            }
            cr2.a("Unexpected state after of src after writing to dst:  src.remaining() = ", byteBuffer.remaining(), " != r - n = ", iRemaining, " - ", iWrite);
            return 0;
        }
        throw new IOException("Invalid return value from dst.write: n = " + iWrite + ", r = " + iRemaining);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        WritableByteChannel writableByteChannel;
        if (this.f) {
            while (this.d.remaining() > 0) {
                if (a(this.a, this.d) <= 0) {
                    throw new IOException("Failed to write ciphertext before closing");
                }
            }
            try {
                this.d.clear();
                this.c.flip();
                this.b.a(this.c, true, this.d);
                this.d.flip();
                do {
                    int iRemaining = this.d.remaining();
                    writableByteChannel = this.a;
                    if (iRemaining <= 0) {
                        writableByteChannel.close();
                        this.f = false;
                        return;
                    }
                } while (a(writableByteChannel, this.d) > 0);
                throw new IOException("Failed to write ciphertext before closing");
            } catch (GeneralSecurityException e) {
                throw new IOException(e);
            }
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f;
    }

    @Override // java.nio.channels.WritableByteChannel
    public synchronized int write(ByteBuffer byteBuffer) {
        try {
            if (!this.f) {
                throw new ClosedChannelException();
            }
            if (this.d.remaining() > 0) {
                a(this.a, this.d);
            }
            int iPosition = byteBuffer.position();
            while (byteBuffer.remaining() > this.c.remaining()) {
                if (this.d.remaining() > 0) {
                    return byteBuffer.position() - iPosition;
                }
                int iRemaining = this.c.remaining();
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBufferSlice.limit(iRemaining);
                byteBuffer.position(byteBuffer.position() + iRemaining);
                try {
                    this.c.flip();
                    this.d.clear();
                    int iRemaining2 = byteBufferSlice.remaining();
                    StreamSegmentEncrypter streamSegmentEncrypter = this.b;
                    if (iRemaining2 != 0) {
                        streamSegmentEncrypter.b(this.c, byteBufferSlice, false, this.d);
                    } else {
                        streamSegmentEncrypter.a(this.c, false, this.d);
                    }
                    this.d.flip();
                    a(this.a, this.d);
                    this.c.clear();
                    this.c.limit(this.e);
                } catch (GeneralSecurityException e) {
                    throw new IOException(e);
                }
            }
            this.c.put(byteBuffer);
            return byteBuffer.position() - iPosition;
        } catch (Throwable th) {
            throw th;
        }
    }
}
