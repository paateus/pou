package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import defpackage.bz3;
import defpackage.cc4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dl implements defpackage.rg3 {
    public final defpackage.kj3 a;

    public dl(defpackage.vl3 vl3Var) {
        vl3Var.getClass();
        this.a = vl3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AdRequest adRequest, j53 j53Var, ks3 ks3Var, boolean z, m13 m13Var, md1 md1Var, pb pbVar, r10 r10Var) throws ok1 {
        cl clVar;
        if (r10Var instanceof cl) {
            clVar = (cl) r10Var;
            int i = clVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clVar.c = i - Integer.MIN_VALUE;
            } else {
                clVar = new cl(this, r10Var);
            }
        }
        Object objA = clVar.a;
        Object objF = xz0.f();
        int i2 = clVar.c;
        if (i2 == 0) {
            n32.b(objA);
            bz3 bz3Var = (bz3) ((eg0) ((cc4) ((eg0) ((cc4) ((eg0) ((cc4) ((eg0) ((cc4) ((eg0) ((cc4) ((eg0) ((cc4) ((eg0) ((cc4) ((eg0) ((cc4) ((eg0) ((cc4) ((eg0) ((cc4) ((eg0) ((cc4) this.a.get())).a(adRequest))).a(j53Var))).a(ks3Var.a))).a(ks3Var.b))).a(z))).a(m13Var))).b(true))).a(md1Var))).a(pbVar))).c(false))).a().E0.get();
            clVar.c = 1;
            objA = ((si1) bz3Var).a(clVar);
            if (objA != objF) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return objA;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(objA);
        clVar.c = 2;
        Object objR = rh0.r((mh0) objA, clVar);
        return objR == objF ? objF : objR;
    }
}
