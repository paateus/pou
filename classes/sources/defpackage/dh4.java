package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.AlternativeBillingOnlyReportingDetails;
import com.android.billingclient.api.AlternativeBillingOnlyReportingDetailsListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.m;
import com.android.billingclient.api.zza;
import com.android.billingclient.api.zzcm;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzw;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dh4 extends zzw {
    public final AlternativeBillingOnlyReportingDetailsListener b;
    public final lh4 c;
    public final int d;

    public /* synthetic */ dh4(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, lh4 lh4Var, int i, zzcm zzcmVar) {
        this.b = alternativeBillingOnlyReportingDetailsListener;
        this.c = lh4Var;
        this.d = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzx
    public final void a(Bundle bundle) {
        if (bundle == null) {
            lh4 lh4Var = this.c;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_FROM_CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL;
            BillingResult billingResult = m.h;
            int i = zzdc.zza;
            lh4Var.k(zzdc.zzb(zzjsVar, 15, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onAlternativeBillingOnlyTokenResponse(billingResult, null);
            return;
        }
        int iB = zzc.b(bundle, "BillingClient");
        BillingResult billingResultA = m.a(iB, zzc.j(bundle, "BillingClient"));
        if (iB != 0) {
            zzc.n("BillingClient", zza.a(iB, "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: "));
            lh4 lh4Var2 = this.c;
            zzjs zzjsVar2 = zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i2 = zzdc.zza;
            lh4Var2.k(zzdc.zzb(zzjsVar2, 15, billingResultA, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onAlternativeBillingOnlyTokenResponse(billingResultA, null);
            return;
        }
        try {
            this.b.onAlternativeBillingOnlyTokenResponse(billingResultA, new AlternativeBillingOnlyReportingDetails(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")));
        } catch (JSONException e) {
            zzc.o("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e);
            lh4 lh4Var3 = this.c;
            zzjs zzjsVar3 = zzjs.ERROR_DECODING_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS;
            BillingResult billingResult2 = m.h;
            int i3 = zzdc.zza;
            lh4Var3.k(zzdc.zzb(zzjsVar3, 15, billingResult2, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.d);
            this.b.onAlternativeBillingOnlyTokenResponse(billingResult2, null);
        }
    }
}
