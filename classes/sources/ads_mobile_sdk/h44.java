package ads_mobile_sdk;

import com.google.common.collect.Comparators;
import defpackage.e34;
import java.util.Comparator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h44 implements Comparator {
    public final boolean a;

    public h44(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00af, code lost:
    
        return java.lang.Integer.compare(r2.length, r13.a.length);
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int[] iArr = {446703183, 1862618146, 1081639777, -1087935358, -803036955, 1104011716, 5522510, 2017461929, 496612959};
        int i = iArr[0];
        int i2 = iArr[1];
        int iA = e34.a((i2 & (~i)) | iArr[2], (i & iArr[3]) | iArr[4], iArr[5], iArr[6]) ^ (iArr[7] % iArr[8]);
        l44 l44Var = (l44) obj;
        l44 l44Var2 = (l44) obj2;
        int i3 = l44Var.g;
        if (i3 != l44Var2.g) {
            defpackage.s72.a();
            return 0;
        }
        int i4 = iA + i3;
        try {
            if (i3 == 0) {
                throw null;
            }
            switch (i4) {
                case 0:
                    return 0;
                case 1:
                    if (this.a) {
                        return l44Var.b() != l44Var2.b() ? 1 : 0;
                    }
                    throw new IllegalArgumentException();
                case 2:
                    return Long.compare(l44Var.c(), l44Var2.c());
                case 3:
                    p34 p34VarD = l44Var.d();
                    p34 p34VarD2 = l44Var2.d();
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        byte[] bArr = p34VarD.a;
                        if (i5 >= bArr.length || i6 >= p34VarD2.a.length) {
                            break;
                        } else {
                            int iCompare = Integer.compare(p34.a(p34VarD.a(i5)), p34.a(p34VarD2.a(i6)));
                            if (iCompare != 0) {
                                return iCompare;
                            }
                            i5++;
                            i6++;
                        }
                    }
                    break;
                case 4:
                    return Comparators.a(this).compare(l44Var.e(), l44Var2.e());
                case 5:
                    if (!this.a) {
                        throw new IllegalArgumentException();
                    }
                    if (l44Var.f() == l44Var2.f()) {
                        return 0;
                    }
                case 6:
                    return Double.compare(l44Var.g(), l44Var2.g());
                default:
                    return 0;
            }
        } catch (defpackage.wr3 e) {
            defpackage.ll3.a(n34.a("CEiv6BFfPnitUE+D"), e);
            return 0;
        }
    }
}
