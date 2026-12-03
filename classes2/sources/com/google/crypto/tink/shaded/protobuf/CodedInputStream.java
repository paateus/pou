package com.google.crypto.tink.shaded.protobuf;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class CodedInputStream {
    public static volatile int g = 100;
    public int a;
    public int b;
    public int c;
    public int d;
    public CodedInputStreamReader e;
    public boolean f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ArrayDecoder extends CodedInputStream {
        public final byte[] h;
        public final boolean i;
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;
        public boolean o;
        public int p;

        public ArrayDecoder(byte[] bArr, int i, int i2, boolean z) {
            super();
            this.p = Integer.MAX_VALUE;
            this.h = bArr;
            this.j = i2 + i;
            this.l = i;
            this.m = i;
            this.i = z;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long A() {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int B() {
            return CodedInputStream.d(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long C() {
            return CodedInputStream.e(P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String D() throws InvalidProtocolBufferException {
            int iO = O();
            if (iO > 0) {
                int i = this.j;
                int i2 = this.l;
                if (iO <= i - i2) {
                    String str = new String(this.h, i2, iO, Internal.b);
                    this.l += iO;
                    return str;
                }
            }
            if (iO == 0) {
                return "";
            }
            if (iO < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String E() throws InvalidProtocolBufferException {
            int iO = O();
            if (iO > 0) {
                int i = this.j;
                int i2 = this.l;
                if (iO <= i - i2) {
                    String strH = Utf8.h(this.h, i2, iO);
                    this.l += iO;
                    return strH;
                }
            }
            if (iO == 0) {
                return "";
            }
            if (iO <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int F() throws InvalidProtocolBufferException {
            if (g()) {
                this.n = 0;
                return 0;
            }
            int iO = O();
            this.n = iO;
            if (WireFormat.a(iO) != 0) {
                return this.n;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int G() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long H() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean I(int i) throws InvalidProtocolBufferException {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                T();
                return true;
            }
            if (iB == 1) {
                S(8);
                return true;
            }
            if (iB == 2) {
                S(O());
                return true;
            }
            if (iB == 3) {
                J();
                a(WireFormat.c(WireFormat.a(i), 4));
                return true;
            }
            if (iB == 4) {
                c();
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            S(4);
            return true;
        }

        public byte K() throws InvalidProtocolBufferException {
            int i = this.l;
            if (i == this.j) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.h;
            this.l = i + 1;
            return bArr[i];
        }

        public byte[] L(int i) throws InvalidProtocolBufferException {
            if (i > 0) {
                int i2 = this.j;
                int i3 = this.l;
                if (i <= i2 - i3) {
                    int i4 = i + i3;
                    this.l = i4;
                    return Arrays.copyOfRange(this.h, i3, i4);
                }
            }
            if (i > 0) {
                throw InvalidProtocolBufferException.m();
            }
            if (i == 0) {
                return Internal.d;
            }
            throw InvalidProtocolBufferException.g();
        }

        public int M() throws InvalidProtocolBufferException {
            int i = this.l;
            if (this.j - i < 4) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.h;
            this.l = i + 4;
            return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        }

        public long N() throws InvalidProtocolBufferException {
            int i = this.l;
            if (this.j - i < 8) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.h;
            this.l = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }

        public int O() {
            int i;
            int i2 = this.l;
            int i3 = this.j;
            if (i3 != i2) {
                byte[] bArr = this.h;
                int i4 = i2 + 1;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.l = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << 14) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << 21);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    int i12 = i2 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i12;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.l = i5;
                    return i;
                }
            }
            return (int) Q();
        }

        public long P() {
            long j;
            long j2;
            long j3;
            int i = this.l;
            int i2 = this.j;
            if (i2 != i) {
                byte[] bArr = this.h;
                int i3 = i + 1;
                byte b = bArr[i];
                if (b >= 0) {
                    this.l = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << 14) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << 21);
                            if (i9 < 0) {
                                long j4 = (-2080896) ^ i9;
                                i4 = i8;
                                j = j4;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (bArr[i8] << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    int i10 = i + 6;
                                    long j7 = j6 ^ (bArr[i4] << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (bArr[i10] << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i10 = i + 8;
                                            j7 = j6 ^ (bArr[i4] << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (bArr[i10] << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    int i11 = i + 10;
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i11;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i4 = i10;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    this.l = i4;
                    return j;
                }
            }
            return Q();
        }

        public long Q() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                j |= (r3 & 127) << i;
                if ((K() & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public final void R() {
            int i = this.j + this.k;
            this.j = i;
            int i2 = i - this.m;
            int i3 = this.p;
            if (i2 <= i3) {
                this.k = 0;
                return;
            }
            int i4 = i2 - i3;
            this.k = i4;
            this.j = i - i4;
        }

        public void S(int i) throws InvalidProtocolBufferException {
            if (i >= 0) {
                int i2 = this.j;
                int i3 = this.l;
                if (i <= i2 - i3) {
                    this.l = i3 + i;
                    return;
                }
            }
            if (i >= 0) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.g();
        }

        public final void T() throws InvalidProtocolBufferException {
            if (this.j - this.l >= 10) {
                U();
            } else {
                V();
            }
        }

        public final void U() throws InvalidProtocolBufferException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.h;
                int i2 = this.l;
                this.l = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public final void V() throws InvalidProtocolBufferException {
            for (int i = 0; i < 10; i++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void a(int i) throws InvalidProtocolBufferException {
            if (this.n != i) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int f() {
            return this.l - this.m;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean g() {
            return this.l == this.j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void o(int i) {
            this.p = i;
            R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int p(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iF = i + f();
            if (iF < 0) {
                throw InvalidProtocolBufferException.l();
            }
            int i2 = this.p;
            if (iF > i2) {
                throw InvalidProtocolBufferException.m();
            }
            this.p = iF;
            R();
            return i2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean q() {
            return P() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public ByteString r() {
            int iO = O();
            if (iO > 0) {
                int i = this.j;
                int i2 = this.l;
                if (iO <= i - i2) {
                    ByteString byteStringW = (this.i && this.o) ? ByteString.W(this.h, i2, iO) : ByteString.r(this.h, i2, iO);
                    this.l += iO;
                    return byteStringW;
                }
            }
            return iO == 0 ? ByteString.b : ByteString.V(L(iO));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double s() {
            return Double.longBitsToDouble(N());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int t() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int u() {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long v() {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float w() {
            return Float.intBitsToFloat(M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int x() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long y() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int z() {
            return M();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class IterableDirectByteBufferDecoder extends CodedInputStream {
        public final Iterable h;
        public final Iterator i;
        public ByteBuffer j;
        public final boolean k;
        public boolean l;
        public int m;
        public int n;
        public int o;
        public int p;
        public int q;
        public int r;
        public long s;
        public long t;
        public long u;
        public long v;

        public IterableDirectByteBufferDecoder(Iterable iterable, int i, boolean z) {
            super();
            this.o = Integer.MAX_VALUE;
            this.m = i;
            this.h = iterable;
            this.i = iterable.iterator();
            this.k = z;
            this.q = 0;
            this.r = 0;
            if (i != 0) {
                Y();
                return;
            }
            this.j = Internal.e;
            this.s = 0L;
            this.t = 0L;
            this.v = 0L;
            this.u = 0L;
        }

        private void T() {
            int i = this.m + this.n;
            this.m = i;
            int i2 = i - this.r;
            int i3 = this.o;
            if (i2 <= i3) {
                this.n = 0;
                return;
            }
            int i4 = i2 - i3;
            this.n = i4;
            this.m = i - i4;
        }

        private void W() throws InvalidProtocolBufferException {
            for (int i = 0; i < 10; i++) {
                if (M() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long A() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int B() {
            return CodedInputStream.d(Q());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long C() {
            return CodedInputStream.e(R());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String D() throws InvalidProtocolBufferException {
            int iQ = Q();
            if (iQ > 0) {
                long j = iQ;
                long j2 = this.v;
                long j3 = this.s;
                if (j <= j2 - j3) {
                    byte[] bArr = new byte[iQ];
                    UnsafeUtil.p(j3, bArr, 0L, j);
                    String str = new String(bArr, Internal.b);
                    this.s += j;
                    return str;
                }
            }
            if (iQ > 0 && iQ <= U()) {
                byte[] bArr2 = new byte[iQ];
                N(bArr2, 0, iQ);
                return new String(bArr2, Internal.b);
            }
            if (iQ == 0) {
                return "";
            }
            if (iQ < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String E() throws InvalidProtocolBufferException {
            int iQ = Q();
            if (iQ > 0) {
                long j = iQ;
                long j2 = this.v;
                long j3 = this.s;
                if (j <= j2 - j3) {
                    String strG = Utf8.g(this.j, (int) (j3 - this.t), iQ);
                    this.s += j;
                    return strG;
                }
            }
            if (iQ >= 0 && iQ <= U()) {
                byte[] bArr = new byte[iQ];
                N(bArr, 0, iQ);
                return Utf8.h(bArr, 0, iQ);
            }
            if (iQ == 0) {
                return "";
            }
            if (iQ <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int F() throws InvalidProtocolBufferException {
            if (g()) {
                this.p = 0;
                return 0;
            }
            int iQ = Q();
            this.p = iQ;
            if (WireFormat.a(iQ) != 0) {
                return this.p;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int G() {
            return Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long H() {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean I(int i) throws InvalidProtocolBufferException {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                W();
                return true;
            }
            if (iB == 1) {
                V(8);
                return true;
            }
            if (iB == 2) {
                V(Q());
                return true;
            }
            if (iB == 3) {
                J();
                a(WireFormat.c(WireFormat.a(i), 4));
                return true;
            }
            if (iB == 4) {
                c();
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            V(4);
            return true;
        }

        public final long K() {
            return this.v - this.s;
        }

        public final void L() throws InvalidProtocolBufferException {
            if (!this.i.hasNext()) {
                throw InvalidProtocolBufferException.m();
            }
            Y();
        }

        public byte M() throws InvalidProtocolBufferException {
            if (K() == 0) {
                L();
            }
            long j = this.s;
            this.s = 1 + j;
            return UnsafeUtil.x(j);
        }

        public final void N(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            if (i2 < 0 || i2 > U()) {
                if (i2 > 0) {
                    throw InvalidProtocolBufferException.m();
                }
                if (i2 != 0) {
                    throw InvalidProtocolBufferException.g();
                }
                return;
            }
            int i3 = i2;
            while (i3 > 0) {
                if (K() == 0) {
                    L();
                }
                int iMin = Math.min(i3, (int) K());
                long j = iMin;
                UnsafeUtil.p(this.s, bArr, (i2 - i3) + i, j);
                i3 -= iMin;
                this.s += j;
            }
        }

        public int O() {
            if (K() < 4) {
                return ((M() & 255) << 24) | (M() & 255) | ((M() & 255) << 8) | ((M() & 255) << 16);
            }
            long j = this.s;
            this.s = 4 + j;
            return (UnsafeUtil.x(j) & 255) | ((UnsafeUtil.x(1 + j) & 255) << 8) | ((UnsafeUtil.x(2 + j) & 255) << 16) | ((UnsafeUtil.x(j + 3) & 255) << 24);
        }

        public long P() {
            if (K() < 8) {
                return ((M() & 255) << 56) | (M() & 255) | ((M() & 255) << 8) | ((M() & 255) << 16) | ((M() & 255) << 24) | ((M() & 255) << 32) | ((M() & 255) << 40) | ((M() & 255) << 48);
            }
            this.s = 8 + this.s;
            return (UnsafeUtil.x(r13) & 255) | ((UnsafeUtil.x(1 + r13) & 255) << 8) | ((UnsafeUtil.x(2 + r13) & 255) << 16) | ((UnsafeUtil.x(3 + r13) & 255) << 24) | ((UnsafeUtil.x(4 + r13) & 255) << 32) | ((UnsafeUtil.x(5 + r13) & 255) << 40) | ((UnsafeUtil.x(6 + r13) & 255) << 48) | ((UnsafeUtil.x(r13 + 7) & 255) << 56);
        }

        public int Q() {
            int i;
            long j = this.s;
            if (this.v != j) {
                long j2 = j + 1;
                byte bX = UnsafeUtil.x(j);
                if (bX >= 0) {
                    this.s++;
                    return bX;
                }
                if (this.v - this.s >= 10) {
                    long j3 = 2 + j;
                    int iX = (UnsafeUtil.x(j2) << 7) ^ bX;
                    if (iX < 0) {
                        i = iX ^ (-128);
                    } else {
                        long j4 = 3 + j;
                        int iX2 = (UnsafeUtil.x(j3) << 14) ^ iX;
                        if (iX2 >= 0) {
                            i = iX2 ^ 16256;
                        } else {
                            long j5 = 4 + j;
                            int iX3 = iX2 ^ (UnsafeUtil.x(j4) << 21);
                            if (iX3 < 0) {
                                i = (-2080896) ^ iX3;
                            } else {
                                j4 = 5 + j;
                                byte bX2 = UnsafeUtil.x(j5);
                                int i2 = (iX3 ^ (bX2 << 28)) ^ 266354560;
                                if (bX2 < 0) {
                                    j5 = 6 + j;
                                    if (UnsafeUtil.x(j4) < 0) {
                                        j4 = 7 + j;
                                        if (UnsafeUtil.x(j5) < 0) {
                                            j5 = 8 + j;
                                            if (UnsafeUtil.x(j4) < 0) {
                                                j4 = 9 + j;
                                                if (UnsafeUtil.x(j5) < 0) {
                                                    long j6 = j + 10;
                                                    if (UnsafeUtil.x(j4) >= 0) {
                                                        i = i2;
                                                        j3 = j6;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i2;
                                }
                                i = i2;
                            }
                            j3 = j5;
                        }
                        j3 = j4;
                    }
                    this.s = j3;
                    return i;
                }
            }
            return (int) S();
        }

        public long R() {
            long j;
            long j2;
            long j3;
            long j4 = this.s;
            if (this.v != j4) {
                long j5 = j4 + 1;
                byte bX = UnsafeUtil.x(j4);
                if (bX >= 0) {
                    this.s++;
                    return bX;
                }
                if (this.v - this.s >= 10) {
                    long j6 = 2 + j4;
                    int iX = (UnsafeUtil.x(j5) << 7) ^ bX;
                    if (iX < 0) {
                        j = iX ^ (-128);
                    } else {
                        long j7 = 3 + j4;
                        int iX2 = (UnsafeUtil.x(j6) << 14) ^ iX;
                        if (iX2 >= 0) {
                            j = iX2 ^ 16256;
                            j6 = j7;
                        } else {
                            long j8 = 4 + j4;
                            int iX3 = iX2 ^ (UnsafeUtil.x(j7) << 21);
                            if (iX3 < 0) {
                                j = (-2080896) ^ iX3;
                                j6 = j8;
                            } else {
                                long j9 = 5 + j4;
                                long jX = (UnsafeUtil.x(j8) << 28) ^ iX3;
                                if (jX >= 0) {
                                    j3 = 266354560;
                                } else {
                                    long j10 = 6 + j4;
                                    long jX2 = jX ^ (UnsafeUtil.x(j9) << 35);
                                    if (jX2 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        j9 = 7 + j4;
                                        jX = jX2 ^ (UnsafeUtil.x(j10) << 42);
                                        if (jX >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            j10 = 8 + j4;
                                            jX2 = jX ^ (UnsafeUtil.x(j9) << 49);
                                            if (jX2 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                j9 = 9 + j4;
                                                long jX3 = (jX2 ^ (UnsafeUtil.x(j10) << 56)) ^ 71499008037633920L;
                                                if (jX3 < 0) {
                                                    long j11 = j4 + 10;
                                                    if (UnsafeUtil.x(j9) >= 0) {
                                                        j6 = j11;
                                                        j = jX3;
                                                    }
                                                } else {
                                                    j = jX3;
                                                    j6 = j9;
                                                }
                                            }
                                        }
                                    }
                                    j = j2 ^ jX2;
                                    j6 = j10;
                                }
                                j = j3 ^ jX;
                                j6 = j9;
                            }
                        }
                    }
                    this.s = j6;
                    return j;
                }
            }
            return S();
        }

        public long S() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                j |= (r3 & 127) << i;
                if ((M() & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public final int U() {
            return (int) (((this.m - this.q) - this.s) + this.t);
        }

        public void V(int i) throws InvalidProtocolBufferException {
            if (i < 0 || i > ((this.m - this.q) - this.s) + this.t) {
                if (i >= 0) {
                    throw InvalidProtocolBufferException.m();
                }
                throw InvalidProtocolBufferException.g();
            }
            while (i > 0) {
                if (K() == 0) {
                    L();
                }
                int iMin = Math.min(i, (int) K());
                i -= iMin;
                this.s += iMin;
            }
        }

        public final ByteBuffer X(int i, int i2) {
            int iPosition = this.j.position();
            int iLimit = this.j.limit();
            ByteBuffer byteBuffer = this.j;
            try {
                try {
                    byteBuffer.position(i);
                    byteBuffer.limit(i2);
                    return this.j.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.m();
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        public final void Y() {
            ByteBuffer byteBuffer = (ByteBuffer) this.i.next();
            this.j = byteBuffer;
            this.q += (int) (this.s - this.t);
            long jPosition = byteBuffer.position();
            this.s = jPosition;
            this.t = jPosition;
            this.v = this.j.limit();
            long jK = UnsafeUtil.k(this.j);
            this.u = jK;
            this.s += jK;
            this.t += jK;
            this.v += jK;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void a(int i) throws InvalidProtocolBufferException {
            if (this.p != i) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int f() {
            return (int) (((this.q - this.r) + this.s) - this.t);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean g() {
            return (((long) this.q) + this.s) - this.t == ((long) this.m);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void o(int i) {
            this.o = i;
            T();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int p(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iF = i + f();
            int i2 = this.o;
            if (iF > i2) {
                throw InvalidProtocolBufferException.m();
            }
            this.o = iF;
            T();
            return i2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean q() {
            return R() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public ByteString r() throws InvalidProtocolBufferException {
            int iQ = Q();
            if (iQ > 0) {
                long j = iQ;
                long j2 = this.v;
                long j3 = this.s;
                if (j <= j2 - j3) {
                    if (this.k && this.l) {
                        int i = (int) (j3 - this.u);
                        ByteString byteStringU = ByteString.U(X(i, iQ + i));
                        this.s += j;
                        return byteStringU;
                    }
                    byte[] bArr = new byte[iQ];
                    UnsafeUtil.p(j3, bArr, 0L, j);
                    this.s += j;
                    return ByteString.V(bArr);
                }
            }
            if (iQ <= 0 || iQ > U()) {
                if (iQ == 0) {
                    return ByteString.b;
                }
                if (iQ < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.m();
            }
            if (!this.k || !this.l) {
                byte[] bArr2 = new byte[iQ];
                N(bArr2, 0, iQ);
                return ByteString.V(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (iQ > 0) {
                if (K() == 0) {
                    L();
                }
                int iMin = Math.min(iQ, (int) K());
                int i2 = (int) (this.s - this.u);
                arrayList.add(ByteString.U(X(i2, i2 + iMin)));
                iQ -= iMin;
                this.s += iMin;
            }
            return ByteString.i(arrayList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double s() {
            return Double.longBitsToDouble(P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int t() {
            return Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int u() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long v() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float w() {
            return Float.intBitsToFloat(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int x() {
            return Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long y() {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int z() {
            return O();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class StreamDecoder extends CodedInputStream {
        public final InputStream h;
        public final byte[] i;
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;
        public int o;
        public RefillCallback p;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public interface RefillCallback {
            void a();
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class SkippedDataSink implements RefillCallback {
            public int a;
            public ByteArrayOutputStream b;
            public final /* synthetic */ StreamDecoder c;

            @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.RefillCallback
            public void a() {
                if (this.b == null) {
                    this.b = new ByteArrayOutputStream();
                }
                this.b.write(this.c.i, this.a, this.c.l - this.a);
                this.a = 0;
            }
        }

        public StreamDecoder(InputStream inputStream, int i) {
            super();
            this.o = Integer.MAX_VALUE;
            this.p = null;
            Internal.b(inputStream, "input");
            this.h = inputStream;
            this.i = new byte[i];
            this.j = 0;
            this.l = 0;
            this.n = 0;
        }

        public static int M(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e) {
                e.j();
                throw e;
            }
        }

        public static int N(InputStream inputStream, byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i, i2);
            } catch (InvalidProtocolBufferException e) {
                e.j();
                throw e;
            }
        }

        private void Y() {
            int i = this.j + this.k;
            this.j = i;
            int i2 = this.n + i;
            int i3 = this.o;
            if (i2 <= i3) {
                this.k = 0;
                return;
            }
            int i4 = i2 - i3;
            this.k = i4;
            this.j = i - i4;
        }

        public static long a0(InputStream inputStream, long j) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j);
            } catch (InvalidProtocolBufferException e) {
                e.j();
                throw e;
            }
        }

        private void d0() throws InvalidProtocolBufferException {
            if (this.j - this.l >= 10) {
                e0();
            } else {
                f0();
            }
        }

        private void e0() throws InvalidProtocolBufferException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.i;
                int i2 = this.l;
                this.l = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void f0() throws InvalidProtocolBufferException {
            for (int i = 0; i < 10; i++) {
                if (P() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long A() {
            return U();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int B() {
            return CodedInputStream.d(V());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long C() {
            return CodedInputStream.e(W());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String D() throws InvalidProtocolBufferException {
            int iV = V();
            if (iV > 0) {
                int i = this.j;
                int i2 = this.l;
                if (iV <= i - i2) {
                    String str = new String(this.i, i2, iV, Internal.b);
                    this.l += iV;
                    return str;
                }
            }
            if (iV == 0) {
                return "";
            }
            if (iV < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (iV > this.j) {
                return new String(Q(iV, false), Internal.b);
            }
            Z(iV);
            String str2 = new String(this.i, this.l, iV, Internal.b);
            this.l += iV;
            return str2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String E() throws IOException {
            byte[] bArrQ;
            int iV = V();
            int i = this.l;
            int i2 = this.j;
            if (iV <= i2 - i && iV > 0) {
                bArrQ = this.i;
                this.l = i + iV;
            } else {
                if (iV == 0) {
                    return "";
                }
                if (iV < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                i = 0;
                if (iV <= i2) {
                    Z(iV);
                    bArrQ = this.i;
                    this.l = iV;
                } else {
                    bArrQ = Q(iV, false);
                }
            }
            return Utf8.h(bArrQ, i, iV);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int F() throws InvalidProtocolBufferException {
            if (g()) {
                this.m = 0;
                return 0;
            }
            int iV = V();
            this.m = iV;
            if (WireFormat.a(iV) != 0) {
                return this.m;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int G() {
            return V();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long H() {
            return W();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean I(int i) throws InvalidProtocolBufferException {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                d0();
                return true;
            }
            if (iB == 1) {
                b0(8);
                return true;
            }
            if (iB == 2) {
                b0(V());
                return true;
            }
            if (iB == 3) {
                J();
                a(WireFormat.c(WireFormat.a(i), 4));
                return true;
            }
            if (iB == 4) {
                c();
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            b0(4);
            return true;
        }

        public final ByteString O(int i) throws IOException {
            byte[] bArrR = R(i);
            if (bArrR != null) {
                return ByteString.q(bArrR);
            }
            int i2 = this.l;
            int i3 = this.j;
            int length = i3 - i2;
            this.n += i3;
            this.l = 0;
            this.j = 0;
            List<byte[]> listS = S(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.i, i2, bArr, 0, length);
            for (byte[] bArr2 : listS) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.V(bArr);
        }

        public byte P() throws InvalidProtocolBufferException {
            if (this.l == this.j) {
                Z(1);
            }
            byte[] bArr = this.i;
            int i = this.l;
            this.l = i + 1;
            return bArr[i];
        }

        public final byte[] Q(int i, boolean z) throws IOException {
            byte[] bArrR = R(i);
            if (bArrR != null) {
                return z ? (byte[]) bArrR.clone() : bArrR;
            }
            int i2 = this.l;
            int i3 = this.j;
            int length = i3 - i2;
            this.n += i3;
            this.l = 0;
            this.j = 0;
            List<byte[]> listS = S(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.i, i2, bArr, 0, length);
            for (byte[] bArr2 : listS) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        public final byte[] R(int i) throws InvalidProtocolBufferException {
            if (i == 0) {
                return Internal.d;
            }
            if (i < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i2 = this.n;
            int i3 = this.l;
            int i4 = i2 + i3 + i;
            if (i4 - this.d > 0) {
                throw InvalidProtocolBufferException.l();
            }
            int i5 = this.o;
            if (i4 > i5) {
                b0((i5 - i2) - i3);
                throw InvalidProtocolBufferException.m();
            }
            int i6 = this.j - i3;
            int i7 = i - i6;
            if (i7 >= 4096 && i7 > M(this.h)) {
                return null;
            }
            byte[] bArr = new byte[i];
            System.arraycopy(this.i, this.l, bArr, 0, i6);
            this.n += this.j;
            this.l = 0;
            this.j = 0;
            while (i6 < i) {
                int iN = N(this.h, bArr, i6, i - i6);
                if (iN == -1) {
                    throw InvalidProtocolBufferException.m();
                }
                this.n += iN;
                i6 += iN;
            }
            return bArr;
        }

        public final List S(int i) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i > 0) {
                int iMin = Math.min(i, com.google.protobuf.CodedOutputStream.DEFAULT_BUFFER_SIZE);
                byte[] bArr = new byte[iMin];
                int i2 = 0;
                while (i2 < iMin) {
                    int i3 = this.h.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw InvalidProtocolBufferException.m();
                    }
                    this.n += i3;
                    i2 += i3;
                }
                i -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public int T() throws InvalidProtocolBufferException {
            int i = this.l;
            if (this.j - i < 4) {
                Z(4);
                i = this.l;
            }
            byte[] bArr = this.i;
            this.l = i + 4;
            return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        }

        public long U() throws InvalidProtocolBufferException {
            int i = this.l;
            if (this.j - i < 8) {
                Z(8);
                i = this.l;
            }
            byte[] bArr = this.i;
            this.l = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }

        public int V() {
            int i;
            int i2 = this.l;
            int i3 = this.j;
            if (i3 != i2) {
                byte[] bArr = this.i;
                int i4 = i2 + 1;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.l = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << 14) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << 21);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    int i12 = i2 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i12;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.l = i5;
                    return i;
                }
            }
            return (int) X();
        }

        public long W() {
            long j;
            long j2;
            long j3;
            int i = this.l;
            int i2 = this.j;
            if (i2 != i) {
                byte[] bArr = this.i;
                int i3 = i + 1;
                byte b = bArr[i];
                if (b >= 0) {
                    this.l = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << 14) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << 21);
                            if (i9 < 0) {
                                long j4 = (-2080896) ^ i9;
                                i4 = i8;
                                j = j4;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (bArr[i8] << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    int i10 = i + 6;
                                    long j7 = j6 ^ (bArr[i4] << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (bArr[i10] << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i10 = i + 8;
                                            j7 = j6 ^ (bArr[i4] << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (bArr[i10] << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    int i11 = i + 10;
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i11;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i4 = i10;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    this.l = i4;
                    return j;
                }
            }
            return X();
        }

        public long X() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                j |= (r3 & 127) << i;
                if ((P() & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public final void Z(int i) throws InvalidProtocolBufferException {
            if (g0(i)) {
                return;
            }
            if (i <= (this.d - this.n) - this.l) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.l();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void a(int i) throws InvalidProtocolBufferException {
            if (this.m != i) {
                throw InvalidProtocolBufferException.b();
            }
        }

        public void b0(int i) throws InvalidProtocolBufferException {
            int i2 = this.j;
            int i3 = this.l;
            if (i > i2 - i3 || i < 0) {
                c0(i);
            } else {
                this.l = i3 + i;
            }
        }

        public final void c0(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i2 = this.n;
            int i3 = this.l;
            int i4 = i2 + i3 + i;
            int i5 = this.o;
            if (i4 > i5) {
                b0((i5 - i2) - i3);
                throw InvalidProtocolBufferException.m();
            }
            int i6 = 0;
            if (this.p == null) {
                this.n = i2 + i3;
                int i7 = this.j - i3;
                this.j = 0;
                this.l = 0;
                i6 = i7;
                while (i6 < i) {
                    try {
                        long j = i - i6;
                        long jA0 = a0(this.h, j);
                        if (jA0 < 0 || jA0 > j) {
                            throw new IllegalStateException(this.h.getClass() + "#skip returned invalid result: " + jA0 + "\nThe InputStream implementation is buggy.");
                        }
                        if (jA0 == 0) {
                            break;
                        } else {
                            i6 += (int) jA0;
                        }
                    } finally {
                        this.n += i6;
                        Y();
                    }
                }
            }
            if (i6 >= i) {
                return;
            }
            int i8 = this.j;
            int i9 = i8 - this.l;
            this.l = i8;
            Z(1);
            while (true) {
                int i10 = i - i9;
                int i11 = this.j;
                if (i10 <= i11) {
                    this.l = i10;
                    return;
                } else {
                    i9 += i11;
                    this.l = i11;
                    Z(1);
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int f() {
            return this.n + this.l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean g() {
            return this.l == this.j && !g0(1);
        }

        public final boolean g0(int i) throws InvalidProtocolBufferException {
            int i2 = this.l;
            if (i2 + i <= this.j) {
                pz3.a("refillBuffer() called when ", i, " bytes were already available in buffer");
                return false;
            }
            int i3 = this.d;
            int i4 = this.n;
            if (i > (i3 - i4) - i2 || i4 + i2 + i > this.o) {
                return false;
            }
            RefillCallback refillCallback = this.p;
            if (refillCallback != null) {
                refillCallback.a();
            }
            int i5 = this.l;
            if (i5 > 0) {
                int i6 = this.j;
                if (i6 > i5) {
                    byte[] bArr = this.i;
                    System.arraycopy(bArr, i5, bArr, 0, i6 - i5);
                }
                this.n += i5;
                this.j -= i5;
                this.l = 0;
            }
            InputStream inputStream = this.h;
            byte[] bArr2 = this.i;
            int i7 = this.j;
            int iN = N(inputStream, bArr2, i7, Math.min(bArr2.length - i7, (this.d - this.n) - i7));
            if (iN == 0 || iN < -1 || iN > this.i.length) {
                g94.a(this.h.getClass(), iN);
                return false;
            }
            if (iN <= 0) {
                return false;
            }
            this.j += iN;
            Y();
            return this.j >= i || g0(i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void o(int i) {
            this.o = i;
            Y();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int p(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i2 = i + this.n + this.l;
            if (i2 < 0) {
                throw InvalidProtocolBufferException.l();
            }
            int i3 = this.o;
            if (i2 > i3) {
                throw InvalidProtocolBufferException.m();
            }
            this.o = i2;
            Y();
            return i3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean q() {
            return W() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public ByteString r() throws InvalidProtocolBufferException {
            int iV = V();
            int i = this.j;
            int i2 = this.l;
            if (iV <= i - i2 && iV > 0) {
                ByteString byteStringR = ByteString.r(this.i, i2, iV);
                this.l += iV;
                return byteStringR;
            }
            if (iV == 0) {
                return ByteString.b;
            }
            if (iV >= 0) {
                return O(iV);
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double s() {
            return Double.longBitsToDouble(U());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int t() {
            return V();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int u() {
            return T();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long v() {
            return U();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float w() {
            return Float.intBitsToFloat(T());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int x() {
            return V();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long y() {
            return W();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int z() {
            return T();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UnsafeDirectNioDecoder extends CodedInputStream {
        public final ByteBuffer h;
        public final boolean i;
        public final long j;
        public long k;
        public long l;
        public long m;
        public int n;
        public int o;
        public boolean p;
        public int q;

        public UnsafeDirectNioDecoder(ByteBuffer byteBuffer, boolean z) {
            super();
            this.q = Integer.MAX_VALUE;
            this.h = byteBuffer.duplicate();
            long jK = UnsafeUtil.k(byteBuffer);
            this.j = jK;
            this.k = byteBuffer.limit() + jK;
            long jPosition = jK + byteBuffer.position();
            this.l = jPosition;
            this.m = jPosition;
            this.i = z;
        }

        public static boolean L() {
            return UnsafeUtil.K();
        }

        private void S() {
            long j = this.k + this.n;
            this.k = j;
            int i = (int) (j - this.m);
            int i2 = this.q;
            if (i <= i2) {
                this.n = 0;
                return;
            }
            int i3 = i - i2;
            this.n = i3;
            this.k = j - i3;
        }

        private int T() {
            return (int) (this.k - this.l);
        }

        private void V() throws InvalidProtocolBufferException {
            if (T() >= 10) {
                W();
            } else {
                X();
            }
        }

        private void W() throws InvalidProtocolBufferException {
            for (int i = 0; i < 10; i++) {
                long j = this.l;
                this.l = 1 + j;
                if (UnsafeUtil.x(j) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void X() throws InvalidProtocolBufferException {
            for (int i = 0; i < 10; i++) {
                if (M() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long A() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int B() {
            return CodedInputStream.d(P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long C() {
            return CodedInputStream.e(Q());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String D() throws InvalidProtocolBufferException {
            int iP = P();
            if (iP <= 0 || iP > T()) {
                if (iP == 0) {
                    return "";
                }
                if (iP < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = new byte[iP];
            long j = iP;
            UnsafeUtil.p(this.l, bArr, 0L, j);
            String str = new String(bArr, Internal.b);
            this.l += j;
            return str;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String E() throws InvalidProtocolBufferException {
            int iP = P();
            if (iP > 0 && iP <= T()) {
                String strG = Utf8.g(this.h, K(this.l), iP);
                this.l += iP;
                return strG;
            }
            if (iP == 0) {
                return "";
            }
            if (iP <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int F() throws InvalidProtocolBufferException {
            if (g()) {
                this.o = 0;
                return 0;
            }
            int iP = P();
            this.o = iP;
            if (WireFormat.a(iP) != 0) {
                return this.o;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int G() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long H() {
            return Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean I(int i) throws InvalidProtocolBufferException {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                V();
                return true;
            }
            if (iB == 1) {
                U(8);
                return true;
            }
            if (iB == 2) {
                U(P());
                return true;
            }
            if (iB == 3) {
                J();
                a(WireFormat.c(WireFormat.a(i), 4));
                return true;
            }
            if (iB == 4) {
                c();
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            U(4);
            return true;
        }

        public final int K(long j) {
            return (int) (j - this.j);
        }

        public byte M() throws InvalidProtocolBufferException {
            long j = this.l;
            if (j == this.k) {
                throw InvalidProtocolBufferException.m();
            }
            this.l = 1 + j;
            return UnsafeUtil.x(j);
        }

        public int N() throws InvalidProtocolBufferException {
            long j = this.l;
            if (this.k - j < 4) {
                throw InvalidProtocolBufferException.m();
            }
            this.l = 4 + j;
            return (UnsafeUtil.x(j) & 255) | ((UnsafeUtil.x(1 + j) & 255) << 8) | ((UnsafeUtil.x(2 + j) & 255) << 16) | ((UnsafeUtil.x(j + 3) & 255) << 24);
        }

        public long O() throws InvalidProtocolBufferException {
            long j = this.l;
            if (this.k - j < 8) {
                throw InvalidProtocolBufferException.m();
            }
            this.l = 8 + j;
            return ((UnsafeUtil.x(j + 7) & 255) << 56) | (UnsafeUtil.x(j) & 255) | ((UnsafeUtil.x(1 + j) & 255) << 8) | ((UnsafeUtil.x(2 + j) & 255) << 16) | ((UnsafeUtil.x(3 + j) & 255) << 24) | ((UnsafeUtil.x(4 + j) & 255) << 32) | ((UnsafeUtil.x(5 + j) & 255) << 40) | ((UnsafeUtil.x(6 + j) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.x(r3) < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int P() {
            int i;
            long j = this.l;
            if (this.k != j) {
                long j2 = 1 + j;
                byte bX = UnsafeUtil.x(j);
                if (bX >= 0) {
                    this.l = j2;
                    return bX;
                }
                if (this.k - j2 >= 9) {
                    long j3 = 2 + j;
                    int iX = (UnsafeUtil.x(j2) << 7) ^ bX;
                    if (iX < 0) {
                        i = iX ^ (-128);
                    } else {
                        long j4 = 3 + j;
                        int iX2 = iX ^ (UnsafeUtil.x(j3) << 14);
                        if (iX2 >= 0) {
                            i = iX2 ^ 16256;
                        } else {
                            j3 = 4 + j;
                            int iX3 = iX2 ^ (UnsafeUtil.x(j4) << 21);
                            if (iX3 < 0) {
                                i = (-2080896) ^ iX3;
                            } else {
                                j4 = 5 + j;
                                byte bX2 = UnsafeUtil.x(j3);
                                int i2 = (iX3 ^ (bX2 << 28)) ^ 266354560;
                                if (bX2 < 0) {
                                    j3 = 6 + j;
                                    if (UnsafeUtil.x(j4) < 0) {
                                        j4 = 7 + j;
                                        if (UnsafeUtil.x(j3) < 0) {
                                            j3 = 8 + j;
                                            if (UnsafeUtil.x(j4) < 0) {
                                                j4 = j + 9;
                                                if (UnsafeUtil.x(j3) < 0) {
                                                    j3 = 10 + j;
                                                }
                                            }
                                        }
                                    }
                                    i = i2;
                                }
                                i = i2;
                            }
                        }
                        j3 = j4;
                    }
                    this.l = j3;
                    return i;
                }
            }
            return (int) R();
        }

        public long Q() {
            long j;
            long j2;
            long j3;
            int i;
            long j4 = this.l;
            if (this.k != j4) {
                long j5 = 1 + j4;
                byte bX = UnsafeUtil.x(j4);
                if (bX >= 0) {
                    this.l = j5;
                    return bX;
                }
                if (this.k - j5 >= 9) {
                    long j6 = 2 + j4;
                    int iX = (UnsafeUtil.x(j5) << 7) ^ bX;
                    if (iX >= 0) {
                        long j7 = 3 + j4;
                        int iX2 = iX ^ (UnsafeUtil.x(j6) << 14);
                        if (iX2 >= 0) {
                            j = iX2 ^ 16256;
                            j6 = j7;
                        } else {
                            j6 = 4 + j4;
                            int iX3 = iX2 ^ (UnsafeUtil.x(j7) << 21);
                            if (iX3 < 0) {
                                i = (-2080896) ^ iX3;
                            } else {
                                long j8 = 5 + j4;
                                long jX = iX3 ^ (UnsafeUtil.x(j6) << 28);
                                if (jX >= 0) {
                                    j3 = 266354560;
                                } else {
                                    long j9 = 6 + j4;
                                    long jX2 = jX ^ (UnsafeUtil.x(j8) << 35);
                                    if (jX2 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        j8 = 7 + j4;
                                        jX = jX2 ^ (UnsafeUtil.x(j9) << 42);
                                        if (jX >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            j9 = 8 + j4;
                                            jX2 = jX ^ (UnsafeUtil.x(j8) << 49);
                                            if (jX2 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                long j10 = j4 + 9;
                                                long jX3 = (jX2 ^ (UnsafeUtil.x(j9) << 56)) ^ 71499008037633920L;
                                                if (jX3 < 0) {
                                                    long j11 = j4 + 10;
                                                    if (UnsafeUtil.x(j10) >= 0) {
                                                        j6 = j11;
                                                        j = jX3;
                                                    }
                                                } else {
                                                    j = jX3;
                                                    j6 = j10;
                                                }
                                            }
                                        }
                                    }
                                    j = j2 ^ jX2;
                                    j6 = j9;
                                }
                                j = j3 ^ jX;
                                j6 = j8;
                            }
                        }
                        this.l = j6;
                        return j;
                    }
                    i = iX ^ (-128);
                    j = i;
                    this.l = j6;
                    return j;
                }
            }
            return R();
        }

        public long R() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                j |= (r3 & 127) << i;
                if ((M() & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void U(int i) throws InvalidProtocolBufferException {
            if (i >= 0 && i <= T()) {
                this.l += i;
            } else {
                if (i >= 0) {
                    throw InvalidProtocolBufferException.m();
                }
                throw InvalidProtocolBufferException.g();
            }
        }

        public final ByteBuffer Y(long j, long j2) {
            int iPosition = this.h.position();
            int iLimit = this.h.limit();
            ByteBuffer byteBuffer = this.h;
            try {
                try {
                    byteBuffer.position(K(j));
                    byteBuffer.limit(K(j2));
                    return this.h.slice();
                } catch (IllegalArgumentException e) {
                    InvalidProtocolBufferException invalidProtocolBufferExceptionM = InvalidProtocolBufferException.m();
                    invalidProtocolBufferExceptionM.initCause(e);
                    throw invalidProtocolBufferExceptionM;
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void a(int i) throws InvalidProtocolBufferException {
            if (this.o != i) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int f() {
            return (int) (this.l - this.m);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean g() {
            return this.l == this.k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void o(int i) {
            this.q = i;
            S();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int p(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iF = i + f();
            int i2 = this.q;
            if (iF > i2) {
                throw InvalidProtocolBufferException.m();
            }
            this.q = iF;
            S();
            return i2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean q() {
            return Q() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public ByteString r() throws InvalidProtocolBufferException {
            int iP = P();
            if (iP <= 0 || iP > T()) {
                if (iP == 0) {
                    return ByteString.b;
                }
                if (iP < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.m();
            }
            if (this.i && this.p) {
                long j = this.l;
                long j2 = iP;
                ByteBuffer byteBufferY = Y(j, j + j2);
                this.l += j2;
                return ByteString.U(byteBufferY);
            }
            byte[] bArr = new byte[iP];
            long j3 = iP;
            UnsafeUtil.p(this.l, bArr, 0L, j3);
            this.l += j3;
            return ByteString.V(bArr);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double s() {
            return Double.longBitsToDouble(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int t() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int u() {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long v() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float w() {
            return Float.intBitsToFloat(N());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int x() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long y() {
            return Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int z() {
            return N();
        }
    }

    private CodedInputStream() {
        this.c = g;
        this.d = Integer.MAX_VALUE;
        this.f = false;
    }

    public static int d(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long e(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static CodedInputStream h(InputStream inputStream) {
        return i(inputStream, com.google.protobuf.CodedOutputStream.DEFAULT_BUFFER_SIZE);
    }

    public static CodedInputStream i(InputStream inputStream, int i) {
        if (i > 0) {
            return inputStream == null ? l(Internal.d) : new StreamDecoder(inputStream, i);
        }
        kn.a("bufferSize must be > 0");
        return null;
    }

    public static CodedInputStream j(Iterable iterable, boolean z) {
        Iterator it = iterable.iterator();
        int i = 0;
        int iRemaining = 0;
        while (it.hasNext()) {
            ByteBuffer byteBuffer = (ByteBuffer) it.next();
            iRemaining += byteBuffer.remaining();
            i = byteBuffer.hasArray() ? i | 1 : byteBuffer.isDirect() ? i | 2 : i | 4;
        }
        return i == 2 ? new IterableDirectByteBufferDecoder(iterable, iRemaining, z) : h(new IterableByteBufferInputStream(iterable));
    }

    public static CodedInputStream k(ByteBuffer byteBuffer, boolean z) {
        if (byteBuffer.hasArray()) {
            return n(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z);
        }
        if (byteBuffer.isDirect() && UnsafeDirectNioDecoder.L()) {
            return new UnsafeDirectNioDecoder(byteBuffer, z);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return n(bArr, 0, iRemaining, true);
    }

    public static CodedInputStream l(byte[] bArr) {
        return m(bArr, 0, bArr.length);
    }

    public static CodedInputStream m(byte[] bArr, int i, int i2) {
        return n(bArr, i, i2, false);
    }

    public static CodedInputStream n(byte[] bArr, int i, int i2, boolean z) {
        ArrayDecoder arrayDecoder = new ArrayDecoder(bArr, i, i2, z);
        try {
            arrayDecoder.p(i2);
            return arrayDecoder;
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract long A();

    public abstract int B();

    public abstract long C();

    public abstract String D();

    public abstract String E();

    public abstract int F();

    public abstract int G();

    public abstract long H();

    public abstract boolean I(int i);

    public void J() throws InvalidProtocolBufferException {
        int iF;
        do {
            iF = F();
            if (iF == 0) {
                return;
            }
            b();
            this.b++;
            this.b--;
        } while (I(iF));
    }

    public abstract void a(int i);

    public void b() throws InvalidProtocolBufferException {
        if (this.a + this.b >= this.c) {
            throw InvalidProtocolBufferException.i();
        }
    }

    public void c() {
        if (this.b == 0) {
            a(0);
        }
    }

    public abstract int f();

    public abstract boolean g();

    public abstract void o(int i);

    public abstract int p(int i);

    public abstract boolean q();

    public abstract ByteString r();

    public abstract double s();

    public abstract int t();

    public abstract int u();

    public abstract long v();

    public abstract float w();

    public abstract int x();

    public abstract long y();

    public abstract int z();
}
