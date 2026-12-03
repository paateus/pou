package com.google.ads.mediation.unity;

import android.content.Context;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
class UnityBannerViewFactory {
    public UnityBannerViewWrapper a(Context context, String str, UnityBannerSize unityBannerSize) {
        return new UnityBannerViewWrapper(new BannerView(context, str, unityBannerSize));
    }
}
