package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import com.android.billingclient.api.BillingProgramAvailabilityDetails;
import com.google.android.gms.internal.play_billing.zzej;
import com.google.android.gms.internal.play_billing.zzjs;
import defpackage.lh4;
import defpackage.mh4;
import defpackage.nh4;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends com.google.android.gms.internal.play_billing.zzab {
    public final BillingProgramAvailabilityListener b;
    public final int c;
    public final int d;
    public final Handler e;
    public final ExecutorService f;
    public final lh4 g;

    public b(BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i, lh4 lh4Var, int i2, Handler handler, ExecutorService executorService) {
        billingProgramAvailabilityListener.getClass();
        this.b = billingProgramAvailabilityListener;
        this.c = i;
        this.g = lh4Var;
        this.d = i2;
        this.e = handler;
        this.f = executorService;
    }

    public final void L1(int i, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        mh4.b(zzjsVar, billingResult, this.g, nh4.IS_BILLING_PROGRAM_AVAILABLE_ASYNC.e(), this.d, exc == null ? null : zzdc.zza(exc));
        this.b.onBillingProgramAvailabilityResponse(billingResult, new BillingProgramAvailabilityDetails(i));
    }

    public final BillingProgramAvailabilityDetails.BillingChoiceAvailabilityDetails M1(zzej zzejVar) {
        com.google.android.gms.internal.play_billing.zzdu zzduVarE = zzejVar.E();
        int iH = zzduVarE.H() - 2;
        int i = 1;
        if (iH != 1) {
            i = 2;
            if (iH != 2) {
                i = 0;
            }
        }
        return new BillingProgramAvailabilityDetails.BillingChoiceAvailabilityDetails(i, zzduVarE.G());
    }

    public final void N1(int i, BillingResult billingResult, Bundle bundle) {
        Exception e;
        BillingProgramAvailabilityDetails billingProgramAvailabilityDetails;
        if (i != 5) {
            try {
                billingProgramAvailabilityDetails = new BillingProgramAvailabilityDetails(i);
                this.b.onBillingProgramAvailabilityResponse(billingResult, billingProgramAvailabilityDetails);
            } catch (Exception e2) {
                e = e2;
                com.google.android.gms.internal.play_billing.zzc.n("IsBillingProgramAvailableDelegateToBackendCallback", "Got a JSON exception trying to decode billing program availability details.");
                L1(i, m.h, zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA, e);
            }
        }
        try {
            byte[] byteArray = bundle.getByteArray("RESPONSE_DATA");
            if (byteArray == null) {
                L1(5, m.h, zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA, null);
                return;
            }
            zzej zzejVarG = zzej.G(byteArray);
            if (!zzejVarG.H()) {
                L1(5, m.h, zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA, null);
            } else {
                billingProgramAvailabilityDetails = new BillingProgramAvailabilityDetails(5, M1(zzejVarG));
                this.b.onBillingProgramAvailabilityResponse(billingResult, billingProgramAvailabilityDetails);
            }
        } catch (Exception e3) {
            e = e3;
            i = 5;
            com.google.android.gms.internal.play_billing.zzc.n("IsBillingProgramAvailableDelegateToBackendCallback", "Got a JSON exception trying to decode billing program availability details.");
            L1(i, m.h, zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA, e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzac
    public void k0(Bundle bundle) throws Exception {
        if (bundle == null) {
            lh4 lh4Var = this.g;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL;
            BillingResult billingResult = m.h;
            mh4.a(zzjsVar, billingResult, lh4Var, nh4.IS_BILLING_PROGRAM_AVAILABLE_ASYNC.e(), this.d);
            this.b.onBillingProgramAvailabilityResponse(billingResult, new BillingProgramAvailabilityDetails(this.c));
            return;
        }
        nh4 nh4Var = nh4.IS_BILLING_PROGRAM_AVAILABLE_ASYNC;
        BillingResult billingResultA = n.a(bundle, "IsBillingProgramAvailableDelegateToBackendCallback", nh4Var.e(), this.g, this.d);
        if (this.b != null) {
            N1(this.c, billingResultA, bundle);
        } else {
            mh4.a(zzjs.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, billingResultA, this.g, nh4Var.e(), this.d);
        }
    }
}
