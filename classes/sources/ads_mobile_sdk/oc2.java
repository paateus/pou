package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oc2 implements MediationInterstitialListener {
    public final /* synthetic */ rc2 a;
    public final /* synthetic */ defpackage.ch3 b;
    public final /* synthetic */ hm0 c;

    public oc2(hm0 hm0Var, do3 do3Var, rc2 rc2Var) {
        this.a = rc2Var;
        this.b = do3Var;
        this.c = hm0Var;
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdClicked(MediationInterstitialAdapter mediationInterstitialAdapter) {
        mediationInterstitialAdapter.getClass();
        this.c.d();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdClosed(MediationInterstitialAdapter mediationInterstitialAdapter) {
        mediationInterstitialAdapter.getClass();
        this.c.b();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdFailedToLoad(MediationInterstitialAdapter mediationInterstitialAdapter, int i) {
        mediationInterstitialAdapter.getClass();
        do3 do3Var = (do3) this.b;
        String strA = do3Var.c.a(i);
        strA.getClass();
        do3Var.a(new AdError(i, strA, AdError.UNDEFINED_DOMAIN));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdLeftApplication(MediationInterstitialAdapter mediationInterstitialAdapter) {
        mediationInterstitialAdapter.getClass();
        this.c.a();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdLoaded(MediationInterstitialAdapter mediationInterstitialAdapter) {
        mediationInterstitialAdapter.getClass();
        rc2 rc2Var = this.a;
        rc2Var.getClass();
        mediationInterstitialAdapter.getClass();
        rc2Var.d = mediationInterstitialAdapter;
        ((do3) this.b).f();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdOpened(MediationInterstitialAdapter mediationInterstitialAdapter) {
        mediationInterstitialAdapter.getClass();
        this.c.c();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdFailedToLoad(MediationInterstitialAdapter mediationInterstitialAdapter, AdError adError) {
        mediationInterstitialAdapter.getClass();
        adError.getClass();
        ((do3) this.b).a(adError);
    }
}
