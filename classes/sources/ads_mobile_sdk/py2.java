package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRefreshCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class py2 extends lt2 implements bn0 {
    public final /* synthetic */ wy2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py2(wy2 wy2Var, r10 r10Var) {
        super(2, r10Var);
        this.a = wy2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new py2(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new py2(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        wy2 wy2Var = this.a;
        BannerAdRefreshCallback bannerAdRefreshCallback = (BannerAdRefreshCallback) wy2Var.v.getValue(wy2Var, wy2.C[0]);
        if (bannerAdRefreshCallback != null) {
            bannerAdRefreshCallback.b();
        }
        return j03.a;
    }
}
