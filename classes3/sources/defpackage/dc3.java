package defpackage;

import defpackage.pn;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class dc3 {
    public static final pn.a a = new pn.a();
    public static final int b = -1234567890;

    public static final boolean a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        bArr.getClass();
        bArr2.getClass();
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    public static final int c() {
        return b;
    }

    public static final int d(uo uoVar, int i) {
        uoVar.getClass();
        return i == b ? uoVar.B() : i;
    }

    public static final int e(byte[] bArr, int i) {
        bArr.getClass();
        return i == b ? bArr.length : i;
    }

    public static final int f(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    public static final short g(short s) {
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    public static final String h(byte b2) {
        return as2.u(new char[]{zb3.f()[(b2 >> 4) & 15], zb3.f()[b2 & 15]});
    }

    public static final String i(int i) {
        if (i == 0) {
            return "0";
        }
        int i2 = 0;
        char[] cArr = {zb3.f()[(i >> 28) & 15], zb3.f()[(i >> 24) & 15], zb3.f()[(i >> 20) & 15], zb3.f()[(i >> 16) & 15], zb3.f()[(i >> 12) & 15], zb3.f()[(i >> 8) & 15], zb3.f()[(i >> 4) & 15], zb3.f()[i & 15]};
        while (i2 < 8 && cArr[i2] == '0') {
            i2++;
        }
        return as2.v(cArr, i2, 8);
    }
}
