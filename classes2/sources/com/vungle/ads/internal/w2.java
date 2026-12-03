package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.VungleAds;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.w2;
import defpackage.i81;
import defpackage.k81;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class w2 {
    public static void a(Context context, final BidTokenCallback bidTokenCallback) {
        context.getClass();
        bidTokenCallback.getClass();
        if (com.vungle.ads.internal.util.z.a()) {
            new SdkVersionTooLow("RTB: SDK is supported only for API versions 25 and above.").logErrorNoReturnValue$vungle_ads_release();
            bidTokenCallback.onBidTokenError("RTB: SDK is supported only for API versions 25 and above.");
            return;
        }
        if (!VungleAds.Companion.isInitialized()) {
            PrivacyManager privacyManager = PrivacyManager.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            privacyManager.a(applicationContext);
        }
        k81 k81Var = k81.a;
        final g81 g81VarB = i81.b(k81Var, new u2(context));
        ((com.vungle.ads.internal.executor.d) i81.b(k81Var, new v2(context)).getValue()).a().execute(new Runnable() { // from class: sb4
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                w2.a(bidTokenCallback, g81VarB);
            }
        });
    }

    public static final void a(BidTokenCallback bidTokenCallback, g81 g81Var) throws Throwable {
        bidTokenCallback.getClass();
        g81Var.getClass();
        j2 j2Var = new j2(Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS);
        j2Var.e();
        com.vungle.ads.internal.bidding.b bVarB = ((com.vungle.ads.internal.bidding.e) g81Var.getValue()).b();
        j2Var.d();
        if (bVarB.a().length() > 0) {
            bidTokenCallback.onBidTokenCollected(bVarB.a());
        } else {
            j2Var.a(Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS);
            j2Var.a(bVarB.b());
            bidTokenCallback.onBidTokenError(bVarB.b());
        }
        AnalyticsClient.a(AnalyticsClient.INSTANCE, j2Var, (com.vungle.ads.internal.util.s) null, 6);
    }
}
