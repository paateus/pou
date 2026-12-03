package com.google.android.gms.internal.consent_sdk;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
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
public final class zzsz {
    public static final zzsz c;
    public static final zzsz d;
    public static final zzsz e;
    public static final zzsz f;
    public static final zzsz g;
    public static final zzsz h;
    public static final zzsz i;
    public static final zzsz j;
    public static final zzsz k;
    public static final zzsz l;
    public static final zzsz m;
    public static final zzsz n;
    public static final zzsz o;
    public static final zzsz p;
    public static final zzsz q;
    public static final zzsz r;
    public static final zzsz s;
    public static final zzsz t;
    public static final /* synthetic */ zzsz[] u;
    public final zzta a;
    public final int b;

    static {
        zzsz zzszVar = new zzsz("DOUBLE", 0, zzta.DOUBLE, 1);
        c = zzszVar;
        zzsz zzszVar2 = new zzsz("FLOAT", 1, zzta.FLOAT, 5);
        d = zzszVar2;
        zzta zztaVar = zzta.LONG;
        zzsz zzszVar3 = new zzsz("INT64", 2, zztaVar, 0);
        e = zzszVar3;
        zzsz zzszVar4 = new zzsz("UINT64", 3, zztaVar, 0);
        f = zzszVar4;
        zzta zztaVar2 = zzta.INT;
        zzsz zzszVar5 = new zzsz("INT32", 4, zztaVar2, 0);
        g = zzszVar5;
        zzsz zzszVar6 = new zzsz("FIXED64", 5, zztaVar, 1);
        h = zzszVar6;
        zzsz zzszVar7 = new zzsz("FIXED32", 6, zztaVar2, 5);
        i = zzszVar7;
        zzsz zzszVar8 = new zzsz("BOOL", 7, zzta.BOOLEAN, 0);
        j = zzszVar8;
        zzsz zzszVar9 = new zzsz("STRING", 8, zzta.STRING, 2);
        k = zzszVar9;
        zzta zztaVar3 = zzta.MESSAGE;
        zzsz zzszVar10 = new zzsz("GROUP", 9, zztaVar3, 3);
        l = zzszVar10;
        zzsz zzszVar11 = new zzsz("MESSAGE", 10, zztaVar3, 2);
        m = zzszVar11;
        zzsz zzszVar12 = new zzsz("BYTES", 11, zzta.BYTE_STRING, 2);
        n = zzszVar12;
        zzsz zzszVar13 = new zzsz("UINT32", 12, zztaVar2, 0);
        o = zzszVar13;
        zzsz zzszVar14 = new zzsz("ENUM", 13, zzta.ENUM, 0);
        p = zzszVar14;
        zzsz zzszVar15 = new zzsz("SFIXED32", 14, zztaVar2, 5);
        q = zzszVar15;
        zzsz zzszVar16 = new zzsz("SFIXED64", 15, zztaVar, 1);
        r = zzszVar16;
        zzsz zzszVar17 = new zzsz("SINT32", 16, zztaVar2, 0);
        s = zzszVar17;
        zzsz zzszVar18 = new zzsz("SINT64", 17, zztaVar, 0);
        t = zzszVar18;
        u = new zzsz[]{zzszVar, zzszVar2, zzszVar3, zzszVar4, zzszVar5, zzszVar6, zzszVar7, zzszVar8, zzszVar9, zzszVar10, zzszVar11, zzszVar12, zzszVar13, zzszVar14, zzszVar15, zzszVar16, zzszVar17, zzszVar18};
    }

    public zzsz(String str, int i2, zzta zztaVar, int i3) {
        this.a = zztaVar;
        this.b = i3;
    }

    public static zzsz[] values() {
        return (zzsz[]) u.clone();
    }

    public final zzta d() {
        return this.a;
    }

    public final int zza() {
        return this.b;
    }
}
