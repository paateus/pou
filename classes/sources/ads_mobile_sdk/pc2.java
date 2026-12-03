package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pc2 implements MediationNativeListener {
    public final /* synthetic */ nm0 a;
    public final /* synthetic */ defpackage.ch3 b;
    public final /* synthetic */ hm0 c;

    public pc2(hm0 hm0Var, do3 do3Var, qc2 qc2Var) {
        this.a = qc2Var;
        this.b = do3Var;
        this.c = hm0Var;
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdClicked(MediationNativeAdapter mediationNativeAdapter) {
        mediationNativeAdapter.getClass();
        this.c.d();
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdClosed(MediationNativeAdapter mediationNativeAdapter) {
        mediationNativeAdapter.getClass();
        this.c.b();
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdFailedToLoad(MediationNativeAdapter mediationNativeAdapter, int i) {
        mediationNativeAdapter.getClass();
        do3 do3Var = (do3) this.b;
        String strA = do3Var.c.a(i);
        strA.getClass();
        do3Var.a(new AdError(i, strA, AdError.UNDEFINED_DOMAIN));
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdImpression(MediationNativeAdapter mediationNativeAdapter) {
        mediationNativeAdapter.getClass();
        this.c.e();
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdLeftApplication(MediationNativeAdapter mediationNativeAdapter) {
        mediationNativeAdapter.getClass();
        this.c.a();
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdLoaded(MediationNativeAdapter mediationNativeAdapter, UnifiedNativeAdMapper unifiedNativeAdMapper) {
        mediationNativeAdapter.getClass();
        unifiedNativeAdMapper.getClass();
        this.a.invoke(unifiedNativeAdMapper);
        ((do3) this.b).f();
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdOpened(MediationNativeAdapter mediationNativeAdapter) {
        mediationNativeAdapter.getClass();
        this.c.c();
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onVideoEnd(MediationNativeAdapter mediationNativeAdapter) {
        mediationNativeAdapter.getClass();
        this.c.a();
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdFailedToLoad(MediationNativeAdapter mediationNativeAdapter, AdError adError) {
        mediationNativeAdapter.getClass();
        adError.getClass();
        ((do3) this.b).a(adError);
    }
}
