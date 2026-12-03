package com.google.android.gms.internal.play_billing;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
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
public final class zzgi {
    public static final zzgi A;
    public static final zzgi B;
    public static final zzgi C;
    public static final zzgi D;
    public static final zzgi E;
    public static final zzgi F;
    public static final zzgi G;
    public static final zzgi H;
    public static final zzgi I;
    public static final zzgi J;
    public static final zzgi K;
    public static final zzgi L;
    public static final zzgi M;
    public static final zzgi N;
    public static final zzgi O;
    public static final zzgi P;
    public static final zzgi Q;
    public static final zzgi R;
    public static final zzgi S;
    public static final zzgi T;
    public static final zzgi U;
    public static final zzgi V;
    public static final zzgi W;
    public static final zzgi X;
    public static final zzgi Y;
    public static final zzgi Z;
    public static final zzgi[] a0;
    public static final zzgi b;
    public static final /* synthetic */ zzgi[] b0;
    public static final zzgi c;
    public static final zzgi d;
    public static final zzgi e;
    public static final zzgi f;
    public static final zzgi g;
    public static final zzgi h;
    public static final zzgi i;
    public static final zzgi j;
    public static final zzgi k;
    public static final zzgi l;
    public static final zzgi m;
    public static final zzgi n;
    public static final zzgi o;
    public static final zzgi p;
    public static final zzgi q;
    public static final zzgi r;
    public static final zzgi s;
    public static final zzgi t;
    public static final zzgi u;
    public static final zzgi v;
    public static final zzgi w;
    public static final zzgi x;
    public static final zzgi y;
    public static final zzgi z;
    public final int a;

