package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.internal.play_billing.zzce;
import com.google.android.gms.internal.play_billing.zzjs;
import defpackage.ph4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h extends com.google.android.gms.internal.play_billing.zzaj {
    public final c b;
    public final Boolean c;
    public final int d;
    public final /* synthetic */ a e;

    public /* synthetic */ h(a aVar, c cVar, Boolean bool, int i, zzcm zzcmVar) {
        Objects.requireNonNull(aVar);
        this.e = aVar;
        this.b = cVar;
        this.c = bool;
        this.d = i;
    }

    public final void L1(c cVar, BillingResult billingResult, zzjs zzjsVar, boolean z, String str, int i) {
        this.e.g1(0);
        cVar.p(billingResult, zzjsVar, str, z, i);
        cVar.r(billingResult);
    }

    @Override // com.google.android.gms.internal.play_billing.zzak
    public final void a(Bundle bundle) {
        if (bundle == null) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Response bundle is null.");
            L1(this.b, m.h, zzjs.NULL_BUNDLE_RETURNED_BY_PHONESKY, this.c.booleanValue(), null, this.d);
            return;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Response bundle doesn't contain a response code");
            L1(this.b, m.h, zzjs.RESPONSE_CODE_NOT_SET_IN_BUNDLE, this.c.booleanValue(), null, this.d);
            return;
        }
        if (bundle.getInt("RESPONSE_CODE") != 0) {
            L1(this.b, m.a(bundle.getInt("RESPONSE_CODE"), bundle.getString("DEBUG_MESSAGE", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED)), zzjs.NON_OK_CODE_RETURNED_BY_PHONESKY, this.c.booleanValue(), "Response code from Phonesky: " + bundle.getInt("RESPONSE_CODE"), this.d);
            return;
        }
        if (!bundle.containsKey("BILLING_API_VERSION_KEY")) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Billing API version not found in response bundle.");
            L1(this.b, m.h, zzjs.BILLING_API_VERSION_NOT_SET_IN_BUNDLE, this.c.booleanValue(), null, this.d);
            return;
        }
        int i = bundle.getInt("BILLING_API_VERSION_KEY");
        a aVar = this.e;
        a.w0(aVar, i);
        aVar.l = i >= 5;
        aVar.k = i >= 3;
        Bundle bundle2 = bundle.getBundle("EXPERIMENT_VALUES_KEY");
        if (bundle2 != null) {
            try {
                ph4.g(bundle2.getBoolean("DELEGATION_API_ENABLED_KEY"));
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error reading EnableDelegationApi experiment flag: ".concat(bundle2.toString()), th);
            }
            try {
                ph4.f(bundle2.getLong("AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY"));
            } catch (Throwable th2) {
                com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: ".concat(bundle2.toString()), th2);
            }
            try {
                ph4.d(bundle2.getLong("AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY"));
            } catch (Throwable th3) {
                com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: ".concat(bundle2.toString()), th3);
            }
            try {
                ph4.e(bundle2.getInt("AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY"));
            } catch (Throwable th4) {
                com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: ".concat(bundle2.toString()), th4);
            }
            try {
                ph4.h(bundle2.getBoolean("ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK"));
            } catch (Throwable th5) {
                com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error reading EnableDeduplicateServiceDisconnectedCallback experiment flag: ".concat(bundle2.toString()), th5);
            }
        }
        Bundle bundle3 = bundle.getBundle("ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY");
        if (bundle3 != null) {
            zzce zzceVar = new zzce();
            for (zzev zzevVar : zzev.values()) {
                if (bundle3.getBoolean(zzevVar.name(), false)) {
                    zzceVar.b(zzevVar);
                }
            }
            a aVar2 = this.e;
            aVar2.J = zzceVar.c();
            if (aVar2.f != null) {
                aVar2.f.j(aVar2.J);
            }
        }
        a aVar3 = this.e;
        if (aVar3.m < 3) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "In-app billing API version 3 is not supported on this device.");
            L1(this.b, m.b, zzjs.ONE_TIME_PRODUCT_NOT_SUPPORTED, this.c.booleanValue(), null, this.d);
            return;
        }
        c cVar = this.b;
        Boolean bool = this.c;
        int i2 = this.d;
        boolean zBooleanValue = bool.booleanValue();
        a.y0(aVar3, 0);
        synchronized (aVar3.a) {
            try {
                if (aVar3.b == 3) {
                    return;
                }
                cVar.q(zBooleanValue, i2);
                cVar.r(m.i);
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }
}
