package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.lc4;
import defpackage.v44;
import defpackage.wh4;
import defpackage.zh4;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzhu<T> implements zzib<T> {
    public static final int[] l = new int[0];
    public static final Unsafe m = zzix.g();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final zzhr e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final zziq j;
    public final zzgd k;

    public zzhu(int[] iArr, Object[] objArr, int i, int i2, zzhr zzhrVar, boolean z, int[] iArr2, int i3, int i4, zzhw zzhwVar, zzhe zzheVar, zziq zziqVar, zzgd zzgdVar, zzhn zzhnVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        boolean z2 = false;
        if (zzgdVar != null && (zzhrVar instanceof zzgm)) {
            z2 = true;
        }
        this.f = z2;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = zziqVar;
        this.k = zzgdVar;
        this.e = zzhrVar;
    }

    public static zzir A(Object obj) {
        zzgp zzgpVar = (zzgp) obj;
        zzir zzirVar = zzgpVar.zzc;
        if (zzirVar != zzir.c()) {
            return zzirVar;
        }
        zzir zzirVarF = zzir.f();
        zzgpVar.zzc = zzirVarF;
        return zzirVarF;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0287  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzhu B(Class cls, zzhp zzhpVar, zzhw zzhwVar, zzhe zzheVar, zziq zziqVar, zzgd zzgdVar, zzhn zzhnVar) {
        int i;
        int iCharAt;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        String str;
        int i20;
        int i21;
        Field fieldO;
        int i22;
        char cCharAt8;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Object obj;
        Field fieldO2;
        Object obj2;
        Field fieldO3;
        int i29;
        char cCharAt9;
        int i30;
        char cCharAt10;
        int i31;
        char cCharAt11;
        int i32;
        char cCharAt12;
        Unsafe unsafe = m;
        if (unsafe == null) {
            v44.a("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
            return null;
        }
        if (!(zzhpVar instanceof zzia)) {
            throw null;
        }
        zzia zziaVar = (zzia) zzhpVar;
        String strA = zziaVar.a();
        int length = strA.length();
        int i33 = 0;
        char c = '\ud800';
        if (strA.charAt(0) >= '\ud800') {
            int i34 = 1;
            while (true) {
                i = i34 + 1;
                if (strA.charAt(i34) < '\ud800') {
                    break;
                }
                i34 = i;
            }
        } else {
            i = 1;
        }
        int i35 = i + 1;
        int iCharAt2 = strA.charAt(i);
        if (iCharAt2 >= 55296) {
            int i36 = iCharAt2 & 8191;
            int i37 = 13;
            while (true) {
                i32 = i35 + 1;
                cCharAt12 = strA.charAt(i35);
                if (cCharAt12 < '\ud800') {
                    break;
                }
                i36 |= (cCharAt12 & '\u1fff') << i37;
                i37 += 13;
                i35 = i32;
            }
            iCharAt2 = i36 | (cCharAt12 << i37);
            i35 = i32;
        }
        if (iCharAt2 == 0) {
            iCharAt = 0;
            i5 = 0;
            i6 = 0;
            i2 = 0;
            i4 = 0;
            iArr = l;
            i3 = 0;
        } else {
            int i38 = i35 + 1;
            int iCharAt3 = strA.charAt(i35);
            if (iCharAt3 >= 55296) {
                int i39 = iCharAt3 & 8191;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    cCharAt7 = strA.charAt(i38);
                    if (cCharAt7 < '\ud800') {
                        break;
                    }
                    i39 |= (cCharAt7 & '\u1fff') << i40;
                    i40 += 13;
                    i38 = i14;
                }
                iCharAt3 = i39 | (cCharAt7 << i40);
                i38 = i14;
            }
            int i41 = i38 + 1;
            int iCharAt4 = strA.charAt(i38);
            if (iCharAt4 >= 55296) {
                int i42 = iCharAt4 & 8191;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    cCharAt6 = strA.charAt(i41);
                    if (cCharAt6 < '\ud800') {
                        break;
                    }
                    i42 |= (cCharAt6 & '\u1fff') << i43;
                    i43 += 13;
                    i41 = i13;
                }
                iCharAt4 = i42 | (cCharAt6 << i43);
                i41 = i13;
            }
            int i44 = i41 + 1;
            int iCharAt5 = strA.charAt(i41);
            if (iCharAt5 >= 55296) {
                int i45 = iCharAt5 & 8191;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    cCharAt5 = strA.charAt(i44);
                    if (cCharAt5 < '\ud800') {
                        break;
                    }
                    i45 |= (cCharAt5 & '\u1fff') << i46;
                    i46 += 13;
                    i44 = i12;
                }
                iCharAt5 = i45 | (cCharAt5 << i46);
                i44 = i12;
            }
            int i47 = i44 + 1;
            int iCharAt6 = strA.charAt(i44);
            if (iCharAt6 >= 55296) {
                int i48 = iCharAt6 & 8191;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    cCharAt4 = strA.charAt(i47);
                    if (cCharAt4 < '\ud800') {
                        break;
                    }
                    i48 |= (cCharAt4 & '\u1fff') << i49;
                    i49 += 13;
                    i47 = i11;
                }
                iCharAt6 = i48 | (cCharAt4 << i49);
                i47 = i11;
            }
            int i50 = i47 + 1;
            iCharAt = strA.charAt(i47);
            if (iCharAt >= 55296) {
                int i51 = iCharAt & 8191;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    cCharAt3 = strA.charAt(i50);
                    if (cCharAt3 < '\ud800') {
                        break;
                    }
                    i51 |= (cCharAt3 & '\u1fff') << i52;
                    i52 += 13;
                    i50 = i10;
                }
                iCharAt = i51 | (cCharAt3 << i52);
                i50 = i10;
            }
            int i53 = i50 + 1;
            int iCharAt7 = strA.charAt(i50);
            if (iCharAt7 >= 55296) {
                int i54 = iCharAt7 & 8191;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    cCharAt2 = strA.charAt(i53);
                    if (cCharAt2 < '\ud800') {
                        break;
                    }
                    i54 |= (cCharAt2 & '\u1fff') << i55;
                    i55 += 13;
                    i53 = i9;
                }
                iCharAt7 = i54 | (cCharAt2 << i55);
                i53 = i9;
            }
            int i56 = i53 + 1;
            if (strA.charAt(i53) >= '\ud800') {
                while (true) {
                    i8 = i56 + 1;
                    if (strA.charAt(i56) < '\ud800') {
                        break;
                    }
                    i56 = i8;
                }
                i56 = i8;
            }
            int i57 = i56 + 1;
            int iCharAt8 = strA.charAt(i56);
            if (iCharAt8 >= 55296) {
                int i58 = iCharAt8 & 8191;
                int i59 = 13;
                while (true) {
                    i7 = i57 + 1;
                    cCharAt = strA.charAt(i57);
                    if (cCharAt < '\ud800') {
                        break;
                    }
                    i58 |= (cCharAt & '\u1fff') << i59;
                    i59 += 13;
                    i57 = i7;
                }
                iCharAt8 = i58 | (cCharAt << i59);
                i57 = i7;
            }
            i2 = iCharAt3 + iCharAt3 + iCharAt4;
            i33 = iCharAt3;
            iArr = new int[iCharAt8 + iCharAt7 + iCharAt3];
            i3 = iCharAt7;
            i35 = i57;
            i4 = iCharAt8;
            i5 = iCharAt5;
            i6 = iCharAt6;
        }
        Object[] objArrB = zziaVar.b();
        Class<?> cls2 = zziaVar.zza().getClass();
        int i60 = i4 + i3;
        int i61 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i61];
        int i62 = i4;
        int i63 = i60;
        int i64 = 0;
        int i65 = 0;
        while (i35 < length) {
            int i66 = i35 + 1;
            int iCharAt9 = strA.charAt(i35);
            if (iCharAt9 >= c) {
                int i67 = iCharAt9 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i31 = i68 + 1;
                    cCharAt11 = strA.charAt(i68);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i67 |= (cCharAt11 & '\u1fff') << i69;
                    i69 += 13;
                    i68 = i31;
                }
                iCharAt9 = i67 | (cCharAt11 << i69);
                i15 = i31;
            } else {
                i15 = i66;
            }
            int i70 = i15 + 1;
            int iCharAt10 = strA.charAt(i15);
            if (iCharAt10 >= c) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i30 = i72 + 1;
                    cCharAt10 = strA.charAt(i72);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i71 |= (cCharAt10 & '\u1fff') << i73;
                    i73 += 13;
                    i72 = i30;
                }
                iCharAt10 = i71 | (cCharAt10 << i73);
                i16 = i30;
            } else {
                i16 = i70;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr[i64] = i65;
                i64++;
            }
            int i74 = iCharAt10 & 255;
            zzia zziaVar2 = zziaVar;
            int i75 = iCharAt10 & 2048;
            if (i74 >= 51) {
                int i76 = i16 + 1;
                int iCharAt11 = strA.charAt(i16);
                char c2 = '\ud800';
                if (iCharAt11 >= 55296) {
                    int i77 = iCharAt11 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i29 = i78 + 1;
                        cCharAt9 = strA.charAt(i78);
                        if (cCharAt9 < c2) {
                            break;
                        }
                        i77 |= (cCharAt9 & '\u1fff') << i79;
                        i79 += 13;
                        i78 = i29;
                        c2 = '\ud800';
                    }
                    iCharAt11 = i77 | (cCharAt9 << i79);
                    i26 = i29;
                } else {
                    i26 = i76;
                }
                int i80 = i26;
                int i81 = i74 - 51;
                i17 = length;
                if (i81 == 9 || i81 == 17) {
                    i27 = i2 + 1;
                    int i82 = i65 / 3;
                    objArr[i82 + i82 + 1] = objArrB[i2];
                } else {
                    if (i81 != 12) {
                        i28 = i75;
                    } else if (zziaVar2.m() == 1 || i75 != 0) {
                        i27 = i2 + 1;
                        int i83 = i65 / 3;
                        objArr[i83 + i83 + 1] = objArrB[i2];
                    } else {
                        i28 = 0;
                    }
                    int i84 = iCharAt11 + iCharAt11;
                    obj = objArrB[i84];
                    int i85 = i28;
                    if (obj instanceof Field) {
                        fieldO2 = O(cls2, (String) obj);
                        objArrB[i84] = fieldO2;
                        iArr[i63] = i65;
                        i63++;
                    } else {
                        fieldO2 = (Field) obj;
                    }
                    int i86 = i33;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO2);
                    int i87 = i84 + 1;
                    obj2 = objArrB[i87];
                    i18 = i86;
                    if (obj2 instanceof Field) {
                        fieldO3 = O(cls2, (String) obj2);
                        objArrB[i87] = fieldO3;
                    } else {
                        fieldO3 = (Field) obj2;
                    }
                    str = strA;
                    i16 = i80;
                    i21 = 0;
                    i19 = i2;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i20 = i85;
                }
                i2 = i27;
                i28 = i75;
                int i842 = iCharAt11 + iCharAt11;
                obj = objArrB[i842];
                int i852 = i28;
                if (obj instanceof Field) {
                }
                int i862 = i33;
                int iObjectFieldOffset32 = (int) unsafe.objectFieldOffset(fieldO2);
                int i872 = i842 + 1;
                obj2 = objArrB[i872];
                i18 = i862;
                if (obj2 instanceof Field) {
                }
                str = strA;
                i16 = i80;
                i21 = 0;
                i19 = i2;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                iObjectFieldOffset = iObjectFieldOffset32;
                i20 = i852;
            } else {
                i17 = length;
                i18 = i33;
                int i88 = i2 + 1;
                Field fieldO4 = O(cls2, (String) objArrB[i2]);
                if (i74 == 9 || i74 == 17) {
                    i19 = i88;
                    int i89 = i65 / 3;
                    objArr[i89 + i89 + 1] = fieldO4.getType();
                } else {
                    if (i74 == 27) {
                        i23 = i88;
                        i24 = 1;
                        i25 = i2 + 2;
                    } else if (i74 == 49) {
                        i25 = i2 + 2;
                        i23 = i88;
                        i24 = 1;
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        i19 = i88;
                        if (zziaVar2.m() == 1 || i75 != 0) {
                            i25 = i2 + 2;
                            int i90 = i65 / 3;
                            objArr[i90 + i90 + 1] = objArrB[i19];
                            i19 = i25;
                        } else {
                            i75 = 0;
                        }
                    } else if (i74 == 50) {
                        int i91 = i2 + 2;
                        int i92 = i62 + 1;
                        iArr[i62] = i65;
                        int i93 = i65 / 3;
                        int i94 = i93 + i93;
                        objArr[i94] = objArrB[i88];
                        if (i75 != 0) {
                            i88 = i2 + 3;
                            objArr[i94 + 1] = objArrB[i91];
                            i62 = i92;
                            i19 = i88;
                        } else {
                            i62 = i92;
                            i75 = 0;
                            i19 = i91;
                        }
                    } else {
                        i19 = i88;
                    }
                    int i95 = i65 / 3;
                    objArr[i95 + i95 + i24] = objArrB[i23];
                    i19 = i25;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & 4096) == 0 || i74 > 17) {
                    str = strA;
                    i20 = i75;
                    i21 = 0;
                } else {
                    int i96 = i16 + 1;
                    int iCharAt12 = strA.charAt(i16);
                    if (iCharAt12 >= 55296) {
                        int i97 = iCharAt12 & 8191;
                        int i98 = 13;
                        while (true) {
                            i22 = i96 + 1;
                            cCharAt8 = strA.charAt(i96);
                            if (cCharAt8 < '\ud800') {
                                break;
                            }
                            i97 |= (cCharAt8 & '\u1fff') << i98;
                            i98 += 13;
                            i96 = i22;
                        }
                        iCharAt12 = i97 | (cCharAt8 << i98);
                        i96 = i22;
                    }
                    int i99 = i18 + i18 + (iCharAt12 / 32);
                    Object obj3 = objArrB[i99];
                    str = strA;
                    if (obj3 instanceof Field) {
                        fieldO = (Field) obj3;
                    } else {
                        fieldO = O(cls2, (String) obj3);
                        objArrB[i99] = fieldO;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO);
                    i21 = iCharAt12 % 32;
                    i20 = i75;
                    iObjectFieldOffset = iObjectFieldOffset;
                    i16 = i96;
                }
            }
            int i100 = i65 + 1;
            iArr2[i65] = iCharAt9;
            int i101 = i65 + 2;
            iArr2[i100] = ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | (i20 != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | iObjectFieldOffset;
            i65 += 3;
            iArr2[i101] = (i21 << 20) | iObjectFieldOffset2;
            i35 = i16;
            zziaVar = zziaVar2;
            i2 = i19;
            strA = str;
            length = i17;
            i33 = i18;
            c = '\ud800';
        }
        return new zzhu(iArr2, objArr, i5, i6, zziaVar.zza(), false, iArr, i4, i60, zzhwVar, zzheVar, zziqVar, zzgdVar, zzhnVar);
    }

    public static int C(Object obj, long j) {
        return ((Integer) zzix.f(obj, j)).intValue();
    }

    public static int F(int i) {
        return (i >>> 20) & 255;
    }

    public static long H(Object obj, long j) {
        return ((Long) zzix.f(obj, j)).longValue();
    }

    public static Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            lc4.a(str, cls.getName(), Arrays.toString(declaredFields), e);
            return null;
        }
    }

    public static void P(Object obj) {
        if (t(obj)) {
            return;
        }
        kn.a("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    public static boolean s(Object obj, int i, zzib zzibVar) {
        return zzibVar.f(zzix.f(obj, i & 1048575));
    }

    public static boolean t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgp) {
            return ((zzgp) obj).j();
        }
        return true;
    }

    public static final int x(byte[] bArr, int i, int i2, zzjg zzjgVar, Class cls, zzfd zzfdVar) {
        zzjg zzjgVar2 = zzjg.c;
        switch (zzjgVar.ordinal()) {
            case 0:
                int i3 = i + 8;
                zzfdVar.c = Double.valueOf(Double.longBitsToDouble(zzfe.p(bArr, i)));
                return i3;
            case 1:
                int i4 = i + 4;
                zzfdVar.c = Float.valueOf(Float.intBitsToFloat(zzfe.b(bArr, i)));
                return i4;
            case 2:
            case 3:
                int iL = zzfe.l(bArr, i, zzfdVar);
                zzfdVar.c = Long.valueOf(zzfdVar.b);
                return iL;
            case 4:
            case 12:
            case 13:
                int i5 = zzfe.i(bArr, i, zzfdVar);
                zzfdVar.c = Integer.valueOf(zzfdVar.a);
                return i5;
            case 5:
            case 15:
                int i6 = i + 8;
                zzfdVar.c = Long.valueOf(zzfe.p(bArr, i));
                return i6;
            case 6:
            case 14:
                int i7 = i + 4;
                zzfdVar.c = Integer.valueOf(zzfe.b(bArr, i));
                return i7;
            case 7:
                int iL2 = zzfe.l(bArr, i, zzfdVar);
                zzfdVar.c = Boolean.valueOf(zzfdVar.b != 0);
                return iL2;
            case 8:
                return zzfe.g(bArr, i, zzfdVar);
            case 9:
            default:
                v44.a("unsupported field type.");
                return 0;
            case 10:
                return zzfe.d(zzhy.a().b(cls), bArr, i, i2, zzfdVar);
            case 11:
                return zzfe.a(bArr, i, zzfdVar);
            case 16:
                int i8 = zzfe.i(bArr, i, zzfdVar);
                zzfdVar.c = Integer.valueOf(zzft.a(zzfdVar.a));
                return i8;
            case 17:
                int iL3 = zzfe.l(bArr, i, zzfdVar);
                zzfdVar.c = Long.valueOf(zzft.b(zzfdVar.b));
                return iL3;
        }
    }

    public static final void y(int i, Object obj, zzji zzjiVar) {
        if (obj instanceof String) {
            zzjiVar.s(i, (String) obj);
        } else {
            zzjiVar.v(i, (zzfp) obj);
        }
    }

    public final int D(int i) {
        return this.a[i + 2];
    }

    public final int E(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int G(int i) {
        return this.a[i + 1];
    }

    public final zzgs I(int i) {
        int i2 = i / 3;
        return (zzgs) this.b[i2 + i2 + 1];
    }

    public final zzib J(int i) {
        Object[] objArr = this.b;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzib zzibVar = (zzib) objArr[i3];
        if (zzibVar != null) {
            return zzibVar;
        }
        zzib zzibVarB = zzhy.a().b((Class) objArr[i3 + 1]);
        objArr[i3] = zzibVarB;
        return zzibVarB;
    }

    public final Object K(Object obj, int i, Object obj2, zziq zziqVar, Object obj3) {
        zzgs zzgsVarI;
        int i2 = this.a[i];
        Object objF = zzix.f(obj, G(i) & 1048575);
        if (objF == null || (zzgsVarI = I(i)) == null) {
            return obj2;
        }
        zzhk zzhkVarC = ((zzhl) L(i)).c();
        Iterator it = ((zzhm) objF).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzgsVarI.d(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = zzis.a(obj3);
                }
                int iB = zzhl.b(zzhkVarC, entry.getKey(), entry.getValue());
                zzfp zzfpVar = zzfp.b;
                byte[] bArr = new byte[iB];
                zzfu zzfuVar = new zzfu(bArr, 0, iB);
                try {
                    zzhl.e(zzfuVar, zzhkVarC, entry.getKey(), entry.getValue());
                    ((zzir) obj2).j((i2 << 3) | 2, zzfl.a(zzfuVar, bArr));
                    it.remove();
                } catch (IOException e) {
                    cx0.a(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    public final Object L(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    public final Object M(Object obj, int i) {
        zzib zzibVarJ = J(i);
        int iG = G(i) & 1048575;
        if (!q(obj, i)) {
            return zzibVarJ.g();
        }
        Object object = m.getObject(obj, iG);
        if (t(object)) {
            return object;
        }
        Object objG = zzibVarJ.g();
        if (object != null) {
            zzibVarJ.c(objG, object);
        }
        return objG;
    }

    public final Object N(Object obj, int i, int i2) {
        zzib zzibVarJ = J(i2);
        if (!v(obj, i, i2)) {
            return zzibVarJ.g();
        }
        Object object = m.getObject(obj, G(i2) & 1048575);
        if (t(object)) {
            return object;
        }
        Object objG = zzibVarJ.g();
        if (object != null) {
            zzibVarJ.c(objG, object);
        }
        return objG;
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final int a(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int iHashCode = 0;
        for (int i3 = 0; i3 < this.a.length; i3 += 3) {
            int iG = G(i3);
            int iF = F(iG);
            if (iF <= 50 || iF >= 69) {
                long j = iG & 1048575;
                int iHashCode2 = 37;
                switch (iF) {
                    case 0:
                        i = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzix.a(obj, j));
                        byte[] bArr = zzgv.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 1:
                        i = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzix.b(obj, j));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.d(obj, j);
                        byte[] bArr2 = zzgv.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.d(obj, j);
                        byte[] bArr3 = zzgv.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 4:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.c(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.d(obj, j);
                        byte[] bArr4 = zzgv.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 6:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.c(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzgv.a(zzix.t(obj, j));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 8:
                        i = iHashCode * 53;
                        iFloatToIntBits = ((String) zzix.f(obj, j)).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 9:
                        i2 = iHashCode * 53;
                        Object objF = zzix.f(obj, j);
                        if (objF != null) {
                            iHashCode2 = objF.hashCode();
                        }
                        iHashCode = i2 + iHashCode2;
                        break;
                    case 10:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.f(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 11:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.c(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 12:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.c(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 13:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.c(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.d(obj, j);
                        byte[] bArr5 = zzgv.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 15:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.c(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.d(obj, j);
                        byte[] bArr6 = zzgv.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 17:
                        i2 = iHashCode * 53;
                        Object objF2 = zzix.f(obj, j);
                        if (objF2 != null) {
                            iHashCode2 = objF2.hashCode();
                        }
                        iHashCode = i2 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.f(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 50:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.f(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                }
            }
        }
        int i4 = this.i;
        while (true) {
            int[] iArr = this.g;
            if (i4 >= iArr.length) {
                int iHashCode3 = (iHashCode * 53) + ((zzgp) obj).zzc.hashCode();
                return this.f ? (iHashCode3 * 53) + ((zzgm) obj).zzb.a.hashCode() : iHashCode3;
            }
            if (!v(obj, 0, iArr[i4])) {
                iHashCode = (iHashCode * 53) + zzix.f(obj, G(r3) & 1048575).hashCode();
            }
            i4++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01f1  */
    @Override // com.google.android.gms.internal.play_billing.zzib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(Object obj) throws zzjb {
        int i;
        int iY;
        int iY2;
        int iZ;
        int iY3;
        int iY4;
        int iY5;
        int iB;
        int iY6;
        int iY7;
        int iB2;
        int iY8;
        int iF;
        int size;
        int iQ;
        int iY9;
        int iY10;
        int iB3;
        int iY11;
        int iB4;
        int iY12;
        int iY13;
        int iY14;
        int iZ2;
        int iK;
        int iY15;
        int iY16;
        int iF2;
        int iY17;
        int iY18;
        zzhu<T> zzhuVar = this;
        Object obj2 = obj;
        Unsafe unsafe = m;
        int i2 = 0;
        int i3 = 0;
        int iY19 = 0;
        int i4 = 1048575;
        while (true) {
            int[] iArr = zzhuVar.a;
            if (i2 >= iArr.length) {
                int iA = iY19 + ((zzgp) obj).zzc.a();
                if (!zzhuVar.f) {
                    return iA;
                }
                zzii zziiVar = ((zzgm) obj).zzb.a;
                int iD = zziiVar.d();
                int iC = 0;
                for (int i5 = 0; i5 < iD; i5++) {
                    Map.Entry entryH = zziiVar.h(i5);
                    iC += zzgh.c(((zzie) entryH).d(), entryH.getValue());
                }
                for (Map.Entry entry : zziiVar.e()) {
                    iC += zzgh.c((zzgg) entry.getKey(), entry.getValue());
                }
                return iA + iC;
            }
            int iG = zzhuVar.G(i2);
            int iF3 = F(iG);
            int i6 = iArr[i2];
            int i7 = iArr[i2 + 2];
            int i8 = i7 & 1048575;
            if (iF3 <= 17) {
                if (i8 != i4) {
                    i3 = i8 == 1048575 ? 0 : unsafe.getInt(obj2, i8);
                    i4 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            int i9 = iG & 1048575;
            if (iF3 >= zzgi.K.zza()) {
                zzgi.X.zza();
            }
            long j = i9;
            switch (iF3) {
                case 0:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        iY19 += zzfx.y(i6 << 3) + 8;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        iY = zzfx.y(i6 << 3);
                        iY4 = iY + 4;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 2:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        long j2 = unsafe.getLong(obj2, j);
                        iY2 = zzfx.y(i6 << 3);
                        iZ = zzfx.z(j2);
                        iY4 = iY2 + iZ;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 3:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        long j3 = unsafe.getLong(obj2, j);
                        iY2 = zzfx.y(i6 << 3);
                        iZ = zzfx.z(j3);
                        iY4 = iY2 + iZ;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 4:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        long j4 = unsafe.getInt(obj2, j);
                        iY2 = zzfx.y(i6 << 3);
                        iZ = zzfx.z(j4);
                        iY4 = iY2 + iZ;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 5:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        iY3 = zzfx.y(i6 << 3);
                        iY4 = iY3 + 8;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 6:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        iY = zzfx.y(i6 << 3);
                        iY4 = iY + 4;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 7:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        iY4 = zzfx.y(i6 << 3) + 1;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 8:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        int i10 = i6 << 3;
                        Object object = unsafe.getObject(obj2, j);
                        if (object instanceof zzfp) {
                            iY5 = zzfx.y(i10);
                            iB = ((zzfp) object).f();
                            iY6 = zzfx.y(iB);
                        } else {
                            iY5 = zzfx.y(i10);
                            int i11 = zzjc.a;
                            iB = zziz.b((String) object);
                            iY6 = zzfx.y(iB);
                        }
                        iY4 = iY5 + iY6 + iB;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 9:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        int i12 = i6 << 3;
                        Object object2 = unsafe.getObject(obj2, j);
                        zzib zzibVarJ = zzhuVar.J(i2);
                        zziq zziqVar = zzic.a;
                        iY7 = zzfx.y(i12);
                        iB2 = ((zzfa) object2).b(zzibVarJ);
                        iY8 = zzfx.y(iB2);
                        iF = iY7 + iY8 + iB2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        zzfp zzfpVar = (zzfp) unsafe.getObject(obj2, j);
                        iY5 = zzfx.y(i6 << 3);
                        iB = zzfpVar.f();
                        iY6 = zzfx.y(iB);
                        iY4 = iY5 + iY6 + iB;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 11:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        int i13 = unsafe.getInt(obj2, j);
                        iY2 = zzfx.y(i6 << 3);
                        iZ = zzfx.y(i13);
                        iY4 = iY2 + iZ;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 12:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        long j5 = unsafe.getInt(obj2, j);
                        iY2 = zzfx.y(i6 << 3);
                        iZ = zzfx.z(j5);
                        iY4 = iY2 + iZ;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 13:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        iY = zzfx.y(i6 << 3);
                        iY4 = iY + 4;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 14:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        iY3 = zzfx.y(i6 << 3);
                        iY4 = iY3 + 8;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 15:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        int i14 = unsafe.getInt(obj2, j);
                        iY2 = zzfx.y(i6 << 3);
                        iZ = zzfx.y((i14 >> 31) ^ (i14 + i14));
                        iY4 = iY2 + iZ;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 16:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        long j6 = unsafe.getLong(obj2, j);
                        iY2 = zzfx.y(i6 << 3);
                        iZ = zzfx.z((j6 >> 63) ^ (j6 + j6));
                        iY4 = iY2 + iZ;
                        iY19 += iY4;
                    }
                    zzhuVar = this;
                    break;
                case 17:
                    if (zzhuVar.r(obj2, i2, i4, i3, i)) {
                        iF = zzic.f(i6, (zzhr) unsafe.getObject(obj2, j), zzhuVar.J(i2));
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    iF = zzic.j(i6, (List) unsafe.getObject(obj2, j), false);
                    iY19 += iF;
                    break;
                case 19:
                    iF = zzic.h(i6, (List) unsafe.getObject(obj2, j), false);
                    iY19 += iF;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar2 = zzic.a;
                    iY10 = list.size() == 0 ? 0 : zzic.m(list) + (list.size() * zzfx.y(i6 << 3));
                    iY19 += iY10;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar3 = zzic.a;
                    size = list2.size();
                    if (size != 0) {
                        iQ = zzic.q(list2);
                        iY9 = zzfx.y(i6 << 3);
                        iZ2 = size * iY9;
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    }
                    iY19 += iF;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar4 = zzic.a;
                    size = list3.size();
                    if (size != 0) {
                        iQ = zzic.l(list3);
                        iY9 = zzfx.y(i6 << 3);
                        iZ2 = size * iY9;
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    }
                    iY19 += iF;
                case 23:
                    iF = zzic.j(i6, (List) unsafe.getObject(obj2, j), false);
                    iY19 += iF;
                    break;
                case 24:
                    iF = zzic.h(i6, (List) unsafe.getObject(obj2, j), false);
                    iY19 += iF;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar5 = zzic.a;
                    int size2 = list4.size();
                    iF = size2 == 0 ? 0 : size2 * (zzfx.y(i6 << 3) + 1);
                    iY19 += iF;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar6 = zzic.a;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        iY10 = zzfx.y(i6 << 3) * size3;
                        if (list5 instanceof zzhd) {
                            zzhd zzhdVar = (zzhd) list5;
                            for (int i15 = 0; i15 < size3; i15++) {
                                Object objZza = zzhdVar.zza();
                                if (objZza instanceof zzfp) {
                                    iB4 = ((zzfp) objZza).f();
                                    iY12 = zzfx.y(iB4);
                                } else {
                                    int i16 = zzjc.a;
                                    iB4 = zziz.b((String) objZza);
                                    iY12 = zzfx.y(iB4);
                                }
                                iY10 += iY12 + iB4;
                            }
                        } else {
                            for (int i17 = 0; i17 < size3; i17++) {
                                Object obj3 = list5.get(i17);
                                if (obj3 instanceof zzfp) {
                                    iB3 = ((zzfp) obj3).f();
                                    iY11 = zzfx.y(iB3);
                                } else {
                                    int i18 = zzjc.a;
                                    iB3 = zziz.b((String) obj3);
                                    iY11 = zzfx.y(iB3);
                                }
                                iY10 += iY11 + iB3;
                            }
                        }
                    }
                    iY19 += iY10;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj2, j);
                    zzib zzibVarJ2 = zzhuVar.J(i2);
                    zziq zziqVar7 = zzic.a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iY13 = 0;
                    } else {
                        iY13 = zzfx.y(i6 << 3) * size4;
                        for (int i19 = 0; i19 < size4; i19++) {
                            int iB5 = ((zzfa) list6.get(i19)).b(zzibVarJ2);
                            iY13 += zzfx.y(iB5) + iB5;
                        }
                    }
                    iY19 += iY13;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar8 = zzic.a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iY14 = 0;
                    } else {
                        iY14 = size5 * zzfx.y(i6 << 3);
                        for (int i20 = 0; i20 < list7.size(); i20++) {
                            int iF4 = ((zzfp) list7.get(i20)).f();
                            iY14 += zzfx.y(iF4) + iF4;
                        }
                    }
                    iY19 += iY14;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar9 = zzic.a;
                    size = list8.size();
                    if (size != 0) {
                        iQ = zzic.p(list8);
                        iY9 = zzfx.y(i6 << 3);
                        iZ2 = size * iY9;
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    }
                    iY19 += iF;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar10 = zzic.a;
                    size = list9.size();
                    if (size != 0) {
                        iQ = zzic.g(list9);
                        iY9 = zzfx.y(i6 << 3);
                        iZ2 = size * iY9;
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    }
                    iY19 += iF;
                case 31:
                    iF = zzic.h(i6, (List) unsafe.getObject(obj2, j), false);
                    iY19 += iF;
                    break;
                case 32:
                    iF = zzic.j(i6, (List) unsafe.getObject(obj2, j), false);
                    iY19 += iF;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar11 = zzic.a;
                    size = list10.size();
                    if (size != 0) {
                        iQ = zzic.n(list10);
                        iY9 = zzfx.y(i6 << 3);
                        iZ2 = size * iY9;
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    }
                    iY19 += iF;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar12 = zzic.a;
                    size = list11.size();
                    if (size != 0) {
                        iQ = zzic.o(list11);
                        iY9 = zzfx.y(i6 << 3);
                        iZ2 = size * iY9;
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    }
                    iY19 += iF;
                case 35:
                    iK = zzic.k((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    iK = zzic.i((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    iK = zzic.m((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    iK = zzic.q((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    iK = zzic.l((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    iK = zzic.k((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    iK = zzic.i((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list12 = (List) unsafe.getObject(obj2, j);
                    zziq zziqVar13 = zzic.a;
                    iK = list12.size();
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    iK = zzic.p((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    iK = zzic.g((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    iK = zzic.i((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    iK = zzic.k((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    iK = zzic.n((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    iK = zzic.o((List) unsafe.getObject(obj2, j));
                    if (iK > 0) {
                        iY15 = zzfx.y(i6 << 3);
                        iY16 = zzfx.y(iK);
                        iY14 = iY15 + iY16 + iK;
                        iY19 += iY14;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list13 = (List) unsafe.getObject(obj2, j);
                    zzib zzibVarJ3 = zzhuVar.J(i2);
                    zziq zziqVar14 = zzic.a;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iF2 = 0;
                    } else {
                        iF2 = 0;
                        for (int i21 = 0; i21 < size6; i21++) {
                            iF2 += zzic.f(i6, (zzhr) list13.get(i21), zzibVarJ3);
                        }
                    }
                    iY19 += iF2;
                    break;
                case 50:
                    zzhm zzhmVar = (zzhm) unsafe.getObject(obj2, j);
                    zzhl zzhlVar = (zzhl) zzhuVar.L(i2);
                    if (!zzhmVar.isEmpty()) {
                        iY10 = 0;
                        for (Map.Entry entry2 : zzhmVar.entrySet()) {
                            iY10 += zzhlVar.a(i6, entry2.getKey(), entry2.getValue());
                        }
                    }
                    iY19 += iY10;
                    break;
                case 51:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        iY17 = zzfx.y(i6 << 3);
                        iF = iY17 + 8;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        iY18 = zzfx.y(i6 << 3);
                        iF = iY18 + 4;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        long jH = H(obj2, j);
                        iQ = zzfx.y(i6 << 3);
                        iZ2 = zzfx.z(jH);
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        long jH2 = H(obj2, j);
                        iQ = zzfx.y(i6 << 3);
                        iZ2 = zzfx.z(jH2);
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        long jC = C(obj2, j);
                        iQ = zzfx.y(i6 << 3);
                        iZ2 = zzfx.z(jC);
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        iY17 = zzfx.y(i6 << 3);
                        iF = iY17 + 8;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        iY18 = zzfx.y(i6 << 3);
                        iF = iY18 + 4;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        iF = zzfx.y(i6 << 3) + 1;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        int i22 = i6 << 3;
                        Object object3 = unsafe.getObject(obj2, j);
                        if (object3 instanceof zzfp) {
                            iY7 = zzfx.y(i22);
                            iB2 = ((zzfp) object3).f();
                            iY8 = zzfx.y(iB2);
                        } else {
                            iY7 = zzfx.y(i22);
                            int i23 = zzjc.a;
                            iB2 = zziz.b((String) object3);
                            iY8 = zzfx.y(iB2);
                        }
                        iF = iY7 + iY8 + iB2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        int i24 = i6 << 3;
                        Object object4 = unsafe.getObject(obj2, j);
                        zzib zzibVarJ4 = zzhuVar.J(i2);
                        zziq zziqVar15 = zzic.a;
                        iY7 = zzfx.y(i24);
                        iB2 = ((zzfa) object4).b(zzibVarJ4);
                        iY8 = zzfx.y(iB2);
                        iF = iY7 + iY8 + iB2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        zzfp zzfpVar2 = (zzfp) unsafe.getObject(obj2, j);
                        iY7 = zzfx.y(i6 << 3);
                        iB2 = zzfpVar2.f();
                        iY8 = zzfx.y(iB2);
                        iF = iY7 + iY8 + iB2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        int iC2 = C(obj2, j);
                        iQ = zzfx.y(i6 << 3);
                        iZ2 = zzfx.y(iC2);
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        long jC2 = C(obj2, j);
                        iQ = zzfx.y(i6 << 3);
                        iZ2 = zzfx.z(jC2);
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        iY18 = zzfx.y(i6 << 3);
                        iF = iY18 + 4;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        iY17 = zzfx.y(i6 << 3);
                        iF = iY17 + 8;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        int iC3 = C(obj2, j);
                        iQ = zzfx.y(i6 << 3);
                        iZ2 = zzfx.y((iC3 >> 31) ^ (iC3 + iC3));
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        long jH3 = H(obj2, j);
                        iQ = zzfx.y(i6 << 3);
                        iZ2 = zzfx.z((jH3 >> 63) ^ (jH3 + jH3));
                        iF = iQ + iZ2;
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzhuVar.v(obj2, i6, i2)) {
                        iF = zzic.f(i6, (zzhr) unsafe.getObject(obj2, j), zzhuVar.J(i2));
                        iY19 += iF;
                        break;
                    } else {
                        break;
                    }
            }
            i2 += 3;
            obj2 = obj;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void c(Object obj, Object obj2) {
        P(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                zzic.u(this.j, obj, obj2);
                if (this.f) {
                    zzic.t(this.k, obj, obj2);
                    return;
                }
                return;
            }
            int iG = G(i);
            int i2 = 1048575 & iG;
            int iF = F(iG);
            int i3 = iArr[i];
            long j = i2;
            switch (iF) {
                case 0:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.l(obj, j, zzix.a(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 1:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.m(obj, j, zzix.b(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 2:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.o(obj, j, zzix.d(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 3:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.o(obj, j, zzix.d(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 4:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.n(obj, j, zzix.c(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 5:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.o(obj, j, zzix.d(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 6:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.n(obj, j, zzix.c(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 7:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.k(obj, j, zzix.t(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 8:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.p(obj, j, zzix.f(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 9:
                    j(obj, obj2, i);
                    break;
                case 10:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.p(obj, j, zzix.f(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 11:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.n(obj, j, zzix.c(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 12:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.n(obj, j, zzix.c(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 13:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.n(obj, j, zzix.c(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 14:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.o(obj, j, zzix.d(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 15:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.n(obj, j, zzix.c(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 16:
                    if (!q(obj2, i)) {
                        break;
                    } else {
                        zzix.o(obj, j, zzix.d(obj2, j));
                        l(obj, i);
                        break;
                    }
                case 17:
                    j(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzgu zzguVarJ = (zzgu) zzix.f(obj, j);
                    zzgu zzguVar = (zzgu) zzix.f(obj2, j);
                    int size = zzguVarJ.size();
                    int size2 = zzguVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzguVarJ.m()) {
                            zzguVarJ = zzguVarJ.j(size2 + size);
                        }
                        zzguVarJ.addAll(zzguVar);
                    }
                    if (size > 0) {
                        zzguVar = zzguVarJ;
                    }
                    zzix.p(obj, j, zzguVar);
                    break;
                case 50:
                    zziq zziqVar = zzic.a;
                    zzix.p(obj, j, zzhn.a(zzix.f(obj, j), zzix.f(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (!v(obj2, i3, i)) {
                        break;
                    } else {
                        zzix.p(obj, j, zzix.f(obj2, j));
                        m(obj, i3, i);
                        break;
                    }
                case 60:
                    k(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!v(obj2, i3, i)) {
                        break;
                    } else {
                        zzix.p(obj, j, zzix.f(obj2, j));
                        m(obj, i3, i);
                        break;
                    }
                case 68:
                    k(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // com.google.android.gms.internal.play_billing.zzib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Object obj) {
        if (t(obj)) {
            if (obj instanceof zzgp) {
                zzgp zzgpVar = (zzgp) obj;
                zzgpVar.h(Integer.MAX_VALUE);
                zzgpVar.zza = 0;
                zzgpVar.f();
            }
            int[] iArr = this.a;
            for (int i = 0; i < iArr.length; i += 3) {
                int iG = G(i);
                int i2 = 1048575 & iG;
                int iF = F(iG);
                long j = i2;
                if (iF != 9) {
                    if (iF != 60 && iF != 68) {
                        switch (iF) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzgu) zzix.f(obj, j)).l();
                                break;
                            case 50:
                                Unsafe unsafe = m;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzhm) object).g();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (v(obj, iArr[i], i)) {
                        J(i).d(m.getObject(obj, j));
                    }
                } else if (q(obj, i)) {
                    J(i).d(m.getObject(obj, j));
                }
            }
            ((zzgp) obj).zzc.h();
            if (this.f) {
                ((zzgm) obj).zzb.g();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.play_billing.zzib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Object obj, zzji zzjiVar) {
        Map.Entry entry;
        int i;
        int i2;
        zzhu<T> zzhuVar = this;
        if (zzhuVar.f) {
            zzgh zzghVar = ((zzgm) obj).zzb;
            entry = !zzghVar.a.isEmpty() ? (Map.Entry) zzghVar.f().next() : null;
        }
        int[] iArr = zzhuVar.a;
        Unsafe unsafe = m;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < iArr.length) {
            int iG = zzhuVar.G(i5);
            int iF = F(iG);
            int i7 = iArr[i5];
            if (iF <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i = iG;
                i2 = 1 << (i8 >>> 20);
            } else {
                i = iG;
                i2 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = i & i3;
            switch (iF) {
                case 0:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.d(i7, zzix.a(obj, j));
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 1:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.y(i7, zzix.b(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 2:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.l(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 3:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.u(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 4:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.t(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 5:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.H(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 6:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.j(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 7:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.b(i7, zzix.t(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 8:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        y(i7, unsafe.getObject(obj, j), zzjiVar);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 9:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.J(i7, unsafe.getObject(obj, j), zzhuVar.J(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 10:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.v(i7, (zzfp) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 11:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.E(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 12:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.q(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 13:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.m(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 14:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.k(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 15:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.L(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 16:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.C(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 17:
                    if (zzhuVar.r(obj, i5, i4, i6, i2)) {
                        zzjiVar.h(i7, unsafe.getObject(obj, j), zzhuVar.J(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 18:
                    zzic.w(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 19:
                    zzic.A(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 20:
                    zzic.C(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 21:
                    zzic.d(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 22:
                    zzic.B(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 23:
                    zzic.z(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 24:
                    zzic.y(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 25:
                    zzic.v(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 26:
                    int i10 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    zziq zziqVar = zzic.a;
                    if (list != null && !list.isEmpty()) {
                        zzjiVar.D(i10, list);
                        break;
                    }
                    break;
                case 27:
                    int i11 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzib zzibVarJ = zzhuVar.J(i5);
                    zziq zziqVar2 = zzic.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i12 = 0; i12 < list2.size(); i12++) {
                            ((zzfy) zzjiVar).J(i11, list2.get(i12), zzibVarJ);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i13 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    zziq zziqVar3 = zzic.a;
                    if (list3 != null && !list3.isEmpty()) {
                        zzjiVar.a(i13, list3);
                        break;
                    }
                    break;
                case 29:
                    zzic.c(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 30:
                    zzic.x(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 31:
                    zzic.D(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 32:
                    zzic.E(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 33:
                    zzic.a(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 34:
                    zzic.b(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzhuVar = this;
                case 35:
                    zzic.w(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 36:
                    zzic.A(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 37:
                    zzic.C(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 38:
                    zzic.d(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 39:
                    zzic.B(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 40:
                    zzic.z(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 41:
                    zzic.y(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 42:
                    zzic.v(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 43:
                    zzic.c(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 44:
                    zzic.x(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 45:
                    zzic.D(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 46:
                    zzic.E(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 47:
                    zzic.a(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 48:
                    zzic.b(iArr[i5], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 49:
                    int i14 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzib zzibVarJ2 = zzhuVar.J(i5);
                    zziq zziqVar4 = zzic.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i15 = 0; i15 < list4.size(); i15++) {
                            ((zzfy) zzjiVar).h(i14, list4.get(i15), zzibVarJ2);
                        }
                        break;
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zzjiVar.G(i7, ((zzhl) zzhuVar.L(i5)).c(), (zzhm) object);
                        break;
                    }
                    break;
                case 51:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.d(i7, ((Double) zzix.f(obj, j)).doubleValue());
                        break;
                    }
                    break;
                case 52:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.y(i7, ((Float) zzix.f(obj, j)).floatValue());
                        break;
                    }
                    break;
                case 53:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.l(i7, H(obj, j));
                        break;
                    }
                    break;
                case 54:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.u(i7, H(obj, j));
                        break;
                    }
                    break;
                case 55:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.t(i7, C(obj, j));
                        break;
                    }
                    break;
                case 56:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.H(i7, H(obj, j));
                        break;
                    }
                    break;
                case 57:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.j(i7, C(obj, j));
                        break;
                    }
                    break;
                case 58:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.b(i7, ((Boolean) zzix.f(obj, j)).booleanValue());
                        break;
                    }
                    break;
                case 59:
                    if (zzhuVar.v(obj, i7, i5)) {
                        y(i7, unsafe.getObject(obj, j), zzjiVar);
                        break;
                    }
                    break;
                case 60:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.J(i7, unsafe.getObject(obj, j), zzhuVar.J(i5));
                        break;
                    }
                    break;
                case 61:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.v(i7, (zzfp) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 62:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.E(i7, C(obj, j));
                        break;
                    }
                    break;
                case 63:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.q(i7, C(obj, j));
                        break;
                    }
                    break;
                case 64:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.m(i7, C(obj, j));
                        break;
                    }
                    break;
                case 65:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.k(i7, H(obj, j));
                        break;
                    }
                    break;
                case 66:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.L(i7, C(obj, j));
                        break;
                    }
                    break;
                case 67:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.C(i7, H(obj, j));
                        break;
                    }
                    break;
                case 68:
                    if (zzhuVar.v(obj, i7, i5)) {
                        zzjiVar.h(i7, unsafe.getObject(obj, j), zzhuVar.J(i5));
                        break;
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
            zzhuVar = this;
        }
        if (entry != null) {
            throw null;
        }
        ((zzgp) obj).zzc.l(zzjiVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00be  */
    @Override // com.google.android.gms.internal.play_billing.zzib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.h) {
            int i6 = this.g[i3];
            int iG = this.G(i6);
            int[] iArr = this.a;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i5) {
                if (i8 != 1048575) {
                    i4 = m.getInt(obj, i8);
                }
                i2 = i4;
                i = i8;
            } else {
                i = i5;
                i2 = i4;
            }
            zzhu<T> zzhuVar = this;
            Object obj2 = obj;
            if ((268435456 & iG) != 0 && !zzhuVar.r(obj2, i6, i, i2, i9)) {
                return false;
            }
            int iF = F(iG);
            if (iF == 9 || iF == 17) {
                if (zzhuVar.r(obj2, i6, i, i2, i9) && !s(obj2, iG, zzhuVar.J(i6))) {
                    return false;
                }
            } else if (iF == 27) {
                List list = (List) zzix.f(obj2, iG & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzib zzibVarJ = zzhuVar.J(i6);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!zzibVarJ.f(list.get(i10))) {
                            return false;
                        }
                    }
                }
            } else if (iF == 60 || iF == 68) {
                if (zzhuVar.v(obj2, iArr[i6], i6) && !s(obj2, iG, zzhuVar.J(i6))) {
                    return false;
                }
            } else if (iF != 49) {
                if (iF != 50) {
                    continue;
                } else {
                    zzhm zzhmVar = (zzhm) zzix.f(obj2, iG & 1048575);
                    if (!zzhmVar.isEmpty() && ((zzhl) zzhuVar.L(i6)).c().c.d() == zzjh.MESSAGE) {
                        zzib zzibVarB = null;
                        for (Object obj3 : zzhmVar.values()) {
                            if (zzibVarB == null) {
                                zzibVarB = zzhy.a().b(obj3.getClass());
                            }
                            if (!zzibVarB.f(obj3)) {
                                return false;
                            }
                        }
                    }
                }
            }
            i3++;
            this = zzhuVar;
            obj = obj2;
            i5 = i;
            i4 = i2;
        }
        return !this.f || ((zzgm) obj).zzb.j();
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final Object g() {
        return ((zzgp) this.e).x();
    }

    /* JADX WARN: Code restructure failed: missing block: B:178:0x01bf, code lost:
    
        continue;
     */
    @Override // com.google.android.gms.internal.play_billing.zzib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(Object obj, Object obj2) {
        boolean zE;
        for (int i = 0; i < this.a.length; i += 3) {
            int iG = G(i);
            int iF = F(iG);
            if (iF <= 50 || iF >= 69) {
                long j = iG & 1048575;
                switch (iF) {
                    case 0:
                        if (!p(obj, obj2, i) || Double.doubleToLongBits(zzix.a(obj, j)) != Double.doubleToLongBits(zzix.a(obj2, j))) {
                            return false;
                        }
                        continue;
                    case 1:
                        if (!p(obj, obj2, i) || Float.floatToIntBits(zzix.b(obj, j)) != Float.floatToIntBits(zzix.b(obj2, j))) {
                            return false;
                        }
                        continue;
                    case 2:
                        if (!p(obj, obj2, i) || zzix.d(obj, j) != zzix.d(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 3:
                        if (!p(obj, obj2, i) || zzix.d(obj, j) != zzix.d(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 4:
                        if (!p(obj, obj2, i) || zzix.c(obj, j) != zzix.c(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 5:
                        if (!p(obj, obj2, i) || zzix.d(obj, j) != zzix.d(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 6:
                        if (!p(obj, obj2, i) || zzix.c(obj, j) != zzix.c(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 7:
                        if (!p(obj, obj2, i) || zzix.t(obj, j) != zzix.t(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 8:
                        if (!p(obj, obj2, i) || !zzic.e(zzix.f(obj, j), zzix.f(obj2, j))) {
                            return false;
                        }
                        continue;
                    case 9:
                        if (!p(obj, obj2, i) || !zzic.e(zzix.f(obj, j), zzix.f(obj2, j))) {
                            return false;
                        }
                        continue;
                    case 10:
                        if (!p(obj, obj2, i) || !zzic.e(zzix.f(obj, j), zzix.f(obj2, j))) {
                            return false;
                        }
                        continue;
                    case 11:
                        if (!p(obj, obj2, i) || zzix.c(obj, j) != zzix.c(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 12:
                        if (!p(obj, obj2, i) || zzix.c(obj, j) != zzix.c(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 13:
                        if (!p(obj, obj2, i) || zzix.c(obj, j) != zzix.c(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 14:
                        if (!p(obj, obj2, i) || zzix.d(obj, j) != zzix.d(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 15:
                        if (!p(obj, obj2, i) || zzix.c(obj, j) != zzix.c(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 16:
                        if (!p(obj, obj2, i) || zzix.d(obj, j) != zzix.d(obj2, j)) {
                            return false;
                        }
                        continue;
                    case 17:
                        if (!p(obj, obj2, i) || !zzic.e(zzix.f(obj, j), zzix.f(obj2, j))) {
                            return false;
                        }
                        continue;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zE = zzic.e(zzix.f(obj, j), zzix.f(obj2, j));
                        break;
                    case 50:
                        zE = zzic.e(zzix.f(obj, j), zzix.f(obj2, j));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        if (!u(obj, obj2, i) || !zzic.e(zzix.f(obj, j), zzix.f(obj2, j))) {
                            return false;
                        }
                        continue;
                }
                if (!zE) {
                    return false;
                }
            }
        }
        int i2 = this.i;
        while (true) {
            int[] iArr = this.g;
            if (i2 >= iArr.length) {
                if (!((zzgp) obj).zzc.equals(((zzgp) obj2).zzc)) {
                    return false;
                }
                if (this.f) {
                    return ((zzgm) obj).zzb.equals(((zzgm) obj2).zzb);
                }
                return true;
            }
            int i3 = iArr[i2];
            if (!u(obj, obj2, i3)) {
                return false;
            }
            if (!v(obj, 0, i3)) {
                long jG = G(i3) & 1048575;
                if (!zzic.e(zzix.f(obj, jG), zzix.f(obj2, jG))) {
                    return false;
                }
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void i(Object obj, byte[] bArr, int i, int i2, zzfd zzfdVar) {
        z(obj, bArr, i, i2, 0, zzfdVar);
    }

    public final void j(Object obj, Object obj2, int i) {
        if (q(obj2, i)) {
            int iG = G(i) & 1048575;
            Unsafe unsafe = m;
            long j = iG;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                zh4.a(obj2, this.a[i]);
                return;
            }
            zzib zzibVarJ = J(i);
            if (!q(obj, i)) {
                if (t(object)) {
                    Object objG = zzibVarJ.g();
                    zzibVarJ.c(objG, object);
                    unsafe.putObject(obj, j, objG);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                l(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!t(object2)) {
                Object objG2 = zzibVarJ.g();
                zzibVarJ.c(objG2, object2);
                unsafe.putObject(obj, j, objG2);
                object2 = objG2;
            }
            zzibVarJ.c(object2, object);
        }
    }

    public final void k(Object obj, Object obj2, int i) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (v(obj2, i2, i)) {
            int iG = G(i) & 1048575;
            Unsafe unsafe = m;
            long j = iG;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                zh4.a(obj2, iArr[i]);
                return;
            }
            zzib zzibVarJ = J(i);
            if (!v(obj, i2, i)) {
                if (t(object)) {
                    Object objG = zzibVarJ.g();
                    zzibVarJ.c(objG, object);
                    unsafe.putObject(obj, j, objG);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                m(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!t(object2)) {
                Object objG2 = zzibVarJ.g();
                zzibVarJ.c(objG2, object2);
                unsafe.putObject(obj, j, objG2);
                object2 = objG2;
            }
            zzibVarJ.c(object2, object);
        }
    }

    public final void l(Object obj, int i) {
        int iD = D(i);
        long j = 1048575 & iD;
        if (j == 1048575) {
            return;
        }
        zzix.n(obj, j, (1 << (iD >>> 20)) | zzix.c(obj, j));
    }

    public final void m(Object obj, int i, int i2) {
        zzix.n(obj, D(i2) & 1048575, i);
    }

    public final void n(Object obj, int i, Object obj2) {
        m.putObject(obj, G(i) & 1048575, obj2);
        l(obj, i);
    }

    public final void o(Object obj, int i, int i2, Object obj2) {
        m.putObject(obj, G(i2) & 1048575, obj2);
        m(obj, i, i2);
    }

    public final boolean p(Object obj, Object obj2, int i) {
        return q(obj, i) == q(obj2, i);
    }

    public final boolean q(Object obj, int i) {
        int iD = D(i);
        long j = iD & 1048575;
        if (j != 1048575) {
            return ((1 << (iD >>> 20)) & zzix.c(obj, j)) != 0;
        }
        int iG = G(i);
        long j2 = iG & 1048575;
        switch (F(iG)) {
            case 0:
                return Double.doubleToRawLongBits(zzix.a(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzix.b(obj, j2)) != 0;
            case 2:
                return zzix.d(obj, j2) != 0;
            case 3:
                return zzix.d(obj, j2) != 0;
            case 4:
                return zzix.c(obj, j2) != 0;
            case 5:
                return zzix.d(obj, j2) != 0;
            case 6:
                return zzix.c(obj, j2) != 0;
            case 7:
                return zzix.t(obj, j2);
            case 8:
                Object objF = zzix.f(obj, j2);
                return objF instanceof String ? !((String) objF).isEmpty() : objF instanceof zzfp ? !zzfp.b.equals(objF) : w();
            case 9:
                return zzix.f(obj, j2) != null;
            case 10:
                return !zzfp.b.equals(zzix.f(obj, j2));
            case 11:
                return zzix.c(obj, j2) != 0;
            case 12:
                return zzix.c(obj, j2) != 0;
            case 13:
                return zzix.c(obj, j2) != 0;
            case 14:
                return zzix.d(obj, j2) != 0;
            case 15:
                return zzix.c(obj, j2) != 0;
            case 16:
                return zzix.d(obj, j2) != 0;
            case 17:
                return zzix.f(obj, j2) != null;
            default:
                return w();
        }
    }

    public final boolean r(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? q(obj, i) : (i3 & i4) != 0;
    }

    public final boolean u(Object obj, Object obj2, int i) {
        long jD = D(i) & 1048575;
        return zzix.c(obj, jD) == zzix.c(obj2, jD);
    }

    public final boolean v(Object obj, int i, int i2) {
        return zzix.c(obj, (long) (D(i2) & 1048575)) == i;
    }

    public final boolean w() {
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:520:0x0c8f, code lost:
    
        defpackage.wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x0c92, code lost:
    
        return r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0f08, code lost:
    
        if (r1 == 1048575) goto L616;
     */
    /* JADX WARN: Code restructure failed: missing block: B:615:0x0f0a, code lost:
    
        r9.putInt(r8, r1, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:616:0x0f0e, code lost:
    
        r9 = r0.h;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x0f15, code lost:
    
        if (r9 >= r0.i) goto L751;
     */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x0f17, code lost:
    
        r3 = (com.google.android.gms.internal.play_billing.zzir) r0.K(r8, r0.g[r9], r3, r0.j, r37);
        r9 = r9 + 1;
        r0 = r36;
        r8 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x0f2e, code lost:
    
        if (r3 == null) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:621:0x0f30, code lost:
    
        ((com.google.android.gms.internal.play_billing.zzgp) r37).zzc = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x0f36, code lost:
    
        if (r7 != 0) goto L627;
     */
    /* JADX WARN: Code restructure failed: missing block: B:623:0x0f38, code lost:
    
        if (r10 != r6) goto L625;
     */
    /* JADX WARN: Code restructure failed: missing block: B:625:0x0f3b, code lost:
    
        defpackage.wh4.a("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:626:0x0f3e, code lost:
    
        return r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:627:0x0f3f, code lost:
    
        if (r10 > r6) goto L630;
     */
    /* JADX WARN: Code restructure failed: missing block: B:628:0x0f41, code lost:
    
        if (r15 != r7) goto L630;
     */
    /* JADX WARN: Code restructure failed: missing block: B:629:0x0f43, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:630:0x0f44, code lost:
    
        defpackage.wh4.a("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:631:0x0f47, code lost:
    
        return r21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0e7e A[PHI: r10 r14 r33
      0x0e7e: PHI (r10v55 int) = 
      (r10v41 int)
      (r10v42 int)
      (r10v43 int)
      (r10v44 int)
      (r10v45 int)
      (r10v46 int)
      (r10v47 int)
      (r10v48 int)
      (r10v49 int)
      (r10v51 int)
      (r10v56 int)
     binds: [B:591:0x0e67, B:588:0x0e4a, B:585:0x0e31, B:582:0x0e19, B:579:0x0e00, B:576:0x0de6, B:569:0x0dc3, B:555:0x0d8a, B:553:0x0d7a, B:534:0x0cf9, B:526:0x0cb4] A[DONT_GENERATE, DONT_INLINE]
      0x0e7e: PHI (r14v81 com.google.android.gms.internal.play_billing.zzfd) = 
      (r14v67 com.google.android.gms.internal.play_billing.zzfd)
      (r14v68 com.google.android.gms.internal.play_billing.zzfd)
      (r14v69 com.google.android.gms.internal.play_billing.zzfd)
      (r14v70 com.google.android.gms.internal.play_billing.zzfd)
      (r14v71 com.google.android.gms.internal.play_billing.zzfd)
      (r14v72 com.google.android.gms.internal.play_billing.zzfd)
      (r14v73 com.google.android.gms.internal.play_billing.zzfd)
      (r14v74 com.google.android.gms.internal.play_billing.zzfd)
      (r14v75 com.google.android.gms.internal.play_billing.zzfd)
      (r14v77 com.google.android.gms.internal.play_billing.zzfd)
      (r14v82 com.google.android.gms.internal.play_billing.zzfd)
     binds: [B:591:0x0e67, B:588:0x0e4a, B:585:0x0e31, B:582:0x0e19, B:579:0x0e00, B:576:0x0de6, B:569:0x0dc3, B:555:0x0d8a, B:553:0x0d7a, B:534:0x0cf9, B:526:0x0cb4] A[DONT_GENERATE, DONT_INLINE]
      0x0e7e: PHI (r33v20 int) = 
      (r33v7 int)
      (r33v8 int)
      (r33v9 int)
      (r33v10 int)
      (r33v11 int)
      (r33v12 int)
      (r33v13 int)
      (r33v14 int)
      (r33v15 int)
      (r33v17 int)
      (r33v21 int)
     binds: [B:591:0x0e67, B:588:0x0e4a, B:585:0x0e31, B:582:0x0e19, B:579:0x0e00, B:576:0x0de6, B:569:0x0dc3, B:555:0x0d8a, B:553:0x0d7a, B:534:0x0cf9, B:526:0x0cb4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0eac  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0ed6  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x0b58 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:690:0x0e81 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:693:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:733:0x0b69 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:738:0x0e94 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int z(Object obj, byte[] bArr, int i, int i2, int i3, zzfd zzfdVar) {
        int i4;
        Object obj2;
        int i5;
        int i6;
        Unsafe unsafe;
        int i7;
        int i8;
        int i9;
        int i10;
        int iE;
        int i11;
        int i12;
        int i13;
        zzfd zzfdVar2;
        int i14;
        int iL;
        int i15;
        int iH;
        int i16;
        int i17;
        int i18;
        int i19;
        byte[] bArr2;
        Unsafe unsafe2;
        Object obj3;
        int i20;
        int i21;
        zzfd zzfdVar3;
        int i22;
        int i23;
        Object obj4;
        byte[] bArr3;
        int i24;
        Unsafe unsafe3;
        int i25;
        int i26;
        int i27;
        Unsafe unsafe4;
        zzfd zzfdVar4;
        int i28;
        int iA;
        int i29;
        zzfd zzfdVar5;
        Unsafe unsafe5;
        long j;
        int i30;
        Unsafe unsafe6;
        byte[] bArr4;
        int i31;
        int i32;
        zzfd zzfdVar6;
        int i33;
        int i34;
        int i35;
        zzfd zzfdVar7;
        int i36;
        int i37;
        int iF;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        zzgu zzguVar;
        int iK;
        int i44;
        int i45;
        int i46;
        int i47;
        Object obj5;
        Unsafe unsafe7;
        int i48;
        int i49;
        byte[] bArr5;
        int i50;
        zzfd zzfdVar8;
        int i51;
        int i52;
        zzfd zzfdVar9;
        zzhu<T> zzhuVar = this;
        Object obj6 = obj;
        byte[] bArr6 = bArr;
        int i53 = i2;
        zzfd zzfdVar10 = zzfdVar;
        P(obj6);
        Unsafe unsafe8 = m;
        int i54 = 0;
        int iK2 = i;
        int i55 = 0;
        int i56 = 0;
        int i57 = 0;
        int i58 = -1;
        int i59 = 1048575;
        while (true) {
            if (iK2 < i53) {
                int iJ = iK2 + 1;
                int i60 = bArr6[iK2];
                if (i60 < 0) {
                    iJ = zzfe.j(i60, bArr6, iJ, zzfdVar10);
                    i60 = zzfdVar10.a;
                }
                int i61 = iJ;
                i57 = i60;
                int i62 = i57 >>> 3;
                int i63 = zzhuVar.c;
                if (i62 > i58) {
                    iE = (i62 < i63 || i62 > zzhuVar.d) ? -1 : zzhuVar.E(i62, i55 / 3);
                } else if (i62 < i63 || i62 > zzhuVar.d) {
                    i9 = -1;
                    i10 = -1;
                    if (i10 != i9) {
                        obj2 = obj6;
                        i11 = i59;
                        i12 = i54;
                        i6 = i12;
                        i13 = i56;
                        i4 = i3;
                        zzfdVar2 = zzfdVar;
                        unsafe = unsafe8;
                        i14 = i62;
                        iL = i61;
                    } else {
                        int i64 = i57 & 7;
                        int[] iArr = zzhuVar.a;
                        i6 = i54;
                        int i65 = iArr[i10 + 1];
                        int iF2 = F(i65);
                        long j2 = i65 & 1048575;
                        if (iF2 <= 17) {
                            int i66 = iArr[i10 + 2];
                            int i67 = 1 << (i66 >>> 20);
                            int i68 = i66 & 1048575;
                            if (i68 != i59) {
                                int i69 = 1048575;
                                i17 = i64;
                                if (i59 != 1048575) {
                                    unsafe8.putInt(obj6, i59, i56);
                                    i69 = 1048575;
                                }
                                i18 = i68 == i69 ? i6 : unsafe8.getInt(obj6, i68);
                                i19 = i68;
                            } else {
                                i17 = i64;
                                i18 = i56;
                                i19 = i59;
                            }
                            switch (iF2) {
                                case 0:
                                    bArr2 = bArr;
                                    i21 = i18;
                                    zzfdVar3 = zzfdVar;
                                    i22 = i62;
                                    unsafe3 = unsafe8;
                                    obj3 = obj6;
                                    i20 = i61;
                                    if (i17 != 1) {
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        int i70 = i20 + 8;
                                        i25 = i21 | i67;
                                        zzix.l(obj3, j2, Double.longBitsToDouble(zzfe.p(bArr2, i20)));
                                        obj6 = obj3;
                                        unsafe8 = unsafe3;
                                        iK2 = i70;
                                        zzfdVar10 = zzfdVar3;
                                        bArr6 = bArr2;
                                        i55 = i10;
                                        i59 = i19;
                                        i54 = i6;
                                        i58 = i22;
                                        i56 = i25;
                                        i53 = i2;
                                    }
                                case 1:
                                    bArr2 = bArr;
                                    i21 = i18;
                                    zzfdVar3 = zzfdVar;
                                    i22 = i62;
                                    unsafe3 = unsafe8;
                                    obj3 = obj6;
                                    i20 = i61;
                                    if (i17 != 5) {
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        int i71 = i20 + 4;
                                        zzix.m(obj3, j2, Float.intBitsToFloat(zzfe.b(bArr2, i20)));
                                        obj6 = obj3;
                                        unsafe8 = unsafe3;
                                        zzfdVar10 = zzfdVar3;
                                        i59 = i19;
                                        i54 = i6;
                                        i58 = i22;
                                        iK2 = i71;
                                        i56 = i21 | i67;
                                        bArr6 = bArr2;
                                        i55 = i10;
                                        i53 = i2;
                                    }
                                case 2:
                                case 3:
                                    bArr2 = bArr;
                                    unsafe2 = unsafe8;
                                    obj3 = obj6;
                                    i20 = i61;
                                    i21 = i18;
                                    zzfdVar3 = zzfdVar;
                                    i22 = i62;
                                    if (i17 != 0) {
                                        unsafe3 = unsafe2;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        i23 = i21 | i67;
                                        int iL2 = zzfe.l(bArr2, i20, zzfdVar3);
                                        obj6 = obj3;
                                        unsafe8 = unsafe2;
                                        unsafe8.putLong(obj6, j2, zzfdVar3.b);
                                        i53 = i2;
                                        zzfdVar10 = zzfdVar3;
                                        bArr6 = bArr2;
                                        iK2 = iL2;
                                        i55 = i10;
                                        i59 = i19;
                                        i58 = i22;
                                        i56 = i23;
                                        i54 = i6;
                                    }
                                case 4:
                                case 11:
                                    bArr2 = bArr;
                                    unsafe2 = unsafe8;
                                    obj3 = obj6;
                                    i20 = i61;
                                    i21 = i18;
                                    zzfdVar3 = zzfdVar;
                                    i22 = i62;
                                    if (i17 != 0) {
                                        unsafe3 = unsafe2;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        i26 = i21 | i67;
                                        int i72 = zzfe.i(bArr2, i20, zzfdVar3);
                                        unsafe2.putInt(obj3, j2, zzfdVar3.a);
                                        i53 = i2;
                                        iK2 = i72;
                                        zzfdVar10 = zzfdVar3;
                                        i54 = i6;
                                        i58 = i22;
                                        obj6 = obj3;
                                        unsafe8 = unsafe2;
                                        i59 = i19;
                                        i56 = i26;
                                        bArr6 = bArr2;
                                        i55 = i10;
                                    }
                                case 5:
                                case 14:
                                    unsafe2 = unsafe8;
                                    Object obj7 = obj6;
                                    i20 = i61;
                                    i21 = i18;
                                    zzfdVar3 = zzfdVar;
                                    i22 = i62;
                                    if (i17 != 1) {
                                        bArr2 = bArr;
                                        obj3 = obj7;
                                        unsafe3 = unsafe2;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        int i73 = i20 + 8;
                                        long jP = zzfe.p(bArr, i20);
                                        obj6 = obj7;
                                        unsafe8 = unsafe2;
                                        unsafe8.putLong(obj6, j2, jP);
                                        i53 = i2;
                                        zzfdVar10 = zzfdVar3;
                                        bArr6 = bArr;
                                        iK2 = i73;
                                        i55 = i10;
                                        i59 = i19;
                                        i54 = i6;
                                        i58 = i22;
                                        i56 = i21 | i67;
                                    }
                                case 6:
                                case 13:
                                    unsafe2 = unsafe8;
                                    obj4 = obj6;
                                    i20 = i61;
                                    i21 = i18;
                                    bArr3 = bArr;
                                    zzfdVar3 = zzfdVar;
                                    i22 = i62;
                                    if (i17 != 5) {
                                        Object obj8 = obj4;
                                        bArr2 = bArr3;
                                        obj3 = obj8;
                                        unsafe3 = unsafe2;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        i25 = i21 | i67;
                                        unsafe2.putInt(obj4, j2, zzfe.b(bArr3, i20));
                                        iK2 = i20 + 4;
                                        zzfdVar10 = zzfdVar3;
                                        obj6 = obj4;
                                        i55 = i10;
                                        i54 = i6;
                                        i58 = i22;
                                        bArr6 = bArr3;
                                        unsafe8 = unsafe2;
                                        i59 = i19;
                                        i56 = i25;
                                        i53 = i2;
                                    }
                                case 7:
                                    unsafe2 = unsafe8;
                                    obj4 = obj6;
                                    i20 = i61;
                                    i21 = i18;
                                    bArr3 = bArr;
                                    zzfdVar3 = zzfdVar;
                                    i22 = i62;
                                    if (i17 != 0) {
                                        Object obj82 = obj4;
                                        bArr2 = bArr3;
                                        obj3 = obj82;
                                        unsafe3 = unsafe2;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        int i74 = i21 | i67;
                                        int iL3 = zzfe.l(bArr3, i20, zzfdVar3);
                                        zzix.k(obj4, j2, zzfdVar3.b != 0 ? 1 : i6);
                                        bArr6 = bArr3;
                                        unsafe8 = unsafe2;
                                        i59 = i19;
                                        i56 = i74;
                                        i53 = i2;
                                        iK2 = iL3;
                                        zzfdVar10 = zzfdVar3;
                                        obj6 = obj4;
                                        i55 = i10;
                                        i54 = i6;
                                        i58 = i22;
                                    }
                                case 8:
                                    unsafe2 = unsafe8;
                                    obj4 = obj6;
                                    i20 = i61;
                                    i21 = i18;
                                    bArr3 = bArr;
                                    zzfdVar3 = zzfdVar;
                                    i22 = i62;
                                    if (i17 != 2) {
                                        Object obj822 = obj4;
                                        bArr2 = bArr3;
                                        obj3 = obj822;
                                        unsafe3 = unsafe2;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        if ((i65 & 536870912) != 0) {
                                            i24 = zzfe.g(bArr3, i20, zzfdVar3);
                                            i23 = i21 | i67;
                                        } else {
                                            i24 = zzfe.i(bArr3, i20, zzfdVar3);
                                            int i75 = zzfdVar3.a;
                                            if (i75 < 0) {
                                                wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return i6;
                                            }
                                            i23 = i21 | i67;
                                            if (i75 == 0) {
                                                zzfdVar3.c = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                            } else {
                                                zzfdVar3.c = new String(bArr3, i24, i75, StandardCharsets.UTF_8);
                                                i24 += i75;
                                            }
                                        }
                                        unsafe2.putObject(obj4, j2, zzfdVar3.c);
                                        i53 = i2;
                                        bArr6 = bArr3;
                                        iK2 = i24;
                                        zzfdVar10 = zzfdVar3;
                                        obj6 = obj4;
                                        unsafe8 = unsafe2;
                                        i55 = i10;
                                        i59 = i19;
                                        i58 = i22;
                                        i56 = i23;
                                        i54 = i6;
                                    }
                                case 9:
                                    Object obj9 = obj6;
                                    Unsafe unsafe9 = unsafe8;
                                    i27 = i62;
                                    if (i17 != 2) {
                                        i20 = i61;
                                        bArr2 = bArr;
                                        obj3 = obj9;
                                        i21 = i18;
                                        unsafe3 = unsafe9;
                                        i22 = i27;
                                        zzfdVar3 = zzfdVar;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        i18 |= i67;
                                        Object objM = zzhuVar.M(obj9, i10);
                                        int iN = zzfe.n(objM, zzhuVar.J(i10), bArr, i61, i2, zzfdVar);
                                        zzhuVar.n(obj9, i10, objM);
                                        i53 = i2;
                                        zzfdVar10 = zzfdVar;
                                        bArr6 = bArr;
                                        iK2 = iN;
                                        obj6 = obj9;
                                        unsafe8 = unsafe9;
                                        i55 = i10;
                                        i59 = i19;
                                        i54 = i6;
                                        i56 = i18;
                                        i58 = i27;
                                    }
                                case 10:
                                    Object obj10 = obj6;
                                    unsafe4 = unsafe8;
                                    obj3 = obj10;
                                    bArr2 = bArr;
                                    zzfdVar4 = zzfdVar;
                                    i27 = i62;
                                    i28 = i61;
                                    if (i17 != 2) {
                                        unsafe3 = unsafe4;
                                        i20 = i28;
                                        i21 = i18;
                                        zzfdVar3 = zzfdVar4;
                                        i22 = i27;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        i26 = i18 | i67;
                                        iA = zzfe.a(bArr2, i28, zzfdVar4);
                                        unsafe4.putObject(obj3, j2, zzfdVar4.c);
                                        Unsafe unsafe10 = unsafe4;
                                        obj6 = obj3;
                                        unsafe8 = unsafe10;
                                        iK2 = iA;
                                        zzfdVar10 = zzfdVar4;
                                        i58 = i27;
                                        i59 = i19;
                                        i54 = i6;
                                        i53 = i2;
                                        i56 = i26;
                                        bArr6 = bArr2;
                                        i55 = i10;
                                    }
                                case 12:
                                    Object obj11 = obj6;
                                    unsafe4 = unsafe8;
                                    obj3 = obj11;
                                    bArr2 = bArr;
                                    zzfdVar4 = zzfdVar;
                                    i27 = i62;
                                    i28 = i61;
                                    if (i17 != 0) {
                                        unsafe3 = unsafe4;
                                        i20 = i28;
                                        i21 = i18;
                                        zzfdVar3 = zzfdVar4;
                                        i22 = i27;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        int i76 = zzfe.i(bArr2, i28, zzfdVar4);
                                        int i77 = zzfdVar4.a;
                                        zzgs zzgsVarI = zzhuVar.I(i10);
                                        if ((i65 & Integer.MIN_VALUE) == 0 || zzgsVarI == null || zzgsVarI.d(i77)) {
                                            i26 = i18 | i67;
                                            unsafe4.putInt(obj3, j2, i77);
                                            obj6 = obj3;
                                            unsafe8 = unsafe4;
                                            iK2 = i76;
                                            i53 = i2;
                                            zzfdVar10 = zzfdVar4;
                                            i58 = i27;
                                            i59 = i19;
                                            i54 = i6;
                                            i56 = i26;
                                            bArr6 = bArr2;
                                            i55 = i10;
                                        } else {
                                            A(obj3).j(i57, Long.valueOf(i77));
                                            obj6 = obj3;
                                            unsafe8 = unsafe4;
                                            iK2 = i76;
                                            i53 = i2;
                                            bArr6 = bArr2;
                                            zzfdVar10 = zzfdVar4;
                                            i55 = i10;
                                            i59 = i19;
                                            i54 = i6;
                                            i56 = i18;
                                            i58 = i27;
                                        }
                                    }
                                    break;
                                case 15:
                                    Object obj12 = obj6;
                                    unsafe4 = unsafe8;
                                    obj3 = obj12;
                                    bArr2 = bArr;
                                    zzfdVar4 = zzfdVar;
                                    i27 = i62;
                                    i28 = i61;
                                    if (i17 != 0) {
                                        unsafe3 = unsafe4;
                                        i20 = i28;
                                        i21 = i18;
                                        zzfdVar3 = zzfdVar4;
                                        i22 = i27;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        i26 = i18 | i67;
                                        iA = zzfe.i(bArr2, i28, zzfdVar4);
                                        unsafe4.putInt(obj3, j2, zzft.a(zzfdVar4.a));
                                        Unsafe unsafe102 = unsafe4;
                                        obj6 = obj3;
                                        unsafe8 = unsafe102;
                                        iK2 = iA;
                                        zzfdVar10 = zzfdVar4;
                                        i58 = i27;
                                        i59 = i19;
                                        i54 = i6;
                                        i53 = i2;
                                        i56 = i26;
                                        bArr6 = bArr2;
                                        i55 = i10;
                                    }
                                case 16:
                                    bArr2 = bArr;
                                    zzfdVar4 = zzfdVar;
                                    i27 = i62;
                                    i28 = i61;
                                    if (i17 != 0) {
                                        Object obj13 = obj6;
                                        unsafe4 = unsafe8;
                                        obj3 = obj13;
                                        unsafe3 = unsafe4;
                                        i20 = i28;
                                        i21 = i18;
                                        zzfdVar3 = zzfdVar4;
                                        i22 = i27;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        i18 |= i67;
                                        int iL4 = zzfe.l(bArr2, i28, zzfdVar4);
                                        unsafe8.putLong(obj6, j2, zzft.b(zzfdVar4.b));
                                        obj6 = obj6;
                                        unsafe8 = unsafe8;
                                        i53 = i2;
                                        bArr6 = bArr2;
                                        zzfdVar10 = zzfdVar4;
                                        iK2 = iL4;
                                        i55 = i10;
                                        i59 = i19;
                                        i54 = i6;
                                        i56 = i18;
                                        i58 = i27;
                                    }
                                default:
                                    if (i17 != 3) {
                                        bArr2 = bArr;
                                        i22 = i62;
                                        i21 = i18;
                                        zzfdVar3 = zzfdVar;
                                        unsafe3 = unsafe8;
                                        obj3 = obj6;
                                        i20 = i61;
                                        i13 = i21;
                                        iL = i20;
                                        unsafe = unsafe3;
                                        i12 = i10;
                                        i14 = i22;
                                        obj2 = obj3;
                                        i11 = i19;
                                        zzfdVar2 = zzfdVar3;
                                        i4 = i3;
                                        break;
                                    } else {
                                        i23 = i18 | i67;
                                        Object objM2 = zzhuVar.M(obj6, i10);
                                        int iM = zzfe.m(objM2, zzhuVar.J(i10), bArr, i61, i2, (i62 << 3) | 4, zzfdVar);
                                        zzhuVar.n(obj6, i10, objM2);
                                        iK2 = iM;
                                        bArr6 = bArr;
                                        zzfdVar10 = zzfdVar;
                                        i58 = i62;
                                        i55 = i10;
                                        i59 = i19;
                                        i53 = i2;
                                        i56 = i23;
                                        i54 = i6;
                                    }
                            }
                        } else {
                            Unsafe unsafe11 = unsafe8;
                            Object obj14 = obj6;
                            if (iF2 != 27) {
                                obj2 = obj14;
                                Unsafe unsafe12 = unsafe11;
                                if (iF2 > 49) {
                                    i13 = i56;
                                    i29 = i61;
                                    i12 = i10;
                                    unsafe5 = unsafe12;
                                    i57 = i57;
                                    int i78 = i62;
                                    byte[] bArr7 = bArr;
                                    i11 = i59;
                                    zzfd zzfdVar11 = zzfdVar;
                                    if (iF2 != 50) {
                                        unsafe = unsafe5;
                                        i14 = i78;
                                        byte[] bArr8 = bArr7;
                                        long j3 = iArr[i12 + 2] & 1048575;
                                        switch (iF2) {
                                            case 51:
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar;
                                                if (i64 == 1) {
                                                    iL = i52 + 8;
                                                    unsafe.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(zzfe.p(bArr8, i52))));
                                                    unsafe.putInt(obj2, j3, i14);
                                                } else {
                                                    iL = i52;
                                                }
                                                if (iL != i52) {
                                                    i4 = i3;
                                                    i12 = i51;
                                                    break;
                                                } else {
                                                    byte[] bArr9 = bArr8;
                                                    iK2 = iL;
                                                    bArr6 = bArr9;
                                                    i53 = i2;
                                                    obj6 = obj2;
                                                    unsafe8 = unsafe;
                                                    i58 = i14;
                                                    zzfdVar10 = zzfdVar2;
                                                    i54 = i6;
                                                    i59 = i11;
                                                    i56 = i13;
                                                    i55 = i51;
                                                }
                                            case 52:
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar;
                                                if (i64 == 5) {
                                                    iL = i52 + 4;
                                                    unsafe.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(zzfe.b(bArr8, i52))));
                                                    unsafe.putInt(obj2, j3, i14);
                                                }
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar;
                                                if (i64 == 0) {
                                                    iL = zzfe.l(bArr8, i52, zzfdVar2);
                                                    unsafe.putObject(obj2, j2, Long.valueOf(zzfdVar2.b));
                                                    unsafe.putInt(obj2, j3, i14);
                                                }
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar;
                                                if (i64 == 0) {
                                                    iL = zzfe.i(bArr8, i52, zzfdVar2);
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(zzfdVar2.a));
                                                    unsafe.putInt(obj2, j3, i14);
                                                }
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar;
                                                if (i64 == 1) {
                                                    iL = i52 + 8;
                                                    unsafe.putObject(obj2, j2, Long.valueOf(zzfe.p(bArr8, i52)));
                                                    unsafe.putInt(obj2, j3, i14);
                                                }
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar;
                                                if (i64 == 5) {
                                                    iL = i52 + 4;
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(zzfe.b(bArr8, i52)));
                                                    unsafe.putInt(obj2, j3, i14);
                                                }
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 58:
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar;
                                                if (i64 == 0) {
                                                    iL = zzfe.l(bArr8, i52, zzfdVar2);
                                                    unsafe.putObject(obj2, j2, Boolean.valueOf(zzfdVar2.b != 0 ? 1 : i6));
                                                    unsafe.putInt(obj2, j3, i14);
                                                }
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 59:
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar;
                                                if (i64 == 2) {
                                                    iL = zzfe.i(bArr8, i52, zzfdVar2);
                                                    int i79 = zzfdVar2.a;
                                                    if (i79 == 0) {
                                                        unsafe.putObject(obj2, j2, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                    } else {
                                                        int i80 = iL + i79;
                                                        if ((i65 & 536870912) != 0 && !zzjc.b(bArr8, iL, i80)) {
                                                            wh4.a("Protocol message had invalid UTF-8.");
                                                            return i6;
                                                        }
                                                        unsafe.putObject(obj2, j2, new String(bArr8, iL, i79, StandardCharsets.UTF_8));
                                                        iL = i80;
                                                    }
                                                    unsafe.putInt(obj2, j3, i14);
                                                }
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 60:
                                                if (i64 == 2) {
                                                    Object objN = zzhuVar.N(obj2, i14, i12);
                                                    int iN2 = zzfe.n(objN, zzhuVar.J(i12), bArr8, i29, i2, zzfdVar);
                                                    bArr8 = bArr8;
                                                    zzfdVar2 = zzfdVar;
                                                    zzhuVar.o(obj2, i14, i12, objN);
                                                    iL = iN2;
                                                    i51 = i12;
                                                    i52 = i29;
                                                    if (iL != i52) {
                                                    }
                                                } else {
                                                    zzfdVar2 = zzfdVar;
                                                    i51 = i12;
                                                    i52 = i29;
                                                    iL = i52;
                                                    if (iL != i52) {
                                                    }
                                                }
                                                break;
                                            case 61:
                                                zzfdVar9 = zzfdVar;
                                                if (i64 == 2) {
                                                    iL = zzfe.a(bArr8, i29, zzfdVar9);
                                                    unsafe.putObject(obj2, j2, zzfdVar9.c);
                                                    unsafe.putInt(obj2, j3, i14);
                                                    i51 = i12;
                                                    i52 = i29;
                                                    zzfdVar2 = zzfdVar9;
                                                    if (iL != i52) {
                                                    }
                                                }
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar9;
                                                iL = i52;
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 63:
                                                zzfdVar9 = zzfdVar;
                                                if (i64 == 0) {
                                                    iL = zzfe.i(bArr8, i29, zzfdVar9);
                                                    int i81 = zzfdVar9.a;
                                                    zzgs zzgsVarI2 = zzhuVar.I(i12);
                                                    if (zzgsVarI2 == null || zzgsVarI2.d(i81)) {
                                                        unsafe.putObject(obj2, j2, Integer.valueOf(i81));
                                                        unsafe.putInt(obj2, j3, i14);
                                                    } else {
                                                        A(obj2).j(i57, Long.valueOf(i81));
                                                    }
                                                    i51 = i12;
                                                    i52 = i29;
                                                    zzfdVar2 = zzfdVar9;
                                                    if (iL != i52) {
                                                    }
                                                }
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar9;
                                                iL = i52;
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 66:
                                                zzfdVar9 = zzfdVar;
                                                if (i64 == 0) {
                                                    iL = zzfe.i(bArr8, i29, zzfdVar9);
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(zzft.a(zzfdVar9.a)));
                                                    unsafe.putInt(obj2, j3, i14);
                                                    i51 = i12;
                                                    i52 = i29;
                                                    zzfdVar2 = zzfdVar9;
                                                    if (iL != i52) {
                                                    }
                                                }
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar9;
                                                iL = i52;
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 67:
                                                zzfdVar9 = zzfdVar;
                                                if (i64 == 0) {
                                                    iL = zzfe.l(bArr8, i29, zzfdVar9);
                                                    unsafe.putObject(obj2, j2, Long.valueOf(zzft.b(zzfdVar9.b)));
                                                    unsafe.putInt(obj2, j3, i14);
                                                    i51 = i12;
                                                    i52 = i29;
                                                    zzfdVar2 = zzfdVar9;
                                                    if (iL != i52) {
                                                    }
                                                }
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar9;
                                                iL = i52;
                                                if (iL != i52) {
                                                }
                                                break;
                                            case 68:
                                                if (i64 == 3) {
                                                    Object objN2 = zzhuVar.N(obj2, i14, i12);
                                                    int iM2 = zzfe.m(objN2, zzhuVar.J(i12), bArr8, i29, i2, (i57 & (-8)) | 4, zzfdVar);
                                                    bArr8 = bArr8;
                                                    zzfdVar9 = zzfdVar;
                                                    zzhuVar.o(obj2, i14, i12, objN2);
                                                    iL = iM2;
                                                    i51 = i12;
                                                    i52 = i29;
                                                    zzfdVar2 = zzfdVar9;
                                                    if (iL != i52) {
                                                    }
                                                }
                                                break;
                                            default:
                                                i51 = i12;
                                                i52 = i29;
                                                zzfdVar2 = zzfdVar;
                                                iL = i52;
                                                if (iL != i52) {
                                                }
                                                break;
                                        }
                                    } else if (i64 == 2) {
                                        Object objL = zzhuVar.L(i12);
                                        Unsafe unsafe13 = unsafe5;
                                        Object object = unsafe13.getObject(obj2, j2);
                                        if (!((zzhm) object).i()) {
                                            zzhm zzhmVarF = zzhm.d().f();
                                            zzhn.a(zzhmVarF, object);
                                            unsafe13.putObject(obj2, j2, zzhmVarF);
                                            object = zzhmVarF;
                                        }
                                        zzhk zzhkVarC = ((zzhl) objL).c();
                                        zzhm zzhmVar = (zzhm) object;
                                        int i82 = zzfe.i(bArr7, i29, zzfdVar11);
                                        int i83 = zzfdVar11.a;
                                        if (i83 >= 0 && i83 <= i2 - i82) {
                                            int i84 = i82 + i83;
                                            Object obj15 = zzhkVarC.b;
                                            Object obj16 = zzhkVarC.d;
                                            Object obj17 = obj16;
                                            while (i82 < i84) {
                                                Object obj18 = obj15;
                                                int iJ2 = i82 + 1;
                                                int i85 = bArr7[i82];
                                                if (i85 < 0) {
                                                    iJ2 = zzfe.j(i85, bArr7, iJ2, zzfdVar11);
                                                    i85 = zzfdVar11.a;
                                                }
                                                int i86 = i85 >>> 3;
                                                int i87 = iJ2;
                                                int i88 = i85 & 7;
                                                Object obj19 = obj16;
                                                if (i86 == 1) {
                                                    obj5 = obj18;
                                                    unsafe7 = unsafe13;
                                                    i48 = i87;
                                                    i49 = i78;
                                                    zzjg zzjgVar = zzhkVarC.a;
                                                    if (i88 == zzjgVar.zza()) {
                                                        int iX = x(bArr, i48, i2, zzjgVar, null, zzfdVar);
                                                        zzfdVar8 = zzfdVar;
                                                        obj15 = zzfdVar8.c;
                                                        i82 = iX;
                                                        bArr7 = bArr;
                                                        obj17 = obj17;
                                                        i78 = i49;
                                                        unsafe13 = unsafe7;
                                                        zzfdVar11 = zzfdVar8;
                                                        obj16 = obj19;
                                                    } else {
                                                        bArr5 = bArr;
                                                        i50 = i2;
                                                        zzfdVar8 = zzfdVar;
                                                    }
                                                } else if (i86 != 2) {
                                                    i50 = i2;
                                                    zzfdVar8 = zzfdVar11;
                                                    unsafe7 = unsafe13;
                                                    i48 = i87;
                                                    obj5 = obj18;
                                                    i49 = i78;
                                                    bArr5 = bArr;
                                                } else {
                                                    zzjg zzjgVar2 = zzhkVarC.c;
                                                    if (i88 == zzjgVar2.zza()) {
                                                        zzfd zzfdVar12 = zzfdVar11;
                                                        int iX2 = x(bArr, i87, i2, zzjgVar2, obj19.getClass(), zzfdVar12);
                                                        zzfdVar8 = zzfdVar12;
                                                        obj17 = zzfdVar8.c;
                                                        i82 = iX2;
                                                        obj15 = obj18;
                                                        i78 = i78;
                                                        unsafe13 = unsafe13;
                                                        bArr7 = bArr;
                                                        zzfdVar11 = zzfdVar8;
                                                        obj16 = obj19;
                                                    } else {
                                                        zzfdVar8 = zzfdVar11;
                                                        unsafe7 = unsafe13;
                                                        obj5 = obj18;
                                                        i49 = i78;
                                                        bArr5 = bArr;
                                                        i50 = i2;
                                                        i48 = i87;
                                                    }
                                                }
                                                i82 = zzfe.o(i85, bArr5, i48, i50, zzfdVar8);
                                                bArr7 = bArr5;
                                                obj15 = obj5;
                                                i78 = i49;
                                                unsafe13 = unsafe7;
                                                zzfdVar11 = zzfdVar8;
                                                obj16 = obj19;
                                            }
                                            zzfd zzfdVar13 = zzfdVar11;
                                            Unsafe unsafe14 = unsafe13;
                                            Object obj20 = obj15;
                                            i14 = i78;
                                            byte[] bArr10 = bArr7;
                                            if (i82 != i84) {
                                                wh4.a("Failed to parse the message.");
                                                return i6;
                                            }
                                            zzhmVar.put(obj20, obj17);
                                            if (i84 != i29) {
                                                zzfdVar10 = zzfdVar13;
                                                obj6 = obj2;
                                                i55 = i12;
                                                i58 = i14;
                                                i54 = i6;
                                                i59 = i11;
                                                i56 = i13;
                                                unsafe8 = unsafe14;
                                                i53 = i2;
                                                bArr6 = bArr10;
                                                iK2 = i84;
                                            } else {
                                                i4 = i3;
                                                zzfdVar2 = zzfdVar13;
                                                iL = i84;
                                                unsafe = unsafe14;
                                            }
                                        }
                                    } else {
                                        i14 = i78;
                                        zzfdVar5 = zzfdVar11;
                                    }
                                } else {
                                    long j4 = i65;
                                    zzgu zzguVarJ = (zzgu) unsafe12.getObject(obj2, j2);
                                    if (zzguVarJ.m()) {
                                        j = j4;
                                    } else {
                                        int size = zzguVarJ.size();
                                        j = j4;
                                        zzguVarJ = zzguVarJ.j(size + size);
                                        unsafe12.putObject(obj2, j2, zzguVarJ);
                                    }
                                    switch (iF2) {
                                        case 18:
                                        case 35:
                                            i13 = i56;
                                            i30 = i61;
                                            unsafe6 = unsafe12;
                                            i57 = i57;
                                            bArr4 = bArr;
                                            i31 = i2;
                                            zzgu zzguVar2 = zzguVarJ;
                                            i12 = i10;
                                            i32 = i62;
                                            i11 = i59;
                                            zzfdVar6 = zzfdVar;
                                            if (i64 == 2) {
                                                int i89 = zzfe.a;
                                                zzfz zzfzVar = (zzfz) zzguVar2;
                                                i34 = zzfe.i(bArr4, i30, zzfdVar6);
                                                int i90 = zzfdVar6.a;
                                                if (i90 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i90 > bArr4.length - i34) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                int i91 = i34 + i90;
                                                zzfzVar.g(zzfzVar.size() + (i90 >> 3));
                                                while (i34 < i91) {
                                                    zzfzVar.f(Double.longBitsToDouble(zzfe.p(bArr4, i34)));
                                                    i34 += 8;
                                                }
                                                if (i34 != i91) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                iK2 = i34;
                                                if (iK2 == i30) {
                                                    i4 = i3;
                                                    iL = iK2;
                                                    zzfdVar2 = zzfdVar6;
                                                    i14 = i32;
                                                    unsafe = unsafe6;
                                                    break;
                                                } else {
                                                    i53 = i31;
                                                    bArr6 = bArr4;
                                                    obj6 = obj2;
                                                    zzfdVar10 = zzfdVar6;
                                                    i55 = i12;
                                                    i58 = i32;
                                                    i54 = i6;
                                                    i59 = i11;
                                                    i56 = i13;
                                                    unsafe8 = unsafe6;
                                                }
                                            } else {
                                                if (i64 == 1) {
                                                    i33 = i30 + 8;
                                                    int i92 = zzfe.a;
                                                    zzfz zzfzVar2 = (zzfz) zzguVar2;
                                                    zzfzVar2.f(Double.longBitsToDouble(zzfe.p(bArr4, i30)));
                                                    while (i33 < i31) {
                                                        int i93 = zzfe.i(bArr4, i33, zzfdVar6);
                                                        if (i57 == zzfdVar6.a) {
                                                            zzfzVar2.f(Double.longBitsToDouble(zzfe.p(bArr4, i93)));
                                                            i33 = i93 + 8;
                                                        } else {
                                                            iK2 = i33;
                                                            if (iK2 == i30) {
                                                            }
                                                        }
                                                    }
                                                    iK2 = i33;
                                                    if (iK2 == i30) {
                                                    }
                                                }
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                        case 19:
                                        case 36:
                                            i13 = i56;
                                            i30 = i61;
                                            unsafe6 = unsafe12;
                                            i57 = i57;
                                            bArr4 = bArr;
                                            i31 = i2;
                                            zzgu zzguVar3 = zzguVarJ;
                                            i12 = i10;
                                            i32 = i62;
                                            i11 = i59;
                                            zzfdVar6 = zzfdVar;
                                            if (i64 == 2) {
                                                int i94 = zzfe.a;
                                                zzgj zzgjVar = (zzgj) zzguVar3;
                                                i34 = zzfe.i(bArr4, i30, zzfdVar6);
                                                int i95 = zzfdVar6.a;
                                                if (i95 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i95 > bArr4.length - i34) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                int i96 = i34 + i95;
                                                zzgjVar.g(zzgjVar.size() + (i95 >> 2));
                                                while (i34 < i96) {
                                                    zzgjVar.f(Float.intBitsToFloat(zzfe.b(bArr4, i34)));
                                                    i34 += 4;
                                                }
                                                if (i34 != i96) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                iK2 = i34;
                                                if (iK2 == i30) {
                                                }
                                            } else {
                                                if (i64 == 5) {
                                                    i33 = i30 + 4;
                                                    int i97 = zzfe.a;
                                                    zzgj zzgjVar2 = (zzgj) zzguVar3;
                                                    zzgjVar2.f(Float.intBitsToFloat(zzfe.b(bArr4, i30)));
                                                    while (i33 < i31) {
                                                        int i98 = zzfe.i(bArr4, i33, zzfdVar6);
                                                        if (i57 == zzfdVar6.a) {
                                                            zzgjVar2.f(Float.intBitsToFloat(zzfe.b(bArr4, i98)));
                                                            i33 = i98 + 4;
                                                        } else {
                                                            iK2 = i33;
                                                            if (iK2 == i30) {
                                                            }
                                                        }
                                                    }
                                                    iK2 = i33;
                                                    if (iK2 == i30) {
                                                    }
                                                }
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            i13 = i56;
                                            i30 = i61;
                                            unsafe6 = unsafe12;
                                            i57 = i57;
                                            bArr4 = bArr;
                                            i31 = i2;
                                            zzgu zzguVar4 = zzguVarJ;
                                            i12 = i10;
                                            i32 = i62;
                                            i11 = i59;
                                            zzfdVar6 = zzfdVar;
                                            if (i64 == 2) {
                                                int i99 = zzfe.a;
                                                zzhj zzhjVar = (zzhj) zzguVar4;
                                                i34 = zzfe.i(bArr4, i30, zzfdVar6);
                                                int i100 = zzfdVar6.a;
                                                if (i100 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i100 > bArr4.length - i34) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                int i101 = i100 + i34;
                                                while (i34 < i101) {
                                                    i34 = zzfe.l(bArr4, i34, zzfdVar6);
                                                    zzhjVar.f(zzfdVar6.b);
                                                }
                                                if (i34 != i101) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                            } else {
                                                if (i64 == 0) {
                                                    int i102 = zzfe.a;
                                                    zzhj zzhjVar2 = (zzhj) zzguVar4;
                                                    i34 = zzfe.l(bArr4, i30, zzfdVar6);
                                                    zzhjVar2.f(zzfdVar6.b);
                                                    while (i34 < i31) {
                                                        int i103 = zzfe.i(bArr4, i34, zzfdVar6);
                                                        if (i57 == zzfdVar6.a) {
                                                            i34 = zzfe.l(bArr4, i103, zzfdVar6);
                                                            zzhjVar2.f(zzfdVar6.b);
                                                        }
                                                    }
                                                }
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            iK2 = i34;
                                            if (iK2 == i30) {
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            bArr4 = bArr;
                                            i35 = i2;
                                            zzfdVar7 = zzfdVar;
                                            zzgu zzguVar5 = zzguVarJ;
                                            i12 = i10;
                                            i32 = i62;
                                            i36 = i57;
                                            i11 = i59;
                                            unsafe6 = unsafe12;
                                            i37 = i61;
                                            i13 = i56;
                                            if (i64 == 2) {
                                                iF = zzfe.f(bArr4, i37, zzguVar5, zzfdVar7);
                                                i57 = i36;
                                                iK2 = iF;
                                                i31 = i35;
                                                i30 = i37;
                                                zzfdVar6 = zzfdVar7;
                                                if (iK2 == i30) {
                                                }
                                            } else {
                                                if (i64 == 0) {
                                                    iK2 = zzfe.k(i36, bArr4, i37, i35, zzguVar5, zzfdVar7);
                                                    i57 = i36;
                                                    i30 = i37;
                                                    i31 = i35;
                                                    zzfdVar6 = zzfdVar7;
                                                    if (iK2 == i30) {
                                                    }
                                                }
                                                i57 = i36;
                                                i31 = i35;
                                                i30 = i37;
                                                zzfdVar6 = zzfdVar7;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            bArr4 = bArr;
                                            i35 = i2;
                                            zzfdVar7 = zzfdVar;
                                            zzgu zzguVar6 = zzguVarJ;
                                            i12 = i10;
                                            i32 = i62;
                                            i36 = i57;
                                            i11 = i59;
                                            unsafe6 = unsafe12;
                                            i37 = i61;
                                            i13 = i56;
                                            if (i64 == 2) {
                                                int i104 = zzfe.a;
                                                zzhj zzhjVar3 = (zzhj) zzguVar6;
                                                iF = zzfe.i(bArr4, i37, zzfdVar7);
                                                int i105 = zzfdVar7.a;
                                                if (i105 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i105 > bArr4.length - iF) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                int i106 = iF + i105;
                                                zzhjVar3.g(zzhjVar3.size() + (i105 >> 3));
                                                while (iF < i106) {
                                                    zzhjVar3.f(zzfe.p(bArr4, iF));
                                                    iF += 8;
                                                }
                                                if (iF != i106) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                            } else {
                                                if (i64 == 1) {
                                                    iF = i37 + 8;
                                                    int i107 = zzfe.a;
                                                    zzhj zzhjVar4 = (zzhj) zzguVar6;
                                                    zzhjVar4.f(zzfe.p(bArr4, i37));
                                                    while (iF < i35) {
                                                        int i108 = zzfe.i(bArr4, iF, zzfdVar7);
                                                        if (i36 == zzfdVar7.a) {
                                                            zzhjVar4.f(zzfe.p(bArr4, i108));
                                                            iF = i108 + 8;
                                                        }
                                                    }
                                                }
                                                i57 = i36;
                                                i31 = i35;
                                                i30 = i37;
                                                zzfdVar6 = zzfdVar7;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            i57 = i36;
                                            iK2 = iF;
                                            i31 = i35;
                                            i30 = i37;
                                            zzfdVar6 = zzfdVar7;
                                            if (iK2 == i30) {
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            bArr4 = bArr;
                                            i35 = i2;
                                            zzfdVar7 = zzfdVar;
                                            zzgu zzguVar7 = zzguVarJ;
                                            i12 = i10;
                                            i32 = i62;
                                            i36 = i57;
                                            i11 = i59;
                                            unsafe6 = unsafe12;
                                            i37 = i61;
                                            i13 = i56;
                                            if (i64 == 2) {
                                                int i109 = zzfe.a;
                                                zzgq zzgqVar = (zzgq) zzguVar7;
                                                iF = zzfe.i(bArr4, i37, zzfdVar7);
                                                int i110 = zzfdVar7.a;
                                                if (i110 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i110 > bArr4.length - iF) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                int i111 = iF + i110;
                                                zzgqVar.g(zzgqVar.size() + (i110 >> 2));
                                                while (iF < i111) {
                                                    zzgqVar.p(zzfe.b(bArr4, iF));
                                                    iF += 4;
                                                }
                                                if (iF != i111) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                            } else {
                                                if (i64 == 5) {
                                                    iF = i37 + 4;
                                                    int i112 = zzfe.a;
                                                    zzgq zzgqVar2 = (zzgq) zzguVar7;
                                                    zzgqVar2.p(zzfe.b(bArr4, i37));
                                                    while (iF < i35) {
                                                        int i113 = zzfe.i(bArr4, iF, zzfdVar7);
                                                        if (i36 == zzfdVar7.a) {
                                                            zzgqVar2.p(zzfe.b(bArr4, i113));
                                                            iF = i113 + 4;
                                                        }
                                                    }
                                                }
                                                i57 = i36;
                                                i31 = i35;
                                                i30 = i37;
                                                zzfdVar6 = zzfdVar7;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            i57 = i36;
                                            iK2 = iF;
                                            i31 = i35;
                                            i30 = i37;
                                            zzfdVar6 = zzfdVar7;
                                            if (iK2 == i30) {
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            bArr4 = bArr;
                                            i35 = i2;
                                            zzfdVar7 = zzfdVar;
                                            zzgu zzguVar8 = zzguVarJ;
                                            i12 = i10;
                                            i32 = i62;
                                            i36 = i57;
                                            i11 = i59;
                                            unsafe6 = unsafe12;
                                            i37 = i61;
                                            i13 = i56;
                                            if (i64 == 2) {
                                                int i114 = zzfe.a;
                                                zzff zzffVar = (zzff) zzguVar8;
                                                iF = zzfe.i(bArr4, i37, zzfdVar7);
                                                int i115 = zzfdVar7.a;
                                                if (i115 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i115 > bArr4.length - iF) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                int i116 = i115 + iF;
                                                while (iF < i116) {
                                                    iF = zzfe.l(bArr4, iF, zzfdVar7);
                                                    zzffVar.e(zzfdVar7.b != 0 ? 1 : i6);
                                                }
                                                if (iF != i116) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                            } else {
                                                if (i64 == 0) {
                                                    int i117 = zzfe.a;
                                                    zzff zzffVar2 = (zzff) zzguVar8;
                                                    iF = zzfe.l(bArr4, i37, zzfdVar7);
                                                    zzffVar2.e(zzfdVar7.b != 0 ? 1 : i6);
                                                    while (iF < i35) {
                                                        int i118 = zzfe.i(bArr4, iF, zzfdVar7);
                                                        if (i36 == zzfdVar7.a) {
                                                            iF = zzfe.l(bArr4, i118, zzfdVar7);
                                                            zzffVar2.e(zzfdVar7.b != 0 ? 1 : i6);
                                                        }
                                                    }
                                                }
                                                i57 = i36;
                                                i31 = i35;
                                                i30 = i37;
                                                zzfdVar6 = zzfdVar7;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            i57 = i36;
                                            iK2 = iF;
                                            i31 = i35;
                                            i30 = i37;
                                            zzfdVar6 = zzfdVar7;
                                            if (iK2 == i30) {
                                            }
                                            break;
                                        case 26:
                                            bArr4 = bArr;
                                            i35 = i2;
                                            zzfdVar7 = zzfdVar;
                                            i12 = i10;
                                            i38 = i62;
                                            i36 = i57;
                                            i11 = i59;
                                            zzgu zzguVar9 = zzguVarJ;
                                            unsafe6 = unsafe12;
                                            i37 = i61;
                                            i13 = i56;
                                            if (i64 != 2) {
                                                i32 = i38;
                                                i57 = i36;
                                                i31 = i35;
                                                i30 = i37;
                                                zzfdVar6 = zzfdVar7;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            } else if ((j & 536870912) == 0) {
                                                int i119 = zzfe.i(bArr4, i37, zzfdVar7);
                                                int i120 = zzfdVar7.a;
                                                if (i120 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i120 == 0) {
                                                    zzguVar9.add(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                } else {
                                                    zzguVar9.add(new String(bArr4, i119, i120, StandardCharsets.UTF_8));
                                                    i119 += i120;
                                                }
                                                while (i119 < i35) {
                                                    int i121 = zzfe.i(bArr4, i119, zzfdVar7);
                                                    if (i36 == zzfdVar7.a) {
                                                        i119 = zzfe.i(bArr4, i121, zzfdVar7);
                                                        int i122 = zzfdVar7.a;
                                                        if (i122 < 0) {
                                                            wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return i6;
                                                        }
                                                        if (i122 == 0) {
                                                            zzguVar9.add(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                        } else {
                                                            zzguVar9.add(new String(bArr4, i119, i122, StandardCharsets.UTF_8));
                                                            i119 += i122;
                                                        }
                                                    } else {
                                                        i57 = i36;
                                                        iK2 = i119;
                                                        i31 = i35;
                                                        i30 = i37;
                                                        i32 = i38;
                                                        zzfdVar6 = zzfdVar7;
                                                        if (iK2 == i30) {
                                                        }
                                                    }
                                                }
                                                i57 = i36;
                                                iK2 = i119;
                                                i31 = i35;
                                                i30 = i37;
                                                i32 = i38;
                                                zzfdVar6 = zzfdVar7;
                                                if (iK2 == i30) {
                                                }
                                            } else {
                                                iF = zzfe.i(bArr4, i37, zzfdVar7);
                                                int i123 = zzfdVar7.a;
                                                if (i123 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i123 == 0) {
                                                    zzguVar9.add(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                    i32 = i38;
                                                } else {
                                                    int i124 = iF + i123;
                                                    if (!zzjc.b(bArr4, iF, i124)) {
                                                        wh4.a("Protocol message had invalid UTF-8.");
                                                        return i6;
                                                    }
                                                    i32 = i38;
                                                    zzguVar9.add(new String(bArr4, iF, i123, StandardCharsets.UTF_8));
                                                    iF = i124;
                                                }
                                                while (iF < i35) {
                                                    int i125 = zzfe.i(bArr4, iF, zzfdVar7);
                                                    if (i36 == zzfdVar7.a) {
                                                        iF = zzfe.i(bArr4, i125, zzfdVar7);
                                                        int i126 = zzfdVar7.a;
                                                        if (i126 < 0) {
                                                            wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return i6;
                                                        }
                                                        if (i126 == 0) {
                                                            zzguVar9.add(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                        } else {
                                                            int i127 = iF + i126;
                                                            if (!zzjc.b(bArr4, iF, i127)) {
                                                                wh4.a("Protocol message had invalid UTF-8.");
                                                                return i6;
                                                            }
                                                            zzguVar9.add(new String(bArr4, iF, i126, StandardCharsets.UTF_8));
                                                            iF = i127;
                                                        }
                                                    } else {
                                                        i57 = i36;
                                                        iK2 = iF;
                                                        i31 = i35;
                                                        i30 = i37;
                                                        zzfdVar6 = zzfdVar7;
                                                        if (iK2 == i30) {
                                                        }
                                                    }
                                                }
                                                i57 = i36;
                                                iK2 = iF;
                                                i31 = i35;
                                                i30 = i37;
                                                zzfdVar6 = zzfdVar7;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            break;
                                        case 27:
                                            bArr4 = bArr;
                                            zzfdVar7 = zzfdVar;
                                            zzgu zzguVar10 = zzguVarJ;
                                            int i128 = i10;
                                            i11 = i59;
                                            unsafe6 = unsafe12;
                                            i13 = i56;
                                            if (i64 == 2) {
                                                zzhuVar = this;
                                                i12 = i128;
                                                i34 = zzfe.e(zzhuVar.J(i12), i57, bArr4, i61, i2, zzguVar10, zzfdVar7);
                                                bArr4 = bArr4;
                                                i57 = i57;
                                                i30 = i61;
                                                i31 = i2;
                                                zzfdVar6 = zzfdVar7;
                                                i32 = i62;
                                                iK2 = i34;
                                                if (iK2 == i30) {
                                                }
                                            } else {
                                                zzhuVar = this;
                                                i12 = i128;
                                                i57 = i57;
                                                i31 = i2;
                                                i30 = i61;
                                                i32 = i62;
                                                zzfdVar6 = zzfdVar7;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            break;
                                        case 28:
                                            bArr4 = bArr;
                                            zzfdVar7 = zzfdVar;
                                            zzgu zzguVar11 = zzguVarJ;
                                            int i129 = i10;
                                            i11 = i59;
                                            unsafe6 = unsafe12;
                                            i13 = i56;
                                            if (i64 == 2) {
                                                int i130 = zzfe.i(bArr4, i61, zzfdVar7);
                                                int i131 = zzfdVar7.a;
                                                if (i131 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i131 > bArr4.length - i130) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                if (i131 == 0) {
                                                    zzguVar11.add(zzfp.b);
                                                } else {
                                                    zzguVar11.add(zzfp.q(bArr4, i130, i131));
                                                    i130 += i131;
                                                }
                                                while (i130 < i2) {
                                                    int i132 = zzfe.i(bArr4, i130, zzfdVar7);
                                                    if (i57 == zzfdVar7.a) {
                                                        i130 = zzfe.i(bArr4, i132, zzfdVar7);
                                                        int i133 = zzfdVar7.a;
                                                        if (i133 < 0) {
                                                            wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return i6;
                                                        }
                                                        if (i133 > bArr4.length - i130) {
                                                            wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            return i6;
                                                        }
                                                        if (i133 == 0) {
                                                            zzguVar11.add(zzfp.b);
                                                        } else {
                                                            zzguVar11.add(zzfp.q(bArr4, i130, i133));
                                                            i130 += i133;
                                                        }
                                                    } else {
                                                        iK2 = i130;
                                                        i57 = i57;
                                                        i31 = i2;
                                                        i30 = i61;
                                                        i32 = i62;
                                                        i12 = i129;
                                                        zzhuVar = this;
                                                        zzfdVar6 = zzfdVar7;
                                                        if (iK2 == i30) {
                                                        }
                                                    }
                                                }
                                                iK2 = i130;
                                                i57 = i57;
                                                i31 = i2;
                                                i30 = i61;
                                                i32 = i62;
                                                i12 = i129;
                                                zzhuVar = this;
                                                zzfdVar6 = zzfdVar7;
                                                if (iK2 == i30) {
                                                }
                                            } else {
                                                zzhuVar = this;
                                                i57 = i57;
                                                i31 = i2;
                                                i30 = i61;
                                                i32 = i62;
                                                i12 = i129;
                                                zzfdVar6 = zzfdVar7;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            bArr4 = bArr;
                                            i39 = i2;
                                            zzfdVar7 = zzfdVar;
                                            i40 = i62;
                                            i41 = i57;
                                            i11 = i59;
                                            unsafe6 = unsafe12;
                                            i42 = i61;
                                            i13 = i56;
                                            if (i64 == 2) {
                                                iK = zzfe.f(bArr4, i42, zzguVarJ, zzfdVar7);
                                                i43 = i41;
                                                zzguVar = zzguVarJ;
                                            } else if (i64 == 0) {
                                                i43 = i41;
                                                zzguVar = zzguVarJ;
                                                iK = zzfe.k(i43, bArr4, i42, i39, zzguVar, zzfdVar7);
                                            } else {
                                                zzhuVar = this;
                                                i31 = i39;
                                                i57 = i41;
                                                i30 = i42;
                                                i32 = i40;
                                                i12 = i10;
                                                zzfdVar6 = zzfdVar7;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            zzgs zzgsVarI3 = zzhuVar.I(i10);
                                            zziq zziqVar = zzhuVar.j;
                                            zziq zziqVar2 = zzic.a;
                                            if (zzgsVarI3 == null) {
                                                i44 = iK;
                                                i45 = i10;
                                            } else if (zzguVar != null) {
                                                int size2 = zzguVar.size();
                                                i44 = iK;
                                                Object objS = null;
                                                int i134 = i6;
                                                int i135 = i134;
                                                while (i135 < size2) {
                                                    Integer num = (Integer) zzguVar.get(i135);
                                                    int i136 = i10;
                                                    int iIntValue = num.intValue();
                                                    if (zzgsVarI3.d(iIntValue)) {
                                                        if (i135 != i134) {
                                                            zzguVar.set(i134, num);
                                                        }
                                                        i134++;
                                                    } else {
                                                        objS = zzic.s(obj2, i40, iIntValue, objS, zziqVar);
                                                    }
                                                    i135++;
                                                    i10 = i136;
                                                }
                                                i45 = i10;
                                                if (i134 != size2) {
                                                    zzguVar.subList(i134, size2).clear();
                                                }
                                            } else {
                                                i44 = iK;
                                                i45 = i10;
                                                Iterator it = zzguVar.iterator();
                                                Object objS2 = null;
                                                while (it.hasNext()) {
                                                    int iIntValue2 = ((Integer) it.next()).intValue();
                                                    if (!zzgsVarI3.d(iIntValue2)) {
                                                        objS2 = zzic.s(obj2, i40, iIntValue2, objS2, zziqVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            zzhuVar = this;
                                            iK2 = i44;
                                            i57 = i43;
                                            i31 = i39;
                                            i30 = i42;
                                            i32 = i40;
                                            i12 = i45;
                                            zzfdVar6 = zzfdVar7;
                                            if (iK2 == i30) {
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            bArr4 = bArr;
                                            i39 = i2;
                                            zzfdVar7 = zzfdVar;
                                            i40 = i62;
                                            i41 = i57;
                                            i11 = i59;
                                            unsafe6 = unsafe12;
                                            i42 = i61;
                                            i13 = i56;
                                            if (i64 == 2) {
                                                int i137 = zzfe.a;
                                                zzgq zzgqVar3 = (zzgq) zzguVarJ;
                                                i46 = zzfe.i(bArr4, i42, zzfdVar7);
                                                int i138 = zzfdVar7.a;
                                                if (i138 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i138 > bArr4.length - i46) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                int i139 = i138 + i46;
                                                while (i46 < i139) {
                                                    i46 = zzfe.i(bArr4, i46, zzfdVar7);
                                                    zzgqVar3.p(zzft.a(zzfdVar7.a));
                                                }
                                                if (i46 != i139) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                            } else {
                                                if (i64 == 0) {
                                                    int i140 = zzfe.a;
                                                    zzgq zzgqVar4 = (zzgq) zzguVarJ;
                                                    i46 = zzfe.i(bArr4, i42, zzfdVar7);
                                                    zzgqVar4.p(zzft.a(zzfdVar7.a));
                                                    while (i46 < i39) {
                                                        int i141 = zzfe.i(bArr4, i46, zzfdVar7);
                                                        if (i41 == zzfdVar7.a) {
                                                            i46 = zzfe.i(bArr4, i141, zzfdVar7);
                                                            zzgqVar4.p(zzft.a(zzfdVar7.a));
                                                        }
                                                    }
                                                }
                                                i31 = i39;
                                                i57 = i41;
                                                i30 = i42;
                                                i32 = i40;
                                                i12 = i10;
                                                zzfdVar6 = zzfdVar7;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            iK2 = i46;
                                            i31 = i39;
                                            i57 = i41;
                                            i30 = i42;
                                            i32 = i40;
                                            i12 = i10;
                                            zzfdVar6 = zzfdVar7;
                                            if (iK2 == i30) {
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            bArr4 = bArr;
                                            i39 = i2;
                                            zzfdVar7 = zzfdVar;
                                            i40 = i62;
                                            i41 = i57;
                                            i11 = i59;
                                            i42 = i61;
                                            if (i64 == 2) {
                                                int i142 = zzfe.a;
                                                zzhj zzhjVar5 = (zzhj) zzguVarJ;
                                                i46 = zzfe.i(bArr4, i42, zzfdVar7);
                                                int i143 = zzfdVar7.a;
                                                if (i143 < 0) {
                                                    wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return i6;
                                                }
                                                if (i143 > bArr4.length - i46) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                                int i144 = i143 + i46;
                                                while (i46 < i144) {
                                                    i46 = zzfe.l(bArr4, i46, zzfdVar7);
                                                    zzhjVar5.f(zzft.b(zzfdVar7.b));
                                                    i56 = i56;
                                                    unsafe12 = unsafe12;
                                                }
                                                i13 = i56;
                                                unsafe6 = unsafe12;
                                                if (i46 != i144) {
                                                    wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return i6;
                                                }
                                            } else {
                                                i13 = i56;
                                                unsafe6 = unsafe12;
                                                if (i64 == 0) {
                                                    int i145 = zzfe.a;
                                                    zzhj zzhjVar6 = (zzhj) zzguVarJ;
                                                    i46 = zzfe.l(bArr4, i42, zzfdVar7);
                                                    zzhjVar6.f(zzft.b(zzfdVar7.b));
                                                    while (i46 < i39) {
                                                        int i146 = zzfe.i(bArr4, i46, zzfdVar7);
                                                        if (i41 == zzfdVar7.a) {
                                                            i46 = zzfe.l(bArr4, i146, zzfdVar7);
                                                            zzhjVar6.f(zzft.b(zzfdVar7.b));
                                                        }
                                                    }
                                                }
                                                i31 = i39;
                                                i57 = i41;
                                                i30 = i42;
                                                i32 = i40;
                                                i12 = i10;
                                                zzfdVar6 = zzfdVar7;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            iK2 = i46;
                                            i31 = i39;
                                            i57 = i41;
                                            i30 = i42;
                                            i32 = i40;
                                            i12 = i10;
                                            zzfdVar6 = zzfdVar7;
                                            if (iK2 == i30) {
                                            }
                                            break;
                                        default:
                                            if (i64 == 3) {
                                                int i147 = (i57 & (-8)) | 4;
                                                zzib zzibVarJ = zzhuVar.J(i10);
                                                bArr4 = bArr;
                                                zzfdVar7 = zzfdVar;
                                                i38 = i62;
                                                int i148 = i61;
                                                int iC = zzfe.c(zzibVarJ, bArr4, i148, i2, i147, zzfdVar7);
                                                zzguVarJ.add(zzfdVar7.c);
                                                int i149 = iC;
                                                while (true) {
                                                    if (i149 < i2) {
                                                        int i150 = i148;
                                                        int i151 = zzfe.i(bArr4, i149, zzfdVar7);
                                                        i47 = i149;
                                                        if (i57 == zzfdVar7.a) {
                                                            int iC2 = zzfe.c(zzibVarJ, bArr4, i151, i2, i147, zzfdVar7);
                                                            zzguVarJ.add(zzfdVar7.c);
                                                            i149 = iC2;
                                                            i148 = i150;
                                                            i59 = i59;
                                                        } else {
                                                            i11 = i59;
                                                            i37 = i150;
                                                        }
                                                    } else {
                                                        i47 = i149;
                                                        i11 = i59;
                                                        i37 = i148;
                                                    }
                                                }
                                                i31 = i2;
                                                i12 = i10;
                                                i13 = i56;
                                                unsafe6 = unsafe12;
                                                iK2 = i47;
                                                i57 = i57;
                                                i30 = i37;
                                                i32 = i38;
                                                zzfdVar6 = zzfdVar7;
                                                if (iK2 == i30) {
                                                }
                                            } else {
                                                i11 = i59;
                                                i13 = i56;
                                                i30 = i61;
                                                unsafe6 = unsafe12;
                                                i57 = i57;
                                                bArr4 = bArr;
                                                i31 = i2;
                                                zzfdVar6 = zzfdVar;
                                                i32 = i62;
                                                i12 = i10;
                                                iK2 = i30;
                                                if (iK2 == i30) {
                                                }
                                            }
                                            break;
                                    }
                                }
                            } else if (i64 == 2) {
                                zzgu zzguVarJ2 = (zzgu) unsafe11.getObject(obj14, j2);
                                if (!zzguVarJ2.m()) {
                                    int size3 = zzguVarJ2.size();
                                    zzguVarJ2 = zzguVarJ2.j(size3 == 0 ? 10 : size3 + size3);
                                    unsafe11.putObject(obj14, j2, zzguVarJ2);
                                }
                                int iE2 = zzfe.e(zzhuVar.J(i10), i57, bArr, i61, i2, zzguVarJ2, zzfdVar);
                                bArr6 = bArr;
                                i53 = i2;
                                zzfdVar10 = zzfdVar;
                                iK2 = iE2;
                                unsafe8 = unsafe11;
                                i54 = i6;
                                i58 = i62;
                                i57 = i57;
                                obj6 = obj;
                                i55 = i10;
                            } else {
                                obj2 = obj14;
                                i13 = i56;
                                i29 = i61;
                                zzfdVar5 = zzfdVar;
                                unsafe5 = unsafe11;
                                i12 = i10;
                                i14 = i62;
                                i11 = i59;
                            }
                            i4 = i3;
                            iL = i29;
                            unsafe = unsafe5;
                            zzfdVar2 = zzfdVar5;
                        }
                    }
                    if (i57 != i4 && i4 != 0) {
                        i5 = i2;
                        i7 = iL;
                        i8 = i11;
                        i56 = i13;
                    } else if (!zzhuVar.f) {
                        zzgc zzgcVar = zzfdVar2.d;
                        zzgc zzgcVar2 = zzgc.b;
                        int i152 = zzfc.a;
                        if (zzgcVar != zzgc.b) {
                            zzhr zzhrVar = zzhuVar.e;
                            int i153 = zzfe.a;
                            if (zzgcVar.a(zzhrVar, i14) != null) {
                                throw null;
                            }
                            i15 = i57;
                            iH = zzfe.h(i15, bArr, iL, i2, A(obj2), zzfdVar2);
                            i16 = i2;
                        } else {
                            i15 = i57;
                            iH = zzfe.h(i15, bArr, iL, i2, A(obj2), zzfdVar);
                            i16 = i2;
                        }
                        iK2 = iH;
                        bArr6 = bArr;
                        i57 = i15;
                        i53 = i16;
                        obj6 = obj2;
                        unsafe8 = unsafe;
                        i55 = i12;
                        i58 = i14;
                        i54 = i6;
                        i59 = i11;
                        i56 = i13;
                        zzfdVar10 = zzfdVar;
                    }
                } else {
                    iE = zzhuVar.E(i62, i54);
                }
                i10 = iE;
                i9 = -1;
                if (i10 != i9) {
                }
                if (i57 != i4) {
                }
                if (!zzhuVar.f) {
                }
            } else {
                i4 = i3;
                obj2 = obj6;
                i5 = i53;
                int i154 = i59;
                i6 = i54;
                unsafe = unsafe8;
                i7 = iK2;
                i8 = i154;
            }
        }
    }
}
