package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdRequest;
import defpackage.kh3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ii0 implements kh3 {
    public final vf0 a;
    public AdRequest b;
    public BaseRequest c;
    public j53 d;
    public Boolean e;
    public Boolean f;
    public BannerRequest g;
    public BannerAdRequest h;
    public PictureInPictureAdRequest i;

    public ii0(vf0 vf0Var) {
        this.a = vf0Var;
    }

    @Override // defpackage.kh3
    public final defpackage.lj3 a() {
        defpackage.xv3.b(this.b, AdRequest.class);
        defpackage.xv3.b(this.c, BaseRequest.class);
        defpackage.xv3.b(this.d, j53.class);
        defpackage.xv3.b(this.e, Boolean.class);
        defpackage.xv3.b(this.f, Boolean.class);
        defpackage.xv3.b(this.g, BannerRequest.class);
        defpackage.xv3.b(this.h, BannerAdRequest.class);
        defpackage.xv3.b(this.i, PictureInPictureAdRequest.class);
        return new ji0(this.a, this.c, this.d, this.e, this.f, this.h, this.i);
    }

    @Override // defpackage.gn3
    public final Object b(boolean z) {
        this.e = Boolean.valueOf(z);
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(AdRequest adRequest) {
        adRequest.getClass();
        this.b = adRequest;
        return this;
    }

    @Override // defpackage.kh3
    public final kh3 a(BannerAdRequest bannerAdRequest) {
        bannerAdRequest.getClass();
        this.h = bannerAdRequest;
        return this;
    }

    @Override // defpackage.kh3
    public final kh3 a(BannerRequest bannerRequest) {
        bannerRequest.getClass();
        this.g = bannerRequest;
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(BaseRequest baseRequest) {
        baseRequest.getClass();
        this.c = baseRequest;
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(boolean z) {
        this.f = Boolean.valueOf(z);
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(j53 j53Var) {
        this.d = j53.f;
        return this;
    }
}
