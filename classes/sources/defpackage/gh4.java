package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ExternalOfferAvailabilityListener;
import com.android.billingclient.api.m;
import com.android.billingclient.api.zza;
import com.android.billingclient.api.zzcm;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzan;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjz;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gh4 extends zzan {
    public final ExternalOfferAvailabilityListener b;
    public final lh4 c;
    public final int d;

    public /* synthetic */ gh4(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, lh4 lh4Var, int i, zzcm zzcmVar) {
        this.b = externalOfferAvailabilityListener;
        this.c = lh4Var;
        this.d = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzao
    public final void a(Bundle bundle) {
        if (bundle == null) {
            lh4 lh4Var = this.c;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_FROM_IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL;
            BillingResult billingResult = m.h;
            int i = zzdc.zza;
            lh4Var.k(zzdc.zzb(zzjsVar, 23, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onExternalOfferAvailabilityResponse(billingResult);
            return;
        }
        int iB = zzc.b(bundle, "BillingClient");
        BillingResult billingResultA = m.a(iB, zzc.j(bundle, "BillingClient"));
        if (iB != 0) {
            zzc.n("BillingClient", zza.a(iB, "isExternalOfferAvailableAsync() failed. Response code: "));
            lh4 lh4Var2 = this.c;
            zzjs zzjsVar2 = zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i2 = zzdc.zza;
            lh4Var2.k(zzdc.zzb(zzjsVar2, 23, billingResultA, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
        }
        this.b.onExternalOfferAvailabilityResponse(billingResultA);
    }
}
