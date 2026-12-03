package com.google.protobuf;

import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.Utf8;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.jq0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
abstract class BinaryWriter extends ByteOutput implements Writer {
    public final BufferAllocator a;
    public final int b;
    public final ArrayDeque c;
    public int d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.protobuf.BinaryWriter$1, reason: invalid class name */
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
                a[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.FIXED64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.INT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.INT64.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.SFIXED32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.SINT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.SINT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.STRING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.UINT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.FLOAT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.DOUBLE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.MESSAGE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.BYTES.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.ENUM.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public static byte B(long j) {
        byte b;
        if (((-128) & j) == 0) {
            return (byte) 1;
        }
        if (j < 0) {
            return (byte) 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            b = 6;
        } else {
            b = 2;
        }
        if (((-2097152) & j) != 0) {
            b = (byte) (b + 2);
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? (byte) (b + 1) : b;
    }

    public static final void Y(Writer writer, int i, WireFormat.FieldType fieldType, Object obj) {
        switch (AnonymousClass1.a[fieldType.ordinal()]) {
            case 1:
                writer.writeBool(i, ((Boolean) obj).booleanValue());
                break;
            case 2:
                writer.writeFixed32(i, ((Integer) obj).intValue());
                break;
            case 3:
                writer.writeFixed64(i, ((Long) obj).longValue());
                break;
            case 4:
                writer.writeInt32(i, ((Integer) obj).intValue());
                break;
            case 5:
                writer.writeInt64(i, ((Long) obj).longValue());
                break;
            case 6:
                writer.writeSFixed32(i, ((Integer) obj).intValue());
                break;
            case 7:
                writer.writeSFixed64(i, ((Long) obj).longValue());
                break;
            case 8:
                writer.writeSInt32(i, ((Integer) obj).intValue());
                break;
            case 9:
                writer.writeSInt64(i, ((Long) obj).longValue());
                break;
            case 10:
                writer.writeString(i, (String) obj);
                break;
            case 11:
                writer.writeUInt32(i, ((Integer) obj).intValue());
                break;
            case 12:
                writer.writeUInt64(i, ((Long) obj).longValue());
                break;
            case 13:
                writer.writeFloat(i, ((Float) obj).floatValue());
                break;
            case 14:
                writer.writeDouble(i, ((Double) obj).doubleValue());
                break;
            case 15:
                writer.g(i, obj);
                break;
            case 16:
                writer.writeBytes(i, (ByteString) obj);
                break;
            case 17:
                if (!(obj instanceof Internal.EnumLite)) {
                    if (!(obj instanceof Integer)) {
                        kn.a("Unexpected type for enum in map.");
                        break;
                    } else {
                        writer.writeEnum(i, ((Integer) obj).intValue());
                        break;
                    }
                } else {
                    writer.writeEnum(i, ((Internal.EnumLite) obj).getNumber());
                    break;
                }
            default:
                jq0.a("Unsupported map value type for: ", fieldType);
                break;
        }
    }

    public final AllocatedBuffer C() {
        return this.a.a(this.b);
    }

    public final AllocatedBuffer D(int i) {
        return this.a.a(Math.max(i, this.b));
    }

    public final AllocatedBuffer E() {
        return this.a.b(this.b);
    }

    public final AllocatedBuffer F(int i) {
        return this.a.b(Math.max(i, this.b));
    }

    public abstract void G(int i);

    public abstract void H(boolean z);

    public final void I(int i, BooleanArrayList booleanArrayList, boolean z) {
        if (!z) {
            for (int size = booleanArrayList.size() - 1; size >= 0; size--) {
                writeBool(i, booleanArrayList.getBoolean(size));
            }
            return;
        }
        G(booleanArrayList.size() + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = booleanArrayList.size() - 1; size2 >= 0; size2--) {
            H(booleanArrayList.getBoolean(size2));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void J(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeBool(i, ((Boolean) list.get(size)).booleanValue());
            }
            return;
        }
        G(list.size() + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            H(((Boolean) list.get(size2)).booleanValue());
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void K(int i, DoubleArrayList doubleArrayList, boolean z) {
        if (!z) {
            for (int size = doubleArrayList.size() - 1; size >= 0; size--) {
                writeDouble(i, doubleArrayList.getDouble(size));
            }
            return;
        }
        G((doubleArrayList.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = doubleArrayList.size() - 1; size2 >= 0; size2--) {
            P(Double.doubleToRawLongBits(doubleArrayList.getDouble(size2)));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void L(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeDouble(i, ((Double) list.get(size)).doubleValue());
            }
            return;
        }
        G((list.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            P(Double.doubleToRawLongBits(((Double) list.get(size2)).doubleValue()));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public abstract void M(int i);

    public final void N(int i, IntArrayList intArrayList, boolean z) {
        if (!z) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeFixed32(i, intArrayList.getInt(size));
            }
            return;
        }
        G((intArrayList.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            M(intArrayList.getInt(size2));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void O(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed32(i, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        G((list.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            M(((Integer) list.get(size2)).intValue());
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public abstract void P(long j);

    public final void Q(int i, LongArrayList longArrayList, boolean z) {
        if (!z) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeFixed64(i, longArrayList.getLong(size));
            }
            return;
        }
        G((longArrayList.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            P(longArrayList.getLong(size2));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void R(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed64(i, ((Long) list.get(size)).longValue());
            }
            return;
        }
        G((list.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            P(((Long) list.get(size2)).longValue());
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void S(int i, FloatArrayList floatArrayList, boolean z) {
        if (!z) {
            for (int size = floatArrayList.size() - 1; size >= 0; size--) {
                writeFloat(i, floatArrayList.getFloat(size));
            }
            return;
        }
        G((floatArrayList.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = floatArrayList.size() - 1; size2 >= 0; size2--) {
            M(Float.floatToRawIntBits(floatArrayList.getFloat(size2)));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void T(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFloat(i, ((Float) list.get(size)).floatValue());
            }
            return;
        }
        G((list.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            M(Float.floatToRawIntBits(((Float) list.get(size2)).floatValue()));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public abstract void U(int i);

    public final void V(int i, IntArrayList intArrayList, boolean z) {
        if (!z) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeInt32(i, intArrayList.getInt(size));
            }
            return;
        }
        G((intArrayList.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            U(intArrayList.getInt(size2));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void W(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeInt32(i, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        G((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            U(((Integer) list.get(size2)).intValue());
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void X(int i, Object obj) {
        if (obj instanceof String) {
            writeString(i, (String) obj);
        } else {
            writeBytes(i, (ByteString) obj);
        }
    }

    public abstract void Z(int i);

    @Override // com.google.protobuf.Writer
    public final void a(int i, List list, boolean z) {
        if (list instanceof FloatArrayList) {
            S(i, (FloatArrayList) list, z);
        } else {
            T(i, list, z);
        }
    }

    public final void a0(int i, IntArrayList intArrayList, boolean z) {
        if (!z) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeSInt32(i, intArrayList.getInt(size));
            }
            return;
        }
        G((intArrayList.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            Z(intArrayList.getInt(size2));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    @Override // com.google.protobuf.Writer
    public final void b(int i, Object obj) {
        writeTag(1, 4);
        if (obj instanceof ByteString) {
            writeBytes(3, (ByteString) obj);
        } else {
            g(3, obj);
        }
        writeUInt32(2, i);
        writeTag(1, 3);
    }

    public final void b0(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt32(i, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        G((list.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Z(((Integer) list.get(size2)).intValue());
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    @Override // com.google.protobuf.Writer
    public final void c(int i, List list, boolean z) {
        j(i, list, z);
    }

    public abstract void c0(long j);

    @Override // com.google.protobuf.Writer
    public final void d(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            h0(i, (LongArrayList) list, z);
        } else {
            i0(i, list, z);
        }
    }

    public final void d0(int i, LongArrayList longArrayList, boolean z) {
        if (!z) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeSInt64(i, longArrayList.getLong(size));
            }
            return;
        }
        G((longArrayList.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            c0(longArrayList.getLong(size2));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    @Override // com.google.protobuf.Writer
    public final Writer.FieldOrder e() {
        return Writer.FieldOrder.DESCENDING;
    }

    public final void e0(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt64(i, ((Long) list.get(size)).longValue());
            }
            return;
        }
        G((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            c0(((Long) list.get(size2)).longValue());
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    @Override // com.google.protobuf.Writer
    public final void f(int i, List list) {
        if (!(list instanceof LazyStringList)) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeString(i, (String) list.get(size));
            }
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            X(i, lazyStringList.getRaw(size2));
        }
    }

    public final void f0(int i, IntArrayList intArrayList, boolean z) {
        if (!z) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeUInt32(i, intArrayList.getInt(size));
            }
            return;
        }
        G((intArrayList.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            j0(intArrayList.getInt(size2));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void g0(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt32(i, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        G((list.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            j0(((Integer) list.get(size2)).intValue());
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public abstract int getTotalBytesWritten();

    @Override // com.google.protobuf.Writer
    public final void h(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            V(i, (IntArrayList) list, z);
        } else {
            W(i, list, z);
        }
    }

    public final void h0(int i, LongArrayList longArrayList, boolean z) {
        if (!z) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeUInt64(i, longArrayList.getLong(size));
            }
            return;
        }
        G((longArrayList.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            k0(longArrayList.getLong(size2));
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    public final void i0(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt64(i, ((Long) list.get(size)).longValue());
            }
            return;
        }
        G((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            k0(((Long) list.get(size2)).longValue());
        }
        j0(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i, 2);
    }

    @Override // com.google.protobuf.Writer
    public final void j(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            Q(i, (LongArrayList) list, z);
        } else {
            R(i, list, z);
        }
    }

    public abstract void j0(int i);

    @Override // com.google.protobuf.Writer
    public final void k(int i, List list, boolean z) {
        l(i, list, z);
    }

    public abstract void k0(long j);

    @Override // com.google.protobuf.Writer
    public final void l(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            N(i, (IntArrayList) list, z);
        } else {
            O(i, list, z);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void m(int i, List list, boolean z) {
        if (list instanceof BooleanArrayList) {
            I(i, (BooleanArrayList) list, z);
        } else {
            J(i, list, z);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void n(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            f0(i, (IntArrayList) list, z);
        } else {
            g0(i, list, z);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void o(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            d0(i, (LongArrayList) list, z);
        } else {
            e0(i, list, z);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void q(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            a0(i, (IntArrayList) list, z);
        } else {
            b0(i, list, z);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void r(int i, List list, boolean z) {
        d(i, list, z);
    }

    @Override // com.google.protobuf.Writer
    public final void s(int i, List list, boolean z) {
        h(i, list, z);
    }

    @Override // com.google.protobuf.Writer
    public final void t(int i, List list, boolean z) {
        if (list instanceof DoubleArrayList) {
            K(i, (DoubleArrayList) list, z);
        } else {
            L(i, list, z);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void u(int i, List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeBytes(i, (ByteString) list.get(size));
        }
    }

    @Override // com.google.protobuf.Writer
    public final void v(int i, List list, Schema schema) {
        for (int size = list.size() - 1; size >= 0; size--) {
            x(i, list.get(size), schema);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void w(int i, List list, Schema schema) {
        for (int size = list.size() - 1; size >= 0; size--) {
            y(i, list.get(size), schema);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeDouble(int i, double d) {
        writeFixed64(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.protobuf.Writer
    public final void writeEnum(int i, int i2) {
        writeInt32(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public final void writeFloat(int i, float f) {
        writeFixed32(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.protobuf.Writer
    public final void writeInt64(int i, long j) {
        writeUInt64(i, j);
    }

    @Override // com.google.protobuf.Writer
    public final void writeSFixed32(int i, int i2) {
        writeFixed32(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public final void writeSFixed64(int i, long j) {
        writeFixed64(i, j);
    }

    public abstract void writeTag(int i, int i2);

    @Override // com.google.protobuf.Writer
    public void z(int i, MapEntryLite.Metadata metadata, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            int totalBytesWritten = getTotalBytesWritten();
            Y(this, 2, metadata.c, entry.getValue());
            Y(this, 1, metadata.a, entry.getKey());
            j0(getTotalBytesWritten() - totalBytesWritten);
            writeTag(i, 2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SafeHeapWriter extends BinaryWriter {
        public AllocatedBuffer e;
        public byte[] f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;

        private void A0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            this.k = i - 1;
            bArr[i] = (byte) j;
        }

        private void B0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 42);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 35) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 28) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 21) & 127) | 128);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((j >>> 14) & 127) | 128);
            int i7 = i - 6;
            this.k = i7;
            bArr[i6] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 7;
            bArr[i7] = (byte) ((j & 127) | 128);
        }

        private void C0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 35);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 28) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 21) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 14) & 127) | 128);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 6;
            bArr[i6] = (byte) ((j & 127) | 128);
        }

        private void D0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 63);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 56) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 49) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 42) & 127) | 128);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((j >>> 35) & 127) | 128);
            int i7 = i - 6;
            this.k = i7;
            bArr[i6] = (byte) (((j >>> 28) & 127) | 128);
            int i8 = i - 7;
            this.k = i8;
            bArr[i7] = (byte) (((j >>> 21) & 127) | 128);
            int i9 = i - 8;
            this.k = i9;
            bArr[i8] = (byte) (((j >>> 14) & 127) | 128);
            int i10 = i - 9;
            this.k = i10;
            bArr[i9] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 10;
            bArr[i10] = (byte) ((j & 127) | 128);
        }

        private void E0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (((int) j) >>> 14);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 3;
            bArr[i3] = (byte) ((j & 127) | 128);
        }

        private void F0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 7);
            this.k = i - 2;
            bArr[i2] = (byte) ((((int) j) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
        }

        private void n0() {
            p0(E());
        }

        private void o0(int i) {
            p0(F(i));
        }

        private void p0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.c()) {
                v44.a("Allocator returned non-heap buffer");
                return;
            }
            m0();
            this.c.addFirst(allocatedBuffer);
            this.e = allocatedBuffer;
            this.f = allocatedBuffer.a();
            int iB = allocatedBuffer.b();
            this.h = allocatedBuffer.e() + iB;
            int iG = iB + allocatedBuffer.g();
            this.g = iG;
            this.i = iG - 1;
            int i = this.h - 1;
            this.j = i;
            this.k = i;
        }

        private void r0(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            int i3 = i2 - 1;
            this.k = i3;
            bArr[i2] = (byte) (i >>> 28);
            int i4 = i2 - 2;
            this.k = i4;
            bArr[i3] = (byte) (((i >>> 21) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            int i5 = i2 - 3;
            this.k = i5;
            bArr[i4] = (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            int i6 = i2 - 4;
            this.k = i6;
            bArr[i5] = (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            this.k = i2 - 5;
            bArr[i6] = (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
        }

        private void s0(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            int i3 = i2 - 1;
            this.k = i3;
            bArr[i2] = (byte) (i >>> 21);
            int i4 = i2 - 2;
            this.k = i4;
            bArr[i3] = (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            int i5 = i2 - 3;
            this.k = i5;
            bArr[i4] = (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            this.k = i2 - 4;
            bArr[i5] = (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
        }

        private void t0(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            this.k = i2 - 1;
            bArr[i2] = (byte) i;
        }

        private void u0(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            int i3 = i2 - 1;
            this.k = i3;
            bArr[i2] = (byte) (i >>> 14);
            int i4 = i2 - 2;
            this.k = i4;
            bArr[i3] = (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            this.k = i2 - 3;
            bArr[i4] = (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
        }

        private void v0(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            int i3 = i2 - 1;
            this.k = i3;
            bArr[i2] = (byte) (i >>> 7);
            this.k = i2 - 2;
            bArr[i3] = (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
        }

        private void w0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 49);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 42) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 35) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 28) & 127) | 128);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((j >>> 21) & 127) | 128);
            int i7 = i - 6;
            this.k = i7;
            bArr[i6] = (byte) (((j >>> 14) & 127) | 128);
            int i8 = i - 7;
            this.k = i8;
            bArr[i7] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 8;
            bArr[i8] = (byte) ((j & 127) | 128);
        }

        private void x0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 28);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 21) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 14) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 5;
            bArr[i5] = (byte) ((j & 127) | 128);
        }

        private void y0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 21);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 14) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 4;
            bArr[i4] = (byte) ((j & 127) | 128);
        }

        private void z0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 56);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 49) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 42) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 35) & 127) | 128);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((j >>> 28) & 127) | 128);
            int i7 = i - 6;
            this.k = i7;
            bArr[i6] = (byte) (((j >>> 21) & 127) | 128);
            int i8 = i - 7;
            this.k = i8;
            bArr[i7] = (byte) (((j >>> 14) & 127) | 128);
            int i9 = i - 8;
            this.k = i9;
            bArr[i8] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 9;
            bArr[i9] = (byte) ((j & 127) | 128);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void G(int i) {
            if (spaceLeft() < i) {
                o0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void H(boolean z) {
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void M(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            int i3 = i2 - 1;
            this.k = i3;
            bArr[i2] = (byte) ((i >> 24) & 255);
            int i4 = i2 - 2;
            this.k = i4;
            bArr[i3] = (byte) ((i >> 16) & 255);
            int i5 = i2 - 3;
            this.k = i5;
            bArr[i4] = (byte) ((i >> 8) & 255);
            this.k = i2 - 4;
            bArr[i5] = (byte) (i & 255);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void P(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (((int) (j >> 56)) & 255);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((int) (j >> 48)) & 255);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((int) (j >> 40)) & 255);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((int) (j >> 32)) & 255);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((int) (j >> 24)) & 255);
            int i7 = i - 6;
            this.k = i7;
            bArr[i6] = (byte) (((int) (j >> 16)) & 255);
            int i8 = i - 7;
            this.k = i8;
            bArr[i7] = (byte) (((int) (j >> 8)) & 255);
            this.k = i - 8;
            bArr[i8] = (byte) (((int) j) & 255);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void U(int i) {
            if (i >= 0) {
                j0(i);
            } else {
                k0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void Z(int i) {
            j0(CodedOutputStream.encodeZigZag32(i));
        }

        @Override // com.google.protobuf.BinaryWriter
        public void c0(long j) {
            k0(CodedOutputStream.encodeZigZag64(j));
        }

        @Override // com.google.protobuf.Writer
        public void g(int i, Object obj) {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.a().e(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.d + l0();
        }

        @Override // com.google.protobuf.Writer
        public void i(int i) {
            writeTag(i, 3);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void j0(int i) {
            if ((i & (-128)) == 0) {
                t0(i);
                return;
            }
            if ((i & (-16384)) == 0) {
                v0(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                u0(i);
            } else if (((-268435456) & i) == 0) {
                s0(i);
            } else {
                r0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void k0(long j) {
            switch (BinaryWriter.B(j)) {
                case 1:
                    A0(j);
                    break;
                case 2:
                    F0(j);
                    break;
                case 3:
                    E0(j);
                    break;
                case 4:
                    y0(j);
                    break;
                case 5:
                    x0(j);
                    break;
                case 6:
                    C0(j);
                    break;
                case 7:
                    B0(j);
                    break;
                case 8:
                    w0(j);
                    break;
                case 9:
                    z0(j);
                    break;
                case 10:
                    D0(j);
                    break;
            }
        }

        public int l0() {
            return this.j - this.k;
        }

        public void m0() {
            if (this.e != null) {
                this.d += l0();
                AllocatedBuffer allocatedBuffer = this.e;
                allocatedBuffer.h((this.k - allocatedBuffer.b()) + 1);
                this.e = null;
                this.k = 0;
                this.j = 0;
            }
        }

        @Override // com.google.protobuf.Writer
        public void p(int i) {
            writeTag(i, 4);
        }

        public void q0(String str) {
            int i;
            int i2;
            int i3;
            char cCharAt;
            G(str.length());
            int length = str.length() - 1;
            this.k -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < '\u0080') {
                this.f[this.k + length] = (byte) cCharAt;
                length--;
            }
            int i4 = this.k;
            if (length == -1) {
                this.k = i4 - 1;
                return;
            }
            this.k = i4 + length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < '\u0080' && (i3 = this.k) > this.i) {
                    byte[] bArr = this.f;
                    this.k = i3 - 1;
                    bArr[i3] = (byte) cCharAt2;
                } else if (cCharAt2 < '\u0800' && (i2 = this.k) > this.g) {
                    byte[] bArr2 = this.f;
                    int i5 = i2 - 1;
                    this.k = i5;
                    bArr2[i2] = (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                    this.k = i2 - 2;
                    bArr2[i5] = (byte) ((cCharAt2 >>> 6) | 960);
                } else if ((cCharAt2 < '\ud800' || '\udfff' < cCharAt2) && (i = this.k) > this.g + 1) {
                    byte[] bArr3 = this.f;
                    int i6 = i - 1;
                    this.k = i6;
                    bArr3[i] = (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                    int i7 = i - 2;
                    this.k = i7;
                    bArr3[i6] = (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                    this.k = i - 3;
                    bArr3[i7] = (byte) ((cCharAt2 >>> '\f') | 480);
                } else {
                    if (this.k > this.g + 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                byte[] bArr4 = this.f;
                                int i8 = this.k;
                                int i9 = i8 - 1;
                                this.k = i9;
                                bArr4[i8] = (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                                int i10 = i8 - 2;
                                this.k = i10;
                                bArr4[i9] = (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                                int i11 = i8 - 3;
                                this.k = i11;
                                bArr4[i10] = (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                                this.k = i8 - 4;
                                bArr4[i11] = (byte) ((codePoint >>> 18) | 240);
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    G(length);
                    length++;
                }
                length--;
            }
        }

        public int spaceLeft() {
            return this.k - this.i;
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                o0(iRemaining);
            }
            int i = this.k - iRemaining;
            this.k = i;
            byteBuffer.get(this.f, i + 1, iRemaining);
        }

        @Override // com.google.protobuf.Writer
        public void writeBool(int i, boolean z) {
            G(6);
            write(z ? (byte) 1 : (byte) 0);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeBytes(int i, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                G(10);
                j0(byteString.size());
                writeTag(i, 2);
            } catch (IOException e) {
                cx0.a(e);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed32(int i, int i2) {
            G(9);
            M(i2);
            writeTag(i, 5);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed64(int i, long j) {
            G(13);
            P(j);
            writeTag(i, 1);
        }

        @Override // com.google.protobuf.Writer
        public void writeInt32(int i, int i2) {
            G(15);
            U(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(AllocatedBuffer.i(byteBuffer));
                n0();
            }
            int i = this.k - iRemaining;
            this.k = i;
            byteBuffer.get(this.f, i + 1, iRemaining);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt32(int i, int i2) {
            G(10);
            Z(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt64(int i, long j) {
            G(15);
            c0(j);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeString(int i, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            q0(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void writeTag(int i, int i2) {
            j0(WireFormat.makeTag(i, i2));
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt32(int i, int i2) {
            G(10);
            j0(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt64(int i, long j) {
            G(15);
            k0(j);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void x(int i, Object obj, Schema schema) {
            int totalBytesWritten = getTotalBytesWritten();
            schema.h(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.Writer
        public void y(int i, Object obj, Schema schema) {
            writeTag(i, 4);
            schema.h(obj, this);
            writeTag(i, 3);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i, int i2) {
            if (spaceLeft() < i2) {
                o0(i2);
            }
            int i3 = this.k - i2;
            this.k = i3;
            System.arraycopy(bArr, i, this.f, i3 + 1, i2);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte b) {
            byte[] bArr = this.f;
            int i = this.k;
            this.k = i - 1;
            bArr[i] = b;
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i, int i2) {
            if (spaceLeft() < i2) {
                this.d += i2;
                this.c.addFirst(AllocatedBuffer.k(bArr, i, i2));
                n0();
            } else {
                int i3 = this.k - i2;
                this.k = i3;
                System.arraycopy(bArr, i, this.f, i3 + 1, i2);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SafeDirectWriter extends BinaryWriter {
        public ByteBuffer e;
        public int f;
        public int g;

        private int l0() {
            return this.f - this.g;
        }

        private int spaceLeft() {
            return this.g + 1;
        }

        public final void A0(long j) {
            ByteBuffer byteBuffer = this.e;
            int i = this.g;
            this.g = i - 1;
            byteBuffer.put(i, (byte) (j >>> 56));
            x0(j & 72057594037927935L);
        }

        public final void B0(long j) {
            t0((int) j);
        }

        public final void C0(long j) {
            int i = this.g - 7;
            this.g = i;
            this.e.putLong(i, (((j & 127) | 128) << 8) | ((558551906910208L & j) << 14) | (((4363686772736L & j) | 4398046511104L) << 13) | (((34091302912L & j) | 34359738368L) << 12) | (((266338304 & j) | 268435456) << 11) | (((2080768 & j) | 2097152) << 10) | (((16256 & j) | 16384) << 9));
        }

        public final void D0(long j) {
            int i = this.g;
            this.g = i - 6;
            this.e.putLong(i - 7, (((j & 127) | 128) << 16) | ((4363686772736L & j) << 21) | (((34091302912L & j) | 34359738368L) << 20) | (((266338304 & j) | 268435456) << 19) | (((2080768 & j) | 2097152) << 18) | (((16256 & j) | 16384) << 17));
        }

        public final void E0(long j) {
            ByteBuffer byteBuffer = this.e;
            int i = this.g;
            this.g = i - 1;
            byteBuffer.put(i, (byte) (j >>> 63));
            ByteBuffer byteBuffer2 = this.e;
            int i2 = this.g;
            this.g = i2 - 1;
            byteBuffer2.put(i2, (byte) (((j >>> 56) & 127) | 128));
            x0(j & 72057594037927935L);
        }

        public final void F0(long j) {
            u0((int) j);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void G(int i) {
            if (spaceLeft() < i) {
                o0(i);
            }
        }

        public final void G0(long j) {
            v0((int) j);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void H(boolean z) {
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void M(int i) {
            int i2 = this.g;
            this.g = i2 - 4;
            this.e.putInt(i2 - 3, i);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void P(long j) {
            int i = this.g;
            this.g = i - 8;
            this.e.putLong(i - 7, j);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void U(int i) {
            if (i >= 0) {
                j0(i);
            } else {
                k0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void Z(int i) {
            j0(CodedOutputStream.encodeZigZag32(i));
        }

        @Override // com.google.protobuf.BinaryWriter
        public void c0(long j) {
            k0(CodedOutputStream.encodeZigZag64(j));
        }

        @Override // com.google.protobuf.Writer
        public void g(int i, Object obj) {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.a().e(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.d + l0();
        }

        @Override // com.google.protobuf.Writer
        public void i(int i) {
            writeTag(i, 3);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void j0(int i) {
            if ((i & (-128)) == 0) {
                t0(i);
                return;
            }
            if ((i & (-16384)) == 0) {
                v0(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                u0(i);
            } else if (((-268435456) & i) == 0) {
                s0(i);
            } else {
                r0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void k0(long j) {
            switch (BinaryWriter.B(j)) {
                case 1:
                    B0(j);
                    break;
                case 2:
                    G0(j);
                    break;
                case 3:
                    F0(j);
                    break;
                case 4:
                    z0(j);
                    break;
                case 5:
                    y0(j);
                    break;
                case 6:
                    D0(j);
                    break;
                case 7:
                    C0(j);
                    break;
                case 8:
                    w0(j);
                    break;
                case 9:
                    A0(j);
                    break;
                case 10:
                    E0(j);
                    break;
            }
        }

        public void m0() {
            if (this.e != null) {
                this.d += l0();
                Java8Compatibility.d(this.e, this.g + 1);
                this.e = null;
                this.g = 0;
                this.f = 0;
            }
        }

        public final void n0() {
            p0(C());
        }

        public final void o0(int i) {
            p0(D(i));
        }

        @Override // com.google.protobuf.Writer
        public void p(int i) {
            writeTag(i, 4);
        }

        public final void p0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.d()) {
                v44.a("Allocated buffer does not have NIO buffer");
                return;
            }
            ByteBuffer byteBufferF = allocatedBuffer.f();
            if (!byteBufferF.isDirect()) {
                v44.a("Allocator returned non-direct buffer");
                return;
            }
            m0();
            this.c.addFirst(allocatedBuffer);
            this.e = byteBufferF;
            Java8Compatibility.b(byteBufferF, byteBufferF.capacity());
            Java8Compatibility.d(this.e, 0);
            this.e.order(ByteOrder.LITTLE_ENDIAN);
            int iLimit = this.e.limit() - 1;
            this.f = iLimit;
            this.g = iLimit;
        }

        public void q0(String str) {
            int i;
            int i2;
            int i3;
            char cCharAt;
            G(str.length());
            int length = str.length() - 1;
            this.g -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < '\u0080') {
                this.e.put(this.g + length, (byte) cCharAt);
                length--;
            }
            int i4 = this.g;
            if (length == -1) {
                this.g = i4 - 1;
                return;
            }
            this.g = i4 + length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < '\u0080' && (i3 = this.g) >= 0) {
                    ByteBuffer byteBuffer = this.e;
                    this.g = i3 - 1;
                    byteBuffer.put(i3, (byte) cCharAt2);
                } else if (cCharAt2 < '\u0800' && (i2 = this.g) > 0) {
                    ByteBuffer byteBuffer2 = this.e;
                    this.g = i2 - 1;
                    byteBuffer2.put(i2, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    ByteBuffer byteBuffer3 = this.e;
                    int i5 = this.g;
                    this.g = i5 - 1;
                    byteBuffer3.put(i5, (byte) ((cCharAt2 >>> 6) | 960));
                } else if ((cCharAt2 < '\ud800' || '\udfff' < cCharAt2) && (i = this.g) > 1) {
                    ByteBuffer byteBuffer4 = this.e;
                    this.g = i - 1;
                    byteBuffer4.put(i, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    ByteBuffer byteBuffer5 = this.e;
                    int i6 = this.g;
                    this.g = i6 - 1;
                    byteBuffer5.put(i6, (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    ByteBuffer byteBuffer6 = this.e;
                    int i7 = this.g;
                    this.g = i7 - 1;
                    byteBuffer6.put(i7, (byte) ((cCharAt2 >>> '\f') | 480));
                } else {
                    if (this.g > 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                ByteBuffer byteBuffer7 = this.e;
                                int i8 = this.g;
                                this.g = i8 - 1;
                                byteBuffer7.put(i8, (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                ByteBuffer byteBuffer8 = this.e;
                                int i9 = this.g;
                                this.g = i9 - 1;
                                byteBuffer8.put(i9, (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                ByteBuffer byteBuffer9 = this.e;
                                int i10 = this.g;
                                this.g = i10 - 1;
                                byteBuffer9.put(i10, (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                ByteBuffer byteBuffer10 = this.e;
                                int i11 = this.g;
                                this.g = i11 - 1;
                                byteBuffer10.put(i11, (byte) ((codePoint >>> 18) | 240));
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    G(length);
                    length++;
                }
                length--;
            }
        }

        public final void r0(int i) {
            ByteBuffer byteBuffer = this.e;
            int i2 = this.g;
            this.g = i2 - 1;
            byteBuffer.put(i2, (byte) (i >>> 28));
            int i3 = this.g;
            this.g = i3 - 4;
            this.e.putInt(i3 - 3, (i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE | ((((i >>> 21) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) << 24) | ((((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) << 16) | ((((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) << 8));
        }

        public final void s0(int i) {
            int i2 = this.g;
            this.g = i2 - 4;
            this.e.putInt(i2 - 3, (i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE | ((266338304 & i) << 3) | (((2080768 & i) | 2097152) << 2) | (((i & 16256) | 16384) << 1));
        }

        public final void t0(int i) {
            ByteBuffer byteBuffer = this.e;
            int i2 = this.g;
            this.g = i2 - 1;
            byteBuffer.put(i2, (byte) i);
        }

        public final void u0(int i) {
            int i2 = this.g - 3;
            this.g = i2;
            this.e.putInt(i2, (((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) << 8) | ((2080768 & i) << 10) | (((i & 16256) | 16384) << 9));
        }

        public final void v0(int i) {
            int i2 = this.g;
            this.g = i2 - 2;
            this.e.putShort(i2 - 1, (short) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE | ((i & 16256) << 1)));
        }

        public final void w0(long j) {
            int i = this.g;
            this.g = i - 8;
            this.e.putLong(i - 7, (j & 127) | 128 | ((71494644084506624L & j) << 7) | (((558551906910208L & j) | 562949953421312L) << 6) | (((4363686772736L & j) | 4398046511104L) << 5) | (((34091302912L & j) | 34359738368L) << 4) | (((266338304 & j) | 268435456) << 3) | (((2080768 & j) | 2097152) << 2) | (((16256 & j) | 16384) << 1));
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                o0(iRemaining);
            }
            int i = this.g - iRemaining;
            this.g = i;
            Java8Compatibility.d(this.e, i + 1);
            this.e.put(byteBuffer);
        }

        @Override // com.google.protobuf.Writer
        public void writeBool(int i, boolean z) {
            G(6);
            write(z ? (byte) 1 : (byte) 0);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeBytes(int i, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                G(10);
                j0(byteString.size());
                writeTag(i, 2);
            } catch (IOException e) {
                cx0.a(e);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed32(int i, int i2) {
            G(9);
            M(i2);
            writeTag(i, 5);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed64(int i, long j) {
            G(13);
            P(j);
            writeTag(i, 1);
        }

        @Override // com.google.protobuf.Writer
        public void writeInt32(int i, int i2) {
            G(15);
            U(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(AllocatedBuffer.i(byteBuffer));
                n0();
            } else {
                int i = this.g - iRemaining;
                this.g = i;
                Java8Compatibility.d(this.e, i + 1);
                this.e.put(byteBuffer);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt32(int i, int i2) {
            G(10);
            Z(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt64(int i, long j) {
            G(15);
            c0(j);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeString(int i, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            q0(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void writeTag(int i, int i2) {
            j0(WireFormat.makeTag(i, i2));
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt32(int i, int i2) {
            G(10);
            j0(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt64(int i, long j) {
            G(15);
            k0(j);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void x(int i, Object obj, Schema schema) {
            int totalBytesWritten = getTotalBytesWritten();
            schema.h(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        public final void x0(long j) {
            int i = this.g;
            this.g = i - 8;
            this.e.putLong(i - 7, (j & 127) | 128 | (((71494644084506624L & j) | 72057594037927936L) << 7) | (((558551906910208L & j) | 562949953421312L) << 6) | (((4363686772736L & j) | 4398046511104L) << 5) | (((34091302912L & j) | 34359738368L) << 4) | (((266338304 & j) | 268435456) << 3) | (((2080768 & j) | 2097152) << 2) | (((16256 & j) | 16384) << 1));
        }

        @Override // com.google.protobuf.Writer
        public void y(int i, Object obj, Schema schema) {
            writeTag(i, 4);
            schema.h(obj, this);
            writeTag(i, 3);
        }

        public final void y0(long j) {
            int i = this.g;
            this.g = i - 5;
            this.e.putLong(i - 7, (((j & 127) | 128) << 24) | ((34091302912L & j) << 28) | (((266338304 & j) | 268435456) << 27) | (((2080768 & j) | 2097152) << 26) | (((16256 & j) | 16384) << 25));
        }

        public final void z0(long j) {
            s0((int) j);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i, int i2) {
            if (spaceLeft() < i2) {
                o0(i2);
            }
            int i3 = this.g - i2;
            this.g = i3;
            Java8Compatibility.d(this.e, i3 + 1);
            this.e.put(bArr, i, i2);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte b) {
            ByteBuffer byteBuffer = this.e;
            int i = this.g;
            this.g = i - 1;
            byteBuffer.put(i, b);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i, int i2) {
            if (spaceLeft() < i2) {
                this.d += i2;
                this.c.addFirst(AllocatedBuffer.k(bArr, i, i2));
                n0();
            } else {
                int i3 = this.g - i2;
                this.g = i3;
                Java8Compatibility.d(this.e, i3 + 1);
                this.e.put(bArr, i, i2);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UnsafeDirectWriter extends BinaryWriter {
        public ByteBuffer e;
        public long f;
        public long g;
        public long h;

        private void A0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 56));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 49) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 42) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 35) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((j >>> 28) & 127) | 128));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) (((j >>> 21) & 127) | 128));
            long j8 = this.h;
            this.h = j8 - 1;
            UnsafeUtil.Q(j8, (byte) (((j >>> 14) & 127) | 128));
            long j9 = this.h;
            this.h = j9 - 1;
            UnsafeUtil.Q(j9, (byte) (((j >>> 7) & 127) | 128));
            long j10 = this.h;
            this.h = j10 - 1;
            UnsafeUtil.Q(j10, (byte) ((j & 127) | 128));
        }

        private void B0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) j);
        }

        private void C0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 42));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 35) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 28) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 21) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((j >>> 14) & 127) | 128));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) (((j >>> 7) & 127) | 128));
            long j8 = this.h;
            this.h = j8 - 1;
            UnsafeUtil.Q(j8, (byte) ((j & 127) | 128));
        }

        private void D0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 35));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 28) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 21) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 14) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((j >>> 7) & 127) | 128));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) ((j & 127) | 128));
        }

        private void E0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 63));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 56) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 49) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 42) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((j >>> 35) & 127) | 128));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) (((j >>> 28) & 127) | 128));
            long j8 = this.h;
            this.h = j8 - 1;
            UnsafeUtil.Q(j8, (byte) (((j >>> 21) & 127) | 128));
            long j9 = this.h;
            this.h = j9 - 1;
            UnsafeUtil.Q(j9, (byte) (((j >>> 14) & 127) | 128));
            long j10 = this.h;
            this.h = j10 - 1;
            UnsafeUtil.Q(j10, (byte) (((j >>> 7) & 127) | 128));
            long j11 = this.h;
            this.h = j11 - 1;
            UnsafeUtil.Q(j11, (byte) ((j & 127) | 128));
        }

        private void F0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (((int) j) >>> 14));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 7) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) ((j & 127) | 128));
        }

        private void G0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 7));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) ((((int) j) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private int m0() {
            return (int) (this.g - this.h);
        }

        private void o0() {
            q0(C());
        }

        private void p0(int i) {
            q0(D(i));
        }

        private void q0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.d()) {
                v44.a("Allocated buffer does not have NIO buffer");
                return;
            }
            ByteBuffer byteBufferF = allocatedBuffer.f();
            if (!byteBufferF.isDirect()) {
                v44.a("Allocator returned non-direct buffer");
                return;
            }
            n0();
            this.c.addFirst(allocatedBuffer);
            this.e = byteBufferF;
            Java8Compatibility.b(byteBufferF, byteBufferF.capacity());
            Java8Compatibility.d(this.e, 0);
            long jK = UnsafeUtil.k(this.e);
            this.f = jK;
            long jLimit = jK + (this.e.limit() - 1);
            this.g = jLimit;
            this.h = jLimit;
        }

        private void s0(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) (i >>> 28));
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (((i >>> 21) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private int spaceLeft() {
            return l0() + 1;
        }

        private void t0(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) (i >>> 21));
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void u0(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) i);
        }

        private void v0(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) (i >>> 14));
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void w0(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) (i >>> 7));
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void x0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 49));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 42) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 35) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 28) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((j >>> 21) & 127) | 128));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) (((j >>> 14) & 127) | 128));
            long j8 = this.h;
            this.h = j8 - 1;
            UnsafeUtil.Q(j8, (byte) (((j >>> 7) & 127) | 128));
            long j9 = this.h;
            this.h = j9 - 1;
            UnsafeUtil.Q(j9, (byte) ((j & 127) | 128));
        }

        private void y0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 28));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 21) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 14) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 7) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) ((j & 127) | 128));
        }

        private void z0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 21));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 14) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 7) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) ((j & 127) | 128));
        }

        @Override // com.google.protobuf.BinaryWriter
        public void G(int i) {
            if (spaceLeft() < i) {
                p0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void H(boolean z) {
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void M(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) ((i >> 24) & 255));
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) ((i >> 16) & 255));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) ((i >> 8) & 255));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (i & 255));
        }

        @Override // com.google.protobuf.BinaryWriter
        public void P(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (((int) (j >> 56)) & 255));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((int) (j >> 48)) & 255));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((int) (j >> 40)) & 255));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((int) (j >> 32)) & 255));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((int) (j >> 24)) & 255));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) (((int) (j >> 16)) & 255));
            long j8 = this.h;
            this.h = j8 - 1;
            UnsafeUtil.Q(j8, (byte) (((int) (j >> 8)) & 255));
            long j9 = this.h;
            this.h = j9 - 1;
            UnsafeUtil.Q(j9, (byte) (((int) j) & 255));
        }

        @Override // com.google.protobuf.BinaryWriter
        public void U(int i) {
            if (i >= 0) {
                j0(i);
            } else {
                k0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void Z(int i) {
            j0(CodedOutputStream.encodeZigZag32(i));
        }

        @Override // com.google.protobuf.BinaryWriter
        public void c0(long j) {
            k0(CodedOutputStream.encodeZigZag64(j));
        }

        @Override // com.google.protobuf.Writer
        public void g(int i, Object obj) {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.a().e(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.d + m0();
        }

        @Override // com.google.protobuf.Writer
        public void i(int i) {
            writeTag(i, 3);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void j0(int i) {
            if ((i & (-128)) == 0) {
                u0(i);
                return;
            }
            if ((i & (-16384)) == 0) {
                w0(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                v0(i);
            } else if (((-268435456) & i) == 0) {
                t0(i);
            } else {
                s0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void k0(long j) {
            switch (BinaryWriter.B(j)) {
                case 1:
                    B0(j);
                    break;
                case 2:
                    G0(j);
                    break;
                case 3:
                    F0(j);
                    break;
                case 4:
                    z0(j);
                    break;
                case 5:
                    y0(j);
                    break;
                case 6:
                    D0(j);
                    break;
                case 7:
                    C0(j);
                    break;
                case 8:
                    x0(j);
                    break;
                case 9:
                    A0(j);
                    break;
                case 10:
                    E0(j);
                    break;
            }
        }

        public final int l0() {
            return (int) (this.h - this.f);
        }

        public void n0() {
            if (this.e != null) {
                this.d += m0();
                Java8Compatibility.d(this.e, l0() + 1);
                this.e = null;
                this.h = 0L;
                this.g = 0L;
            }
        }

        @Override // com.google.protobuf.Writer
        public void p(int i) {
            writeTag(i, 4);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void r0(String str) {
            char cCharAt;
            G(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt = str.charAt(length)) >= '\u0080') {
                    break;
                }
                long j = this.h;
                this.h = j - 1;
                UnsafeUtil.Q(j, (byte) cCharAt);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < '\u0080') {
                    long j2 = this.h;
                    if (j2 >= this.f) {
                        this.h = j2 - 1;
                        UnsafeUtil.Q(j2, (byte) cCharAt2);
                    } else if (cCharAt2 < '\u0800') {
                        long j3 = this.h;
                        if (j3 > this.f) {
                            this.h = j3 - 1;
                            UnsafeUtil.Q(j3, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                            long j4 = this.h;
                            this.h = j4 - 1;
                            UnsafeUtil.Q(j4, (byte) ((cCharAt2 >>> 6) | 960));
                        } else if (cCharAt2 < '\ud800' || '\udfff' < cCharAt2) {
                            long j5 = this.h;
                            if (j5 > this.f + 1) {
                                this.h = j5 - 1;
                                UnsafeUtil.Q(j5, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                long j6 = this.h;
                                this.h = j6 - 1;
                                UnsafeUtil.Q(j6, (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                long j7 = this.h;
                                this.h = j7 - 1;
                                UnsafeUtil.Q(j7, (byte) ((cCharAt2 >>> '\f') | 480));
                            } else {
                                if (this.h > this.f + 2) {
                                    if (length != 0) {
                                        char cCharAt3 = str.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                            long j8 = this.h;
                                            this.h = j8 - 1;
                                            UnsafeUtil.Q(j8, (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            long j9 = this.h;
                                            this.h = j9 - 1;
                                            UnsafeUtil.Q(j9, (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            long j10 = this.h;
                                            this.h = j10 - 1;
                                            UnsafeUtil.Q(j10, (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            long j11 = this.h;
                                            this.h = j11 - 1;
                                            UnsafeUtil.Q(j11, (byte) ((codePoint >>> 18) | 240));
                                        }
                                    }
                                    throw new Utf8.UnpairedSurrogateException(length - 1, length);
                                }
                                G(length);
                                length++;
                            }
                        }
                    }
                }
                length--;
            }
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                p0(iRemaining);
            }
            this.h -= iRemaining;
            Java8Compatibility.d(this.e, l0() + 1);
            this.e.put(byteBuffer);
        }

        @Override // com.google.protobuf.Writer
        public void writeBool(int i, boolean z) {
            G(6);
            write(z ? (byte) 1 : (byte) 0);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeBytes(int i, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                G(10);
                j0(byteString.size());
                writeTag(i, 2);
            } catch (IOException e) {
                cx0.a(e);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed32(int i, int i2) {
            G(9);
            M(i2);
            writeTag(i, 5);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed64(int i, long j) {
            G(13);
            P(j);
            writeTag(i, 1);
        }

        @Override // com.google.protobuf.Writer
        public void writeInt32(int i, int i2) {
            G(15);
            U(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(AllocatedBuffer.i(byteBuffer));
                o0();
            } else {
                this.h -= iRemaining;
                Java8Compatibility.d(this.e, l0() + 1);
                this.e.put(byteBuffer);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt32(int i, int i2) {
            G(10);
            Z(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt64(int i, long j) {
            G(15);
            c0(j);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeString(int i, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            r0(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void writeTag(int i, int i2) {
            j0(WireFormat.makeTag(i, i2));
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt32(int i, int i2) {
            G(10);
            j0(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt64(int i, long j) {
            G(15);
            k0(j);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void x(int i, Object obj, Schema schema) {
            int totalBytesWritten = getTotalBytesWritten();
            schema.h(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.Writer
        public void y(int i, Object obj, Schema schema) {
            writeTag(i, 4);
            schema.h(obj, this);
            writeTag(i, 3);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i, int i2) {
            if (spaceLeft() < i2) {
                p0(i2);
            }
            this.h -= i2;
            Java8Compatibility.d(this.e, l0() + 1);
            this.e.put(bArr, i, i2);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte b) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, b);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i, int i2) {
            if (spaceLeft() < i2) {
                this.d += i2;
                this.c.addFirst(AllocatedBuffer.k(bArr, i, i2));
                o0();
            } else {
                this.h -= i2;
                Java8Compatibility.d(this.e, l0() + 1);
                this.e.put(bArr, i, i2);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UnsafeHeapWriter extends BinaryWriter {
        public AllocatedBuffer e;
        public byte[] f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;

        private void A0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 56));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 49) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 42) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr7 = this.f;
            long j8 = this.k;
            this.k = j8 - 1;
            UnsafeUtil.R(bArr7, j8, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr8 = this.f;
            long j9 = this.k;
            this.k = j9 - 1;
            UnsafeUtil.R(bArr8, j9, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr9 = this.f;
            long j10 = this.k;
            this.k = j10 - 1;
            UnsafeUtil.R(bArr9, j10, (byte) ((j & 127) | 128));
        }

        private void B0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) j);
        }

        private void C0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 42));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr7 = this.f;
            long j8 = this.k;
            this.k = j8 - 1;
            UnsafeUtil.R(bArr7, j8, (byte) ((j & 127) | 128));
        }

        private void D0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 35));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) ((j & 127) | 128));
        }

        private void E0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 63));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 56) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 49) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 42) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr7 = this.f;
            long j8 = this.k;
            this.k = j8 - 1;
            UnsafeUtil.R(bArr7, j8, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr8 = this.f;
            long j9 = this.k;
            this.k = j9 - 1;
            UnsafeUtil.R(bArr8, j9, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr9 = this.f;
            long j10 = this.k;
            this.k = j10 - 1;
            UnsafeUtil.R(bArr9, j10, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr10 = this.f;
            long j11 = this.k;
            this.k = j11 - 1;
            UnsafeUtil.R(bArr10, j11, (byte) ((j & 127) | 128));
        }

        private void F0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (((int) j) >>> 14));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) ((j & 127) | 128));
        }

        private void G0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 7));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) ((((int) j) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void o0() {
            q0(E());
        }

        private void p0(int i) {
            q0(F(i));
        }

        private void q0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.c()) {
                v44.a("Allocator returned non-heap buffer");
                return;
            }
            n0();
            this.c.addFirst(allocatedBuffer);
            this.e = allocatedBuffer;
            this.f = allocatedBuffer.a();
            long jB = allocatedBuffer.b();
            this.h = allocatedBuffer.e() + jB;
            long jG = jB + allocatedBuffer.g();
            this.g = jG;
            this.i = jG - 1;
            long j = this.h - 1;
            this.j = j;
            this.k = j;
        }

        private void s0(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) (i >>> 28));
            byte[] bArr2 = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr2, j2, (byte) (((i >>> 21) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr3 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr3, j3, (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr4 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr4, j4, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr5 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr5, j5, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void t0(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) (i >>> 21));
            byte[] bArr2 = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr2, j2, (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr3 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr3, j3, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr4 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr4, j4, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void u0(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) i);
        }

        private void v0(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) (i >>> 14));
            byte[] bArr2 = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr2, j2, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr3 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr3, j3, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void w0(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) (i >>> 7));
            byte[] bArr2 = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr2, j2, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void x0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 49));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 42) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr7 = this.f;
            long j8 = this.k;
            this.k = j8 - 1;
            UnsafeUtil.R(bArr7, j8, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr8 = this.f;
            long j9 = this.k;
            this.k = j9 - 1;
            UnsafeUtil.R(bArr8, j9, (byte) ((j & 127) | 128));
        }

        private void y0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 28));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) ((j & 127) | 128));
        }

        private void z0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 21));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) ((j & 127) | 128));
        }

        @Override // com.google.protobuf.BinaryWriter
        public void G(int i) {
            if (spaceLeft() < i) {
                p0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void H(boolean z) {
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void M(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) ((i >> 24) & 255));
            byte[] bArr2 = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr2, j2, (byte) ((i >> 16) & 255));
            byte[] bArr3 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr3, j3, (byte) ((i >> 8) & 255));
            byte[] bArr4 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr4, j4, (byte) (i & 255));
        }

        @Override // com.google.protobuf.BinaryWriter
        public void P(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (((int) (j >> 56)) & 255));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((int) (j >> 48)) & 255));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((int) (j >> 40)) & 255));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((int) (j >> 32)) & 255));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((int) (j >> 24)) & 255));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) (((int) (j >> 16)) & 255));
            byte[] bArr7 = this.f;
            long j8 = this.k;
            this.k = j8 - 1;
            UnsafeUtil.R(bArr7, j8, (byte) (((int) (j >> 8)) & 255));
            byte[] bArr8 = this.f;
            long j9 = this.k;
            this.k = j9 - 1;
            UnsafeUtil.R(bArr8, j9, (byte) (((int) j) & 255));
        }

        @Override // com.google.protobuf.BinaryWriter
        public void U(int i) {
            if (i >= 0) {
                j0(i);
            } else {
                k0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void Z(int i) {
            j0(CodedOutputStream.encodeZigZag32(i));
        }

        @Override // com.google.protobuf.BinaryWriter
        public void c0(long j) {
            k0(CodedOutputStream.encodeZigZag64(j));
        }

        @Override // com.google.protobuf.Writer
        public void g(int i, Object obj) {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.a().e(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.d + m0();
        }

        @Override // com.google.protobuf.Writer
        public void i(int i) {
            writeTag(i, 3);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void j0(int i) {
            if ((i & (-128)) == 0) {
                u0(i);
                return;
            }
            if ((i & (-16384)) == 0) {
                w0(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                v0(i);
            } else if (((-268435456) & i) == 0) {
                t0(i);
            } else {
                s0(i);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        public void k0(long j) {
            switch (BinaryWriter.B(j)) {
                case 1:
                    B0(j);
                    break;
                case 2:
                    G0(j);
                    break;
                case 3:
                    F0(j);
                    break;
                case 4:
                    z0(j);
                    break;
                case 5:
                    y0(j);
                    break;
                case 6:
                    D0(j);
                    break;
                case 7:
                    C0(j);
                    break;
                case 8:
                    x0(j);
                    break;
                case 9:
                    A0(j);
                    break;
                case 10:
                    E0(j);
                    break;
            }
        }

        public final int l0() {
            return (int) this.k;
        }

        public int m0() {
            return (int) (this.j - this.k);
        }

        public void n0() {
            if (this.e != null) {
                this.d += m0();
                this.e.h((l0() - this.e.b()) + 1);
                this.e = null;
                this.k = 0L;
                this.j = 0L;
            }
        }

        @Override // com.google.protobuf.Writer
        public void p(int i) {
            writeTag(i, 4);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void r0(String str) {
            char cCharAt;
            G(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt = str.charAt(length)) >= '\u0080') {
                    break;
                }
                byte[] bArr = this.f;
                long j = this.k;
                this.k = j - 1;
                UnsafeUtil.R(bArr, j, (byte) cCharAt);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < '\u0080') {
                    long j2 = this.k;
                    if (j2 > this.i) {
                        byte[] bArr2 = this.f;
                        this.k = j2 - 1;
                        UnsafeUtil.R(bArr2, j2, (byte) cCharAt2);
                    } else if (cCharAt2 < '\u0800') {
                        long j3 = this.k;
                        if (j3 > this.g) {
                            byte[] bArr3 = this.f;
                            this.k = j3 - 1;
                            UnsafeUtil.R(bArr3, j3, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                            byte[] bArr4 = this.f;
                            long j4 = this.k;
                            this.k = j4 - 1;
                            UnsafeUtil.R(bArr4, j4, (byte) ((cCharAt2 >>> 6) | 960));
                        } else if (cCharAt2 < '\ud800' || '\udfff' < cCharAt2) {
                            long j5 = this.k;
                            if (j5 > this.g + 1) {
                                byte[] bArr5 = this.f;
                                this.k = j5 - 1;
                                UnsafeUtil.R(bArr5, j5, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                byte[] bArr6 = this.f;
                                long j6 = this.k;
                                this.k = j6 - 1;
                                UnsafeUtil.R(bArr6, j6, (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                byte[] bArr7 = this.f;
                                long j7 = this.k;
                                this.k = j7 - 1;
                                UnsafeUtil.R(bArr7, j7, (byte) ((cCharAt2 >>> '\f') | 480));
                            } else {
                                if (this.k > this.g + 2) {
                                    if (length != 0) {
                                        char cCharAt3 = str.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                            byte[] bArr8 = this.f;
                                            long j8 = this.k;
                                            this.k = j8 - 1;
                                            UnsafeUtil.R(bArr8, j8, (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            byte[] bArr9 = this.f;
                                            long j9 = this.k;
                                            this.k = j9 - 1;
                                            UnsafeUtil.R(bArr9, j9, (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            byte[] bArr10 = this.f;
                                            long j10 = this.k;
                                            this.k = j10 - 1;
                                            UnsafeUtil.R(bArr10, j10, (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            byte[] bArr11 = this.f;
                                            long j11 = this.k;
                                            this.k = j11 - 1;
                                            UnsafeUtil.R(bArr11, j11, (byte) ((codePoint >>> 18) | 240));
                                        }
                                    }
                                    throw new Utf8.UnpairedSurrogateException(length - 1, length);
                                }
                                G(length);
                                length++;
                            }
                        }
                    }
                }
                length--;
            }
        }

        public int spaceLeft() {
            return (int) (this.k - this.i);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i, int i2) {
            if (i < 0 || i + i2 > bArr.length) {
                kr3.a("value.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            G(i2);
            this.k -= i2;
            System.arraycopy(bArr, i, this.f, l0() + 1, i2);
        }

        @Override // com.google.protobuf.Writer
        public void writeBool(int i, boolean z) {
            G(6);
            write(z ? (byte) 1 : (byte) 0);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeBytes(int i, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                G(10);
                j0(byteString.size());
                writeTag(i, 2);
            } catch (IOException e) {
                cx0.a(e);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed32(int i, int i2) {
            G(9);
            M(i2);
            writeTag(i, 5);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed64(int i, long j) {
            G(13);
            P(j);
            writeTag(i, 1);
        }

        @Override // com.google.protobuf.Writer
        public void writeInt32(int i, int i2) {
            G(15);
            U(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i, int i2) {
            if (i < 0 || i + i2 > bArr.length) {
                kr3.a("value.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            if (spaceLeft() >= i2) {
                this.k -= i2;
                System.arraycopy(bArr, i, this.f, l0() + 1, i2);
            } else {
                this.d += i2;
                this.c.addFirst(AllocatedBuffer.k(bArr, i, i2));
                o0();
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt32(int i, int i2) {
            G(10);
            Z(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt64(int i, long j) {
            G(15);
            c0(j);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeString(int i, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            r0(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public void writeTag(int i, int i2) {
            j0(WireFormat.makeTag(i, i2));
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt32(int i, int i2) {
            G(10);
            j0(i2);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt64(int i, long j) {
            G(15);
            k0(j);
            writeTag(i, 0);
        }

        @Override // com.google.protobuf.Writer
        public void x(int i, Object obj, Schema schema) {
            int totalBytesWritten = getTotalBytesWritten();
            schema.h(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            G(10);
            j0(totalBytesWritten2);
            writeTag(i, 2);
        }

        @Override // com.google.protobuf.Writer
        public void y(int i, Object obj, Schema schema) {
            writeTag(i, 4);
            schema.h(obj, this);
            writeTag(i, 3);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte b) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, b);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            G(iRemaining);
            this.k -= iRemaining;
            byteBuffer.get(this.f, l0() + 1, iRemaining);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(AllocatedBuffer.i(byteBuffer));
                o0();
            }
            this.k -= iRemaining;
            byteBuffer.get(this.f, l0() + 1, iRemaining);
        }
    }
}
