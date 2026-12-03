package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzco extends zzcd {
    public static final zzcd g = new zzco(null, new Object[0], 0);
    public final transient Object d;
    public final transient Object[] e;
    public final transient int f;

    public zzco(Object obj, Object[] objArr, int i) {
        this.d = obj;
        this.e = objArr;
        this.f = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b1  */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzco h(int i, Object[] objArr, zzcc zzccVar) {
        boolean z;
        int i2;
        char c;
        Object obj;
        char c2;
        short[] sArr;
        boolean z2;
        int i3;
        ?? r16;
        boolean z3;
        boolean z4;
        int i4 = i;
        Object[] objArrCopyOf = objArr;
        if (i4 == 0) {
            return (zzco) g;
        }
        Object obj2 = null;
        boolean z5 = false;
        int i5 = 1;
        if (i4 == 1) {
            Object obj3 = objArrCopyOf[0];
            Objects.requireNonNull(obj3);
            Object obj4 = objArrCopyOf[1];
            Objects.requireNonNull(obj4);
            zzbt.a(obj3, obj4);
            return new zzco(null, objArrCopyOf, 1);
        }
        zzbl.b(i4, objArrCopyOf.length >> 1, "index");
        int i6 = zzcf.i(i4);
        char c3 = 2;
        if (i4 != 1) {
            int i7 = i6 - 1;
            if (i6 <= 128) {
                byte[] bArr = new byte[i6];
                Arrays.fill(bArr, (byte) -1);
                int i8 = 0;
                int i9 = 0;
                while (i8 < i4) {
                    int i10 = i9 + i9;
                    int i11 = i8 + i8;
                    Object obj5 = objArrCopyOf[i11];
                    Objects.requireNonNull(obj5);
                    Object obj6 = objArrCopyOf[i11 ^ i5];
                    Objects.requireNonNull(obj6);
                    zzbt.a(obj5, obj6);
                    int iA = zzbu.a(obj5.hashCode());
                    while (true) {
                        int i12 = iA & i7;
                        z2 = z5;
                        i3 = i5;
                        int i13 = bArr[i12] & 255;
                        if (i13 == 255) {
                            bArr[i12] = (byte) i10;
                            if (i9 < i8) {
                                objArrCopyOf[i10] = obj5;
                                objArrCopyOf[i10 ^ 1] = obj6;
                            }
                            i9++;
                        } else {
                            if (obj5.equals(objArrCopyOf[i13])) {
                                int i14 = i13 ^ 1;
                                Object obj7 = objArrCopyOf[i14];
                                Objects.requireNonNull(obj7);
                                zzcb zzcbVar = new zzcb(obj5, obj6, obj7);
                                objArrCopyOf[i14] = obj6;
                                obj2 = zzcbVar;
                                break;
                            }
                            iA = i12 + 1;
                            z5 = z2;
                            i5 = i3;
                        }
                    }
                    i8++;
                    z5 = z2;
                    i5 = i3;
                }
                z = z5;
                i2 = i5;
                if (i9 == i4) {
                    obj2 = bArr;
                    z4 = z;
                } else {
                    sArr = new Object[3];
                    sArr[z ? 1 : 0] = bArr;
                    sArr[i2] = Integer.valueOf(i9);
                    sArr[2] = obj2;
                    obj2 = sArr;
                    z4 = z;
                }
            } else {
                z = false;
                i2 = 1;
                if (i6 <= 32768) {
                    sArr = new short[i6];
                    Arrays.fill(sArr, (short) -1);
                    int i15 = 0;
                    for (int i16 = 0; i16 < i4; i16++) {
                        int i17 = i15 + i15;
                        int i18 = i16 + i16;
                        Object obj8 = objArrCopyOf[i18];
                        Objects.requireNonNull(obj8);
                        Object obj9 = objArrCopyOf[i18 ^ 1];
                        Objects.requireNonNull(obj9);
                        zzbt.a(obj8, obj9);
                        int iA2 = zzbu.a(obj8.hashCode());
                        while (true) {
                            int i19 = iA2 & i7;
                            char c4 = (char) sArr[i19];
                            if (c4 == '\uffff') {
                                sArr[i19] = (short) i17;
                                if (i15 < i16) {
                                    objArrCopyOf[i17] = obj8;
                                    objArrCopyOf[i17 ^ 1] = obj9;
                                }
                                i15++;
                            } else {
                                if (obj8.equals(objArrCopyOf[c4])) {
                                    int i20 = c4 ^ 1;
                                    Object obj10 = objArrCopyOf[i20];
                                    Objects.requireNonNull(obj10);
                                    zzcb zzcbVar2 = new zzcb(obj8, obj9, obj10);
                                    objArrCopyOf[i20] = obj9;
                                    obj2 = zzcbVar2;
                                    break;
                                }
                                iA2 = i19 + 1;
                            }
                        }
                    }
                    if (i15 == i4) {
                        obj2 = sArr;
                        z4 = z;
                    } else {
                        obj2 = new Object[]{sArr, Integer.valueOf(i15), obj2};
                        z4 = z;
                    }
                } else {
                    int[] iArr = new int[i6];
                    Arrays.fill(iArr, -1);
                    int i21 = 0;
                    int i22 = 0;
                    while (i21 < i4) {
                        int i23 = i22 + i22;
                        int i24 = i21 + i21;
                        Object obj11 = objArrCopyOf[i24];
                        Objects.requireNonNull(obj11);
                        Object obj12 = objArrCopyOf[i24 ^ 1];
                        Objects.requireNonNull(obj12);
                        zzbt.a(obj11, obj12);
                        int iA3 = zzbu.a(obj11.hashCode());
                        while (true) {
                            int i25 = iA3 & i7;
                            int i26 = iArr[i25];
                            if (i26 == -1) {
                                iArr[i25] = i23;
                                if (i22 < i21) {
                                    objArrCopyOf[i23] = obj11;
                                    objArrCopyOf[i23 ^ 1] = obj12;
                                }
                                i22++;
                                c2 = c3;
                            } else {
                                c2 = c3;
                                if (obj11.equals(objArrCopyOf[i26])) {
                                    int i27 = i26 ^ 1;
                                    Object obj13 = objArrCopyOf[i27];
                                    Objects.requireNonNull(obj13);
                                    zzcb zzcbVar3 = new zzcb(obj11, obj12, obj13);
                                    objArrCopyOf[i27] = obj12;
                                    obj2 = zzcbVar3;
                                    break;
                                }
                                iA3 = i25 + 1;
                                c3 = c2;
                            }
                        }
                        i21++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i22 == i4) {
                        obj = iArr;
                        r16 = z;
                    } else {
                        Object[] objArr2 = new Object[3];
                        objArr2[0] = iArr;
                        objArr2[1] = Integer.valueOf(i22);
                        objArr2[c] = obj2;
                        obj = objArr2;
                        r16 = z;
                    }
                }
            }
            z3 = obj instanceof Object[];
            Object obj14 = obj;
            if (z3) {
                Object[] objArr3 = (Object[]) obj;
                zzcb zzcbVar4 = (zzcb) objArr3[c];
                if (zzccVar == null) {
                    throw zzcbVar4.a();
                }
                zzccVar.c = zzcbVar4;
                Object obj15 = objArr3[r16];
                int iIntValue = ((Integer) objArr3[i2]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                obj14 = obj15;
                i4 = iIntValue;
            }
            return new zzco(obj14, objArrCopyOf, i4);
        }
        Object obj16 = objArrCopyOf[0];
        Objects.requireNonNull(obj16);
        Object obj17 = objArrCopyOf[1];
        Objects.requireNonNull(obj17);
        zzbt.a(obj16, obj17);
        z4 = false;
        i4 = 1;
        i2 = 1;
        c = 2;
        obj = obj2;
        r16 = z4;
        z3 = obj instanceof Object[];
        Object obj142 = obj;
        if (z3) {
        }
        return new zzco(obj142, objArrCopyOf, i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzcd
    public final zzbx a() {
        return new zzcn(this.e, 1, this.f);
    }

    @Override // com.google.android.gms.internal.play_billing.zzcd
    public final zzcf e() {
        return new zzcl(this, this.e, 0, this.f);
    }

    @Override // com.google.android.gms.internal.play_billing.zzcd
    public final zzcf f() {
        return new zzcm(this, new zzcn(this.e, 0, this.f));
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0003  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0003 A[EDGE_INSN: B:44:0x0003->B:4:0x0003 BREAK  A[LOOP:0: B:16:0x0038->B:22:0x004e], EDGE_INSN: B:46:0x0003->B:4:0x0003 BREAK  A[LOOP:1: B:26:0x0063->B:32:0x007a], EDGE_INSN: B:48:0x0003->B:4:0x0003 BREAK  A[LOOP:2: B:34:0x0089->B:43:0x00a0]] */
    @Override // com.google.android.gms.internal.play_billing.zzcd, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i = this.f;
            Object[] objArr = this.e;
            if (i == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                }
            } else {
                Object obj4 = this.d;
                if (obj4 != null) {
                    if (obj4 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj4;
                        int length = bArr.length - 1;
                        int iA = zzbu.a(obj.hashCode());
                        while (true) {
                            int i2 = iA & length;
                            int i3 = bArr[i2] & 255;
                            if (i3 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i3])) {
                                obj2 = objArr[i3 ^ 1];
                                break;
                            }
                            iA = i2 + 1;
                        }
                    } else if (obj4 instanceof short[]) {
                        short[] sArr = (short[]) obj4;
                        int length2 = sArr.length - 1;
                        int iA2 = zzbu.a(obj.hashCode());
                        while (true) {
                            int i4 = iA2 & length2;
                            char c = (char) sArr[i4];
                            if (c == '\uffff') {
                                break;
                            }
                            if (obj.equals(objArr[c])) {
                                obj2 = objArr[c ^ 1];
                                break;
                            }
                            iA2 = i4 + 1;
                        }
                    } else {
                        int[] iArr = (int[]) obj4;
                        int length3 = iArr.length - 1;
                        int iA3 = zzbu.a(obj.hashCode());
                        while (true) {
                            int i5 = iA3 & length3;
                            int i6 = iArr[i5];
                            if (i6 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i6])) {
                                obj2 = objArr[i6 ^ 1];
                                break;
                            }
                            iA3 = i5 + 1;
                        }
                    }
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f;
    }
}
