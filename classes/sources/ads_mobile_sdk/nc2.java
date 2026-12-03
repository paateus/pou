package ads_mobile_sdk;

import android.view.View;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nc2 implements MediationBannerListener {
    public final /* synthetic */ defpackage.ch3 a;
    public final /* synthetic */ rc2 b;
    public final /* synthetic */ hm0 c;

    public nc2(hm0 hm0Var, do3 do3Var, rc2 rc2Var) {
        this.a = do3Var;
        this.b = rc2Var;
        this.c = hm0Var;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdClicked(MediationBannerAdapter mediationBannerAdapter) {
        mediationBannerAdapter.getClass();
        this.c.d();
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdClosed(MediationBannerAdapter mediationBannerAdapter) {
        mediationBannerAdapter.getClass();
        this.c.b();
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdFailedToLoad(MediationBannerAdapter mediationBannerAdapter, int i) {
        mediationBannerAdapter.getClass();
        do3 do3Var = (do3) this.a;
        String strA = do3Var.c.a(i);
        strA.getClass();
        do3Var.a(new AdError(i, strA, AdError.UNDEFINED_DOMAIN));
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdLeftApplication(MediationBannerAdapter mediationBannerAdapter) {
        mediationBannerAdapter.getClass();
        this.c.a();
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdLoaded(MediationBannerAdapter mediationBannerAdapter) {
        mediationBannerAdapter.getClass();
        View bannerView = mediationBannerAdapter.getBannerView();
        if (bannerView == null) {
            ((do3) this.a).a(new AdError(0, "Adapter returned a non-null View for getBannerView() after invoking the onAdLoaded() callback.", AdError.GOOGLE_MOBILE_ADS_DOMAIN));
        } else {
            rc2 rc2Var = this.b;
            rc2Var.getClass();
            rc2Var.b = bannerView;
            ((do3) this.a).f();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdOpened(MediationBannerAdapter mediationBannerAdapter) {
        mediationBannerAdapter.getClass();
        this.c.c();
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAppEvent(MediationBannerAdapter mediationBannerAdapter, String str, String str2) {
        mediationBannerAdapter.getClass();
        str.getClass();
        str2.getClass();
        hm0 hm0Var = this.c;
        hm0Var.getClass();
        str.getClass();
        str2.getClass();
        defpackage.r04 r04VarA = hm0Var.a();
        if (r04VarA != null) {
            gp3 gp3Var = (gp3) r04VarA;
            str.getClass();
            str2.getClass();
            o20 o20Var = gp3Var.a;
            xo3 xo3Var = new xo3(gp3Var, str, str2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(xo3Var, null), 2, (Object) null);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdFailedToLoad(MediationBannerAdapter mediationBannerAdapter, AdError adError) {
        mediationBannerAdapter.getClass();
        adError.getClass();
        ((do3) this.a).a(adError);
    }
}
