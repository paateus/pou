package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class y72 extends uo {
    public final transient byte[][] f;
    public final transient int[] g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y72(byte[][] bArr, int[] iArr) {
        super(uo.e.k());
        bArr.getClass();
        iArr.getClass();
        this.f = bArr;
        this.g = iArr;
    }

    private final Object writeReplace() {
        return J();
    }

    @Override // defpackage.uo
    public uo D() {
        return J().D();
    }

    @Override // defpackage.uo
    public void F(pn pnVar, int i, int i2) {
        pnVar.getClass();
        int i3 = i + i2;
        int iB = cc3.b(this, i);
        while (i < i3) {
            int i4 = iB == 0 ? 0 : G()[iB - 1];
            int i5 = G()[iB] - i4;
            int i6 = G()[H().length + iB];
            int iMin = Math.min(i3, i5 + i4) - i;
            int i7 = i6 + (i - i4);
            u72 u72Var = new u72(H()[iB], i7, i7 + iMin, true, false);
            u72 u72Var2 = pnVar.a;
            if (u72Var2 == null) {
                u72Var.g = u72Var;
                u72Var.f = u72Var;
                pnVar.a = u72Var;
            } else {
                u72Var2.getClass();
                u72 u72Var3 = u72Var2.g;
                u72Var3.getClass();
                u72Var3.c(u72Var);
            }
            i += iMin;
            iB++;
        }
        pnVar.W(pnVar.size() + i2);
    }

    public final int[] G() {
        return this.g;
    }

    public final byte[][] H() {
        return this.f;
    }

    public byte[] I() {
        byte[] bArr = new byte[B()];
        int length = H().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = G()[length + i];
            int i5 = G()[i];
            int i6 = i5 - i2;
            mj.d(H()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public final uo J() {
        return new uo(I());
    }

    @Override // defpackage.uo
    public String d() {
        return J().d();
    }

    @Override // defpackage.uo
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uo) {
            uo uoVar = (uo) obj;
            if (uoVar.B() == B() && w(0, uoVar, 0, B())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.uo
    public int hashCode() {
        int iN = n();
        if (iN != 0) {
            return iN;
        }
        int length = H().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = G()[length + i];
            int i5 = G()[i];
            byte[] bArr = H()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        y(i2);
        return i2;
    }

    @Override // defpackage.uo
    public uo i(String str) throws NoSuchAlgorithmException {
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = H().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = G()[length + i];
            int i4 = G()[i];
            messageDigest.update(H()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new uo(bArrDigest);
    }

    @Override // defpackage.uo
    public int o() {
        return G()[H().length - 1];
    }

    @Override // defpackage.uo
    public String q() {
        return J().q();
    }

    @Override // defpackage.uo
    public byte[] r() {
        return I();
    }

    @Override // defpackage.uo
    public byte s(int i) {
        dc3.b(G()[H().length - 1], i, 1L);
        int iB = cc3.b(this, i);
        return H()[iB][(i - (iB == 0 ? 0 : G()[iB - 1])) + G()[H().length + iB]];
    }

    @Override // defpackage.uo
    public String toString() {
        return J().toString();
    }

    @Override // defpackage.uo
    public boolean w(int i, uo uoVar, int i2, int i3) {
        uoVar.getClass();
        if (i < 0 || i > B() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iB = cc3.b(this, i);
        while (i < i4) {
            int i5 = iB == 0 ? 0 : G()[iB - 1];
            int i6 = G()[iB] - i5;
            int i7 = G()[H().length + iB];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!uoVar.x(i2, H()[iB], i7 + (i - i5), iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iB++;
        }
        return true;
    }

    @Override // defpackage.uo
    public boolean x(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i < 0 || i > B() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iB = cc3.b(this, i);
        while (i < i4) {
            int i5 = iB == 0 ? 0 : G()[iB - 1];
            int i6 = G()[iB] - i5;
            int i7 = G()[H().length + iB];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!dc3.a(H()[iB], i7 + (i - i5), bArr, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iB++;
        }
        return true;
    }
}
