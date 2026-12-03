package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.subtle.RewindableReadableByteChannel;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class ReadableByteChannelDecrypter implements ReadableByteChannel {
    public RewindableReadableByteChannel c;
    public byte[] e;
    public ReadableByteChannel a = null;
    public ReadableByteChannel b = null;
    public Deque d = new ArrayDeque();

    public ReadableByteChannelDecrypter(List list, ReadableByteChannel readableByteChannel, byte[] bArr) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.d.add((StreamingAead) it.next());
        }
        this.c = new RewindableReadableByteChannel(readableByteChannel);
        this.e = (byte[]) bArr.clone();
    }

    public final synchronized ReadableByteChannel a() {
        while (!this.d.isEmpty()) {
            try {
            } catch (GeneralSecurityException unused) {
                this.c.b();
            }
        }
        throw new IOException("No matching key found for the ciphertext in the stream.");
        return ((StreamingAead) this.d.removeFirst()).a(this.c, this.e);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.c.close();
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        return this.c.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() == 0) {
            return 0;
        }
        ReadableByteChannel readableByteChannel = this.b;
        if (readableByteChannel != null) {
            return readableByteChannel.read(byteBuffer);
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
                this.c.a();
                return i;
            } catch (IOException unused) {
                this.c.b();
                this.a = a();
            }
        }
    }
}
