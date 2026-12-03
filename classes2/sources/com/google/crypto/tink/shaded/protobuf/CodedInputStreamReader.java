package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.MapEntryLite;
import com.google.crypto.tink.shaded.protobuf.WireFormat;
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
    /* renamed from: com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.d.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.g.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.s.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.k.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.o.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public CodedInputStreamReader(CodedInputStream codedInputStream) {
        CodedInputStream codedInputStream2 = (CodedInputStream) Internal.b(codedInputStream, "input");
        this.a = codedInputStream2;
        codedInputStream2.e = this;
    }

    public static CodedInputStreamReader Q(CodedInputStream codedInputStream) {
        CodedInputStreamReader codedInputStreamReader = codedInputStream.e;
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
                return N(cls, extensionRegistryLite);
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
        if (this.a.f() != i) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void Y(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.b(this.b) != i) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void Z(int i) throws InvalidProtocolBufferException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void a0(int i) throws InvalidProtocolBufferException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void A(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof FloatArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 2) {
                int iG = this.a.G();
                Z(iG);
                int iF3 = this.a.f() + iG;
                do {
                    list.add(Float.valueOf(this.a.w()));
                } while (this.a.f() < iF3);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Float.valueOf(this.a.w()));
                if (this.a.g()) {
                    return;
                } else {
                    iF = this.a.F();
                }
            } while (iF == this.b);
            this.d = iF;
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 2) {
            int iG2 = this.a.G();
            Z(iG2);
            int iF4 = this.a.f() + iG2;
            do {
                floatArrayList.addFloat(this.a.w());
            } while (this.a.f() < iF4);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            floatArrayList.addFloat(this.a.w());
            if (this.a.g()) {
                return;
            } else {
                iF2 = this.a.F();
            }
        } while (iF2 == this.b);
        this.d = iF2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public int B() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public boolean C() {
        int i;
        if (this.a.g() || (i = this.b) == this.c) {
            return false;
        }
        return this.a.I(i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public int D() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(5);
        return this.a.z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void E(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iF;
        if (WireFormat.b(this.b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(z());
            if (this.a.g()) {
                return;
            } else {
                iF = this.a.F();
            }
        } while (iF == this.b);
        this.d = iF;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void F(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof DoubleArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.a.s()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iG = this.a.G();
            a0(iG);
            int iF3 = this.a.f() + iG;
            do {
                list.add(Double.valueOf(this.a.s()));
            } while (this.a.f() < iF3);
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 1) {
            do {
                doubleArrayList.addDouble(this.a.s());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iG2 = this.a.G();
        a0(iG2);
        int iF4 = this.a.f() + iG2;
        do {
            doubleArrayList.addDouble(this.a.s());
        } while (this.a.f() < iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public long G() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public String H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return this.a.E();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void I(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.a.v()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iG = this.a.G();
            a0(iG);
            int iF3 = this.a.f() + iG;
            do {
                list.add(Long.valueOf(this.a.v()));
            } while (this.a.f() < iF3);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 1) {
            do {
                longArrayList.addLong(this.a.v());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iG2 = this.a.G();
        a0(iG2);
        int iF4 = this.a.f() + iG2;
        do {
            longArrayList.addLong(this.a.v());
        } while (this.a.f() < iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void J(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        Y(2);
        S(obj, schema, extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void K(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iF;
        if (WireFormat.b(this.b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i = this.b;
        do {
            list.add(V(schema, extensionRegistryLite));
            if (this.a.g() || this.d != 0) {
                return;
            } else {
                iF = this.a.F();
            }
        } while (iF == i);
        this.d = iF;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void L(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(3);
        R(obj, schema, extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public Object M(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(3);
        return U(Protobuf.a().c(cls), extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public Object N(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return V(Protobuf.a().c(cls), extensionRegistryLite);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        r7.a.o(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        return;
     */
    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void O(Map map, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        int iP = this.a.p(this.a.G());
        Object objT = metadata.b;
        Object objT2 = metadata.d;
        while (true) {
            try {
                int iW = w();
                if (iW == Integer.MAX_VALUE || this.a.g()) {
                    break;
                }
                if (iW == 1) {
                    objT = T(metadata.a, null, null);
                } else if (iW != 2) {
                    try {
                        if (!C()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException e) {
                        if (!C()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objT2 = T(metadata.c, metadata.d.getClass(), extensionRegistryLite);
                }
            } catch (Throwable th) {
                this.a.o(iP);
                throw th;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void P(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iF;
        if (WireFormat.b(this.b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i = this.b;
        do {
            list.add(U(schema, extensionRegistryLite));
            if (this.a.g() || this.d != 0) {
                return;
            } else {
                iF = this.a.F();
            }
        } while (iF == i);
        this.d = iF;
    }

    public final void R(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        int i = this.c;
        this.c = WireFormat.c(WireFormat.a(this.b), 4);
        try {
            schema.j(obj, this, extensionRegistryLite);
            if (this.b == this.c) {
            } else {
                throw InvalidProtocolBufferException.h();
            }
        } finally {
            this.c = i;
        }
    }

    public final void S(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int iG = this.a.G();
        this.a.b();
        int iP = this.a.p(iG);
        this.a.a++;
        schema.j(obj, this, extensionRegistryLite);
        this.a.a(0);
        r3.a--;
        this.a.o(iP);
    }

    public void W(List list, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iF;
        int iF2;
        if (WireFormat.b(this.b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof LazyStringList) || z) {
            do {
                list.add(z ? H() : v());
                if (this.a.g()) {
                    return;
                } else {
                    iF = this.a.F();
                }
            } while (iF == this.b);
            this.d = iF;
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        do {
            lazyStringList.w0(z());
            if (this.a.g()) {
                return;
            } else {
                iF2 = this.a.F();
            }
        } while (iF2 == this.b);
        this.d = iF2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void a(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.B()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF3 = this.a.f() + this.a.G();
            do {
                list.add(Integer.valueOf(this.a.B()));
            } while (this.a.f() < iF3);
            X(iF3);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 0) {
            do {
                intArrayList.addInt(this.a.B());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF4 = this.a.f() + this.a.G();
        do {
            intArrayList.addInt(this.a.B());
        } while (this.a.f() < iF4);
        X(iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public long b() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.H();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(1);
        return this.a.v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void d(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 2) {
                int iG = this.a.G();
                Z(iG);
                int iF3 = this.a.f() + iG;
                do {
                    list.add(Integer.valueOf(this.a.z()));
                } while (this.a.f() < iF3);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.a.z()));
                if (this.a.g()) {
                    return;
                } else {
                    iF = this.a.F();
                }
            } while (iF == this.b);
            this.d = iF;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 2) {
            int iG2 = this.a.G();
            Z(iG2);
            int iF4 = this.a.f() + iG2;
            do {
                intArrayList.addInt(this.a.z());
            } while (this.a.f() < iF4);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            intArrayList.addInt(this.a.z());
            if (this.a.g()) {
                return;
            } else {
                iF2 = this.a.F();
            }
        } while (iF2 == this.b);
        this.d = iF2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void e(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.C()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF3 = this.a.f() + this.a.G();
            do {
                list.add(Long.valueOf(this.a.C()));
            } while (this.a.f() < iF3);
            X(iF3);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 0) {
            do {
                longArrayList.addLong(this.a.C());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF4 = this.a.f() + this.a.G();
        do {
            longArrayList.addLong(this.a.C());
        } while (this.a.f() < iF4);
        X(iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void f(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.G()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF3 = this.a.f() + this.a.G();
            do {
                list.add(Integer.valueOf(this.a.G()));
            } while (this.a.f() < iF3);
            X(iF3);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 0) {
            do {
                intArrayList.addInt(this.a.G());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF4 = this.a.f() + this.a.G();
        do {
            intArrayList.addInt(this.a.G());
        } while (this.a.f() < iF4);
        X(iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public int g() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(5);
        return this.a.u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public boolean h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public long i() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(1);
        return this.a.A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void j(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.H()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF3 = this.a.f() + this.a.G();
            do {
                list.add(Long.valueOf(this.a.H()));
            } while (this.a.f() < iF3);
            X(iF3);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 0) {
            do {
                longArrayList.addLong(this.a.H());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF4 = this.a.f() + this.a.G();
        do {
            longArrayList.addLong(this.a.H());
        } while (this.a.f() < iF4);
        X(iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public int k() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.G();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void l(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.y()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF3 = this.a.f() + this.a.G();
            do {
                list.add(Long.valueOf(this.a.y()));
            } while (this.a.f() < iF3);
            X(iF3);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 0) {
            do {
                longArrayList.addLong(this.a.y());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF4 = this.a.f() + this.a.G();
        do {
            longArrayList.addLong(this.a.y());
        } while (this.a.f() < iF4);
        X(iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void m(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.a.A()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iG = this.a.G();
            a0(iG);
            int iF3 = this.a.f() + iG;
            do {
                list.add(Long.valueOf(this.a.A()));
            } while (this.a.f() < iF3);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 1) {
            do {
                longArrayList.addLong(this.a.A());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iG2 = this.a.G();
        a0(iG2);
        int iF4 = this.a.f() + iG2;
        do {
            longArrayList.addLong(this.a.A());
        } while (this.a.f() < iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void n(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.x()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF3 = this.a.f() + this.a.G();
            do {
                list.add(Integer.valueOf(this.a.x()));
            } while (this.a.f() < iF3);
            X(iF3);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 0) {
            do {
                intArrayList.addInt(this.a.x());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF4 = this.a.f() + this.a.G();
        do {
            intArrayList.addInt(this.a.x());
        } while (this.a.f() < iF4);
        X(iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void o(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.t()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF3 = this.a.f() + this.a.G();
            do {
                list.add(Integer.valueOf(this.a.t()));
            } while (this.a.f() < iF3);
            X(iF3);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 0) {
            do {
                intArrayList.addInt(this.a.t());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF4 = this.a.f() + this.a.G();
        do {
            intArrayList.addInt(this.a.t());
        } while (this.a.f() < iF4);
        X(iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public int p() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public int q() {
        return this.b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void r(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 2) {
                int iG = this.a.G();
                Z(iG);
                int iF3 = this.a.f() + iG;
                do {
                    list.add(Integer.valueOf(this.a.u()));
                } while (this.a.f() < iF3);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.a.u()));
                if (this.a.g()) {
                    return;
                } else {
                    iF = this.a.F();
                }
            } while (iF == this.b);
            this.d = iF;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 2) {
            int iG2 = this.a.G();
            Z(iG2);
            int iF4 = this.a.f() + iG2;
            do {
                intArrayList.addInt(this.a.u());
            } while (this.a.f() < iF4);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            intArrayList.addInt(this.a.u());
            if (this.a.g()) {
                return;
            } else {
                iF2 = this.a.F();
            }
        } while (iF2 == this.b);
        this.d = iF2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(1);
        return this.a.s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(5);
        return this.a.w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public int s() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.B();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public long t() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(0);
        return this.a.C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void u(List list) throws InvalidProtocolBufferException {
        int iF;
        int iF2;
        boolean z = list instanceof BooleanArrayList;
        int i = this.b;
        if (!z) {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.a.q()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iF = this.a.F();
                    }
                } while (iF == this.b);
                this.d = iF;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF3 = this.a.f() + this.a.G();
            do {
                list.add(Boolean.valueOf(this.a.q()));
            } while (this.a.f() < iF3);
            X(iF3);
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        int iB2 = WireFormat.b(i);
        if (iB2 == 0) {
            do {
                booleanArrayList.addBoolean(this.a.q());
                if (this.a.g()) {
                    return;
                } else {
                    iF2 = this.a.F();
                }
            } while (iF2 == this.b);
            this.d = iF2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF4 = this.a.f() + this.a.G();
        do {
            booleanArrayList.addBoolean(this.a.q());
        } while (this.a.f() < iF4);
        X(iF4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public String v() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return this.a.D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public int w() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.F();
        }
        int i2 = this.b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.a(i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void x(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public void y(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        W(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public ByteString z() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Y(2);
        return this.a.r();
    }
}
