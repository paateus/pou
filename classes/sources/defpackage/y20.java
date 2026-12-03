package defpackage;

import android.os.Bundle;
import android.os.Handler;
import com.android.billingclient.api.BillingProgramReportingDetails;
import com.android.billingclient.api.BillingProgramReportingDetailsListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.m;
import com.android.billingclient.api.n;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzab;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzdx;
import com.google.android.gms.internal.play_billing.zzjs;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y20 extends zzab {
    public final BillingProgramReportingDetailsListener b;
    public final int c;
    public final int d;
    public final Handler e;
    public final ExecutorService f;
    public final lh4 g;

    public y20(BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, int i, lh4 lh4Var, int i2, Handler handler, ExecutorService executorService) {
        billingProgramReportingDetailsListener.getClass();
        this.b = billingProgramReportingDetailsListener;
        this.c = i;
        this.g = lh4Var;
        this.d = i2;
        this.e = handler;
        this.f = executorService;
    }

    public final BillingProgramReportingDetails L1(Bundle bundle) throws Exception {
        byte[] byteArray = bundle.getByteArray("RESPONSE_DATA");
        if (byteArray != null) {
            return new BillingProgramReportingDetails(zzdx.F(byteArray).G().G(), this.c);
        }
        throw new Exception("Response data is null");
    }

    public final void M1(BillingResult billingResult, Bundle bundle) {
        try {
            this.b.onCreateBillingProgramReportingDetailsResponse(billingResult, L1(bundle));
        } catch (Exception e) {
            zzc.n("CreateBillingProgramReportingDetailsDelegateToBackendCallback", "Got a JSON exception trying to decode billing program reporting details.");
            lh4 lh4Var = this.g;
            zzjs zzjsVar = zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA;
            BillingResult billingResult2 = m.h;
            mh4.b(zzjsVar, billingResult2, lh4Var, nh4.CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC.e(), this.d, zzdc.zza(e));
            this.b.onCreateBillingProgramReportingDetailsResponse(billingResult2, null);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzac
    public void k0(Bundle bundle) throws Exception {
        if (bundle == null) {
            lh4 lh4Var = this.g;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL;
            BillingResult billingResult = m.h;
            mh4.a(zzjsVar, billingResult, lh4Var, nh4.CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC.e(), this.d);
            this.b.onCreateBillingProgramReportingDetailsResponse(billingResult, null);
            return;
        }
        nh4 nh4Var = nh4.CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC;
        BillingResult billingResultA = n.a(bundle, "CreateBillingProgramReportingDetailsDelegateToBackendCallback", nh4Var.e(), this.g, this.d);
        BillingProgramReportingDetailsListener billingProgramReportingDetailsListener = this.b;
        if (billingProgramReportingDetailsListener == null) {
            mh4.a(zzjs.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, billingResultA, this.g, nh4Var.e(), this.d);
        } else if (billingResultA.getResponseCode() != 0) {
            billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResultA, null);
        } else {
            M1(billingResultA, bundle);
        }
    }
}
