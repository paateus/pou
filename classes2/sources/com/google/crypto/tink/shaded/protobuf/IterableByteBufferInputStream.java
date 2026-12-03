package com.google.crypto.tink.shaded.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class IterableByteBufferInputStream extends InputStream {
    public Iterator a;
    public ByteBuffer b;
    public int c = 0;
    public int d;
    public int e;
    public boolean f;
    public byte[] g;
    public int h;
    public long i;

    public IterableByteBufferInputStream(Iterable iterable) {
        this.a = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.c++;
        }
        this.d = -1;
        if (a()) {
            return;
        }
        this.b = Internal.e;
        this.d = 0;
        this.e = 0;
        this.i = 0L;
    }

    public final boolean a() {
        ByteBuffer byteBuffer;
        do {
            this.d++;
            if (!this.a.hasNext()) {
                return false;
            }
            byteBuffer = (ByteBuffer) this.a.next();
            this.b = byteBuffer;
        } while (!byteBuffer.hasRemaining());
        this.e = this.b.position();
        if (this.b.hasArray()) {
            this.f = true;
            this.g = this.b.array();
            this.h = this.b.arrayOffset();
        } else {
            this.f = false;
            this.i = UnsafeUtil.k(this.b);
            this.g = null;
        }
        return true;
    }

    public final void b(int i) {
        int i2 = this.e + i;
        this.e = i2;
        if (i2 == this.b.limit()) {
            a();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (this.d == this.c) {
            return -1;
        }
        int iLimit = this.b.limit();
        int i3 = this.e;
        int i4 = iLimit - i3;
        if (i2 > i4) {
            i2 = i4;
        }
        if (this.f) {
            System.arraycopy(this.g, i3 + this.h, bArr, i, i2);
            b(i2);
            return i2;
        }
        int iPosition = this.b.position();
        Java8Compatibility.c(this.b, this.e);
        this.b.get(bArr, i, i2);
        Java8Compatibility.c(this.b, iPosition);
        b(i2);
        return i2;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.d == this.c) {
            return -1;
        }
        if (this.f) {
            int i = this.g[this.e + this.h] & 255;
            b(1);
            return i;
        }
        int iX = UnsafeUtil.x(this.e + this.i) & 255;
        b(1);
        return iX;
    }
}
