package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.BillingConfig;
import com.android.billingclient.api.BillingConfigResponseListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.m;
import com.android.billingclient.api.n;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzab;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzed;
import com.google.android.gms.internal.play_billing.zzjs;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class th4 extends zzab {
    public final BillingConfigResponseListener b;
    public final lh4 c;
    public final int d;

    public th4(BillingConfigResponseListener billingConfigResponseListener, lh4 lh4Var, int i) {
        billingConfigResponseListener.getClass();
        this.b = billingConfigResponseListener;
        this.c = lh4Var;
        this.d = i;
    }

    private final void L1(BillingResult billingResult) {
        BillingConfigResponseListener billingConfigResponseListener = this.b;
        if (billingConfigResponseListener != null) {
            billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
        } else {
            mh4.a(zzjs.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, billingResult, this.c, nh4.GET_BILLING_CONFIG.e(), this.d);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzac
    public final void k0(Bundle bundle) throws Exception {
        if (bundle == null) {
            lh4 lh4Var = this.c;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL;
            BillingResult billingResult = m.h;
            mh4.a(zzjsVar, billingResult, lh4Var, nh4.GET_BILLING_CONFIG.e(), this.d);
            L1(billingResult);
            return;
        }
        BillingResult billingResultA = n.a(bundle, "GetBillingConfigDelegateToBackendCallback", nh4.GET_BILLING_CONFIG.e(), this.c, this.d);
        if (billingResultA.getResponseCode() != 0) {
            L1(billingResultA);
            return;
        }
        try {
            byte[] byteArray = bundle.getByteArray("RESPONSE_DATA");
            if (byteArray == null) {
                throw new IllegalArgumentException("Response data is null");
            }
            this.b.onBillingConfigResponse(billingResultA, BillingConfig.a(zzed.F(byteArray).G()));
        } catch (Exception e) {
            zzc.o("GetBillingConfigDelegateToBackendCallback", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e);
            lh4 lh4Var2 = this.c;
            zzjs zzjsVar2 = zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA;
            BillingResult billingResult2 = m.h;
            mh4.b(zzjsVar2, billingResult2, lh4Var2, nh4.GET_BILLING_CONFIG.e(), this.d, zzdc.zza(e));
            L1(billingResult2);
        }
    }
}
