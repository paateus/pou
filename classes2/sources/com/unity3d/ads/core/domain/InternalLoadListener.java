package com.unity3d.ads.core.domain;

import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.core.data.model.AdObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface InternalLoadListener {
    void onAdLoadFail(UnityAdsError unityAdsError);

    void onAdLoaded(AdObject adObject);
}
