package com.fyber.inneractive.sdk.external;

import com.fyber.inneractive.sdk.flow.x0;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class InneractiveAdRequest extends x0 {
    public static final double FLOOR_PRICE_MAX_VALUE = 400000.0d;
    public static final double FLOOR_PRICE_MIN_VALUE = 0.0d;
    public final String c;
    public com.fyber.inneractive.sdk.config.x0 d;
    public Double e;

    public InneractiveAdRequest(String str) {
        this.c = str;
    }

    public Double getFloorPrice() {
        return this.e;
    }

    @Deprecated
    public boolean getMuteVideo() {
        return InneractiveAdManager.getMuteVideo();
    }

    public com.fyber.inneractive.sdk.config.x0 getSelectedUnitConfig() {
        return this.d;
    }

    public String getSpotId() {
        return this.c;
    }

    @Deprecated
    public InneractiveUserConfig getUserParams() {
        return InneractiveAdManager.getUserParams();
    }

    public void setFloorPrice(double d) {
        double dMax = Double.isNaN(d) ? 0.0d : Math.max(0.0d, Math.min(d, 400000.0d));
        if (dMax != d) {
            IAlog.f("Invalid floor price: %.2f \u2014 adjusted to %.2f.", Double.valueOf(d), Double.valueOf(dMax));
        }
        this.e = Double.valueOf(dMax);
    }

    @Deprecated
    public void setMuteVideo(boolean z) {
        InneractiveAdManager.setMuteVideo(z);
    }

    public void setSelectedUnitConfig(com.fyber.inneractive.sdk.config.x0 x0Var) {
        this.d = x0Var;
    }

    @Deprecated
    public void setUserParams(InneractiveUserConfig inneractiveUserConfig) {
        InneractiveAdManager.setUserParams(inneractiveUserConfig);
    }
}
