package defpackage;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class aw0 {
    public static final boolean a(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (vz0.b(cCharAt, 31) <= 0 || vz0.b(cCharAt, 127) >= 0 || es2.c0(" #%/:?@[\\]", cCharAt, 0, false, 6, (Object) null) != -1) {
                return true;
            }
            i = i2;
        }
        return false;
    }

    public static final boolean b(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == bArr.length) {
                return false;
            }
            if (i4 != i3) {
                if (str.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int i5 = i;
            int i6 = 0;
            while (i5 < i2) {
                char cCharAt = str.charAt(i5);
                if (vz0.b(cCharAt, 48) < 0 || vz0.b(cCharAt, 57) > 0) {
                    break;
                }
                if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i5++;
            }
            if (i5 - i == 0) {
                return false;
            }
            bArr[i4] = (byte) i6;
            i4++;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0092, code lost:
    
        if (r11 == 16) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0094, code lost:
    
        if (r12 != (-1)) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0097, code lost:
    
        r0 = r11 - r12;
        java.lang.System.arraycopy(r8, r12, r8, 16 - r0, r0);
        java.util.Arrays.fill(r8, r12, (16 - r11) + r12, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a7, code lost:
    
        return java.net.InetAddress.getByAddress(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InetAddress c(String str, int i, int i2) {
        String str2;
        int i3;
        byte[] bArr = new byte[16];
        int i4 = i;
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        while (true) {
            if (i4 < i2) {
                if (i5 != 16) {
                    int i8 = i4 + 2;
                    if (i8 <= i2 && as2.K(str, "::", i4, false, 4, (Object) null)) {
                        if (i6 == -1) {
                            i5 += 2;
                            if (i8 != i2) {
                                str2 = str;
                                i6 = i5;
                                i7 = i8;
                                int i9 = 0;
                                i4 = i7;
                                while (i4 < i2) {
                                }
                                i3 = i4 - i7;
                                if (i3 == 0) {
                                    break;
                                }
                                break;
                                break;
                            }
                            i6 = i5;
                            break;
                        }
                        return null;
                    }
                    if (i5 != 0) {
                        if (as2.K(str, ":", i4, false, 4, (Object) null)) {
                            i4++;
                        } else {
                            if (!as2.K(str, ".", i4, false, 4, (Object) null) || !b(str, i7, i2, bArr, i5 - 2)) {
                                return null;
                            }
                            i5 += 2;
                        }
                    }
                    str2 = str;
                    i7 = i4;
                    int i92 = 0;
                    i4 = i7;
                    while (i4 < i2) {
                        int I = l23.I(str2.charAt(i4));
                        if (I == -1) {
                            break;
                        }
                        i92 = (i92 << 4) + I;
                        i4++;
                    }
                    i3 = i4 - i7;
                    if (i3 == 0 || i3 > 4) {
                        break;
                    }
                    int i10 = i5 + 1;
                    bArr[i5] = (byte) ((i92 >>> 8) & 255);
                    i5 += 2;
                    bArr[i10] = (byte) (i92 & 255);
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        return null;
    }

    public static final String d(byte[] bArr) {
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            int i5 = i3;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i3;
            if (i6 > i4 && i6 >= 4) {
                i = i3;
                i4 = i6;
            }
            i3 = i5 + 2;
        }
        pn pnVar = new pn();
        while (i2 < bArr.length) {
            if (i2 == i) {
                pnVar.writeByte(58);
                i2 += i4;
                if (i2 == 16) {
                    pnVar.writeByte(58);
                }
            } else {
                if (i2 > 0) {
                    pnVar.writeByte(58);
                }
                pnVar.n0((l23.d(bArr[i2], 255) << 8) | l23.d(bArr[i2 + 1], 255));
                i2 += 2;
            }
        }
        return pnVar.O();
    }

    public static final String e(String str) {
        str.getClass();
        if (es2.R(str, ":", false, 2, (Object) null)) {
            InetAddress inetAddressC = (as2.L(str, "[", false, 2, (Object) null) && as2.y(str, "]", false, 2, (Object) null)) ? c(str, 1, str.length() - 1) : c(str, 0, str.length());
            if (inetAddressC == null) {
                return null;
            }
            byte[] address = inetAddressC.getAddress();
            if (address.length == 16) {
                return d(address);
            }
            if (address.length == 4) {
                return inetAddressC.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        try {
            String ascii = IDN.toASCII(str);
            ascii.getClass();
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = ascii.toLowerCase(locale);
            lowerCase.getClass();
            if (lowerCase.length() == 0) {
                return null;
            }
            if (a(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
