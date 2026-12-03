package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.AlternativeBillingOnlyAvailabilityListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.m;
import com.android.billingclient.api.zza;
import com.android.billingclient.api.zzcm;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzal;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjz;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fh4 extends zzal {
    public final AlternativeBillingOnlyAvailabilityListener b;
    public final lh4 c;
    public final int d;

    public /* synthetic */ fh4(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, lh4 lh4Var, int i, zzcm zzcmVar) {
        this.b = alternativeBillingOnlyAvailabilityListener;
        this.c = lh4Var;
        this.d = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final void a(Bundle bundle) {
        if (bundle == null) {
            lh4 lh4Var = this.c;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_FROM_IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL;
            BillingResult billingResult = m.h;
            int i = zzdc.zza;
            lh4Var.k(zzdc.zzb(zzjsVar, 14, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onAlternativeBillingOnlyAvailabilityResponse(billingResult);
            return;
        }
        int iB = zzc.b(bundle, "BillingClient");
        BillingResult billingResultA = m.a(iB, zzc.j(bundle, "BillingClient"));
        if (iB != 0) {
            zzc.n("BillingClient", zza.a(iB, "isAlternativeBillingOnlyAvailableAsync() failed. Response code: "));
            lh4 lh4Var2 = this.c;
            zzjs zzjsVar2 = zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i2 = zzdc.zza;
            lh4Var2.k(zzdc.zzb(zzjsVar2, 14, billingResultA, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
        }
        this.b.onAlternativeBillingOnlyAvailabilityResponse(billingResultA);
    }
}
