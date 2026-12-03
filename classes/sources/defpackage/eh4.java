package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ExternalOfferReportingDetails;
import com.android.billingclient.api.ExternalOfferReportingDetailsListener;
import com.android.billingclient.api.m;
import com.android.billingclient.api.zza;
import com.android.billingclient.api.zzcm;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzy;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class eh4 extends zzy {
    public final ExternalOfferReportingDetailsListener b;
    public final lh4 c;
    public final int d;

    public /* synthetic */ eh4(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, lh4 lh4Var, int i, zzcm zzcmVar) {
        this.b = externalOfferReportingDetailsListener;
        this.c = lh4Var;
        this.d = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzz
    public final void a(Bundle bundle) {
        if (bundle == null) {
            lh4 lh4Var = this.c;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_FROM_CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL;
            BillingResult billingResult = m.h;
            int i = zzdc.zza;
            lh4Var.k(zzdc.zzb(zzjsVar, 24, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onExternalOfferReportingDetailsResponse(billingResult, null);
            return;
        }
        int iB = zzc.b(bundle, "BillingClient");
        BillingResult billingResultA = m.a(iB, zzc.j(bundle, "BillingClient"));
        if (iB != 0) {
            zzc.n("BillingClient", zza.a(iB, "createExternalOfferReportingDetailsAsync() failed. Response code: "));
            lh4 lh4Var2 = this.c;
            zzjs zzjsVar2 = zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i2 = zzdc.zza;
            lh4Var2.k(zzdc.zzb(zzjsVar2, 24, billingResultA, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onExternalOfferReportingDetailsResponse(billingResultA, null);
            return;
        }
        try {
            this.b.onExternalOfferReportingDetailsResponse(billingResultA, new ExternalOfferReportingDetails(bundle.getString("CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS")));
        } catch (JSONException e) {
            zzc.o("BillingClient", "Error when parsing invalid external offer reporting details. \n Exception: ", e);
            lh4 lh4Var3 = this.c;
            zzjs zzjsVar3 = zzjs.ERROR_DECODING_EXTERNAL_OFFER_REPORTING_DETAILS;
            BillingResult billingResult2 = m.h;
            int i3 = zzdc.zza;
            lh4Var3.k(zzdc.zzb(zzjsVar3, 24, billingResult2, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onExternalOfferReportingDetailsResponse(billingResult2, null);
        }
    }
}
