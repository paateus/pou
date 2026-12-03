package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.MapEntryLite;
import com.google.crypto.tink.shaded.protobuf.WireFormat;
import com.google.crypto.tink.shaded.protobuf.Writer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class CodedOutputStreamWriter implements Writer {
    public final CodedOutputStream a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter$1, reason: invalid class name */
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
                a[WireFormat.FieldType.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.q.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.o.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.k.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public CodedOutputStreamWriter(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.b(codedOutputStream, "output");
        this.a = codedOutputStream2;
        codedOutputStream2.a = this;
    }

    public static CodedOutputStreamWriter B(CodedOutputStream codedOutputStream) {
        CodedOutputStreamWriter codedOutputStreamWriter = codedOutputStream.a;
        return codedOutputStreamWriter != null ? codedOutputStreamWriter : new CodedOutputStreamWriter(codedOutputStream);
    }

    private void X(int i, Object obj) {
        boolean z = obj instanceof String;
        CodedOutputStream codedOutputStream = this.a;
        if (z) {
            codedOutputStream.writeString(i, (String) obj);
        } else {
            codedOutputStream.A(i, (ByteString) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void A(int i, ByteString byteString) {
        this.a.A(i, byteString);
    }

    public final void C(int i, BooleanArrayList booleanArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < booleanArrayList.size()) {
                this.a.writeBool(i, booleanArrayList.getBoolean(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < booleanArrayList.size(); i3++) {
            iH += CodedOutputStream.H(booleanArrayList.getBoolean(i3));
        }
        this.a.i1(iH);
        while (i2 < booleanArrayList.size()) {
            this.a.J0(booleanArrayList.getBoolean(i2));
            i2++;
        }
    }

    public final void D(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeBool(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iH += CodedOutputStream.H(((Boolean) list.get(i3)).booleanValue());
        }
        this.a.i1(iH);
        while (i2 < list.size()) {
            this.a.J0(((Boolean) list.get(i2)).booleanValue());
            i2++;
        }
    }

    public final void E(int i, boolean z, Object obj, MapEntryLite.Metadata metadata) {
        this.a.h1(i, 2);
        this.a.i1(MapEntryLite.b(metadata, Boolean.valueOf(z), obj));
        MapEntryLite.e(this.a, metadata, Boolean.valueOf(z), obj);
    }

    public final void F(int i, MapEntryLite.Metadata metadata, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = ((Integer) it.next()).intValue();
            i2++;
        }
        Arrays.sort(iArr);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            Object obj = map.get(Integer.valueOf(i4));
            this.a.h1(i, 2);
            this.a.i1(MapEntryLite.b(metadata, Integer.valueOf(i4), obj));
            MapEntryLite.e(this.a, metadata, Integer.valueOf(i4), obj);
        }
    }

    public final void G(int i, MapEntryLite.Metadata metadata, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr[i2] = ((Long) it.next()).longValue();
            i2++;
        }
        Arrays.sort(jArr);
        for (int i3 = 0; i3 < size; i3++) {
            long j = jArr[i3];
            Object obj = map.get(Long.valueOf(j));
            this.a.h1(i, 2);
            this.a.i1(MapEntryLite.b(metadata, Long.valueOf(j), obj));
            MapEntryLite.e(this.a, metadata, Long.valueOf(j), obj);
        }
    }

    public final void H(int i, MapEntryLite.Metadata metadata, Map map) {
        switch (AnonymousClass1.a[metadata.a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    E(i, false, obj, metadata);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    E(i, true, obj2, metadata);
                    break;
                }
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                F(i, metadata, map);
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                G(i, metadata, map);
                break;
            case 12:
                I(i, metadata, map);
                break;
            default:
                on.a("does not support key type: ", metadata.a);
                break;
        }
    }

    public final void I(int i, MapEntryLite.Metadata metadata, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = (String) it.next();
            i2++;
        }
        Arrays.sort(strArr);
        for (int i3 = 0; i3 < size; i3++) {
            String str = strArr[i3];
            Object obj = map.get(str);
            this.a.h1(i, 2);
            this.a.i1(MapEntryLite.b(metadata, str, obj));
            MapEntryLite.e(this.a, metadata, str, obj);
        }
    }

    public final void J(int i, DoubleArrayList doubleArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < doubleArrayList.size()) {
                this.a.writeDouble(i, doubleArrayList.getDouble(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iM = 0;
        for (int i3 = 0; i3 < doubleArrayList.size(); i3++) {
            iM += CodedOutputStream.M(doubleArrayList.getDouble(i3));
        }
        this.a.i1(iM);
        while (i2 < doubleArrayList.size()) {
            this.a.N0(doubleArrayList.getDouble(i2));
            i2++;
        }
    }

    public final void K(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeDouble(i, ((Double) list.get(i2)).doubleValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iM = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM += CodedOutputStream.M(((Double) list.get(i3)).doubleValue());
        }
        this.a.i1(iM);
        while (i2 < list.size()) {
            this.a.N0(((Double) list.get(i2)).doubleValue());
            i2++;
        }
    }

    public final void L(int i, IntArrayList intArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < intArrayList.size()) {
                this.a.writeEnum(i, intArrayList.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < intArrayList.size(); i3++) {
            iO += CodedOutputStream.O(intArrayList.getInt(i3));
        }
        this.a.i1(iO);
        while (i2 < intArrayList.size()) {
            this.a.O0(intArrayList.getInt(i2));
            i2++;
        }
    }

    public final void M(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeEnum(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO += CodedOutputStream.O(((Integer) list.get(i3)).intValue());
        }
        this.a.i1(iO);
        while (i2 < list.size()) {
            this.a.O0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public final void N(int i, IntArrayList intArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < intArrayList.size()) {
                this.a.writeFixed32(i, intArrayList.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < intArrayList.size(); i3++) {
            iQ += CodedOutputStream.Q(intArrayList.getInt(i3));
        }
        this.a.i1(iQ);
        while (i2 < intArrayList.size()) {
            this.a.P0(intArrayList.getInt(i2));
            i2++;
        }
    }

    public final void O(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeFixed32(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iQ += CodedOutputStream.Q(((Integer) list.get(i3)).intValue());
        }
        this.a.i1(iQ);
        while (i2 < list.size()) {
            this.a.P0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public final void P(int i, LongArrayList longArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < longArrayList.size()) {
                this.a.writeFixed64(i, longArrayList.getLong(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iS = 0;
        for (int i3 = 0; i3 < longArrayList.size(); i3++) {
            iS += CodedOutputStream.S(longArrayList.getLong(i3));
        }
        this.a.i1(iS);
        while (i2 < longArrayList.size()) {
            this.a.Q0(longArrayList.getLong(i2));
            i2++;
        }
    }

    public final void Q(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeFixed64(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iS = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iS += CodedOutputStream.S(((Long) list.get(i3)).longValue());
        }
        this.a.i1(iS);
        while (i2 < list.size()) {
            this.a.Q0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public final void R(int i, FloatArrayList floatArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < floatArrayList.size()) {
                this.a.writeFloat(i, floatArrayList.getFloat(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iU = 0;
        for (int i3 = 0; i3 < floatArrayList.size(); i3++) {
            iU += CodedOutputStream.U(floatArrayList.getFloat(i3));
        }
        this.a.i1(iU);
        while (i2 < floatArrayList.size()) {
            this.a.R0(floatArrayList.getFloat(i2));
            i2++;
        }
    }

    public final void S(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeFloat(i, ((Float) list.get(i2)).floatValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iU = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iU += CodedOutputStream.U(((Float) list.get(i3)).floatValue());
        }
        this.a.i1(iU);
        while (i2 < list.size()) {
            this.a.R0(((Float) list.get(i2)).floatValue());
            i2++;
        }
    }

    public final void T(int i, IntArrayList intArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < intArrayList.size()) {
                this.a.writeInt32(i, intArrayList.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < intArrayList.size(); i3++) {
            iY += CodedOutputStream.Y(intArrayList.getInt(i3));
        }
        this.a.i1(iY);
        while (i2 < intArrayList.size()) {
            this.a.W0(intArrayList.getInt(i2));
            i2++;
        }
    }

    public final void U(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeInt32(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += CodedOutputStream.Y(((Integer) list.get(i3)).intValue());
        }
        this.a.i1(iY);
        while (i2 < list.size()) {
            this.a.W0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public final void V(int i, LongArrayList longArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < longArrayList.size()) {
                this.a.writeInt64(i, longArrayList.getLong(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iA0 = 0;
        for (int i3 = 0; i3 < longArrayList.size(); i3++) {
            iA0 += CodedOutputStream.a0(longArrayList.getLong(i3));
        }
        this.a.i1(iA0);
        while (i2 < longArrayList.size()) {
            this.a.X0(longArrayList.getLong(i2));
            i2++;
        }
    }

    public final void W(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeInt64(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iA0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA0 += CodedOutputStream.a0(((Long) list.get(i3)).longValue());
        }
        this.a.i1(iA0);
        while (i2 < list.size()) {
            this.a.X0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public final void Y(int i, IntArrayList intArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < intArrayList.size()) {
                this.a.writeSFixed32(i, intArrayList.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iL0 = 0;
        for (int i3 = 0; i3 < intArrayList.size(); i3++) {
            iL0 += CodedOutputStream.l0(intArrayList.getInt(i3));
        }
        this.a.i1(iL0);
        while (i2 < intArrayList.size()) {
            this.a.c1(intArrayList.getInt(i2));
            i2++;
        }
    }

    public final void Z(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeSFixed32(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iL0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iL0 += CodedOutputStream.l0(((Integer) list.get(i3)).intValue());
        }
        this.a.i1(iL0);
        while (i2 < list.size()) {
            this.a.c1(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void a(int i, List list, boolean z) {
        if (list instanceof FloatArrayList) {
            R(i, (FloatArrayList) list, z);
        } else {
            S(i, list, z);
        }
    }

    public final void a0(int i, LongArrayList longArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < longArrayList.size()) {
                this.a.writeSFixed64(i, longArrayList.getLong(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iN0 = 0;
        for (int i3 = 0; i3 < longArrayList.size(); i3++) {
            iN0 += CodedOutputStream.n0(longArrayList.getLong(i3));
        }
        this.a.i1(iN0);
        while (i2 < longArrayList.size()) {
            this.a.d1(longArrayList.getLong(i2));
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void b(int i, Object obj) {
        boolean z = obj instanceof ByteString;
        CodedOutputStream codedOutputStream = this.a;
        if (z) {
            codedOutputStream.b1(i, (ByteString) obj);
        } else {
            codedOutputStream.a1(i, (MessageLite) obj);
        }
    }

    public final void b0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeSFixed64(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iN0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iN0 += CodedOutputStream.n0(((Long) list.get(i3)).longValue());
        }
        this.a.i1(iN0);
        while (i2 < list.size()) {
            this.a.d1(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void c(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            a0(i, (LongArrayList) list, z);
        } else {
            b0(i, list, z);
        }
    }

    public final void c0(int i, IntArrayList intArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < intArrayList.size()) {
                this.a.writeSInt32(i, intArrayList.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iP0 = 0;
        for (int i3 = 0; i3 < intArrayList.size(); i3++) {
            iP0 += CodedOutputStream.p0(intArrayList.getInt(i3));
        }
        this.a.i1(iP0);
        while (i2 < intArrayList.size()) {
            this.a.e1(intArrayList.getInt(i2));
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void d(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            i0(i, (LongArrayList) list, z);
        } else {
            j0(i, list, z);
        }
    }

    public void d0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeSInt32(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iP0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP0 += CodedOutputStream.p0(((Integer) list.get(i3)).intValue());
        }
        this.a.i1(iP0);
        while (i2 < list.size()) {
            this.a.e1(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public Writer.FieldOrder e() {
        return Writer.FieldOrder.ASCENDING;
    }

    public final void e0(int i, LongArrayList longArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < longArrayList.size()) {
                this.a.writeSInt64(i, longArrayList.getLong(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iR0 = 0;
        for (int i3 = 0; i3 < longArrayList.size(); i3++) {
            iR0 += CodedOutputStream.r0(longArrayList.getLong(i3));
        }
        this.a.i1(iR0);
        while (i2 < longArrayList.size()) {
            this.a.f1(longArrayList.getLong(i2));
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void f(int i, List list) {
        int i2 = 0;
        if (!(list instanceof LazyStringList)) {
            while (i2 < list.size()) {
                this.a.writeString(i, (String) list.get(i2));
                i2++;
            }
        } else {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i2 < list.size()) {
                X(i, lazyStringList.getRaw(i2));
                i2++;
            }
        }
    }

    public final void f0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeSInt64(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iR0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR0 += CodedOutputStream.r0(((Long) list.get(i3)).longValue());
        }
        this.a.i1(iR0);
        while (i2 < list.size()) {
            this.a.f1(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void g(int i, Object obj) {
        this.a.Y0(i, (MessageLite) obj);
    }

    public final void g0(int i, IntArrayList intArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < intArrayList.size()) {
                this.a.writeUInt32(i, intArrayList.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iW0 = 0;
        for (int i3 = 0; i3 < intArrayList.size(); i3++) {
            iW0 += CodedOutputStream.w0(intArrayList.getInt(i3));
        }
        this.a.i1(iW0);
        while (i2 < intArrayList.size()) {
            this.a.i1(intArrayList.getInt(i2));
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void h(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            T(i, (IntArrayList) list, z);
        } else {
            U(i, list, z);
        }
    }

    public void h0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeUInt32(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iW0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iW0 += CodedOutputStream.w0(((Integer) list.get(i3)).intValue());
        }
        this.a.i1(iW0);
        while (i2 < list.size()) {
            this.a.i1(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void i(int i) {
        this.a.h1(i, 3);
    }

    public final void i0(int i, LongArrayList longArrayList, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < longArrayList.size()) {
                this.a.writeUInt64(i, longArrayList.getLong(i2));
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iY0 = 0;
        for (int i3 = 0; i3 < longArrayList.size(); i3++) {
            iY0 += CodedOutputStream.y0(longArrayList.getLong(i3));
        }
        this.a.i1(iY0);
        while (i2 < longArrayList.size()) {
            this.a.j1(longArrayList.getLong(i2));
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void j(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            P(i, (LongArrayList) list, z);
        } else {
            Q(i, list, z);
        }
    }

    public final void j0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.writeUInt64(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.h1(i, 2);
        int iY0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY0 += CodedOutputStream.y0(((Long) list.get(i3)).longValue());
        }
        this.a.i1(iY0);
        while (i2 < list.size()) {
            this.a.j1(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void k(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            Y(i, (IntArrayList) list, z);
        } else {
            Z(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void l(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            N(i, (IntArrayList) list, z);
        } else {
            O(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void m(int i, List list, boolean z) {
        if (list instanceof BooleanArrayList) {
            C(i, (BooleanArrayList) list, z);
        } else {
            D(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void n(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            g0(i, (IntArrayList) list, z);
        } else {
            h0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void o(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            e0(i, (LongArrayList) list, z);
        } else {
            f0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void p(int i) {
        this.a.h1(i, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void q(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            c0(i, (IntArrayList) list, z);
        } else {
            d0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void r(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            V(i, (LongArrayList) list, z);
        } else {
            W(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void s(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            L(i, (IntArrayList) list, z);
        } else {
            M(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void t(int i, List list, boolean z) {
        if (list instanceof DoubleArrayList) {
            J(i, (DoubleArrayList) list, z);
        } else {
            K(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void u(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.A(i, (ByteString) list.get(i2));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void v(int i, Object obj, Schema schema) {
        AbstractMessageLite abstractMessageLite = (AbstractMessageLite) obj;
        this.a.h1(i, 2);
        this.a.i1(abstractMessageLite.d(schema));
        schema.i(abstractMessageLite, this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void w(int i, MapEntryLite.Metadata metadata, Map map) {
        if (this.a.D0()) {
            H(i, metadata, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.a.h1(i, 2);
            this.a.i1(MapEntryLite.b(metadata, entry.getKey(), entry.getValue()));
            MapEntryLite.e(this.a, metadata, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeBool(int i, boolean z) {
        this.a.writeBool(i, z);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeDouble(int i, double d) {
        this.a.writeDouble(i, d);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeEnum(int i, int i2) {
        this.a.writeEnum(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeFixed32(int i, int i2) {
        this.a.writeFixed32(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeFixed64(int i, long j) {
        this.a.writeFixed64(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeFloat(int i, float f) {
        this.a.writeFloat(i, f);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeInt32(int i, int i2) {
        this.a.writeInt32(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeInt64(int i, long j) {
        this.a.writeInt64(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSFixed32(int i, int i2) {
        this.a.writeSFixed32(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSFixed64(int i, long j) {
        this.a.writeSFixed64(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSInt32(int i, int i2) {
        this.a.writeSInt32(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeSInt64(int i, long j) {
        this.a.writeSInt64(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeString(int i, String str) {
        this.a.writeString(i, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeUInt32(int i, int i2) {
        this.a.writeUInt32(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void writeUInt64(int i, long j) {
        this.a.writeUInt64(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void x(int i, Object obj, Schema schema) {
        this.a.T0(i, (MessageLite) obj, schema);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void y(int i, List list, Schema schema) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            x(i, list.get(i2), schema);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void z(int i, List list, Schema schema) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            v(i, list.get(i2), schema);
        }
    }
}
