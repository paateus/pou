package com.fyber.inneractive.sdk.config;

import android.content.Context;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class s0 {
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, z zVar) {
        boolean zIsLimitAdTrackingEnabled;
        AdvertisingIdClient.Info advertisingIdInfo;
        String id = null;
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
        } catch (Throwable th) {
            th = th;
            zIsLimitAdTrackingEnabled = false;
        }
        try {
            IAlog.e("limit ad tracking: %s", Boolean.valueOf(zIsLimitAdTrackingEnabled));
            if (zIsLimitAdTrackingEnabled) {
                IAlog.e("user has opt out of Ads Personalization. not accessing Advertising ID.", new Object[0]);
            } else {
                id = advertisingIdInfo.getId();
                IAlog.e("advertising id: %s", id);
            }
        } catch (Throwable th2) {
            th = th2;
            IAlog.e("Handled Exception:", new Object[0]);
            IAlog.e(com.fyber.inneractive.sdk.util.v.b(th), new Object[0]);
            IAlog.c("Advertising ID is not available. Please add Google Play Services library to improve your ad targeting.", new Object[0]);
            synchronized (zVar) {
            }
        }
        synchronized (zVar) {
            y yVar = zVar.b;
            yVar.a = id;
            yVar.b = zIsLimitAdTrackingEnabled;
            yVar.c = false;
        }
    }
}
