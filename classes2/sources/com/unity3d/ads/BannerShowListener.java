package com.unity3d.ads;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface BannerShowListener {
    void onClicked(BannerAd bannerAd);

    void onFailedToShow(BannerAd bannerAd, UnityAdsError unityAdsError);

    void onImpression(BannerAd bannerAd);
}