    static {
        zzhc zzhcVar = zzhc.f;
        zzgi zzgiVar = new zzgi("DOUBLE", 0, 0, 1, zzhcVar);
        b = zzgiVar;
        zzhc zzhcVar2 = zzhc.e;
        zzgi zzgiVar2 = new zzgi("FLOAT", 1, 1, 1, zzhcVar2);
        c = zzgiVar2;
        zzhc zzhcVar3 = zzhc.d;
        zzgi zzgiVar3 = new zzgi("INT64", 2, 2, 1, zzhcVar3);
        d = zzgiVar3;
        zzgi zzgiVar4 = new zzgi("UINT64", 3, 3, 1, zzhcVar3);
        e = zzgiVar4;
        zzhc zzhcVar4 = zzhc.c;
        zzgi zzgiVar5 = new zzgi("INT32", 4, 4, 1, zzhcVar4);
        f = zzgiVar5;
        zzgi zzgiVar6 = new zzgi("FIXED64", 5, 5, 1, zzhcVar3);
        g = zzgiVar6;
        zzgi zzgiVar7 = new zzgi("FIXED32", 6, 6, 1, zzhcVar4);
        h = zzgiVar7;
        zzhc zzhcVar5 = zzhc.g;
        zzgi zzgiVar8 = new zzgi("BOOL", 7, 7, 1, zzhcVar5);
        i = zzgiVar8;
        zzhc zzhcVar6 = zzhc.h;
        zzgi zzgiVar9 = new zzgi("STRING", 8, 8, 1, zzhcVar6);
        j = zzgiVar9;
        zzhc zzhcVar7 = zzhc.k;
        zzgi zzgiVar10 = new zzgi("MESSAGE", 9, 9, 1, zzhcVar7);
        k = zzgiVar10;
        zzhc zzhcVar8 = zzhc.i;
        zzgi zzgiVar11 = new zzgi("BYTES", 10, 10, 1, zzhcVar8);
        l = zzgiVar11;
        zzgi zzgiVar12 = new zzgi("UINT32", 11, 11, 1, zzhcVar4);
        m = zzgiVar12;
        zzhc zzhcVar9 = zzhc.j;
        zzgi zzgiVar13 = new zzgi("ENUM", 12, 12, 1, zzhcVar9);
        n = zzgiVar13;
        zzgi zzgiVar14 = new zzgi("SFIXED32", 13, 13, 1, zzhcVar4);
        o = zzgiVar14;
        zzgi zzgiVar15 = new zzgi("SFIXED64", 14, 14, 1, zzhcVar3);
        p = zzgiVar15;
        zzgi zzgiVar16 = new zzgi("SINT32", 15, 15, 1, zzhcVar4);
        q = zzgiVar16;
        zzgi zzgiVar17 = new zzgi("SINT64", 16, 16, 1, zzhcVar3);
        r = zzgiVar17;
        zzgi zzgiVar18 = new zzgi("GROUP", 17, 17, 1, zzhcVar7);
        s = zzgiVar18;
        zzgi zzgiVar19 = new zzgi("DOUBLE_LIST", 18, 18, 2, zzhcVar);
        t = zzgiVar19;
        zzgi zzgiVar20 = new zzgi("FLOAT_LIST", 19, 19, 2, zzhcVar2);
        u = zzgiVar20;
        zzgi zzgiVar21 = new zzgi("INT64_LIST", 20, 20, 2, zzhcVar3);
        v = zzgiVar21;
        zzgi zzgiVar22 = new zzgi("UINT64_LIST", 21, 21, 2, zzhcVar3);
        w = zzgiVar22;
        zzgi zzgiVar23 = new zzgi("INT32_LIST", 22, 22, 2, zzhcVar4);
        x = zzgiVar23;
        zzgi zzgiVar24 = new zzgi("FIXED64_LIST", 23, 23, 2, zzhcVar3);
        y = zzgiVar24;
        zzgi zzgiVar25 = new zzgi("FIXED32_LIST", 24, 24, 2, zzhcVar4);
        z = zzgiVar25;
        zzgi zzgiVar26 = new zzgi("BOOL_LIST", 25, 25, 2, zzhcVar5);
        A = zzgiVar26;
        zzgi zzgiVar27 = new zzgi("STRING_LIST", 26, 26, 2, zzhcVar6);
        B = zzgiVar27;
        zzgi zzgiVar28 = new zzgi("MESSAGE_LIST", 27, 27, 2, zzhcVar7);
        C = zzgiVar28;
        zzgi zzgiVar29 = new zzgi("BYTES_LIST", 28, 28, 2, zzhcVar8);
        D = zzgiVar29;
        zzgi zzgiVar30 = new zzgi("UINT32_LIST", 29, 29, 2, zzhcVar4);
        E = zzgiVar30;
        zzgi zzgiVar31 = new zzgi("ENUM_LIST", 30, 30, 2, zzhcVar9);
        F = zzgiVar31;
        zzgi zzgiVar32 = new zzgi("SFIXED32_LIST", 31, 31, 2, zzhcVar4);
        G = zzgiVar32;
        zzgi zzgiVar33 = new zzgi("SFIXED64_LIST", 32, 32, 2, zzhcVar3);
        H = zzgiVar33;
        zzgi zzgiVar34 = new zzgi("SINT32_LIST", 33, 33, 2, zzhcVar4);
        I = zzgiVar34;
        zzgi zzgiVar35 = new zzgi("SINT64_LIST", 34, 34, 2, zzhcVar3);
        J = zzgiVar35;
        zzgi zzgiVar36 = new zzgi("DOUBLE_LIST_PACKED", 35, 35, 3, zzhcVar);
        K = zzgiVar36;
        zzgi zzgiVar37 = new zzgi("FLOAT_LIST_PACKED", 36, 36, 3, zzhcVar2);
        L = zzgiVar37;
        zzgi zzgiVar38 = new zzgi("INT64_LIST_PACKED", 37, 37, 3, zzhcVar3);
        M = zzgiVar38;
        zzgi zzgiVar39 = new zzgi("UINT64_LIST_PACKED", 38, 38, 3, zzhcVar3);
        N = zzgiVar39;
        zzgi zzgiVar40 = new zzgi("INT32_LIST_PACKED", 39, 39, 3, zzhcVar4);
        O = zzgiVar40;
        zzgi zzgiVar41 = new zzgi("FIXED64_LIST_PACKED", 40, 40, 3, zzhcVar3);
        P = zzgiVar41;
        zzgi zzgiVar42 = new zzgi("FIXED32_LIST_PACKED", 41, 41, 3, zzhcVar4);
        Q = zzgiVar42;
        zzgi zzgiVar43 = new zzgi("BOOL_LIST_PACKED", 42, 42, 3, zzhcVar5);
        R = zzgiVar43;
        zzgi zzgiVar44 = new zzgi("UINT32_LIST_PACKED", 43, 43, 3, zzhcVar4);
        S = zzgiVar44;
        zzgi zzgiVar45 = new zzgi("ENUM_LIST_PACKED", 44, 44, 3, zzhcVar9);
        T = zzgiVar45;
        zzgi zzgiVar46 = new zzgi("SFIXED32_LIST_PACKED", 45, 45, 3, zzhcVar4);
        U = zzgiVar46;
        zzgi zzgiVar47 = new zzgi("SFIXED64_LIST_PACKED", 46, 46, 3, zzhcVar3);
        V = zzgiVar47;
        zzgi zzgiVar48 = new zzgi("SINT32_LIST_PACKED", 47, 47, 3, zzhcVar4);
        W = zzgiVar48;
        zzgi zzgiVar49 = new zzgi("SINT64_LIST_PACKED", 48, 48, 3, zzhcVar3);
        X = zzgiVar49;
        zzgi zzgiVar50 = new zzgi("GROUP_LIST", 49, 49, 2, zzhcVar7);
        Y = zzgiVar50;
        zzgi zzgiVar51 = new zzgi("MAP", 50, 50, 4, zzhc.b);
        Z = zzgiVar51;
        b0 = new zzgi[]{zzgiVar, zzgiVar2, zzgiVar3, zzgiVar4, zzgiVar5, zzgiVar6, zzgiVar7, zzgiVar8, zzgiVar9, zzgiVar10, zzgiVar11, zzgiVar12, zzgiVar13, zzgiVar14, zzgiVar15, zzgiVar16, zzgiVar17, zzgiVar18, zzgiVar19, zzgiVar20, zzgiVar21, zzgiVar22, zzgiVar23, zzgiVar24, zzgiVar25, zzgiVar26, zzgiVar27, zzgiVar28, zzgiVar29, zzgiVar30, zzgiVar31, zzgiVar32, zzgiVar33, zzgiVar34, zzgiVar35, zzgiVar36, zzgiVar37, zzgiVar38, zzgiVar39, zzgiVar40, zzgiVar41, zzgiVar42, zzgiVar43, zzgiVar44, zzgiVar45, zzgiVar46, zzgiVar47, zzgiVar48, zzgiVar49, zzgiVar50, zzgiVar51};
        zzgi[] zzgiVarArrValues = values();
        a0 = new zzgi[zzgiVarArrValues.length];
        for (zzgi zzgiVar52 : zzgiVarArrValues) {
            a0[zzgiVar52.a] = zzgiVar52;
        }
    }

    public zzgi(String str, int i2, int i3, int i4, zzhc zzhcVar) {
        this.a = i3;
        int i5 = i4 - 1;
        if (i5 == 1 || i5 == 3) {
            zzhcVar.d();
        }
        if (i4 == 1) {
            zzhc zzhcVar2 = zzhc.b;
            zzhcVar.ordinal();
        }
    }

    public static zzgi[] values() {
        return (zzgi[]) b0.clone();
    }

    public final int zza() {
        return this.a;
    }
}
