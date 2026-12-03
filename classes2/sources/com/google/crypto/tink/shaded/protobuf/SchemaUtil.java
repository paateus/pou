package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.Internal;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class SchemaUtil {
    public static final Class a = D();
    public static final UnknownFieldSchema b = E();
    public static final UnknownFieldSchema c = new UnknownFieldSetLiteSchema();

    private SchemaUtil() {
    }

    public static int A(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof LongArrayList)) {
            int iY0 = 0;
            while (i < size) {
                iY0 += CodedOutputStream.y0(((Long) list.get(i)).longValue());
                i++;
            }
            return iY0;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iY02 = 0;
        while (i < size) {
            iY02 += CodedOutputStream.y0(longArrayList.getLong(i));
            i++;
        }
        return iY02;
    }

    public static Object B(Object obj, int i, List list, Internal.EnumLiteMap enumLiteMap, Object obj2, UnknownFieldSchema unknownFieldSchema) {
        if (enumLiteMap == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (enumLiteMap.findValueByNumber(iIntValue) == null) {
                    obj2 = L(obj, i, iIntValue, obj2, unknownFieldSchema);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int iIntValue2 = num.intValue();
            if (enumLiteMap.findValueByNumber(iIntValue2) != null) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = L(obj, i, iIntValue2, obj2, unknownFieldSchema);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    public static Object C(Object obj, int i, List list, Internal.EnumVerifier enumVerifier, Object obj2, UnknownFieldSchema unknownFieldSchema) {
        if (enumVerifier == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!enumVerifier.isInRange(iIntValue)) {
                    obj2 = L(obj, i, iIntValue, obj2, unknownFieldSchema);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int iIntValue2 = num.intValue();
            if (enumVerifier.isInRange(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = L(obj, i, iIntValue2, obj2, unknownFieldSchema);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    public static Class D() {
        if (Protobuf.d) {
            return null;
        }
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static UnknownFieldSchema E() {
        try {
            Class clsF = F();
            if (clsF == null) {
                return null;
            }
            return (UnknownFieldSchema) clsF.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class F() {
        if (Protobuf.d) {
            return null;
        }
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void G(ExtensionSchema extensionSchema, Object obj, Object obj2) {
        FieldSet fieldSetC = extensionSchema.c(obj2);
        if (fieldSetC.n()) {
            return;
        }
        extensionSchema.d(obj).v(fieldSetC);
    }

    public static void H(MapFieldSchema mapFieldSchema, Object obj, Object obj2, long j) {
        UnsafeUtil.Y(obj, j, mapFieldSchema.a(UnsafeUtil.H(obj, j), UnsafeUtil.H(obj2, j)));
    }

    public static void I(UnknownFieldSchema unknownFieldSchema, Object obj, Object obj2) {
        unknownFieldSchema.p(obj, unknownFieldSchema.k(unknownFieldSchema.g(obj), unknownFieldSchema.g(obj2)));
    }

    public static void J(Class cls) {
        Class cls2;
        if (GeneratedMessageLite.class.isAssignableFrom(cls) || Protobuf.d || (cls2 = a) == null || cls2.isAssignableFrom(cls)) {
            return;
        }
        kn.a("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    public static boolean K(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Object L(Object obj, int i, int i2, Object obj2, UnknownFieldSchema unknownFieldSchema) {
        if (obj2 == null) {
            obj2 = unknownFieldSchema.f(obj);
        }
        unknownFieldSchema.e(obj2, i, i2);
        return obj2;
    }

    public static UnknownFieldSchema M() {
        return b;
    }

    public static UnknownFieldSchema N() {
        return c;
    }

    public static void O(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.m(i, list, z);
    }

    public static void P(int i, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.u(i, list);
    }

    public static void Q(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.t(i, list, z);
    }

    public static void R(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.s(i, list, z);
    }

    public static void S(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.l(i, list, z);
    }

    public static void T(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.j(i, list, z);
    }

    public static void U(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.a(i, list, z);
    }

    public static void V(int i, List list, Writer writer, Schema schema) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.y(i, list, schema);
    }

    public static void W(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.h(i, list, z);
    }

    public static void X(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.r(i, list, z);
    }

    public static void Y(int i, List list, Writer writer, Schema schema) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.z(i, list, schema);
    }

    public static void Z(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.k(i, list, z);
    }

    public static int a(int i, AbstractMessageLite abstractMessageLite, Schema schema) {
        return CodedOutputStream.u0(i) + b(abstractMessageLite, schema);
    }

    public static void a0(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.c(i, list, z);
    }

    public static int b(AbstractMessageLite abstractMessageLite, Schema schema) {
        return CodedOutputStream.e0(abstractMessageLite.d(schema));
    }

    public static void b0(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.q(i, list, z);
    }

    public static int c(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? CodedOutputStream.u0(i) + CodedOutputStream.e0(size) : size * CodedOutputStream.G(i, true);
    }

    public static void c0(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.o(i, list, z);
    }

    public static int d(List list) {
        return list.size();
    }

    public static void d0(int i, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.f(i, list);
    }

    public static int e(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU0 = size * CodedOutputStream.u0(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iU0 += CodedOutputStream.K((ByteString) list.get(i2));
        }
        return iU0;
    }

    public static void e0(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.n(i, list, z);
    }

    public static int f(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = g(list);
        return z ? CodedOutputStream.u0(i) + CodedOutputStream.e0(iG) : iG + (size * CodedOutputStream.u0(i));
    }

    public static void f0(int i, List list, Writer writer, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.d(i, list, z);
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof IntArrayList)) {
            int iO = 0;
            while (i < size) {
                iO += CodedOutputStream.O(((Integer) list.get(i)).intValue());
                i++;
            }
            return iO;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iO2 = 0;
        while (i < size) {
            iO2 += CodedOutputStream.O(intArrayList.getInt(i));
            i++;
        }
        return iO2;
    }

    public static int h(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? CodedOutputStream.u0(i) + CodedOutputStream.e0(size * 4) : size * CodedOutputStream.P(i, 0);
    }

    public static int i(List list) {
        return list.size() * 4;
    }

    public static int j(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? CodedOutputStream.u0(i) + CodedOutputStream.e0(size * 8) : size * CodedOutputStream.R(i, 0L);
    }

    public static int k(List list) {
        return list.size() * 8;
    }

    public static int l(int i, List list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iV += CodedOutputStream.V(i, (MessageLite) list.get(i2), schema);
        }
        return iV;
    }

    public static int m(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iN = n(list);
        return z ? CodedOutputStream.u0(i) + CodedOutputStream.e0(iN) : iN + (size * CodedOutputStream.u0(i));
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof IntArrayList)) {
            int iY = 0;
            while (i < size) {
                iY += CodedOutputStream.Y(((Integer) list.get(i)).intValue());
                i++;
            }
            return iY;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iY2 = 0;
        while (i < size) {
            iY2 += CodedOutputStream.Y(intArrayList.getInt(i));
            i++;
        }
        return iY2;
    }

    public static int o(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        int iP = p(list);
        return z ? CodedOutputStream.u0(i) + CodedOutputStream.e0(iP) : iP + (list.size() * CodedOutputStream.u0(i));
    }

    public static int p(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof LongArrayList)) {
            int iA0 = 0;
            while (i < size) {
                iA0 += CodedOutputStream.a0(((Long) list.get(i)).longValue());
                i++;
            }
            return iA0;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iA02 = 0;
        while (i < size) {
            iA02 += CodedOutputStream.a0(longArrayList.getLong(i));
            i++;
        }
        return iA02;
    }

    public static int q(int i, Object obj, Schema schema) {
        return obj instanceof LazyFieldLite ? CodedOutputStream.c0(i, (LazyFieldLite) obj) : a(i, (AbstractMessageLite) obj, schema);
    }

    public static int r(int i, List list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU0 = CodedOutputStream.u0(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iU0 += obj instanceof LazyFieldLite ? CodedOutputStream.d0((LazyFieldLite) obj) : b((AbstractMessageLite) obj, schema);
        }
        return iU0;
    }

    public static int s(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z ? CodedOutputStream.u0(i) + CodedOutputStream.e0(iT) : iT + (size * CodedOutputStream.u0(i));
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof IntArrayList)) {
            int iP0 = 0;
            while (i < size) {
                iP0 += CodedOutputStream.p0(((Integer) list.get(i)).intValue());
                i++;
            }
            return iP0;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iP02 = 0;
        while (i < size) {
            iP02 += CodedOutputStream.p0(intArrayList.getInt(i));
            i++;
        }
        return iP02;
    }

    public static int u(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = v(list);
        return z ? CodedOutputStream.u0(i) + CodedOutputStream.e0(iV) : iV + (size * CodedOutputStream.u0(i));
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof LongArrayList)) {
            int iR0 = 0;
            while (i < size) {
                iR0 += CodedOutputStream.r0(((Long) list.get(i)).longValue());
                i++;
            }
            return iR0;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iR02 = 0;
        while (i < size) {
            iR02 += CodedOutputStream.r0(longArrayList.getLong(i));
            i++;
        }
        return iR02;
    }

    public static int w(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iU0 = CodedOutputStream.u0(i) * size;
        if (!(list instanceof LazyStringList)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                iU0 += obj instanceof ByteString ? CodedOutputStream.K((ByteString) obj) : CodedOutputStream.t0((String) obj);
                i2++;
            }
            return iU0;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        while (i2 < size) {
            Object raw = lazyStringList.getRaw(i2);
            iU0 += raw instanceof ByteString ? CodedOutputStream.K((ByteString) raw) : CodedOutputStream.t0((String) raw);
            i2++;
        }
        return iU0;
    }

    public static int x(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z ? CodedOutputStream.u0(i) + CodedOutputStream.e0(iY) : iY + (size * CodedOutputStream.u0(i));
    }

    public static int y(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof IntArrayList)) {
            int iW0 = 0;
            while (i < size) {
                iW0 += CodedOutputStream.w0(((Integer) list.get(i)).intValue());
                i++;
            }
            return iW0;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iW02 = 0;
        while (i < size) {
            iW02 += CodedOutputStream.w0(intArrayList.getInt(i));
            i++;
        }
        return iW02;
    }

    public static int z(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA = A(list);
        return z ? CodedOutputStream.u0(i) + CodedOutputStream.e0(iA) : iA + (size * CodedOutputStream.u0(i));
    }
}
