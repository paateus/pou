package defpackage;

import java.io.EOFException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class xb3 {
    public static final byte[] a = ac3.a("0123456789abcdef");

    public static final byte[] a() {
        return a;
    }

    public static final String b(pn pnVar, long j) throws EOFException {
        pnVar.getClass();
        if (j > 0) {
            long j2 = j - 1;
            if (pnVar.m(j2) == 13) {
                String strQ = pnVar.Q(j2);
                pnVar.skip(2L);
                return strQ;
            }
        }
        String strQ2 = pnVar.Q(j);
        pnVar.skip(1L);
        return strQ2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        if (r19 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009f A[LOOP:0: B:8:0x0020->B:46:0x009f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int c(pn pnVar, en1 en1Var, boolean z) {
        int i;
        int i2;
        u72 u72Var;
        int i3;
        int i4;
        pnVar.getClass();
        en1Var.getClass();
        u72 u72Var2 = pnVar.a;
        if (u72Var2 != null) {
            byte[] bArr = u72Var2.a;
            int i5 = u72Var2.b;
            int i6 = u72Var2.c;
            int[] iArrH = en1Var.h();
            u72 u72Var3 = u72Var2;
            int i7 = -1;
            int i8 = 0;
            loop0: while (true) {
                int i9 = i8 + 1;
                int i10 = iArrH[i8];
                int i11 = i8 + 2;
                int i12 = iArrH[i9];
                if (i12 != -1) {
                    i7 = i12;
                }
                if (u72Var3 == null) {
                    break;
                }
                if (i10 >= 0) {
                    i = i5 + 1;
                    int i13 = bArr[i5] & 255;
                    int i14 = i11 + i10;
                    while (i11 != i14) {
                        if (i13 == iArrH[i11]) {
                            i2 = iArrH[i11 + i10];
                            if (i == i6) {
                                u72Var3 = u72Var3.f;
                                u72Var3.getClass();
                                i = u72Var3.b;
                                bArr = u72Var3.a;
                                i6 = u72Var3.c;
                                if (u72Var3 == u72Var2) {
                                    u72Var3 = null;
                                }
                            }
                            if (i2 < 0) {
                            }
                        } else {
                            i11++;
                        }
                    }
                    break loop0;
                }
                int i15 = i11 + (i10 * (-1));
                while (true) {
                    int i16 = i5 + 1;
                    int i17 = i11 + 1;
                    if ((bArr[i5] & 255) != iArrH[i11]) {
                        break loop0;
                    }
                    boolean z2 = i17 == i15;
                    if (i16 == i6) {
                        u72Var3.getClass();
                        u72 u72Var4 = u72Var3.f;
                        u72Var4.getClass();
                        i4 = u72Var4.b;
                        byte[] bArr2 = u72Var4.a;
                        i3 = u72Var4.c;
                        if (u72Var4 != u72Var2) {
                            u72Var = u72Var4;
                            bArr = bArr2;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr2;
                            u72Var = null;
                        }
                    } else {
                        u72Var = u72Var3;
                        i3 = i6;
                        i4 = i16;
                    }
                    if (z2) {
                        i2 = iArrH[i17];
                        i = i4;
                        i6 = i3;
                        u72Var3 = u72Var;
                        break;
                    }
                    i5 = i4;
                    i6 = i3;
                    u72Var3 = u72Var;
                    i11 = i17;
                }
                if (i2 < 0) {
                    return i2;
                }
                i8 = -i2;
                i5 = i;
            }
        } else {
            return z ? -2 : -1;
        }
    }

    public static /* synthetic */ int d(pn pnVar, en1 en1Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return c(pnVar, en1Var, z);
    }
}
