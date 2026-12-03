package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class FieldType {
    public static final FieldType A;
    public static final FieldType B;
    public static final FieldType C;
    public static final FieldType D;
    public static final FieldType E;
    public static final FieldType F;
    public static final FieldType G;
    public static final FieldType H;
    public static final FieldType I;
    public static final FieldType J;
    public static final FieldType K;
    public static final FieldType L;
    public static final FieldType M;
    public static final FieldType N;
    public static final FieldType O;
    public static final FieldType P;
    public static final FieldType Q;
    public static final FieldType R;
    public static final FieldType S;
    public static final FieldType T;
    public static final FieldType U;
    public static final FieldType V;
    public static final FieldType W;
    public static final FieldType X;
    public static final FieldType Y;
    public static final FieldType Z;
    public static final FieldType a0;
    public static final FieldType b0;
    public static final FieldType c0;
    public static final FieldType d0;
    public static final FieldType[] e0;
    public static final FieldType f;
    public static final java.lang.reflect.Type[] f0;
    public static final FieldType g;
    public static final /* synthetic */ FieldType[] g0;
    public static final FieldType h;
    public static final FieldType i;
    public static final FieldType j;
    public static final FieldType k;
    public static final FieldType l;
    public static final FieldType m;
    public static final FieldType n;
    public static final FieldType o;
    public static final FieldType p;
    public static final FieldType q;
    public static final FieldType r;
    public static final FieldType s;
    public static final FieldType t;
    public static final FieldType u;
    public static final FieldType v;
    public static final FieldType w;
    public static final FieldType x;
    public static final FieldType y;
    public static final FieldType z;
    public final JavaType a;
    public final int b;
    public final Collection c;
    public final Class d;
    public final boolean e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.FieldType$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JavaType.values().length];
            a = iArr;
            try {
                iArr[JavaType.k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JavaType.m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JavaType.j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum Collection {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        public final boolean a;

        Collection(boolean z) {
            this.a = z;
        }

        public boolean e() {
            return this.a;
        }
    }

    static {
        Collection collection = Collection.SCALAR;
        JavaType javaType = JavaType.h;
        f = new FieldType("DOUBLE", 0, 0, collection, javaType);
        JavaType javaType2 = JavaType.g;
        g = new FieldType("FLOAT", 1, 1, collection, javaType2);
        JavaType javaType3 = JavaType.f;
        h = new FieldType("INT64", 2, 2, collection, javaType3);
        i = new FieldType("UINT64", 3, 3, collection, javaType3);
        JavaType javaType4 = JavaType.e;
        j = new FieldType("INT32", 4, 4, collection, javaType4);
        k = new FieldType("FIXED64", 5, 5, collection, javaType3);
        l = new FieldType("FIXED32", 6, 6, collection, javaType4);
        JavaType javaType5 = JavaType.i;
        m = new FieldType("BOOL", 7, 7, collection, javaType5);
        JavaType javaType6 = JavaType.j;
        n = new FieldType("STRING", 8, 8, collection, javaType6);
        JavaType javaType7 = JavaType.m;
        o = new FieldType("MESSAGE", 9, 9, collection, javaType7);
        JavaType javaType8 = JavaType.k;
        p = new FieldType("BYTES", 10, 10, collection, javaType8);
        q = new FieldType("UINT32", 11, 11, collection, javaType4);
        JavaType javaType9 = JavaType.l;
        r = new FieldType("ENUM", 12, 12, collection, javaType9);
        s = new FieldType("SFIXED32", 13, 13, collection, javaType4);
        t = new FieldType("SFIXED64", 14, 14, collection, javaType3);
        u = new FieldType("SINT32", 15, 15, collection, javaType4);
        v = new FieldType("SINT64", 16, 16, collection, javaType3);
        w = new FieldType("GROUP", 17, 17, collection, javaType7);
        Collection collection2 = Collection.VECTOR;
        x = new FieldType("DOUBLE_LIST", 18, 18, collection2, javaType);
        y = new FieldType("FLOAT_LIST", 19, 19, collection2, javaType2);
        z = new FieldType("INT64_LIST", 20, 20, collection2, javaType3);
        A = new FieldType("UINT64_LIST", 21, 21, collection2, javaType3);
        B = new FieldType("INT32_LIST", 22, 22, collection2, javaType4);
        C = new FieldType("FIXED64_LIST", 23, 23, collection2, javaType3);
        D = new FieldType("FIXED32_LIST", 24, 24, collection2, javaType4);
        E = new FieldType("BOOL_LIST", 25, 25, collection2, javaType5);
        F = new FieldType("STRING_LIST", 26, 26, collection2, javaType6);
        G = new FieldType("MESSAGE_LIST", 27, 27, collection2, javaType7);
        H = new FieldType("BYTES_LIST", 28, 28, collection2, javaType8);
        I = new FieldType("UINT32_LIST", 29, 29, collection2, javaType4);
        J = new FieldType("ENUM_LIST", 30, 30, collection2, javaType9);
        K = new FieldType("SFIXED32_LIST", 31, 31, collection2, javaType4);
        L = new FieldType("SFIXED64_LIST", 32, 32, collection2, javaType3);
        M = new FieldType("SINT32_LIST", 33, 33, collection2, javaType4);
        N = new FieldType("SINT64_LIST", 34, 34, collection2, javaType3);
        Collection collection3 = Collection.PACKED_VECTOR;
        O = new FieldType("DOUBLE_LIST_PACKED", 35, 35, collection3, javaType);
        P = new FieldType("FLOAT_LIST_PACKED", 36, 36, collection3, javaType2);
        Q = new FieldType("INT64_LIST_PACKED", 37, 37, collection3, javaType3);
        R = new FieldType("UINT64_LIST_PACKED", 38, 38, collection3, javaType3);
        S = new FieldType("INT32_LIST_PACKED", 39, 39, collection3, javaType4);
        T = new FieldType("FIXED64_LIST_PACKED", 40, 40, collection3, javaType3);
        U = new FieldType("FIXED32_LIST_PACKED", 41, 41, collection3, javaType4);
        V = new FieldType("BOOL_LIST_PACKED", 42, 42, collection3, javaType5);
        W = new FieldType("UINT32_LIST_PACKED", 43, 43, collection3, javaType4);
        X = new FieldType("ENUM_LIST_PACKED", 44, 44, collection3, javaType9);
        Y = new FieldType("SFIXED32_LIST_PACKED", 45, 45, collection3, javaType4);
        Z = new FieldType("SFIXED64_LIST_PACKED", 46, 46, collection3, javaType3);
        a0 = new FieldType("SINT32_LIST_PACKED", 47, 47, collection3, javaType4);
        b0 = new FieldType("SINT64_LIST_PACKED", 48, 48, collection3, javaType3);
        c0 = new FieldType("GROUP_LIST", 49, 49, collection2, javaType7);
        d0 = new FieldType("MAP", 50, 50, Collection.MAP, JavaType.d);
        g0 = d();
        f0 = new java.lang.reflect.Type[0];
        FieldType[] fieldTypeArrValues = values();
        e0 = new FieldType[fieldTypeArrValues.length];
        for (FieldType fieldType : fieldTypeArrValues) {
            e0[fieldType.b] = fieldType;
        }
    }

    public FieldType(String str, int i2, int i3, Collection collection, JavaType javaType) {
        int i4;
        this.b = i3;
        this.c = collection;
        this.a = javaType;
        int iOrdinal = collection.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            this.d = javaType.e();
        } else {
            this.d = null;
        }
        this.e = (collection != Collection.SCALAR || (i4 = AnonymousClass1.a[javaType.ordinal()]) == 1 || i4 == 2 || i4 == 3) ? false : true;
    }

    public static /* synthetic */ FieldType[] d() {
        return new FieldType[]{f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, a0, b0, c0, d0};
    }

    public static FieldType valueOf(String str) {
        return (FieldType) java.lang.Enum.valueOf(FieldType.class, str);
    }

    public static FieldType[] values() {
        return (FieldType[]) g0.clone();
    }

    public int e() {
        return this.b;
    }

    public boolean f() {
        return this.c.e();
    }

    public boolean i() {
        return this.c == Collection.MAP;
    }
}
