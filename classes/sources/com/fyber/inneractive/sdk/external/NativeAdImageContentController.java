package com.fyber.inneractive.sdk.external;

import com.fyber.inneractive.sdk.flow.l0;
import com.fyber.inneractive.sdk.flow.z;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class NativeAdImageContentController extends l0 {
    @Override // com.fyber.inneractive.sdk.flow.l0
    public boolean canControl(InneractiveAdSpot inneractiveAdSpot) {
        z adContent = inneractiveAdSpot.getAdContent();
        return (adContent instanceof NativeAdContent) && !adContent.isVideoAd();
    }
}
