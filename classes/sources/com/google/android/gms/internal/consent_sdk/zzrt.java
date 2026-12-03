package com.google.android.gms.internal.consent_sdk;

import defpackage.lc4;
import defpackage.s72;
import defpackage.zh4;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzrt<T> implements zzsa<T> {
    public static final int[] i = new int[0];
    public static final Unsafe j = zzsw.l();
    public final int[] a;
    public final Object[] b;
    public final zzrq c;
    public final boolean d;
    public final int[] e;
    public final int f;
    public final zzsp g;
    public final zzqb h;

    public zzrt(int[] iArr, Object[] objArr, int i2, int i3, zzrq zzrqVar, boolean z, int[] iArr2, int i4, int i5, zzrv zzrvVar, zzrc zzrcVar, zzsp zzspVar, zzqb zzqbVar, zzrl zzrlVar) {
        this.a = iArr;
        this.b = objArr;
        boolean z2 = false;
        if (zzqbVar != null && (zzrqVar instanceof zzqk)) {
            z2 = true;
        }
        this.d = z2;
        this.e = iArr2;
        this.f = i4;
        this.g = zzspVar;
        this.h = zzqbVar;
        this.c = zzrqVar;
    }

    public static boolean h(Object obj, int i2, zzsa zzsaVar) {
        return zzsaVar.g(zzsw.k(obj, i2 & 1048575));
    }

    public static boolean i(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzqm) {
            return ((zzqm) obj).g();
        }
        return true;
    }

    public static boolean k(Object obj, long j2) {
        return ((Boolean) zzsw.k(obj, j2)).booleanValue();
    }

    public static final void l(int i2, Object obj, zztb zztbVar) {
        if (obj instanceof String) {
            zztbVar.m(i2, (String) obj);
        } else {
            zztbVar.t(i2, (zzpm) obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzrt n(Class cls, zzrn zzrnVar, zzrv zzrvVar, zzrc zzrcVar, zzsp zzspVar, zzqb zzqbVar, zzrl zzrlVar) {
        int i2;
        int iCharAt;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        char cCharAt;
        int i10;
        char cCharAt2;
        int i11;
        char cCharAt3;
        int i12;
        char cCharAt4;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        char cCharAt7;
        int i16;
        char cCharAt8;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        String str;
        int iObjectFieldOffset;
        char c;
        int iObjectFieldOffset2;
        int i22;
        int i23;
        int i24;
        Field fieldX;
        char cCharAt9;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Object obj;
        Field fieldX2;
        Object obj2;
        Field fieldX3;
        int i30;
        char cCharAt10;
        int i31;
        char cCharAt11;
        int i32;
        char cCharAt12;
        int i33;
        char cCharAt13;
        if (!(zzrnVar instanceof zzrz)) {
            throw null;
        }
        zzrz zzrzVar = (zzrz) zzrnVar;
        String strA = zzrzVar.a();
        int length = strA.length();
        char c2 = '\ud800';
        if (strA.charAt(0) >= '\ud800') {
            int i34 = 1;
            while (true) {
                i2 = i34 + 1;
                if (strA.charAt(i34) < '\ud800') {
                    break;
                }
                i34 = i2;
            }
        } else {
            i2 = 1;
        }
        int i35 = i2 + 1;
        int iCharAt2 = strA.charAt(i2);
        if (iCharAt2 >= 55296) {
            int i36 = iCharAt2 & 8191;
            int i37 = 13;
            while (true) {
                i33 = i35 + 1;
                cCharAt13 = strA.charAt(i35);
                if (cCharAt13 < '\ud800') {
                    break;
                }
                i36 |= (cCharAt13 & '\u1fff') << i37;
                i37 += 13;
                i35 = i33;
            }
            iCharAt2 = i36 | (cCharAt13 << i37);
            i35 = i33;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            i7 = 0;
            iCharAt = 0;
            i3 = 0;
            i5 = 0;
            i6 = 0;
            iArr = i;
            i8 = 0;
        } else {
            int i38 = i35 + 1;
            int iCharAt3 = strA.charAt(i35);
            if (iCharAt3 >= 55296) {
                int i39 = iCharAt3 & 8191;
                int i40 = 13;
                while (true) {
                    i16 = i38 + 1;
                    cCharAt8 = strA.charAt(i38);
                    if (cCharAt8 < '\ud800') {
                        break;
                    }
                    i39 |= (cCharAt8 & '\u1fff') << i40;
                    i40 += 13;
                    i38 = i16;
                }
                iCharAt3 = i39 | (cCharAt8 << i40);
                i38 = i16;
            }
            int i41 = i38 + 1;
            int iCharAt4 = strA.charAt(i38);
            if (iCharAt4 >= 55296) {
                int i42 = iCharAt4 & 8191;
                int i43 = 13;
                while (true) {
                    i15 = i41 + 1;
                    cCharAt7 = strA.charAt(i41);
                    if (cCharAt7 < '\ud800') {
                        break;
                    }
                    i42 |= (cCharAt7 & '\u1fff') << i43;
                    i43 += 13;
                    i41 = i15;
                }
                iCharAt4 = i42 | (cCharAt7 << i43);
                i41 = i15;
            }
            int i44 = i41 + 1;
            int iCharAt5 = strA.charAt(i41);
            if (iCharAt5 >= 55296) {
                int i45 = iCharAt5 & 8191;
                int i46 = 13;
                while (true) {
                    i14 = i44 + 1;
                    cCharAt6 = strA.charAt(i44);
                    if (cCharAt6 < '\ud800') {
                        break;
                    }
                    i45 |= (cCharAt6 & '\u1fff') << i46;
                    i46 += 13;
                    i44 = i14;
                }
                iCharAt5 = i45 | (cCharAt6 << i46);
                i44 = i14;
            }
            int i47 = i44 + 1;
            int iCharAt6 = strA.charAt(i44);
            if (iCharAt6 >= 55296) {
                int i48 = iCharAt6 & 8191;
                int i49 = 13;
                while (true) {
                    i13 = i47 + 1;
                    cCharAt5 = strA.charAt(i47);
                    if (cCharAt5 < '\ud800') {
                        break;
                    }
                    i48 |= (cCharAt5 & '\u1fff') << i49;
                    i49 += 13;
                    i47 = i13;
                }
                iCharAt6 = i48 | (cCharAt5 << i49);
                i47 = i13;
            }
            int i50 = i47 + 1;
            iCharAt = strA.charAt(i47);
            if (iCharAt >= 55296) {
                int i51 = iCharAt & 8191;
                int i52 = 13;
                while (true) {
                    i12 = i50 + 1;
                    cCharAt4 = strA.charAt(i50);
                    if (cCharAt4 < '\ud800') {
                        break;
                    }
                    i51 |= (cCharAt4 & '\u1fff') << i52;
                    i52 += 13;
                    i50 = i12;
                }
                iCharAt = i51 | (cCharAt4 << i52);
                i50 = i12;
            }
            int i53 = i50 + 1;
            int iCharAt7 = strA.charAt(i50);
            if (iCharAt7 >= 55296) {
                int i54 = iCharAt7 & 8191;
                int i55 = 13;
                while (true) {
                    i11 = i53 + 1;
                    cCharAt3 = strA.charAt(i53);
                    if (cCharAt3 < '\ud800') {
                        break;
                    }
                    i54 |= (cCharAt3 & '\u1fff') << i55;
                    i55 += 13;
                    i53 = i11;
                }
                iCharAt7 = i54 | (cCharAt3 << i55);
                i53 = i11;
            }
            int i56 = i53 + 1;
            int iCharAt8 = strA.charAt(i53);
            if (iCharAt8 >= 55296) {
                int i57 = iCharAt8 & 8191;
                int i58 = 13;
                while (true) {
                    i10 = i56 + 1;
                    cCharAt2 = strA.charAt(i56);
                    if (cCharAt2 < '\ud800') {
                        break;
                    }
                    i57 |= (cCharAt2 & '\u1fff') << i58;
                    i58 += 13;
                    i56 = i10;
                }
                iCharAt8 = i57 | (cCharAt2 << i58);
                i56 = i10;
            }
            int i59 = i56 + 1;
            int iCharAt9 = strA.charAt(i56);
            if (iCharAt9 >= 55296) {
                int i60 = iCharAt9 & 8191;
                int i61 = 13;
                while (true) {
                    i9 = i59 + 1;
                    cCharAt = strA.charAt(i59);
                    if (cCharAt < '\ud800') {
                        break;
                    }
                    i60 |= (cCharAt & '\u1fff') << i61;
                    i61 += 13;
                    i59 = i9;
                }
                iCharAt9 = i60 | (cCharAt << i61);
                i59 = i9;
            }
            int i62 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i63 = iCharAt7;
            i3 = iCharAt5;
            i4 = i63;
            i5 = iCharAt6;
            i6 = iCharAt9;
            i7 = i62;
            iArr = iArr2;
            i8 = iCharAt3;
            i35 = i59;
        }
        Unsafe unsafe = j;
        Object[] objArrB = zzrzVar.b();
        Class<?> cls2 = zzrzVar.zza().getClass();
        int i64 = i6 + i4;
        int i65 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i65];
        int i66 = i6;
        int i67 = i64;
        int i68 = 0;
        int i69 = 0;
        while (i35 < length) {
            int i70 = i35 + 1;
            int iCharAt10 = strA.charAt(i35);
            if (iCharAt10 >= c2) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i32 = i72 + 1;
                    cCharAt12 = strA.charAt(i72);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i71 |= (cCharAt12 & '\u1fff') << i73;
                    i73 += 13;
                    i72 = i32;
                }
                iCharAt10 = i71 | (cCharAt12 << i73);
                i17 = i32;
            } else {
                i17 = i70;
            }
            int i74 = i17 + 1;
            int iCharAt11 = strA.charAt(i17);
            if (iCharAt11 >= c2) {
                int i75 = iCharAt11 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i31 = i76 + 1;
                    cCharAt11 = strA.charAt(i76);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i75 |= (cCharAt11 & '\u1fff') << i77;
                    i77 += 13;
                    i76 = i31;
                }
                iCharAt11 = i75 | (cCharAt11 << i77);
                i18 = i31;
            } else {
                i18 = i74;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i68] = i69;
                i68++;
            }
            int i78 = iCharAt11 & 255;
            zzrz zzrzVar2 = zzrzVar;
            int i79 = iCharAt11 & 2048;
            if (i78 >= 51) {
                int i80 = i18 + 1;
                int iCharAt12 = strA.charAt(i18);
                char c3 = '\ud800';
                if (iCharAt12 >= 55296) {
                    int i81 = iCharAt12 & 8191;
                    int i82 = i80;
                    int i83 = 13;
                    while (true) {
                        i30 = i82 + 1;
                        cCharAt10 = strA.charAt(i82);
                        if (cCharAt10 < c3) {
                            break;
                        }
                        i81 |= (cCharAt10 & '\u1fff') << i83;
                        i83 += 13;
                        i82 = i30;
                        c3 = '\ud800';
                    }
                    iCharAt12 = i81 | (cCharAt10 << i83);
                    i27 = i30;
                } else {
                    i27 = i80;
                }
                int i84 = i27;
                int i85 = i78 - 51;
                i19 = length;
                if (i85 == 9 || i85 == 17) {
                    i28 = i7 + 1;
                    int i86 = i69 / 3;
                    objArr[i86 + i86 + 1] = objArrB[i7];
                } else {
                    if (i85 != 12) {
                        i29 = i79;
                    } else if (zzrzVar2.m() == 1 || i79 != 0) {
                        i28 = i7 + 1;
                        int i87 = i69 / 3;
                        objArr[i87 + i87 + 1] = objArrB[i7];
                    } else {
                        i29 = 0;
                    }
                    int i88 = iCharAt12 + iCharAt12;
                    obj = objArrB[i88];
                    int i89 = i29;
                    if (obj instanceof Field) {
                        fieldX2 = x(cls2, (String) obj);
                        objArrB[i88] = fieldX2;
                    } else {
                        fieldX2 = (Field) obj;
                    }
                    int i90 = i8;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX2);
                    int i91 = i88 + 1;
                    obj2 = objArrB[i91];
                    i20 = i90;
                    if (obj2 instanceof Field) {
                        fieldX3 = x(cls2, (String) obj2);
                        objArrB[i91] = fieldX3;
                    } else {
                        fieldX3 = (Field) obj2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldX3);
                    str = strA;
                    i23 = i89;
                    i18 = i84;
                    i22 = 0;
                    c = '\ud800';
                }
                i7 = i28;
                i29 = i79;
                int i882 = iCharAt12 + iCharAt12;
                obj = objArrB[i882];
                int i892 = i29;
                if (obj instanceof Field) {
                }
                int i902 = i8;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX2);
                int i912 = i882 + 1;
                obj2 = objArrB[i912];
                i20 = i902;
                if (obj2 instanceof Field) {
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldX3);
                str = strA;
                i23 = i892;
                i18 = i84;
                i22 = 0;
                c = '\ud800';
            } else {
                i19 = length;
                i20 = i8;
                int i92 = i7 + 1;
                Field fieldX4 = x(cls2, (String) objArrB[i7]);
                if (i78 == 9 || i78 == 17) {
                    i21 = i92;
                    int i93 = i69 / 3;
                    objArr[i93 + i93 + 1] = fieldX4.getType();
                } else {
                    if (i78 == 27) {
                        i25 = i92;
                        i26 = 1;
                        i7 += 2;
                    } else if (i78 == 49) {
                        i7 += 2;
                        i25 = i92;
                        i26 = 1;
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        if (zzrzVar2.m() == 1 || i79 != 0) {
                            i7 += 2;
                            int i94 = i69 / 3;
                            objArr[i94 + i94 + 1] = objArrB[i92];
                            str = strA;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX4);
                            if ((iCharAt11 & 4096) != 0 || i78 > 17) {
                                c = '\ud800';
                                iObjectFieldOffset2 = 1048575;
                                i22 = 0;
                            } else {
                                int i95 = i18 + 1;
                                int iCharAt13 = str.charAt(i18);
                                if (iCharAt13 >= 55296) {
                                    int i96 = iCharAt13 & 8191;
                                    int i97 = 13;
                                    while (true) {
                                        i24 = i95 + 1;
                                        cCharAt9 = str.charAt(i95);
                                        if (cCharAt9 < '\ud800') {
                                            break;
                                        }
                                        i96 |= (cCharAt9 & '\u1fff') << i97;
                                        i97 += 13;
                                        i95 = i24;
                                    }
                                    iCharAt13 = i96 | (cCharAt9 << i97);
                                } else {
                                    i24 = i95;
                                }
                                int i98 = i20 + i20 + (iCharAt13 / 32);
                                Object obj3 = objArrB[i98];
                                if (obj3 instanceof Field) {
                                    fieldX = (Field) obj3;
                                } else {
                                    fieldX = x(cls2, (String) obj3);
                                    objArrB[i98] = fieldX;
                                }
                                int i99 = iCharAt13;
                                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldX);
                                i22 = i99 % 32;
                                i18 = i24;
                                c = '\ud800';
                                iObjectFieldOffset2 = iObjectFieldOffset3;
                            }
                            if (i78 >= 18 && i78 <= 49) {
                                iArr[i67] = iObjectFieldOffset;
                                i67++;
                            }
                            i23 = i79;
                        } else {
                            str = strA;
                            i7 = i92;
                            i79 = 0;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX4);
                            if ((iCharAt11 & 4096) != 0) {
                                c = '\ud800';
                                iObjectFieldOffset2 = 1048575;
                                i22 = 0;
                                if (i78 >= 18) {
                                    iArr[i67] = iObjectFieldOffset;
                                    i67++;
                                }
                                i23 = i79;
                            }
                        }
                    } else if (i78 == 50) {
                        int i100 = i7 + 2;
                        int i101 = i66 + 1;
                        iArr[i66] = i69;
                        int i102 = i69 / 3;
                        int i103 = i102 + i102;
                        objArr[i103] = objArrB[i92];
                        if (i79 != 0) {
                            objArr[i103 + 1] = objArrB[i100];
                            i7 += 3;
                            str = strA;
                            i66 = i101;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        } else {
                            i7 = i100;
                            i66 = i101;
                            i79 = 0;
                            str = strA;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        }
                    } else {
                        i21 = i92;
                    }
                    int i104 = i69 / 3;
                    objArr[i104 + i104 + i26] = objArrB[i25];
                    str = strA;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX4);
                    if ((iCharAt11 & 4096) != 0) {
                    }
                }
                str = strA;
                i7 = i21;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX4);
                if ((iCharAt11 & 4096) != 0) {
                }
            }
            int i105 = i69 + 1;
            iArr3[i69] = iCharAt10;
            int i106 = i69 + 2;
            iArr3[i105] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i23 != 0 ? Integer.MIN_VALUE : 0) | (i78 << 20) | iObjectFieldOffset;
            i69 += 3;
            iArr3[i106] = (i22 << 20) | iObjectFieldOffset2;
            i35 = i18;
            strA = str;
            c2 = c;
            zzrzVar = zzrzVar2;
            length = i19;
            i8 = i20;
        }
        return new zzrt(iArr3, objArr, i3, i5, zzrzVar.zza(), false, iArr, i6, i64, zzrvVar, zzrcVar, zzspVar, zzqbVar, zzrlVar);
    }

    public static double o(Object obj, long j2) {
        return ((Double) zzsw.k(obj, j2)).doubleValue();
    }

    public static float p(Object obj, long j2) {
        return ((Float) zzsw.k(obj, j2)).floatValue();
    }

    public static int q(Object obj, long j2) {
        return ((Integer) zzsw.k(obj, j2)).intValue();
    }

    public static int s(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long u(Object obj, long j2) {
        return ((Long) zzsw.k(obj, j2)).longValue();
    }

    public static Field x(Class cls, String str) {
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

    public final void A(Object obj, int i2) {
        int iR = r(i2);
        long j2 = 1048575 & iR;
        if (j2 == 1048575) {
            return;
        }
        zzsw.v(obj, j2, (1 << (iR >>> 20)) | zzsw.h(obj, j2));
    }

    public final void B(Object obj, int i2, int i3) {
        zzsw.v(obj, r(i3) & 1048575, i2);
    }

    public final boolean C(Object obj, Object obj2, int i2) {
        return D(obj, i2) == D(obj2, i2);
    }

    public final boolean D(Object obj, int i2) {
        int iR = r(i2);
        long j2 = iR & 1048575;
        if (j2 != 1048575) {
            return ((1 << (iR >>> 20)) & zzsw.h(obj, j2)) != 0;
        }
        int iT = t(i2);
        long j3 = iT & 1048575;
        switch (s(iT)) {
            case 0:
                return Double.doubleToRawLongBits(zzsw.f(obj, j3)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzsw.g(obj, j3)) != 0;
            case 2:
                return zzsw.i(obj, j3) != 0;
            case 3:
                return zzsw.i(obj, j3) != 0;
            case 4:
                return zzsw.h(obj, j3) != 0;
            case 5:
                return zzsw.i(obj, j3) != 0;
            case 6:
                return zzsw.h(obj, j3) != 0;
            case 7:
                return zzsw.B(obj, j3);
            case 8:
                Object objK = zzsw.k(obj, j3);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof zzpm) {
                    return !zzpm.b.equals(objK);
                }
                s72.a();
                return false;
            case 9:
                return zzsw.k(obj, j3) != null;
            case 10:
                return !zzpm.b.equals(zzsw.k(obj, j3));
            case 11:
                return zzsw.h(obj, j3) != 0;
            case 12:
                return zzsw.h(obj, j3) != 0;
            case 13:
                return zzsw.h(obj, j3) != 0;
            case 14:
                return zzsw.i(obj, j3) != 0;
            case 15:
                return zzsw.h(obj, j3) != 0;
            case 16:
                return zzsw.i(obj, j3) != 0;
            case 17:
                return zzsw.k(obj, j3) != null;
            default:
                s72.a();
                return false;
        }
    }

    public final boolean E(Object obj, int i2, int i3, int i4, int i5) {
        return i3 == 1048575 ? D(obj, i2) : (i4 & i5) != 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final int a(Object obj) {
        int i2;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i4 >= iArr.length) {
                int iHashCode = (i5 * 53) + ((zzqm) obj).zzc.hashCode();
                return this.d ? (iHashCode * 53) + ((zzqk) obj).zzb.a.hashCode() : iHashCode;
            }
            int iT = t(i4);
            int i6 = 1048575 & iT;
            int iS = s(iT);
            int i7 = iArr[i4];
            long j2 = i6;
            int iHashCode2 = 37;
            switch (iS) {
                case 0:
                    i2 = i5 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzsw.f(obj, j2));
                    Charset charset = zzqs.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 1:
                    i2 = i5 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzsw.g(obj, j2));
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 2:
                    i2 = i5 * 53;
                    jDoubleToLongBits = zzsw.i(obj, j2);
                    Charset charset2 = zzqs.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 3:
                    i2 = i5 * 53;
                    jDoubleToLongBits = zzsw.i(obj, j2);
                    Charset charset3 = zzqs.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 4:
                    i2 = i5 * 53;
                    iFloatToIntBits = zzsw.h(obj, j2);
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 5:
                    i2 = i5 * 53;
                    jDoubleToLongBits = zzsw.i(obj, j2);
                    Charset charset4 = zzqs.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 6:
                    i2 = i5 * 53;
                    iFloatToIntBits = zzsw.h(obj, j2);
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 7:
                    i2 = i5 * 53;
                    iFloatToIntBits = zzqs.a(zzsw.B(obj, j2));
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 8:
                    i2 = i5 * 53;
                    iFloatToIntBits = ((String) zzsw.k(obj, j2)).hashCode();
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 9:
                    i3 = i5 * 53;
                    Object objK = zzsw.k(obj, j2);
                    if (objK != null) {
                        iHashCode2 = objK.hashCode();
                    }
                    i5 = i3 + iHashCode2;
                    break;
                case 10:
                    i2 = i5 * 53;
                    iFloatToIntBits = zzsw.k(obj, j2).hashCode();
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 11:
                    i2 = i5 * 53;
                    iFloatToIntBits = zzsw.h(obj, j2);
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 12:
                    i2 = i5 * 53;
                    iFloatToIntBits = zzsw.h(obj, j2);
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 13:
                    i2 = i5 * 53;
                    iFloatToIntBits = zzsw.h(obj, j2);
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 14:
                    i2 = i5 * 53;
                    jDoubleToLongBits = zzsw.i(obj, j2);
                    Charset charset5 = zzqs.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 15:
                    i2 = i5 * 53;
                    iFloatToIntBits = zzsw.h(obj, j2);
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 16:
                    i2 = i5 * 53;
                    jDoubleToLongBits = zzsw.i(obj, j2);
                    Charset charset6 = zzqs.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 17:
                    i3 = i5 * 53;
                    Object objK2 = zzsw.k(obj, j2);
                    if (objK2 != null) {
                        iHashCode2 = objK2.hashCode();
                    }
                    i5 = i3 + iHashCode2;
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
                    i2 = i5 * 53;
                    iFloatToIntBits = zzsw.k(obj, j2).hashCode();
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 50:
                    i2 = i5 * 53;
                    iFloatToIntBits = zzsw.k(obj, j2).hashCode();
                    i5 = i2 + iFloatToIntBits;
                    break;
                case 51:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(o(obj, j2));
                        Charset charset7 = zzqs.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 52:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = Float.floatToIntBits(p(obj, j2));
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 53:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        jDoubleToLongBits = u(obj, j2);
                        Charset charset8 = zzqs.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 54:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        jDoubleToLongBits = u(obj, j2);
                        Charset charset9 = zzqs.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 55:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = q(obj, j2);
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 56:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        jDoubleToLongBits = u(obj, j2);
                        Charset charset10 = zzqs.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 57:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = q(obj, j2);
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 58:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = zzqs.a(k(obj, j2));
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 59:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = ((String) zzsw.k(obj, j2)).hashCode();
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 60:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = zzsw.k(obj, j2).hashCode();
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 61:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = zzsw.k(obj, j2).hashCode();
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 62:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = q(obj, j2);
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 63:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = q(obj, j2);
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 64:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = q(obj, j2);
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 65:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        jDoubleToLongBits = u(obj, j2);
                        Charset charset11 = zzqs.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 66:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = q(obj, j2);
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 67:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        jDoubleToLongBits = u(obj, j2);
                        Charset charset12 = zzqs.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
                case 68:
                    if (!j(obj, i7, i4)) {
                        break;
                    } else {
                        i2 = i5 * 53;
                        iFloatToIntBits = zzsw.k(obj, j2).hashCode();
                        i5 = i2 + iFloatToIntBits;
                        break;
                    }
            }
            i4 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01df  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(Object obj) {
        int i2;
        int iD;
        int iD2;
        int iE;
        int iD3;
        int iD4;
        int iD5;
        int iF;
        int iD6;
        int iN;
        int size;
        int iR;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iE2;
        int iK;
        int iD13;
        int iD14;
        int iF2;
        int iD15;
        int iD16;
        int iD17;
        int iF3;
        int iD18;
        zzrt<T> zzrtVar = this;
        Object obj2 = obj;
        Unsafe unsafe = j;
        int i3 = 0;
        int i4 = 0;
        int iD19 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = zzrtVar.a;
            if (i3 >= iArr.length) {
                int iA = iD19 + ((zzqm) obj).zzc.a();
                if (!zzrtVar.d) {
                    return iA;
                }
                zzsi zzsiVar = ((zzqk) obj).zzb.a;
                int iD20 = zzsiVar.d();
                int iC = 0;
                for (int i6 = 0; i6 < iD20; i6++) {
                    Map.Entry entryH = zzsiVar.h(i6);
                    iC += zzqf.c((zzqe) ((zzse) entryH).d(), entryH.getValue());
                }
                for (Map.Entry entry : zzsiVar.e()) {
                    iC += zzqf.c((zzqe) entry.getKey(), entry.getValue());
                }
                return iA + iC;
            }
            int iT = zzrtVar.t(i3);
            int iS = s(iT);
            int i7 = iArr[i3];
            int i8 = iArr[i3 + 2];
            int i9 = i8 & 1048575;
            if (iS <= 17) {
                if (i9 != i5) {
                    i4 = i9 == 1048575 ? 0 : unsafe.getInt(obj2, i9);
                    i5 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            int i10 = iT & 1048575;
            if (iS >= zzqg.K.zza()) {
                zzqg.X.zza();
            }
            long j2 = i10;
            switch (iS) {
                case 0:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        iD19 += zzpv.d(i7 << 3) + 8;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        iD = zzpv.d(i7 << 3);
                        iD4 = iD + 4;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 2:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        long j3 = unsafe.getLong(obj2, j2);
                        iD2 = zzpv.d(i7 << 3);
                        iE = zzpv.e(j3);
                        iD4 = iD2 + iE;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 3:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        long j4 = unsafe.getLong(obj2, j2);
                        iD2 = zzpv.d(i7 << 3);
                        iE = zzpv.e(j4);
                        iD4 = iD2 + iE;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 4:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        long j5 = unsafe.getInt(obj2, j2);
                        iD2 = zzpv.d(i7 << 3);
                        iE = zzpv.e(j5);
                        iD4 = iD2 + iE;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 5:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        iD3 = zzpv.d(i7 << 3);
                        iD4 = iD3 + 8;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 6:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        iD = zzpv.d(i7 << 3);
                        iD4 = iD + 4;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 7:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        iD4 = zzpv.d(i7 << 3) + 1;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 8:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj2, j2);
                        if (object instanceof zzpm) {
                            iD5 = zzpv.d(i11);
                            iF = ((zzpm) object).f();
                            iD6 = zzpv.d(iF);
                            iD4 = iD5 + iD6 + iF;
                            iD19 += iD4;
                        } else {
                            iD2 = zzpv.d(i11);
                            iE = zzpv.c((String) object);
                            iD4 = iD2 + iE;
                            iD19 += iD4;
                        }
                    }
                    zzrtVar = this;
                    break;
                case 9:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        iN = zzsc.n(i7, unsafe.getObject(obj2, j2), zzrtVar.v(i3));
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        zzpm zzpmVar = (zzpm) unsafe.getObject(obj2, j2);
                        iD5 = zzpv.d(i7 << 3);
                        iF = zzpmVar.f();
                        iD6 = zzpv.d(iF);
                        iD4 = iD5 + iD6 + iF;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 11:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        int i12 = unsafe.getInt(obj2, j2);
                        iD2 = zzpv.d(i7 << 3);
                        iE = zzpv.d(i12);
                        iD4 = iD2 + iE;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 12:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        long j6 = unsafe.getInt(obj2, j2);
                        iD2 = zzpv.d(i7 << 3);
                        iE = zzpv.e(j6);
                        iD4 = iD2 + iE;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 13:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        iD = zzpv.d(i7 << 3);
                        iD4 = iD + 4;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 14:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        iD3 = zzpv.d(i7 << 3);
                        iD4 = iD3 + 8;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 15:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        int i13 = unsafe.getInt(obj2, j2);
                        iD2 = zzpv.d(i7 << 3);
                        iE = zzpv.d((i13 >> 31) ^ (i13 + i13));
                        iD4 = iD2 + iE;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 16:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        long j7 = unsafe.getLong(obj2, j2);
                        iD2 = zzpv.d(i7 << 3);
                        iE = zzpv.e((j7 >> 63) ^ (j7 + j7));
                        iD4 = iD2 + iE;
                        iD19 += iD4;
                    }
                    zzrtVar = this;
                    break;
                case 17:
                    if (zzrtVar.E(obj2, i3, i5, i4, i2)) {
                        iN = zzsc.f(i7, (zzrq) unsafe.getObject(obj2, j2), zzrtVar.v(i3));
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    iN = zzsc.j(i7, (List) unsafe.getObject(obj2, j2), false);
                    iD19 += iN;
                    break;
                case 19:
                    iN = zzsc.h(i7, (List) unsafe.getObject(obj2, j2), false);
                    iD19 += iN;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar = zzsc.a;
                    iD8 = list.size() == 0 ? 0 : zzsc.m(list) + (list.size() * zzpv.d(i7 << 3));
                    iD19 += iD8;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar2 = zzsc.a;
                    size = list2.size();
                    if (size != 0) {
                        iR = zzsc.r(list2);
                        iD7 = zzpv.d(i7 << 3);
                        iE2 = size * iD7;
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    }
                    iD19 += iN;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar3 = zzsc.a;
                    size = list3.size();
                    if (size != 0) {
                        iR = zzsc.l(list3);
                        iD7 = zzpv.d(i7 << 3);
                        iE2 = size * iD7;
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    }
                    iD19 += iN;
                case 23:
                    iN = zzsc.j(i7, (List) unsafe.getObject(obj2, j2), false);
                    iD19 += iN;
                    break;
                case 24:
                    iN = zzsc.h(i7, (List) unsafe.getObject(obj2, j2), false);
                    iD19 += iN;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar4 = zzsc.a;
                    int size2 = list4.size();
                    iN = size2 == 0 ? 0 : size2 * (zzpv.d(i7 << 3) + 1);
                    iD19 += iN;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar5 = zzsc.a;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        iD8 = zzpv.d(i7 << 3) * size3;
                        if (list5 instanceof zzrb) {
                            zzrb zzrbVar = (zzrb) list5;
                            for (int i14 = 0; i14 < size3; i14++) {
                                Object objZza = zzrbVar.zza();
                                if (objZza instanceof zzpm) {
                                    int iF4 = ((zzpm) objZza).f();
                                    iD8 += zzpv.d(iF4) + iF4;
                                } else {
                                    iD8 += zzpv.c((String) objZza);
                                }
                            }
                        } else {
                            for (int i15 = 0; i15 < size3; i15++) {
                                Object obj3 = list5.get(i15);
                                if (obj3 instanceof zzpm) {
                                    int iF5 = ((zzpm) obj3).f();
                                    iD8 += zzpv.d(iF5) + iF5;
                                } else {
                                    iD8 += zzpv.c((String) obj3);
                                }
                            }
                        }
                    }
                    iD19 += iD8;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj2, j2);
                    zzsa zzsaVarV = zzrtVar.v(i3);
                    zzsp zzspVar6 = zzsc.a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iD9 = 0;
                    } else {
                        iD9 = zzpv.d(i7 << 3) * size4;
                        for (int i16 = 0; i16 < size4; i16++) {
                            Object obj4 = list6.get(i16);
                            if (obj4 instanceof zzra) {
                                iD10 = ((zzra) obj4).a();
                                iD11 = zzpv.d(iD10);
                            } else {
                                iD10 = ((zzpa) obj4).d(zzsaVarV);
                                iD11 = zzpv.d(iD10);
                            }
                            iD9 += iD11 + iD10;
                        }
                    }
                    iD19 += iD9;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar7 = zzsc.a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iD12 = 0;
                    } else {
                        iD12 = size5 * zzpv.d(i7 << 3);
                        for (int i17 = 0; i17 < list7.size(); i17++) {
                            int iF6 = ((zzpm) list7.get(i17)).f();
                            iD12 += zzpv.d(iF6) + iF6;
                        }
                    }
                    iD19 += iD12;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar8 = zzsc.a;
                    size = list8.size();
                    if (size != 0) {
                        iR = zzsc.q(list8);
                        iD7 = zzpv.d(i7 << 3);
                        iE2 = size * iD7;
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    }
                    iD19 += iN;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar9 = zzsc.a;
                    size = list9.size();
                    if (size != 0) {
                        iR = zzsc.g(list9);
                        iD7 = zzpv.d(i7 << 3);
                        iE2 = size * iD7;
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    }
                    iD19 += iN;
                case 31:
                    iN = zzsc.h(i7, (List) unsafe.getObject(obj2, j2), false);
                    iD19 += iN;
                    break;
                case 32:
                    iN = zzsc.j(i7, (List) unsafe.getObject(obj2, j2), false);
                    iD19 += iN;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar10 = zzsc.a;
                    size = list10.size();
                    if (size != 0) {
                        iR = zzsc.o(list10);
                        iD7 = zzpv.d(i7 << 3);
                        iE2 = size * iD7;
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    }
                    iD19 += iN;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar11 = zzsc.a;
                    size = list11.size();
                    if (size != 0) {
                        iR = zzsc.p(list11);
                        iD7 = zzpv.d(i7 << 3);
                        iE2 = size * iD7;
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    }
                    iD19 += iN;
                case 35:
                    iK = zzsc.k((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    iK = zzsc.i((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    iK = zzsc.m((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    iK = zzsc.r((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    iK = zzsc.l((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    iK = zzsc.k((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    iK = zzsc.i((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list12 = (List) unsafe.getObject(obj2, j2);
                    zzsp zzspVar12 = zzsc.a;
                    iK = list12.size();
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    iK = zzsc.q((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    iK = zzsc.g((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    iK = zzsc.i((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    iK = zzsc.k((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    iK = zzsc.o((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    iK = zzsc.p((List) unsafe.getObject(obj2, j2));
                    if (iK > 0) {
                        iD13 = zzpv.d(i7 << 3);
                        iD14 = zzpv.d(iK);
                        iD12 = iD13 + iD14 + iK;
                        iD19 += iD12;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list13 = (List) unsafe.getObject(obj2, j2);
                    zzsa zzsaVarV2 = zzrtVar.v(i3);
                    zzsp zzspVar13 = zzsc.a;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iF2 = 0;
                    } else {
                        iF2 = 0;
                        for (int i18 = 0; i18 < size6; i18++) {
                            iF2 += zzsc.f(i7, (zzrq) list13.get(i18), zzsaVarV2);
                        }
                    }
                    iD19 += iF2;
                    break;
                case 50:
                    zzrk zzrkVar = (zzrk) unsafe.getObject(obj2, j2);
                    zzrj zzrjVar = (zzrj) zzrtVar.w(i3);
                    if (!zzrkVar.isEmpty()) {
                        iD8 = 0;
                        for (Map.Entry entry2 : zzrkVar.entrySet()) {
                            iD8 += zzrjVar.a(i7, entry2.getKey(), entry2.getValue());
                        }
                    }
                    iD19 += iD8;
                    break;
                case 51:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        iD15 = zzpv.d(i7 << 3);
                        iN = iD15 + 8;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        iD16 = zzpv.d(i7 << 3);
                        iN = iD16 + 4;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        long jU = u(obj2, j2);
                        iR = zzpv.d(i7 << 3);
                        iE2 = zzpv.e(jU);
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        long jU2 = u(obj2, j2);
                        iR = zzpv.d(i7 << 3);
                        iE2 = zzpv.e(jU2);
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        long jQ = q(obj2, j2);
                        iR = zzpv.d(i7 << 3);
                        iE2 = zzpv.e(jQ);
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        iD15 = zzpv.d(i7 << 3);
                        iN = iD15 + 8;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        iD16 = zzpv.d(i7 << 3);
                        iN = iD16 + 4;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        iN = zzpv.d(i7 << 3) + 1;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzrtVar.j(obj2, i7, i3)) {
                        break;
                    } else {
                        int i19 = i7 << 3;
                        Object object2 = unsafe.getObject(obj2, j2);
                        if (object2 instanceof zzpm) {
                            iD17 = zzpv.d(i19);
                            iF3 = ((zzpm) object2).f();
                            iD18 = zzpv.d(iF3);
                            iN = iD17 + iD18 + iF3;
                            iD19 += iN;
                            break;
                        } else {
                            iR = zzpv.d(i19);
                            iE2 = zzpv.c((String) object2);
                            iN = iR + iE2;
                            iD19 += iN;
                        }
                    }
                case 60:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        iN = zzsc.n(i7, unsafe.getObject(obj2, j2), zzrtVar.v(i3));
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        zzpm zzpmVar2 = (zzpm) unsafe.getObject(obj2, j2);
                        iD17 = zzpv.d(i7 << 3);
                        iF3 = zzpmVar2.f();
                        iD18 = zzpv.d(iF3);
                        iN = iD17 + iD18 + iF3;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        int iQ = q(obj2, j2);
                        iR = zzpv.d(i7 << 3);
                        iE2 = zzpv.d(iQ);
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        long jQ2 = q(obj2, j2);
                        iR = zzpv.d(i7 << 3);
                        iE2 = zzpv.e(jQ2);
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        iD16 = zzpv.d(i7 << 3);
                        iN = iD16 + 4;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        iD15 = zzpv.d(i7 << 3);
                        iN = iD15 + 8;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        int iQ2 = q(obj2, j2);
                        iR = zzpv.d(i7 << 3);
                        iE2 = zzpv.d((iQ2 >> 31) ^ (iQ2 + iQ2));
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        long jU3 = u(obj2, j2);
                        iR = zzpv.d(i7 << 3);
                        iE2 = zzpv.e((jU3 >> 63) ^ (jU3 + jU3));
                        iN = iR + iE2;
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzrtVar.j(obj2, i7, i3)) {
                        iN = zzsc.f(i7, (zzrq) unsafe.getObject(obj2, j2), zzrtVar.v(i3));
                        iD19 += iN;
                        break;
                    } else {
                        break;
                    }
            }
            i3 += 3;
            obj2 = obj;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final boolean c(Object obj, Object obj2) {
        boolean zE;
        for (int i2 = 0; i2 < this.a.length; i2 += 3) {
            int iT = t(i2);
            long j2 = iT & 1048575;
            switch (s(iT)) {
                case 0:
                    if (!C(obj, obj2, i2) || Double.doubleToLongBits(zzsw.f(obj, j2)) != Double.doubleToLongBits(zzsw.f(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!C(obj, obj2, i2) || Float.floatToIntBits(zzsw.g(obj, j2)) != Float.floatToIntBits(zzsw.g(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!C(obj, obj2, i2) || zzsw.i(obj, j2) != zzsw.i(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!C(obj, obj2, i2) || zzsw.i(obj, j2) != zzsw.i(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!C(obj, obj2, i2) || zzsw.h(obj, j2) != zzsw.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!C(obj, obj2, i2) || zzsw.i(obj, j2) != zzsw.i(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!C(obj, obj2, i2) || zzsw.h(obj, j2) != zzsw.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!C(obj, obj2, i2) || zzsw.B(obj, j2) != zzsw.B(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!C(obj, obj2, i2) || !zzsc.e(zzsw.k(obj, j2), zzsw.k(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!C(obj, obj2, i2) || !zzsc.e(zzsw.k(obj, j2), zzsw.k(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!C(obj, obj2, i2) || !zzsc.e(zzsw.k(obj, j2), zzsw.k(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!C(obj, obj2, i2) || zzsw.h(obj, j2) != zzsw.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!C(obj, obj2, i2) || zzsw.h(obj, j2) != zzsw.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!C(obj, obj2, i2) || zzsw.h(obj, j2) != zzsw.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!C(obj, obj2, i2) || zzsw.i(obj, j2) != zzsw.i(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!C(obj, obj2, i2) || zzsw.h(obj, j2) != zzsw.h(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!C(obj, obj2, i2) || zzsw.i(obj, j2) != zzsw.i(obj2, j2)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!C(obj, obj2, i2) || !zzsc.e(zzsw.k(obj, j2), zzsw.k(obj2, j2))) {
                        return false;
                    }
                    continue;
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
                    zE = zzsc.e(zzsw.k(obj, j2), zzsw.k(obj2, j2));
                    break;
                case 50:
                    zE = zzsc.e(zzsw.k(obj, j2), zzsw.k(obj2, j2));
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
                    long jR = r(i2) & 1048575;
                    if (zzsw.h(obj, jR) != zzsw.h(obj2, jR) || !zzsc.e(zzsw.k(obj, j2), zzsw.k(obj2, j2))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zE) {
                return false;
            }
        }
        if (!((zzqm) obj).zzc.equals(((zzqm) obj2).zzc)) {
            return false;
        }
        if (this.d) {
            return ((zzqk) obj).zzb.equals(((zzqk) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Object obj) {
        if (i(obj)) {
            if (obj instanceof zzqm) {
                zzqm zzqmVar = (zzqm) obj;
                zzqmVar.e(Integer.MAX_VALUE);
                zzqmVar.zza = 0;
                zzqmVar.x();
            }
            int[] iArr = this.a;
            for (int i2 = 0; i2 < iArr.length; i2 += 3) {
                int iT = t(i2);
                int i3 = 1048575 & iT;
                int iS = s(iT);
                long j2 = i3;
                if (iS != 9) {
                    if (iS != 60 && iS != 68) {
                        switch (iS) {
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
                                ((zzqr) zzsw.k(obj, j2)).l();
                                break;
                            case 50:
                                Unsafe unsafe = j;
                                Object object = unsafe.getObject(obj, j2);
                                if (object != null) {
                                    ((zzrk) object).g();
                                    unsafe.putObject(obj, j2, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (j(obj, iArr[i2], i2)) {
                        v(i2).d(j.getObject(obj, j2));
                    }
                } else if (D(obj, i2)) {
                    v(i2).d(j.getObject(obj, j2));
                }
            }
            this.g.a(obj);
            if (this.d) {
                this.h.a(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final void e(Object obj, Object obj2) {
        if (!i(obj)) {
            kn.a("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                zzsc.u(this.g, obj, obj2);
                if (this.d) {
                    zzsc.t(this.h, obj, obj2);
                    return;
                }
                return;
            }
            int iT = t(i2);
            int i3 = 1048575 & iT;
            int iS = s(iT);
            int i4 = iArr[i2];
            long j2 = i3;
            switch (iS) {
                case 0:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.t(obj, j2, zzsw.f(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 1:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.u(obj, j2, zzsw.g(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 2:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.w(obj, j2, zzsw.i(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 3:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.w(obj, j2, zzsw.i(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 4:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.v(obj, j2, zzsw.h(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 5:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.w(obj, j2, zzsw.i(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 6:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.v(obj, j2, zzsw.h(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 7:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.r(obj, j2, zzsw.B(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 8:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.x(obj, j2, zzsw.k(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 9:
                    y(obj, obj2, i2);
                    break;
                case 10:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.x(obj, j2, zzsw.k(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 11:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.v(obj, j2, zzsw.h(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 12:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.v(obj, j2, zzsw.h(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 13:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.v(obj, j2, zzsw.h(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 14:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.w(obj, j2, zzsw.i(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 15:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.v(obj, j2, zzsw.h(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 16:
                    if (!D(obj2, i2)) {
                        break;
                    } else {
                        zzsw.w(obj, j2, zzsw.i(obj2, j2));
                        A(obj, i2);
                        break;
                    }
                case 17:
                    y(obj, obj2, i2);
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
                    zzqr zzqrVarJ = (zzqr) zzsw.k(obj, j2);
                    zzqr zzqrVar = (zzqr) zzsw.k(obj2, j2);
                    int size = zzqrVarJ.size();
                    int size2 = zzqrVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzqrVarJ.m()) {
                            zzqrVarJ = zzqrVarJ.j(size2 + size);
                        }
                        zzqrVarJ.addAll(zzqrVar);
                    }
                    if (size > 0) {
                        zzqrVar = zzqrVarJ;
                    }
                    zzsw.x(obj, j2, zzqrVar);
                    break;
                case 50:
                    zzsp zzspVar = zzsc.a;
                    zzrk zzrkVarF = (zzrk) zzsw.k(obj, j2);
                    zzrk zzrkVar = (zzrk) zzsw.k(obj2, j2);
                    if (!zzrkVar.isEmpty()) {
                        if (!zzrkVarF.i()) {
                            zzrkVarF = zzrkVarF.f();
                        }
                        zzrkVarF.h(zzrkVar);
                    }
                    zzsw.x(obj, j2, zzrkVarF);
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
                    if (!j(obj2, i4, i2)) {
                        break;
                    } else {
                        zzsw.x(obj, j2, zzsw.k(obj2, j2));
                        B(obj, i4, i2);
                        break;
                    }
                case 60:
                    z(obj, obj2, i2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!j(obj2, i4, i2)) {
                        break;
                    } else {
                        zzsw.x(obj, j2, zzsw.k(obj2, j2));
                        B(obj, i4, i2);
                        break;
                    }
                case 68:
                    z(obj, obj2, i2);
                    break;
            }
            i2 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, zztb zztbVar) {
        Map.Entry entry;
        int i2;
        int i3;
        zzrt<T> zzrtVar = this;
        if (zzrtVar.d) {
            zzqf zzqfVar = ((zzqk) obj).zzb;
            entry = !zzqfVar.a.isEmpty() ? (Map.Entry) zzqfVar.f().next() : null;
        }
        int[] iArr = zzrtVar.a;
        Unsafe unsafe = j;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < iArr.length) {
            int iT = zzrtVar.t(i6);
            int iS = s(iT);
            int i8 = iArr[i6];
            if (iS <= 17) {
                int i9 = iArr[i6 + 2];
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i2 = iT;
                i3 = 1 << (i9 >>> 20);
            } else {
                i2 = iT;
                i3 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j2 = i2 & i4;
            switch (iS) {
                case 0:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.d(i8, zzsw.f(obj, j2));
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 1:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.x(i8, zzsw.g(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 2:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.k(i8, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 3:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.F(i8, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 4:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.q(i8, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 5:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.E(i8, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 6:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.i(i8, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 7:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.b(i8, zzsw.B(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 8:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        l(i8, unsafe.getObject(obj, j2), zztbVar);
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 9:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.I(i8, unsafe.getObject(obj, j2), zzrtVar.v(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 10:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.t(i8, (zzpm) unsafe.getObject(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 11:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.g(i8, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 12:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.o(i8, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 13:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.C(i8, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 14:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.s(i8, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 15:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.G(i8, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 16:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.y(i8, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 17:
                    if (zzrtVar.E(obj, i6, i5, i7, i3)) {
                        zztbVar.B(i8, unsafe.getObject(obj, j2), zzrtVar.v(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 18:
                    zzsc.w(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 19:
                    zzsc.A(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 20:
                    zzsc.C(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 21:
                    zzsc.d(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 22:
                    zzsc.B(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 23:
                    zzsc.z(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 24:
                    zzsc.y(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 25:
                    zzsc.v(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 26:
                    int i11 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j2);
                    zzsp zzspVar = zzsc.a;
                    if (list != null && !list.isEmpty()) {
                        zztbVar.w(i11, list);
                        break;
                    }
                    break;
                case 27:
                    int i12 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    zzsa zzsaVarV = zzrtVar.v(i6);
                    zzsp zzspVar2 = zzsc.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i13 = 0; i13 < list2.size(); i13++) {
                            ((zzpw) zztbVar).I(i12, list2.get(i13), zzsaVarV);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i14 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    zzsp zzspVar3 = zzsc.a;
                    if (list3 != null && !list3.isEmpty()) {
                        zztbVar.a(i14, list3);
                        break;
                    }
                    break;
                case 29:
                    zzsc.c(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 30:
                    zzsc.x(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 31:
                    zzsc.D(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 32:
                    zzsc.E(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 33:
                    zzsc.a(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 34:
                    zzsc.b(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                    zzrtVar = this;
                case 35:
                    zzsc.w(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 36:
                    zzsc.A(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 37:
                    zzsc.C(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 38:
                    zzsc.d(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 39:
                    zzsc.B(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 40:
                    zzsc.z(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 41:
                    zzsc.y(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 42:
                    zzsc.v(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 43:
                    zzsc.c(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 44:
                    zzsc.x(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 45:
                    zzsc.D(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 46:
                    zzsc.E(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 47:
                    zzsc.a(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 48:
                    zzsc.b(iArr[i6], (List) unsafe.getObject(obj, j2), zztbVar, true);
                    break;
                case 49:
                    int i15 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    zzsa zzsaVarV2 = zzrtVar.v(i6);
                    zzsp zzspVar4 = zzsc.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i16 = 0; i16 < list4.size(); i16++) {
                            ((zzpw) zztbVar).B(i15, list4.get(i16), zzsaVarV2);
                        }
                        break;
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j2);
                    if (object != null) {
                        zztbVar.H(i8, ((zzrj) zzrtVar.w(i6)).c(), (zzrk) object);
                        break;
                    }
                    break;
                case 51:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.d(i8, o(obj, j2));
                        break;
                    }
                    break;
                case 52:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.x(i8, p(obj, j2));
                        break;
                    }
                    break;
                case 53:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.k(i8, u(obj, j2));
                        break;
                    }
                    break;
                case 54:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.F(i8, u(obj, j2));
                        break;
                    }
                    break;
                case 55:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.q(i8, q(obj, j2));
                        break;
                    }
                    break;
                case 56:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.E(i8, u(obj, j2));
                        break;
                    }
                    break;
                case 57:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.i(i8, q(obj, j2));
                        break;
                    }
                    break;
                case 58:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.b(i8, k(obj, j2));
                        break;
                    }
                    break;
                case 59:
                    if (zzrtVar.j(obj, i8, i6)) {
                        l(i8, unsafe.getObject(obj, j2), zztbVar);
                        break;
                    }
                    break;
                case 60:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.I(i8, unsafe.getObject(obj, j2), zzrtVar.v(i6));
                        break;
                    }
                    break;
                case 61:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.t(i8, (zzpm) unsafe.getObject(obj, j2));
                        break;
                    }
                    break;
                case 62:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.g(i8, q(obj, j2));
                        break;
                    }
                    break;
                case 63:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.o(i8, q(obj, j2));
                        break;
                    }
                    break;
                case 64:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.C(i8, q(obj, j2));
                        break;
                    }
                    break;
                case 65:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.s(i8, u(obj, j2));
                        break;
                    }
                    break;
                case 66:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.G(i8, q(obj, j2));
                        break;
                    }
                    break;
                case 67:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.y(i8, u(obj, j2));
                        break;
                    }
                    break;
                case 68:
                    if (zzrtVar.j(obj, i8, i6)) {
                        zztbVar.B(i8, unsafe.getObject(obj, j2), zzrtVar.v(i6));
                        break;
                    }
                    break;
            }
            i6 += 3;
            i4 = 1048575;
            zzrtVar = this;
        }
        if (entry != null) {
            throw null;
        }
        zzsq zzsqVar = ((zzqm) obj).zzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(Object obj) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.f) {
            int[] iArr = this.e;
            int[] iArr2 = this.a;
            int i8 = iArr[i6];
            int i9 = iArr2[i8];
            int iT = t(i8);
            int i10 = iArr2[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i7) {
                if (i11 != 1048575) {
                    i5 = j.getInt(obj, i11);
                }
                i3 = i8;
                i4 = i5;
                i2 = i11;
            } else {
                int i13 = i5;
                i2 = i7;
                i3 = i8;
                i4 = i13;
            }
            if ((268435456 & iT) != 0 && !E(obj, i3, i2, i4, i12)) {
                return false;
            }
            int iS = s(iT);
            if (iS == 9 || iS == 17) {
                if (E(obj, i3, i2, i4, i12) && !h(obj, iT, v(i3))) {
                    return false;
                }
            } else if (iS == 27) {
                List list = (List) zzsw.k(obj, iT & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzsa zzsaVarV = v(i3);
                    for (int i14 = 0; i14 < list.size(); i14++) {
                        if (!zzsaVarV.g(list.get(i14))) {
                            return false;
                        }
                    }
                }
            } else if (iS == 60 || iS == 68) {
                if (j(obj, i9, i3) && !h(obj, iT, v(i3))) {
                    return false;
                }
            } else if (iS != 49) {
                if (iS != 50) {
                    continue;
                } else {
                    zzrk zzrkVar = (zzrk) zzsw.k(obj, iT & 1048575);
                    if (!zzrkVar.isEmpty() && ((zzrj) w(i3)).c().b.d() == zzta.MESSAGE) {
                        zzsa zzsaVarB = null;
                        for (Object obj2 : zzrkVar.values()) {
                            if (zzsaVarB == null) {
                                zzsaVarB = zzrx.a().b(obj2.getClass());
                            }
                            if (!zzsaVarB.g(obj2)) {
                                return false;
                            }
                        }
                    }
                }
            }
            i6++;
            i7 = i2;
            i5 = i4;
        }
        return !this.d || ((zzqk) obj).zzb.j();
    }

    public final boolean j(Object obj, int i2, int i3) {
        return zzsw.h(obj, (long) (r(i3) & 1048575)) == i2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final Object m() {
        return ((zzqm) this.c).n();
    }

    public final int r(int i2) {
        return this.a[i2 + 2];
    }

    public final int t(int i2) {
        return this.a[i2 + 1];
    }

    public final zzsa v(int i2) {
        Object[] objArr = this.b;
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzsa zzsaVar = (zzsa) objArr[i4];
        if (zzsaVar != null) {
            return zzsaVar;
        }
        zzsa zzsaVarB = zzrx.a().b((Class) objArr[i4 + 1]);
        objArr[i4] = zzsaVarB;
        return zzsaVarB;
    }

    public final Object w(int i2) {
        int i3 = i2 / 3;
        return this.b[i3 + i3];
    }

    public final void y(Object obj, Object obj2, int i2) {
        if (D(obj2, i2)) {
            int iT = t(i2) & 1048575;
            Unsafe unsafe = j;
            long j2 = iT;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                zh4.a(obj2, this.a[i2]);
                return;
            }
            zzsa zzsaVarV = v(i2);
            if (!D(obj, i2)) {
                if (i(object)) {
                    Object objM = zzsaVarV.m();
                    zzsaVarV.e(objM, object);
                    unsafe.putObject(obj, j2, objM);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                A(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!i(object2)) {
                Object objM2 = zzsaVarV.m();
                zzsaVarV.e(objM2, object2);
                unsafe.putObject(obj, j2, objM2);
                object2 = objM2;
            }
            zzsaVarV.e(object2, object);
        }
    }

    public final void z(Object obj, Object obj2, int i2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (j(obj2, i3, i2)) {
            int iT = t(i2) & 1048575;
            Unsafe unsafe = j;
            long j2 = iT;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                zh4.a(obj2, iArr[i2]);
                return;
            }
            zzsa zzsaVarV = v(i2);
            if (!j(obj, i3, i2)) {
                if (i(object)) {
                    Object objM = zzsaVarV.m();
                    zzsaVarV.e(objM, object);
                    unsafe.putObject(obj, j2, objM);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                B(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!i(object2)) {
                Object objM2 = zzsaVarV.m();
                zzsaVarV.e(objM2, object2);
                unsafe.putObject(obj, j2, objM2);
                object2 = objM2;
            }
            zzsaVarV.e(object2, object);
        }
    }
}
