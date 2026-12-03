package com.google.android.gms.internal.play_billing;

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
public final class zzhc {
    public static final zzhc b;
    public static final zzhc c;
    public static final zzhc d;
    public static final zzhc e;
    public static final zzhc f;
    public static final zzhc g;
    public static final zzhc h;
    public static final zzhc i;
    public static final zzhc j;
    public static final zzhc k;
    public static final /* synthetic */ zzhc[] l;
    public final Class a;

    static {
        zzhc zzhcVar = new zzhc("VOID", 0, Void.class, Void.class, null);
        b = zzhcVar;
        Class cls = Integer.TYPE;
        zzhc zzhcVar2 = new zzhc("INT", 1, cls, Integer.class, 0);
        c = zzhcVar2;
        zzhc zzhcVar3 = new zzhc("LONG", 2, Long.TYPE, Long.class, 0L);
        d = zzhcVar3;
        zzhc zzhcVar4 = new zzhc("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        e = zzhcVar4;
        zzhc zzhcVar5 = new zzhc("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f = zzhcVar5;
        zzhc zzhcVar6 = new zzhc("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        g = zzhcVar6;
        zzhc zzhcVar7 = new zzhc("STRING", 6, String.class, String.class, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        h = zzhcVar7;
        zzhc zzhcVar8 = new zzhc("BYTE_STRING", 7, zzfp.class, zzfp.class, zzfp.b);
        i = zzhcVar8;
        zzhc zzhcVar9 = new zzhc("ENUM", 8, cls, Integer.class, null);
        j = zzhcVar9;
        zzhc zzhcVar10 = new zzhc("MESSAGE", 9, Object.class, Object.class, null);
        k = zzhcVar10;
        l = new zzhc[]{zzhcVar, zzhcVar2, zzhcVar3, zzhcVar4, zzhcVar5, zzhcVar6, zzhcVar7, zzhcVar8, zzhcVar9, zzhcVar10};
    }

    public zzhc(String str, int i2, Class cls, Class cls2, Object obj) {
        this.a = cls2;
    }

    public static zzhc[] values() {
        return (zzhc[]) l.clone();
    }

    public final Class d() {
        return this.a;
    }
}
