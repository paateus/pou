package com.google.crypto.tink.shaded.protobuf;

import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class WireFormat {
    public static final int a = c(1, 3);
    public static final int b = c(1, 4);
    public static final int c = c(2, 0);
    public static final int d = c(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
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
    public static class FieldType {
        public static final FieldType c = new FieldType("DOUBLE", 0, JavaType.DOUBLE, 1);
        public static final FieldType d = new FieldType("FLOAT", 1, JavaType.FLOAT, 5);
        public static final FieldType e;
        public static final FieldType f;
        public static final FieldType g;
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
        public static final /* synthetic */ FieldType[] u;
        public final JavaType a;
        public final int b;

        static {
            JavaType javaType = JavaType.LONG;
            int i2 = 2;
            e = new FieldType("INT64", 2, javaType, 0);
            f = new FieldType("UINT64", 3, javaType, 0);
            JavaType javaType2 = JavaType.INT;
            g = new FieldType("INT32", 4, javaType2, 0);
            h = new FieldType("FIXED64", 5, javaType, 1);
            i = new FieldType("FIXED32", 6, javaType2, 5);
            j = new FieldType("BOOL", 7, JavaType.BOOLEAN, 0);
            k = new FieldType("STRING", 8, JavaType.STRING, i2) { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.1
            };
            JavaType javaType3 = JavaType.MESSAGE;
            l = new FieldType("GROUP", 9, javaType3, 3) { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.2
            };
            m = new FieldType("MESSAGE", 10, javaType3, i2) { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.3
            };
            n = new FieldType("BYTES", 11, JavaType.BYTE_STRING, i2) { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.4
            };
            o = new FieldType("UINT32", 12, javaType2, 0);
            p = new FieldType("ENUM", 13, JavaType.ENUM, 0);
            q = new FieldType("SFIXED32", 14, javaType2, 5);
            r = new FieldType("SFIXED64", 15, javaType, 1);
            s = new FieldType("SINT32", 16, javaType2, 0);
            t = new FieldType("SINT64", 17, javaType, 0);
            u = d();
        }

        public FieldType(String str, int i2, JavaType javaType, int i3) {
            this.a = javaType;
            this.b = i3;
        }

        public static /* synthetic */ FieldType[] d() {
            return new FieldType[]{c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t};
        }

        public static FieldType valueOf(String str) {
            return (FieldType) java.lang.Enum.valueOf(FieldType.class, str);
        }

        public static FieldType[] values() {
            return (FieldType[]) u.clone();
        }

        public JavaType e() {
            return this.a;
        }

        public int f() {
            return this.b;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum JavaType {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(ByteString.b),
        ENUM(null),
        MESSAGE(null);

        public final Object a;

        JavaType(Object obj) {
            this.a = obj;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum Utf8Validation {
        LOOSE { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.1
        },
        STRICT { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.2
        },
        LAZY { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.3
        }
    }

    private WireFormat() {
    }

    public static int a(int i) {
        return i >>> 3;
    }

    public static int b(int i) {
        return i & 7;
    }

    public static int c(int i, int i2) {
        return (i << 3) | i2;
    }
}
