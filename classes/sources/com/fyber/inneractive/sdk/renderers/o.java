package com.fyber.inneractive.sdk.renderers;

import com.google.android.gms.ads.AdSize;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public enum o {
    BANNER_WIDTH(320),
    BANNER_HEIGHT(50),
    BANNER_TABLET_HEIGHT(90),
    BANNER_TABLET_WIDTH(AdSize.LEADERBOARD_WIDTH),
    RECTANGLE_HEIGHT(AdSize.MEDIUM_RECTANGLE_HEIGHT),
    RECTANGLE_WIDTH(AdSize.MEDIUM_RECTANGLE_WIDTH);

    final int value;

    o(int i) {
        this.value = i;
    }
}
