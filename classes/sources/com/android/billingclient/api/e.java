package com.android.billingclient.api;

import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjz;
import defpackage.lh4;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e extends com.google.android.gms.internal.play_billing.zzaf {
    public final BillingConfigResponseListener b;
    public final lh4 c;
    public final int d;

    public /* synthetic */ e(BillingConfigResponseListener billingConfigResponseListener, lh4 lh4Var, int i, zzcm zzcmVar) {
        this.b = billingConfigResponseListener;
        this.c = lh4Var;
        this.d = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzag
    public final void a(Bundle bundle) {
        if (bundle == null) {
            lh4 lh4Var = this.c;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL;
            BillingResult billingResult = m.h;
            int i = zzdc.zza;
            lh4Var.k(zzdc.zzb(zzjsVar, 13, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onBillingConfigResponse(billingResult, null);
            return;
        }
        int iB = com.google.android.gms.internal.play_billing.zzc.b(bundle, "BillingClient");
        String strJ = com.google.android.gms.internal.play_billing.zzc.j(bundle, "BillingClient");
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(iB);
        builderNewBuilder.setDebugMessage(strJ);
        if (iB != 0) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", zza.a(iB, "getBillingConfig() failed. Response code: "));
            BillingResult billingResultBuild = builderNewBuilder.build();
            lh4 lh4Var2 = this.c;
            zzjs zzjsVar2 = zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i2 = zzdc.zza;
            lh4Var2.k(zzdc.zzb(zzjsVar2, 13, billingResultBuild, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onBillingConfigResponse(billingResultBuild, null);
            return;
        }
        if (!bundle.containsKey("BILLING_CONFIG")) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
            builderNewBuilder.setResponseCode(6);
            BillingResult billingResultBuild2 = builderNewBuilder.build();
            lh4 lh4Var3 = this.c;
            zzjs zzjsVar3 = zzjs.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE;
            int i3 = zzdc.zza;
            lh4Var3.k(zzdc.zzb(zzjsVar3, 13, billingResultBuild2, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onBillingConfigResponse(billingResultBuild2, null);
            return;
        }
        try {
            this.b.onBillingConfigResponse(builderNewBuilder.build(), new BillingConfig(bundle.getString("BILLING_CONFIG")));
        } catch (JSONException e) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e);
            lh4 lh4Var4 = this.c;
            zzjs zzjsVar4 = zzjs.ERROR_DECODING_BILLING_CONFIG_DATA;
            BillingResult billingResult2 = m.h;
            int i4 = zzdc.zza;
            lh4Var4.k(zzdc.zzb(zzjsVar4, 13, billingResult2, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onBillingConfigResponse(billingResult2, null);
        }
    }
}
