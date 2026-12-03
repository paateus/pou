package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class CodedOutputStream extends ByteOutput {
    public static final Logger c = Logger.getLogger(CodedOutputStream.class.getName());
    public static final boolean d = UnsafeUtil.J();
    public CodedOutputStreamWriter a;
    public boolean b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class AbstractBufferedEncoder extends CodedOutputStream {
        public final byte[] e;
        public final int f;
        public int g;
        public int h;

        public AbstractBufferedEncoder(int i) {
            super();
            if (i < 0) {
                kn.a("bufferSize must be >= 0");
                throw null;
            }
            byte[] bArr = new byte[Math.max(i, 20)];
            this.e = bArr;
            this.f = bArr.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int H0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        public final void k1(byte b) {
            int i = this.g;
            this.e[i] = b;
            this.g = i + 1;
            this.h++;
        }

        public final void l1(int i) {
            int i2 = this.g;
            byte[] bArr = this.e;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.g = i2 + 4;
            this.h += 4;
        }

        public final void m1(long j) {
            int i = this.g;
            byte[] bArr = this.e;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.g = i + 8;
            this.h += 8;
        }

        public final void n1(int i) {
            if (i >= 0) {
                p1(i);
            } else {
                q1(i);
            }
        }

        public final void o1(int i, int i2) {
            p1(WireFormat.c(i, i2));
        }

        public final void p1(int i) {
            if (CodedOutputStream.d) {
                long j = this.g;
                while (true) {
                    int i2 = i & (-128);
                    byte[] bArr = this.e;
                    if (i2 == 0) {
                        int i3 = this.g;
                        this.g = i3 + 1;
                        UnsafeUtil.R(bArr, i3, (byte) i);
                        this.h += (int) (this.g - j);
                        return;
                    }
                    int i4 = this.g;
                    this.g = i4 + 1;
                    UnsafeUtil.R(bArr, i4, (byte) (i | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    i >>>= 7;
                }
            } else {
                while (true) {
                    int i5 = i & (-128);
                    byte[] bArr2 = this.e;
                    if (i5 == 0) {
                        int i6 = this.g;
                        this.g = i6 + 1;
                        bArr2[i6] = (byte) i;
                        this.h++;
                        return;
                    }
                    int i7 = this.g;
                    this.g = i7 + 1;
                    bArr2[i7] = (byte) (i | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                    this.h++;
                    i >>>= 7;
                }
            }
        }

        public final void q1(long j) {
            if (CodedOutputStream.d) {
                long j2 = this.g;
                while (true) {
                    long j3 = j & (-128);
                    byte[] bArr = this.e;
                    if (j3 == 0) {
                        int i = this.g;
                        this.g = i + 1;
                        UnsafeUtil.R(bArr, i, (byte) j);
                        this.h += (int) (this.g - j2);
                        return;
                    }
                    int i2 = this.g;
                    this.g = i2 + 1;
                    UnsafeUtil.R(bArr, i2, (byte) (((int) j) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    j >>>= 7;
                }
            } else {
                while (true) {
                    long j4 = j & (-128);
                    byte[] bArr2 = this.e;
                    if (j4 == 0) {
                        int i3 = this.g;
                        this.g = i3 + 1;
                        bArr2[i3] = (byte) j;
                        this.h++;
                        return;
                    }
                    int i4 = this.g;
                    this.g = i4 + 1;
                    bArr2[i4] = (byte) (((int) j) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                    this.h++;
                    j >>>= 7;
                }
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ByteOutputEncoder extends AbstractBufferedEncoder {
        public final ByteOutput i;

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void A(int i, ByteString byteString) {
            h1(i, 2);
            M0(byteString);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void B(byte[] bArr, int i, int i2) {
            B0();
            this.i.B(bArr, i, i2);
            this.h += i2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void B0() {
            if (this.g > 0) {
                r1();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void C(ByteBuffer byteBuffer) {
            B0();
            int iRemaining = byteBuffer.remaining();
            this.i.C(byteBuffer);
            this.h += iRemaining;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void D(byte[] bArr, int i, int i2) {
            B0();
            this.i.D(bArr, i, i2);
            this.h += i2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void I0(byte b) {
            if (this.g == this.f) {
                r1();
            }
            k1(b);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void L0(byte[] bArr, int i, int i2) {
            i1(i2);
            B(bArr, i, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void M0(ByteString byteString) {
            i1(byteString.size());
            byteString.X(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void P0(int i) {
            s1(4);
            l1(i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Q0(long j) {
            s1(8);
            m1(j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void W0(int i) {
            if (i >= 0) {
                i1(i);
            } else {
                j1(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Y0(int i, MessageLite messageLite) {
            h1(i, 2);
            Z0(messageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Z0(MessageLite messageLite) {
            i1(messageLite.getSerializedSize());
            messageLite.a(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void a1(int i, MessageLite messageLite) {
            h1(1, 3);
            writeUInt32(2, i);
            Y0(3, messageLite);
            h1(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void b1(int i, ByteString byteString) {
            h1(1, 3);
            writeUInt32(2, i);
            A(3, byteString);
            h1(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void g1(String str) throws OutOfSpaceException {
            int length = str.length() * 3;
            int iW0 = CodedOutputStream.w0(length);
            int i = iW0 + length;
            int i2 = this.f;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int i3 = Utf8.i(str, bArr, 0, length);
                i1(i3);
                D(bArr, 0, i3);
                return;
            }
            if (i > i2 - this.g) {
                r1();
            }
            int i4 = this.g;
            try {
                int iW02 = CodedOutputStream.w0(str.length());
                if (iW02 != iW0) {
                    int iK = Utf8.k(str);
                    p1(iK);
                    this.g = Utf8.i(str, this.e, this.g, iK);
                    this.h += iK;
                    return;
                }
                int i5 = i4 + iW02;
                this.g = i5;
                int i6 = Utf8.i(str, this.e, i5, this.f - i5);
                this.g = i4;
                int i7 = (i6 - i4) - iW02;
                p1(i7);
                this.g = i6;
                this.h += i7;
            } catch (Utf8.UnpairedSurrogateException e) {
                this.h -= this.g - i4;
                this.g = i4;
                C0(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h1(int i, int i2) {
            i1(WireFormat.c(i, i2));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void i1(int i) {
            s1(5);
            p1(i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void j1(long j) {
            s1(10);
            q1(j);
        }

        public final void r1() {
            this.i.B(this.e, 0, this.g);
            this.g = 0;
        }

        public final void s1(int i) {
            if (this.f - this.g < i) {
                r1();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBool(int i, boolean z) {
            s1(11);
            o1(i, 0);
            k1(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32(int i, int i2) {
            s1(14);
            o1(i, 5);
            l1(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64(int i, long j) {
            s1(18);
            o1(i, 1);
            m1(j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32(int i, int i2) {
            s1(20);
            o1(i, 0);
            n1(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeString(int i, String str) throws OutOfSpaceException {
            h1(i, 2);
            g1(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32(int i, int i2) {
            s1(20);
            o1(i, 0);
            p1(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64(int i, long j) {
            s1(20);
            o1(i, 0);
            q1(j);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class HeapNioEncoder extends ArrayEncoder {
        public final ByteBuffer i;
        public int j;

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream.ArrayEncoder, com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void B0() {
            Java8Compatibility.c(this.i, this.j + k1());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class OutputStreamEncoder extends AbstractBufferedEncoder {
        public final OutputStream i;

        public OutputStreamEncoder(OutputStream outputStream, int i) {
            super(i);
            if (outputStream != null) {
                this.i = outputStream;
            } else {
                vo.a("out");
                throw null;
            }
        }

        private void r1() throws IOException {
            this.i.write(this.e, 0, this.g);
            this.g = 0;
        }

        private void s1(int i) throws IOException {
            if (this.f - this.g < i) {
                r1();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void A(int i, ByteString byteString) throws IOException {
            h1(i, 2);
            M0(byteString);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void B(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f;
            int i4 = this.g;
            int i5 = i3 - i4;
            byte[] bArr2 = this.e;
            if (i5 >= i2) {
                System.arraycopy(bArr, i, bArr2, i4, i2);
                this.g += i2;
                this.h += i2;
                return;
            }
            int i6 = i3 - i4;
            System.arraycopy(bArr, i, bArr2, i4, i6);
            int i7 = i + i6;
            int i8 = i2 - i6;
            this.g = this.f;
            this.h += i6;
            r1();
            if (i8 <= this.f) {
                System.arraycopy(bArr, i7, this.e, 0, i8);
                this.g = i8;
            } else {
                this.i.write(bArr, i7, i8);
            }
            this.h += i8;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void B0() throws IOException {
            if (this.g > 0) {
                r1();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void C(ByteBuffer byteBuffer) throws IOException {
            t1(byteBuffer);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void D(byte[] bArr, int i, int i2) throws IOException {
            B(bArr, i, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void I0(byte b) throws IOException {
            if (this.g == this.f) {
                r1();
            }
            k1(b);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void L0(byte[] bArr, int i, int i2) throws IOException {
            i1(i2);
            B(bArr, i, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void M0(ByteString byteString) throws IOException {
            i1(byteString.size());
            byteString.X(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void P0(int i) throws IOException {
            s1(4);
            l1(i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Q0(long j) throws IOException {
            s1(8);
            m1(j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void W0(int i) throws IOException {
            if (i >= 0) {
                i1(i);
            } else {
                j1(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Y0(int i, MessageLite messageLite) throws IOException {
            h1(i, 2);
            Z0(messageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Z0(MessageLite messageLite) throws IOException {
            i1(messageLite.getSerializedSize());
            messageLite.a(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void a1(int i, MessageLite messageLite) throws IOException {
            h1(1, 3);
            writeUInt32(2, i);
            Y0(3, messageLite);
            h1(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void b1(int i, ByteString byteString) throws IOException {
            h1(1, 3);
            writeUInt32(2, i);
            A(3, byteString);
            h1(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void g1(String str) throws IOException {
            int iK;
            try {
                int length = str.length() * 3;
                int iW0 = CodedOutputStream.w0(length);
                int i = iW0 + length;
                int i2 = this.f;
                if (i > i2) {
                    byte[] bArr = new byte[length];
                    int i3 = Utf8.i(str, bArr, 0, length);
                    i1(i3);
                    D(bArr, 0, i3);
                    return;
                }
                if (i > i2 - this.g) {
                    r1();
                }
                int iW02 = CodedOutputStream.w0(str.length());
                int i4 = this.g;
                try {
                    if (iW02 == iW0) {
                        int i5 = i4 + iW02;
                        this.g = i5;
                        int i6 = Utf8.i(str, this.e, i5, this.f - i5);
                        this.g = i4;
                        iK = (i6 - i4) - iW02;
                        p1(iK);
                        this.g = i6;
                    } else {
                        iK = Utf8.k(str);
                        p1(iK);
                        this.g = Utf8.i(str, this.e, this.g, iK);
                    }
                    this.h += iK;
                } catch (Utf8.UnpairedSurrogateException e) {
                    this.h -= this.g - i4;
                    this.g = i4;
                    throw e;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new OutOfSpaceException(e2);
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                C0(str, e3);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h1(int i, int i2) throws IOException {
            i1(WireFormat.c(i, i2));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void i1(int i) throws IOException {
            s1(5);
            p1(i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void j1(long j) throws IOException {
            s1(10);
            q1(j);
        }

        public void t1(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i = this.f;
            int i2 = this.g;
            int i3 = i - i2;
            byte[] bArr = this.e;
            if (i3 >= iRemaining) {
                byteBuffer.get(bArr, i2, iRemaining);
                this.g += iRemaining;
                this.h += iRemaining;
                return;
            }
            int i4 = i - i2;
            byteBuffer.get(bArr, i2, i4);
            int i5 = iRemaining - i4;
            this.g = this.f;
            this.h += i4;
            r1();
            while (true) {
                int i6 = this.f;
                byte[] bArr2 = this.e;
                if (i5 <= i6) {
                    byteBuffer.get(bArr2, 0, i5);
                    this.g = i5;
                    this.h += i5;
                    return;
                } else {
                    byteBuffer.get(bArr2, 0, i6);
                    this.i.write(this.e, 0, this.f);
                    int i7 = this.f;
                    i5 -= i7;
                    this.h += i7;
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBool(int i, boolean z) throws IOException {
            s1(11);
            o1(i, 0);
            k1(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32(int i, int i2) throws IOException {
            s1(14);
            o1(i, 5);
            l1(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64(int i, long j) throws IOException {
            s1(18);
            o1(i, 1);
            m1(j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32(int i, int i2) throws IOException {
            s1(20);
            o1(i, 0);
            n1(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeString(int i, String str) throws IOException {
            h1(i, 2);
            g1(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32(int i, int i2) throws IOException {
            s1(20);
            o1(i, 0);
            p1(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64(int i, long j) throws IOException {
            s1(20);
            o1(i, 0);
            q1(j);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SafeDirectNioEncoder extends CodedOutputStream {
        public final ByteBuffer e;
        public final ByteBuffer f;

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void A(int i, ByteString byteString) throws OutOfSpaceException {
            h1(i, 2);
            M0(byteString);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void B(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            try {
                this.f.put(bArr, i, i2);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(e);
            } catch (BufferOverflowException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void B0() {
            Java8Compatibility.c(this.e, this.f.position());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void C(ByteBuffer byteBuffer) throws OutOfSpaceException {
            l1(byteBuffer);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void D(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            B(bArr, i, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public int H0() {
            return this.f.remaining();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void I0(byte b) throws OutOfSpaceException {
            try {
                this.f.put(b);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(this.f.position(), this.f.limit(), 1, (Throwable) e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void L0(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            i1(i2);
            B(bArr, i, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void M0(ByteString byteString) throws OutOfSpaceException {
            i1(byteString.size());
            byteString.X(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void P0(int i) throws OutOfSpaceException {
            try {
                this.f.putInt(i);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(this.f.position(), this.f.limit(), 4, (Throwable) e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Q0(long j) throws OutOfSpaceException {
            try {
                this.f.putLong(j);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(this.f.position(), this.f.limit(), 8, (Throwable) e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void W0(int i) throws OutOfSpaceException {
            if (i >= 0) {
                i1(i);
            } else {
                j1(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Y0(int i, MessageLite messageLite) throws OutOfSpaceException {
            h1(i, 2);
            Z0(messageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Z0(MessageLite messageLite) throws OutOfSpaceException {
            i1(messageLite.getSerializedSize());
            messageLite.a(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void a1(int i, MessageLite messageLite) throws OutOfSpaceException {
            h1(1, 3);
            writeUInt32(2, i);
            Y0(3, messageLite);
            h1(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void b1(int i, ByteString byteString) throws OutOfSpaceException {
            h1(1, 3);
            writeUInt32(2, i);
            A(3, byteString);
            h1(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void g1(String str) throws OutOfSpaceException {
            int iPosition = this.f.position();
            try {
                int iW0 = CodedOutputStream.w0(str.length() * 3);
                int iW02 = CodedOutputStream.w0(str.length());
                if (iW02 != iW0) {
                    i1(Utf8.k(str));
                    k1(str);
                    return;
                }
                int iPosition2 = this.f.position() + iW02;
                Java8Compatibility.c(this.f, iPosition2);
                k1(str);
                int iPosition3 = this.f.position();
                Java8Compatibility.c(this.f, iPosition);
                i1(iPosition3 - iPosition2);
                Java8Compatibility.c(this.f, iPosition3);
            } catch (Utf8.UnpairedSurrogateException e) {
                Java8Compatibility.c(this.f, iPosition);
                C0(str, e);
            } catch (IllegalArgumentException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h1(int i, int i2) throws OutOfSpaceException {
            i1(WireFormat.c(i, i2));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void i1(int i) throws OutOfSpaceException {
            while (true) {
                int i2 = i & (-128);
                ByteBuffer byteBuffer = this.f;
                if (i2 == 0) {
                    byteBuffer.put((byte) i);
                    return;
                }
                try {
                    byteBuffer.put((byte) (i | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    i >>>= 7;
                } catch (BufferOverflowException e) {
                    throw new OutOfSpaceException(e);
                }
                throw new OutOfSpaceException(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void j1(long j) throws OutOfSpaceException {
            while (true) {
                long j2 = (-128) & j;
                ByteBuffer byteBuffer = this.f;
                if (j2 == 0) {
                    byteBuffer.put((byte) j);
                    return;
                }
                try {
                    byteBuffer.put((byte) (((int) j) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    j >>>= 7;
                } catch (BufferOverflowException e) {
                    throw new OutOfSpaceException(e);
                }
                throw new OutOfSpaceException(e);
            }
        }

        public final void k1(String str) throws OutOfSpaceException {
            try {
                Utf8.j(str, this.f);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(e);
            }
        }

        public void l1(ByteBuffer byteBuffer) throws OutOfSpaceException {
            try {
                this.f.put(byteBuffer);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBool(int i, boolean z) throws OutOfSpaceException {
            h1(i, 0);
            I0(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32(int i, int i2) throws OutOfSpaceException {
            h1(i, 5);
            P0(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64(int i, long j) throws OutOfSpaceException {
            h1(i, 1);
            Q0(j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32(int i, int i2) throws OutOfSpaceException {
            h1(i, 0);
            W0(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeString(int i, String str) throws OutOfSpaceException {
            h1(i, 2);
            g1(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32(int i, int i2) throws OutOfSpaceException {
            h1(i, 0);
            i1(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64(int i, long j) throws OutOfSpaceException {
            h1(i, 0);
            j1(j);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UnsafeDirectNioEncoder extends CodedOutputStream {
        public final ByteBuffer e;
        public final ByteBuffer f;
        public final long g;
        public final long h;
        public final long i;
        public long j;

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void A(int i, ByteString byteString) throws OutOfSpaceException {
            h1(i, 2);
            M0(byteString);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void B(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            if (bArr != null && i >= 0 && i2 >= 0 && bArr.length - i2 >= i) {
                long j = i2;
                long j2 = this.h - j;
                long j3 = this.j;
                if (j2 >= j3) {
                    UnsafeUtil.q(bArr, i, j3, j);
                    this.j += j;
                    return;
                }
            }
            if (bArr != null) {
                throw new OutOfSpaceException(this.j, this.h, i2);
            }
            vo.a("value");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void B0() {
            Java8Compatibility.c(this.e, k1(this.j));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void C(ByteBuffer byteBuffer) throws OutOfSpaceException {
            m1(byteBuffer);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void D(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            B(bArr, i, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public int H0() {
            return (int) (this.h - this.j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void I0(byte b) throws OutOfSpaceException {
            long j = this.j;
            long j2 = this.h;
            if (j >= j2) {
                throw new OutOfSpaceException(j, j2, 1);
            }
            this.j = 1 + j;
            UnsafeUtil.Q(j, b);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void L0(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            i1(i2);
            B(bArr, i, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void M0(ByteString byteString) throws OutOfSpaceException {
            i1(byteString.size());
            byteString.X(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void P0(int i) throws OutOfSpaceException {
            try {
                this.f.putInt(k1(this.j), i);
                this.j += 4;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(this.j, this.h, 4, e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Q0(long j) throws OutOfSpaceException {
            try {
                this.f.putLong(k1(this.j), j);
                this.j += 8;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(this.j, this.h, 8, e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void W0(int i) throws OutOfSpaceException {
            if (i >= 0) {
                i1(i);
            } else {
                j1(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Y0(int i, MessageLite messageLite) throws OutOfSpaceException {
            h1(i, 2);
            Z0(messageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Z0(MessageLite messageLite) throws OutOfSpaceException {
            i1(messageLite.getSerializedSize());
            messageLite.a(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void a1(int i, MessageLite messageLite) throws OutOfSpaceException {
            h1(1, 3);
            writeUInt32(2, i);
            Y0(3, messageLite);
            h1(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void b1(int i, ByteString byteString) throws OutOfSpaceException {
            h1(1, 3);
            writeUInt32(2, i);
            A(3, byteString);
            h1(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void g1(String str) throws OutOfSpaceException {
            long j = this.j;
            try {
                int iW0 = CodedOutputStream.w0(str.length() * 3);
                int iW02 = CodedOutputStream.w0(str.length());
                if (iW02 != iW0) {
                    int iK = Utf8.k(str);
                    i1(iK);
                    l1(this.j);
                    Utf8.j(str, this.f);
                    this.j += iK;
                    return;
                }
                int iK1 = k1(this.j) + iW02;
                Java8Compatibility.c(this.f, iK1);
                Utf8.j(str, this.f);
                int iPosition = this.f.position() - iK1;
                i1(iPosition);
                this.j += iPosition;
            } catch (Utf8.UnpairedSurrogateException e) {
                this.j = j;
                l1(j);
                C0(str, e);
            } catch (IllegalArgumentException e2) {
                throw new OutOfSpaceException(e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h1(int i, int i2) throws OutOfSpaceException {
            i1(WireFormat.c(i, i2));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void i1(int i) throws OutOfSpaceException {
            long j;
            long j2 = this.j;
            if (j2 > this.i) {
                while (j2 < this.h) {
                    if ((i & (-128)) == 0) {
                        j = 1 + j2;
                        UnsafeUtil.Q(j2, (byte) i);
                    } else {
                        UnsafeUtil.Q(j2, (byte) (i | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                        i >>>= 7;
                        j2++;
                    }
                }
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(j2), Long.valueOf(this.h), 1));
            }
            while ((i & (-128)) != 0) {
                UnsafeUtil.Q(j2, (byte) (i | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                i >>>= 7;
                j2++;
            }
            j = 1 + j2;
            UnsafeUtil.Q(j2, (byte) i);
            this.j = j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void j1(long j) throws OutOfSpaceException {
            long j2;
            long j3 = this.j;
            if (j3 <= this.i) {
                long j4 = j3;
                long j5 = j;
                while ((j5 & (-128)) != 0) {
                    UnsafeUtil.Q(j4, (byte) (((int) j5) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    j5 >>>= 7;
                    j4++;
                }
                j2 = 1 + j4;
                UnsafeUtil.Q(j4, (byte) j5);
            } else {
                long j6 = j3;
                long j7 = j;
                while (true) {
                    long j8 = this.h;
                    if (j6 >= j8) {
                        throw new OutOfSpaceException(j6, j8, 1);
                    }
                    if ((j7 & (-128)) == 0) {
                        j2 = 1 + j6;
                        UnsafeUtil.Q(j6, (byte) j7);
                        break;
                    } else {
                        UnsafeUtil.Q(j6, (byte) (((int) j7) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                        j7 >>>= 7;
                        j6++;
                    }
                }
            }
            this.j = j2;
        }

        public final int k1(long j) {
            return (int) (j - this.g);
        }

        public final void l1(long j) {
            Java8Compatibility.c(this.f, k1(j));
        }

        public void m1(ByteBuffer byteBuffer) throws OutOfSpaceException {
            try {
                int iRemaining = byteBuffer.remaining();
                l1(this.j);
                this.f.put(byteBuffer);
                this.j += iRemaining;
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBool(int i, boolean z) throws OutOfSpaceException {
            h1(i, 0);
            I0(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32(int i, int i2) throws OutOfSpaceException {
            h1(i, 5);
            P0(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64(int i, long j) throws OutOfSpaceException {
            h1(i, 1);
            Q0(j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32(int i, int i2) throws OutOfSpaceException {
            h1(i, 0);
            W0(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeString(int i, String str) throws OutOfSpaceException {
            h1(i, 2);
            g1(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32(int i, int i2) throws OutOfSpaceException {
            h1(i, 0);
            i1(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64(int i, long j) throws OutOfSpaceException {
            h1(i, 0);
            j1(j);
        }
    }

    public static long A0(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static CodedOutputStream E0(OutputStream outputStream, int i) {
        return new OutputStreamEncoder(outputStream, i);
    }

    public static CodedOutputStream F0(byte[] bArr) {
        return G0(bArr, 0, bArr.length);
    }

    public static int G(int i, boolean z) {
        return u0(i) + H(z);
    }

    public static CodedOutputStream G0(byte[] bArr, int i, int i2) {
        return new ArrayEncoder(bArr, i, i2);
    }

    public static int H(boolean z) {
        return 1;
    }

    public static int I(byte[] bArr) {
        return e0(bArr.length);
    }

    public static int J(int i, ByteString byteString) {
        return u0(i) + K(byteString);
    }

    public static int K(ByteString byteString) {
        return e0(byteString.size());
    }

    public static int L(int i, double d2) {
        return u0(i) + M(d2);
    }

    public static int M(double d2) {
        return 8;
    }

    public static int N(int i, int i2) {
        return u0(i) + O(i2);
    }

    public static int O(int i) {
        return Y(i);
    }

    public static int P(int i, int i2) {
        return u0(i) + Q(i2);
    }

    public static int Q(int i) {
        return 4;
    }

    public static int R(int i, long j) {
        return u0(i) + S(j);
    }

    public static int S(long j) {
        return 8;
    }

    public static int T(int i, float f) {
        return u0(i) + U(f);
    }

    public static int U(float f) {
        return 4;
    }

    public static int V(int i, MessageLite messageLite, Schema schema) {
        return (u0(i) * 2) + W(messageLite, schema);
    }

    public static int W(MessageLite messageLite, Schema schema) {
        return ((AbstractMessageLite) messageLite).d(schema);
    }

    public static int X(int i, int i2) {
        return u0(i) + Y(i2);
    }

    public static int Y(int i) {
        return y0(i);
    }

    public static int Z(int i, long j) {
        return u0(i) + a0(j);
    }

    public static int a0(long j) {
        return y0(j);
    }

    public static int b0(int i, LazyFieldLite lazyFieldLite) {
        return (u0(1) * 2) + v0(2, i) + c0(3, lazyFieldLite);
    }

    public static int c0(int i, LazyFieldLite lazyFieldLite) {
        return u0(i) + d0(lazyFieldLite);
    }

    public static int d0(LazyFieldLite lazyFieldLite) {
        return e0(lazyFieldLite.b());
    }

    public static int e0(int i) {
        return w0(i) + i;
    }

    public static int f0(int i, MessageLite messageLite) {
        return (u0(1) * 2) + v0(2, i) + g0(3, messageLite);
    }

    public static int g0(int i, MessageLite messageLite) {
        return u0(i) + h0(messageLite);
    }

    public static int h0(MessageLite messageLite) {
        return e0(messageLite.getSerializedSize());
    }

    public static int i0(int i) {
        return i > 4096 ? com.google.protobuf.CodedOutputStream.DEFAULT_BUFFER_SIZE : i;
    }

    public static int j0(int i, ByteString byteString) {
        return (u0(1) * 2) + v0(2, i) + J(3, byteString);
    }

    public static int k0(int i, int i2) {
        return u0(i) + l0(i2);
    }

    public static int l0(int i) {
        return 4;
    }

    public static int m0(int i, long j) {
        return u0(i) + n0(j);
    }

    public static int n0(long j) {
        return 8;
    }

    public static int o0(int i, int i2) {
        return u0(i) + p0(i2);
    }

    public static int p0(int i) {
        return w0(z0(i));
    }

    public static int q0(int i, long j) {
        return u0(i) + r0(j);
    }

    public static int r0(long j) {
        return y0(A0(j));
    }

    public static int s0(int i, String str) {
        return u0(i) + t0(str);
    }

    public static int t0(String str) {
        int length;
        try {
            length = Utf8.k(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(Internal.b).length;
        }
        return e0(length);
    }

    public static int u0(int i) {
        return w0(WireFormat.c(i, 0));
    }

    public static int v0(int i, int i2) {
        return u0(i) + w0(i2);
    }

    public static int w0(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int x0(int i, long j) {
        return u0(i) + y0(j);
    }

    public static int y0(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int z0(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public abstract void A(int i, ByteString byteString);

    public abstract void B0();

    public final void C0(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws OutOfSpaceException {
        c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(Internal.b);
        try {
            i1(bytes.length);
            D(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new OutOfSpaceException(e);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
    public abstract void D(byte[] bArr, int i, int i2);

    public boolean D0() {
        return this.b;
    }

    public final void F() {
        if (H0() == 0) {
            return;
        }
        t72.a("Did not write as much data as expected.");
    }

    public abstract int H0();

    public abstract void I0(byte b);

    public final void J0(boolean z) {
        I0(z ? (byte) 1 : (byte) 0);
    }

    public final void K0(byte[] bArr) {
        L0(bArr, 0, bArr.length);
    }

    public abstract void L0(byte[] bArr, int i, int i2);

    public abstract void M0(ByteString byteString);

    public final void N0(double d2) {
        Q0(Double.doubleToRawLongBits(d2));
    }

    public final void O0(int i) {
        W0(i);
    }

    public abstract void P0(int i);

    public abstract void Q0(long j);

    public final void R0(float f) {
        P0(Float.floatToRawIntBits(f));
    }

    public final void S0(int i, MessageLite messageLite) {
        h1(i, 3);
        U0(messageLite);
        h1(i, 4);
    }

    public final void T0(int i, MessageLite messageLite, Schema schema) {
        h1(i, 3);
        V0(messageLite, schema);
        h1(i, 4);
    }

    public final void U0(MessageLite messageLite) {
        messageLite.a(this);
    }

    public final void V0(MessageLite messageLite, Schema schema) {
        schema.i(messageLite, this.a);
    }

    public abstract void W0(int i);

    public final void X0(long j) {
        j1(j);
    }

    public abstract void Y0(int i, MessageLite messageLite);

    public abstract void Z0(MessageLite messageLite);

    public abstract void a1(int i, MessageLite messageLite);

    public abstract void b1(int i, ByteString byteString);

    public final void c1(int i) {
        P0(i);
    }

    public final void d1(long j) {
        Q0(j);
    }

    public final void e1(int i) {
        i1(z0(i));
    }

    public final void f1(long j) {
        j1(A0(j));
    }

    public abstract void g1(String str);

    public abstract void h1(int i, int i2);

    public abstract void i1(int i);

    public abstract void j1(long j);

    public abstract void writeBool(int i, boolean z);

    public final void writeDouble(int i, double d2) {
        writeFixed64(i, Double.doubleToRawLongBits(d2));
    }

    public final void writeEnum(int i, int i2) {
        writeInt32(i, i2);
    }

    public abstract void writeFixed32(int i, int i2);

    public abstract void writeFixed64(int i, long j);

    public final void writeFloat(int i, float f) {
        writeFixed32(i, Float.floatToRawIntBits(f));
    }

    public abstract void writeInt32(int i, int i2);

    public final void writeInt64(int i, long j) {
        writeUInt64(i, j);
    }

    public final void writeSFixed32(int i, int i2) {
        writeFixed32(i, i2);
    }

    public final void writeSFixed64(int i, long j) {
        writeFixed64(i, j);
    }

    public final void writeSInt32(int i, int i2) {
        writeUInt32(i, z0(i2));
    }

    public final void writeSInt64(int i, long j) {
        writeUInt64(i, A0(j));
    }

    public abstract void writeString(int i, String str);

    public abstract void writeUInt32(int i, int i2);

    public abstract void writeUInt64(int i, long j);

    private CodedOutputStream() {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ArrayEncoder extends CodedOutputStream {
        public final byte[] e;
        public final int f;
        public final int g;
        public int h;

        public ArrayEncoder(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                vo.a("buffer");
                throw null;
            }
            int i3 = i + i2;
            if ((i | i2 | (bArr.length - i3)) < 0) {
                kn.a(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                throw null;
            }
            this.e = bArr;
            this.f = i;
            this.h = i;
            this.g = i3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void A(int i, ByteString byteString) throws OutOfSpaceException {
            h1(i, 2);
            M0(byteString);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public final void B(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            try {
                System.arraycopy(bArr, i, this.e, this.h, i2);
                this.h += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(this.h, this.g, i2, (Throwable) e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public final void C(ByteBuffer byteBuffer) throws OutOfSpaceException {
            l1(byteBuffer);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public final void D(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            B(bArr, i, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int H0() {
            return this.g - this.h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void I0(byte b) throws OutOfSpaceException {
            int i = this.h;
            try {
                int i2 = i + 1;
                try {
                    this.e[i] = b;
                    this.h = i2;
                } catch (IndexOutOfBoundsException e) {
                    e = e;
                    i = i2;
                    throw new OutOfSpaceException(i, this.g, 1, (Throwable) e);
                }
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void L0(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            i1(i2);
            B(bArr, i, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void M0(ByteString byteString) throws OutOfSpaceException {
            i1(byteString.size());
            byteString.X(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void P0(int i) throws OutOfSpaceException {
            int i2 = this.h;
            try {
                byte[] bArr = this.e;
                bArr[i2] = (byte) i;
                bArr[i2 + 1] = (byte) (i >> 8);
                bArr[i2 + 2] = (byte) (i >> 16);
                bArr[i2 + 3] = (byte) (i >> 24);
                this.h = i2 + 4;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(i2, this.g, 4, (Throwable) e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void Q0(long j) throws OutOfSpaceException {
            int i = this.h;
            try {
                byte[] bArr = this.e;
                bArr[i] = (byte) j;
                bArr[i + 1] = (byte) (j >> 8);
                bArr[i + 2] = (byte) (j >> 16);
                bArr[i + 3] = (byte) (j >> 24);
                bArr[i + 4] = (byte) (j >> 32);
                bArr[i + 5] = (byte) (j >> 40);
                bArr[i + 6] = (byte) (j >> 48);
                bArr[i + 7] = (byte) (j >> 56);
                this.h = i + 8;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(i, this.g, 8, (Throwable) e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void W0(int i) throws OutOfSpaceException {
            if (i >= 0) {
                i1(i);
            } else {
                j1(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void Y0(int i, MessageLite messageLite) throws OutOfSpaceException {
            h1(i, 2);
            Z0(messageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void Z0(MessageLite messageLite) throws OutOfSpaceException {
            i1(messageLite.getSerializedSize());
            messageLite.a(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void a1(int i, MessageLite messageLite) throws OutOfSpaceException {
            h1(1, 3);
            writeUInt32(2, i);
            Y0(3, messageLite);
            h1(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void b1(int i, ByteString byteString) throws OutOfSpaceException {
            h1(1, 3);
            writeUInt32(2, i);
            A(3, byteString);
            h1(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void g1(String str) throws OutOfSpaceException {
            int i = this.h;
            try {
                int iW0 = CodedOutputStream.w0(str.length() * 3);
                int iW02 = CodedOutputStream.w0(str.length());
                if (iW02 != iW0) {
                    i1(Utf8.k(str));
                    this.h = Utf8.i(str, this.e, this.h, H0());
                    return;
                }
                int i2 = i + iW02;
                this.h = i2;
                int i3 = Utf8.i(str, this.e, i2, H0());
                this.h = i;
                i1((i3 - i) - iW02);
                this.h = i3;
            } catch (Utf8.UnpairedSurrogateException e) {
                this.h = i;
                C0(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void h1(int i, int i2) throws OutOfSpaceException {
            i1(WireFormat.c(i, i2));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void i1(int i) throws OutOfSpaceException {
            int i2;
            int i3 = this.h;
            while (true) {
                int i4 = i & (-128);
                byte[] bArr = this.e;
                if (i4 == 0) {
                    i2 = i3 + 1;
                    bArr[i3] = (byte) i;
                    this.h = i2;
                    return;
                } else {
                    i2 = i3 + 1;
                    try {
                        bArr[i3] = (byte) (i | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                        i >>>= 7;
                        i3 = i2;
                    } catch (IndexOutOfBoundsException e) {
                        throw new OutOfSpaceException(i2, this.g, 1, (Throwable) e);
                    }
                }
                throw new OutOfSpaceException(i2, this.g, 1, (Throwable) e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void j1(long j) throws OutOfSpaceException {
            byte[] bArr;
            int i;
            byte[] bArr2;
            int i2 = this.h;
            if (!CodedOutputStream.d || H0() < 10) {
                while (true) {
                    long j2 = j & (-128);
                    bArr = this.e;
                    if (j2 == 0) {
                        break;
                    }
                    i = i2 + 1;
                    try {
                        bArr[i2] = (byte) (((int) j) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                        j >>>= 7;
                        i2 = i;
                    } catch (IndexOutOfBoundsException e) {
                        throw new OutOfSpaceException(i, this.g, 1, (Throwable) e);
                    }
                    throw new OutOfSpaceException(i, this.g, 1, (Throwable) e);
                }
                i = i2 + 1;
                bArr[i2] = (byte) j;
            } else {
                while (true) {
                    long j3 = j & (-128);
                    bArr2 = this.e;
                    if (j3 == 0) {
                        break;
                    }
                    UnsafeUtil.R(bArr2, i2, (byte) (((int) j) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    j >>>= 7;
                    i2++;
                }
                i = i2 + 1;
                UnsafeUtil.R(bArr2, i2, (byte) j);
            }
            this.h = i;
        }

        public final int k1() {
            return this.h - this.f;
        }

        public final void l1(ByteBuffer byteBuffer) throws OutOfSpaceException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.e, this.h, iRemaining);
                this.h += iRemaining;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(this.h, this.g, iRemaining, (Throwable) e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeBool(int i, boolean z) throws OutOfSpaceException {
            h1(i, 0);
            I0(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeFixed32(int i, int i2) throws OutOfSpaceException {
            h1(i, 5);
            P0(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeFixed64(int i, long j) throws OutOfSpaceException {
            h1(i, 1);
            Q0(j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeInt32(int i, int i2) throws OutOfSpaceException {
            h1(i, 0);
            W0(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeString(int i, String str) throws OutOfSpaceException {
            h1(i, 2);
            g1(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeUInt32(int i, int i2) throws OutOfSpaceException {
            h1(i, 0);
            i1(i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeUInt64(int i, long j) throws OutOfSpaceException {
            h1(i, 0);
            j1(j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void B0() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public OutOfSpaceException(long j, long j2, int i, Throwable th) {
            this(String.format(Locale.US, "Pos: %d, limit: %d, len: %d", Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i)), th);
        }

        public OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        public OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        public OutOfSpaceException(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }

        public OutOfSpaceException(int i, int i2, int i3, Throwable th) {
            this(i, i2, i3, th);
        }

        public OutOfSpaceException(long j, long j2, int i) {
            this(j, j2, i, (Throwable) null);
        }

        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }
}
