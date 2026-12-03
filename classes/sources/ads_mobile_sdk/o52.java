package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.in3;
import defpackage.ja4;
import defpackage.mb4;
import defpackage.p74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o52 implements defpackage.bl3 {
    public final defpackage.kj3 a;
    public final nd1 b;
    public final in3 c;
    public final ex0 d;

    public o52(defpackage.vl3 vl3Var, nd1 nd1Var, in3 in3Var, ex0 ex0Var) {
        vl3Var.getClass();
        nd1Var.getClass();
        in3Var.getClass();
        ex0Var.getClass();
        this.a = vl3Var;
        this.b = nd1Var;
        this.c = in3Var;
        this.d = ex0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bl3
    public final ja4 a(AdRequest adRequest, int i) {
        adRequest.getClass();
        NativeRequest nativeRequest = adRequest instanceof NativeRequest ? (NativeRequest) adRequest : null;
        if (nativeRequest == null) {
            return new m01("Expected NativeRequest but received " + g12.b(adRequest.getClass()).c());
        }
        this.c.getClass();
        String strValueOf = String.valueOf(in3.a());
        Object obj = this.a.get();
        obj.getClass();
        return new q01(((ug0) ((p74) mb4.a((defpackage.wg3) obj, adRequest, j53.i, strValueOf, this.b, this.d))).a(nativeRequest).a(i).d(false).a(new defpackage.yz3()).a());
    }
}
