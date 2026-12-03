package com.google.android.gms.ads.mediation;

import com.google.android.gms.ads.AdError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface MediationAdLoadCallback<MediationAdT, MediationAdCallbackT> {
    void onFailure(AdError adError);

    void onFailure(String str);

    MediationAdCallbackT onSuccess(MediationAdT mediationadt);
}
