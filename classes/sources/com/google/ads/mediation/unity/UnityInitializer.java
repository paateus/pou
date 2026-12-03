package com.google.ads.mediation.unity;

import android.content.Context;
import com.google.ads.mediation.unity.UnityAdsAdapterUtils;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.ads.metadata.MetaData;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class UnityInitializer {
    public static UnityInitializer b;
    public final UnityAdsWrapper a = new UnityAdsWrapper();

    private UnityInitializer() {
    }

    public static synchronized UnityInitializer a() {
        try {
            if (b == null) {
                b = new UnityInitializer();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public void initializeUnityAds(Context context, String str, IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        if (this.a.g()) {
            iUnityAdsInitializationListener.onInitializationComplete();
            return;
        }
        UnityAdsAdapterUtils.ConsentResult consentResultJ = UnityAdsAdapterUtils.j(context, UnityMediationAdapter.AD_TECHNOLOGY_PROVIDER_ID);
        if (consentResultJ == UnityAdsAdapterUtils.ConsentResult.TRUE) {
            MetaData metaDataB = this.a.b(context);
            metaDataB.set("gdpr.consent", Boolean.TRUE);
            metaDataB.commit();
        } else if (consentResultJ == UnityAdsAdapterUtils.ConsentResult.FALSE) {
            MetaData metaDataB2 = this.a.b(context);
            metaDataB2.set("gdpr.consent", Boolean.FALSE);
            metaDataB2.commit();
        }
        MediationMetaData mediationMetaDataA = this.a.a(context);
        mediationMetaDataA.setName("AdMob");
        mediationMetaDataA.setVersion(this.a.e());
        mediationMetaDataA.set("adapter_version", BuildConfig.ADAPTER_VERSION);
        mediationMetaDataA.commit();
        this.a.f(context, str, iUnityAdsInitializationListener);
    }
}
