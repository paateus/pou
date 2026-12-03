package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.android.billingclient.api.BillingClient;
import com.google.android.gms.internal.play_billing.zzdk;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjz;
import defpackage.ih4;
import defpackage.k00;
import defpackage.kh4;
import defpackage.lh4;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l extends a {
    public final Context O;
    public volatile int P;
    public volatile com.google.android.gms.internal.play_billing.zzba Q;
    public volatile k R;
    public volatile ScheduledExecutorService S;

    public l(String str, PendingPurchasesParams pendingPurchasesParams, Context context, zzdu zzduVar, lh4 lh4Var, ExecutorService executorService, BillingClient.Builder builder) {
        super((String) null, pendingPurchasesParams, context, (zzdu) null, (lh4) null, (ExecutorService) null, builder);
        this.P = 0;
        this.O = context;
    }

    public static /* synthetic */ Object W1(l lVar, int i, com.google.android.gms.internal.play_billing.zzp zzpVar) {
        try {
            if (lVar.Q == null) {
                throw null;
            }
            lVar.Q.n0(lVar.O.getPackageName(), i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW", new kh4(zzpVar));
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e) {
            lVar.g2(zzjs.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, m.F);
            com.google.android.gms.internal.play_billing.zzc.o("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            zzpVar.b(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    public static final boolean d2(int i) {
        return i > 0;
    }

    public final synchronized boolean U1() {
        if (this.P == 2 && this.Q != null) {
            if (this.R != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int Z1(zzdk zzdkVar) {
        try {
            return ((Integer) zzdkVar.get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            this.g2(zzjs.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, m.F);
            com.google.android.gms.internal.play_billing.zzc.o("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
            return 0;
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            this.g2(zzjs.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, m.F);
            com.google.android.gms.internal.play_billing.zzc.o("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
            return 0;
        }
    }

    public final synchronized ScheduledExecutorService a2() {
        try {
            if (this.S == null) {
                this.S = Executors.newSingleThreadScheduledExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.S;
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        Objects.requireNonNull(acknowledgePurchaseResponseListener);
        i2(3, new k00() { // from class: com.android.billingclient.api.zzcs
            @Override // defpackage.k00
            public final void accept(Object obj) {
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse((BillingResult) obj);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzct
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.a*/.acknowledgePurchase(acknowledgePurchaseParams, acknowledgePurchaseResponseListener);
            }
        });
    }

    public final synchronized void b2() {
        h2(27);
        try {
            try {
                zzcz zzczVar = null;
                if (this.R != null && this.Q != null) {
                    com.google.android.gms.internal.play_billing.zzc.m("BillingClientTesting", "Unbinding from Billing Override Service.");
                    this.O.unbindService(this.R);
                    this.R = new k(this, zzczVar);
                }
                this.Q = null;
                if (this.S != null) {
                    this.S.shutdownNow();
                    this.S = null;
                }
            } catch (RuntimeException e) {
                com.google.android.gms.internal.play_billing.zzc.o("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e);
            }
            this.P = 3;
        } catch (Throwable th) {
            this.P = 3;
            throw th;
        }
    }

    public final synchronized void c2() {
        if (U1()) {
            com.google.android.gms.internal.play_billing.zzc.m("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
            h2(26);
            return;
        }
        if (this.P == 1) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            return;
        }
        if (this.P == 3) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
            g2(zzjs.BILLING_CLIENT_CLOSED, 26, m.a(-1, "Billing Override Service connection is disconnected."));
            return;
        }
        this.P = 1;
        com.google.android.gms.internal.play_billing.zzc.m("BillingClientTesting", "Starting Billing Override Service setup.");
        this.R = new k(this, null);
        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
        Context context = this.O;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        zzjs zzjsVar = zzjs.REASON_UNSPECIFIED;
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            zzjsVar = zzjs.INTENT_SERVICE_NOT_FOUND;
        } else {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            if (serviceInfo != null) {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                    zzjsVar = zzjs.BILLING_SERVICE_BLOCKED;
                    com.google.android.gms.internal.play_billing.zzc.n("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                } else {
                    ComponentName componentName = new ComponentName(str, str2);
                    Intent intent2 = new Intent(intent);
                    intent2.setComponent(componentName);
                    if (context.bindService(intent2, this.R, 1)) {
                        com.google.android.gms.internal.play_billing.zzc.m("BillingClientTesting", "Billing Override Service was bonded successfully.");
                        return;
                    } else {
                        zzjsVar = zzjs.BILLING_SERVICE_BLOCKED;
                        com.google.android.gms.internal.play_billing.zzc.n("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                    }
                }
            }
        }
        this.P = 0;
        com.google.android.gms.internal.play_billing.zzc.m("BillingClientTesting", "Billing Override Service unavailable on device.");
        g2(zzjsVar, 26, m.a(2, "Billing Override Service unavailable on device."));
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        i2(4, new k00() { // from class: com.android.billingclient.api.zzcp
            @Override // defpackage.k00
            public final void accept(Object obj) {
                consumeResponseListener.onConsumeResponse((BillingResult) obj, consumeParams.getPurchaseToken());
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzcq
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.a*/.consumeAsync(consumeParams, consumeResponseListener);
            }
        });
    }

    public final BillingResult e2(int i, int i2) {
        BillingResult billingResultA = m.a(i2, "Billing override value was set by a license tester.");
        g2(zzjs.LICENSE_TESTER_BILLING_OVERRIDE, i, billingResultA);
        return billingResultA;
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void endConnection() {
        b2();
        super.endConnection();
    }

    public final zzdk f2(final int i) {
        if (U1()) {
            return com.google.android.gms.internal.play_billing.zzu.a(new com.google.android.gms.internal.play_billing.zzr() { // from class: com.android.billingclient.api.zzcr
                @Override // com.google.android.gms.internal.play_billing.zzr
                public final Object zza(com.google.android.gms.internal.play_billing.zzp zzpVar) {
                    return l.W1(this.zza, i, zzpVar);
                }
            });
        }
        com.google.android.gms.internal.play_billing.zzc.n("BillingClientTesting", "Billing Override Service is not ready.");
        g2(zzjs.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY, 28, m.a(-1, "Billing Override Service connection is disconnected."));
        return com.google.android.gms.internal.play_billing.zzdf.a(0);
    }

    public final void g2(zzjs zzjsVar, int i, BillingResult billingResult) {
        int i2 = zzdc.zza;
        zzjl zzjlVarZzb = zzdc.zzb(zzjsVar, i, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(zzjlVarZzb, "ApiFailure should not be null");
        x1().l(zzjlVarZzb);
    }

    public final void h2(int i) {
        int i2 = zzdc.zza;
        zzjp zzjpVarZzc = zzdc.zzc(i, zzjz.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(zzjpVarZzc, "ApiSuccess should not be null");
        x1().b(zzjpVarZzc);
    }

    public final void i2(int i, k00 k00Var, Runnable runnable) {
        com.google.android.gms.internal.play_billing.zzdf.c(com.google.android.gms.internal.play_billing.zzdf.b(f2(i), 28500L, TimeUnit.MILLISECONDS, a2()), new ih4(this, i, k00Var, runnable), q());
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final BillingResult launchBillingFlow(final Activity activity, final BillingFlowParams billingFlowParams) {
        k00 k00Var = new k00() { // from class: com.android.billingclient.api.zzcu
            @Override // defpackage.k00
            public final void accept(Object obj) {
                super/*com.android.billingclient.api.a*/.A1((BillingResult) obj);
            }
        };
        Callable callable = new Callable() { // from class: com.android.billingclient.api.zzcv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*com.android.billingclient.api.a*/.launchBillingFlow(activity, billingFlowParams);
            }
        };
        int iZ1 = Z1(f2(2));
        if (d2(iZ1)) {
            BillingResult billingResultE2 = e2(2, iZ1);
            k00Var.accept(billingResultE2);
            return billingResultE2;
        }
        try {
            return (BillingResult) callable.call();
        } catch (Exception e) {
            zzjs zzjsVar = zzjs.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            BillingResult billingResult = m.h;
            g2(zzjsVar, 2, billingResult);
            com.google.android.gms.internal.play_billing.zzc.o("BillingClientTesting", "An internal error occurred.", e);
            return billingResult;
        }
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        i2(7, new k00() { // from class: com.android.billingclient.api.zzcn
            @Override // defpackage.k00
            public final void accept(Object obj) {
                QueryProductDetailsResult queryProductDetailsResult = new QueryProductDetailsResult(new ArrayList(), new ArrayList());
                productDetailsResponseListener.onProductDetailsResponse((BillingResult) obj, queryProductDetailsResult);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzco
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.a*/.queryProductDetailsAsync(queryProductDetailsParams, productDetailsResponseListener);
            }
        });
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void startConnection(BillingClientStateListener billingClientStateListener) {
        c2();
        super.startConnection(billingClientStateListener);
    }

    public l(String str, Context context, lh4 lh4Var, ExecutorService executorService, BillingClient.Builder builder) {
        super(null, context, null, null, builder);
        this.P = 0;
        this.O = context;
    }

    public l(String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, lh4 lh4Var, ExecutorService executorService, BillingClient.Builder builder) {
        super((String) null, pendingPurchasesParams, context, purchasesUpdatedListener, (lh4) null, (ExecutorService) null, builder);
        this.P = 0;
        this.O = context;
    }

    public l(String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, lh4 lh4Var, ExecutorService executorService, BillingClient.Builder builder) {
        super(null, pendingPurchasesParams, context, purchasesUpdatedListener, userChoiceBillingListener, developerProvidedBillingListener, null, null, builder);
        this.P = 0;
        this.O = context;
    }
}
