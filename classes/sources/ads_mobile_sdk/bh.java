package ads_mobile_sdk;

import ads_mobile_sdk.yh1;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bh implements defpackage.w04 {
    public static yh1.f d(Object obj, long j) {
        return (yh1.f) hw3.j(obj, j);
    }

    @Override // defpackage.w04
    public List a(Object obj, long j) {
        yh1.f fVarD = d(obj, j);
        if (fVarD.b()) {
            return fVarD;
        }
        int size = fVarD.size();
        yh1.f fVarA = fVarD.a(size == 0 ? 10 : size * 2);
        hw3.a(obj, j, fVarA);
        return fVarA;
    }

    @Override // defpackage.w04
    public void b(Object obj, Object obj2, long j) {
        yh1.f fVarD = d(obj, j);
        yh1.f fVarD2 = d(obj2, j);
        int size = fVarD.size();
        int size2 = fVarD2.size();
        if (size > 0 && size2 > 0) {
            if (!fVarD.b()) {
                fVarD = fVarD.a(size2 + size);
            }
            fVarD.addAll(fVarD2);
        }
        if (size > 0) {
            fVarD2 = fVarD;
        }
        hw3.a(obj, j, fVarD2);
    }

    @Override // defpackage.w04
    public void c(Object obj, long j) {
        d(obj, j).a();
    }
}
