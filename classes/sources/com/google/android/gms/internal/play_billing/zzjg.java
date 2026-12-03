package com.google.android.gms.internal.play_billing;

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
public final class zzjg {
    public static final zzjg c;
    public static final zzjg d;
    public static final zzjg e;
    public static final zzjg f;
    public static final zzjg g;
    public static final zzjg h;
    public static final zzjg i;
    public static final zzjg j;
    public static final zzjg k;
    public static final zzjg l;
    public static final zzjg m;
    public static final zzjg n;
    public static final zzjg o;
    public static final zzjg p;
    public static final zzjg q;
    public static final zzjg r;
    public static final zzjg s;
    public static final zzjg t;
    public static final /* synthetic */ zzjg[] u;
    public final zzjh a;
    public final int b;

    static {
        zzjg zzjgVar = new zzjg("DOUBLE", 0, zzjh.DOUBLE, 1);
        c = zzjgVar;
        zzjg zzjgVar2 = new zzjg("FLOAT", 1, zzjh.FLOAT, 5);
        d = zzjgVar2;
        zzjh zzjhVar = zzjh.LONG;
        zzjg zzjgVar3 = new zzjg("INT64", 2, zzjhVar, 0);
        e = zzjgVar3;
        zzjg zzjgVar4 = new zzjg("UINT64", 3, zzjhVar, 0);
        f = zzjgVar4;
        zzjh zzjhVar2 = zzjh.INT;
        zzjg zzjgVar5 = new zzjg("INT32", 4, zzjhVar2, 0);
        g = zzjgVar5;
        zzjg zzjgVar6 = new zzjg("FIXED64", 5, zzjhVar, 1);
        h = zzjgVar6;
        zzjg zzjgVar7 = new zzjg("FIXED32", 6, zzjhVar2, 5);
        i = zzjgVar7;
        zzjg zzjgVar8 = new zzjg("BOOL", 7, zzjh.BOOLEAN, 0);
        j = zzjgVar8;
        zzjg zzjgVar9 = new zzjg("STRING", 8, zzjh.STRING, 2);
        k = zzjgVar9;
        zzjh zzjhVar3 = zzjh.MESSAGE;
        zzjg zzjgVar10 = new zzjg("GROUP", 9, zzjhVar3, 3);
        l = zzjgVar10;
        zzjg zzjgVar11 = new zzjg("MESSAGE", 10, zzjhVar3, 2);
        m = zzjgVar11;
        zzjg zzjgVar12 = new zzjg("BYTES", 11, zzjh.BYTE_STRING, 2);
        n = zzjgVar12;
        zzjg zzjgVar13 = new zzjg("UINT32", 12, zzjhVar2, 0);
        o = zzjgVar13;
        zzjg zzjgVar14 = new zzjg("ENUM", 13, zzjh.ENUM, 0);
        p = zzjgVar14;
        zzjg zzjgVar15 = new zzjg("SFIXED32", 14, zzjhVar2, 5);
        q = zzjgVar15;
        zzjg zzjgVar16 = new zzjg("SFIXED64", 15, zzjhVar, 1);
        r = zzjgVar16;
        zzjg zzjgVar17 = new zzjg("SINT32", 16, zzjhVar2, 0);
        s = zzjgVar17;
        zzjg zzjgVar18 = new zzjg("SINT64", 17, zzjhVar, 0);
        t = zzjgVar18;
        u = new zzjg[]{zzjgVar, zzjgVar2, zzjgVar3, zzjgVar4, zzjgVar5, zzjgVar6, zzjgVar7, zzjgVar8, zzjgVar9, zzjgVar10, zzjgVar11, zzjgVar12, zzjgVar13, zzjgVar14, zzjgVar15, zzjgVar16, zzjgVar17, zzjgVar18};
    }

    public zzjg(String str, int i2, zzjh zzjhVar, int i3) {
        this.a = zzjhVar;
        this.b = i3;
    }

    public static zzjg[] values() {
        return (zzjg[]) u.clone();
    }

    public final zzjh d() {
        return this.a;
    }

    public final int zza() {
        return this.b;
    }
}
