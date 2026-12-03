package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.AdError;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.rb4;
import defpackage.xc4;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ip implements y54 {
    public final BaseRequest a;
    public final BannerRequest b;
    public final l43 c;
    public final Context d;
    public final f0 e;
    public final hm0 f;
    public final defpackage.kj3 g;
    public final defpackage.xo3 h;

    public ip(BaseRequest baseRequest, BannerRequest bannerRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var, defpackage.xo3 xo3Var) {
        baseRequest.getClass();
        bannerRequest.getClass();
        l43Var.getClass();
        context.getClass();
        f0Var.getClass();
        hm0Var.getClass();
        vl3Var.getClass();
        xo3Var.getClass();
        this.a = baseRequest;
        this.b = bannerRequest;
        this.c = l43Var;
        this.d = context;
        this.e = f0Var;
        this.f = hm0Var;
        this.g = vl3Var;
        this.h = xo3Var;
    }

    @Override // defpackage.y54
    public final void a(ec3 ec3Var, i2 i2Var, defpackage.du3 du3Var, do3 do3Var) {
        rc2 rc2Var = (rc2) du3Var;
        ec3Var.getClass();
        i2Var.getClass();
        rc2Var.getClass();
        do3Var.getClass();
        AdSize adSize = this.b.getAdSize();
        if (adSize == null) {
            do3Var.a(new AdError(0, "No AdSize available for banner mediation. This may happen when a server-to-server ad response triggers mediation but no AdSize was provided in the signal request.", AdError.GOOGLE_MOBILE_ADS_DOMAIN));
            return;
        }
        Context contextG = this.e.g();
        if (contextG == null) {
            contextG = this.d;
        }
        rc2Var.a(contextG, adSize, this.a, this.c.a(), i2Var.c, do3Var, this.f);
    }

    @Override // defpackage.y54
    public final void a(xc4 xc4Var) {
        defpackage.iz3 iz3Var = (defpackage.iz3) xc4Var;
        iz3Var.getClass();
        ((defpackage.s14) ((fj0) iz3Var).Q.get()).getClass();
    }

    @Override // defpackage.y54
    public final rb4 a(ec3 ec3Var, i2 i2Var, Object obj) {
        rc2 rc2Var = (rc2) obj;
        ec3Var.getClass();
        i2Var.getClass();
        rc2Var.getClass();
        defpackage.hx3 hx3Var = (defpackage.hx3) this.g.get();
        View view = rc2Var.b;
        if (view == null) {
            vz0.l("view");
            view = null;
        }
        ej0 ej0Var = (ej0) hx3Var;
        ej0Var.getClass();
        view.getClass();
        ej0Var.q = view;
        defpackage.xo3 xo3Var = this.h;
        xo3Var.getClass();
        ej0Var.p = xo3Var;
        return ej0Var;
    }
}
