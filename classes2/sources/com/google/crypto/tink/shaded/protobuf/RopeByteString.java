package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class RopeByteString extends ByteString {
    public static final int[] j = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    public final int e;
    public final ByteString f;
    public final ByteString g;
    public final int h;
    public final int i;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Balancer {
        public final ArrayDeque a;

        private Balancer() {
            this.a = new ArrayDeque();
        }

        public final ByteString b(ByteString byteString, ByteString byteString2) {
            c(byteString);
            c(byteString2);
            ByteString ropeByteString = (ByteString) this.a.pop();
            while (!this.a.isEmpty()) {
                ropeByteString = new RopeByteString((ByteString) this.a.pop(), ropeByteString);
            }
            return ropeByteString;
        }

        public final void c(ByteString byteString) {
            if (byteString.z()) {
                e(byteString);
            } else {
                if (!(byteString instanceof RopeByteString)) {
                    on.a("Has a new type of ByteString been created? Found ", byteString.getClass());
                    return;
                }
                RopeByteString ropeByteString = (RopeByteString) byteString;
                c(ropeByteString.f);
                c(ropeByteString.g);
            }
        }

        public final int d(int i) {
            int iBinarySearch = Arrays.binarySearch(RopeByteString.j, i);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        public final void e(ByteString byteString) {
            int iD = d(byteString.size());
            int iG0 = RopeByteString.g0(iD + 1);
            if (this.a.isEmpty() || ((ByteString) this.a.peek()).size() >= iG0) {
                this.a.push(byteString);
                return;
            }
            int iG02 = RopeByteString.g0(iD);
            ByteString ropeByteString = (ByteString) this.a.pop();
            while (true) {
                if (this.a.isEmpty() || ((ByteString) this.a.peek()).size() >= iG02) {
                    break;
                } else {
                    ropeByteString = new RopeByteString((ByteString) this.a.pop(), ropeByteString);
                }
            }
            RopeByteString ropeByteString2 = new RopeByteString(ropeByteString, byteString);
            while (!this.a.isEmpty()) {
                if (((ByteString) this.a.peek()).size() >= RopeByteString.g0(d(ropeByteString2.size()) + 1)) {
                    break;
                } else {
                    ropeByteString2 = new RopeByteString((ByteString) this.a.pop(), ropeByteString2);
                }
            }
            this.a.push(ropeByteString2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class PieceIterator implements Iterator<ByteString.LeafByteString> {
        public final ArrayDeque a;
        public ByteString.LeafByteString b;

        public PieceIterator(ByteString byteString) {
            if (!(byteString instanceof RopeByteString)) {
                this.a = null;
                this.b = (ByteString.LeafByteString) byteString;
                return;
            }
            RopeByteString ropeByteString = (RopeByteString) byteString;
            ArrayDeque arrayDeque = new ArrayDeque(ropeByteString.x());
            this.a = arrayDeque;
            arrayDeque.push(ropeByteString);
            this.b = a(ropeByteString.f);
        }

        public final ByteString.LeafByteString a(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.a.push(ropeByteString);
                byteString = ropeByteString.f;
            }
            return (ByteString.LeafByteString) byteString;
        }

        public final ByteString.LeafByteString b() {
            ByteString.LeafByteString leafByteStringA;
            do {
                ArrayDeque arrayDeque = this.a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByteStringA = a(((RopeByteString) this.a.pop()).g);
            } while (leafByteStringA.isEmpty());
            return leafByteStringA;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ByteString.LeafByteString next() {
            ByteString.LeafByteString leafByteString = this.b;
            if (leafByteString != null) {
                this.b = b();
                return leafByteString;
            }
            nl3.a();
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public RopeByteString(ByteString byteString, ByteString byteString2) {
        this.f = byteString;
        this.g = byteString2;
        int size = byteString.size();
        this.h = size;
        this.e = size + byteString2.size();
        this.i = Math.max(byteString.x(), byteString2.x()) + 1;
    }

    public static ByteString d0(ByteString byteString, ByteString byteString2) {
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString.size() + byteString2.size();
        if (size < 128) {
            return e0(byteString, byteString2);
        }
        if (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            if (ropeByteString.g.size() + byteString2.size() < 128) {
                return new RopeByteString(ropeByteString.f, e0(ropeByteString.g, byteString2));
            }
            if (ropeByteString.f.x() > ropeByteString.g.x() && ropeByteString.x() > byteString2.x()) {
                return new RopeByteString(ropeByteString.f, new RopeByteString(ropeByteString.g, byteString2));
            }
        }
        return size >= g0(Math.max(byteString.x(), byteString2.x()) + 1) ? new RopeByteString(byteString, byteString2) : new Balancer().b(byteString, byteString2);
    }

    public static ByteString e0(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.v(bArr, 0, 0, size);
        byteString2.v(bArr, 0, size, size2);
        return ByteString.V(bArr);
    }

    public static int g0(int i) {
        int[] iArr = j;
        if (i >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean B() {
        int iH = this.f.H(0, 0, this.h);
        ByteString byteString = this.g;
        return byteString.H(iH, 0, byteString.size()) == 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString, java.lang.Iterable
    /* renamed from: C */
    public ByteString.ByteIterator iterator() {
        return new ByteString.AbstractByteIterator() { // from class: com.google.crypto.tink.shaded.protobuf.RopeByteString.1
            public final PieceIterator a;
            public ByteString.ByteIterator b = c();

            {
                this.a = new PieceIterator(RopeByteString.this);
            }

            public final ByteString.ByteIterator c() {
                if (this.a.hasNext()) {
                    return this.a.next().iterator();
                }
                return null;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b != null;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.ByteString.ByteIterator
            public byte nextByte() {
                ByteString.ByteIterator byteIterator = this.b;
                if (byteIterator == null) {
                    nl3.a();
                    return (byte) 0;
                }
                byte bNextByte = byteIterator.nextByte();
                if (!this.b.hasNext()) {
                    this.b = c();
                }
                return bNextByte;
            }
        };
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public CodedInputStream E() {
        return CodedInputStream.j(b0(), true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int F(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.h;
        if (i4 <= i5) {
            return this.f.F(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.g.F(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.g.F(this.f.F(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int H(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.h;
        if (i4 <= i5) {
            return this.f.H(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.g.H(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.g.H(this.f.H(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public ByteString K(int i, int i2) {
        int iG = ByteString.g(i, i2, this.e);
        if (iG == 0) {
            return ByteString.b;
        }
        if (iG == this.e) {
            return this;
        }
        int i3 = this.h;
        return i2 <= i3 ? this.f.K(i, i2) : i >= i3 ? this.g.K(i - i3, i2 - i3) : new RopeByteString(this.f.J(i), this.g.K(0, i2 - this.h));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public String R(Charset charset) {
        return new String(L(), charset);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void X(ByteOutput byteOutput) {
        this.f.X(byteOutput);
        this.g.X(byteOutput);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void Y(ByteOutput byteOutput) {
        this.g.Y(byteOutput);
        this.f.Y(byteOutput);
    }

    public List b0() {
        ArrayList arrayList = new ArrayList();
        PieceIterator pieceIterator = new PieceIterator(this);
        while (pieceIterator.hasNext()) {
            arrayList.add(pieceIterator.next().c());
        }
        return arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public ByteBuffer c() {
        return ByteBuffer.wrap(L()).asReadOnlyBuffer();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public byte e(int i) {
        ByteString.f(i, this.e);
        return y(i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.e != byteString.size()) {
            return false;
        }
        if (this.e == 0) {
            return true;
        }
        int I = I();
        int I2 = byteString.I();
        if (I == 0 || I2 == 0 || I == I2) {
            return f0(byteString);
        }
        return false;
    }

    public final boolean f0(ByteString byteString) {
        PieceIterator pieceIterator = new PieceIterator(this);
        ByteString.LeafByteString next = pieceIterator.next();
        PieceIterator pieceIterator2 = new PieceIterator(byteString);
        ByteString.LeafByteString next2 = pieceIterator2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = next.size() - i;
            int size2 = next2.size() - i2;
            int iMin = Math.min(size, size2);
            if (!(i == 0 ? next.Z(next2, i2, iMin) : next2.Z(next, i, iMin))) {
                return false;
            }
            i3 += iMin;
            int i4 = this.e;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                zr3.a();
                return false;
            }
            if (iMin == size) {
                i = 0;
                next = pieceIterator.next();
            } else {
                i += iMin;
                next = next;
            }
            if (iMin == size2) {
                next2 = pieceIterator2.next();
                i2 = 0;
            } else {
                i2 += iMin;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int size() {
        return this.e;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void w(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.h;
        if (i4 <= i5) {
            this.f.w(bArr, i, i2, i3);
        } else {
            if (i >= i5) {
                this.g.w(bArr, i - i5, i2, i3);
                return;
            }
            int i6 = i5 - i;
            this.f.w(bArr, i, i2, i6);
            this.g.w(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    public Object writeReplace() {
        return ByteString.V(L());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int x() {
        return this.i;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public byte y(int i) {
        int i2 = this.h;
        return i < i2 ? this.f.y(i) : this.g.y(i - i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean z() {
        return this.e >= g0(this.i);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class RopeInputStream extends InputStream {
        public PieceIterator a;
        public ByteString.LeafByteString b;
        public int c;
        public int d;
        public int e;
        public int f;
        public final /* synthetic */ RopeByteString g;

        public final void a() {
            if (this.b != null) {
                int i = this.d;
                int i2 = this.c;
                if (i == i2) {
                    this.e += i2;
                    this.d = 0;
                    if (!this.a.hasNext()) {
                        this.b = null;
                        this.c = 0;
                    } else {
                        ByteString.LeafByteString next = this.a.next();
                        this.b = next;
                        this.c = next.size();
                    }
                }
            }
        }

        @Override // java.io.InputStream
        public int available() {
            return b();
        }

        public final int b() {
            return this.g.size() - (this.e + this.d);
        }

        public final void c() {
            PieceIterator pieceIterator = new PieceIterator(this.g);
            this.a = pieceIterator;
            ByteString.LeafByteString next = pieceIterator.next();
            this.b = next;
            this.c = next.size();
            this.d = 0;
            this.e = 0;
        }

        public final int d(byte[] bArr, int i, int i2) {
            int i3 = i2;
            while (i3 > 0) {
                a();
                if (this.b == null) {
                    break;
                }
                int iMin = Math.min(this.c - this.d, i3);
                if (bArr != null) {
                    this.b.v(bArr, this.d, i, iMin);
                    i += iMin;
                }
                this.d += iMin;
                i3 -= iMin;
            }
            return i2 - i3;
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            this.f = this.e + this.d;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            bArr.getClass();
            if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            int iD = d(bArr, i, i2);
            if (iD != 0 || (i2 <= 0 && b() != 0)) {
                return iD;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            c();
            d(null, 0, this.f);
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (j < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j > 2147483647L) {
                j = 2147483647L;
            }
            return d(null, 0, (int) j);
        }

        @Override // java.io.InputStream
        public int read() {
            a();
            ByteString.LeafByteString leafByteString = this.b;
            if (leafByteString == null) {
                return -1;
            }
            int i = this.d;
            this.d = i + 1;
            return leafByteString.e(i) & 255;
        }
    }
}
