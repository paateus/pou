package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.ArrayDecoders;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.Internal;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.MapEntryLite;
import com.google.crypto.tink.shaded.protobuf.WireFormat;
import com.google.crypto.tink.shaded.protobuf.Writer;
import com.unity3d.services.UnityAdsConstants;
import defpackage.ce1;
import defpackage.jq0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class MessageSchema<T> implements Schema<T> {
    public static final int[] q = new int[0];
    public static final Unsafe r = UnsafeUtil.I();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final MessageLite e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final int[] i;
    public final int j;
    public final int k;
    public final NewInstanceSchema l;
    public final ListFieldSchema m;
    public final UnknownFieldSchema n;
    public final ExtensionSchema o;
    public final MapFieldSchema p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.MessageSchema$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.r.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.p.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.g.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.o.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.e.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.f.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.m.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.s.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.t.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.k.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public MessageSchema(int[] iArr, Object[] objArr, int i, int i2, MessageLite messageLite, boolean z, int[] iArr2, int i3, int i4, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = messageLite instanceof GeneratedMessageLite;
        this.f = extensionSchema != null && extensionSchema.e(messageLite);
        this.h = z;
        this.i = iArr2;
        this.j = i3;
        this.k = i4;
        this.l = newInstanceSchema;
        this.m = listFieldSchema;
        this.n = unknownFieldSchema;
        this.o = extensionSchema;
        this.e = messageLite;
        this.p = mapFieldSchema;
    }

    public static boolean A(int i) {
        return (i & 536870912) != 0;
    }

    public static boolean D(Object obj, int i, Schema schema) {
        return schema.c(UnsafeUtil.H(obj, X(i)));
    }

    public static boolean E(int i) {
        return (i & Integer.MIN_VALUE) != 0;
    }

    public static boolean H(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).C();
        }
        return true;
    }

    public static boolean K(int i) {
        return (i & 268435456) != 0;
    }

    public static long L(Object obj, long j) {
        return UnsafeUtil.F(obj, j);
    }

    public static MessageSchema T(Class cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        return messageInfo instanceof RawMessageInfo ? V((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : U((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    public static MessageSchema U(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        int i;
        int i2;
        int[] iArr;
        int i3;
        FieldInfo[] fieldInfoArrD = structuralMessageInfo.d();
        if (fieldInfoArrD.length == 0) {
            i = 0;
            i2 = 0;
        } else {
            i = fieldInfoArrD[0].i();
            i2 = fieldInfoArrD[fieldInfoArrD.length - 1].i();
        }
        int length = fieldInfoArrD.length;
        int[] iArr2 = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i4 = 0;
        int i5 = 0;
        for (FieldInfo fieldInfo : fieldInfoArrD) {
            if (fieldInfo.q() == FieldType.d0) {
                i4++;
            } else if (fieldInfo.q().e() >= 18 && fieldInfo.q().e() <= 49) {
                i5++;
            }
        }
        int[] iArr3 = i4 > 0 ? new int[i4] : null;
        int[] iArr4 = i5 > 0 ? new int[i5] : null;
        int[] iArrC = structuralMessageInfo.c();
        if (iArrC == null) {
            iArrC = q;
        }
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i6 < fieldInfoArrD.length) {
            FieldInfo fieldInfo2 = fieldInfoArrD[i6];
            int i11 = fieldInfo2.i();
            s0(fieldInfo2, iArr2, i7, objArr);
            if (i8 < iArrC.length && iArrC[i8] == i11) {
                iArrC[i8] = i7;
                i8++;
            }
            if (fieldInfo2.q() == FieldType.d0) {
                iArr3[i9] = i7;
                i9++;
            } else {
                if (fieldInfo2.q().e() >= 18 && fieldInfo2.q().e() <= 49) {
                    i3 = i7;
                    iArr4[i10] = (int) UnsafeUtil.M(fieldInfo2.f());
                    i10++;
                }
                i6++;
                i7 = i3 + 3;
            }
            i3 = i7;
            i6++;
            i7 = i3 + 3;
        }
        if (iArr3 == null) {
            iArr3 = q;
        }
        if (iArr4 == null) {
            iArr4 = q;
        }
        int length2 = iArrC.length + iArr3.length + iArr4.length;
        if (length2 > 0) {
            iArr = new int[length2];
            System.arraycopy(iArrC, 0, iArr, 0, iArrC.length);
            System.arraycopy(iArr3, 0, iArr, iArrC.length, iArr3.length);
            System.arraycopy(iArr4, 0, iArr, iArrC.length + iArr3.length, iArr4.length);
        } else {
            iArr = q;
        }
        return new MessageSchema(iArr2, objArr, i, i2, structuralMessageInfo.b(), true, iArr, iArrC.length, iArrC.length + iArr3.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0384  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MessageSchema V(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        char cCharAt;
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
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        String str;
        int iObjectFieldOffset2;
        int i21;
        int i22;
        java.lang.reflect.Field fieldO0;
        char cCharAt9;
        int i23;
        int i24;
        Object obj;
        java.lang.reflect.Field fieldO02;
        Object obj2;
        java.lang.reflect.Field fieldO03;
        int i25;
        char cCharAt10;
        int i26;
        char cCharAt11;
        int i27;
        char cCharAt12;
        int i28;
        char cCharAt13;
        String strD = rawMessageInfo.d();
        int length = strD.length();
        char c = '\ud800';
        if (strD.charAt(0) >= '\ud800') {
            int i29 = 1;
            while (true) {
                i = i29 + 1;
                if (strD.charAt(i29) < '\ud800') {
                    break;
                }
                i29 = i;
            }
        } else {
            i = 1;
        }
        int i30 = i + 1;
        int iCharAt2 = strD.charAt(i);
        if (iCharAt2 >= 55296) {
            int i31 = iCharAt2 & 8191;
            int i32 = 13;
            while (true) {
                i28 = i30 + 1;
                cCharAt13 = strD.charAt(i30);
                if (cCharAt13 < '\ud800') {
                    break;
                }
                i31 |= (cCharAt13 & '\u1fff') << i32;
                i32 += 13;
                i30 = i28;
            }
            iCharAt2 = i31 | (cCharAt13 << i32);
            i30 = i28;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i5 = 0;
            iCharAt = 0;
            i2 = 0;
            i4 = 0;
            i7 = 0;
            iArr = q;
            i6 = 0;
        } else {
            int i33 = i30 + 1;
            int iCharAt3 = strD.charAt(i30);
            if (iCharAt3 >= 55296) {
                int i34 = iCharAt3 & 8191;
                int i35 = 13;
                while (true) {
                    i15 = i33 + 1;
                    cCharAt8 = strD.charAt(i33);
                    if (cCharAt8 < '\ud800') {
                        break;
                    }
                    i34 |= (cCharAt8 & '\u1fff') << i35;
                    i35 += 13;
                    i33 = i15;
                }
                iCharAt3 = i34 | (cCharAt8 << i35);
                i33 = i15;
            }
            int i36 = i33 + 1;
            int iCharAt4 = strD.charAt(i33);
            if (iCharAt4 >= 55296) {
                int i37 = iCharAt4 & 8191;
                int i38 = 13;
                while (true) {
                    i14 = i36 + 1;
                    cCharAt7 = strD.charAt(i36);
                    if (cCharAt7 < '\ud800') {
                        break;
                    }
                    i37 |= (cCharAt7 & '\u1fff') << i38;
                    i38 += 13;
                    i36 = i14;
                }
                iCharAt4 = i37 | (cCharAt7 << i38);
                i36 = i14;
            }
            int i39 = i36 + 1;
            int iCharAt5 = strD.charAt(i36);
            if (iCharAt5 >= 55296) {
                int i40 = iCharAt5 & 8191;
                int i41 = 13;
                while (true) {
                    i13 = i39 + 1;
                    cCharAt6 = strD.charAt(i39);
                    if (cCharAt6 < '\ud800') {
                        break;
                    }
                    i40 |= (cCharAt6 & '\u1fff') << i41;
                    i41 += 13;
                    i39 = i13;
                }
                iCharAt5 = i40 | (cCharAt6 << i41);
                i39 = i13;
            }
            int i42 = i39 + 1;
            int iCharAt6 = strD.charAt(i39);
            if (iCharAt6 >= 55296) {
                int i43 = iCharAt6 & 8191;
                int i44 = 13;
                while (true) {
                    i12 = i42 + 1;
                    cCharAt5 = strD.charAt(i42);
                    if (cCharAt5 < '\ud800') {
                        break;
                    }
                    i43 |= (cCharAt5 & '\u1fff') << i44;
                    i44 += 13;
                    i42 = i12;
                }
                iCharAt6 = i43 | (cCharAt5 << i44);
                i42 = i12;
            }
            int i45 = i42 + 1;
            iCharAt = strD.charAt(i42);
            if (iCharAt >= 55296) {
                int i46 = iCharAt & 8191;
                int i47 = 13;
                while (true) {
                    i11 = i45 + 1;
                    cCharAt4 = strD.charAt(i45);
                    if (cCharAt4 < '\ud800') {
                        break;
                    }
                    i46 |= (cCharAt4 & '\u1fff') << i47;
                    i47 += 13;
                    i45 = i11;
                }
                iCharAt = i46 | (cCharAt4 << i47);
                i45 = i11;
            }
            int i48 = i45 + 1;
            int iCharAt7 = strD.charAt(i45);
            if (iCharAt7 >= 55296) {
                int i49 = iCharAt7 & 8191;
                int i50 = 13;
                while (true) {
                    i10 = i48 + 1;
                    cCharAt3 = strD.charAt(i48);
                    if (cCharAt3 < '\ud800') {
                        break;
                    }
                    i49 |= (cCharAt3 & '\u1fff') << i50;
                    i50 += 13;
                    i48 = i10;
                }
                iCharAt7 = i49 | (cCharAt3 << i50);
                i48 = i10;
            }
            int i51 = i48 + 1;
            int iCharAt8 = strD.charAt(i48);
            if (iCharAt8 >= 55296) {
                int i52 = iCharAt8 & 8191;
                int i53 = 13;
                while (true) {
                    i9 = i51 + 1;
                    cCharAt2 = strD.charAt(i51);
                    if (cCharAt2 < '\ud800') {
                        break;
                    }
                    i52 |= (cCharAt2 & '\u1fff') << i53;
                    i53 += 13;
                    i51 = i9;
                }
                iCharAt8 = i52 | (cCharAt2 << i53);
                i51 = i9;
            }
            int i54 = i51 + 1;
            int iCharAt9 = strD.charAt(i51);
            if (iCharAt9 >= 55296) {
                int i55 = iCharAt9 & 8191;
                int i56 = 13;
                while (true) {
                    i8 = i54 + 1;
                    cCharAt = strD.charAt(i54);
                    if (cCharAt < '\ud800') {
                        break;
                    }
                    i55 |= (cCharAt & '\u1fff') << i56;
                    i56 += 13;
                    i54 = i8;
                }
                iCharAt9 = i55 | (cCharAt << i56);
                i54 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i57 = (iCharAt3 * 2) + iCharAt4;
            int i58 = iCharAt7;
            i2 = iCharAt5;
            i3 = i58;
            i4 = iCharAt6;
            i5 = i57;
            iArr = iArr2;
            i6 = iCharAt3;
            i7 = iCharAt9;
            i30 = i54;
        }
        Unsafe unsafe = r;
        Object[] objArrC = rawMessageInfo.c();
        Class<?> cls = rawMessageInfo.b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i59 = i7 + i3;
        int i60 = i59;
        int i61 = i7;
        int i62 = 0;
        int i63 = 0;
        while (i30 < length) {
            int i64 = i30 + 1;
            int iCharAt10 = strD.charAt(i30);
            if (iCharAt10 >= c) {
                int i65 = iCharAt10 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i27 = i66 + 1;
                    cCharAt12 = strD.charAt(i66);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i65 |= (cCharAt12 & '\u1fff') << i67;
                    i67 += 13;
                    i66 = i27;
                }
                iCharAt10 = i65 | (cCharAt12 << i67);
                i16 = i27;
            } else {
                i16 = i64;
            }
            int i68 = i16 + 1;
            int iCharAt11 = strD.charAt(i16);
            if (iCharAt11 >= c) {
                int i69 = iCharAt11 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i26 = i70 + 1;
                    cCharAt11 = strD.charAt(i70);
                    i17 = length;
                    if (cCharAt11 < '\ud800') {
                        break;
                    }
                    i69 |= (cCharAt11 & '\u1fff') << i71;
                    i71 += 13;
                    i70 = i26;
                    length = i17;
                }
                iCharAt11 = i69 | (cCharAt11 << i71);
                i18 = i26;
            } else {
                i17 = length;
                i18 = i68;
            }
            int i72 = iCharAt11 & 255;
            int i73 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i62] = i63;
                i62++;
            }
            int[] iArr4 = iArr3;
            if (i72 >= 51) {
                int i74 = i18 + 1;
                int iCharAt12 = strD.charAt(i18);
                char c2 = '\ud800';
                if (iCharAt12 >= 55296) {
                    int i75 = iCharAt12 & 8191;
                    int i76 = 13;
                    while (true) {
                        i25 = i74 + 1;
                        cCharAt10 = strD.charAt(i74);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i75 |= (cCharAt10 & '\u1fff') << i76;
                        i76 += 13;
                        i74 = i25;
                        c2 = '\ud800';
                    }
                    iCharAt12 = i75 | (cCharAt10 << i76);
                    i74 = i25;
                }
                int i77 = i72 - 51;
                int i78 = iCharAt12;
                if (i77 == 9 || i77 == 17) {
                    i24 = i5 + 1;
                    objArr[((i63 / 3) * 2) + 1] = objArrC[i5];
                } else {
                    if (i77 == 12 && (rawMessageInfo.getSyntax().equals(ProtoSyntax.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i24 = i5 + 1;
                        objArr[((i63 / 3) * 2) + 1] = objArrC[i5];
                    }
                    int i79 = i78 * 2;
                    obj = objArrC[i79];
                    if (obj instanceof java.lang.reflect.Field) {
                        fieldO02 = o0(cls, (String) obj);
                        objArrC[i79] = fieldO02;
                    } else {
                        fieldO02 = (java.lang.reflect.Field) obj;
                    }
                    int i80 = i74;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO02);
                    int i81 = i79 + 1;
                    obj2 = objArrC[i81];
                    if (obj2 instanceof java.lang.reflect.Field) {
                        fieldO03 = o0(cls, (String) obj2);
                        objArrC[i81] = fieldO03;
                    } else {
                        fieldO03 = (java.lang.reflect.Field) obj2;
                    }
                    str = strD;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO03);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i22 = 0;
                    i21 = i80;
                    i19 = i6;
                }
                i5 = i24;
                int i792 = i78 * 2;
                obj = objArrC[i792];
                if (obj instanceof java.lang.reflect.Field) {
                }
                int i802 = i74;
                int iObjectFieldOffset32 = (int) unsafe.objectFieldOffset(fieldO02);
                int i812 = i792 + 1;
                obj2 = objArrC[i812];
                if (obj2 instanceof java.lang.reflect.Field) {
                }
                str = strD;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO03);
                iObjectFieldOffset = iObjectFieldOffset32;
                i22 = 0;
                i21 = i802;
                i19 = i6;
            } else {
                int i82 = i5 + 1;
                java.lang.reflect.Field fieldO04 = o0(cls, (String) objArrC[i5]);
                if (i72 == 9 || i72 == 17) {
                    i19 = i6;
                    objArr[((i63 / 3) * 2) + 1] = fieldO04.getType();
                } else {
                    if (i72 == 27 || i72 == 49) {
                        i19 = i6;
                        i23 = i5 + 2;
                        objArr[((i63 / 3) * 2) + 1] = objArrC[i82];
                    } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                        i19 = i6;
                        if (rawMessageInfo.getSyntax() == ProtoSyntax.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i23 = i5 + 2;
                            objArr[((i63 / 3) * 2) + 1] = objArrC[i82];
                        }
                    } else if (i72 == 50) {
                        int i83 = i61 + 1;
                        iArr[i61] = i63;
                        int i84 = (i63 / 3) * 2;
                        int i85 = i5 + 2;
                        objArr[i84] = objArrC[i82];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr[i84 + 1] = objArrC[i85];
                            i19 = i6;
                            i61 = i83;
                            i20 = i5 + 3;
                        } else {
                            i19 = i6;
                            i20 = i85;
                            i61 = i83;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO04);
                        if ((iCharAt11 & com.google.protobuf.CodedOutputStream.DEFAULT_BUFFER_SIZE) == 0 || i72 > 17) {
                            str = strD;
                            iObjectFieldOffset2 = 1048575;
                            i21 = i18;
                            i22 = 0;
                        } else {
                            int i86 = i18 + 1;
                            int iCharAt13 = strD.charAt(i18);
                            if (iCharAt13 >= 55296) {
                                int i87 = iCharAt13 & 8191;
                                int i88 = 13;
                                while (true) {
                                    i21 = i86 + 1;
                                    cCharAt9 = strD.charAt(i86);
                                    if (cCharAt9 < '\ud800') {
                                        break;
                                    }
                                    i87 |= (cCharAt9 & '\u1fff') << i88;
                                    i88 += 13;
                                    i86 = i21;
                                }
                                iCharAt13 = i87 | (cCharAt9 << i88);
                            } else {
                                i21 = i86;
                            }
                            int i89 = (i19 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrC[i89];
                            str = strD;
                            if (obj3 instanceof java.lang.reflect.Field) {
                                fieldO0 = (java.lang.reflect.Field) obj3;
                            } else {
                                fieldO0 = o0(cls, (String) obj3);
                                objArrC[i89] = fieldO0;
                            }
                            int i90 = iCharAt13;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO0);
                            i22 = i90 % 32;
                        }
                        if (i72 >= 18 && i72 <= 49) {
                            iArr[i60] = iObjectFieldOffset;
                            i60++;
                        }
                        i5 = i20;
                    } else {
                        i19 = i6;
                    }
                    i20 = i23;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO04);
                    if ((iCharAt11 & com.google.protobuf.CodedOutputStream.DEFAULT_BUFFER_SIZE) == 0) {
                        str = strD;
                        iObjectFieldOffset2 = 1048575;
                        i21 = i18;
                        i22 = 0;
                        if (i72 >= 18) {
                            iArr[i60] = iObjectFieldOffset;
                            i60++;
                        }
                        i5 = i20;
                    }
                }
                i20 = i82;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO04);
                if ((iCharAt11 & com.google.protobuf.CodedOutputStream.DEFAULT_BUFFER_SIZE) == 0) {
                }
            }
            int i91 = i63 + 1;
            iArr4[i63] = i73;
            int i92 = i63 + 2;
            int i93 = iObjectFieldOffset2;
            iArr4[i91] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i72 << 20) | iObjectFieldOffset;
            i63 += 3;
            iArr4[i92] = (i22 << 20) | i93;
            i6 = i19;
            length = i17;
            i30 = i21;
            iArr3 = iArr4;
            strD = str;
            c = '\ud800';
        }
        return new MessageSchema(iArr3, objArr, i2, i4, rawMessageInfo.b(), false, iArr, i7, i59, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    public static long X(int i) {
        return i & 1048575;
    }

    public static boolean Y(Object obj, long j) {
        return ((Boolean) UnsafeUtil.H(obj, j)).booleanValue();
    }

    public static double Z(Object obj, long j) {
        return ((Double) UnsafeUtil.H(obj, j)).doubleValue();
    }

    public static float a0(Object obj, long j) {
        return ((Float) UnsafeUtil.H(obj, j)).floatValue();
    }

    public static int b0(Object obj, long j) {
        return ((Integer) UnsafeUtil.H(obj, j)).intValue();
    }

    public static long c0(Object obj, long j) {
        return ((Long) UnsafeUtil.H(obj, j)).longValue();
    }

    public static boolean l(Object obj, long j) {
        return UnsafeUtil.u(obj, j);
    }

    public static void m(Object obj) {
        if (H(obj)) {
            return;
        }
        jq0.a("Mutating immutable message: ", obj);
    }

    public static java.lang.reflect.Field o0(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            lc4.a(str, cls.getName(), Arrays.toString(declaredFields), e);
            return null;
        }
    }

    public static double p(Object obj, long j) {
        return UnsafeUtil.B(obj, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void s0(FieldInfo fieldInfo, int[] iArr, int i, Object[] objArr) {
        int iM;
        int iE;
        long jM;
        int iM2;
        int iNumberOfTrailingZeros;
        OneofInfo oneofInfoN = fieldInfo.n();
        if (oneofInfoN == null) {
            FieldType fieldTypeQ = fieldInfo.q();
            iM = (int) UnsafeUtil.M(fieldInfo.f());
            iE = fieldTypeQ.e();
            if (!fieldTypeQ.f() && !fieldTypeQ.i()) {
                java.lang.reflect.Field fieldO = fieldInfo.o();
                iM2 = fieldO == null ? 1048575 : (int) UnsafeUtil.M(fieldO);
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fieldInfo.p());
            } else if (fieldInfo.d() == null) {
                iM2 = 0;
                iNumberOfTrailingZeros = 0;
            } else {
                jM = UnsafeUtil.M(fieldInfo.d());
            }
            iArr[i] = fieldInfo.i();
            iArr[i + 1] = (fieldInfo.s() ? 268435456 : 0) | (!fieldInfo.r() ? 536870912 : 0) | (iE << 20) | iM;
            iArr[i + 2] = iM2 | (iNumberOfTrailingZeros << 20);
            Class clsK = fieldInfo.k();
            if (fieldInfo.j() != null) {
                if (clsK != null) {
                    objArr[((i / 3) * 2) + 1] = clsK;
                    return;
                } else {
                    if (fieldInfo.e() != null) {
                        objArr[((i / 3) * 2) + 1] = fieldInfo.e();
                        return;
                    }
                    return;
                }
            }
            int i2 = (i / 3) * 2;
            objArr[i2] = fieldInfo.j();
            if (clsK != null) {
                objArr[i2 + 1] = clsK;
                return;
            } else {
                if (fieldInfo.e() != null) {
                    objArr[i2 + 1] = fieldInfo.e();
                    return;
                }
                return;
            }
        }
        iE = fieldInfo.q().e() + 51;
        iM = (int) UnsafeUtil.M(oneofInfoN.b());
        jM = UnsafeUtil.M(oneofInfoN.a());
        iM2 = (int) jM;
        iNumberOfTrailingZeros = 0;
        iArr[i] = fieldInfo.i();
        if (!fieldInfo.r()) {
        }
        iArr[i + 1] = (fieldInfo.s() ? 268435456 : 0) | (!fieldInfo.r() ? 536870912 : 0) | (iE << 20) | iM;
        iArr[i + 2] = iM2 | (iNumberOfTrailingZeros << 20);
        Class clsK2 = fieldInfo.k();
        if (fieldInfo.j() != null) {
        }
    }

    public static float t(Object obj, long j) {
        return UnsafeUtil.C(obj, j);
    }

    public static int v0(int i) {
        return (i & 267386880) >>> 20;
    }

    public static UnknownFieldSetLite x(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.c()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteK = UnknownFieldSetLite.k();
        generatedMessageLite.unknownFields = unknownFieldSetLiteK;
        return unknownFieldSetLiteK;
    }

    public static int z(Object obj, long j) {
        return UnsafeUtil.D(obj, j);
    }

    public final void A0(int i, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.writeString(i, (String) obj);
        } else {
            writer.A(i, (ByteString) obj);
        }
    }

    public final boolean B(Object obj, int i) {
        boolean zEquals;
        int iJ0 = j0(i);
        long j = 1048575 & iJ0;
        if (j != 1048575) {
            return ((1 << (iJ0 >>> 20)) & UnsafeUtil.D(obj, j)) != 0;
        }
        int iW0 = w0(i);
        long jX = X(iW0);
        switch (v0(iW0)) {
            case 0:
                return Double.doubleToRawLongBits(UnsafeUtil.B(obj, jX)) != 0;
            case 1:
                return Float.floatToRawIntBits(UnsafeUtil.C(obj, jX)) != 0;
            case 2:
                return UnsafeUtil.F(obj, jX) != 0;
            case 3:
                return UnsafeUtil.F(obj, jX) != 0;
            case 4:
                return UnsafeUtil.D(obj, jX) != 0;
            case 5:
                return UnsafeUtil.F(obj, jX) != 0;
            case 6:
                return UnsafeUtil.D(obj, jX) != 0;
            case 7:
                return UnsafeUtil.u(obj, jX);
            case 8:
                Object objH = UnsafeUtil.H(obj, jX);
                if (objH instanceof String) {
                    zEquals = ((String) objH).isEmpty();
                    break;
                } else {
                    if (!(objH instanceof ByteString)) {
                        s72.a();
                        return false;
                    }
                    zEquals = ByteString.b.equals(objH);
                    break;
                }
            case 9:
                return UnsafeUtil.H(obj, jX) != null;
            case 10:
                zEquals = ByteString.b.equals(UnsafeUtil.H(obj, jX));
                break;
            case 11:
                return UnsafeUtil.D(obj, jX) != 0;
            case 12:
                return UnsafeUtil.D(obj, jX) != 0;
            case 13:
                return UnsafeUtil.D(obj, jX) != 0;
            case 14:
                return UnsafeUtil.F(obj, jX) != 0;
            case 15:
                return UnsafeUtil.D(obj, jX) != 0;
            case 16:
                return UnsafeUtil.F(obj, jX) != 0;
            case 17:
                return UnsafeUtil.H(obj, jX) != null;
            default:
                s72.a();
                return false;
        }
        return !zEquals;
    }

    public final void B0(UnknownFieldSchema unknownFieldSchema, Object obj, Writer writer) {
        unknownFieldSchema.t(unknownFieldSchema.g(obj), writer);
    }

    public final boolean C(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? B(obj, i) : (i3 & i4) != 0;
    }

    public final boolean F(Object obj, int i, int i2) {
        List list = (List) UnsafeUtil.H(obj, X(i));
        if (list.isEmpty()) {
            return true;
        }
        Schema schemaW = w(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!schemaW.c(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public final boolean G(Object obj, int i, int i2) {
        Map mapH = this.p.h(UnsafeUtil.H(obj, X(i)));
        if (mapH.isEmpty()) {
            return true;
        }
        if (this.p.c(v(i2)).c.e() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        Schema schemaC = null;
        for (Object obj2 : mapH.values()) {
            if (schemaC == null) {
                schemaC = Protobuf.a().c(obj2.getClass());
            }
            if (!schemaC.c(obj2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean I(Object obj, Object obj2, int i) {
        long jJ0 = j0(i) & 1048575;
        return UnsafeUtil.D(obj, jJ0) == UnsafeUtil.D(obj2, jJ0);
    }

    public final boolean J(Object obj, int i, int i2) {
        return UnsafeUtil.D(obj, (long) (j0(i2) & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:339:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a6, code lost:
    
        r0 = r10.j;
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ab, code lost:
    
        if (r0 >= r10.k) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ad, code lost:
    
        r4 = r10.r(r2, r10.i[r0], r4, r5, r20);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00bd, code lost:
    
        if (r4 == null) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bf, code lost:
    
        r5.o(r2, r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06f4 A[Catch: all -> 0x0715, TRY_LEAVE, TryCatch #26 {all -> 0x0715, blocks: (B:238:0x06ee, B:240:0x06f4, B:251:0x0719, B:252:0x071e), top: B:294:0x06ee }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x074f A[LOOP:4: B:265:0x074b->B:267:0x074f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0762  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        UnknownFieldSchema unknownFieldSchema2;
        Object obj2;
        int i;
        Object objR;
        Object obj3;
        Object objF;
        UnknownFieldSchema unknownFieldSchema3;
        ExtensionSchema extensionSchema2;
        Object objB;
        UnknownFieldSchema unknownFieldSchema4;
        Object objR2;
        Reader reader2;
        MessageSchema<T> messageSchema;
        List listC;
        Object obj4;
        Object obj5;
        MessageSchema<T> messageSchema2 = this;
        ExtensionRegistryLite extensionRegistryLite2 = extensionRegistryLite;
        FieldSet fieldSetD = null;
        Object objG = null;
        while (true) {
            try {
                int iW = reader.w();
                int iH0 = messageSchema2.h0(iW);
                if (iH0 >= 0) {
                    obj3 = obj;
                    ExtensionRegistryLite extensionRegistryLite3 = extensionRegistryLite2;
                    objF = objG;
                    unknownFieldSchema3 = unknownFieldSchema;
                    Reader reader3 = reader;
                    try {
                        int iW0 = messageSchema2.w0(iH0);
                        try {
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            unknownFieldSchema2 = unknownFieldSchema3;
                        }
                        switch (v0(iW0)) {
                            case 0:
                                UnsafeUtil.U(obj3, X(iW0), reader3.readDouble());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 1:
                                UnsafeUtil.V(obj3, X(iW0), reader3.readFloat());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 2:
                                UnsafeUtil.X(obj3, X(iW0), reader3.G());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 3:
                                UnsafeUtil.X(obj3, X(iW0), reader3.b());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 4:
                                UnsafeUtil.W(obj3, X(iW0), reader3.B());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 5:
                                UnsafeUtil.X(obj3, X(iW0), reader3.c());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 6:
                                UnsafeUtil.W(obj3, X(iW0), reader3.g());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 7:
                                UnsafeUtil.N(obj3, X(iW0), reader3.h());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 8:
                                messageSchema2.m0(obj3, iW0, reader3);
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 9:
                                MessageLite messageLite = (MessageLite) messageSchema2.R(obj3, iH0);
                                reader3.J(messageLite, messageSchema2.w(iH0), extensionRegistryLite3);
                                messageSchema2.t0(obj3, iH0, messageLite);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 10:
                                UnsafeUtil.Y(obj3, X(iW0), reader3.z());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 11:
                                UnsafeUtil.W(obj3, X(iW0), reader3.k());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 12:
                                int iP = reader3.p();
                                Internal.EnumVerifier enumVerifierU = messageSchema2.u(iH0);
                                if (enumVerifierU != null && !enumVerifierU.isInRange(iP)) {
                                    objG = SchemaUtil.L(obj3, iW, iP, objF, unknownFieldSchema3);
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                }
                                UnsafeUtil.W(obj3, X(iW0), iP);
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                                break;
                            case 13:
                                UnsafeUtil.W(obj3, X(iW0), reader3.D());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 14:
                                UnsafeUtil.X(obj3, X(iW0), reader3.i());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 15:
                                UnsafeUtil.W(obj3, X(iW0), reader3.s());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 16:
                                UnsafeUtil.X(obj3, X(iW0), reader3.t());
                                messageSchema2.p0(obj3, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 17:
                                MessageLite messageLite2 = (MessageLite) messageSchema2.R(obj3, iH0);
                                reader3.L(messageLite2, messageSchema2.w(iH0), extensionRegistryLite3);
                                messageSchema2.t0(obj3, iH0, messageLite2);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 18:
                                reader3.F(messageSchema2.m.c(obj3, X(iW0)));
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 19:
                                reader3.A(messageSchema2.m.c(obj3, X(iW0)));
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 20:
                                reader3.l(messageSchema2.m.c(obj3, X(iW0)));
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 21:
                                reader3.j(messageSchema2.m.c(obj3, X(iW0)));
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 22:
                                reader3.n(messageSchema2.m.c(obj3, X(iW0)));
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 23:
                                reader3.I(messageSchema2.m.c(obj3, X(iW0)));
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 24:
                                reader3.r(messageSchema2.m.c(obj3, X(iW0)));
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 25:
                                reader3.u(messageSchema2.m.c(obj3, X(iW0)));
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 26:
                                messageSchema2.n0(obj3, iW0, reader3);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 27:
                                unknownFieldSchema2 = unknownFieldSchema3;
                                obj2 = obj3;
                                MessageSchema<T> messageSchema3 = messageSchema2;
                                try {
                                    extensionRegistryLite3 = extensionRegistryLite;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    messageSchema2 = messageSchema3;
                                    reader3 = reader3;
                                }
                                try {
                                    messageSchema2.l0(obj2, iW0, reader3, messageSchema3.w(iH0), extensionRegistryLite3);
                                    objG = objF;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                    objG = objF;
                                    try {
                                        if (unknownFieldSchema2.q(reader3)) {
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        break;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    break;
                                }
                                extensionRegistryLite2 = extensionRegistryLite3;
                                break;
                            case 28:
                                reader2 = reader3;
                                messageSchema = messageSchema2;
                                reader2.E(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 29:
                                reader2 = reader3;
                                unknownFieldSchema2 = unknownFieldSchema3;
                                obj2 = obj3;
                                messageSchema = messageSchema2;
                                try {
                                    try {
                                        reader2.f(messageSchema.m.c(obj2, X(iW0)));
                                        extensionRegistryLite3 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                        objG = objF;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        messageSchema2 = messageSchema;
                                        objG = objF;
                                        i = messageSchema2.j;
                                        objR = objG;
                                        while (i < messageSchema2.k) {
                                        }
                                        UnknownFieldSchema unknownFieldSchema5 = unknownFieldSchema2;
                                        if (objR != null) {
                                        }
                                        throw th;
                                    }
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    messageSchema2 = messageSchema;
                                    objG = objF;
                                    reader3 = reader2;
                                    if (unknownFieldSchema2.q(reader3)) {
                                    }
                                }
                                extensionRegistryLite2 = extensionRegistryLite3;
                                break;
                            case 30:
                                messageSchema = messageSchema2;
                                obj2 = obj3;
                                reader2 = reader3;
                                objG = objF;
                                try {
                                    listC = messageSchema.m.c(obj2, X(iW0));
                                    reader2.o(listC);
                                    obj4 = obj2;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    messageSchema2 = messageSchema;
                                    reader3 = reader2;
                                    if (unknownFieldSchema2.q(reader3)) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    unknownFieldSchema2 = unknownFieldSchema;
                                }
                                try {
                                    objG = SchemaUtil.C(obj4, iW, listC, messageSchema.u(iH0), objG, unknownFieldSchema);
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    messageSchema2 = messageSchema;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    obj2 = obj4;
                                    messageSchema2 = messageSchema;
                                    reader3 = reader2;
                                    if (unknownFieldSchema2.q(reader3)) {
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    obj2 = obj4;
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    messageSchema2 = messageSchema;
                                    i = messageSchema2.j;
                                    objR = objG;
                                    while (i < messageSchema2.k) {
                                    }
                                    UnknownFieldSchema unknownFieldSchema52 = unknownFieldSchema2;
                                    if (objR != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite2 = extensionRegistryLite3;
                                break;
                            case 31:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.d(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 32:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.m(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 33:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.a(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 34:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.e(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 35:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.F(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 36:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.A(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 37:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.l(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 38:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.j(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 39:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.n(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 40:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.I(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 41:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.r(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 42:
                                reader2 = reader3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                reader2.u(messageSchema.m.c(obj3, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                objF = objG;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 43:
                                reader2 = reader3;
                                obj2 = obj3;
                                objG = objF;
                                messageSchema = messageSchema2;
                                try {
                                    reader2.f(messageSchema.m.c(obj2, X(iW0)));
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    objF = objG;
                                    messageSchema2 = messageSchema;
                                    objG = objF;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    messageSchema2 = messageSchema;
                                    reader3 = reader2;
                                    if (unknownFieldSchema2.q(reader3)) {
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    messageSchema2 = messageSchema;
                                    i = messageSchema2.j;
                                    objR = objG;
                                    while (i < messageSchema2.k) {
                                    }
                                    UnknownFieldSchema unknownFieldSchema522 = unknownFieldSchema2;
                                    if (objR != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite2 = extensionRegistryLite3;
                                break;
                            case 44:
                                messageSchema = messageSchema2;
                                obj4 = obj3;
                                reader2 = reader3;
                                try {
                                    List listC2 = messageSchema.m.c(obj4, X(iW0));
                                    reader2.o(listC2);
                                    objG = objF;
                                    try {
                                        objG = SchemaUtil.C(obj4, iW, listC2, messageSchema.u(iH0), objG, unknownFieldSchema3);
                                        extensionRegistryLite3 = extensionRegistryLite;
                                        messageSchema2 = messageSchema;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                        unknownFieldSchema2 = unknownFieldSchema;
                                        extensionRegistryLite3 = extensionRegistryLite;
                                        obj2 = obj4;
                                        messageSchema2 = messageSchema;
                                        reader3 = reader2;
                                        if (unknownFieldSchema2.q(reader3)) {
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        obj2 = obj4;
                                        unknownFieldSchema2 = unknownFieldSchema;
                                        messageSchema2 = messageSchema;
                                        i = messageSchema2.j;
                                        objR = objG;
                                        while (i < messageSchema2.k) {
                                        }
                                        UnknownFieldSchema unknownFieldSchema5222 = unknownFieldSchema2;
                                        if (objR != null) {
                                        }
                                        throw th;
                                    }
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                                    objG = objF;
                                } catch (Throwable th8) {
                                    th = th8;
                                    obj2 = obj4;
                                    objG = objF;
                                }
                                extensionRegistryLite2 = extensionRegistryLite3;
                                break;
                            case 45:
                                messageSchema = messageSchema2;
                                obj5 = obj3;
                                reader2 = reader3;
                                reader2.d(messageSchema.m.c(obj5, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 46:
                                messageSchema = messageSchema2;
                                obj5 = obj3;
                                reader2 = reader3;
                                reader2.m(messageSchema.m.c(obj5, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 47:
                                messageSchema = messageSchema2;
                                obj5 = obj3;
                                reader2 = reader3;
                                reader2.a(messageSchema.m.c(obj5, X(iW0)));
                                extensionRegistryLite3 = extensionRegistryLite;
                                messageSchema2 = messageSchema;
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 48:
                                messageSchema = messageSchema2;
                                obj5 = obj3;
                                reader2 = reader3;
                                unknownFieldSchema2 = unknownFieldSchema3;
                                try {
                                    reader2.e(messageSchema.m.c(obj5, X(iW0)));
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    messageSchema2 = messageSchema;
                                    objG = objF;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    obj2 = obj5;
                                    messageSchema2 = messageSchema;
                                    objG = objF;
                                    reader3 = reader2;
                                    if (unknownFieldSchema2.q(reader3)) {
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    obj2 = obj5;
                                    messageSchema2 = messageSchema;
                                    objG = objF;
                                    i = messageSchema2.j;
                                    objR = objG;
                                    while (i < messageSchema2.k) {
                                    }
                                    UnknownFieldSchema unknownFieldSchema52222 = unknownFieldSchema2;
                                    if (objR != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite2 = extensionRegistryLite3;
                                break;
                            case 49:
                                unknownFieldSchema2 = unknownFieldSchema3;
                                try {
                                    obj2 = obj;
                                } catch (Throwable th10) {
                                    th = th10;
                                    messageSchema = messageSchema2;
                                    obj5 = obj;
                                    obj2 = obj5;
                                    messageSchema2 = messageSchema;
                                    objG = objF;
                                    i = messageSchema2.j;
                                    objR = objG;
                                    while (i < messageSchema2.k) {
                                    }
                                    UnknownFieldSchema unknownFieldSchema522222 = unknownFieldSchema2;
                                    if (objR != null) {
                                    }
                                    throw th;
                                }
                                try {
                                    messageSchema2.k0(obj2, X(iW0), reader, messageSchema2.w(iH0), extensionRegistryLite);
                                    messageSchema = messageSchema2;
                                    obj5 = obj2;
                                    reader2 = reader;
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    messageSchema2 = messageSchema;
                                    objG = objF;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused11) {
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    reader3 = reader;
                                    objG = objF;
                                    if (unknownFieldSchema2.q(reader3)) {
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    messageSchema = messageSchema2;
                                    messageSchema2 = messageSchema;
                                    objG = objF;
                                    i = messageSchema2.j;
                                    objR = objG;
                                    while (i < messageSchema2.k) {
                                    }
                                    UnknownFieldSchema unknownFieldSchema5222222 = unknownFieldSchema2;
                                    if (objR != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite2 = extensionRegistryLite3;
                                break;
                            case 50:
                                unknownFieldSchema2 = unknownFieldSchema3;
                                try {
                                    try {
                                        messageSchema2.N(obj3, iH0, messageSchema2.v(iH0), extensionRegistryLite3, reader);
                                        extensionRegistryLite3 = extensionRegistryLite;
                                        objG = objF;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        obj2 = obj;
                                        break;
                                    }
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused12) {
                                    obj2 = obj;
                                    reader3 = reader;
                                    extensionRegistryLite3 = extensionRegistryLite;
                                    objG = objF;
                                    if (unknownFieldSchema2.q(reader3)) {
                                        if (objG == null) {
                                            objG = unknownFieldSchema2.f(obj2);
                                        }
                                        if (!unknownFieldSchema2.m(objG, reader3, 0)) {
                                            objR2 = objG;
                                            for (int i2 = messageSchema2.j; i2 < messageSchema2.k; i2++) {
                                                objR2 = messageSchema2.r(obj2, messageSchema2.i[i2], objR2, unknownFieldSchema2, obj);
                                            }
                                            if (objR2 == null) {
                                                return;
                                            }
                                            unknownFieldSchema2.o(obj2, objR2);
                                        }
                                        extensionRegistryLite2 = extensionRegistryLite3;
                                    } else {
                                        if (!reader3.C()) {
                                            objR2 = objG;
                                            for (int i3 = messageSchema2.j; i3 < messageSchema2.k; i3++) {
                                                objR2 = messageSchema2.r(obj2, messageSchema2.i[i3], objR2, unknownFieldSchema2, obj);
                                            }
                                            if (objR2 == null) {
                                                return;
                                            }
                                            unknownFieldSchema2.o(obj2, objR2);
                                        }
                                        extensionRegistryLite2 = extensionRegistryLite3;
                                    }
                                }
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 51:
                                UnsafeUtil.Y(obj3, X(iW0), Double.valueOf(reader3.readDouble()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 52:
                                UnsafeUtil.Y(obj3, X(iW0), Float.valueOf(reader3.readFloat()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 53:
                                UnsafeUtil.Y(obj3, X(iW0), Long.valueOf(reader3.G()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 54:
                                UnsafeUtil.Y(obj3, X(iW0), Long.valueOf(reader3.b()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 55:
                                UnsafeUtil.Y(obj3, X(iW0), Integer.valueOf(reader3.B()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 56:
                                UnsafeUtil.Y(obj3, X(iW0), Long.valueOf(reader3.c()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 57:
                                UnsafeUtil.Y(obj3, X(iW0), Integer.valueOf(reader3.g()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 58:
                                UnsafeUtil.Y(obj3, X(iW0), Boolean.valueOf(reader3.h()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 59:
                                messageSchema2.m0(obj3, iW0, reader3);
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 60:
                                MessageLite messageLite3 = (MessageLite) messageSchema2.S(obj3, iW, iH0);
                                reader3.J(messageLite3, messageSchema2.w(iH0), extensionRegistryLite3);
                                messageSchema2.u0(obj3, iW, iH0, messageLite3);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 61:
                                UnsafeUtil.Y(obj3, X(iW0), reader3.z());
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 62:
                                UnsafeUtil.Y(obj3, X(iW0), Integer.valueOf(reader3.k()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 63:
                                int iP2 = reader3.p();
                                Internal.EnumVerifier enumVerifierU2 = messageSchema2.u(iH0);
                                if (enumVerifierU2 != null && !enumVerifierU2.isInRange(iP2)) {
                                    objG = SchemaUtil.L(obj3, iW, iP2, objF, unknownFieldSchema3);
                                    extensionRegistryLite2 = extensionRegistryLite3;
                                }
                                UnsafeUtil.Y(obj3, X(iW0), Integer.valueOf(iP2));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                                break;
                            case 64:
                                UnsafeUtil.Y(obj3, X(iW0), Integer.valueOf(reader3.D()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 65:
                                UnsafeUtil.Y(obj3, X(iW0), Long.valueOf(reader3.i()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 66:
                                UnsafeUtil.Y(obj3, X(iW0), Integer.valueOf(reader3.s()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 67:
                                UnsafeUtil.Y(obj3, X(iW0), Long.valueOf(reader3.t()));
                                messageSchema2.q0(obj3, iW, iH0);
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                            case 68:
                                unknownFieldSchema2 = unknownFieldSchema3;
                                try {
                                    MessageLite messageLite4 = (MessageLite) messageSchema2.S(obj3, iW, iH0);
                                    reader3.L(messageLite4, messageSchema2.w(iH0), extensionRegistryLite3);
                                    messageSchema2.u0(obj3, iW, iH0, messageLite4);
                                    objG = objF;
                                } catch (InvalidProtocolBufferException.InvalidWireTypeException unused13) {
                                    obj2 = obj3;
                                    objG = objF;
                                    if (unknownFieldSchema2.q(reader3)) {
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    obj2 = obj3;
                                    objG = objF;
                                    i = messageSchema2.j;
                                    objR = objG;
                                    while (i < messageSchema2.k) {
                                    }
                                    UnknownFieldSchema unknownFieldSchema52222222 = unknownFieldSchema2;
                                    if (objR != null) {
                                    }
                                    throw th;
                                }
                                extensionRegistryLite2 = extensionRegistryLite3;
                                break;
                            default:
                                if (objF == null) {
                                    objF = unknownFieldSchema3.f(obj3);
                                }
                                if (!unknownFieldSchema3.m(objF, reader3, 0)) {
                                    Object objR3 = objF;
                                    for (int i4 = messageSchema2.j; i4 < messageSchema2.k; i4++) {
                                        objR3 = messageSchema2.r(obj3, messageSchema2.i[i4], objR3, unknownFieldSchema3, obj);
                                    }
                                    if (objR3 != null) {
                                        unknownFieldSchema3.o(obj3, objR3);
                                        return;
                                    }
                                    return;
                                }
                                objG = objF;
                                extensionRegistryLite2 = extensionRegistryLite3;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        unknownFieldSchema2 = unknownFieldSchema3;
                        obj2 = obj3;
                        objG = objF;
                        i = messageSchema2.j;
                        objR = objG;
                        while (i < messageSchema2.k) {
                        }
                        UnknownFieldSchema unknownFieldSchema522222222 = unknownFieldSchema2;
                        if (objR != null) {
                        }
                        throw th;
                    }
                } else {
                    if (iW == Integer.MAX_VALUE) {
                        int i5 = messageSchema2.j;
                        Object objR4 = objG;
                        while (i5 < messageSchema2.k) {
                            objR4 = messageSchema2.r(obj, messageSchema2.i[i5], objR4, unknownFieldSchema, obj);
                            i5++;
                            messageSchema2 = messageSchema2;
                        }
                        if (objR4 != null) {
                            unknownFieldSchema.o(obj, objR4);
                            return;
                        }
                        return;
                    }
                    MessageSchema<T> messageSchema4 = messageSchema2;
                    try {
                        if (messageSchema4.f) {
                            extensionSchema2 = extensionSchema;
                            objB = extensionSchema2.b(extensionRegistryLite2, messageSchema4.e, iW);
                        } else {
                            extensionSchema2 = extensionSchema;
                            objB = null;
                        }
                        if (objB != null) {
                            if (fieldSetD == null) {
                                try {
                                    fieldSetD = extensionSchema.d(obj);
                                } catch (Throwable th15) {
                                    th = th15;
                                    obj2 = obj;
                                    unknownFieldSchema2 = unknownFieldSchema;
                                    messageSchema2 = messageSchema4;
                                }
                            }
                            Object obj6 = objG;
                            FieldSet fieldSet = fieldSetD;
                            try {
                                fieldSetD = fieldSet;
                                objG = extensionSchema2.g(obj, reader, objB, extensionRegistryLite2, fieldSet, obj6, unknownFieldSchema);
                                extensionRegistryLite2 = extensionRegistryLite2;
                                messageSchema2 = messageSchema4;
                            } catch (Throwable th16) {
                                th = th16;
                                obj2 = obj;
                                objF = obj6;
                                unknownFieldSchema4 = unknownFieldSchema;
                                unknownFieldSchema2 = unknownFieldSchema4;
                                messageSchema2 = messageSchema4;
                                objG = objF;
                                i = messageSchema2.j;
                                objR = objG;
                                while (i < messageSchema2.k) {
                                }
                                UnknownFieldSchema unknownFieldSchema5222222222 = unknownFieldSchema2;
                                if (objR != null) {
                                }
                                throw th;
                            }
                        } else {
                            obj2 = obj;
                            objF = objG;
                            unknownFieldSchema4 = unknownFieldSchema;
                            ExtensionRegistryLite extensionRegistryLite4 = extensionRegistryLite2;
                            try {
                                if (unknownFieldSchema4.q(reader)) {
                                    try {
                                        if (!reader.C()) {
                                        }
                                        extensionRegistryLite2 = extensionRegistryLite4;
                                        messageSchema2 = messageSchema4;
                                        objG = objF;
                                    } catch (Throwable th17) {
                                        th = th17;
                                        unknownFieldSchema2 = unknownFieldSchema4;
                                        messageSchema2 = messageSchema4;
                                        objG = objF;
                                        i = messageSchema2.j;
                                        objR = objG;
                                        while (i < messageSchema2.k) {
                                        }
                                        UnknownFieldSchema unknownFieldSchema52222222222 = unknownFieldSchema2;
                                        if (objR != null) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (objF == null) {
                                        objF = unknownFieldSchema4.f(obj2);
                                    }
                                    if (!unknownFieldSchema4.m(objF, reader, 0)) {
                                    }
                                    extensionRegistryLite2 = extensionRegistryLite4;
                                    messageSchema2 = messageSchema4;
                                    objG = objF;
                                }
                            } catch (Throwable th18) {
                                th = th18;
                                messageSchema2 = messageSchema4;
                                unknownFieldSchema2 = unknownFieldSchema4;
                            }
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        obj3 = obj;
                        objF = objG;
                        unknownFieldSchema3 = unknownFieldSchema;
                        messageSchema2 = messageSchema4;
                        unknownFieldSchema2 = unknownFieldSchema3;
                        obj2 = obj3;
                        objG = objF;
                        i = messageSchema2.j;
                        objR = objG;
                        while (i < messageSchema2.k) {
                        }
                        UnknownFieldSchema unknownFieldSchema522222222222 = unknownFieldSchema2;
                        if (objR != null) {
                        }
                        throw th;
                    }
                }
                objG = objF;
            } catch (Throwable th20) {
                th = th20;
                unknownFieldSchema2 = unknownFieldSchema;
                obj2 = obj;
            }
            i = messageSchema2.j;
            objR = objG;
            while (i < messageSchema2.k) {
                objR = messageSchema2.r(obj2, messageSchema2.i[i], objR, unknownFieldSchema2, obj);
                i++;
                messageSchema2 = this;
            }
            UnknownFieldSchema unknownFieldSchema5222222222222 = unknownFieldSchema2;
            if (objR != null) {
                unknownFieldSchema5222222222222.o(obj2, objR);
            }
            throw th;
        }
        unknownFieldSchema2.o(obj2, objR2);
    }

    public final void N(Object obj, int i, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) {
        long jX = X(w0(i));
        Object objH = UnsafeUtil.H(obj, jX);
        MapFieldSchema mapFieldSchema = this.p;
        if (objH == null) {
            objH = mapFieldSchema.e(obj2);
            UnsafeUtil.Y(obj, jX, objH);
        } else if (mapFieldSchema.g(objH)) {
            Object objE = this.p.e(obj2);
            this.p.a(objE, objH);
            UnsafeUtil.Y(obj, jX, objE);
            objH = objE;
        }
        reader.O(this.p.d(objH), this.p.c(obj2), extensionRegistryLite);
    }

    public final void O(Object obj, Object obj2, int i) {
        if (B(obj2, i)) {
            long jX = X(w0(i));
            Unsafe unsafe = r;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                ce1.a(W(i), obj2);
                return;
            }
            Schema schemaW = w(i);
            if (!B(obj, i)) {
                if (H(object)) {
                    Object objF = schemaW.f();
                    schemaW.a(objF, object);
                    unsafe.putObject(obj, jX, objF);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                p0(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!H(object2)) {
                Object objF2 = schemaW.f();
                schemaW.a(objF2, object2);
                unsafe.putObject(obj, jX, objF2);
                object2 = objF2;
            }
            schemaW.a(object2, object);
        }
    }

    public final void P(Object obj, Object obj2, int i) {
        int iW = W(i);
        if (J(obj2, iW, i)) {
            long jX = X(w0(i));
            Unsafe unsafe = r;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                ce1.a(W(i), obj2);
                return;
            }
            Schema schemaW = w(i);
            if (!J(obj, iW, i)) {
                if (H(object)) {
                    Object objF = schemaW.f();
                    schemaW.a(objF, object);
                    unsafe.putObject(obj, jX, objF);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                q0(obj, iW, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!H(object2)) {
                Object objF2 = schemaW.f();
                schemaW.a(objF2, object2);
                unsafe.putObject(obj, jX, objF2);
                object2 = objF2;
            }
            schemaW.a(object2, object);
        }
    }

    public final void Q(Object obj, Object obj2, int i) {
        int iW0 = w0(i);
        long jX = X(iW0);
        int iW = W(i);
        switch (v0(iW0)) {
            case 0:
                if (B(obj2, i)) {
                    UnsafeUtil.U(obj, jX, UnsafeUtil.B(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 1:
                if (B(obj2, i)) {
                    UnsafeUtil.V(obj, jX, UnsafeUtil.C(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 2:
                if (B(obj2, i)) {
                    UnsafeUtil.X(obj, jX, UnsafeUtil.F(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 3:
                if (B(obj2, i)) {
                    UnsafeUtil.X(obj, jX, UnsafeUtil.F(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 4:
                if (B(obj2, i)) {
                    UnsafeUtil.W(obj, jX, UnsafeUtil.D(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 5:
                if (B(obj2, i)) {
                    UnsafeUtil.X(obj, jX, UnsafeUtil.F(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 6:
                if (B(obj2, i)) {
                    UnsafeUtil.W(obj, jX, UnsafeUtil.D(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 7:
                if (B(obj2, i)) {
                    UnsafeUtil.N(obj, jX, UnsafeUtil.u(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 8:
                if (B(obj2, i)) {
                    UnsafeUtil.Y(obj, jX, UnsafeUtil.H(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 9:
                O(obj, obj2, i);
                break;
            case 10:
                if (B(obj2, i)) {
                    UnsafeUtil.Y(obj, jX, UnsafeUtil.H(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 11:
                if (B(obj2, i)) {
                    UnsafeUtil.W(obj, jX, UnsafeUtil.D(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 12:
                if (B(obj2, i)) {
                    UnsafeUtil.W(obj, jX, UnsafeUtil.D(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 13:
                if (B(obj2, i)) {
                    UnsafeUtil.W(obj, jX, UnsafeUtil.D(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 14:
                if (B(obj2, i)) {
                    UnsafeUtil.X(obj, jX, UnsafeUtil.F(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 15:
                if (B(obj2, i)) {
                    UnsafeUtil.W(obj, jX, UnsafeUtil.D(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 16:
                if (B(obj2, i)) {
                    UnsafeUtil.X(obj, jX, UnsafeUtil.F(obj2, jX));
                    p0(obj, i);
                    break;
                }
                break;
            case 17:
                O(obj, obj2, i);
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
                this.m.a(obj, obj2, jX);
                break;
            case 50:
                SchemaUtil.H(this.p, obj, obj2, jX);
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
                if (J(obj2, iW, i)) {
                    UnsafeUtil.Y(obj, jX, UnsafeUtil.H(obj2, jX));
                    q0(obj, iW, i);
                    break;
                }
                break;
            case 60:
                P(obj, obj2, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (J(obj2, iW, i)) {
                    UnsafeUtil.Y(obj, jX, UnsafeUtil.H(obj2, jX));
                    q0(obj, iW, i);
                    break;
                }
                break;
            case 68:
                P(obj, obj2, i);
                break;
        }
    }

    public final Object R(Object obj, int i) {
        Schema schemaW = w(i);
        long jX = X(w0(i));
        if (!B(obj, i)) {
            return schemaW.f();
        }
        Object object = r.getObject(obj, jX);
        if (H(object)) {
            return object;
        }
        Object objF = schemaW.f();
        if (object != null) {
            schemaW.a(objF, object);
        }
        return objF;
    }

    public final Object S(Object obj, int i, int i2) {
        Schema schemaW = w(i2);
        if (!J(obj, i, i2)) {
            return schemaW.f();
        }
        Object object = r.getObject(obj, X(w0(i2)));
        if (H(object)) {
            return object;
        }
        Object objF = schemaW.f();
        if (object != null) {
            schemaW.a(objF, object);
        }
        return objF;
    }

    public final int W(int i) {
        return this.a[i];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void a(Object obj, Object obj2) {
        m(obj);
        obj2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            Q(obj, obj2, i);
        }
        SchemaUtil.I(this.n, obj, obj2);
        if (this.f) {
            SchemaUtil.G(this.o, obj, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Object obj) {
        if (H(obj)) {
            if (obj instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                generatedMessageLite.o();
                generatedMessageLite.n();
                generatedMessageLite.E();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iW0 = w0(i);
                long jX = X(iW0);
                int iV0 = v0(iW0);
                if (iV0 != 9) {
                    if (iV0 != 60 && iV0 != 68) {
                        switch (iV0) {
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
                                this.m.b(obj, jX);
                                break;
                            case 50:
                                Unsafe unsafe = r;
                                Object object = unsafe.getObject(obj, jX);
                                if (object != null) {
                                    unsafe.putObject(obj, jX, this.p.b(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (J(obj, W(i), i)) {
                        w(i).b(r.getObject(obj, jX));
                    }
                } else if (B(obj, i)) {
                    w(i).b(r.getObject(obj, jX));
                }
            }
            this.n.j(obj);
            if (this.f) {
                this.o.f(obj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.j) {
            int i6 = this.i[i4];
            int iW = this.W(i6);
            int iW0 = this.w0(i6);
            int i7 = this.a[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i5 = r.getInt(obj, i8);
                }
                i2 = i5;
                i = i8;
            } else {
                i = i3;
                i2 = i5;
            }
            MessageSchema<T> messageSchema = this;
            Object obj2 = obj;
            if (K(iW0) && !messageSchema.C(obj2, i6, i, i2, i9)) {
                return false;
            }
            int iV0 = v0(iW0);
            if (iV0 == 9 || iV0 == 17) {
                if (messageSchema.C(obj2, i6, i, i2, i9) && !D(obj2, iW0, messageSchema.w(i6))) {
                    return false;
                }
            } else if (iV0 == 27) {
                if (!messageSchema.F(obj2, iW0, i6)) {
                    return false;
                }
            } else if (iV0 == 60 || iV0 == 68) {
                if (messageSchema.J(obj2, iW, i6) && !D(obj2, iW0, messageSchema.w(i6))) {
                    return false;
                }
            } else if (iV0 != 49) {
                if (iV0 == 50 && !messageSchema.G(obj2, iW0, i6)) {
                    return false;
                }
            }
            i4++;
            this = messageSchema;
            obj = obj2;
            i3 = i;
            i5 = i2;
        }
        MessageSchema<T> messageSchema2 = this;
        return !messageSchema2.f || messageSchema2.o.c(obj).p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public boolean d(Object obj, Object obj2) {
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            if (!q(obj, obj2, i)) {
                return false;
            }
        }
        if (!this.n.g(obj).equals(this.n.g(obj2))) {
            return false;
        }
        if (this.f) {
            return this.o.c(obj).equals(this.o.c(obj2));
        }
        return true;
    }

    public final int d0(Object obj, byte[] bArr, int i, int i2, int i3, long j, ArrayDecoders.Registers registers) {
        Unsafe unsafe = r;
        Object objV = v(i3);
        Object object = unsafe.getObject(obj, j);
        if (this.p.g(object)) {
            Object objE = this.p.e(objV);
            this.p.a(objE, object);
            unsafe.putObject(obj, j, objE);
            object = objE;
        }
        return n(bArr, i, i2, this.p.c(objV), this.p.d(object), registers);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public int e(Object obj) {
        int i;
        int iL;
        int iT;
        int iZ;
        int iK;
        int iU0;
        int iW0;
        MessageSchema<T> messageSchema = this;
        Object obj2 = obj;
        Unsafe unsafe = r;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i3 < messageSchema.a.length) {
            int iW02 = messageSchema.w0(i3);
            int iV0 = v0(iW02);
            int iW = messageSchema.W(i3);
            int i7 = messageSchema.a[i3 + 2];
            int i8 = i7 & i2;
            if (iV0 <= 17) {
                if (i8 != i6) {
                    i4 = i8 == i2 ? 0 : unsafe.getInt(obj2, i8);
                    i6 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            int i9 = i5;
            long jX = X(iW02);
            if (iV0 < FieldType.O.e() || iV0 > FieldType.b0.e()) {
                i8 = 0;
            }
            switch (iV0) {
                case 0:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iL = CodedOutputStream.L(iW, 0.0d);
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 1:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iT = CodedOutputStream.T(iW, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        i5 = i9 + iT;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 2:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iZ = CodedOutputStream.Z(iW, unsafe.getLong(obj2, jX));
                        i5 = i9 + iZ;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 3:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iZ = CodedOutputStream.x0(iW, unsafe.getLong(obj2, jX));
                        i5 = i9 + iZ;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 4:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iZ = CodedOutputStream.X(iW, unsafe.getInt(obj2, jX));
                        i5 = i9 + iZ;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 5:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iT = CodedOutputStream.R(iW, 0L);
                        i5 = i9 + iT;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 6:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iT = CodedOutputStream.P(iW, 0);
                        i5 = i9 + iT;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 7:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iT = CodedOutputStream.G(iW, true);
                        i5 = i9 + iT;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 8:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        Object object = unsafe.getObject(obj2, jX);
                        iZ = object instanceof ByteString ? CodedOutputStream.J(iW, (ByteString) object) : CodedOutputStream.s0(iW, (String) object);
                        i5 = i9 + iZ;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 9:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iL = SchemaUtil.q(iW, unsafe.getObject(obj2, jX), messageSchema.w(i3));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 10:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iZ = CodedOutputStream.J(iW, (ByteString) unsafe.getObject(obj2, jX));
                        i5 = i9 + iZ;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 11:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iZ = CodedOutputStream.v0(iW, unsafe.getInt(obj2, jX));
                        i5 = i9 + iZ;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 12:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iZ = CodedOutputStream.N(iW, unsafe.getInt(obj2, jX));
                        i5 = i9 + iZ;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 13:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iT = CodedOutputStream.k0(iW, 0);
                        i5 = i9 + iT;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 14:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iT = CodedOutputStream.m0(iW, 0L);
                        i5 = i9 + iT;
                        messageSchema = this;
                        obj2 = obj;
                        break;
                    }
                    messageSchema = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 15:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iZ = CodedOutputStream.o0(iW, unsafe.getInt(obj2, jX));
                        i5 = i9 + iZ;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 16:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iZ = CodedOutputStream.q0(iW, unsafe.getLong(obj2, jX));
                        i5 = i9 + iZ;
                        messageSchema = this;
                        break;
                    }
                    messageSchema = this;
                    i5 = i9;
                    break;
                case 17:
                    if (messageSchema.C(obj2, i3, i6, i4, i)) {
                        iL = CodedOutputStream.V(iW, (MessageLite) unsafe.getObject(obj2, jX), messageSchema.w(i3));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 18:
                    iL = SchemaUtil.j(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 19:
                    iL = SchemaUtil.h(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 20:
                    iL = SchemaUtil.o(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 21:
                    iL = SchemaUtil.z(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 22:
                    iL = SchemaUtil.m(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 23:
                    iL = SchemaUtil.j(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 24:
                    iL = SchemaUtil.h(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 25:
                    iL = SchemaUtil.c(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 26:
                    iL = SchemaUtil.w(iW, (List) unsafe.getObject(obj2, jX));
                    i5 = i9 + iL;
                    break;
                case 27:
                    iL = SchemaUtil.r(iW, (List) unsafe.getObject(obj2, jX), messageSchema.w(i3));
                    i5 = i9 + iL;
                    break;
                case 28:
                    iL = SchemaUtil.e(iW, (List) unsafe.getObject(obj2, jX));
                    i5 = i9 + iL;
                    break;
                case 29:
                    iL = SchemaUtil.x(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 30:
                    iL = SchemaUtil.f(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 31:
                    iL = SchemaUtil.h(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 32:
                    iL = SchemaUtil.j(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 33:
                    iL = SchemaUtil.s(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 34:
                    iL = SchemaUtil.u(iW, (List) unsafe.getObject(obj2, jX), false);
                    i5 = i9 + iL;
                    break;
                case 35:
                    iK = SchemaUtil.k((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 36:
                    iK = SchemaUtil.i((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 37:
                    iK = SchemaUtil.p((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 38:
                    iK = SchemaUtil.A((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 39:
                    iK = SchemaUtil.n((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 40:
                    iK = SchemaUtil.k((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 41:
                    iK = SchemaUtil.i((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 42:
                    iK = SchemaUtil.d((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 43:
                    iK = SchemaUtil.y((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 44:
                    iK = SchemaUtil.g((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 45:
                    iK = SchemaUtil.i((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 46:
                    iK = SchemaUtil.k((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 47:
                    iK = SchemaUtil.t((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 48:
                    iK = SchemaUtil.v((List) unsafe.getObject(obj2, jX));
                    if (iK > 0) {
                        if (messageSchema.h) {
                            unsafe.putInt(obj2, i8, iK);
                        }
                        iU0 = CodedOutputStream.u0(iW);
                        iW0 = CodedOutputStream.w0(iK);
                        i5 = i9 + iU0 + iW0 + iK;
                        break;
                    }
                    i5 = i9;
                    break;
                case 49:
                    iL = SchemaUtil.l(iW, (List) unsafe.getObject(obj2, jX), messageSchema.w(i3));
                    i5 = i9 + iL;
                    break;
                case 50:
                    iL = messageSchema.p.f(iW, unsafe.getObject(obj2, jX), messageSchema.v(i3));
                    i5 = i9 + iL;
                    break;
                case 51:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.L(iW, 0.0d);
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 52:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.T(iW, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 53:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.Z(iW, c0(obj2, jX));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 54:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.x0(iW, c0(obj2, jX));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 55:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.X(iW, b0(obj2, jX));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 56:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.R(iW, 0L);
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 57:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.P(iW, 0);
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 58:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.G(iW, true);
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 59:
                    if (messageSchema.J(obj2, iW, i3)) {
                        Object object2 = unsafe.getObject(obj2, jX);
                        iL = object2 instanceof ByteString ? CodedOutputStream.J(iW, (ByteString) object2) : CodedOutputStream.s0(iW, (String) object2);
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 60:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = SchemaUtil.q(iW, unsafe.getObject(obj2, jX), messageSchema.w(i3));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 61:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.J(iW, (ByteString) unsafe.getObject(obj2, jX));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 62:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.v0(iW, b0(obj2, jX));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 63:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.N(iW, b0(obj2, jX));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 64:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.k0(iW, 0);
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 65:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.m0(iW, 0L);
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 66:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.o0(iW, b0(obj2, jX));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 67:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.q0(iW, c0(obj2, jX));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                case 68:
                    if (messageSchema.J(obj2, iW, i3)) {
                        iL = CodedOutputStream.V(iW, (MessageLite) unsafe.getObject(obj2, jX), messageSchema.w(i3));
                        i5 = i9 + iL;
                        break;
                    }
                    i5 = i9;
                    break;
                default:
                    i5 = i9;
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        int iY = i5 + messageSchema.y(messageSchema.n, obj2);
        return messageSchema.f ? iY + messageSchema.o.c(obj2).l() : iY;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0410 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x043e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int e0(Object obj, byte[] bArr, int i, int i2, int i3, ArrayDecoders.Registers registers) {
        Object obj2;
        int i4;
        int i5;
        Unsafe unsafe;
        MessageSchema<T> messageSchema;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayDecoders.Registers registers2;
        Object obj3;
        int iH;
        int i12;
        long j;
        ArrayDecoders.Registers registers3;
        int i13;
        Unsafe unsafe2;
        int i14;
        byte[] bArr2;
        int i15;
        Unsafe unsafe3;
        ArrayDecoders.Registers registers4;
        Object obj4;
        byte[] bArr3;
        int iM;
        int i16;
        byte[] bArr4;
        int i17;
        ArrayDecoders.Registers registers5;
        int i18;
        int i19;
        MessageSchema<T> messageSchema2 = this;
        Object obj5 = obj;
        byte[] bArr5 = bArr;
        int i20 = i2;
        ArrayDecoders.Registers registers6 = registers;
        m(obj5);
        Unsafe unsafe4 = r;
        int i21 = -1;
        int iO = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1048575;
        while (true) {
            if (iO < i20) {
                int I = iO + 1;
                int i27 = bArr5[iO];
                if (i27 < 0) {
                    I = ArrayDecoders.I(i27, bArr5, I, registers6);
                    i27 = registers6.a;
                }
                int i28 = I;
                i25 = i27;
                int i29 = i25 >>> 3;
                int i30 = i25 & 7;
                int iI0 = i29 > i22 ? messageSchema2.i0(i29, i23 / 3) : messageSchema2.h0(i29);
                if (iI0 == i21) {
                    i7 = i28;
                    i5 = i26;
                    unsafe = unsafe4;
                    i8 = i21;
                    i9 = i29;
                    i10 = 0;
                    messageSchema = messageSchema2;
                    i11 = i25;
                } else {
                    int i31 = messageSchema2.a[iI0 + 1];
                    int i32 = i21;
                    int iV0 = v0(i31);
                    long jX = X(i31);
                    if (iV0 <= 17) {
                        int i33 = messageSchema2.a[iI0 + 2];
                        int i34 = 1 << (i33 >>> 20);
                        int i35 = i33 & 1048575;
                        if (i35 != i26) {
                            i9 = i29;
                            j = jX;
                            if (i26 != 1048575) {
                                unsafe4.putInt(obj5, i26, i24);
                            }
                            i24 = i35 == 1048575 ? 0 : unsafe4.getInt(obj5, i35);
                        } else {
                            j = jX;
                            i9 = i29;
                            i35 = i26;
                        }
                        switch (iV0) {
                            case 0:
                                registers3 = registers;
                                i13 = iI0;
                                unsafe2 = unsafe4;
                                i14 = i28;
                                long j2 = j;
                                bArr2 = bArr;
                                if (i30 == 1) {
                                    UnsafeUtil.U(obj5, j2, ArrayDecoders.e(bArr2, i14));
                                    i15 = i14 + 8;
                                    i24 |= i34;
                                    Unsafe unsafe5 = unsafe2;
                                    iO = i15;
                                    bArr5 = bArr2;
                                    unsafe4 = unsafe5;
                                    i20 = i2;
                                    registers6 = registers3;
                                    i26 = i35;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    break;
                                } else {
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3 && i3 != 0) {
                                        obj2 = obj;
                                        i4 = i2;
                                        i25 = i11;
                                        i6 = i7;
                                        break;
                                    } else {
                                        if (!messageSchema.f || registers2.d == ExtensionRegistryLite.b()) {
                                            obj3 = obj;
                                            iH = ArrayDecoders.H(i11, bArr, i7, i2, x(obj3), registers);
                                            i12 = i2;
                                        } else {
                                            iH = ArrayDecoders.h(i11, bArr, i7, i2, obj, messageSchema.e, messageSchema.n, registers2);
                                            obj3 = obj;
                                            i12 = i2;
                                        }
                                        iO = iH;
                                        bArr5 = bArr;
                                        i25 = i11;
                                        obj5 = obj3;
                                        i20 = i12;
                                        i23 = i10;
                                        messageSchema2 = messageSchema;
                                        i26 = i5;
                                        i21 = i8;
                                        i22 = i9;
                                        unsafe4 = unsafe;
                                        registers6 = registers;
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                registers3 = registers;
                                i13 = iI0;
                                unsafe2 = unsafe4;
                                i14 = i28;
                                long j3 = j;
                                bArr2 = bArr;
                                if (i30 == 5) {
                                    UnsafeUtil.V(obj5, j3, ArrayDecoders.m(bArr2, i14));
                                    i15 = i14 + 4;
                                    i24 |= i34;
                                    Unsafe unsafe52 = unsafe2;
                                    iO = i15;
                                    bArr5 = bArr2;
                                    unsafe4 = unsafe52;
                                    i20 = i2;
                                    registers6 = registers3;
                                    i26 = i35;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    break;
                                } else {
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                        obj3 = obj;
                                        iH = ArrayDecoders.H(i11, bArr, i7, i2, x(obj3), registers);
                                        i12 = i2;
                                        iO = iH;
                                        bArr5 = bArr;
                                        i25 = i11;
                                        obj5 = obj3;
                                        i20 = i12;
                                        i23 = i10;
                                        messageSchema2 = messageSchema;
                                        i26 = i5;
                                        i21 = i8;
                                        i22 = i9;
                                        unsafe4 = unsafe;
                                        registers6 = registers;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                            case 3:
                                registers3 = registers;
                                i13 = iI0;
                                unsafe3 = unsafe4;
                                i14 = i28;
                                long j4 = j;
                                if (i30 == 0) {
                                    int iM2 = ArrayDecoders.M(bArr, i14, registers3);
                                    Object obj6 = obj5;
                                    unsafe3.putLong(obj6, j4, registers3.b);
                                    obj5 = obj6;
                                    i24 |= i34;
                                    i20 = i2;
                                    bArr5 = bArr;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    unsafe4 = unsafe3;
                                    iO = iM2;
                                    registers6 = registers3;
                                    i26 = i35;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 4:
                            case 11:
                                registers3 = registers;
                                i13 = iI0;
                                unsafe3 = unsafe4;
                                i14 = i28;
                                long j5 = j;
                                if (i30 == 0) {
                                    int iJ = ArrayDecoders.J(bArr, i14, registers3);
                                    unsafe3.putInt(obj5, j5, registers3.a);
                                    i24 |= i34;
                                    unsafe4 = unsafe3;
                                    bArr5 = bArr;
                                    i20 = i2;
                                    iO = iJ;
                                    registers6 = registers3;
                                    i26 = i35;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 5:
                            case 14:
                                Object obj7 = obj5;
                                i13 = iI0;
                                i14 = i28;
                                long j6 = j;
                                if (i30 == 1) {
                                    Unsafe unsafe6 = unsafe4;
                                    registers3 = registers;
                                    unsafe6.putLong(obj7, j6, ArrayDecoders.k(bArr, i14));
                                    obj5 = obj7;
                                    iO = i14 + 8;
                                    i24 |= i34;
                                    unsafe4 = unsafe6;
                                    bArr5 = bArr;
                                    i20 = i2;
                                    registers6 = registers3;
                                    i26 = i35;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    break;
                                } else {
                                    unsafe3 = unsafe4;
                                    registers3 = registers;
                                    unsafe2 = unsafe3;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 6:
                            case 13:
                                registers4 = registers;
                                obj4 = obj5;
                                i13 = iI0;
                                i14 = i28;
                                long j7 = j;
                                bArr3 = bArr;
                                if (i30 == 5) {
                                    unsafe4.putInt(obj4, j7, ArrayDecoders.i(bArr3, i14));
                                    iM = i14 + 4;
                                    i24 |= i34;
                                    i20 = i2;
                                    registers6 = registers4;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    iO = iM;
                                    bArr5 = bArr3;
                                    obj5 = obj4;
                                    i26 = i35;
                                    break;
                                } else {
                                    registers3 = registers4;
                                    unsafe2 = unsafe4;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 7:
                                registers4 = registers;
                                obj4 = obj5;
                                i13 = iI0;
                                i16 = i28;
                                long j8 = j;
                                bArr3 = bArr;
                                if (i30 == 0) {
                                    iM = ArrayDecoders.M(bArr3, i16, registers4);
                                    UnsafeUtil.N(obj4, j8, registers4.b != 0);
                                    i24 |= i34;
                                    i20 = i2;
                                    registers6 = registers4;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    iO = iM;
                                    bArr5 = bArr3;
                                    obj5 = obj4;
                                    i26 = i35;
                                    break;
                                } else {
                                    registers3 = registers4;
                                    unsafe2 = unsafe4;
                                    i14 = i16;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 8:
                                registers4 = registers;
                                obj4 = obj5;
                                i13 = iI0;
                                i16 = i28;
                                long j9 = j;
                                bArr3 = bArr;
                                if (i30 == 2) {
                                    iM = A(i31) ? ArrayDecoders.G(bArr3, i16, registers4) : ArrayDecoders.D(bArr3, i16, registers4);
                                    unsafe4.putObject(obj4, j9, registers4.c);
                                    i24 |= i34;
                                    i20 = i2;
                                    registers6 = registers4;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    iO = iM;
                                    bArr5 = bArr3;
                                    obj5 = obj4;
                                    i26 = i35;
                                    break;
                                } else {
                                    registers3 = registers4;
                                    unsafe2 = unsafe4;
                                    i14 = i16;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 9:
                                i13 = iI0;
                                Unsafe unsafe7 = unsafe4;
                                if (i30 == 2) {
                                    Object obj8 = obj5;
                                    Object objR = messageSchema2.R(obj8, i13);
                                    obj4 = obj8;
                                    unsafe4 = unsafe7;
                                    iM = ArrayDecoders.P(objR, messageSchema2.w(i13), bArr, i28, i2, registers);
                                    bArr3 = bArr;
                                    registers4 = registers;
                                    messageSchema2.t0(obj4, i13, objR);
                                    i24 |= i34;
                                    i20 = i2;
                                    registers6 = registers4;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    iO = iM;
                                    bArr5 = bArr3;
                                    obj5 = obj4;
                                    i26 = i35;
                                    break;
                                } else {
                                    obj4 = obj5;
                                    bArr3 = bArr;
                                    unsafe4 = unsafe7;
                                    i16 = i28;
                                    registers4 = registers;
                                    registers3 = registers4;
                                    unsafe2 = unsafe4;
                                    i14 = i16;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 10:
                                bArr4 = bArr;
                                i13 = iI0;
                                unsafe3 = unsafe4;
                                i17 = i28;
                                long j10 = j;
                                registers5 = registers;
                                if (i30 == 2) {
                                    iO = ArrayDecoders.c(bArr4, i17, registers5);
                                    unsafe3.putObject(obj5, j10, registers5.c);
                                    i24 |= i34;
                                    i20 = i2;
                                    registers6 = registers5;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    unsafe4 = unsafe3;
                                    bArr5 = bArr4;
                                    i26 = i35;
                                    break;
                                } else {
                                    registers3 = registers5;
                                    i14 = i17;
                                    unsafe2 = unsafe3;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 12:
                                bArr4 = bArr;
                                i13 = iI0;
                                unsafe3 = unsafe4;
                                i17 = i28;
                                long j11 = j;
                                registers5 = registers;
                                if (i30 == 0) {
                                    iO = ArrayDecoders.J(bArr4, i17, registers5);
                                    int i36 = registers5.a;
                                    Internal.EnumVerifier enumVerifierU = messageSchema2.u(i13);
                                    if (!E(i31) || enumVerifierU == null || enumVerifierU.isInRange(i36)) {
                                        unsafe3.putInt(obj5, j11, i36);
                                        i24 |= i34;
                                        i20 = i2;
                                        registers6 = registers5;
                                        i23 = i13;
                                        i21 = i32;
                                        i22 = i9;
                                        unsafe4 = unsafe3;
                                        bArr5 = bArr4;
                                        i26 = i35;
                                        break;
                                    } else {
                                        x(obj5).n(i25, Long.valueOf(i36));
                                        i20 = i2;
                                        registers6 = registers5;
                                        i23 = i13;
                                        i21 = i32;
                                        i22 = i9;
                                        unsafe4 = unsafe3;
                                        bArr5 = bArr4;
                                        i26 = i35;
                                    }
                                } else {
                                    registers3 = registers5;
                                    i14 = i17;
                                    unsafe2 = unsafe3;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                i13 = iI0;
                                unsafe3 = unsafe4;
                                i17 = i28;
                                long j12 = j;
                                registers5 = registers;
                                if (i30 == 0) {
                                    iO = ArrayDecoders.J(bArr4, i17, registers5);
                                    unsafe3.putInt(obj5, j12, CodedInputStream.d(registers5.a));
                                    i24 |= i34;
                                    i20 = i2;
                                    registers6 = registers5;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    unsafe4 = unsafe3;
                                    bArr5 = bArr4;
                                    i26 = i35;
                                    break;
                                } else {
                                    registers3 = registers5;
                                    i14 = i17;
                                    unsafe2 = unsafe3;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 16:
                                bArr4 = bArr;
                                i13 = iI0;
                                i17 = i28;
                                if (i30 == 0) {
                                    int iM3 = ArrayDecoders.M(bArr4, i17, registers);
                                    Object obj9 = obj5;
                                    Unsafe unsafe8 = unsafe4;
                                    registers5 = registers;
                                    unsafe8.putLong(obj9, j, CodedInputStream.e(registers.b));
                                    unsafe3 = unsafe8;
                                    obj5 = obj9;
                                    i24 |= i34;
                                    i20 = i2;
                                    iO = iM3;
                                    registers6 = registers5;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    unsafe4 = unsafe3;
                                    bArr5 = bArr4;
                                    i26 = i35;
                                    break;
                                } else {
                                    Unsafe unsafe9 = unsafe4;
                                    registers5 = registers;
                                    unsafe3 = unsafe9;
                                    registers3 = registers5;
                                    i14 = i17;
                                    unsafe2 = unsafe3;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            case 17:
                                if (i30 == 3) {
                                    Object objR2 = messageSchema2.R(obj5, iI0);
                                    i13 = iI0;
                                    iO = ArrayDecoders.O(objR2, messageSchema2.w(iI0), bArr, i28, i2, (i9 << 3) | 4, registers);
                                    messageSchema2.t0(obj5, i13, objR2);
                                    i24 |= i34;
                                    i20 = i2;
                                    registers6 = registers;
                                    bArr5 = bArr;
                                    i26 = i35;
                                    i23 = i13;
                                    i21 = i32;
                                    i22 = i9;
                                    break;
                                } else {
                                    i13 = iI0;
                                    registers3 = registers;
                                    unsafe2 = unsafe4;
                                    i14 = i28;
                                    messageSchema = messageSchema2;
                                    unsafe = unsafe2;
                                    i5 = i35;
                                    i11 = i25;
                                    i7 = i14;
                                    i8 = i32;
                                    registers2 = registers3;
                                    i10 = i13;
                                    if (i11 != i3) {
                                    }
                                    if (messageSchema.f) {
                                    }
                                }
                                break;
                            default:
                                registers3 = registers;
                                i13 = iI0;
                                unsafe2 = unsafe4;
                                i14 = i28;
                                messageSchema = messageSchema2;
                                unsafe = unsafe2;
                                i5 = i35;
                                i11 = i25;
                                i7 = i14;
                                i8 = i32;
                                registers2 = registers3;
                                i10 = i13;
                                if (i11 != i3) {
                                }
                                if (messageSchema.f) {
                                }
                                break;
                        }
                    } else {
                        int i37 = i26;
                        i9 = i29;
                        i10 = iI0;
                        Unsafe unsafe10 = unsafe4;
                        if (iV0 != 27) {
                            i18 = i28;
                            if (iV0 <= 49) {
                                unsafe = unsafe10;
                                i5 = i37;
                                i8 = i32;
                                i19 = i24;
                                int iG0 = messageSchema2.g0(obj, bArr, i18, i2, i25, i9, i30, i10, i31, iV0, jX, registers);
                                i25 = i25;
                                if (iG0 != i18) {
                                    messageSchema2 = this;
                                    obj5 = obj;
                                    bArr5 = bArr;
                                    i20 = i2;
                                    iO = iG0;
                                    i23 = i10;
                                    i26 = i5;
                                    i24 = i19;
                                    i21 = i8;
                                    i22 = i9;
                                    unsafe4 = unsafe;
                                    registers6 = registers;
                                } else {
                                    messageSchema = this;
                                    i7 = iG0;
                                }
                            } else {
                                i25 = i25;
                                unsafe = unsafe10;
                                i5 = i37;
                                i8 = i32;
                                i19 = i24;
                                if (iV0 != 50) {
                                    registers2 = registers;
                                    int iF0 = f0(obj, bArr, i18, i2, i25, i9, i30, i31, iV0, jX, i10, registers2);
                                    messageSchema = this;
                                    i11 = i25;
                                    i10 = i10;
                                    if (iF0 != i18) {
                                        obj5 = obj;
                                        bArr5 = bArr;
                                        i20 = i2;
                                        iO = iF0;
                                        i23 = i10;
                                        registers6 = registers2;
                                        i26 = i5;
                                        i24 = i19;
                                        i21 = i8;
                                        i22 = i9;
                                        i25 = i11;
                                        messageSchema2 = messageSchema;
                                    } else {
                                        i7 = iF0;
                                        i24 = i19;
                                        if (i11 != i3) {
                                        }
                                        if (messageSchema.f) {
                                        }
                                    }
                                } else if (i30 == 2) {
                                    int iD0 = d0(obj, bArr, i18, i2, i10, jX, registers);
                                    i10 = i10;
                                    if (iD0 != i18) {
                                        messageSchema2 = this;
                                        obj5 = obj;
                                        bArr5 = bArr;
                                        i20 = i2;
                                        registers6 = registers;
                                        iO = iD0;
                                        i23 = i10;
                                        i26 = i5;
                                        i24 = i19;
                                        i21 = i8;
                                        i22 = i9;
                                    } else {
                                        messageSchema = this;
                                        i7 = iD0;
                                    }
                                } else {
                                    messageSchema = this;
                                    i7 = i18;
                                }
                                unsafe4 = unsafe;
                            }
                        } else if (i30 == 2) {
                            Internal.ProtobufList protobufListMutableCopyWithCapacity = (Internal.ProtobufList) unsafe10.getObject(obj5, jX);
                            if (!protobufListMutableCopyWithCapacity.isModifiable()) {
                                int size = protobufListMutableCopyWithCapacity.size();
                                protobufListMutableCopyWithCapacity = protobufListMutableCopyWithCapacity.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
                                unsafe10.putObject(obj5, jX, protobufListMutableCopyWithCapacity);
                            }
                            unsafe4 = unsafe10;
                            registers6 = registers;
                            i20 = i2;
                            iO = ArrayDecoders.r(messageSchema2.w(i10), i25, bArr, i28, i2, protobufListMutableCopyWithCapacity, registers6);
                            i23 = i10;
                            i26 = i37;
                            i21 = i32;
                            i22 = i9;
                            obj5 = obj;
                            bArr5 = bArr;
                        } else {
                            unsafe = unsafe10;
                            i5 = i37;
                            i18 = i28;
                            i8 = i32;
                            i19 = i24;
                            messageSchema = this;
                            i7 = i18;
                        }
                        i11 = i25;
                        i24 = i19;
                    }
                }
                registers2 = registers;
                if (i11 != i3) {
                }
                if (messageSchema.f) {
                }
            } else {
                obj2 = obj5;
                i4 = i20;
                i5 = i26;
                unsafe = unsafe4;
                messageSchema = messageSchema2;
                i6 = iO;
            }
        }
        int i38 = i5;
        if (i38 != 1048575) {
            unsafe.putInt(obj2, i38, i24);
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i39 = messageSchema.j; i39 < messageSchema.k; i39++) {
            unknownFieldSetLite = (UnknownFieldSetLite) messageSchema.r(obj2, messageSchema.i[i39], unknownFieldSetLite, messageSchema.n, obj);
        }
        Object obj10 = obj2;
        MessageSchema<T> messageSchema3 = messageSchema;
        if (unknownFieldSetLite != null) {
            messageSchema3.n.o(obj10, unknownFieldSetLite);
        }
        if (i3 == 0) {
            if (i6 != i4) {
                throw InvalidProtocolBufferException.h();
            }
        } else if (i6 > i4 || i25 != i3) {
            throw InvalidProtocolBufferException.h();
        }
        return i6;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public Object f() {
        return this.l.a(this.e);
    }

    public final int f0(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        Unsafe unsafe = r;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(ArrayDecoders.e(bArr, i)));
                int i9 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(ArrayDecoders.m(bArr, i)));
                int i10 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iM = ArrayDecoders.M(bArr, i, registers);
                unsafe.putObject(obj, j, Long.valueOf(registers.b));
                unsafe.putInt(obj, j2, i4);
                return iM;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iJ = ArrayDecoders.J(bArr, i, registers);
                unsafe.putObject(obj, j, Integer.valueOf(registers.a));
                unsafe.putInt(obj, j2, i4);
                return iJ;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(ArrayDecoders.k(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(ArrayDecoders.i(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iM2 = ArrayDecoders.M(bArr, i, registers);
                unsafe.putObject(obj, j, Boolean.valueOf(registers.b != 0));
                unsafe.putInt(obj, j2, i4);
                return iM2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iJ2 = ArrayDecoders.J(bArr, i, registers);
                int i13 = registers.a;
                if (i13 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !Utf8.u(bArr, iJ2, iJ2 + i13)) {
                        throw InvalidProtocolBufferException.d();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iJ2, i13, Internal.b));
                    iJ2 += i13;
                }
                unsafe.putInt(obj, j2, i4);
                return iJ2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objS = S(obj, i4, i8);
                int iP = ArrayDecoders.P(objS, w(i8), bArr, i, i2, registers);
                u0(obj, i4, i8, objS);
                return iP;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iC = ArrayDecoders.c(bArr, i, registers);
                unsafe.putObject(obj, j, registers.c);
                unsafe.putInt(obj, j2, i4);
                return iC;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iJ3 = ArrayDecoders.J(bArr, i, registers);
                int i14 = registers.a;
                Internal.EnumVerifier enumVerifierU = u(i8);
                if (enumVerifierU != null && !enumVerifierU.isInRange(i14)) {
                    x(obj).n(i3, Long.valueOf(i14));
                    return iJ3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i14));
                unsafe.putInt(obj, j2, i4);
                return iJ3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iJ4 = ArrayDecoders.J(bArr, i, registers);
                unsafe.putObject(obj, j, Integer.valueOf(CodedInputStream.d(registers.a)));
                unsafe.putInt(obj, j2, i4);
                return iJ4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iM3 = ArrayDecoders.M(bArr, i, registers);
                unsafe.putObject(obj, j, Long.valueOf(CodedInputStream.e(registers.b)));
                unsafe.putInt(obj, j2, i4);
                return iM3;
            case 68:
                if (i5 == 3) {
                    Object objS2 = S(obj, i4, i8);
                    int iO = ArrayDecoders.O(objS2, w(i8), bArr, i, i2, (i3 & (-8)) | 4, registers);
                    u0(obj, i4, i8, objS2);
                    return iO;
                }
                break;
        }
        return i;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public int g(Object obj) {
        int i;
        int iF;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iW0 = w0(i3);
            int iW = W(i3);
            long jX = X(iW0);
            int iHashCode = 37;
            switch (v0(iW0)) {
                case 0:
                    i = i2 * 53;
                    iF = Internal.f(Double.doubleToLongBits(UnsafeUtil.B(obj, jX)));
                    i2 = i + iF;
                    break;
                case 1:
                    i = i2 * 53;
                    iF = Float.floatToIntBits(UnsafeUtil.C(obj, jX));
                    i2 = i + iF;
                    break;
                case 2:
                    i = i2 * 53;
                    iF = Internal.f(UnsafeUtil.F(obj, jX));
                    i2 = i + iF;
                    break;
                case 3:
                    i = i2 * 53;
                    iF = Internal.f(UnsafeUtil.F(obj, jX));
                    i2 = i + iF;
                    break;
                case 4:
                    i = i2 * 53;
                    iF = UnsafeUtil.D(obj, jX);
                    i2 = i + iF;
                    break;
                case 5:
                    i = i2 * 53;
                    iF = Internal.f(UnsafeUtil.F(obj, jX));
                    i2 = i + iF;
                    break;
                case 6:
                    i = i2 * 53;
                    iF = UnsafeUtil.D(obj, jX);
                    i2 = i + iF;
                    break;
                case 7:
                    i = i2 * 53;
                    iF = Internal.c(UnsafeUtil.u(obj, jX));
                    i2 = i + iF;
                    break;
                case 8:
                    i = i2 * 53;
                    iF = ((String) UnsafeUtil.H(obj, jX)).hashCode();
                    i2 = i + iF;
                    break;
                case 9:
                    Object objH = UnsafeUtil.H(obj, jX);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iF = UnsafeUtil.H(obj, jX).hashCode();
                    i2 = i + iF;
                    break;
                case 11:
                    i = i2 * 53;
                    iF = UnsafeUtil.D(obj, jX);
                    i2 = i + iF;
                    break;
                case 12:
                    i = i2 * 53;
                    iF = UnsafeUtil.D(obj, jX);
                    i2 = i + iF;
                    break;
                case 13:
                    i = i2 * 53;
                    iF = UnsafeUtil.D(obj, jX);
                    i2 = i + iF;
                    break;
                case 14:
                    i = i2 * 53;
                    iF = Internal.f(UnsafeUtil.F(obj, jX));
                    i2 = i + iF;
                    break;
                case 15:
                    i = i2 * 53;
                    iF = UnsafeUtil.D(obj, jX);
                    i2 = i + iF;
                    break;
                case 16:
                    i = i2 * 53;
                    iF = Internal.f(UnsafeUtil.F(obj, jX));
                    i2 = i + iF;
                    break;
                case 17:
                    Object objH2 = UnsafeUtil.H(obj, jX);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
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
                    i = i2 * 53;
                    iF = UnsafeUtil.H(obj, jX).hashCode();
                    i2 = i + iF;
                    break;
                case 50:
                    i = i2 * 53;
                    iF = UnsafeUtil.H(obj, jX).hashCode();
                    i2 = i + iF;
                    break;
                case 51:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = Internal.f(Double.doubleToLongBits(Z(obj, jX)));
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = Float.floatToIntBits(a0(obj, jX));
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = Internal.f(c0(obj, jX));
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = Internal.f(c0(obj, jX));
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = b0(obj, jX);
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = Internal.f(c0(obj, jX));
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = b0(obj, jX);
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = Internal.c(Y(obj, jX));
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = ((String) UnsafeUtil.H(obj, jX)).hashCode();
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = UnsafeUtil.H(obj, jX).hashCode();
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = UnsafeUtil.H(obj, jX).hashCode();
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = b0(obj, jX);
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = b0(obj, jX);
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = b0(obj, jX);
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = Internal.f(c0(obj, jX));
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = b0(obj, jX);
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = Internal.f(c0(obj, jX));
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (J(obj, iW, i3)) {
                        i = i2 * 53;
                        iF = UnsafeUtil.H(obj, jX).hashCode();
                        i2 = i + iF;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i2 * 53) + this.n.g(obj).hashCode();
        return this.f ? (iHashCode2 * 53) + this.o.c(obj).hashCode() : iHashCode2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int g0(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        int iK;
        Unsafe unsafe = r;
        Internal.ProtobufList protobufListMutableCopyWithCapacity = (Internal.ProtobufList) unsafe.getObject(obj, j2);
        if (!protobufListMutableCopyWithCapacity.isModifiable()) {
            protobufListMutableCopyWithCapacity = protobufListMutableCopyWithCapacity.mutableCopyWithCapacity(protobufListMutableCopyWithCapacity.size() * 2);
            unsafe.putObject(obj, j2, protobufListMutableCopyWithCapacity);
        }
        Internal.ProtobufList protobufList = protobufListMutableCopyWithCapacity;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return ArrayDecoders.t(bArr, i, protobufList, registers);
                }
                if (i5 == 1) {
                    return ArrayDecoders.f(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    return ArrayDecoders.w(bArr, i, protobufList, registers);
                }
                if (i5 == 5) {
                    return ArrayDecoders.n(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return ArrayDecoders.A(bArr, i, protobufList, registers);
                }
                if (i5 == 0) {
                    return ArrayDecoders.N(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return ArrayDecoders.z(bArr, i, protobufList, registers);
                }
                if (i5 == 0) {
                    return ArrayDecoders.K(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return ArrayDecoders.v(bArr, i, protobufList, registers);
                }
                if (i5 == 1) {
                    return ArrayDecoders.l(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return ArrayDecoders.u(bArr, i, protobufList, registers);
                }
                if (i5 == 5) {
                    return ArrayDecoders.j(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    return ArrayDecoders.s(bArr, i, protobufList, registers);
                }
                if (i5 == 0) {
                    return ArrayDecoders.b(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 26:
                if (i5 == 2) {
                    return (j & 536870912) == 0 ? ArrayDecoders.E(i3, bArr, i, i2, protobufList, registers) : ArrayDecoders.F(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return ArrayDecoders.r(w(i6), i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    return ArrayDecoders.d(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iK = ArrayDecoders.K(i3, bArr, i, i2, protobufList, registers);
                    }
                    return i;
                }
                iK = ArrayDecoders.z(bArr, i, protobufList, registers);
                SchemaUtil.C(obj, i4, protobufList, u(i6), null, this.n);
                return iK;
            case 33:
            case 47:
                if (i5 == 2) {
                    return ArrayDecoders.x(bArr, i, protobufList, registers);
                }
                if (i5 == 0) {
                    return ArrayDecoders.B(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    return ArrayDecoders.y(bArr, i, protobufList, registers);
                }
                if (i5 == 0) {
                    return ArrayDecoders.C(i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            case 49:
                if (i5 == 3) {
                    return ArrayDecoders.p(w(i6), i3, bArr, i, i2, protobufList, registers);
                }
                return i;
            default:
                return i;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void h(Object obj, byte[] bArr, int i, int i2, ArrayDecoders.Registers registers) {
        e0(obj, bArr, i, i2, 0, registers);
    }

    public final int h0(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return r0(i, 0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void i(Object obj, Writer writer) {
        if (writer.e() == Writer.FieldOrder.DESCENDING) {
            y0(obj, writer);
        } else {
            x0(obj, writer);
        }
    }

    public final int i0(int i, int i2) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return r0(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void j(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        extensionRegistryLite.getClass();
        m(obj);
        M(this.n, this.o, obj, reader, extensionRegistryLite);
    }

    public final int j0(int i) {
        return this.a[i + 2];
    }

    public final boolean k(Object obj, Object obj2, int i) {
        return B(obj, i) == B(obj2, i);
    }

    public final void k0(Object obj, long j, Reader reader, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.P(this.m.c(obj, j), schema, extensionRegistryLite);
    }

    public final void l0(Object obj, int i, Reader reader, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        reader.K(this.m.c(obj, X(i)), schema, extensionRegistryLite);
    }

    public final void m0(Object obj, int i, Reader reader) {
        if (A(i)) {
            UnsafeUtil.Y(obj, X(i), reader.H());
        } else if (this.g) {
            UnsafeUtil.Y(obj, X(i), reader.v());
        } else {
            UnsafeUtil.Y(obj, X(i), reader.z());
        }
    }

    public final int n(byte[] bArr, int i, int i2, MapEntryLite.Metadata metadata, Map map, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        int iJ = ArrayDecoders.J(bArr, i, registers);
        int i3 = registers.a;
        if (i3 < 0 || i3 > i2 - iJ) {
            throw InvalidProtocolBufferException.m();
        }
        int i4 = iJ + i3;
        Object obj = metadata.b;
        Object obj2 = metadata.d;
        while (iJ < i4) {
            int I = iJ + 1;
            int i5 = bArr[iJ];
            if (i5 < 0) {
                I = ArrayDecoders.I(i5, bArr, I, registers);
                i5 = registers.a;
            }
            int i6 = I;
            int i7 = i5 >>> 3;
            int i8 = i5 & 7;
            if (i7 != 1) {
                if (i7 == 2 && i8 == metadata.c.f()) {
                    iJ = o(bArr, i6, i2, metadata.c, metadata.d.getClass(), registers);
                    obj2 = registers.c;
                } else {
                    iJ = ArrayDecoders.Q(i5, bArr, i6, i2, registers);
                }
            } else if (i8 == metadata.a.f()) {
                iJ = o(bArr, i6, i2, metadata.a, null, registers);
                obj = registers.c;
            } else {
                iJ = ArrayDecoders.Q(i5, bArr, i6, i2, registers);
            }
        }
        if (iJ != i4) {
            throw InvalidProtocolBufferException.h();
        }
        map.put(obj, obj2);
        return i4;
    }

    public final void n0(Object obj, int i, Reader reader) {
        boolean zA = A(i);
        ListFieldSchema listFieldSchema = this.m;
        if (zA) {
            reader.y(listFieldSchema.c(obj, X(i)));
        } else {
            reader.x(listFieldSchema.c(obj, X(i)));
        }
    }

    public final int o(byte[] bArr, int i, int i2, WireFormat.FieldType fieldType, Class cls, ArrayDecoders.Registers registers) {
        switch (AnonymousClass1.a[fieldType.ordinal()]) {
            case 1:
                int iM = ArrayDecoders.M(bArr, i, registers);
                registers.c = Boolean.valueOf(registers.b != 0);
                return iM;
            case 2:
                return ArrayDecoders.c(bArr, i, registers);
            case 3:
                registers.c = Double.valueOf(ArrayDecoders.e(bArr, i));
                return i + 8;
            case 4:
            case 5:
                registers.c = Integer.valueOf(ArrayDecoders.i(bArr, i));
                return i + 4;
            case 6:
            case 7:
                registers.c = Long.valueOf(ArrayDecoders.k(bArr, i));
                return i + 8;
            case 8:
                registers.c = Float.valueOf(ArrayDecoders.m(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iJ = ArrayDecoders.J(bArr, i, registers);
                registers.c = Integer.valueOf(registers.a);
                return iJ;
            case 12:
            case 13:
                int iM2 = ArrayDecoders.M(bArr, i, registers);
                registers.c = Long.valueOf(registers.b);
                return iM2;
            case 14:
                return ArrayDecoders.q(Protobuf.a().c(cls), bArr, i, i2, registers);
            case 15:
                int iJ2 = ArrayDecoders.J(bArr, i, registers);
                registers.c = Integer.valueOf(CodedInputStream.d(registers.a));
                return iJ2;
            case 16:
                int iM3 = ArrayDecoders.M(bArr, i, registers);
                registers.c = Long.valueOf(CodedInputStream.e(registers.b));
                return iM3;
            case 17:
                return ArrayDecoders.G(bArr, i, registers);
            default:
                v44.a("unsupported field type.");
                return 0;
        }
    }

    public final void p0(Object obj, int i) {
        int iJ0 = j0(i);
        long j = 1048575 & iJ0;
        if (j == 1048575) {
            return;
        }
        UnsafeUtil.W(obj, j, (1 << (iJ0 >>> 20)) | UnsafeUtil.D(obj, j));
    }

    public final boolean q(Object obj, Object obj2, int i) {
        int iW0 = w0(i);
        long jX = X(iW0);
        switch (v0(iW0)) {
            case 0:
                if (!k(obj, obj2, i) || Double.doubleToLongBits(UnsafeUtil.B(obj, jX)) != Double.doubleToLongBits(UnsafeUtil.B(obj2, jX))) {
                }
                break;
            case 1:
                if (!k(obj, obj2, i) || Float.floatToIntBits(UnsafeUtil.C(obj, jX)) != Float.floatToIntBits(UnsafeUtil.C(obj2, jX))) {
                }
                break;
            case 2:
                if (!k(obj, obj2, i) || UnsafeUtil.F(obj, jX) != UnsafeUtil.F(obj2, jX)) {
                }
                break;
            case 3:
                if (!k(obj, obj2, i) || UnsafeUtil.F(obj, jX) != UnsafeUtil.F(obj2, jX)) {
                }
                break;
            case 4:
                if (!k(obj, obj2, i) || UnsafeUtil.D(obj, jX) != UnsafeUtil.D(obj2, jX)) {
                }
                break;
            case 5:
                if (!k(obj, obj2, i) || UnsafeUtil.F(obj, jX) != UnsafeUtil.F(obj2, jX)) {
                }
                break;
            case 6:
                if (!k(obj, obj2, i) || UnsafeUtil.D(obj, jX) != UnsafeUtil.D(obj2, jX)) {
                }
                break;
            case 7:
                if (!k(obj, obj2, i) || UnsafeUtil.u(obj, jX) != UnsafeUtil.u(obj2, jX)) {
                }
                break;
            case 8:
                if (!k(obj, obj2, i) || !SchemaUtil.K(UnsafeUtil.H(obj, jX), UnsafeUtil.H(obj2, jX))) {
                }
                break;
            case 9:
                if (!k(obj, obj2, i) || !SchemaUtil.K(UnsafeUtil.H(obj, jX), UnsafeUtil.H(obj2, jX))) {
                }
                break;
            case 10:
                if (!k(obj, obj2, i) || !SchemaUtil.K(UnsafeUtil.H(obj, jX), UnsafeUtil.H(obj2, jX))) {
                }
                break;
            case 11:
                if (!k(obj, obj2, i) || UnsafeUtil.D(obj, jX) != UnsafeUtil.D(obj2, jX)) {
                }
                break;
            case 12:
                if (!k(obj, obj2, i) || UnsafeUtil.D(obj, jX) != UnsafeUtil.D(obj2, jX)) {
                }
                break;
            case 13:
                if (!k(obj, obj2, i) || UnsafeUtil.D(obj, jX) != UnsafeUtil.D(obj2, jX)) {
                }
                break;
            case 14:
                if (!k(obj, obj2, i) || UnsafeUtil.F(obj, jX) != UnsafeUtil.F(obj2, jX)) {
                }
                break;
            case 15:
                if (!k(obj, obj2, i) || UnsafeUtil.D(obj, jX) != UnsafeUtil.D(obj2, jX)) {
                }
                break;
            case 16:
                if (!k(obj, obj2, i) || UnsafeUtil.F(obj, jX) != UnsafeUtil.F(obj2, jX)) {
                }
                break;
            case 17:
                if (!k(obj, obj2, i) || !SchemaUtil.K(UnsafeUtil.H(obj, jX), UnsafeUtil.H(obj2, jX))) {
                }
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
                if (!I(obj, obj2, i) || !SchemaUtil.K(UnsafeUtil.H(obj, jX), UnsafeUtil.H(obj2, jX))) {
                }
                break;
        }
        return true;
    }

    public final void q0(Object obj, int i, int i2) {
        UnsafeUtil.W(obj, j0(i2) & 1048575, i);
    }

    public final Object r(Object obj, int i, Object obj2, UnknownFieldSchema unknownFieldSchema, Object obj3) {
        Internal.EnumVerifier enumVerifierU;
        int iW = W(i);
        Object objH = UnsafeUtil.H(obj, X(w0(i)));
        return (objH == null || (enumVerifierU = u(i)) == null) ? obj2 : s(i, iW, this.p.d(objH), enumVerifierU, obj2, unknownFieldSchema, obj3);
    }

    public final int r0(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iW = W(i4);
            if (i == iW) {
                return i4;
            }
            if (i < iW) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final Object s(int i, int i2, Map map, Internal.EnumVerifier enumVerifier, Object obj, UnknownFieldSchema unknownFieldSchema, Object obj2) {
        MapEntryLite.Metadata metadataC = this.p.c(v(i));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!enumVerifier.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = unknownFieldSchema.f(obj2);
                }
                ByteString.CodedBuilder codedBuilderD = ByteString.D(MapEntryLite.b(metadataC, entry.getKey(), entry.getValue()));
                try {
                    MapEntryLite.e(codedBuilderD.b(), metadataC, entry.getKey(), entry.getValue());
                    unknownFieldSchema.d(obj, i2, codedBuilderD.a());
                    it.remove();
                } catch (IOException e) {
                    cx0.a(e);
                    return null;
                }
            }
        }
        return obj;
    }

    public final void t0(Object obj, int i, Object obj2) {
        r.putObject(obj, X(w0(i)), obj2);
        p0(obj, i);
    }

    public final Internal.EnumVerifier u(int i) {
        return (Internal.EnumVerifier) this.b[((i / 3) * 2) + 1];
    }

    public final void u0(Object obj, int i, int i2, Object obj2) {
        r.putObject(obj, X(w0(i2)), obj2);
        q0(obj, i, i2);
    }

    public final Object v(int i) {
        return this.b[(i / 3) * 2];
    }

    public final Schema w(int i) {
        int i2 = (i / 3) * 2;
        Schema schema = (Schema) this.b[i2];
        if (schema != null) {
            return schema;
        }
        Schema schemaC = Protobuf.a().c((Class) this.b[i2 + 1]);
        this.b[i2] = schemaC;
        return schemaC;
    }

    public final int w0(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0(Object obj, Writer writer) {
        Map.Entry entry;
        Iterator it;
        boolean z;
        Map.Entry entry2;
        int i;
        int i2;
        int i3;
        boolean z2;
        MessageSchema<T> messageSchema = this;
        if (messageSchema.f) {
            FieldSet fieldSetC = messageSchema.o.c(obj);
            if (fieldSetC.n()) {
                entry = null;
                it = null;
            } else {
                Iterator itT = fieldSetC.t();
                entry = (Map.Entry) itT.next();
                it = itT;
            }
        }
        int length = messageSchema.a.length;
        Unsafe unsafe = r;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iW0 = messageSchema.w0(i5);
            int iW = messageSchema.W(i5);
            int iV0 = v0(iW0);
            if (iV0 <= 17) {
                int i7 = messageSchema.a[i5 + 2];
                z = true;
                int i8 = i7 & 1048575;
                if (i8 != i4) {
                    i6 = i8 == 1048575 ? 0 : unsafe.getInt(obj, i8);
                    i4 = i8;
                }
                int i9 = 1 << (i7 >>> 20);
                entry2 = entry;
                i = i4;
                i2 = i6;
                i3 = i9;
            } else {
                z = true;
                entry2 = entry;
                i = i4;
                i2 = i6;
                i3 = 0;
            }
            while (entry2 != null && messageSchema.o.a(entry2) <= iW) {
                messageSchema.o.j(writer, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jX = X(iW0);
            switch (iV0) {
                case 0:
                    if (!messageSchema.C(obj, i5, i, i2, i3)) {
                        break;
                    } else {
                        writer.writeDouble(iW, p(obj, jX));
                        break;
                    }
                case 1:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeFloat(iW, t(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 2:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeInt64(iW, unsafe.getLong(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 3:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeUInt64(iW, unsafe.getLong(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 4:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeInt32(iW, unsafe.getInt(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 5:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeFixed64(iW, unsafe.getLong(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 6:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeFixed32(iW, unsafe.getInt(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 7:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeBool(iW, l(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 8:
                    if (!messageSchema.C(obj, i5, i, i2, i3)) {
                        break;
                    } else {
                        messageSchema.A0(iW, unsafe.getObject(obj, jX), writer);
                        break;
                    }
                case 9:
                    if (!messageSchema.C(obj, i5, i, i2, i3)) {
                        break;
                    } else {
                        writer.v(iW, unsafe.getObject(obj, jX), messageSchema.w(i5));
                        break;
                    }
                case 10:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.A(iW, (ByteString) unsafe.getObject(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 11:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeUInt32(iW, unsafe.getInt(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 12:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeEnum(iW, unsafe.getInt(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 13:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeSFixed32(iW, unsafe.getInt(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 14:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeSFixed64(iW, unsafe.getLong(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 15:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeSInt32(iW, unsafe.getInt(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 16:
                    if (messageSchema.C(obj, i5, i, i2, i3)) {
                        writer.writeSInt64(iW, unsafe.getLong(obj, jX));
                    }
                    messageSchema = this;
                    break;
                case 17:
                    if (!messageSchema.C(obj, i5, i, i2, i3)) {
                        break;
                    } else {
                        writer.x(iW, unsafe.getObject(obj, jX), messageSchema.w(i5));
                        break;
                    }
                case 18:
                    SchemaUtil.Q(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 19:
                    SchemaUtil.U(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 20:
                    SchemaUtil.X(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 21:
                    SchemaUtil.f0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 22:
                    SchemaUtil.W(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 23:
                    SchemaUtil.T(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 24:
                    SchemaUtil.S(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 25:
                    SchemaUtil.O(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 26:
                    SchemaUtil.d0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer);
                    break;
                case 27:
                    SchemaUtil.Y(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, messageSchema.w(i5));
                    break;
                case 28:
                    SchemaUtil.P(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer);
                    break;
                case 29:
                    z2 = false;
                    SchemaUtil.e0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 30:
                    z2 = false;
                    SchemaUtil.R(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 31:
                    z2 = false;
                    SchemaUtil.Z(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 32:
                    z2 = false;
                    SchemaUtil.a0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 33:
                    z2 = false;
                    SchemaUtil.b0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 34:
                    z2 = false;
                    SchemaUtil.c0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, false);
                    break;
                case 35:
                    SchemaUtil.Q(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 36:
                    SchemaUtil.U(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 37:
                    SchemaUtil.X(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 38:
                    SchemaUtil.f0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 39:
                    SchemaUtil.W(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 40:
                    SchemaUtil.T(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 41:
                    SchemaUtil.S(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 42:
                    SchemaUtil.O(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 43:
                    SchemaUtil.e0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 44:
                    SchemaUtil.R(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 45:
                    SchemaUtil.Z(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 46:
                    SchemaUtil.a0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 47:
                    SchemaUtil.b0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 48:
                    SchemaUtil.c0(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, z);
                    break;
                case 49:
                    SchemaUtil.V(messageSchema.W(i5), (List) unsafe.getObject(obj, jX), writer, messageSchema.w(i5));
                    break;
                case 50:
                    messageSchema.z0(writer, iW, unsafe.getObject(obj, jX), i5);
                    break;
                case 51:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeDouble(iW, Z(obj, jX));
                    }
                    break;
                case 52:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeFloat(iW, a0(obj, jX));
                    }
                    break;
                case 53:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeInt64(iW, c0(obj, jX));
                    }
                    break;
                case 54:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeUInt64(iW, c0(obj, jX));
                    }
                    break;
                case 55:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeInt32(iW, b0(obj, jX));
                    }
                    break;
                case 56:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeFixed64(iW, c0(obj, jX));
                    }
                    break;
                case 57:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeFixed32(iW, b0(obj, jX));
                    }
                    break;
                case 58:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeBool(iW, Y(obj, jX));
                    }
                    break;
                case 59:
                    if (messageSchema.J(obj, iW, i5)) {
                        messageSchema.A0(iW, unsafe.getObject(obj, jX), writer);
                    }
                    break;
                case 60:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.v(iW, unsafe.getObject(obj, jX), messageSchema.w(i5));
                    }
                    break;
                case 61:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.A(iW, (ByteString) unsafe.getObject(obj, jX));
                    }
                    break;
                case 62:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeUInt32(iW, b0(obj, jX));
                    }
                    break;
                case 63:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeEnum(iW, b0(obj, jX));
                    }
                    break;
                case 64:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeSFixed32(iW, b0(obj, jX));
                    }
                    break;
                case 65:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeSFixed64(iW, c0(obj, jX));
                    }
                    break;
                case 66:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeSInt32(iW, b0(obj, jX));
                    }
                    break;
                case 67:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.writeSInt64(iW, c0(obj, jX));
                    }
                    break;
                case 68:
                    if (messageSchema.J(obj, iW, i5)) {
                        writer.x(iW, unsafe.getObject(obj, jX), messageSchema.w(i5));
                    }
                    break;
            }
            i5 += 3;
            i6 = i2;
            i4 = i;
            entry = entry2;
        }
        while (entry != null) {
            messageSchema.o.j(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        messageSchema.B0(messageSchema.n, obj, writer);
    }

    public final int y(UnknownFieldSchema unknownFieldSchema, Object obj) {
        return unknownFieldSchema.h(unknownFieldSchema.g(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(Object obj, Writer writer) {
        Iterator itG;
        Map.Entry entry;
        B0(this.n, obj, writer);
        if (this.f) {
            FieldSet fieldSetC = this.o.c(obj);
            if (fieldSetC.n()) {
                itG = null;
                entry = null;
            } else {
                itG = fieldSetC.g();
                entry = (Map.Entry) itG.next();
            }
        }
        for (int length = this.a.length - 3; length >= 0; length -= 3) {
            int iW0 = w0(length);
            int iW = W(length);
            while (entry != null && this.o.a(entry) > iW) {
                this.o.j(writer, entry);
                entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
            }
            switch (v0(iW0)) {
                case 0:
                    if (B(obj, length)) {
                        writer.writeDouble(iW, p(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (B(obj, length)) {
                        writer.writeFloat(iW, t(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (B(obj, length)) {
                        writer.writeInt64(iW, L(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (B(obj, length)) {
                        writer.writeUInt64(iW, L(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (B(obj, length)) {
                        writer.writeInt32(iW, z(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (B(obj, length)) {
                        writer.writeFixed64(iW, L(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (B(obj, length)) {
                        writer.writeFixed32(iW, z(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (B(obj, length)) {
                        writer.writeBool(iW, l(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (B(obj, length)) {
                        A0(iW, UnsafeUtil.H(obj, X(iW0)), writer);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (B(obj, length)) {
                        writer.v(iW, UnsafeUtil.H(obj, X(iW0)), w(length));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (B(obj, length)) {
                        writer.A(iW, (ByteString) UnsafeUtil.H(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (B(obj, length)) {
                        writer.writeUInt32(iW, z(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (B(obj, length)) {
                        writer.writeEnum(iW, z(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (B(obj, length)) {
                        writer.writeSFixed32(iW, z(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (B(obj, length)) {
                        writer.writeSFixed64(iW, L(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (B(obj, length)) {
                        writer.writeSInt32(iW, z(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (B(obj, length)) {
                        writer.writeSInt64(iW, L(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (B(obj, length)) {
                        writer.x(iW, UnsafeUtil.H(obj, X(iW0)), w(length));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    SchemaUtil.Q(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 19:
                    SchemaUtil.U(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 20:
                    SchemaUtil.X(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 21:
                    SchemaUtil.f0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 22:
                    SchemaUtil.W(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 23:
                    SchemaUtil.T(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 24:
                    SchemaUtil.S(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 25:
                    SchemaUtil.O(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 26:
                    SchemaUtil.d0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer);
                    break;
                case 27:
                    SchemaUtil.Y(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, w(length));
                    break;
                case 28:
                    SchemaUtil.P(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer);
                    break;
                case 29:
                    SchemaUtil.e0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 30:
                    SchemaUtil.R(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 31:
                    SchemaUtil.Z(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 32:
                    SchemaUtil.a0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 33:
                    SchemaUtil.b0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 34:
                    SchemaUtil.c0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, false);
                    break;
                case 35:
                    SchemaUtil.Q(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 36:
                    SchemaUtil.U(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 37:
                    SchemaUtil.X(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 38:
                    SchemaUtil.f0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 39:
                    SchemaUtil.W(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 40:
                    SchemaUtil.T(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 41:
                    SchemaUtil.S(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 42:
                    SchemaUtil.O(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 43:
                    SchemaUtil.e0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 44:
                    SchemaUtil.R(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 45:
                    SchemaUtil.Z(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 46:
                    SchemaUtil.a0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 47:
                    SchemaUtil.b0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 48:
                    SchemaUtil.c0(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, true);
                    break;
                case 49:
                    SchemaUtil.V(W(length), (List) UnsafeUtil.H(obj, X(iW0)), writer, w(length));
                    break;
                case 50:
                    z0(writer, iW, UnsafeUtil.H(obj, X(iW0)), length);
                    break;
                case 51:
                    if (J(obj, iW, length)) {
                        writer.writeDouble(iW, Z(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (J(obj, iW, length)) {
                        writer.writeFloat(iW, a0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (J(obj, iW, length)) {
                        writer.writeInt64(iW, c0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (J(obj, iW, length)) {
                        writer.writeUInt64(iW, c0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (J(obj, iW, length)) {
                        writer.writeInt32(iW, b0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (J(obj, iW, length)) {
                        writer.writeFixed64(iW, c0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (J(obj, iW, length)) {
                        writer.writeFixed32(iW, b0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (J(obj, iW, length)) {
                        writer.writeBool(iW, Y(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (J(obj, iW, length)) {
                        A0(iW, UnsafeUtil.H(obj, X(iW0)), writer);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (J(obj, iW, length)) {
                        writer.v(iW, UnsafeUtil.H(obj, X(iW0)), w(length));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (J(obj, iW, length)) {
                        writer.A(iW, (ByteString) UnsafeUtil.H(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (J(obj, iW, length)) {
                        writer.writeUInt32(iW, b0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (J(obj, iW, length)) {
                        writer.writeEnum(iW, b0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (J(obj, iW, length)) {
                        writer.writeSFixed32(iW, b0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (J(obj, iW, length)) {
                        writer.writeSFixed64(iW, c0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (J(obj, iW, length)) {
                        writer.writeSInt32(iW, b0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (J(obj, iW, length)) {
                        writer.writeSInt64(iW, c0(obj, X(iW0)));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (J(obj, iW, length)) {
                        writer.x(iW, UnsafeUtil.H(obj, X(iW0)), w(length));
                        break;
                    } else {
                        break;
                    }
            }
        }
        while (entry != null) {
            this.o.j(writer, entry);
            entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
        }
    }

    public final void z0(Writer writer, int i, Object obj, int i2) {
        if (obj != null) {
            writer.w(i, this.p.c(v(i2)), this.p.h(obj));
        }
    }
}
