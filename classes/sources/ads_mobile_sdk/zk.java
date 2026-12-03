package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import defpackage.cc4;
import defpackage.in3;
import defpackage.ja4;
import defpackage.mb4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zk implements defpackage.bl3 {
    public final defpackage.kj3 a;
    public final nd1 b;
    public final in3 c;
    public final ex0 d;

    public zk(defpackage.vl3 vl3Var, nd1 nd1Var, in3 in3Var, ex0 ex0Var) {
        vl3Var.getClass();
        nd1Var.getClass();
        in3Var.getClass();
        ex0Var.getClass();
        this.a = vl3Var;
        this.b = nd1Var;
        this.c = in3Var;
        this.d = ex0Var;
    }

    @Override // defpackage.bl3
    public final ja4 a(AdRequest adRequest, int i) {
        adRequest.getClass();
        if ((adRequest instanceof AppOpenAdRequest ? (AppOpenAdRequest) adRequest : null) == null) {
            return new m01("Expected AppOpenAdRequest but received " + g12.b(adRequest.getClass()).c());
        }
        this.c.getClass();
        String strValueOf = String.valueOf(in3.a());
        Object obj = this.a.get();
        obj.getClass();
        return new q01(((eg0) ((cc4) mb4.a((defpackage.wg3) obj, adRequest, j53.e, strValueOf, this.b, this.d))).a());
    }
}
