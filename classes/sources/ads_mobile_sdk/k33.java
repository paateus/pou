package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdEventCallback;
import defpackage.bg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k33 extends wo {
    public final wy2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k33(ck1 ck1Var, o53 o53Var, wy2 wy2Var) {
        super(ck1Var, o53Var);
        ck1Var.getClass();
        o53Var.getClass();
        wy2Var.getClass();
        this.e = wy2Var;
    }

    @Override // ads_mobile_sdk.eq
    public final bg4 a() {
        return (bg4) this.e.u.a("The backing field has not yet been initialized.");
    }

    @Override // ads_mobile_sdk.wo
    public final ck1 b() {
        return (ck1) this.e.u.a("The backing field has not yet been initialized.");
    }

    @Override // ads_mobile_sdk.eq, com.google.android.libraries.ads.mobile.sdk.common.Ad
    public final void destroy() {
        this.e.b();
    }

    @Override // ads_mobile_sdk.wo, com.google.android.libraries.ads.mobile.sdk.banner.BannerAd
    public final void setAdEventCallback(BannerAdEventCallback bannerAdEventCallback) {
        b().j().a(bannerAdEventCallback);
    }
}
