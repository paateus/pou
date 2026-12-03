package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
public abstract class ByteString implements Iterable<Byte>, Serializable {
    public static final ByteString b = new LiteralByteString(Internal.d);
    public static final ByteArrayCopier c;
    public static final Comparator d;
    private static final long serialVersionUID = 1;
    public int a = 0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class AbstractByteIterator implements ByteIterator {
        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ArraysByteArrayCopier implements ByteArrayCopier {
        private ArraysByteArrayCopier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.ByteArrayCopier
        public byte[] a(byte[] bArr, int i, int i2) {
            return Arrays.copyOfRange(bArr, i, i2 + i);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class BoundedByteString extends LiteralByteString {
        private static final long serialVersionUID = 1;
        public final int f;
        public final int g;

        public BoundedByteString(byte[] bArr, int i, int i2) {
            super(bArr);
            ByteString.g(i, i + i2, bArr.length);
            this.f = i;
            this.g = i2;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString
        public int a0() {
            return this.f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        public byte e(int i) {
            ByteString.f(i, size());
            return this.e[this.f + i];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        public int size() {
            return this.g;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        public void w(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.e, a0() + i, bArr, i2, i3);
        }

        public Object writeReplace() {
            return ByteString.V(L());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        public byte y(int i) {
            return this.e[this.f + i];
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface ByteArrayCopier {
        byte[] a(byte[] bArr, int i, int i2);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface ByteIterator extends Iterator<Byte> {
        byte nextByte();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class CodedBuilder {
        public final CodedOutputStream a;
        public final byte[] b;

        public CodedBuilder(int i) {
            byte[] bArr = new byte[i];
            this.b = bArr;
            this.a = CodedOutputStream.F0(bArr);
        }

        public ByteString a() {
            this.a.F();
            return new LiteralByteString(this.b);
        }

        public CodedOutputStream b() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class LiteralByteString extends LeafByteString {
        private static final long serialVersionUID = 1;
        public final byte[] e;

        public LiteralByteString(byte[] bArr) {
            super();
            bArr.getClass();
            this.e = bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final boolean B() {
            int iA0 = a0();
            return Utf8.u(this.e, iA0, size() + iA0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final CodedInputStream E() {
            return CodedInputStream.n(this.e, a0(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final int F(int i, int i2, int i3) {
            return Internal.i(i, this.e, a0() + i2, i3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final int H(int i, int i2, int i3) {
            int iA0 = a0() + i2;
            return Utf8.w(i, this.e, iA0, i3 + iA0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final ByteString K(int i, int i2) {
            int iG = ByteString.g(i, i2, size());
            return iG == 0 ? ByteString.b : new BoundedByteString(this.e, a0() + i, iG);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final String R(Charset charset) {
            return new String(this.e, a0(), size(), charset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final void X(ByteOutput byteOutput) {
            byteOutput.D(this.e, a0(), size());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString
        public final boolean Z(ByteString byteString, int i, int i2) {
            if (i2 > byteString.size()) {
                ql3.a(i2, size());
                return false;
            }
            int i3 = i + i2;
            if (i3 > byteString.size()) {
                pl3.a(i, i2, byteString.size());
                return false;
            }
            if (!(byteString instanceof LiteralByteString)) {
                return byteString.K(i, i3).equals(K(0, i2));
            }
            LiteralByteString literalByteString = (LiteralByteString) byteString;
            byte[] bArr = this.e;
            byte[] bArr2 = literalByteString.e;
            int iA0 = a0() + i2;
            int iA02 = a0();
            int iA03 = literalByteString.a0() + i;
            while (iA02 < iA0) {
                if (bArr[iA02] != bArr2[iA03]) {
                    return false;
                }
                iA02++;
                iA03++;
            }
            return true;
        }

        public int a0() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final ByteBuffer c() {
            return ByteBuffer.wrap(this.e, a0(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public byte e(int i) {
            return this.e[i];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof LiteralByteString)) {
                return obj.equals(this);
            }
            LiteralByteString literalByteString = (LiteralByteString) obj;
            int I = I();
            int I2 = literalByteString.I();
            if (I == 0 || I2 == 0 || I == I2) {
                return Z(literalByteString, 0, size());
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public int size() {
            return this.e.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public void w(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.e, i, bArr, i2, i3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public byte y(int i) {
            return this.e[i];
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SystemByteArrayCopier implements ByteArrayCopier {
        private SystemByteArrayCopier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.ByteArrayCopier
        public byte[] a(byte[] bArr, int i, int i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return bArr2;
        }
    }

    static {
        c = Android.c() ? new SystemByteArrayCopier() : new ArraysByteArrayCopier();
        d = new Comparator<ByteString>() { // from class: com.google.crypto.tink.shaded.protobuf.ByteString.2
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(ByteString byteString, ByteString byteString2) {
                ByteIterator it = byteString.iterator();
                ByteIterator it2 = byteString2.iterator();
                while (it.hasNext() && it2.hasNext()) {
                    int iCompare = Integer.compare(ByteString.N(it.nextByte()), ByteString.N(it2.nextByte()));
                    if (iCompare != 0) {
                        return iCompare;
                    }
                }
                return Integer.compare(byteString.size(), byteString2.size());
            }
        };
    }

    public static CodedBuilder D(int i) {
        return new CodedBuilder(i);
    }

    public static int N(byte b2) {
        return b2 & 255;
    }

    public static ByteString U(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new NioByteString(byteBuffer);
        }
        return W(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    public static ByteString V(byte[] bArr) {
        return new LiteralByteString(bArr);
    }

    public static ByteString W(byte[] bArr, int i, int i2) {
        return new BoundedByteString(bArr, i, i2);
    }

    public static ByteString d(Iterator it, int i) {
        if (i < 1) {
            u44.a("length (%s) must be >= 1", new Object[]{Integer.valueOf(i)});
            return null;
        }
        if (i == 1) {
            return (ByteString) it.next();
        }
        int i2 = i >>> 1;
        return d(it, i2).h(d(it, i - i2));
    }

    public static void f(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i >= 0) {
                to.a(i, i2);
            } else {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
            }
        }
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            kl3.a("Beginning index: ", i, " < 0");
            return 0;
        }
        if (i2 < i) {
            jl3.a("Beginning index larger than ending index: ", i, ", ", i2);
            return 0;
        }
        jl3.a("End index: ", i2, " >= ", i3);
        return 0;
    }

    public static ByteString i(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? b : d(iterable.iterator(), size);
    }

    public static ByteString k(ByteBuffer byteBuffer) {
        return o(byteBuffer, byteBuffer.remaining());
    }

    public static ByteString o(ByteBuffer byteBuffer, int i) {
        g(0, i, byteBuffer.remaining());
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return new LiteralByteString(bArr);
    }

    public static ByteString q(byte[] bArr) {
        return r(bArr, 0, bArr.length);
    }

    public static ByteString r(byte[] bArr, int i, int i2) {
        g(i, i + i2, bArr.length);
        return new LiteralByteString(c.a(bArr, i, i2));
    }

    public static ByteString s(String str) {
        return new LiteralByteString(str.getBytes(Internal.b));
    }

    public abstract boolean B();

    @Override // java.lang.Iterable
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public ByteIterator iterator() {
        return new AbstractByteIterator() { // from class: com.google.crypto.tink.shaded.protobuf.ByteString.1
            public int a = 0;
            public final int b;

            {
                this.b = ByteString.this.size();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a < this.b;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.ByteString.ByteIterator
            public byte nextByte() {
                int i = this.a;
                if (i < this.b) {
                    this.a = i + 1;
                    return ByteString.this.y(i);
                }
                nl3.a();
                return (byte) 0;
            }
        };
    }

    public abstract CodedInputStream E();

    public abstract int F(int i, int i2, int i3);

    public abstract int H(int i, int i2, int i3);

    public final int I() {
        return this.a;
    }

    public final ByteString J(int i) {
        return K(i, size());
    }

    public abstract ByteString K(int i, int i2);

    public final byte[] L() {
        int size = size();
        if (size == 0) {
            return Internal.d;
        }
        byte[] bArr = new byte[size];
        w(bArr, 0, 0, size);
        return bArr;
    }

    public final String P(Charset charset) {
        return size() == 0 ? "" : R(charset);
    }

    public abstract String R(Charset charset);

    public final String S() {
        return P(Internal.b);
    }

    public final String T() {
        if (size() <= 50) {
            return TextFormatEscaper.a(this);
        }
        return TextFormatEscaper.a(K(0, 47)) + "...";
    }

    public abstract void X(ByteOutput byteOutput);

    public abstract void Y(ByteOutput byteOutput);

    public abstract ByteBuffer c();

    public abstract byte e(int i);

    public abstract boolean equals(Object obj);

    public final ByteString h(ByteString byteString) {
        if (Integer.MAX_VALUE - size() >= byteString.size()) {
            return RopeByteString.d0(this, byteString);
        }
        ml3.a("ByteString would be too long: ", size(), "+", byteString.size());
        return null;
    }

    public final int hashCode() {
        int iF = this.a;
        if (iF == 0) {
            int size = size();
            iF = F(size, 0, size);
            if (iF == 0) {
                iF = 1;
            }
            this.a = iF;
        }
        return iF;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), T());
    }

    public final void v(byte[] bArr, int i, int i2, int i3) {
        g(i, i + i3, size());
        g(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            w(bArr, i, i2, i3);
        }
    }

    public abstract void w(byte[] bArr, int i, int i2, int i3);

    public abstract int x();

    public abstract byte y(int i);

    public abstract boolean z();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class LeafByteString extends ByteString {
        private static final long serialVersionUID = 1;

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public void Y(ByteOutput byteOutput) {
            X(byteOutput);
        }

        public abstract boolean Z(ByteString byteString, int i, int i2);

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final int x() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final boolean z() {
            return true;
        }

        private LeafByteString() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class NioByteString extends LeafByteString {
        public final ByteBuffer e;

        public NioByteString(ByteBuffer byteBuffer) {
            super();
            Internal.b(byteBuffer, "buffer");
            this.e = byteBuffer.slice().order(ByteOrder.nativeOrder());
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
        }

        private Object writeReplace() {
            return ByteString.k(this.e.slice());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public boolean B() {
            return Utf8.s(this.e);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public CodedInputStream E() {
            return CodedInputStream.k(this.e, true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public int F(int i, int i2, int i3) {
            for (int i4 = i2; i4 < i2 + i3; i4++) {
                i = (i * 31) + this.e.get(i4);
            }
            return i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public int H(int i, int i2, int i3) {
            return Utf8.v(i, this.e, i2, i3 + i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public ByteString K(int i, int i2) {
            try {
                return new NioByteString(a0(i, i2));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw e;
            } catch (IndexOutOfBoundsException e2) {
                throw new ArrayIndexOutOfBoundsException(e2.getMessage());
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public String R(Charset charset) {
            byte[] bArrL;
            int length;
            int iArrayOffset;
            if (this.e.hasArray()) {
                bArrL = this.e.array();
                iArrayOffset = this.e.arrayOffset() + this.e.position();
                length = this.e.remaining();
            } else {
                bArrL = L();
                length = bArrL.length;
                iArrayOffset = 0;
            }
            return new String(bArrL, iArrayOffset, length, charset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public void X(ByteOutput byteOutput) {
            byteOutput.C(this.e.slice());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString
        public boolean Z(ByteString byteString, int i, int i2) {
            return K(0, i2).equals(byteString.K(i, i2 + i));
        }

        public final ByteBuffer a0(int i, int i2) {
            if (i < this.e.position() || i2 > this.e.limit() || i > i2) {
                u44.a("Invalid indices [%d, %d]", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
                return null;
            }
            ByteBuffer byteBufferSlice = this.e.slice();
            Java8Compatibility.c(byteBufferSlice, i - this.e.position());
            Java8Compatibility.a(byteBufferSlice, i2 - this.e.position());
            return byteBufferSlice;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public ByteBuffer c() {
            return this.e.asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public byte e(int i) {
            try {
                return this.e.get(i);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw e;
            } catch (IndexOutOfBoundsException e2) {
                throw new ArrayIndexOutOfBoundsException(e2.getMessage());
            }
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
            if (size() != byteString.size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            return obj instanceof NioByteString ? this.e.equals(((NioByteString) obj).e) : obj instanceof RopeByteString ? obj.equals(this) : this.e.equals(byteString.c());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public int size() {
            return this.e.remaining();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public void w(byte[] bArr, int i, int i2, int i3) {
            ByteBuffer byteBufferSlice = this.e.slice();
            Java8Compatibility.c(byteBufferSlice, i);
            byteBufferSlice.get(bArr, i2, i3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public byte y(int i) {
            return e(i);
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: com.google.crypto.tink.shaded.protobuf.ByteString$NioByteString$1, reason: invalid class name */
        class AnonymousClass1 extends InputStream {
            public final ByteBuffer a;

            @Override // java.io.InputStream
            public int available() {
                return this.a.remaining();
            }

            @Override // java.io.InputStream
            public void mark(int i) {
                Java8Compatibility.b(this.a);
            }

            @Override // java.io.InputStream
            public boolean markSupported() {
                return true;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                if (!this.a.hasRemaining()) {
                    return -1;
                }
                int iMin = Math.min(i2, this.a.remaining());
                this.a.get(bArr, i, iMin);
                return iMin;
            }

            @Override // java.io.InputStream
            public void reset() throws IOException {
                try {
                    Java8Compatibility.d(this.a);
                } catch (InvalidMarkException e) {
                    throw new IOException(e);
                }
            }

            @Override // java.io.InputStream
            public int read() {
                if (this.a.hasRemaining()) {
                    return this.a.get() & 255;
                }
                return -1;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Output extends OutputStream {
        public static final byte[] f = new byte[0];
        public final int a;
        public final ArrayList b;
        public int c;
        public byte[] d;
        public int e;

        public final void a(int i) {
            this.b.add(new LiteralByteString(this.d));
            int length = this.c + this.d.length;
            this.c = length;
            this.d = new byte[Math.max(this.a, Math.max(i, length >>> 1))];
            this.e = 0;
        }

        public synchronized int b() {
            return this.c + this.e;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(b()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i, int i2) {
            try {
                byte[] bArr2 = this.d;
                int length = bArr2.length;
                int i3 = this.e;
                if (i2 <= length - i3) {
                    System.arraycopy(bArr, i, bArr2, i3, i2);
                    this.e += i2;
                } else {
                    int length2 = bArr2.length - i3;
                    System.arraycopy(bArr, i, bArr2, i3, length2);
                    int i4 = i2 - length2;
                    a(i4);
                    System.arraycopy(bArr, i + length2, this.d, 0, i4);
                    this.e = i4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i) {
            try {
                if (this.e == this.d.length) {
                    a(1);
                }
                byte[] bArr = this.d;
                int i2 = this.e;
                this.e = i2 + 1;
                bArr[i2] = (byte) i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
