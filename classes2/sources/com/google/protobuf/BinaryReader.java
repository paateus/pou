package com.google.protobuf;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.WireFormat;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
abstract class BinaryReader implements Reader {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.protobuf.BinaryReader$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SafeHeapReader extends BinaryReader {
        public final boolean a;
        public final byte[] b;
        public int c;
        public int d;
        public int e;
        public int f;

        @Override // com.google.protobuf.Reader
        public void A(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof FloatArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType == 2) {
                    int iB0 = b0();
                    l0(iB0);
                    int i4 = this.c + iB0;
                    while (this.c < i4) {
                        list.add(Float.valueOf(Float.intBitsToFloat(V())));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (b0() == this.e);
                this.c = i;
                return;
            }
            FloatArrayList floatArrayList = (FloatArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 == 2) {
                int iB02 = b0();
                l0(iB02);
                int i5 = this.c + iB02;
                while (this.c < i5) {
                    floatArrayList.addFloat(Float.intBitsToFloat(V()));
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                floatArrayList.addFloat(readFloat());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (b0() == this.e);
            this.c = i2;
        }

        @Override // com.google.protobuf.Reader
        public int B() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(0);
            return b0();
        }

        @Override // com.google.protobuf.Reader
        public boolean C() throws InvalidProtocolBufferException {
            int i;
            if (Q() || (i = this.e) == this.f) {
                return false;
            }
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 0) {
                j0();
                return true;
            }
            if (tagWireType == 1) {
                h0(8);
                return true;
            }
            if (tagWireType == 2) {
                h0(b0());
                return true;
            }
            if (tagWireType == 3) {
                i0();
                return true;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            h0(4);
            return true;
        }

        @Override // com.google.protobuf.Reader
        public int D() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(5);
            return U();
        }

