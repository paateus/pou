package com.google.crypto.tink.shaded.protobuf;

import com.unity3d.services.UnityAdsConstants;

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
/* loaded from: /content/classes2.dex */
public final class JavaType {
    public static final JavaType d = new JavaType("VOID", 0, Void.class, Void.class, null);
    public static final JavaType e;
    public static final JavaType f;
    public static final JavaType g;
    public static final JavaType h;
    public static final JavaType i;
    public static final JavaType j;
    public static final JavaType k;
    public static final JavaType l;
    public static final JavaType m;
    public static final /* synthetic */ JavaType[] n;
    public final Class a;
    public final Class b;
    public final Object c;

    static {
        Class cls = Integer.TYPE;
        e = new JavaType("INT", 1, cls, Integer.class, 0);
        f = new JavaType("LONG", 2, Long.TYPE, Long.class, 0L);
        g = new JavaType("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        h = new JavaType("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        i = new JavaType("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        j = new JavaType("STRING", 6, String.class, String.class, "");
        k = new JavaType("BYTE_STRING", 7, ByteString.class, ByteString.class, ByteString.b);
        l = new JavaType("ENUM", 8, cls, Integer.class, null);
        m = new JavaType("MESSAGE", 9, Object.class, Object.class, null);
        n = d();
    }

    public JavaType(String str, int i2, Class cls, Class cls2, Object obj) {
        this.a = cls;
        this.b = cls2;
        this.c = obj;
    }

    public static /* synthetic */ JavaType[] d() {
        return new JavaType[]{d, e, f, g, h, i, j, k, l, m};
    }

    public static JavaType valueOf(String str) {
        return (JavaType) java.lang.Enum.valueOf(JavaType.class, str);
    }

    public static JavaType[] values() {
        return (JavaType[]) n.clone();
    }

    public Class e() {
        return this.b;
    }
}
