package defpackage;

import ads_mobile_sdk.p34;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gm3 implements ii3 {
    @Override // defpackage.ii3
    public final p34 a(p34 p34Var, int i, int i2) {
        byte[] bArr;
        if (i >= 0 && i <= i2) {
            byte[] bArr2 = p34Var.a;
            if (i2 <= bArr2.length) {
                if (i > i2 || i2 > bArr2.length) {
                    throw new IndexOutOfBoundsException();
                }
                int i3 = i2 - i;
                if (i3 == 0) {
                    bArr = new byte[0];
                } else {
                    byte[] bArr3 = new byte[i3];
                    System.arraycopy(bArr2, i, bArr3, 0, i3);
                    bArr = bArr3;
                }
                return new p34(bArr);
            }
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // defpackage.ii3
    public final byte a(p34 p34Var, int i) {
        return p34Var.a(i);
    }

    @Override // defpackage.ii3
    public final ii3 a() {
        return new gm3();
    }
}
