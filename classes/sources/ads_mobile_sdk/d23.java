package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.ja4;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d23 extends l13 {
    public final defpackage.k44 n;
    public final boolean o;
    public final md1 p;
    public final pb q;

    /* JADX WARN: Illegal instructions before constructor call */
    public d23(defpackage.k44 k44Var, ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, boolean z, md1 md1Var, pb pbVar, defpackage.vl3 vl3Var) {
        k44Var.getClass();
        ks3Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ec3Var.getClass();
        str.getClass();
        md1Var.getClass();
        pbVar.getClass();
        vl3Var.getClass();
        Object obj = vl3Var.get();
        obj.getClass();
        super(ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, (eo2) obj);
        this.n = k44Var;
        this.o = z;
        this.p = md1Var;
        this.q = pbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // ads_mobile_sdk.n2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, r10 r10Var) throws ok1 {
        c23 c23Var;
        if (r10Var instanceof c23) {
            c23Var = (c23) r10Var;
            int i = c23Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23Var.c = i - Integer.MIN_VALUE;
            } else {
                c23Var = new c23(this, r10Var);
            }
        }
        c23 c23Var2 = c23Var;
        Object objA = c23Var2.a;
        Object objF = xz0.f();
        int i2 = c23Var2.c;
        if (i2 == 0) {
            n32.b(objA);
            ds1 ds1Var = ds1.a;
            String strA = ds1.a(this.f.c, "pubid");
            strA.getClass();
            this.l = strA;
            h();
            Bundle bundleG = g();
            bundleG.getClass();
            Map mapX = dc1.x(this.b.r());
            mapX.put("com.google.ads.mediation.admob.AdMobAdapter", bundleG);
            defpackage.k44 k44Var = this.n;
            AdRequest adRequestA = a(bundleG, mapX);
            j53 j53Var = this.c;
            ks3 ks3Var = this.a;
            boolean z2 = this.o;
            m13 m13Var = this.m;
            md1 md1Var = this.p;
            pb pbVar = this.q;
            c23Var2.c = 1;
            objA = ((s73) k44Var).a(adRequestA, j53Var, ks3Var, z2, m13Var, md1Var, pbVar, c23Var2);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA);
        }
        ja4 ja4Var = (ja4) ((defpackage.lo1) objA).a();
        if (ja4Var instanceof q01) {
            return new q01(rh0.w(ja4Var));
        }
        if (ja4Var instanceof i01) {
            return ja4Var;
        }
        defpackage.iq3.a();
        return null;
    }
}
