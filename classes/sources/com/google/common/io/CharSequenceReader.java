package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class CharSequenceReader extends Reader {
    public CharSequence a;
    public int b;
    public int c;

    public CharSequenceReader(CharSequence charSequence) {
        this.a = (CharSequence) Preconditions.r(charSequence);
    }

    public final void a() {
        if (this.a != null) {
            return;
        }
        uq0.a("reader closed");
    }

    public final boolean b() {
        return c() > 0;
    }

    public final int c() {
        Objects.requireNonNull(this.a);
        return this.a.length() - this.b;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.a = null;
    }

    @Override // java.io.Reader
    public synchronized void mark(int i) {
        Preconditions.g(i >= 0, "readAheadLimit (%s) may not be negative", i);
        a();
        this.c = this.b;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.lang.Readable
    public synchronized int read(CharBuffer charBuffer) {
        Preconditions.r(charBuffer);
        a();
        Objects.requireNonNull(this.a);
        if (!b()) {
            return -1;
        }
        int iMin = Math.min(charBuffer.remaining(), c());
        for (int i = 0; i < iMin; i++) {
            CharSequence charSequence = this.a;
            int i2 = this.b;
            this.b = i2 + 1;
            charBuffer.put(charSequence.charAt(i2));
        }
        return iMin;
    }

    @Override // java.io.Reader
    public synchronized boolean ready() {
        a();
        return true;
    }

    @Override // java.io.Reader
    public synchronized void reset() {
        a();
        this.b = this.c;
    }

    @Override // java.io.Reader
    public synchronized long skip(long j) {
        int iMin;
        Preconditions.i(j >= 0, "n (%s) may not be negative", j);
        a();
        iMin = (int) Math.min(c(), j);
        this.b += iMin;
        return iMin;
    }

    @Override // java.io.Reader
    public synchronized int read() {
        char cCharAt;
        a();
        Objects.requireNonNull(this.a);
        if (b()) {
            CharSequence charSequence = this.a;
            int i = this.b;
            this.b = i + 1;
            cCharAt = charSequence.charAt(i);
        } else {
            cCharAt = '\uffff';
        }
        return cCharAt;
    }

    @Override // java.io.Reader
    public synchronized int read(char[] cArr, int i, int i2) {
        Preconditions.w(i, i + i2, cArr.length);
        a();
        Objects.requireNonNull(this.a);
        if (!b()) {
            return -1;
        }
        int iMin = Math.min(i2, c());
        for (int i3 = 0; i3 < iMin; i3++) {
            CharSequence charSequence = this.a;
            int i4 = this.b;
            this.b = i4 + 1;
            cArr[i + i3] = charSequence.charAt(i4);
        }
        return iMin;
    }
}
