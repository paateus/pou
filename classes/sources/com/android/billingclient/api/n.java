package com.android.billingclient.api;

import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzjs;
import defpackage.lh4;
import defpackage.mh4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class n {
    public static BillingResult a(Bundle bundle, String str, int i, lh4 lh4Var, int i2) throws Exception {
        if (!bundle.containsKey("BILLING_RESULT")) {
            com.google.android.gms.internal.play_billing.zzc.n(str, "delegateToBackendAsync does not contain a billing result in the response");
            zzjs zzjsVar = zzjs.MISSING_BILLING_RESULT_IN_DELEGATE_TO_BACKEND_RESPONSE;
            BillingResult billingResult = m.h;
            mh4.a(zzjsVar, billingResult, lh4Var, i, i2);
            return billingResult;
        }
        try {
            byte[] byteArray = bundle.getByteArray("BILLING_RESULT");
            if (byteArray == null) {
                throw new Exception("Billing result is null");
            }
            com.google.android.gms.internal.play_billing.zzeq zzeqVarG = com.google.android.gms.internal.play_billing.zzeq.G(byteArray);
            BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
            builderNewBuilder.setResponseCode(zzeqVarG.E());
            builderNewBuilder.setDebugMessage(zzeqVarG.H());
            BillingResult billingResultBuild = builderNewBuilder.build();
            if (billingResultBuild.getResponseCode() != 0) {
                mh4.a(zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY, billingResultBuild, lh4Var, i, i2);
                return billingResultBuild;
            }
            if (bundle.containsKey("RESPONSE_DATA")) {
                return billingResultBuild;
            }
            com.google.android.gms.internal.play_billing.zzc.n(str, "delegateToBackendAsync returned a bundle with neither an error nor response data");
            zzjs zzjsVar2 = zzjs.MISSING_RESPONSE_DATA_IN_DELEGATE_TO_BACKEND_RESPONSE;
            BillingResult billingResult2 = m.h;
            mh4.a(zzjsVar2, billingResult2, lh4Var, i, i2);
            return billingResult2;
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.o(str, "Failed parsing BillingResult.", e);
            zzjs zzjsVar3 = zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_BILLING_RESULT;
            BillingResult billingResult3 = m.h;
            mh4.b(zzjsVar3, billingResult3, lh4Var, i, i2, zzdc.zza(e));
            return billingResult3;
        }
    }
}
