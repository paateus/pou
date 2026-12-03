package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.bz3;
import defpackage.e84;
import defpackage.ja4;
import defpackage.lx3;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u13 extends l13 {
    public final lx3 n;
    public final boolean o;
    public final boolean p;
    public final BannerRequest q;
    public final defpackage.xo3 r;
    public final md1 s;
    public final pb t;

    /* JADX WARN: Illegal instructions before constructor call */
    public u13(lx3 lx3Var, ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, boolean z, boolean z2, BannerRequest bannerRequest, defpackage.xo3 xo3Var, defpackage.hp3 hp3Var, md1 md1Var, pb pbVar, defpackage.vl3 vl3Var) {
        lx3Var.getClass();
        ks3Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ec3Var.getClass();
        str.getClass();
        bannerRequest.getClass();
        xo3Var.getClass();
        hp3Var.getClass();
        md1Var.getClass();
        pbVar.getClass();
        vl3Var.getClass();
        Object obj = vl3Var.get();
        obj.getClass();
        super(ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, (eo2) obj);
        this.n = lx3Var;
        this.o = z;
        this.p = z2;
        this.q = bannerRequest;
        this.r = xo3Var;
        this.s = md1Var;
        this.t = pbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x01c8, code lost:
    
        if (r1 == r3) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // ads_mobile_sdk.n2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, r10 r10Var) throws ok1 {
        s13 s13Var;
        String str;
        if (r10Var instanceof s13) {
            s13Var = (s13) r10Var;
            int i = s13Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                s13Var.c = i - Integer.MIN_VALUE;
            } else {
                s13Var = new s13(this, r10Var);
            }
        }
        Object objA = s13Var.a;
        Object objF = xz0.f();
        int i2 = s13Var.c;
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
            lx3 lx3Var = this.n;
            AdRequest adRequestA = a(bundleG, mapX);
            j53 j53Var = this.c;
            ks3 ks3Var = this.a;
            boolean z2 = this.o;
            boolean z3 = this.p;
            AdSize adSize = this.q.getAdSize();
            if (adSize == null) {
                str = null;
                adSize = new AdSize(((p2) this.f.g.get(0)).a, ((p2) this.f.g.get(0)).b);
            } else {
                str = null;
            }
            AdSize adSize2 = adSize;
            String str2 = this.l;
            if (str2 == null) {
                vz0.l("innerAdUnitId");
                str2 = str;
            }
            BaseRequest baseRequest = this.b;
            BannerRequest bannerRequest = this.q;
            str2.getClass();
            bundleG.getClass();
            baseRequest.getClass();
            bannerRequest.getClass();
            BannerAdRequest bannerAdRequest = new BannerAdRequest(str2, baseRequest.t(), baseRequest.u(), baseRequest.v(), bundleG, baseRequest.x(), baseRequest.y(), mapX, baseRequest.A(), baseRequest.B(), baseRequest.z(), adSize2, sv.e(adSize2), bannerRequest.g(), bannerRequest.p(), baseRequest.C(), 0);
            defpackage.xo3 xo3Var = this.r;
            e84 e84Var = new e84();
            m13 m13Var = this.m;
            md1 md1Var = this.s;
            pb pbVar = this.t;
            s13Var.c = 1;
            ig0 ig0Var = (ig0) ((defpackage.wq3) ((mp) lx3Var).a.get());
            ig0Var.getClass();
            ig0Var.c = adRequestA;
            ig0 ig0Var2 = (ig0) ((defpackage.wq3) ((ig0) ((defpackage.wq3) ((ig0) ((defpackage.wq3) ((ig0) ((defpackage.wq3) ig0Var.a(j53Var))).a(ks3Var.a))).a(ks3Var.b))).a(z2));
            ig0Var2.o = bannerAdRequest;
            ig0Var2.n = Boolean.valueOf(z3);
            xo3Var.getClass();
            ig0Var2.m = xo3Var;
            ig0Var2.l = e84Var;
            objA = ((si1) ((bz3) ((ig0) ((defpackage.wq3) ((ig0) ((defpackage.wq3) ((ig0) ((defpackage.wq3) ((ig0) ((defpackage.wq3) ((ig0) ((defpackage.wq3) ig0Var2.a(m13Var))).b(true))).a(md1Var))).a(pbVar))).c(false))).a().J0.get())).a(s13Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA);
            str = null;
            ja4 ja4Var = (ja4) ((defpackage.lo1) objA).a();
            if (ja4Var instanceof q01) {
                return new q01(rh0.w(ja4Var));
            }
            if (ja4Var instanceof i01) {
                return ja4Var;
            }
            defpackage.iq3.a();
            return str;
        }
        n32.b(objA);
        str = null;
        s13Var.c = 2;
        objA = rh0.r((mh0) objA, s13Var);
    }
}
