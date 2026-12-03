package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite;
import com.google.crypto.tink.shaded.protobuf.Internal;
import com.google.crypto.tink.shaded.protobuf.LazyField;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.shaded.protobuf.WireFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class FieldSet<T extends FieldDescriptorLite<T>> {
    public static final FieldSet d = new FieldSet(true);
    public final SmallSortedMap a;
    public boolean b;
    public boolean c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.FieldSet$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            b = iArr;
            try {
                iArr[WireFormat.FieldType.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[WireFormat.FieldType.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[WireFormat.FieldType.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[WireFormat.FieldType.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[WireFormat.FieldType.g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[WireFormat.FieldType.h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[WireFormat.FieldType.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[WireFormat.FieldType.j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[WireFormat.FieldType.l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[WireFormat.FieldType.m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[WireFormat.FieldType.k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[WireFormat.FieldType.n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[WireFormat.FieldType.o.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[WireFormat.FieldType.q.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[WireFormat.FieldType.r.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[WireFormat.FieldType.s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[WireFormat.FieldType.t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[WireFormat.FieldType.p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
        MessageLite.Builder a0(MessageLite.Builder builder, MessageLite messageLite);

        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    public FieldSet(boolean z) {
        this(SmallSortedMap.s());
        u();
    }

    public static void A(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i, Object obj) {
        if (fieldType == WireFormat.FieldType.l) {
            codedOutputStream.S0(i, (MessageLite) obj);
        } else {
            codedOutputStream.h1(i, m(fieldType, false));
            B(codedOutputStream, fieldType, obj);
        }
    }

    public static void B(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) {
        switch (AnonymousClass1.b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.N0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.R0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.X0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.j1(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.W0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.Q0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.P0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.J0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.U0((MessageLite) obj);
                break;
            case 10:
                codedOutputStream.Z0((MessageLite) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.g1((String) obj);
                    break;
                } else {
                    codedOutputStream.M0((ByteString) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.K0((byte[]) obj);
                    break;
                } else {
                    codedOutputStream.M0((ByteString) obj);
                    break;
                }
            case 13:
                codedOutputStream.i1(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.c1(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.d1(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.e1(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.f1(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof Internal.EnumLite)) {
                    codedOutputStream.O0(((Integer) obj).intValue());
                    break;
                } else {
                    codedOutputStream.O0(((Internal.EnumLite) obj).getNumber());
                    break;
                }
        }
    }

    public static Object c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int d(WireFormat.FieldType fieldType, int i, Object obj) {
        int iU0 = CodedOutputStream.u0(i);
        if (fieldType == WireFormat.FieldType.l) {
            iU0 *= 2;
        }
        return iU0 + e(fieldType, obj);
    }

    public static int e(WireFormat.FieldType fieldType, Object obj) {
        switch (AnonymousClass1.b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.M(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.U(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.a0(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.y0(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.Y(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.S(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.Q(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.H(((Boolean) obj).booleanValue());
            case 9:
                return ((MessageLite) obj).getSerializedSize();
            case 10:
                return obj instanceof LazyField ? CodedOutputStream.d0((LazyField) obj) : CodedOutputStream.h0((MessageLite) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.K((ByteString) obj) : CodedOutputStream.t0((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.K((ByteString) obj) : CodedOutputStream.I((byte[]) obj);
            case 13:
                return CodedOutputStream.w0(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.l0(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.n0(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.p0(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.r0(((Long) obj).longValue());
            case 18:
                return obj instanceof Internal.EnumLite ? CodedOutputStream.O(((Internal.EnumLite) obj).getNumber()) : CodedOutputStream.O(((Integer) obj).intValue());
            default:
                v44.a("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public static int f(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        WireFormat.FieldType liteType = fieldDescriptorLite.getLiteType();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.isRepeated()) {
            return d(liteType, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!fieldDescriptorLite.isPacked()) {
            int iD = 0;
            while (i < size) {
                iD += d(liteType, number, list.get(i));
                i++;
            }
            return iD;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iE = 0;
        while (i < size) {
            iE += e(liteType, list.get(i));
            i++;
        }
        return CodedOutputStream.u0(number) + iE + CodedOutputStream.w0(iE);
    }

    public static FieldSet h() {
        return d;
    }

    public static int m(WireFormat.FieldType fieldType, boolean z) {
        if (z) {
            return 2;
        }
        return fieldType.f();
    }

    public static boolean q(Map.Entry entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        if (!fieldDescriptorLite.isRepeated()) {
            return r(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!r(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean r(Object obj) {
        if (obj instanceof MessageLiteOrBuilder) {
            return ((MessageLiteOrBuilder) obj).isInitialized();
        }
        if (obj instanceof LazyField) {
            return true;
        }
        kn.a("Wrong object type used with protocol message reflection.");
        return false;
    }

    public static boolean s(WireFormat.FieldType fieldType, Object obj) {
        Internal.a(obj);
        switch (AnonymousClass1.a[fieldType.e().ordinal()]) {
            case 7:
                if ((obj instanceof ByteString) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof Internal.EnumLite)) {
                }
                break;
            case 9:
                if ((obj instanceof MessageLite) || (obj instanceof LazyField)) {
                }
                break;
        }
        return false;
    }

    public static FieldSet x() {
        return new FieldSet();
    }

    public void a(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        List arrayList;
        if (!fieldDescriptorLite.isRepeated()) {
            kn.a("addRepeatedField() can only be called on repeated fields.");
            return;
        }
        z(fieldDescriptorLite, obj);
        Object objI = i(fieldDescriptorLite);
        if (objI == null) {
            arrayList = new ArrayList();
            this.a.put(fieldDescriptorLite, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FieldSet clone() {
        SmallSortedMap smallSortedMap;
        FieldSet fieldSetX = x();
        int iM = this.a.m();
        int i = 0;
        while (true) {
            smallSortedMap = this.a;
            if (i >= iM) {
                break;
            }
            Map.Entry entryL = smallSortedMap.l(i);
            fieldSetX.y((FieldDescriptorLite) entryL.getKey(), entryL.getValue());
            i++;
        }
        for (Map.Entry entry : smallSortedMap.o()) {
            fieldSetX.y((FieldDescriptorLite) entry.getKey(), entry.getValue());
        }
        fieldSetX.c = this.c;
        return fieldSetX;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FieldSet) {
            return this.a.equals(((FieldSet) obj).a);
        }
        return false;
    }

    public Iterator g() {
        if (n()) {
            return Collections.emptyIterator();
        }
        boolean z = this.c;
        SmallSortedMap smallSortedMap = this.a;
        return z ? new LazyField.LazyIterator(smallSortedMap.j().iterator()) : smallSortedMap.j().iterator();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public Object i(FieldDescriptorLite fieldDescriptorLite) {
        Object obj = this.a.get(fieldDescriptorLite);
        return obj instanceof LazyField ? ((LazyField) obj).f() : obj;
    }

    public int j() {
        SmallSortedMap smallSortedMap;
        int iM = this.a.m();
        int i = 0;
        int iK = 0;
        while (true) {
            smallSortedMap = this.a;
            if (i >= iM) {
                break;
            }
            iK += k(smallSortedMap.l(i));
            i++;
        }
        Iterator it = smallSortedMap.o().iterator();
        while (it.hasNext()) {
            iK += k((Map.Entry) it.next());
        }
        return iK;
    }

    public final int k(Map.Entry entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        Object value = entry.getValue();
        return (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fieldDescriptorLite.isRepeated() || fieldDescriptorLite.isPacked()) ? f(fieldDescriptorLite, value) : value instanceof LazyField ? CodedOutputStream.b0(((FieldDescriptorLite) entry.getKey()).getNumber(), (LazyField) value) : CodedOutputStream.f0(((FieldDescriptorLite) entry.getKey()).getNumber(), (MessageLite) value);
    }

    public int l() {
        SmallSortedMap smallSortedMap;
        int iM = this.a.m();
        int i = 0;
        int iF = 0;
        while (true) {
            smallSortedMap = this.a;
            if (i >= iM) {
                break;
            }
            Map.Entry entryL = smallSortedMap.l(i);
            iF += f((FieldDescriptorLite) entryL.getKey(), entryL.getValue());
            i++;
        }
        for (Map.Entry entry : smallSortedMap.o()) {
            iF += f((FieldDescriptorLite) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    public boolean n() {
        return this.a.isEmpty();
    }

    public boolean o() {
        return this.b;
    }

    public boolean p() {
        int iM = this.a.m();
        int i = 0;
        while (true) {
            SmallSortedMap smallSortedMap = this.a;
            if (i >= iM) {
                Iterator it = smallSortedMap.o().iterator();
                while (it.hasNext()) {
                    if (!q((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (!q(smallSortedMap.l(i))) {
                return false;
            }
            i++;
        }
    }

    public Iterator t() {
        if (n()) {
            return Collections.emptyIterator();
        }
        boolean z = this.c;
        SmallSortedMap smallSortedMap = this.a;
        return z ? new LazyField.LazyIterator(smallSortedMap.entrySet().iterator()) : smallSortedMap.entrySet().iterator();
    }

    public void u() {
        SmallSortedMap smallSortedMap;
        if (this.b) {
            return;
        }
        int iM = this.a.m();
        int i = 0;
        while (true) {
            smallSortedMap = this.a;
            if (i >= iM) {
                break;
            }
            Object value = smallSortedMap.l(i).getValue();
            if (value instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) value).D();
            }
            i++;
        }
        Iterator it = smallSortedMap.o().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) value2).D();
            }
        }
        this.a.r();
        this.b = true;
    }

    public void v(FieldSet fieldSet) {
        SmallSortedMap smallSortedMap;
        int iM = fieldSet.a.m();
        int i = 0;
        while (true) {
            smallSortedMap = fieldSet.a;
            if (i >= iM) {
                break;
            }
            w(smallSortedMap.l(i));
            i++;
        }
        Iterator it = smallSortedMap.o().iterator();
        while (it.hasNext()) {
            w((Map.Entry) it.next());
        }
    }

    public final void w(Map.Entry entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof LazyField;
        if (fieldDescriptorLite.isRepeated()) {
            if (z) {
                t72.a("Lazy fields can not be repeated");
                return;
            }
            Object objI = i(fieldDescriptorLite);
            List list = (List) value;
            int size = list.size();
            if (objI == null) {
                objI = new ArrayList(size);
            }
            List list2 = (List) objI;
            for (int i = 0; i < size; i++) {
                list2.add(c(list.get(i)));
            }
            this.a.put(fieldDescriptorLite, objI);
            return;
        }
        if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            if (z) {
                t72.a("Lazy fields must be message-valued");
                return;
            } else {
                this.a.put(fieldDescriptorLite, c(value));
                return;
            }
        }
        Object objI2 = i(fieldDescriptorLite);
        if (objI2 == null) {
            this.a.put(fieldDescriptorLite, c(value));
            if (z) {
                this.c = true;
                return;
            }
            return;
        }
        if (z) {
            value = ((LazyField) value).f();
        }
        this.a.put(fieldDescriptorLite, fieldDescriptorLite.a0(((MessageLite) objI2).toBuilder(), (MessageLite) value).build());
    }

    public void y(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        if (!fieldDescriptorLite.isRepeated()) {
            z(fieldDescriptorLite, obj);
        } else {
            if (!(obj instanceof List)) {
                kn.a("Wrong object type used with protocol message reflection.");
                return;
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                z(fieldDescriptorLite, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof LazyField) {
            this.c = true;
        }
        this.a.put(fieldDescriptorLite, obj);
    }

    public final void z(FieldDescriptorLite fieldDescriptorLite, Object obj) {
        if (s(fieldDescriptorLite.getLiteType(), obj)) {
            return;
        }
        u44.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(fieldDescriptorLite.getNumber()), fieldDescriptorLite.getLiteType().e(), obj.getClass().getName()});
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder<T extends FieldDescriptorLite<T>> {
        public SmallSortedMap a;
        public boolean b;

        public Builder(SmallSortedMap smallSortedMap) {
            this.a = smallSortedMap;
            this.b = true;
        }

        private Builder() {
            this(SmallSortedMap.s());
        }
    }

    private FieldSet() {
        this.a = SmallSortedMap.s();
    }

    public FieldSet(SmallSortedMap smallSortedMap) {
        this.a = smallSortedMap;
        u();
    }
}
