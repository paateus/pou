package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.bz3;
import defpackage.ja4;
import defpackage.p74;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a23 extends l13 {
    public final defpackage.yr3 n;
    public final boolean o;
    public final md1 p;
    public final NativeRequest q;
    public final int r;
    public final boolean s;
    public final defpackage.hp3 t;
    public final pb u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a23(defpackage.yr3 yr3Var, ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, boolean z, md1 md1Var, NativeRequest nativeRequest, int i2, boolean z2, defpackage.hp3 hp3Var, pb pbVar, eo2 eo2Var) {
        super(ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, eo2Var);
        yr3Var.getClass();
        ks3Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ec3Var.getClass();
        str.getClass();
        md1Var.getClass();
        nativeRequest.getClass();
        hp3Var.getClass();
        pbVar.getClass();
        eo2Var.getClass();
        this.n = yr3Var;
        this.o = z;
        this.p = md1Var;
        this.q = nativeRequest;
        this.r = i2;
        this.s = z2;
        this.t = hp3Var;
        this.u = pbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x01da, code lost:
    
        if (r1 == r3) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // ads_mobile_sdk.n2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, r10 r10Var) throws ok1 {
        z13 z13Var;
        Object obj;
        if (r10Var instanceof z13) {
            z13Var = (z13) r10Var;
            int i = z13Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                z13Var.c = i - Integer.MIN_VALUE;
            } else {
                z13Var = new z13(this, r10Var);
            }
        }
        Object objA = z13Var.a;
        Object objF = xz0.f();
        int i2 = z13Var.c;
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
            defpackage.yr3 yr3Var = this.n;
            AdRequest adRequestA = a(bundleG, mapX);
            j53 j53Var = this.c;
            ks3 ks3Var = this.a;
            boolean z2 = this.o;
            m13 m13Var = this.m;
            md1 md1Var = this.p;
            String str = this.l;
            if (str != null) {
                obj = null;
            } else {
                vz0.l("innerAdUnitId");
                obj = null;
                str = null;
            }
            BaseRequest baseRequest = this.b;
            NativeRequest nativeRequest = this.q;
            str.getClass();
            bundleG.getClass();
            baseRequest.getClass();
            nativeRequest.getClass();
            NativeAdRequest nativeAdRequest = new NativeAdRequest(str, baseRequest.t(), baseRequest.u(), baseRequest.v(), bundleG, baseRequest.x(), baseRequest.y(), mapX, baseRequest.A(), baseRequest.B(), baseRequest.z(), nativeRequest.h(), nativeRequest.b(), nativeRequest.c(), nativeRequest.getMediaAspectRatio(), nativeRequest.i(), nativeRequest.g(), nativeRequest.e(), nativeRequest.n(), nativeRequest.k(), nativeRequest.getAdSize(), nativeRequest.a(), nativeRequest.p(), baseRequest.C(), false, 0);
            int i3 = this.r;
            boolean z3 = this.s;
            defpackage.hp3 hp3Var = this.t;
            pb pbVar = this.u;
            z13Var.c = 1;
            ug0 ug0Var = (ug0) ((p74) ((j82) yr3Var).a.get());
            ug0Var.getClass();
            ug0Var.c = adRequestA;
            ug0 ug0Var2 = (ug0) ((p74) ((ug0) ((p74) ((ug0) ((p74) ((ug0) ((p74) ((ug0) ((p74) ((ug0) ((p74) ((ug0) ((p74) ((ug0) ((p74) ug0Var.a(j53Var))).a(ks3Var.a))).a(ks3Var.b))).a(z2))).a(m13Var))).b(true))).c(false))).a(md1Var));
            ug0Var2.m = nativeAdRequest;
            objA = ((si1) ((bz3) ((ug0) ((p74) ug0Var2.a(i3).d(z3).a(hp3Var).a(pbVar))).a().K0.get())).a(z13Var);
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
            obj = null;
            ja4 ja4Var = (ja4) ((defpackage.lo1) objA).a();
            if (ja4Var instanceof q01) {
                return new q01(rh0.w(new q01(((q01) ja4Var).b)));
            }
            if (ja4Var instanceof i01) {
                return ja4Var;
            }
            defpackage.iq3.a();
            return obj;
        }
        n32.b(objA);
        obj = null;
        z13Var.c = 2;
        objA = rh0.r((mh0) objA, z13Var);
    }
}
