package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractStreamingHasher extends AbstractHasher {
    public final ByteBuffer a;
    public final int b;
    public final int c;

    public AbstractStreamingHasher(int i, int i2) {
        Preconditions.d(i2 % i == 0);
        this.a = ByteBuffer.allocate(i2 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.b = i2;
        this.c = i;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher b(byte b) {
        this.a.put(b);
        m();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher d(byte[] bArr, int i, int i2) {
        return p(ByteBuffer.wrap(bArr, i, i2).order(ByteOrder.LITTLE_ENDIAN));
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher e(int i) {
        this.a.putInt(i);
        m();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher g(long j) {
        this.a.putLong(j);
        m();
        return this;
    }

    @Override // com.google.common.hash.Hasher
    public final HashCode i() {
        l();
        Java8Compatibility.b(this.a);
        if (this.a.remaining() > 0) {
            o(this.a);
            ByteBuffer byteBuffer = this.a;
            Java8Compatibility.d(byteBuffer, byteBuffer.limit());
        }
        return k();
    }

    @Override // com.google.common.hash.AbstractHasher
    public final Hasher j(char c) {
        this.a.putChar(c);
        m();
        return this;
    }

    public abstract HashCode k();

    public final void l() {
        Java8Compatibility.b(this.a);
        while (true) {
            int iRemaining = this.a.remaining();
            int i = this.c;
            ByteBuffer byteBuffer = this.a;
            if (iRemaining < i) {
                byteBuffer.compact();
                return;
            }
            n(byteBuffer);
        }
    }

    public final void m() {
        if (this.a.remaining() < 8) {
            l();
        }
    }

    public abstract void n(ByteBuffer byteBuffer);

    public void o(ByteBuffer byteBuffer) {
        Java8Compatibility.d(byteBuffer, byteBuffer.limit());
        Java8Compatibility.c(byteBuffer, this.c + 7);
        while (true) {
            int iPosition = byteBuffer.position();
            int i = this.c;
            if (iPosition >= i) {
                Java8Compatibility.c(byteBuffer, i);
                Java8Compatibility.b(byteBuffer);
                n(byteBuffer);
                return;
            }
            byteBuffer.putLong(0L);
        }
    }

    public final Hasher p(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.a.remaining()) {
            this.a.put(byteBuffer);
            m();
            return this;
        }
        int iPosition = this.b - this.a.position();
        for (int i = 0; i < iPosition; i++) {
            this.a.put(byteBuffer.get());
        }
        l();
        while (byteBuffer.remaining() >= this.c) {
            n(byteBuffer);
        }
        this.a.put(byteBuffer);
        return this;
    }

    public AbstractStreamingHasher(int i) {
        this(i, i);
    }
}
