package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.ads.RequestConfiguration;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzqv {
    public static final zzqv b;
    public static final zzqv c;
    public static final zzqv d;
    public static final zzqv e;
    public static final zzqv f;
    public static final zzqv g;
    public static final zzqv h;
    public static final zzqv i;
    public static final zzqv j;
    public static final zzqv k;
    public static final /* synthetic */ zzqv[] l;
    public final Class a;

    static {
        zzqv zzqvVar = new zzqv("VOID", 0, Void.class, Void.class, null);
        b = zzqvVar;
        Class cls = Integer.TYPE;
        zzqv zzqvVar2 = new zzqv("INT", 1, cls, Integer.class, 0);
        c = zzqvVar2;
        zzqv zzqvVar3 = new zzqv("LONG", 2, Long.TYPE, Long.class, 0L);
        d = zzqvVar3;
        zzqv zzqvVar4 = new zzqv("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        e = zzqvVar4;
        zzqv zzqvVar5 = new zzqv("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f = zzqvVar5;
        zzqv zzqvVar6 = new zzqv("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        g = zzqvVar6;
        zzqv zzqvVar7 = new zzqv("STRING", 6, String.class, String.class, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        h = zzqvVar7;
        zzqv zzqvVar8 = new zzqv("BYTE_STRING", 7, zzpm.class, zzpm.class, zzpm.b);
        i = zzqvVar8;
        zzqv zzqvVar9 = new zzqv("ENUM", 8, cls, Integer.class, null);
        j = zzqvVar9;
        zzqv zzqvVar10 = new zzqv("MESSAGE", 9, Object.class, Object.class, null);
        k = zzqvVar10;
        l = new zzqv[]{zzqvVar, zzqvVar2, zzqvVar3, zzqvVar4, zzqvVar5, zzqvVar6, zzqvVar7, zzqvVar8, zzqvVar9, zzqvVar10};
    }

    public zzqv(String str, int i2, Class cls, Class cls2, Object obj) {
        this.a = cls2;
    }

    public static zzqv[] values() {
        return (zzqv[]) l.clone();
    }

    public final Class d() {
        return this.a;
    }
}