        @Override // com.google.protobuf.Reader
        public void E(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i;
            if (WireFormat.getTagWireType(this.e) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(z());
                if (Q()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (b0() == this.e);
            this.c = i;
        }

        @Override // com.google.protobuf.Reader
        public void F(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof DoubleArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (b0() == this.e);
                    this.c = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = b0();
                m0(iB0);
                int i4 = this.c + iB0;
                while (this.c < i4) {
                    list.add(Double.valueOf(Double.longBitsToDouble(X())));
                }
                return;
            }
            DoubleArrayList doubleArrayList = (DoubleArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 == 1) {
                do {
                    doubleArrayList.addDouble(readDouble());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (b0() == this.e);
                this.c = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = b0();
            m0(iB02);
            int i5 = this.c + iB02;
            while (this.c < i5) {
                doubleArrayList.addDouble(Double.longBitsToDouble(X()));
            }
        }

        @Override // com.google.protobuf.Reader
        public long G() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(0);
            return c0();
        }

        @Override // com.google.protobuf.Reader
        public String H() {
            return Z(true);
        }

        @Override // com.google.protobuf.Reader
        public void I(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof LongArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType == 1) {
                    do {
                        list.add(Long.valueOf(c()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (b0() == this.e);
                    this.c = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = b0();
                m0(iB0);
                int i4 = this.c + iB0;
                while (this.c < i4) {
                    list.add(Long.valueOf(X()));
                }
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 == 1) {
                do {
                    longArrayList.addLong(c());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (b0() == this.e);
                this.c = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = b0();
            m0(iB02);
            int i5 = this.c + iB02;
            while (this.c < i5) {
                longArrayList.addLong(X());
            }
        }

        @Override // com.google.protobuf.Reader
        public void J(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i;
            if (WireFormat.getTagWireType(this.e) != 3) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int i2 = this.e;
            do {
                list.add(T(schema, extensionRegistryLite));
                if (Q()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (b0() == i2);
            this.c = i;
        }

        @Override // com.google.protobuf.Reader
        public Object K(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(2);
            return Y(Protobuf.a().c(cls), extensionRegistryLite);
        }

        @Override // com.google.protobuf.Reader
        public void L(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
            int i = this.f;
            this.f = WireFormat.makeTag(WireFormat.getTagFieldNumber(this.e), 4);
            try {
                schema.i(obj, this, extensionRegistryLite);
                if (this.e == this.f) {
                } else {
                    throw InvalidProtocolBufferException.parseFailure();
                }
            } finally {
                this.f = i;
            }
        }

        @Override // com.google.protobuf.Reader
        public void M(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i;
            if (WireFormat.getTagWireType(this.e) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int i2 = this.e;
            do {
                list.add(Y(schema, extensionRegistryLite));
                if (Q()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (b0() == i2);
            this.c = i;
        }

        @Override // com.google.protobuf.Reader
        public Object N(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(3);
            return T(Protobuf.a().c(cls), extensionRegistryLite);
        }

        @Override // com.google.protobuf.Reader
        public void O(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            int iB0 = b0();
            e0(iB0);
            int i = this.d;
            int i2 = this.c + iB0;
            this.d = i2;
            try {
                schema.i(obj, this, extensionRegistryLite);
                if (this.c == i2) {
                } else {
                    throw InvalidProtocolBufferException.parseFailure();
                }
            } finally {
                this.d = i;
            }
        }

        @Override // com.google.protobuf.Reader
        public void P(Map map, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            g0(2);
            int iB0 = b0();
            e0(iB0);
            int i = this.d;
            this.d = this.c + iB0;
            try {
                Object objS = metadata.b;
                Object objS2 = metadata.d;
                while (true) {
                    int iW = w();
                    if (iW == Integer.MAX_VALUE) {
                        map.put(objS, objS2);
                        return;
                    }
                    if (iW == 1) {
                        objS = S(metadata.a, null, null);
                    } else if (iW != 2) {
                        try {
                            if (!C()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!C()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        objS2 = S(metadata.c, metadata.d.getClass(), extensionRegistryLite);
                    }
                }
            } finally {
                this.d = i;
            }
        }

        public final boolean Q() {
            return this.c == this.d;
        }

        public final byte R() throws InvalidProtocolBufferException {
            int i = this.c;
            if (i == this.d) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.b;
            this.c = i + 1;
            return bArr[i];
        }

        public final Object S(WireFormat.FieldType fieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
            switch (AnonymousClass1.a[fieldType.ordinal()]) {
                case 1:
                    return Boolean.valueOf(h());
                case 2:
                    return z();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(p());
                case 5:
                    return Integer.valueOf(g());
                case 6:
                    return Long.valueOf(c());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(B());
                case 9:
                    return Long.valueOf(G());
                case 10:
                    return K(cls, extensionRegistryLite);
                case 11:
                    return Integer.valueOf(D());
                case 12:
                    return Long.valueOf(i());
                case 13:
                    return Integer.valueOf(s());
                case 14:
                    return Long.valueOf(t());
                case 15:
                    return H();
                case 16:
                    return Integer.valueOf(k());
                case 17:
                    return Long.valueOf(b());
                default:
                    v44.a("unsupported field type.");
                    return null;
            }
        }

        public final Object T(Schema schema, ExtensionRegistryLite extensionRegistryLite) {
            Object objF = schema.f();
            L(objF, schema, extensionRegistryLite);
            schema.b(objF);
            return objF;
        }

        public final int U() throws InvalidProtocolBufferException {
            e0(4);
            return V();
        }

        public final int V() {
            int i = this.c;
            byte[] bArr = this.b;
            this.c = i + 4;
            return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        }

        public final long W() throws InvalidProtocolBufferException {
            e0(8);
            return X();
        }

        public final long X() {
            int i = this.c;
            byte[] bArr = this.b;
            this.c = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }

        public final Object Y(Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Object objF = schema.f();
            O(objF, schema, extensionRegistryLite);
            schema.b(objF);
            return objF;
        }

        public String Z(boolean z) throws InvalidProtocolBufferException {
            g0(2);
            int iB0 = b0();
            if (iB0 == 0) {
                return "";
            }
            e0(iB0);
            if (z) {
                byte[] bArr = this.b;
                int i = this.c;
                if (!Utf8.u(bArr, i, i + iB0)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            String str = new String(this.b, this.c, iB0, Internal.UTF_8);
            this.c += iB0;
            return str;
        }

        @Override // com.google.protobuf.Reader
        public void a(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof IntArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iB0 = this.c + b0();
                    while (this.c < iB0) {
                        list.add(Integer.valueOf(CodedInputStream.decodeZigZag32(b0())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(s()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (b0() == this.e);
                this.c = i;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB02 = this.c + b0();
                while (this.c < iB02) {
                    intArrayList.addInt(CodedInputStream.decodeZigZag32(b0()));
                }
                return;
            }
            do {
                intArrayList.addInt(s());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (b0() == this.e);
            this.c = i2;
        }

        public void a0(List list, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i;
            int i2;
            if (WireFormat.getTagWireType(this.e) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            if (!(list instanceof LazyStringList) || z) {
                do {
                    list.add(Z(z));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (b0() == this.e);
                this.c = i;
                return;
            }
            LazyStringList lazyStringList = (LazyStringList) list;
            do {
                lazyStringList.add(z());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (b0() == this.e);
            this.c = i2;
        }

        @Override // com.google.protobuf.Reader
        public long b() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(0);
            return c0();
        }

        public final int b0() throws InvalidProtocolBufferException {
            int i;
            int i2 = this.c;
            int i3 = this.d;
            if (i3 == i2) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.b;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.c = i4;
                return b;
            }
            if (i3 - i4 < 9) {
                return (int) d0();
            }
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
                                            if (bArr[i7] < 0) {
                                                throw InvalidProtocolBufferException.malformedVarint();
                                            }
                                            i5 = i12;
                                            i = i11;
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
            this.c = i5;
            return i;
        }

        @Override // com.google.protobuf.Reader
        public long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(1);
            return W();
        }

        public long c0() throws InvalidProtocolBufferException {
            long j;
            long j2;
            long j3;
            int i = this.c;
            int i2 = this.d;
            if (i2 == i) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.b;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.c = i3;
                return b;
            }
            if (i2 - i3 < 9) {
                return d0();
            }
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
                                            if (bArr[i4] < 0) {
                                                throw InvalidProtocolBufferException.malformedVarint();
                                            }
                                            i4 = i11;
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
            this.c = i4;
            return j;
        }

        @Override // com.google.protobuf.Reader
        public void d(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof IntArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType == 2) {
                    int iB0 = b0();
                    l0(iB0);
                    int i4 = this.c + iB0;
                    while (this.c < i4) {
                        list.add(Integer.valueOf(V()));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Integer.valueOf(D()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (b0() == this.e);
                this.c = i;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 == 2) {
                int iB02 = b0();
                l0(iB02);
                int i5 = this.c + iB02;
                while (this.c < i5) {
                    intArrayList.addInt(V());
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                intArrayList.addInt(D());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (b0() == this.e);
            this.c = i2;
        }

        public final long d0() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                j |= (r3 & 127) << i;
                if ((R() & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.Reader
        public void e(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof LongArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iB0 = this.c + b0();
                    while (this.c < iB0) {
                        list.add(Long.valueOf(CodedInputStream.decodeZigZag64(c0())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(t()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (b0() == this.e);
                this.c = i;
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB02 = this.c + b0();
                while (this.c < iB02) {
                    longArrayList.addLong(CodedInputStream.decodeZigZag64(c0()));
                }
                return;
            }
            do {
                longArrayList.addLong(t());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (b0() == this.e);
            this.c = i2;
        }

        public final void e0(int i) throws InvalidProtocolBufferException {
            if (i < 0 || i > this.d - this.c) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        @Override // com.google.protobuf.Reader
        public void f(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof IntArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iB0 = this.c + b0();
                    while (this.c < iB0) {
                        list.add(Integer.valueOf(b0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(k()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (b0() == this.e);
                this.c = i;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB02 = this.c + b0();
                while (this.c < iB02) {
                    intArrayList.addInt(b0());
                }
                return;
            }
            do {
                intArrayList.addInt(k());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (b0() == this.e);
            this.c = i2;
        }

        public final void f0(int i) throws InvalidProtocolBufferException {
            if (this.c != i) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        @Override // com.google.protobuf.Reader
        public int g() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(5);
            return U();
        }

        public final void g0(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (WireFormat.getTagWireType(this.e) != i) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        @Override // com.google.protobuf.Reader
        public boolean h() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(0);
            return b0() != 0;
        }

        public final void h0(int i) throws InvalidProtocolBufferException {
            e0(i);
            this.c += i;
        }

        @Override // com.google.protobuf.Reader
        public long i() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(1);
            return W();
        }

        public final void i0() throws InvalidProtocolBufferException {
            int i = this.f;
            this.f = WireFormat.makeTag(WireFormat.getTagFieldNumber(this.e), 4);
            while (w() != Integer.MAX_VALUE && C()) {
            }
            if (this.e != this.f) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            this.f = i;
        }

        @Override // com.google.protobuf.Reader
        public void j(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof LongArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType == 0) {
                    do {
                        list.add(Long.valueOf(b()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (b0() == this.e);
                    this.c = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = this.c + b0();
                while (this.c < iB0) {
                    list.add(Long.valueOf(c0()));
                }
                f0(iB0);
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 == 0) {
                do {
                    longArrayList.addLong(b());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (b0() == this.e);
                this.c = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = this.c + b0();
            while (this.c < iB02) {
                longArrayList.addLong(c0());
            }
            f0(iB02);
        }

        public final void j0() throws InvalidProtocolBufferException {
            int i = this.d;
            int i2 = this.c;
            if (i - i2 >= 10) {
                byte[] bArr = this.b;
                int i3 = 0;
                while (i3 < 10) {
                    int i4 = i2 + 1;
                    if (bArr[i2] >= 0) {
                        this.c = i4;
                        return;
                    } else {
                        i3++;
                        i2 = i4;
                    }
                }
            }
            k0();
        }

        @Override // com.google.protobuf.Reader
        public int k() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(0);
            return b0();
        }

        public final void k0() throws InvalidProtocolBufferException {
            for (int i = 0; i < 10; i++) {
                if (R() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.Reader
        public void l(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof LongArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType == 0) {
                    do {
                        list.add(Long.valueOf(G()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (b0() == this.e);
                    this.c = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = this.c + b0();
                while (this.c < iB0) {
                    list.add(Long.valueOf(c0()));
                }
                f0(iB0);
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 == 0) {
                do {
                    longArrayList.addLong(G());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (b0() == this.e);
                this.c = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = this.c + b0();
            while (this.c < iB02) {
                longArrayList.addLong(c0());
            }
            f0(iB02);
        }

        public final void l0(int i) throws InvalidProtocolBufferException {
            e0(i);
            if ((i & 3) != 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        }

        @Override // com.google.protobuf.Reader
        public void m(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof LongArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType == 1) {
                    do {
                        list.add(Long.valueOf(i()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (b0() == this.e);
                    this.c = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = b0();
                m0(iB0);
                int i4 = this.c + iB0;
                while (this.c < i4) {
                    list.add(Long.valueOf(X()));
                }
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 == 1) {
                do {
                    longArrayList.addLong(i());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (b0() == this.e);
                this.c = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = b0();
            m0(iB02);
            int i5 = this.c + iB02;
            while (this.c < i5) {
                longArrayList.addLong(X());
            }
        }

        public final void m0(int i) throws InvalidProtocolBufferException {
            e0(i);
            if ((i & 7) != 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        }

        @Override // com.google.protobuf.Reader
        public void n(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof IntArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType == 0) {
                    do {
                        list.add(Integer.valueOf(B()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (b0() == this.e);
                    this.c = i;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = this.c + b0();
                while (this.c < iB0) {
                    list.add(Integer.valueOf(b0()));
                }
                f0(iB0);
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 == 0) {
                do {
                    intArrayList.addInt(B());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (b0() == this.e);
                this.c = i2;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = this.c + b0();
            while (this.c < iB02) {
                intArrayList.addInt(b0());
            }
            f0(iB02);
        }

        @Override // com.google.protobuf.Reader
        public void o(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof IntArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iB0 = this.c + b0();
                    while (this.c < iB0) {
                        list.add(Integer.valueOf(b0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(p()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (b0() == this.e);
                this.c = i;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB02 = this.c + b0();
                while (this.c < iB02) {
                    intArrayList.addInt(b0());
                }
                return;
            }
            do {
                intArrayList.addInt(p());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (b0() == this.e);
            this.c = i2;
        }

        @Override // com.google.protobuf.Reader
        public int p() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(0);
            return b0();
        }

        @Override // com.google.protobuf.Reader
        public int q() {
            return this.e;
        }

        @Override // com.google.protobuf.Reader
        public void r(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof IntArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType == 2) {
                    int iB0 = b0();
                    l0(iB0);
                    int i4 = this.c + iB0;
                    while (this.c < i4) {
                        list.add(Integer.valueOf(V()));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Integer.valueOf(g()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (b0() == this.e);
                this.c = i;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 == 2) {
                int iB02 = b0();
                l0(iB02);
                int i5 = this.c + iB02;
                while (this.c < i5) {
                    intArrayList.addInt(V());
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                intArrayList.addInt(g());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (b0() == this.e);
            this.c = i2;
        }

        @Override // com.google.protobuf.Reader
        public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(1);
            return Double.longBitsToDouble(W());
        }

        @Override // com.google.protobuf.Reader
        public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(5);
            return Float.intBitsToFloat(U());
        }

        @Override // com.google.protobuf.Reader
        public int s() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(0);
            return CodedInputStream.decodeZigZag32(b0());
        }

        @Override // com.google.protobuf.Reader
        public long t() throws InvalidProtocolBufferException.InvalidWireTypeException {
            g0(0);
            return CodedInputStream.decodeZigZag64(c0());
        }

        @Override // com.google.protobuf.Reader
        public void u(List list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            boolean z = list instanceof BooleanArrayList;
            int i3 = this.e;
            if (!z) {
                int tagWireType = WireFormat.getTagWireType(i3);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iB0 = this.c + b0();
                    while (this.c < iB0) {
                        list.add(Boolean.valueOf(b0() != 0));
                    }
                    f0(iB0);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(h()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (b0() == this.e);
                this.c = i;
                return;
            }
            BooleanArrayList booleanArrayList = (BooleanArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(i3);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB02 = this.c + b0();
                while (this.c < iB02) {
                    booleanArrayList.addBoolean(b0() != 0);
                }
                f0(iB02);
                return;
            }
            do {
                booleanArrayList.addBoolean(h());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (b0() == this.e);
            this.c = i2;
        }

        @Override // com.google.protobuf.Reader
        public String v() {
            return Z(false);
        }

        @Override // com.google.protobuf.Reader
        public int w() throws InvalidProtocolBufferException {
            if (Q()) {
                return Integer.MAX_VALUE;
            }
            int iB0 = b0();
            this.e = iB0;
            if (iB0 == this.f) {
                return Integer.MAX_VALUE;
            }
            return WireFormat.getTagFieldNumber(iB0);
        }

        @Override // com.google.protobuf.Reader
        public void x(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            a0(list, false);
        }

        @Override // com.google.protobuf.Reader
        public void y(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            a0(list, true);
        }

        @Override // com.google.protobuf.Reader
        public ByteString z() throws InvalidProtocolBufferException {
            g0(2);
            int iB0 = b0();
            if (iB0 == 0) {
                return ByteString.EMPTY;
            }
            e0(iB0);
            boolean z = this.a;
            byte[] bArr = this.b;
            ByteString byteStringWrap = z ? ByteString.wrap(bArr, this.c, iB0) : ByteString.copyFrom(bArr, this.c, iB0);
            this.c += iB0;
            return byteStringWrap;
        }
    }

    private BinaryReader() {
    }
}
