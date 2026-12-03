package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.gson.JsonObject;
import defpackage.rb4;
import defpackage.xc4;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ep implements y54 {
    public final BaseRequest a;
    public final BannerRequest b;
    public final l43 c;
    public final Context d;
    public final f0 e;
    public final hm0 f;
    public final defpackage.kj3 g;
    public final defpackage.xo3 h;

    public ep(BaseRequest baseRequest, BannerRequest bannerRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var, defpackage.xo3 xo3Var) {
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
        qv1 qv1Var = (qv1) du3Var;
        ec3Var.getClass();
        i2Var.getClass();
        qv1Var.getClass();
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
        Context context = contextG;
        BaseRequest baseRequest = this.a;
        RequestConfiguration requestConfigurationA = this.c.a();
        JsonObject jsonObject = i2Var.c;
        hm0 hm0Var = this.f;
        qv1Var.getClass();
        context.getClass();
        baseRequest.getClass();
        requestConfigurationA.getClass();
        jsonObject.getClass();
        do3Var.getClass();
        hm0Var.getClass();
        Adapter adapter = qv1Var.a;
        Bundle bundleB = defpackage.ir3.b(jsonObject);
        Bundle bundleA = defpackage.ir3.a(baseRequest, qv1Var.a);
        boolean zJ = requestConfigurationA.j(context);
        int iD = requestConfigurationA.g().d();
        int iD2 = requestConfigurationA.h().d();
        String strD = defpackage.ir3.d(jsonObject, requestConfigurationA);
        int iG = adSize.g();
        int iD3 = adSize.d();
        String strC = adSize.c();
        boolean zI = adSize.i();
        boolean zK = adSize.k();
        int iD4 = adSize.d();
        strC.getClass();
        MediationBannerAdConfiguration mediationBannerAdConfiguration = new MediationBannerAdConfiguration(context, com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, bundleB, bundleA, zJ, null, iD, iD2, strD, new com.google.android.gms.ads.AdSize(iG, iD3, strC, zI, zK, iD4), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        kv1 kv1Var = new kv1(qv1Var);
        do3Var.getClass();
        hm0Var.getClass();
        adapter.loadBannerAd(mediationBannerAdConfiguration, new yv1(hm0Var, do3Var, kv1Var));
    }

    @Override // defpackage.y54
    public final void a(xc4 xc4Var) {
        defpackage.iz3 iz3Var = (defpackage.iz3) xc4Var;
        iz3Var.getClass();
        ((defpackage.s14) ((fj0) iz3Var).Q.get()).getClass();
    }

    @Override // defpackage.y54
    public final rb4 a(ec3 ec3Var, i2 i2Var, Object obj) {
        qv1 qv1Var = (qv1) obj;
        ec3Var.getClass();
        i2Var.getClass();
        qv1Var.getClass();
        defpackage.hx3 hx3Var = (defpackage.hx3) this.g.get();
        View view = qv1Var.b;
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
