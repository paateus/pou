package com.google.protobuf;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.WireFormat;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class CodedInputStreamReader implements Reader {
    public final CodedInputStream a;
    public int b;
    public int c;
    public int d = 0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.protobuf.CodedInputStreamReader$1, reason: invalid class name */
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

    public CodedInputStreamReader(CodedInputStream codedInputStream) {
        CodedInputStream codedInputStream2 = (CodedInputStream) Internal.checkNotNull(codedInputStream, "input");
        this.a = codedInputStream2;
        codedInputStream2.wrapper = this;
    }

    public static CodedInputStreamReader Q(CodedInputStream codedInputStream) {
        CodedInputStreamReader codedInputStreamReader = codedInputStream.wrapper;
        return codedInputStreamReader != null ? codedInputStreamReader : new CodedInputStreamReader(codedInputStream);
    }

    private Object T(WireFormat.FieldType fieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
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
                kn.a("unsupported field type.");
                return null;
        }
    }

    private Object U(Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        Object objF = schema.f();
        R(objF, schema, extensionRegistryLite);
        schema.b(objF);
        return objF;
    }

    private Object V(Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        Object objF = schema.f();
        S(objF, schema, extensionRegistryLite);
        schema.b(objF);
        return objF;
    }

    private void X(int i) throws InvalidProtocolBufferException {
        if (this.a.getTotalBytesRead() != i) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private void Y(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.getTagWireType(this.b) != i) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    private void Z(int i) throws InvalidProtocolBufferException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    private void a0(int i) throws InvalidProtocolBufferException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.google.protobuf.Reader
    public void A(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof FloatArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 2) {
                int uInt32 = this.a.readUInt32();
                Z(uInt32);
                int totalBytesRead = this.a.getTotalBytesRead() + uInt32;
                do {
                    list.add(Float.valueOf(this.a.readFloat()));
                } while (this.a.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Float.valueOf(this.a.readFloat()));
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag = this.a.readTag();
                }
            } while (tag == this.b);
            this.d = tag;
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 2) {
            int uInt322 = this.a.readUInt32();
            Z(uInt322);
            int totalBytesRead2 = this.a.getTotalBytesRead() + uInt322;
            do {
                floatArrayList.addFloat(this.a.readFloat());
            } while (this.a.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            floatArrayList.addFloat(this.a.readFloat());
            if (this.a.isAtEnd()) {
                return;
            } else {
                tag2 = this.a.readTag();
            }
        } while (tag2 == this.b);
        this.d = tag2;
    }

    @Override // com.google.protobuf.Reader
    public int B() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.readInt32();
    }

    @Override // com.google.protobuf.Reader
    public boolean C() {
        int i;
        if (this.a.isAtEnd() || (i = this.b) == this.c) {
            return false;
        }
        return this.a.skipField(i);
    }

    @Override // com.google.protobuf.Reader
    public int D() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(5);
        return this.a.readSFixed32();
    }

    @Override // com.google.protobuf.Reader
    public void E(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int tag;
        if (WireFormat.getTagWireType(this.b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(z());
            if (this.a.isAtEnd()) {
                return;
            } else {
                tag = this.a.readTag();
            }
        } while (tag == this.b);
        this.d = tag;
    }

    @Override // com.google.protobuf.Reader
    public void F(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof DoubleArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 1) {
                do {
                    list.add(Double.valueOf(this.a.readDouble()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = this.a.readUInt32();
            a0(uInt32);
            int totalBytesRead = this.a.getTotalBytesRead() + uInt32;
            do {
                list.add(Double.valueOf(this.a.readDouble()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 1) {
            do {
                doubleArrayList.addDouble(this.a.readDouble());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt322 = this.a.readUInt32();
        a0(uInt322);
        int totalBytesRead2 = this.a.getTotalBytesRead() + uInt322;
        do {
            doubleArrayList.addDouble(this.a.readDouble());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public long G() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.readInt64();
    }

    @Override // com.google.protobuf.Reader
    public String H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return this.a.readStringRequireUtf8();
    }

    @Override // com.google.protobuf.Reader
    public void I(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 1) {
                do {
                    list.add(Long.valueOf(this.a.readFixed64()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = this.a.readUInt32();
            a0(uInt32);
            int totalBytesRead = this.a.getTotalBytesRead() + uInt32;
            do {
                list.add(Long.valueOf(this.a.readFixed64()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 1) {
            do {
                longArrayList.addLong(this.a.readFixed64());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt322 = this.a.readUInt32();
        a0(uInt322);
        int totalBytesRead2 = this.a.getTotalBytesRead() + uInt322;
        do {
            longArrayList.addLong(this.a.readFixed64());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public void J(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int tag;
        if (WireFormat.getTagWireType(this.b) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i = this.b;
        do {
            list.add(U(schema, extensionRegistryLite));
            if (this.a.isAtEnd() || this.d != 0) {
                return;
            } else {
                tag = this.a.readTag();
            }
        } while (tag == i);
        this.d = tag;
    }

    @Override // com.google.protobuf.Reader
    public Object K(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return V(Protobuf.a().c(cls), extensionRegistryLite);
    }

    @Override // com.google.protobuf.Reader
    public void L(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(3);
        R(obj, schema, extensionRegistryLite);
    }

    @Override // com.google.protobuf.Reader
    public void M(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int tag;
        if (WireFormat.getTagWireType(this.b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i = this.b;
        do {
            list.add(V(schema, extensionRegistryLite));
            if (this.a.isAtEnd() || this.d != 0) {
                return;
            } else {
                tag = this.a.readTag();
            }
        } while (tag == i);
        this.d = tag;
    }

    @Override // com.google.protobuf.Reader
    public Object N(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(3);
        return U(Protobuf.a().c(cls), extensionRegistryLite);
    }

    @Override // com.google.protobuf.Reader
    public void O(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        Y(2);
        S(obj, schema, extensionRegistryLite);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r7.a.popLimit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return;
     */
    @Override // com.google.protobuf.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void P(Map map, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        int iPushLimit = this.a.pushLimit(this.a.readUInt32());
        Object objT = metadata.b;
        Object objT2 = metadata.d;
        while (true) {
            try {
                int iW = w();
                if (iW == Integer.MAX_VALUE || this.a.isAtEnd()) {
                    break;
                }
                if (iW == 1) {
                    objT = T(metadata.a, null, null);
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
                    objT2 = T(metadata.c, metadata.d.getClass(), extensionRegistryLite);
                }
            } catch (Throwable th) {
                this.a.popLimit(iPushLimit);
                throw th;
            }
        }
    }

    public final void R(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        int i = this.c;
        this.c = WireFormat.makeTag(WireFormat.getTagFieldNumber(this.b), 4);
        try {
            schema.i(obj, this, extensionRegistryLite);
            if (this.b == this.c) {
            } else {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } finally {
            this.c = i;
        }
    }

    public final void S(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int uInt32 = this.a.readUInt32();
        CodedInputStream codedInputStream = this.a;
        if (codedInputStream.recursionDepth >= codedInputStream.recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iPushLimit = codedInputStream.pushLimit(uInt32);
        this.a.recursionDepth++;
        schema.i(obj, this, extensionRegistryLite);
        this.a.checkLastTagWas(0);
        r4.recursionDepth--;
        this.a.popLimit(iPushLimit);
    }

    public void W(List list, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int tag;
        int tag2;
        if (WireFormat.getTagWireType(this.b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        if (!(list instanceof LazyStringList) || z) {
            do {
                list.add(z ? H() : v());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag = this.a.readTag();
                }
            } while (tag == this.b);
            this.d = tag;
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        do {
            lazyStringList.add(z());
            if (this.a.isAtEnd()) {
                return;
            } else {
                tag2 = this.a.readTag();
            }
        } while (tag2 == this.b);
        this.d = tag2;
    }

    @Override // com.google.protobuf.Reader
    public void a(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.a.readSInt32()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.a.getTotalBytesRead() + this.a.readUInt32();
            do {
                list.add(Integer.valueOf(this.a.readSInt32()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            X(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.a.readSInt32());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.a.getTotalBytesRead() + this.a.readUInt32();
        do {
            intArrayList.addInt(this.a.readSInt32());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
        X(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public long b() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.readUInt64();
    }

    @Override // com.google.protobuf.Reader
    public long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(1);
        return this.a.readFixed64();
    }

    @Override // com.google.protobuf.Reader
    public void d(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 2) {
                int uInt32 = this.a.readUInt32();
                Z(uInt32);
                int totalBytesRead = this.a.getTotalBytesRead() + uInt32;
                do {
                    list.add(Integer.valueOf(this.a.readSFixed32()));
                } while (this.a.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.a.readSFixed32()));
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag = this.a.readTag();
                }
            } while (tag == this.b);
            this.d = tag;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 2) {
            int uInt322 = this.a.readUInt32();
            Z(uInt322);
            int totalBytesRead2 = this.a.getTotalBytesRead() + uInt322;
            do {
                intArrayList.addInt(this.a.readSFixed32());
            } while (this.a.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            intArrayList.addInt(this.a.readSFixed32());
            if (this.a.isAtEnd()) {
                return;
            } else {
                tag2 = this.a.readTag();
            }
        } while (tag2 == this.b);
        this.d = tag2;
    }

    @Override // com.google.protobuf.Reader
    public void e(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(this.a.readSInt64()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.a.getTotalBytesRead() + this.a.readUInt32();
            do {
                list.add(Long.valueOf(this.a.readSInt64()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            X(totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 0) {
            do {
                longArrayList.addLong(this.a.readSInt64());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.a.getTotalBytesRead() + this.a.readUInt32();
        do {
            longArrayList.addLong(this.a.readSInt64());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
        X(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public void f(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.a.readUInt32()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.a.getTotalBytesRead() + this.a.readUInt32();
            do {
                list.add(Integer.valueOf(this.a.readUInt32()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            X(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.a.readUInt32());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.a.getTotalBytesRead() + this.a.readUInt32();
        do {
            intArrayList.addInt(this.a.readUInt32());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
        X(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public int g() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(5);
        return this.a.readFixed32();
    }

    @Override // com.google.protobuf.Reader
    public boolean h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.readBool();
    }

    @Override // com.google.protobuf.Reader
    public long i() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(1);
        return this.a.readSFixed64();
    }

    @Override // com.google.protobuf.Reader
    public void j(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(this.a.readUInt64()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.a.getTotalBytesRead() + this.a.readUInt32();
            do {
                list.add(Long.valueOf(this.a.readUInt64()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            X(totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 0) {
            do {
                longArrayList.addLong(this.a.readUInt64());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.a.getTotalBytesRead() + this.a.readUInt32();
        do {
            longArrayList.addLong(this.a.readUInt64());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
        X(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public int k() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.readUInt32();
    }

    @Override // com.google.protobuf.Reader
    public void l(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(this.a.readInt64()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.a.getTotalBytesRead() + this.a.readUInt32();
            do {
                list.add(Long.valueOf(this.a.readInt64()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            X(totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 0) {
            do {
                longArrayList.addLong(this.a.readInt64());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.a.getTotalBytesRead() + this.a.readUInt32();
        do {
            longArrayList.addLong(this.a.readInt64());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
        X(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public void m(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 1) {
                do {
                    list.add(Long.valueOf(this.a.readSFixed64()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = this.a.readUInt32();
            a0(uInt32);
            int totalBytesRead = this.a.getTotalBytesRead() + uInt32;
            do {
                list.add(Long.valueOf(this.a.readSFixed64()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 1) {
            do {
                longArrayList.addLong(this.a.readSFixed64());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt322 = this.a.readUInt32();
        a0(uInt322);
        int totalBytesRead2 = this.a.getTotalBytesRead() + uInt322;
        do {
            longArrayList.addLong(this.a.readSFixed64());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public void n(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.a.readInt32()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.a.getTotalBytesRead() + this.a.readUInt32();
            do {
                list.add(Integer.valueOf(this.a.readInt32()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            X(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.a.readInt32());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.a.getTotalBytesRead() + this.a.readUInt32();
        do {
            intArrayList.addInt(this.a.readInt32());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
        X(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public void o(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.a.readEnum()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.a.getTotalBytesRead() + this.a.readUInt32();
            do {
                list.add(Integer.valueOf(this.a.readEnum()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            X(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.a.readEnum());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.a.getTotalBytesRead() + this.a.readUInt32();
        do {
            intArrayList.addInt(this.a.readEnum());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
        X(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public int p() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.readEnum();
    }

    @Override // com.google.protobuf.Reader
    public int q() {
        return this.b;
    }

    @Override // com.google.protobuf.Reader
    public void r(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 2) {
                int uInt32 = this.a.readUInt32();
                Z(uInt32);
                int totalBytesRead = this.a.getTotalBytesRead() + uInt32;
                do {
                    list.add(Integer.valueOf(this.a.readFixed32()));
                } while (this.a.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.a.readFixed32()));
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag = this.a.readTag();
                }
            } while (tag == this.b);
            this.d = tag;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 2) {
            int uInt322 = this.a.readUInt32();
            Z(uInt322);
            int totalBytesRead2 = this.a.getTotalBytesRead() + uInt322;
            do {
                intArrayList.addInt(this.a.readFixed32());
            } while (this.a.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            intArrayList.addInt(this.a.readFixed32());
            if (this.a.isAtEnd()) {
                return;
            } else {
                tag2 = this.a.readTag();
            }
        } while (tag2 == this.b);
        this.d = tag2;
    }

    @Override // com.google.protobuf.Reader
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(1);
        return this.a.readDouble();
    }

    @Override // com.google.protobuf.Reader
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(5);
        return this.a.readFloat();
    }

    @Override // com.google.protobuf.Reader
    public int s() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.readSInt32();
    }

    @Override // com.google.protobuf.Reader
    public long t() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.readSInt64();
    }

    @Override // com.google.protobuf.Reader
    public void u(List list) throws InvalidProtocolBufferException {
        int tag;
        int tag2;
        boolean z = list instanceof BooleanArrayList;
        int i = this.b;
        if (!z) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType == 0) {
                do {
                    list.add(Boolean.valueOf(this.a.readBool()));
                    if (this.a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.a.readTag();
                    }
                } while (tag == this.b);
                this.d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.a.getTotalBytesRead() + this.a.readUInt32();
            do {
                list.add(Boolean.valueOf(this.a.readBool()));
            } while (this.a.getTotalBytesRead() < totalBytesRead);
            X(totalBytesRead);
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(i);
        if (tagWireType2 == 0) {
            do {
                booleanArrayList.addBoolean(this.a.readBool());
                if (this.a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.a.readTag();
                }
            } while (tag2 == this.b);
            this.d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.a.getTotalBytesRead() + this.a.readUInt32();
        do {
            booleanArrayList.addBoolean(this.a.readBool());
        } while (this.a.getTotalBytesRead() < totalBytesRead2);
        X(totalBytesRead2);
    }

    @Override // com.google.protobuf.Reader
    public String v() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return this.a.readString();
    }

    @Override // com.google.protobuf.Reader
    public int w() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.readTag();
        }
        int i2 = this.b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.getTagFieldNumber(i2);
    }

    @Override // com.google.protobuf.Reader
    public void x(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(list, false);
    }

    @Override // com.google.protobuf.Reader
    public void y(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(list, true);
    }

    @Override // com.google.protobuf.Reader
    public ByteString z() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return this.a.readBytes();
    }
}
