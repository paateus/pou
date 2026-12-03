package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRefreshCallback;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sy2 extends lt2 implements bn0 {
    public final /* synthetic */ wy2 a;
    public final /* synthetic */ ja4 b;
    public final /* synthetic */ ResponseInfo c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy2(ResponseInfo responseInfo, wy2 wy2Var, ja4 ja4Var, r10 r10Var) {
        super(2, r10Var);
        this.a = wy2Var;
        this.b = ja4Var;
        this.c = responseInfo;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new sy2(this.c, this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        wy2 wy2Var = this.a;
        BannerAdRefreshCallback bannerAdRefreshCallback = (BannerAdRefreshCallback) wy2Var.v.getValue(wy2Var, wy2.C[0]);
        if (bannerAdRefreshCallback != null) {
            wy2 wy2Var2 = this.a;
            i01 i01Var = (i01) this.b;
            ResponseInfo responseInfo = this.c;
            wy2Var2.getClass();
            bannerAdRefreshCallback.a(px2.a(i01Var, responseInfo));
        }
        return j03.a;
    }
}
