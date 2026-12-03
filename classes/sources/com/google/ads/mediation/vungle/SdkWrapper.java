package com.google.ads.mediation.vungle;

import android.content.Context;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.InitializationListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface SdkWrapper {
    void getBiddingToken(Context context, BidTokenCallback bidTokenCallback);

    String getSdkVersion();

    void init(Context context, String str, InitializationListener initializationListener);

    boolean isInitialized();
}
