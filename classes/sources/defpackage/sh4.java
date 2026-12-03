package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.BillingChoiceInfo;
import com.android.billingclient.api.BillingChoiceInfoResponseListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.m;
import com.android.billingclient.api.n;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzab;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzea;
import com.google.android.gms.internal.play_billing.zzjs;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sh4 extends zzab {
    public final BillingChoiceInfoResponseListener b;
    public final lh4 c;
    public final int d;

    public sh4(BillingChoiceInfoResponseListener billingChoiceInfoResponseListener, lh4 lh4Var, int i) {
        this.b = billingChoiceInfoResponseListener;
        this.c = lh4Var;
        this.d = i;
    }

    public final void L1(BillingResult billingResult) {
        this.b.onBillingChoiceInfoResponse(billingResult, null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzac
    public final void k0(Bundle bundle) throws Exception {
        if (bundle == null) {
            lh4 lh4Var = this.c;
            zzjs zzjsVar = zzjs.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL;
            BillingResult billingResult = m.h;
            mh4.a(zzjsVar, billingResult, lh4Var, nh4.GET_BILLING_CHOICE_INFO_ASYNC.e(), this.d);
            L1(billingResult);
            return;
        }
        BillingResult billingResultA = n.a(bundle, "GetBillingChoiceInfoDelegateToBackendCallback", nh4.GET_BILLING_CHOICE_INFO_ASYNC.e(), this.c, this.d);
        if (billingResultA.getResponseCode() != 0) {
            L1(billingResultA);
            return;
        }
        try {
            byte[] byteArray = bundle.getByteArray("RESPONSE_DATA");
            if (byteArray == null) {
                throw new IllegalArgumentException("Response data is null");
            }
            zzea zzeaVarF = zzea.F(byteArray);
            this.b.onBillingChoiceInfoResponse(billingResultA, new BillingChoiceInfo(zzeaVarF.G(), zzeaVarF.H()));
        } catch (Exception e) {
            zzc.o("GetBillingChoiceInfoDelegateToBackendCallback", "Got an exception trying to decode BillingChoiceInfo. \n Exception: ", e);
            lh4 lh4Var2 = this.c;
            zzjs zzjsVar2 = zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA;
            BillingResult billingResult2 = m.h;
            mh4.b(zzjsVar2, billingResult2, lh4Var2, nh4.GET_BILLING_CHOICE_INFO_ASYNC.e(), this.d, zzdc.zza(e));
            L1(billingResult2);
        }
    }
}
