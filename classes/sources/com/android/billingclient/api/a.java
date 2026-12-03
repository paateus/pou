package com.android.billingclient.api;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.internal.play_billing.zzca;
import com.google.android.gms.internal.play_billing.zzcf;
import com.google.android.gms.internal.play_billing.zzcg;
import com.google.android.gms.internal.play_billing.zzdk;
import com.google.android.gms.internal.play_billing.zzes;
import com.google.android.gms.internal.play_billing.zzij;
import com.google.android.gms.internal.play_billing.zzim;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjf;
import com.google.android.gms.internal.play_billing.zzjj;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjq;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzju;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzke;
import com.google.android.gms.internal.play_billing.zzkg;
import com.google.android.gms.internal.play_billing.zzkk;
import com.google.android.gms.internal.play_billing.zzkn;
import com.google.android.gms.internal.play_billing.zzll;
import com.google.android.gms.internal.play_billing.zzln;
import defpackage.ah4;
import defpackage.bh4;
import defpackage.dh4;
import defpackage.di4;
import defpackage.eh4;
import defpackage.fh4;
import defpackage.fo;
import defpackage.gh4;
import defpackage.hh4;
import defpackage.lh4;
import defpackage.nh4;
import defpackage.oh4;
import defpackage.ph4;
import defpackage.qh4;
import defpackage.sh4;
import defpackage.th4;
import defpackage.y20;
import defpackage.zg4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class a extends BillingClient {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public PendingPurchasesParams G;
    public boolean H;
    public boolean I;
    public zzcf J;
    public volatile BillingClientStateListener K;
    public ExecutorService L;
    public final Long M;
    public final com.google.android.gms.internal.play_billing.zzbq N;
    public final Object a;
    public volatile int b;
    public final String c;
    public final String d;
    public final Handler e;
    public volatile di4 f;
    public Context g;
    public lh4 h;
    public volatile com.google.android.gms.internal.play_billing.zzar i;
    public volatile c j;
    public boolean k;
    public boolean l;
    public int m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public a(String str, PendingPurchasesParams pendingPurchasesParams, Context context, zzdu zzduVar, lh4 lh4Var, ExecutorService executorService, BillingClient.Builder builder) {
        this.a = new Object();
        this.b = 0;
        this.e = new Handler(Looper.getMainLooper());
        this.m = 0;
        this.J = zzcf.q();
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.M = lValueOf;
        this.N = com.google.android.gms.internal.play_billing.zzbf.a();
        this.c = "9.1.0";
        String strR = R();
        this.d = strR;
        this.g = context.getApplicationContext();
        zzke zzkeVarO = zzkg.O();
        zzkeVarO.G("9.1.0");
        if (strR != null) {
            zzkeVarO.H(strR);
        }
        zzkeVarO.z(this.g.getPackageName());
        zzkeVarO.v(lValueOf.longValue());
        zzkeVarO.F(builder.l);
        zzkeVarO.s(Build.VERSION.SDK_INT);
        zzkeVarO.y(926300087L);
        E0(zzkeVarO, context);
        try {
            zzkeVarO.t(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qh4(this.g, (zzkg) zzkeVarO.j());
        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new di4(this.g, null, null, null, null, this.h);
        this.G = pendingPurchasesParams;
        this.g.getPackageName();
        this.H = builder.l;
    }

    public static /* bridge */ /* synthetic */ boolean C0(a aVar) {
        boolean z;
        synchronized (aVar.a) {
            z = true;
            if (aVar.b != 1) {
                z = false;
            }
        }
        return z;
    }

    public static final void E0(zzke zzkeVar, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                zzkeVar.E((int) (memoryInfo.totalMem / 1048576));
                zzkeVar.A(Build.BRAND);
                zzkeVar.D(Build.MODEL);
                zzkeVar.C(Build.MANUFACTURER);
                zzkeVar.B(Build.FINGERPRINT);
            }
        } catch (RuntimeException e) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Runtime error while populating device info.", e);
        }
    }

    public static /* synthetic */ Object G1(a aVar, int i, com.google.android.gms.internal.play_billing.zzp zzpVar) {
        aVar.i1(new bh4(aVar, zzpVar), i);
        return "reconnectIfNeeded";
    }

    public static /* synthetic */ Object H1(a aVar, BillingChoiceInfoResponseListener billingChoiceInfoResponseListener, GetBillingChoiceInfoParams getBillingChoiceInfoParams) {
        aVar.N(billingChoiceInfoResponseListener, getBillingChoiceInfoParams);
        return null;
    }

    public static /* synthetic */ Object I1(a aVar, ConsumeResponseListener consumeResponseListener, ConsumeParams consumeParams) throws Throwable {
        if (aVar.l1(ph4.b())) {
            aVar.b0(consumeParams, consumeResponseListener);
            return null;
        }
        zzjs zzjsVar = zzjs.SERVICE_CONNECTION_NOT_READY;
        BillingResult billingResult = m.j;
        aVar.I0(zzjsVar, 4, billingResult);
        consumeResponseListener.onConsumeResponse(billingResult, consumeParams.getPurchaseToken());
        return null;
    }

    public static /* synthetic */ Object J1(a aVar, ProductDetailsResponseListener productDetailsResponseListener, QueryProductDetailsParams queryProductDetailsParams) {
        if (!aVar.l1(ph4.b())) {
            zzjs zzjsVar = zzjs.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = m.j;
            aVar.I0(zzjsVar, 7, billingResult);
            productDetailsResponseListener.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(zzca.q(), zzca.q()));
            return null;
        }
        if (aVar.u) {
            hh4 hh4VarU1 = aVar.u1(queryProductDetailsParams);
            productDetailsResponseListener.onProductDetailsResponse(m.a(hh4VarU1.a(), hh4VarU1.b()), new QueryProductDetailsResult(hh4VarU1.c(), hh4VarU1.d()));
            return null;
        }
        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Querying product details is not supported.");
        zzjs zzjsVar2 = zzjs.PRODUCT_DETAILS_NOT_SUPPORTED;
        BillingResult billingResult2 = m.s;
        aVar.I0(zzjsVar2, 7, billingResult2);
        productDetailsResponseListener.onProductDetailsResponse(billingResult2, new QueryProductDetailsResult(zzca.q(), zzca.q()));
        return null;
    }

    public static /* synthetic */ Object K1(a aVar, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, AcknowledgePurchaseParams acknowledgePurchaseParams) {
        aVar.M(acknowledgePurchaseResponseListener, acknowledgePurchaseParams);
        return null;
    }

    public static /* synthetic */ Object L1(a aVar, Bundle bundle, Activity activity, ResultReceiver resultReceiver) {
        aVar.P(bundle, activity, resultReceiver);
        return null;
    }

    public static String R() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ Object c(a aVar, BillingConfigResponseListener billingConfigResponseListener) {
        aVar.O(billingConfigResponseListener);
        return null;
    }

    public static /* synthetic */ void d0(a aVar, ProductDetailsResponseListener productDetailsResponseListener) {
        zzjs zzjsVar = zzjs.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = m.k;
        aVar.I0(zzjsVar, 7, billingResult);
        productDetailsResponseListener.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(zzca.q(), zzca.q()));
    }

    public static /* synthetic */ void f0(a aVar, BillingResult billingResult) {
        PurchasesUpdatedListener purchasesUpdatedListenerE = aVar.f.e();
        di4 di4Var = aVar.f;
        if (purchasesUpdatedListenerE != null) {
            di4Var.e().onPurchasesUpdated(billingResult, null);
        } else {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    public static /* synthetic */ Void g(a aVar, AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, Activity activity, ResultReceiver resultReceiver) {
        aVar.X(alternativeBillingOnlyInformationDialogListener, activity, resultReceiver);
        return null;
    }

    public static /* synthetic */ Void h(a aVar, ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        aVar.W(externalOfferAvailabilityListener);
        return null;
    }

    public static /* synthetic */ Void i(a aVar, BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i) {
        aVar.V(billingProgramAvailabilityListener, i);
        return null;
    }

    public static /* synthetic */ Void j(a aVar, LaunchExternalLinkResponseListener launchExternalLinkResponseListener, LaunchExternalLinkParams launchExternalLinkParams, Activity activity) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        zzcm zzcmVar = null;
        try {
            if (!aVar.l1(ph4.b())) {
                aVar.Y0(launchExternalLinkResponseListener, m.j, zzjs.SERVICE_CONNECTION_NOT_READY, null);
            } else if (aVar.D) {
                synchronized (aVar.a) {
                    zzarVar = aVar.i;
                }
                if (zzarVar == null) {
                    aVar.Y0(launchExternalLinkResponseListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
                } else {
                    String packageName = aVar.g.getPackageName();
                    String str = aVar.d;
                    long jLongValue = aVar.M.longValue();
                    int i = com.google.android.gms.internal.play_billing.zzc.a;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.c(bundle, "9.1.0", str, jLongValue);
                    zzij zzijVarE = zzim.E();
                    zzjd zzjdVarE = zzjf.E();
                    zzjdVarE.s(launchExternalLinkParams.getLinkUri().toString());
                    zzijVarE.s("externalOfferUri", (zzjf) zzjdVarE.j());
                    zzjd zzjdVarE2 = zzjf.E();
                    zzjdVarE2.s(String.valueOf(launchExternalLinkParams.getLaunchMode()));
                    zzijVarE.s("externalOfferLaunchMode", (zzjf) zzjdVarE2.j());
                    zzjd zzjdVarE3 = zzjf.E();
                    zzjdVarE3.s(String.valueOf(launchExternalLinkParams.getLinkType()));
                    zzijVarE.s("externalOfferLinkType", (zzjf) zzjdVarE3.j());
                    zzjd zzjdVarE4 = zzjf.E();
                    zzjdVarE4.s(String.valueOf(launchExternalLinkParams.getBillingProgram()));
                    zzijVarE.s("externalOfferBillingProgram", (zzjf) zzjdVarE4.j());
                    if (!TextUtils.isEmpty(launchExternalLinkParams.getExternalTransactionToken())) {
                        zzjd zzjdVarE5 = zzjf.E();
                        zzjdVarE5.s(launchExternalLinkParams.getExternalTransactionToken());
                        zzijVarE.s("externalTransactionToken", (zzjf) zzjdVarE5.j());
                    }
                    bundle.putByteArray("REQUEST_PARAMS", ((zzim) zzijVarE.j()).a());
                    zzarVar.u0(27, packageName, bundle, new g(aVar, new WeakReference(activity), launchExternalLinkResponseListener, zzcmVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support launch external link.");
                aVar.Y0(launchExternalLinkResponseListener, m.H, zzjs.LAUNCH_EXTERNAL_LINK_NOT_SUPPORTED, null);
            }
        } catch (RuntimeException e) {
            aVar.Y0(launchExternalLinkResponseListener, m.h, zzjs.SERVICE_CALL_EXCEPTION, e);
        }
        return null;
    }

    public static /* synthetic */ Void k(a aVar, BillingProgramInformationDialogListener billingProgramInformationDialogListener, BillingProgramInformationDialogParams billingProgramInformationDialogParams, Activity activity) {
        aVar.Y(billingProgramInformationDialogListener, billingProgramInformationDialogParams, activity);
        return null;
    }

    public static /* synthetic */ Void l(a aVar, ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) {
        aVar.U(externalOfferReportingDetailsListener);
        return null;
    }

    public static /* synthetic */ Void m(a aVar, ExternalOfferInformationDialogListener externalOfferInformationDialogListener, Activity activity, ResultReceiver resultReceiver) {
        aVar.Z(externalOfferInformationDialogListener, activity, resultReceiver);
        return null;
    }

    public static /* synthetic */ Void n(a aVar, AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        aVar.S(alternativeBillingOnlyReportingDetailsListener);
        return null;
    }

    public static final String n1(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED";
    }

    public static /* synthetic */ Void o(a aVar, BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, BillingProgramReportingDetailsParams billingProgramReportingDetailsParams) {
        aVar.T(billingProgramReportingDetailsListener, billingProgramReportingDetailsParams);
        return null;
    }

    public static /* synthetic */ Void p(a aVar, AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        zzcm zzcmVar = null;
        try {
            if (!aVar.l1(ph4.b())) {
                aVar.O0(alternativeBillingOnlyAvailabilityListener, m.j, zzjs.SERVICE_CONNECTION_NOT_READY, null);
            } else if (aVar.y) {
                synchronized (aVar.a) {
                    zzarVar = aVar.i;
                }
                if (zzarVar == null) {
                    aVar.O0(alternativeBillingOnlyAvailabilityListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
                } else {
                    zzarVar.R(21, aVar.g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.h(aVar.c, aVar.d, aVar.M.longValue()), new fh4(alternativeBillingOnlyAvailabilityListener, aVar.h, aVar.m, zzcmVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support alternative billing only.");
                aVar.O0(alternativeBillingOnlyAvailabilityListener, m.D, zzjs.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, null);
            }
        } catch (Exception e) {
            aVar.O0(alternativeBillingOnlyAvailabilityListener, e instanceof DeadObjectException ? m.j : m.h, zzjs.IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL_EXCEPTION, e);
        }
        return null;
    }

    public static Future r(Callable callable, long j, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzbb
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ ResultReceiver s1(a aVar, LaunchExternalLinkResponseListener launchExternalLinkResponseListener) {
        return new zzbw(aVar, aVar.e, launchExternalLinkResponseListener);
    }

    public static /* synthetic */ void t(a aVar, ConsumeResponseListener consumeResponseListener, ConsumeParams consumeParams) {
        zzjs zzjsVar = zzjs.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = m.k;
        aVar.I0(zzjsVar, 4, billingResult);
        consumeResponseListener.onConsumeResponse(billingResult, consumeParams.getPurchaseToken());
    }

    public static /* synthetic */ void u(a aVar, PurchasesResponseListener purchasesResponseListener) {
        zzjs zzjsVar = zzjs.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = m.k;
        aVar.I0(zzjsVar, 9, billingResult);
        purchasesResponseListener.onQueryPurchasesResponse(billingResult, zzca.q());
    }

    public static /* synthetic */ void v(a aVar, BillingConfigResponseListener billingConfigResponseListener) {
        zzjs zzjsVar = zzjs.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = m.k;
        aVar.I0(zzjsVar, 13, billingResult);
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    public static /* bridge */ /* synthetic */ void w0(a aVar, int i) {
        aVar.m = i;
        aVar.F = i >= 29;
        aVar.E = i >= 28;
        aVar.D = i >= 27;
        aVar.C = i >= 26;
        aVar.B = i >= 24;
        aVar.A = i >= 23;
        aVar.z = i >= 22;
        aVar.y = i >= 21;
        aVar.x = i >= 20;
        aVar.w = i >= 19;
        aVar.v = i >= 18;
        aVar.u = i >= 17;
        aVar.t = i >= 16;
        aVar.s = i >= 15;
        aVar.r = i >= 14;
        aVar.q = i >= 12;
        aVar.p = i >= 9;
        aVar.o = i >= 8;
        aVar.n = i >= 6;
    }

    public static /* bridge */ /* synthetic */ void y0(a aVar, int i) {
        if (i != 0) {
            aVar.g1(0);
            return;
        }
        synchronized (aVar.a) {
            try {
                if (aVar.b == 3) {
                    return;
                }
                aVar.g1(2);
                di4 di4Var = aVar.f != null ? aVar.f : null;
                if (di4Var != null) {
                    di4Var.i(aVar.y);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void z(a aVar, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        zzjs zzjsVar = zzjs.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = m.k;
        aVar.I0(zzjsVar, 3, billingResult);
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    public static /* bridge */ /* synthetic */ BillingResult z1(Exception exc) {
        return exc instanceof DeadObjectException ? m.j : m.h;
    }

    public final void A0(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.e.post(runnable);
        }
    }

    public final BillingResult A1(final BillingResult billingResult) {
        if (Thread.interrupted()) {
            return billingResult;
        }
        this.e.post(new Runnable() { // from class: com.android.billingclient.api.zzak
            @Override // java.lang.Runnable
            public final void run() {
                a.f0(this.zza, billingResult);
            }
        });
        return billingResult;
    }

    public final /* synthetic */ Bundle F(int i, String str, String str2, BillingFlowParams billingFlowParams, Bundle bundle) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            synchronized (this.a) {
                zzarVar = this.i;
            }
            return zzarVar == null ? com.google.android.gms.internal.play_billing.zzc.d(m.j, zzjs.SERVICE_RESET_TO_NULL) : zzarVar.V0(i, this.g.getPackageName(), str, str2, null, bundle);
        } catch (DeadObjectException e) {
            return com.google.android.gms.internal.play_billing.zzc.e(m.j, zzjs.LAUNCH_BILLING_FLOW_EXCEPTION, zzdc.zza(e));
        } catch (Exception e2) {
            return com.google.android.gms.internal.play_billing.zzc.e(m.h, zzjs.LAUNCH_BILLING_FLOW_EXCEPTION, zzdc.zza(e2));
        }
    }

    public final zzek F0(int i, BillingResult billingResult, zzjs zzjsVar, String str, Exception exc) {
        K0(zzjsVar, 9, billingResult, zzdc.zza(exc));
        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", str, exc);
        return new zzek(billingResult, null);
    }

    public final /* synthetic */ Bundle G(String str, String str2) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            synchronized (this.a) {
                zzarVar = this.i;
            }
            return zzarVar == null ? com.google.android.gms.internal.play_billing.zzc.d(m.j, zzjs.SERVICE_RESET_TO_NULL) : zzarVar.m0(3, this.g.getPackageName(), str, str2, null);
        } catch (DeadObjectException e) {
            return com.google.android.gms.internal.play_billing.zzc.e(m.j, zzjs.LAUNCH_BILLING_FLOW_EXCEPTION, zzdc.zza(e));
        } catch (Exception e2) {
            return com.google.android.gms.internal.play_billing.zzc.e(m.h, zzjs.LAUNCH_BILLING_FLOW_EXCEPTION, zzdc.zza(e2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzek G0(String str, boolean z, int i) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        int i2;
        int i3;
        Bundle bundleJ1;
        BillingResult billingResultBuild;
        zzjs zzjsVar;
        com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z2 = this.p;
        boolean z3 = this.w;
        boolean zA = this.G.a();
        boolean zB = this.G.b();
        long jLongValue = this.M.longValue();
        Bundle bundle = new Bundle();
        com.google.android.gms.internal.play_billing.zzc.c(bundle, "9.1.0", this.d, jLongValue);
        if (z2 && zA) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z3 && zB) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        if (z) {
            bundle.putBoolean("includeSuspendedSubscriptions", true);
        }
        String string = null;
        do {
            try {
                synchronized (this.a) {
                    zzarVar = this.i;
                }
                if (zzarVar == null) {
                    return F0(9, m.j, zzjs.SERVICE_RESET_TO_NULL, "Service has been reset to null", null);
                }
                if (z && !this.C) {
                    return F0(9, m.x, zzjs.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED, "Include suspended subscriptions is not supported", null);
                }
                if (this.p) {
                    if (this.C) {
                        i3 = 26;
                    } else if (this.B) {
                        i3 = 24;
                    } else if (this.w) {
                        i3 = 19;
                    } else {
                        i2 = 9;
                        bundleJ1 = zzarVar.j1(i2, this.g.getPackageName(), str, string, bundle);
                    }
                    i2 = i3;
                    bundleJ1 = zzarVar.j1(i2, this.g.getPackageName(), str, string, bundle);
                } else {
                    bundleJ1 = zzarVar.B0(3, this.g.getPackageName(), str, string);
                }
                BillingResult billingResult = m.h;
                if (bundleJ1 == null) {
                    com.google.android.gms.internal.play_billing.zzc.n("BillingClient", String.format("%s got null owned items list", "getPurchase()"));
                    zzjsVar = zzjs.NULL_OWNED_ITEMS_LIST;
                } else {
                    int iB = com.google.android.gms.internal.play_billing.zzc.b(bundleJ1, "BillingClient");
                    String strJ = com.google.android.gms.internal.play_billing.zzc.j(bundleJ1, "BillingClient");
                    BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
                    builderNewBuilder.setResponseCode(iB);
                    builderNewBuilder.setDebugMessage(strJ);
                    billingResultBuild = builderNewBuilder.build();
                    if (iB != 0) {
                        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", String.format("%s failed. Response code: %s", "getPurchase()", Integer.valueOf(iB)));
                        zzjsVar = zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                    } else if (bundleJ1.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleJ1.containsKey("INAPP_PURCHASE_DATA_LIST") && bundleJ1.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = bundleJ1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = bundleJ1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = bundleJ1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", "getPurchase()"));
                            zzjsVar = zzjs.NULL_SKUS_LIST;
                        } else if (stringArrayList2 == null) {
                            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", String.format("Bundle returned from %s contains null purchases list.", "getPurchase()"));
                            zzjsVar = zzjs.NULL_PURCHASES_LIST;
                        } else if (stringArrayList3 == null) {
                            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", String.format("Bundle returned from %s contains null signatures list.", "getPurchase()"));
                            zzjsVar = zzjs.NULL_SIGNATURES_LIST;
                        } else {
                            billingResultBuild = m.i;
                            zzjsVar = zzjs.REASON_UNSPECIFIED;
                        }
                    } else {
                        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", "getPurchase()"));
                        zzjsVar = zzjs.MISSING_REQUIRED_PURCHASE_KEY;
                    }
                    if (billingResultBuild == m.i) {
                        return F0(9, billingResultBuild, zzjsVar, "Purchase bundle invalid", null);
                    }
                    ArrayList<String> stringArrayList4 = bundleJ1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    ArrayList<String> stringArrayList5 = bundleJ1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    ArrayList<String> stringArrayList6 = bundleJ1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    boolean z4 = false;
                    for (int i4 = 0; i4 < stringArrayList5.size(); i4++) {
                        String str2 = stringArrayList5.get(i4);
                        String str3 = stringArrayList6.get(i4);
                        com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str2, str3);
                            this.J.isEmpty();
                            if (TextUtils.isEmpty(purchase.getPurchaseToken())) {
                                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "BUG: empty/null token!");
                                z4 = true;
                            }
                            arrayList.add(purchase);
                        } catch (JSONException e) {
                            return F0(9, m.h, zzjs.ERROR_DECODING_PURCHASE_DATA, "Got an exception trying to decode the purchase!", e);
                        }
                    }
                    if (z4) {
                        I0(zzjs.EMPTY_PURCHASE_TOKEN, 9, billingResult);
                    }
                    string = bundleJ1.getString("INAPP_CONTINUATION_TOKEN");
                    com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                }
                billingResultBuild = billingResult;
                if (billingResultBuild == m.i) {
                }
            } catch (DeadObjectException e2) {
                return F0(9, m.j, zzjs.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e2);
            } catch (Exception e3) {
                return F0(9, m.h, zzjs.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e3);
            }
        } while (!TextUtils.isEmpty(string));
        return new zzek(m.i, arrayList);
    }

    public final Handler H() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    public final void H0(BillingResult billingResult, zzjs zzjsVar, int i) {
        zzjp zzjpVar = null;
        zzjl zzjlVar = null;
        if (billingResult.getResponseCode() == 0) {
            int i2 = zzdc.zza;
            try {
                zzjn zzjnVarF = zzjp.F();
                zzjnVarF.x(5);
                zzkk zzkkVarE = zzkn.E();
                zzkkVarE.s(i);
                zzjnVarF.t((zzkn) zzkkVarE.j());
                zzjpVar = (zzjp) zzjnVarF.j();
            } catch (Exception e) {
                com.google.android.gms.internal.play_billing.zzc.o("BillingLogger", "Unable to create logging payload", e);
            }
            e1(zzjpVar);
            return;
        }
        int i3 = zzdc.zza;
        try {
            zzjj zzjjVarH = zzjl.H();
            zzjq zzjqVarF = zzju.F();
            zzjqVarF.y(billingResult.getResponseCode());
            zzjqVarF.t(billingResult.getDebugMessage());
            zzjqVarF.x(zzjsVar);
            zzjjVarH.t(zzjqVarF);
            zzjjVarH.y(5);
            zzkk zzkkVarE2 = zzkn.E();
            zzkkVarE2.s(i);
            zzjjVarH.u((zzkn) zzkkVarE2.j());
            zzjlVar = (zzjl) zzjjVarH.j();
        } catch (Exception e2) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingLogger", "Unable to create logging payload", e2);
        }
        c1(zzjlVar);
    }

    public final hh4 I(BillingResult billingResult, zzjs zzjsVar, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", str, exc);
        K0(zzjsVar, 7, billingResult, zzdc.zza(exc));
        return new hh4(billingResult.getResponseCode(), billingResult.getDebugMessage(), new ArrayList(), new ArrayList());
    }

    public final void I0(zzjs zzjsVar, int i, BillingResult billingResult) {
        try {
            int i2 = zzdc.zza;
            c1(zzdc.zzb(zzjsVar, i, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    public final BillingResult J(int i) {
        com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Service connection is valid. No need to re-initialize.");
        zzjn zzjnVarF = zzjp.F();
        zzjnVarF.x(6);
        zzll zzllVarE = zzln.E();
        zzllVarE.x(true);
        zzllVarE.s(i > 0);
        zzllVarE.t(i);
        zzjnVarF.v(zzllVarE);
        e1((zzjp) zzjnVarF.j());
        return m.i;
    }

    public final void J0(zzjs zzjsVar, int i, BillingResult billingResult, long j) {
        try {
            int i2 = zzdc.zza;
            try {
                this.h.c(zzdc.zzb(zzjsVar, 2, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), this.m, j);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th2);
        }
    }

    public final BillingResult K() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return m.j;
                }
            }
            return m.h;
        }
    }

    public final void K0(zzjs zzjsVar, int i, BillingResult billingResult, String str) {
        try {
            int i2 = zzdc.zza;
            c1(zzdc.zzb(zzjsVar, i, billingResult, str, zzjz.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    public final zzdk L(final int i) {
        if (this.H && !m1()) {
            return com.google.android.gms.internal.play_billing.zzu.a(new com.google.android.gms.internal.play_billing.zzr() { // from class: com.android.billingclient.api.zzab
                @Override // com.google.android.gms.internal.play_billing.zzr
                public final Object zza(com.google.android.gms.internal.play_billing.zzp zzpVar) {
                    return a.G1(this.zza, i, zzpVar);
                }
            });
        }
        com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Already connected or not opted into auto reconnection.");
        return com.google.android.gms.internal.play_billing.zzdf.a(m.i);
    }

    public final void L0(zzjs zzjsVar, int i, BillingResult billingResult, long j, boolean z) {
        try {
            int i2 = zzdc.zza;
            d1(zzdc.zzb(zzjsVar, 2, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED), j, z);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    public final /* synthetic */ Object M(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, AcknowledgePurchaseParams acknowledgePurchaseParams) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!l1(ph4.b())) {
                zzjs zzjsVar = zzjs.SERVICE_CONNECTION_NOT_READY;
                BillingResult billingResult = m.j;
                I0(zzjsVar, 3, billingResult);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
            } else if (TextUtils.isEmpty(acknowledgePurchaseParams.getPurchaseToken())) {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Please provide a valid purchase token.");
                zzjs zzjsVar2 = zzjs.EMPTY_PURCHASE_TOKEN;
                BillingResult billingResult2 = m.g;
                I0(zzjsVar2, 3, billingResult2);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult2);
            } else if (this.p) {
                synchronized (this.a) {
                    zzarVar = this.i;
                }
                if (zzarVar != null) {
                    String packageName = this.g.getPackageName();
                    String purchaseToken = acknowledgePurchaseParams.getPurchaseToken();
                    String str = this.d;
                    long jLongValue = this.M.longValue();
                    int i = com.google.android.gms.internal.play_billing.zzc.a;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.c(bundle, "9.1.0", str, jLongValue);
                    Bundle bundleE1 = zzarVar.E1(9, packageName, purchaseToken, bundle);
                    acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(m.a(com.google.android.gms.internal.play_billing.zzc.b(bundleE1, "BillingClient"), com.google.android.gms.internal.play_billing.zzc.j(bundleE1, "BillingClient")));
                    return null;
                }
                c0(acknowledgePurchaseResponseListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
            } else {
                zzjs zzjsVar3 = zzjs.API_VERSION_NOT_V9;
                BillingResult billingResult3 = m.a;
                I0(zzjsVar3, 3, billingResult3);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult3);
            }
            return null;
        } catch (DeadObjectException e) {
            c0(acknowledgePurchaseResponseListener, m.j, zzjs.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e);
            return null;
        } catch (Exception e2) {
            c0(acknowledgePurchaseResponseListener, m.h, zzjs.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e2);
            return null;
        }
    }

    public final void M0(zzjs zzjsVar, int i, BillingResult billingResult, String str, long j, boolean z) {
        try {
            int i2 = zzdc.zza;
            d1(zzdc.zzb(zzjsVar, 2, billingResult, str, zzjz.BROADCAST_ACTION_UNSPECIFIED), j, z);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    public final /* synthetic */ Object N(BillingChoiceInfoResponseListener billingChoiceInfoResponseListener, GetBillingChoiceInfoParams getBillingChoiceInfoParams) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!l1(ph4.b())) {
                P0(billingChoiceInfoResponseListener, m.j, zzjs.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.m < 24) {
                P0(billingChoiceInfoResponseListener, m.K, zzjs.FEATURE_NOT_SUPPORTED, null);
            } else {
                synchronized (this.a) {
                    zzarVar = this.i;
                }
                if (zzarVar == null) {
                    P0(billingChoiceInfoResponseListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
                } else {
                    String str = this.c;
                    zzes zzesVarB = oh4.b(str, 24, this.g, nh4.GET_BILLING_CHOICE_INFO_ASYNC.d());
                    zzij zzijVarE = zzim.E();
                    zzjd zzjdVarE = zzjf.E();
                    zzjdVarE.s(str);
                    zzijVarE.s("PLAY_BILLING_LIBRARY_VERSION", (zzjf) zzjdVarE.j());
                    zzjd zzjdVarE2 = zzjf.E();
                    zzjdVarE2.s(this.g.getPackageName());
                    zzijVarE.s("CALLING_PACKAGE", (zzjf) zzjdVarE2.j());
                    zzjd zzjdVarE3 = zzjf.E();
                    zzjdVarE3.s(String.valueOf(getBillingChoiceInfoParams.getBillingProgram()));
                    zzijVarE.s("BILLING_PROGRAM", (zzjf) zzjdVarE3.j());
                    if (getBillingChoiceInfoParams.getUserLocale() != null) {
                        zzjd zzjdVarE4 = zzjf.E();
                        zzjdVarE4.s(getBillingChoiceInfoParams.getUserLocale().toLanguageTag());
                        zzijVarE.s("LANGUAGE", (zzjf) zzjdVarE4.j());
                    }
                    if (getBillingChoiceInfoParams.getPlayBillingChoiceImageLayout() != null) {
                        zzjd zzjdVarE5 = zzjf.E();
                        zzjdVarE5.s(getBillingChoiceInfoParams.getPlayBillingChoiceImageLayout());
                        zzijVarE.s("PLAY_BILLING_CHOICE_IMAGE_LAYOUT", (zzjf) zzjdVarE5.j());
                    }
                    zzarVar.S(oh4.a(zzesVarB, (zzim) zzijVarE.j()), new sh4(billingChoiceInfoResponseListener, this.h, this.m));
                }
            }
        } catch (DeadObjectException e) {
            P0(billingChoiceInfoResponseListener, m.j, zzjs.SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            P0(billingChoiceInfoResponseListener, m.h, zzjs.SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    public final void N0(int i) {
        try {
            int i2 = zzdc.zza;
            e1(zzdc.zzc(i, zzjz.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    public final /* synthetic */ Object O(BillingConfigResponseListener billingConfigResponseListener) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        zzcm zzcmVar = null;
        try {
            if (!l1(ph4.b())) {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Service disconnected.");
                zzjs zzjsVar = zzjs.SERVICE_CONNECTION_NOT_READY;
                BillingResult billingResult = m.j;
                I0(zzjsVar, 13, billingResult);
                billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
            } else if (this.v) {
                synchronized (this.a) {
                    zzarVar = this.i;
                }
                if (zzarVar == null) {
                    X0(billingConfigResponseListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
                } else if (ph4.j() && this.B) {
                    String str = this.c;
                    zzes zzesVarB = oh4.b(str, 24, this.g, nh4.GET_BILLING_CONFIG.d());
                    zzij zzijVarE = zzim.E();
                    zzjd zzjdVarE = zzjf.E();
                    zzjdVarE.s(str);
                    zzijVarE.s("PLAY_BILLING_LIBRARY_VERSION", (zzjf) zzjdVarE.j());
                    zzjd zzjdVarE2 = zzjf.E();
                    zzjdVarE2.s(this.g.getPackageName());
                    zzijVarE.s("CALLING_PACKAGE", (zzjf) zzjdVarE2.j());
                    Bundle bundleA = oh4.a(zzesVarB, (zzim) zzijVarE.j());
                    if (!TextUtils.isEmpty(null)) {
                        bundleA.putString("accountName", null);
                    }
                    zzarVar.S(bundleA, new th4(billingConfigResponseListener, this.h, this.m));
                } else {
                    String packageName = this.g.getPackageName();
                    String str2 = this.d;
                    long jLongValue = this.M.longValue();
                    int i = com.google.android.gms.internal.play_billing.zzc.a;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.c(bundle, "9.1.0", str2, jLongValue);
                    if (!TextUtils.isEmpty(null)) {
                        bundle.putString("accountName", null);
                    }
                    zzarVar.L(18, packageName, bundle, new e(billingConfigResponseListener, this.h, this.m, zzcmVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support get billing config.");
                zzjs zzjsVar2 = zzjs.GET_BILLING_CONFIG_NOT_SUPPORTED;
                BillingResult billingResult2 = m.z;
                I0(zzjsVar2, 13, billingResult2);
                billingConfigResponseListener.onBillingConfigResponse(billingResult2, null);
            }
        } catch (DeadObjectException e) {
            X0(billingConfigResponseListener, m.j, zzjs.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            X0(billingConfigResponseListener, m.h, zzjs.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    public final void O0(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        K0(zzjsVar, 14, billingResult, zzdc.zza(exc));
        alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResult);
    }

    public final /* synthetic */ Object P(Bundle bundle, Activity activity, ResultReceiver resultReceiver) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            synchronized (this.a) {
                zzarVar = this.i;
            }
            if (zzarVar == null) {
                b1(-1, zzjs.SERVICE_RESET_TO_NULL, null);
            } else {
                zzarVar.M(12, this.g.getPackageName(), bundle, new i(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e) {
            b1(-1, zzjs.SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            b1(6, zzjs.SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    public final void P0(BillingChoiceInfoResponseListener billingChoiceInfoResponseListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "getBillingChoiceInfo got an exception.", exc);
        K0(zzjsVar, 40, billingResult, zzdc.zza(exc));
        billingChoiceInfoResponseListener.onBillingChoiceInfoResponse(billingResult, null);
    }

    public final String Q(QueryProductDetailsParams queryProductDetailsParams) {
        if (TextUtils.isEmpty(null)) {
            return this.g.getPackageName();
        }
        return null;
    }

    public final void Q0(BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        K0(zzjsVar, 33, billingResult, zzdc.zza(exc));
        billingProgramAvailabilityListener.onBillingProgramAvailabilityResponse(billingResult, new BillingProgramAvailabilityDetails(i));
    }

    public final void R0(ConsumeResponseListener consumeResponseListener, String str, BillingResult billingResult, zzjs zzjsVar, String str2, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", str2, exc);
        K0(zzjsVar, 4, billingResult, zzdc.zza(exc));
        consumeResponseListener.onConsumeResponse(billingResult, str);
    }

    public final /* synthetic */ Void S(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        zzcm zzcmVar = null;
        try {
            if (!l1(ph4.b())) {
                S0(alternativeBillingOnlyReportingDetailsListener, m.j, zzjs.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.y) {
                synchronized (this.a) {
                    zzarVar = this.i;
                }
                if (zzarVar == null) {
                    S0(alternativeBillingOnlyReportingDetailsListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
                } else {
                    zzarVar.E0(21, this.g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.h(this.c, this.d, this.M.longValue()), new dh4(alternativeBillingOnlyReportingDetailsListener, this.h, this.m, zzcmVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support alternative billing only.");
                S0(alternativeBillingOnlyReportingDetailsListener, m.D, zzjs.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e) {
            S0(alternativeBillingOnlyReportingDetailsListener, m.j, zzjs.CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            S0(alternativeBillingOnlyReportingDetailsListener, m.h, zzjs.CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    public final void S0(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        K0(zzjsVar, 15, billingResult, zzdc.zza(exc));
        alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult, null);
    }

    public final /* synthetic */ Void T(BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, BillingProgramReportingDetailsParams billingProgramReportingDetailsParams) {
        BillingProgramReportingDetailsListener billingProgramReportingDetailsListener2;
        BillingProgramReportingDetailsListener billingProgramReportingDetailsListener3;
        RuntimeException runtimeException;
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
        } catch (DeadObjectException e) {
            e = e;
            billingProgramReportingDetailsListener3 = billingProgramReportingDetailsListener;
        } catch (RuntimeException e2) {
            e = e2;
            billingProgramReportingDetailsListener2 = billingProgramReportingDetailsListener;
        }
        try {
            if (!l1(ph4.b())) {
                T0(billingProgramReportingDetailsListener, m.j, zzjs.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.D) {
                synchronized (this.a) {
                    try {
                        try {
                            zzarVar = this.i;
                        } finally {
                            th = th;
                            while (true) {
                                Throwable th = th;
                                try {
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        }
                    } catch (DeadObjectException e3) {
                        e = e3;
                        T0(billingProgramReportingDetailsListener3, m.j, zzjs.SERVICE_CALL_EXCEPTION, deadObjectException);
                        return null;
                    } catch (RuntimeException e4) {
                        e = e4;
                        runtimeException = e;
                        T0(billingProgramReportingDetailsListener2, m.h, zzjs.SERVICE_CALL_EXCEPTION, runtimeException);
                        return null;
                    }
                }
                if (zzarVar == null) {
                    T0(billingProgramReportingDetailsListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
                } else {
                    String str = this.c;
                    zzes zzesVarB = oh4.b(str, 24, this.g, nh4.CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC.d());
                    zzij zzijVarE = zzim.E();
                    zzjd zzjdVarE = zzjf.E();
                    zzjdVarE.s(str);
                    zzijVarE.s("PLAY_BILLING_LIBRARY_VERSION", (zzjf) zzjdVarE.j());
                    zzjd zzjdVarE2 = zzjf.E();
                    zzjdVarE2.s(this.g.getPackageName());
                    zzijVarE.s("CALLING_PACKAGE", (zzjf) zzjdVarE2.j());
                    zzjd zzjdVarE3 = zzjf.E();
                    zzjdVarE3.s(String.valueOf(billingProgramReportingDetailsParams.getBillingProgram()));
                    zzijVarE.s("BILLING_PROGRAM", (zzjf) zzjdVarE3.j());
                    zzjd zzjdVarE4 = zzjf.E();
                    zzjdVarE4.s("RESPONSE_FORMAT_PROTO");
                    zzijVarE.s("RESPONSE_FORMAT", (zzjf) zzjdVarE4.j());
                    if (billingProgramReportingDetailsParams.getBillingProgram() == 3) {
                        zzjd zzjdVarE5 = zzjf.E();
                        zzjdVarE5.s(String.valueOf(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).firstInstallTime));
                        zzijVarE.s("APP_INSTALL_TIME_MILLIS", (zzjf) zzjdVarE5.j());
                    } else if (billingProgramReportingDetailsParams.getBillingProgram() == 5) {
                        zzjd zzjdVarE6 = zzjf.E();
                        zzjdVarE6.s(String.valueOf(billingProgramReportingDetailsParams.getDeveloperBillingType()));
                        zzijVarE.s("DEVELOPER_BILLING_TYPE", (zzjf) zzjdVarE6.j());
                    }
                    zzarVar.S(oh4.a(zzesVarB, (zzim) zzijVarE.j()), new y20(billingProgramReportingDetailsListener, billingProgramReportingDetailsParams.getBillingProgram(), this.h, this.m, H(), q()));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support the provided billing program.");
                T0(billingProgramReportingDetailsListener, m.G, zzjs.BILLING_PROGRAM_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e5) {
            DeadObjectException deadObjectException = e5;
            billingProgramReportingDetailsListener3 = billingProgramReportingDetailsListener;
            T0(billingProgramReportingDetailsListener3, m.j, zzjs.SERVICE_CALL_EXCEPTION, deadObjectException);
            return null;
        } catch (RuntimeException e6) {
            runtimeException = e6;
            billingProgramReportingDetailsListener2 = billingProgramReportingDetailsListener;
            T0(billingProgramReportingDetailsListener2, m.h, zzjs.SERVICE_CALL_EXCEPTION, runtimeException);
            return null;
        }
        return null;
    }

    public final void T0(BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        K0(zzjsVar, 35, billingResult, zzdc.zza(exc));
        billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResult, null);
    }

    public final /* synthetic */ Void U(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        zzcm zzcmVar = null;
        try {
            if (!l1(ph4.b())) {
                U0(externalOfferReportingDetailsListener, m.j, zzjs.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.z) {
                synchronized (this.a) {
                    zzarVar = this.i;
                }
                if (zzarVar == null) {
                    U0(externalOfferReportingDetailsListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
                } else {
                    String packageName = this.g.getPackageName();
                    long j = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).firstInstallTime;
                    String str = this.d;
                    long jLongValue = this.M.longValue();
                    int i = com.google.android.gms.internal.play_billing.zzc.a;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.c(bundle, "9.1.0", str, jLongValue);
                    bundle.putLong("appInstallTimeMillis", j);
                    zzarVar.o0(22, packageName, bundle, new eh4(externalOfferReportingDetailsListener, this.h, this.m, zzcmVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support external offer.");
                U0(externalOfferReportingDetailsListener, m.u, zzjs.EXTERNAL_OFFER_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e) {
            U0(externalOfferReportingDetailsListener, m.j, zzjs.CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            U0(externalOfferReportingDetailsListener, m.h, zzjs.CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    public final void U0(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        K0(zzjsVar, 24, billingResult, zzdc.zza(exc));
        externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult, null);
    }

    public final /* synthetic */ Void V(BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i) {
        a aVar;
        BillingProgramAvailabilityListener billingProgramAvailabilityListener2;
        int i2;
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!l1(ph4.b())) {
                try {
                    Q0(billingProgramAvailabilityListener, i, m.j, zzjs.SERVICE_CONNECTION_NOT_READY, null);
                    return null;
                } catch (DeadObjectException e) {
                    e = e;
                    aVar = this;
                    billingProgramAvailabilityListener2 = billingProgramAvailabilityListener;
                    i2 = i;
                    aVar.Q0(billingProgramAvailabilityListener2, i2, m.j, zzjs.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e2) {
                    e = e2;
                    aVar = this;
                    billingProgramAvailabilityListener2 = billingProgramAvailabilityListener;
                    i2 = i;
                    aVar.Q0(billingProgramAvailabilityListener2, i2, m.h, zzjs.SERVICE_CALL_EXCEPTION, e);
                    return null;
                }
            }
            aVar = this;
            billingProgramAvailabilityListener2 = billingProgramAvailabilityListener;
            i2 = i;
            try {
                if (!aVar.D) {
                    com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support the provided billing program.");
                    aVar.Q0(billingProgramAvailabilityListener2, i2, m.G, zzjs.BILLING_PROGRAM_NOT_SUPPORTED, null);
                    return null;
                }
                synchronized (aVar.a) {
                    zzarVar = aVar.i;
                }
                if (zzarVar == null) {
                    aVar.Q0(billingProgramAvailabilityListener2, i2, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
                    return null;
                }
                String str = aVar.c;
                zzes zzesVarB = oh4.b(str, 24, aVar.g, nh4.IS_BILLING_PROGRAM_AVAILABLE_ASYNC.d());
                zzij zzijVarE = zzim.E();
                zzjd zzjdVarE = zzjf.E();
                zzjdVarE.s(str);
                zzijVarE.s("PLAY_BILLING_LIBRARY_VERSION", (zzjf) zzjdVarE.j());
                zzjd zzjdVarE2 = zzjf.E();
                zzjdVarE2.s(aVar.g.getPackageName());
                zzijVarE.s("CALLING_PACKAGE", (zzjf) zzjdVarE2.j());
                zzjd zzjdVarE3 = zzjf.E();
                zzjdVarE3.s(String.valueOf(i2));
                zzijVarE.s("BILLING_PROGRAM", (zzjf) zzjdVarE3.j());
                try {
                    zzarVar.S(oh4.a(zzesVarB, (zzim) zzijVarE.j()), new b(billingProgramAvailabilityListener2, i2, aVar.h, aVar.m, aVar.H(), aVar.q()));
                    return null;
                } catch (DeadObjectException e3) {
                    e = e3;
                    billingProgramAvailabilityListener2 = billingProgramAvailabilityListener2;
                    i2 = i2;
                    aVar.Q0(billingProgramAvailabilityListener2, i2, m.j, zzjs.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    billingProgramAvailabilityListener2 = billingProgramAvailabilityListener2;
                    i2 = i2;
                    aVar.Q0(billingProgramAvailabilityListener2, i2, m.h, zzjs.SERVICE_CALL_EXCEPTION, e);
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
            } catch (Exception e6) {
                e = e6;
            }
        } catch (DeadObjectException e7) {
            e = e7;
            aVar = this;
            billingProgramAvailabilityListener2 = billingProgramAvailabilityListener;
            i2 = i;
        } catch (Exception e8) {
            e = e8;
            aVar = this;
            billingProgramAvailabilityListener2 = billingProgramAvailabilityListener;
            i2 = i;
        }
    }

    public final void V0(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        K0(zzjsVar, 23, billingResult, zzdc.zza(exc));
        externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResult);
    }

    public final /* synthetic */ Void W(ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        zzcm zzcmVar = null;
        try {
            if (!l1(ph4.b())) {
                V0(externalOfferAvailabilityListener, m.j, zzjs.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.B) {
                synchronized (this.a) {
                    zzarVar = this.i;
                }
                if (zzarVar == null) {
                    V0(externalOfferAvailabilityListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
                } else {
                    zzarVar.V(24, this.g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.h(this.c, this.d, this.M.longValue()), new gh4(externalOfferAvailabilityListener, this.h, this.m, zzcmVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support external offer.");
                V0(externalOfferAvailabilityListener, m.u, zzjs.EXTERNAL_OFFER_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e) {
            V0(externalOfferAvailabilityListener, m.j, zzjs.IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            V0(externalOfferAvailabilityListener, m.h, zzjs.IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    public final void W0(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        K0(zzjsVar, 25, billingResult, zzdc.zza(exc));
        externalOfferInformationDialogListener.onExternalOfferInformationDialogResponse(billingResult);
    }

    public final /* synthetic */ Void X(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, Activity activity, ResultReceiver resultReceiver) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            synchronized (this.a) {
                zzarVar = this.i;
            }
            if (zzarVar == null) {
                Z0(alternativeBillingOnlyInformationDialogListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
            } else {
                zzarVar.I0(21, this.g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.h(this.c, this.d, this.M.longValue()), new d(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e) {
            Z0(alternativeBillingOnlyInformationDialogListener, m.j, zzjs.SHOW_ALTERNATIVE_BILLING_ONLY_DIALOG_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            Z0(alternativeBillingOnlyInformationDialogListener, m.h, zzjs.SHOW_ALTERNATIVE_BILLING_ONLY_DIALOG_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    public final void X0(BillingConfigResponseListener billingConfigResponseListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "getBillingConfig got an exception.", exc);
        K0(zzjsVar, 13, billingResult, zzdc.zza(exc));
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    public final /* synthetic */ Void Y(BillingProgramInformationDialogListener billingProgramInformationDialogListener, BillingProgramInformationDialogParams billingProgramInformationDialogParams, Activity activity) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!l1(ph4.b())) {
                a1(billingProgramInformationDialogListener, m.j, zzjs.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.F) {
                synchronized (this.a) {
                    zzarVar = this.i;
                }
                if (zzarVar == null) {
                    a1(billingProgramInformationDialogListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
                } else {
                    String packageName = this.g.getPackageName();
                    String str = this.d;
                    long jLongValue = this.M.longValue();
                    int i = com.google.android.gms.internal.play_billing.zzc.a;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.c(bundle, "9.1.0", str, jLongValue);
                    zzij zzijVarE = zzim.E();
                    zzjd zzjdVarE = zzjf.E();
                    zzjdVarE.s(String.valueOf(billingProgramInformationDialogParams.getBillingProgram()));
                    zzijVarE.s("developerBillingProgram", (zzjf) zzjdVarE.j());
                    if (billingProgramInformationDialogParams.getExternalTransactionToken() != null) {
                        zzjd zzjdVarE2 = zzjf.E();
                        zzjdVarE2.s(billingProgramInformationDialogParams.getExternalTransactionToken());
                        zzijVarE.s("externalTransactionToken", (zzjf) zzjdVarE2.j());
                    }
                    bundle.putByteArray("REQUEST_PARAMS", ((zzim) zzijVarE.j()).a());
                    zzarVar.I0(28, packageName, bundle, new j(new WeakReference(activity), new zzbn(this, this.e, billingProgramInformationDialogListener), null));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support showBillingProgramInformationDialog.");
                a1(billingProgramInformationDialogListener, m.J, zzjs.FEATURE_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e) {
            a1(billingProgramInformationDialogListener, m.j, zzjs.SERVICE_CALL_EXCEPTION, e);
        } catch (RuntimeException e2) {
            a1(billingProgramInformationDialogListener, m.h, zzjs.SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    public final void Y0(LaunchExternalLinkResponseListener launchExternalLinkResponseListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        K0(zzjsVar, 37, billingResult, zzdc.zza(exc));
        launchExternalLinkResponseListener.onLaunchExternalLinkResponse(billingResult);
    }

    public final /* synthetic */ Void Z(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, Activity activity, ResultReceiver resultReceiver) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            synchronized (this.a) {
                zzarVar = this.i;
            }
            if (zzarVar == null) {
                W0(externalOfferInformationDialogListener, m.j, zzjs.SERVICE_RESET_TO_NULL, null);
            } else {
                zzarVar.u0(22, this.g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.h(this.c, this.d, this.M.longValue()), new f(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e) {
            W0(externalOfferInformationDialogListener, m.j, zzjs.SHOW_EXTERNAL_PAYMENT_DIALOG_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            W0(externalOfferInformationDialogListener, m.h, zzjs.SHOW_EXTERNAL_PAYMENT_DIALOG_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    public final void Z0(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        K0(zzjsVar, 16, billingResult, zzdc.zza(exc));
        alternativeBillingOnlyInformationDialogListener.onAlternativeBillingOnlyInformationDialogResponse(billingResult);
    }

    public final void a(Context context, PurchasesUpdatedListener purchasesUpdatedListener, PendingPurchasesParams pendingPurchasesParams, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, String str, lh4 lh4Var, BillingClient.Builder builder) {
        this.g = context.getApplicationContext();
        zzke zzkeVarO = zzkg.O();
        zzkeVarO.G(str);
        String str2 = this.d;
        if (str2 != null) {
            zzkeVarO.H(str2);
        }
        zzkeVarO.z(this.g.getPackageName());
        zzkeVarO.v(this.M.longValue());
        zzkeVarO.F(builder.l);
        zzkeVarO.s(Build.VERSION.SDK_INT);
        zzkeVarO.y(926300087L);
        E0(zzkeVarO, context);
        try {
            zzkeVarO.t(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error getting app version code.", th);
        }
        if (lh4Var != null) {
            this.h = lh4Var;
        } else {
            this.h = new qh4(this.g, (zzkg) zzkeVarO.j());
        }
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new di4(this.g, purchasesUpdatedListener, null, userChoiceBillingListener, developerProvidedBillingListener, this.h);
        this.G = pendingPurchasesParams;
        this.I = userChoiceBillingListener != null;
        this.H = builder.l;
    }

    public final Future a0(Callable callable, long j, final Runnable runnable, Handler handler) throws Exception {
        try {
            final Future futureSubmit = q().submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzbm
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Async task is taking too long, cancel it!");
                    runnable2.run();
                }
            }, 28500L);
            return futureSubmit;
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Async task throws exception!", e);
            throw e;
        }
    }

    public final void a1(BillingProgramInformationDialogListener billingProgramInformationDialogListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        K0(zzjsVar, 39, billingResult, zzdc.zza(exc));
        billingProgramInformationDialogListener.onBillingProgramInformationDialogResponse(billingResult);
    }

    @Override // com.android.billingclient.api.BillingClient
    public void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        if (r(new Callable() { // from class: com.android.billingclient.api.zzaj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.K1(this.zza, acknowledgePurchaseResponseListener, acknowledgePurchaseParams);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzal
            @Override // java.lang.Runnable
            public final void run() {
                a.z(this.zza, acknowledgePurchaseResponseListener);
            }
        }, H(), q()) == null) {
            BillingResult billingResultK = K();
            I0(zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, 3, billingResultK);
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResultK);
        }
    }

    public final void b(Context context, PurchasesUpdatedListener purchasesUpdatedListener, PendingPurchasesParams pendingPurchasesParams, String str, lh4 lh4Var, BillingClient.Builder builder) {
        this.g = context.getApplicationContext();
        zzke zzkeVarO = zzkg.O();
        zzkeVarO.G(str);
        String str2 = this.d;
        if (str2 != null) {
            zzkeVarO.H(str2);
        }
        zzkeVarO.z(this.g.getPackageName());
        zzkeVarO.v(this.M.longValue());
        zzkeVarO.F(builder.l);
        zzkeVarO.s(Build.VERSION.SDK_INT);
        zzkeVarO.y(926300087L);
        E0(zzkeVarO, context);
        try {
            zzkeVarO.t(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error getting app version code.", th);
        }
        if (lh4Var != null) {
            this.h = lh4Var;
        } else {
            this.h = new qh4(this.g, (zzkg) zzkeVarO.j());
        }
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new di4(this.g, purchasesUpdatedListener, null, null, null, this.h);
        this.G = pendingPurchasesParams;
        this.g.getPackageName();
        this.H = builder.l;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.billingclient.api.a] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.billingclient.api.a] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.StringBuilder] */
    public final void b0(ConsumeParams consumeParams, ConsumeResponseListener consumeResponseListener) throws Throwable {
        ?? sb;
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        int iJ;
        String strJ;
        String purchaseToken = consumeParams.getPurchaseToken();
        try {
            sb = new StringBuilder("Consuming purchase with token: ");
            sb.append(purchaseToken);
            com.google.android.gms.internal.play_billing.zzc.m("BillingClient", sb.toString());
            synchronized (this.a) {
                try {
                    try {
                        zzarVar = this.i;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                } catch (DeadObjectException e) {
                    e = e;
                    sb.R0(consumeResponseListener, purchaseToken, m.j, zzjs.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    sb.R0(consumeResponseListener, purchaseToken, m.h, zzjs.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
                    return;
                }
            }
            if (zzarVar == null) {
                R0(consumeResponseListener, purchaseToken, m.j, zzjs.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                return;
            }
            boolean z = this.p;
            Context context = this.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = this.p;
                String str = this.d;
                long jLongValue = this.M.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    com.google.android.gms.internal.play_billing.zzc.c(bundle, "9.1.0", str, jLongValue);
                }
                Bundle bundleN = zzarVar.n(9, packageName, purchaseToken, bundle);
                iJ = bundleN.getInt("RESPONSE_CODE");
                strJ = com.google.android.gms.internal.play_billing.zzc.j(bundleN, "BillingClient");
            } else {
                iJ = zzarVar.j(3, context.getPackageName(), purchaseToken);
                strJ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            BillingResult billingResultA = m.a(iJ, strJ);
            if (iJ != 0) {
                R0(consumeResponseListener, purchaseToken, billingResultA, zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY, zza.a(iJ, "Error consuming purchase with token. Response code: "), null);
            } else {
                com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Successfully consumed purchase.");
                consumeResponseListener.onConsumeResponse(billingResultA, purchaseToken);
            }
        } catch (DeadObjectException e3) {
            e = e3;
            sb = this;
        } catch (Exception e4) {
            e = e4;
            sb = this;
        }
    }

    public final void b1(int i, zzjs zzjsVar, Exception exc) {
        zzjl zzjlVar;
        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "showInAppMessages error.", exc);
        lh4 lh4Var = this.h;
        String strZza = zzdc.zza(exc);
        try {
            zzjq zzjqVarF = zzju.F();
            zzjqVarF.y(i);
            if (zzjsVar != null) {
                zzjqVarF.x(zzjsVar);
            }
            if (strZza != null) {
                zzjqVarF.s(strZza);
            }
            zzjj zzjjVarH = zzjl.H();
            zzjjVarH.t(zzjqVarF);
            zzjjVarH.y(30);
            zzjlVar = (zzjl) zzjjVarH.j();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingLogger", "Unable to create logging payload", th);
            zzjlVar = null;
        }
        lh4Var.l(zzjlVar);
    }

    public final void c0(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, BillingResult billingResult, zzjs zzjsVar, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error in acknowledge purchase!", exc);
        K0(zzjsVar, 3, billingResult, zzdc.zza(exc));
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    public final void c1(zzjl zzjlVar) {
        try {
            this.h.k(zzjlVar, this.m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        if (r(new Callable() { // from class: com.android.billingclient.api.zzbc
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                a.I1(this.zza, consumeResponseListener, consumeParams);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbd
            @Override // java.lang.Runnable
            public final void run() {
                a.t(this.zza, consumeResponseListener, consumeParams);
            }
        }, H(), q()) == null) {
            BillingResult billingResultK = K();
            I0(zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, 4, billingResultK);
            consumeResponseListener.onConsumeResponse(billingResultK, consumeParams.getPurchaseToken());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void createAlternativeBillingOnlyReportingDetailsAsync(final AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        if (r(new Callable() { // from class: com.android.billingclient.api.zzax
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.n(this.zza, alternativeBillingOnlyReportingDetailsListener);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzay
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.S0(alternativeBillingOnlyReportingDetailsListener, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, H(), q()) == null) {
            S0(alternativeBillingOnlyReportingDetailsListener, K(), zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void createBillingProgramReportingDetailsAsync(final BillingProgramReportingDetailsParams billingProgramReportingDetailsParams, final BillingProgramReportingDetailsListener billingProgramReportingDetailsListener) {
        a aVar;
        try {
            aVar = this;
        } catch (Exception e) {
            e = e;
            aVar = this;
        }
        try {
            aVar.a0(new Callable() { // from class: com.android.billingclient.api.zzaq
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    a.o(this.zza, billingProgramReportingDetailsListener, billingProgramReportingDetailsParams);
                    return null;
                }
            }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzar
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.T0(billingProgramReportingDetailsListener, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
                }
            }, H());
        } catch (Exception e2) {
            e = e2;
            aVar.T0(billingProgramReportingDetailsListener, aVar.K(), zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, e);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void createExternalOfferReportingDetailsAsync(final ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) {
        if (r(new Callable() { // from class: com.android.billingclient.api.zzav
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.l(this.zza, externalOfferReportingDetailsListener);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbe
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.U0(externalOfferReportingDetailsListener, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, H(), q()) == null) {
            U0(externalOfferReportingDetailsListener, K(), zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    public final void d1(zzjl zzjlVar, long j, boolean z) {
        try {
            this.h.j(zzjlVar, this.m, j, z);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    public final void e1(zzjp zzjpVar) {
        try {
            this.h.n(zzjpVar, this.m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void endConnection() {
        N0(12);
        synchronized (this.a) {
            try {
            } finally {
                try {
                    com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Unbinding from service.");
                    j1();
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "There was an exception while unbinding from the service while ending connection!", th);
                }
                try {
                    h1();
                } finally {
                    try {
                    } finally {
                    }
                }
            }
            if (this.f != null) {
                this.f.h();
                com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Unbinding from service.");
                j1();
                h1();
            } else {
                com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Unbinding from service.");
                j1();
                h1();
            }
        }
    }

    public final void f1(zzjs zzjsVar, BillingResult billingResult, int i) {
        try {
            int i2 = zzdc.zza;
            zzjj zzjjVar = (zzjj) zzdc.zzb(zzjsVar, 6, billingResult, null, zzjz.BROADCAST_ACTION_UNSPECIFIED).u();
            zzll zzllVarE = zzln.E();
            zzllVarE.s(i > 0);
            zzllVarE.t(i);
            zzjjVar.x(zzllVarE);
            c1((zzjl) zzjjVar.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    public final void g1(int i) {
        synchronized (this.a) {
            try {
                if (this.b == 3) {
                    return;
                }
                com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Setting clientState from " + n1(this.b) + " to " + n1(i));
                this.b = i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void getBillingChoiceInfoAsync(final GetBillingChoiceInfoParams getBillingChoiceInfoParams, final BillingChoiceInfoResponseListener billingChoiceInfoResponseListener) {
        if (billingChoiceInfoResponseListener == null) {
            kn.a("Please provide a valid listener.");
        } else if (getBillingChoiceInfoParams == null) {
            kn.a("Please provide valid GetBillingChoiceInfoParams.");
        } else if (r(new Callable() { // from class: com.android.billingclient.api.zzbj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.H1(this.zza, billingChoiceInfoResponseListener, getBillingChoiceInfoParams);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbk
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.P0(billingChoiceInfoResponseListener, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, H(), q()) == null) {
            P0(billingChoiceInfoResponseListener, K(), zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void getBillingConfigAsync(GetBillingConfigParams getBillingConfigParams, final BillingConfigResponseListener billingConfigResponseListener) {
        if (r(new Callable() { // from class: com.android.billingclient.api.zzas
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.c(this.zza, billingConfigResponseListener);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzat
            @Override // java.lang.Runnable
            public final void run() {
                a.v(this.zza, billingConfigResponseListener);
            }
        }, H(), q()) == null) {
            BillingResult billingResultK = K();
            I0(zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, 13, billingResultK);
            billingConfigResponseListener.onBillingConfigResponse(billingResultK, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final int getConnectionState() {
        int i;
        synchronized (this.a) {
            i = this.b;
        }
        return i;
    }

    public final synchronized void h1() {
        ExecutorService executorService = this.L;
        if (executorService != null) {
            executorService.shutdownNow();
            this.L = null;
        }
    }

    public final void i1(BillingClientStateListener billingClientStateListener, int i) {
        zzjs zzjsVar;
        BillingResult billingResultJ;
        BillingResult billingResult;
        synchronized (this.a) {
            try {
                if (m1()) {
                    billingResultJ = J(i);
                } else {
                    if (this.b == 1) {
                        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Client is already in the process of connecting to billing service.");
                        zzjs zzjsVar2 = zzjs.BILLING_CLIENT_CONNECTING;
                        billingResult = m.d;
                        f1(zzjsVar2, billingResult, i);
                    } else if (this.b == 3) {
                        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        zzjs zzjsVar3 = zzjs.BILLING_CLIENT_CLOSED;
                        billingResult = m.j;
                        f1(zzjsVar3, billingResult, i);
                    } else {
                        g1(1);
                        if (i == 0) {
                            this.K = billingClientStateListener;
                            i = 0;
                        }
                        j1();
                        com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Starting in-app billing setup.");
                        this.j = new c(this, billingClientStateListener, i, null);
                        this.j.m();
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            zzjsVar = zzjs.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    zzjsVar = zzjs.INVALID_PHONESKY_PACKAGE;
                                    com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.c);
                                    synchronized (this.a) {
                                        try {
                                            if (this.b == 2) {
                                                billingResultJ = J(i);
                                            } else if (this.b != 1) {
                                                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                zzjs zzjsVar4 = zzjs.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                billingResult = m.j;
                                                f1(zzjsVar4, billingResult, i);
                                            } else {
                                                c cVar = this.j;
                                                if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.g.bindService(intent2, cVar, 1) : this.g.bindService(intent2, 1, q(), cVar)) {
                                                    com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Service was bonded successfully.");
                                                    billingResultJ = null;
                                                } else {
                                                    zzjsVar = zzjs.BILLING_SERVICE_BLOCKED;
                                                    com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            } else {
                                zzjsVar = zzjs.INVALID_PHONESKY_PACKAGE;
                                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        g1(0);
                        com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Billing service unavailable on device.");
                        BillingResult billingResult2 = m.b;
                        f1(zzjsVar, billingResult2, i);
                        billingResultJ = billingResult2;
                    }
                    billingResultJ = billingResult;
                }
            } finally {
            }
        }
        if (billingResultJ != null) {
            billingClientStateListener.onBillingSetupFinished(billingResultJ);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void isAlternativeBillingOnlyAvailableAsync(final AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        if (r(new Callable() { // from class: com.android.billingclient.api.zzaz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.p(this.zza, alternativeBillingOnlyAvailabilityListener);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzba
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.O0(alternativeBillingOnlyAvailabilityListener, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, H(), q()) == null) {
            O0(alternativeBillingOnlyAvailabilityListener, K(), zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void isBillingProgramAvailableAsync(final int i, final BillingProgramAvailabilityListener billingProgramAvailabilityListener) {
        if (r(new Callable() { // from class: com.android.billingclient.api.zzao
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.i(this.zza, billingProgramAvailabilityListener, i);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzap
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.Q0(billingProgramAvailabilityListener, i, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, H(), q()) == null) {
            Q0(billingProgramAvailabilityListener, i, K(), zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void isExternalOfferAvailableAsync(final ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        if (r(new Callable() { // from class: com.android.billingclient.api.zzad
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.h(this.zza, externalOfferAvailabilityListener);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzae
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.V0(externalOfferAvailabilityListener, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, H(), q()) == null) {
            V0(externalOfferAvailabilityListener, K(), zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult isFeatureSupported(String str) {
        if (!k1(ph4.c())) {
            BillingResult billingResult = m.j;
            zzjs zzjsVar = zzjs.SERVICE_CONNECTION_NOT_READY;
            if (billingResult.getResponseCode() != 0) {
                I0(zzjsVar, 5, billingResult);
                return billingResult;
            }
            N0(5);
            return billingResult;
        }
        BillingResult billingResult2 = m.a;
        switch (str.hashCode()) {
            case -422092961:
                if (str.equals(BillingClient.FeatureType.SUBSCRIPTIONS_UPDATE)) {
                    BillingResult billingResult3 = this.l ? m.i : m.m;
                    H0(billingResult3, zzjs.SUBSCRIPTIONS_UPDATE_NOT_SUPPORTED, 3);
                    return billingResult3;
                }
                break;
            case 96321:
                if (str.equals("aaa")) {
                    BillingResult billingResult4 = this.s ? m.i : m.o;
                    H0(billingResult4, zzjs.CROSS_APP_NOT_SUPPORTED, 6);
                    return billingResult4;
                }
                break;
            case 97314:
                if (str.equals(BillingClient.FeatureType.IN_APP_MESSAGING)) {
                    BillingResult billingResult5 = this.q ? m.i : m.t;
                    H0(billingResult5, zzjs.IN_APP_MESSAGE_NOT_SUPPORTED, 5);
                    return billingResult5;
                }
                break;
            case 98307:
                if (str.equals("ccc")) {
                    BillingResult billingResult6 = this.t ? m.i : m.p;
                    H0(billingResult6, zzjs.MULTI_ITEM_NOT_SUPPORTED, 8);
                    return billingResult6;
                }
                break;
            case 99300:
                if (str.equals("ddd")) {
                    BillingResult billingResult7 = this.r ? m.i : m.q;
                    H0(billingResult7, zzjs.OFFER_ID_TOKEN_NOT_SUPPORTED, 7);
                    return billingResult7;
                }
                break;
            case 100293:
                if (str.equals("eee")) {
                    BillingResult billingResult8 = this.t ? m.i : m.p;
                    H0(billingResult8, zzjs.PBL_FOR_PAYMENTS_GATEWAY_BUYFLOW_NOT_SUPPORTED, 9);
                    return billingResult8;
                }
                break;
            case 101286:
                if (str.equals(BillingClient.FeatureType.PRODUCT_DETAILS)) {
                    BillingResult billingResult9 = this.u ? m.i : m.s;
                    H0(billingResult9, zzjs.PRODUCT_DETAILS_NOT_SUPPORTED, 10);
                    return billingResult9;
                }
                break;
            case 102279:
                if (str.equals(BillingClient.FeatureType.BILLING_CONFIG)) {
                    BillingResult billingResult10 = this.v ? m.i : m.z;
                    H0(billingResult10, zzjs.GET_BILLING_CONFIG_NOT_SUPPORTED, 11);
                    return billingResult10;
                }
                break;
            case 103272:
                if (str.equals("hhh")) {
                    BillingResult billingResult11 = this.v ? m.i : m.A;
                    H0(billingResult11, zzjs.QUERY_PRODUCT_DETAILS_WITH_SERIALIZED_DOCID_NOT_SUPPORTED, 12);
                    return billingResult11;
                }
                break;
            case 104265:
                if (str.equals("iii")) {
                    BillingResult billingResult12 = this.x ? m.i : m.C;
                    H0(billingResult12, zzjs.QUERY_PRODUCT_DETAILS_WITH_DEVELOPER_SPECIFIED_ACCOUNT_NOT_SUPPORTED, 13);
                    return billingResult12;
                }
                break;
            case 105258:
                if (str.equals(BillingClient.FeatureType.ALTERNATIVE_BILLING_ONLY)) {
                    BillingResult billingResult13 = this.y ? m.i : m.D;
                    H0(billingResult13, zzjs.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, 14);
                    return billingResult13;
                }
                break;
            case 106251:
                if (str.equals(BillingClient.FeatureType.EXTERNAL_OFFER)) {
                    BillingResult billingResult14 = this.B ? m.i : m.u;
                    H0(billingResult14, zzjs.EXTERNAL_OFFER_NOT_SUPPORTED, 18);
                    return billingResult14;
                }
                break;
            case 107244:
                if (str.equals("lll")) {
                    BillingResult billingResult15 = this.A ? m.i : m.v;
                    H0(billingResult15, zzjs.MULTI_ITEM_WITH_SEASON_PASS_NOT_SUPPORTED, 19);
                    return billingResult15;
                }
                break;
            case 108237:
                if (str.equals("mmm")) {
                    BillingResult billingResult16 = this.B ? m.i : m.w;
                    H0(billingResult16, zzjs.AUTO_PAY_NOT_SUPPORTED, 20);
                    return billingResult16;
                }
                break;
            case 109230:
                if (str.equals(BillingClient.FeatureType.INCLUDE_SUSPENDED_SUBSCRIPTIONS)) {
                    BillingResult billingResult17 = this.C ? m.i : m.x;
                    H0(billingResult17, zzjs.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED, 21);
                    return billingResult17;
                }
                break;
            case 110223:
                if (str.equals("ooo")) {
                    BillingResult billingResult18 = this.E ? m.i : m.r;
                    H0(billingResult18, zzjs.GIFT_CODE_PURCHASE_NOT_SUPPORTED, 22);
                    return billingResult18;
                }
                break;
            case 207616302:
                if (str.equals(BillingClient.FeatureType.PRICE_CHANGE_CONFIRMATION)) {
                    BillingResult billingResult19 = this.o ? m.i : m.n;
                    H0(billingResult19, zzjs.PRICE_CHANGE_CONFIRMATION_NOT_SUPPORTED, 4);
                    return billingResult19;
                }
                break;
            case 1987365622:
                if (str.equals(BillingClient.FeatureType.SUBSCRIPTIONS)) {
                    BillingResult billingResult20 = this.k ? m.i : m.l;
                    H0(billingResult20, zzjs.SUBSCRIPTIONS_NOT_SUPPORTED, 2);
                    return billingResult20;
                }
                break;
        }
        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Unsupported feature: ".concat(str));
        BillingResult billingResult21 = m.y;
        H0(billingResult21, zzjs.UNKNOWN_FEATURE, 1);
        return billingResult21;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final boolean isReady() {
        if (this.H) {
            return true;
        }
        return m1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j1() {
        synchronized (this.a) {
            if (this.j != null) {
                try {
                    this.g.unbindService(this.j);
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "There was an exception while unbinding service!", th);
                        this.i = null;
                        this.j = null;
                    } finally {
                        this.i = null;
                        this.j = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k1(long j) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                j = 0;
            }
            BillingResult billingResult = (BillingResult) L(1).get(j, TimeUnit.MILLISECONDS);
            if (billingResult.getResponseCode() == 0) {
                com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
            } else {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error during reconnection attempt: ", e);
        }
        return m1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean l1(long j) throws InterruptedException {
        long jMax;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.google.android.gms.internal.play_billing.zzbn zzbnVarB = com.google.android.gms.internal.play_billing.zzbn.b(this.N);
        int iA = ph4.a();
        long jA = j;
        for (int i = 1; i <= iA; i++) {
            try {
                jMax = Math.max(0L, jA);
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (jMax <= 0) {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "No time remaining for reconnection attempt.");
                return m1();
            }
            BillingResult billingResult = (BillingResult) L(i).get(jMax, timeUnit);
            if (billingResult.getResponseCode() == 0) {
                com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
                return m1();
            }
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
            jA = j - zzbnVarB.a(timeUnit);
            long jPow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (jA < jPow) {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Reconnection failed due to timeout limit reached.");
                return m1();
            }
            if (i < iA && jPow > 0) {
                try {
                    Thread.sleep(jPow);
                    jA = j - zzbnVarB.a(timeUnit);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
        }
        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Max retries reached.");
        return m1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.billingclient.api.BillingClient
    public BillingResult launchBillingFlow(Activity activity, BillingFlowParams billingFlowParams) {
        boolean zN;
        Activity activity2;
        String str;
        long j;
        Future futureR;
        long j2;
        long j3;
        long j4;
        zzjs zzjsVarA;
        zzjs zzjsVar;
        long j5;
        String str2;
        long j6;
        Object obj;
        boolean z;
        long jNextLong = new Random().nextLong();
        if (this.f == null || this.f.e() == null) {
            zzjs zzjsVar2 = zzjs.MISSING_LISTENER;
            BillingResult billingResult = m.E;
            J0(zzjsVar2, 2, billingResult, jNextLong);
            return billingResult;
        }
        if (billingFlowParams.getDeveloperBillingOptionParams() != null && this.f.c() == null) {
            zzjs zzjsVar3 = zzjs.MISSING_DEVELOPER_PROVIDED_BILLING_LISTENER;
            BillingResult billingResult2 = m.I;
            J0(zzjsVar3, 2, billingResult2, jNextLong);
            return billingResult2;
        }
        if (!k1(ph4.c())) {
            zzjs zzjsVar4 = zzjs.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult3 = m.j;
            J0(zzjsVar4, 2, billingResult3, jNextLong);
            A1(billingResult3);
            return billingResult3;
        }
        synchronized (this.a) {
            try {
                zN = this.j != null ? this.j.n() : false;
            } finally {
            }
        }
        ArrayList arrayListZzj = billingFlowParams.zzj();
        List listZzk = billingFlowParams.zzk();
        zzeu zzeuVar = (zzeu) zzcg.a(arrayListZzj, null);
        BillingFlowParams.ProductDetailsParams productDetailsParams = (BillingFlowParams.ProductDetailsParams) zzcg.a(listZzk, null);
        if (zzeuVar != null) {
            throw null;
        }
        final String productId = productDetailsParams.zza().getProductId();
        final String productType = productDetailsParams.zza().getProductType();
        if (productType.equals(BillingClient.ProductType.SUBS) && !this.k) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support subscriptions.");
            zzjs zzjsVar5 = zzjs.SUBSCRIPTIONS_NOT_SUPPORTED;
            BillingResult billingResult4 = m.l;
            L0(zzjsVar5, 2, billingResult4, jNextLong, zN);
            A1(billingResult4);
            return billingResult4;
        }
        if (billingFlowParams.j() && !this.n) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support extra params for buy intent.");
            zzjs zzjsVar6 = zzjs.EXTRA_PARAMS_NOT_SUPPORTED;
            BillingResult billingResult5 = m.f;
            L0(zzjsVar6, 2, billingResult5, jNextLong, zN);
            A1(billingResult5);
            return billingResult5;
        }
        if (arrayListZzj.size() > 1 && !this.t) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support multi-item purchases.");
            zzjs zzjsVar7 = zzjs.MULTI_ITEM_NOT_SUPPORTED;
            BillingResult billingResult6 = m.p;
            L0(zzjsVar7, 2, billingResult6, jNextLong, zN);
            A1(billingResult6);
            return billingResult6;
        }
        if (!listZzk.isEmpty() && !this.u) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            zzjs zzjsVar8 = zzjs.PRODUCT_DETAILS_NOT_SUPPORTED;
            BillingResult billingResult7 = m.s;
            L0(zzjsVar8, 2, billingResult7, jNextLong, zN);
            A1(billingResult7);
            return billingResult7;
        }
        Iterator it = listZzk.iterator();
        while (it.hasNext()) {
            String strZzb = ((BillingFlowParams.ProductDetailsParams) it.next()).zzb();
            if (strZzb != null && strZzb.contains(":") && !this.E) {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current Play Store version doesn't support gift code purchase.");
                zzjs zzjsVar9 = zzjs.GIFT_CODE_PURCHASE_NOT_SUPPORTED;
                BillingResult billingResult8 = m.r;
                L0(zzjsVar9, 2, billingResult8, jNextLong, zN);
                A1(billingResult8);
                return billingResult8;
            }
        }
        BillingResult billingResultA = billingFlowParams.a();
        if (billingResultA != m.i) {
            L0(zzjs.INVALID_BILLING_FLOW_PARAMS, 2, billingResultA, jNextLong, zN);
            A1(billingResultA);
            return billingResultA;
        }
        boolean z2 = zN;
        if (this.n) {
            j = jNextLong;
            final Bundle bundleF = com.google.android.gms.internal.play_billing.zzc.f(billingFlowParams, this.p, this.w, this.G.a(), this.G.b(), this.I, this.c, this.d, this.M.longValue(), this.g.getPackageName(), j);
            if (arrayListZzj.isEmpty()) {
                ArrayList<String> arrayList = new ArrayList<>(listZzk.size() - 1);
                ArrayList<String> arrayList2 = new ArrayList<>(listZzk.size() - 1);
                ArrayList<String> arrayList3 = new ArrayList<>();
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                ArrayList<Integer> arrayList6 = new ArrayList<>();
                for (int i = 0; i < listZzk.size(); i++) {
                    BillingFlowParams.ProductDetailsParams productDetailsParams2 = (BillingFlowParams.ProductDetailsParams) listZzk.get(i);
                    ProductDetails productDetailsZza = productDetailsParams2.zza();
                    if (!productDetailsZza.a().isEmpty()) {
                        arrayList3.add(productDetailsZza.a());
                    }
                    String strZzb2 = productDetailsParams2.zzb();
                    arrayList4.add(strZzb2);
                    String strB = productDetailsZza.b(strZzb2);
                    if (!TextUtils.isEmpty(strB)) {
                        arrayList5.add(strB);
                    }
                    if (i > 0) {
                        arrayList.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i)).zza().getProductId());
                        arrayList2.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i)).zza().getProductType());
                    }
                }
                bundleF.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                if (!arrayList6.isEmpty()) {
                    bundleF.putIntegerArrayList("autoPayBalanceThresholdList", arrayList6);
                }
                if (!arrayList3.isEmpty()) {
                    bundleF.putStringArrayList("skuDetailsTokens", arrayList3);
                }
                if (!arrayList5.isEmpty()) {
                    bundleF.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                }
                if (!arrayList.isEmpty()) {
                    bundleF.putStringArrayList("additionalSkus", arrayList);
                    bundleF.putStringArrayList("additionalSkuTypes", arrayList2);
                }
            } else {
                ArrayList<String> arrayList7 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                Iterator it2 = arrayListZzj.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
                if (!arrayList7.isEmpty()) {
                    bundleF.putStringArrayList("skuDetailsTokens", arrayList7);
                }
                if (arrayListZzj.size() > 1) {
                    ArrayList<String> arrayList8 = new ArrayList<>(arrayListZzj.size() - 1);
                    ArrayList<String> arrayList9 = new ArrayList<>(arrayListZzj.size() - 1);
                    if (arrayListZzj.size() > 1) {
                        throw null;
                    }
                    bundleF.putStringArrayList("additionalSkus", arrayList8);
                    bundleF.putStringArrayList("additionalSkuTypes", arrayList9);
                }
            }
            if (bundleF.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.r) {
                zzjs zzjsVar10 = zzjs.OFFER_ID_TOKEN_NOT_SUPPORTED;
                BillingResult billingResult9 = m.q;
                L0(zzjsVar10, 2, billingResult9, j, z2);
                A1(billingResult9);
                return billingResult9;
            }
            if (TextUtils.isEmpty(productDetailsParams.zza().zza())) {
                z = false;
            } else {
                bundleF.putString("skuPackageName", productDetailsParams.zza().zza());
                z = true;
            }
            if (!TextUtils.isEmpty(null)) {
                bundleF.putString("accountName", null);
            }
            Intent intent = activity.getIntent();
            if (intent == null) {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                bundleF.putString("proxyPackage", stringExtra);
                try {
                    bundleF.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundleF.putString("proxyPackageVersion", "package not found");
                }
            }
            final int i2 = this.E ? 28 : (!this.u || listZzk.isEmpty()) ? (this.s && z) ? 15 : this.p ? 9 : 6 : 17;
            activity2 = activity;
            str = null;
            final BillingFlowParams billingFlowParams2 = billingFlowParams;
            futureR = r(new Callable() { // from class: com.android.billingclient.api.zzaf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.F(i2, productId, productType, billingFlowParams2, bundleF);
                }
            }, 5000L, null, this.e, q());
            j2 = billingFlowParams2;
        } else {
            activity2 = activity;
            str = null;
            j = jNextLong;
            futureR = r(new Callable() { // from class: com.android.billingclient.api.zzag
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.G(productId, productType);
                }
            }, 5000L, null, this.e, q());
            j2 = jNextLong;
        }
        try {
            if (futureR == null) {
                try {
                    zzjs zzjsVar11 = zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                    BillingResult billingResult10 = m.c;
                    L0(zzjsVar11, 2, billingResult10, j, z2);
                    A1(billingResult10);
                    return billingResult10;
                } catch (CancellationException e) {
                    e = e;
                    j4 = j;
                    com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    zzjs zzjsVar12 = zzjs.LAUNCH_BILLING_FLOW_TIMEOUT;
                    BillingResult billingResult11 = m.k;
                    M0(zzjsVar12, 2, billingResult11, zzdc.zza(e), j4, z2);
                    A1(billingResult11);
                    return billingResult11;
                } catch (TimeoutException e2) {
                    e = e2;
                    j4 = j;
                    com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    zzjs zzjsVar122 = zzjs.LAUNCH_BILLING_FLOW_TIMEOUT;
                    BillingResult billingResult112 = m.k;
                    M0(zzjsVar122, 2, billingResult112, zzdc.zza(e), j4, z2);
                    A1(billingResult112);
                    return billingResult112;
                } catch (Exception e3) {
                    e = e3;
                    j3 = j;
                    com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    zzjs zzjsVar13 = zzjs.LAUNCH_BILLING_FLOW_EXCEPTION;
                    BillingResult billingResult12 = m.j;
                    M0(zzjsVar13, 2, billingResult12, zzdc.zza(e), j3, z2);
                    A1(billingResult12);
                    return billingResult12;
                }
            }
            long j7 = j;
            Bundle bundle = (Bundle) futureR.get(5000L, TimeUnit.MILLISECONDS);
            int iB = com.google.android.gms.internal.play_billing.zzc.b(bundle, "BillingClient");
            String strJ = com.google.android.gms.internal.play_billing.zzc.j(bundle, "BillingClient");
            if (iB == 0) {
                Intent intent2 = new Intent(activity2, (Class<?>) ProxyBillingActivity.class);
                intent2.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                intent2.putExtra("billingClientTransactionId", j7);
                intent2.putExtra("wasServiceAutoReconnected", z2);
                activity2.startActivity(intent2);
                return m.i;
            }
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", zza.a(iB, "Unable to buy item, Error response code: "));
            BillingResult billingResultA2 = m.a(iB, strJ);
            try {
                if (bundle == null || (obj = bundle.get("LOG_REASON")) == null) {
                    zzjsVarA = zzjs.REASON_UNSPECIFIED;
                } else if (obj instanceof Integer) {
                    zzjsVarA = zzjs.a(((Integer) obj).intValue());
                } else {
                    com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                    zzjsVarA = zzjs.REASON_UNSPECIFIED;
                }
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                zzjsVarA = zzjs.REASON_UNSPECIFIED;
            }
            if (zzjsVarA == zzjs.REASON_UNSPECIFIED) {
                zzjsVarA = zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            }
            zzjs zzjsVar14 = zzjsVarA;
            try {
                if (bundle != null) {
                    try {
                        String string = bundle.getString("ADDITIONAL_LOG_DETAILS");
                        zzjsVar = zzjsVar14;
                        j5 = j7;
                        str2 = string;
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
                    }
                    j6 = j5;
                    M0(zzjsVar, 2, billingResultA2, str2, j6, z2);
                    A1(billingResultA2);
                    return billingResultA2;
                }
                M0(zzjsVar, 2, billingResultA2, str2, j6, z2);
                A1(billingResultA2);
                return billingResultA2;
            } catch (CancellationException e4) {
                e = e4;
                j4 = j6;
                z2 = z2;
                com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                zzjs zzjsVar1222 = zzjs.LAUNCH_BILLING_FLOW_TIMEOUT;
                BillingResult billingResult1122 = m.k;
                M0(zzjsVar1222, 2, billingResult1122, zzdc.zza(e), j4, z2);
                A1(billingResult1122);
                return billingResult1122;
            } catch (TimeoutException e5) {
                e = e5;
                j4 = j6;
                z2 = z2;
                com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                zzjs zzjsVar12222 = zzjs.LAUNCH_BILLING_FLOW_TIMEOUT;
                BillingResult billingResult11222 = m.k;
                M0(zzjsVar12222, 2, billingResult11222, zzdc.zza(e), j4, z2);
                A1(billingResult11222);
                return billingResult11222;
            } catch (Exception e6) {
                e = e6;
                j3 = j6;
                z2 = z2;
                com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                zzjs zzjsVar132 = zzjs.LAUNCH_BILLING_FLOW_EXCEPTION;
                BillingResult billingResult122 = m.j;
                M0(zzjsVar132, 2, billingResult122, zzdc.zza(e), j3, z2);
                A1(billingResult122);
                return billingResult122;
            }
            zzjsVar = zzjsVar14;
            j5 = j7;
            str2 = str;
            j6 = j5;
        } catch (CancellationException e7) {
            e = e7;
        } catch (TimeoutException e8) {
            e = e8;
            j4 = j2;
        } catch (Exception e9) {
            e = e9;
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void launchExternalLink(final Activity activity, final LaunchExternalLinkParams launchExternalLinkParams, final LaunchExternalLinkResponseListener launchExternalLinkResponseListener) {
        a aVar;
        if (activity == null) {
            kn.a("Please provide a valid activity.");
            return;
        }
        try {
            aVar = this;
        } catch (Exception e) {
            e = e;
            aVar = this;
        }
        try {
            aVar.a0(new Callable() { // from class: com.android.billingclient.api.zzau
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    a.j(this.zza, launchExternalLinkResponseListener, launchExternalLinkParams, activity);
                    return null;
                }
            }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzaw
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.Y0(launchExternalLinkResponseListener, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
                }
            }, H());
        } catch (Exception e2) {
            e = e2;
            aVar.Y0(launchExternalLinkResponseListener, aVar.K(), zzjs.SERVICE_CALL_EXCEPTION, e);
        }
    }

    public final boolean m1() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.b == 2 && this.i != null && this.j != null) {
                    z = true;
                }
            } finally {
            }
        }
        return z;
    }

    public final synchronized ExecutorService q() {
        try {
            if (this.L == null) {
                this.L = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.zzc.a, new zg4(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.L;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        if (r(new Callable() { // from class: com.android.billingclient.api.zzbh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.J1(this.zza, productDetailsResponseListener, queryProductDetailsParams);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbi
            @Override // java.lang.Runnable
            public final void run() {
                a.d0(this.zza, productDetailsResponseListener);
            }
        }, H(), q()) == null) {
            BillingResult billingResultK = K();
            I0(zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, 7, billingResultK);
            productDetailsResponseListener.onProductDetailsResponse(billingResultK, new QueryProductDetailsResult(zzca.q(), zzca.q()));
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void queryPurchasesAsync(QueryPurchasesParams queryPurchasesParams, final PurchasesResponseListener purchasesResponseListener) {
        if (r(new ah4(this, purchasesResponseListener, queryPurchasesParams.zza(), queryPurchasesParams.getIncludeSuspendedSubscriptions()), 30000L, new Runnable() { // from class: com.android.billingclient.api.zzac
            @Override // java.lang.Runnable
            public final void run() {
                a.u(this.zza, purchasesResponseListener);
            }
        }, H(), q()) == null) {
            BillingResult billingResultK = K();
            I0(zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, 9, billingResultK);
            purchasesResponseListener.onQueryPurchasesResponse(billingResultK, zzca.q());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public BillingResult showAlternativeBillingOnlyInformationDialog(final Activity activity, final AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener) {
        if (activity == null) {
            kn.a("Please provide a valid activity.");
            return null;
        }
        if (!k1(ph4.c())) {
            zzjs zzjsVar = zzjs.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = m.j;
            I0(zzjsVar, 16, billingResult);
            return billingResult;
        }
        if (!this.y) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current Play Store version doesn't support alternative billing only.");
            zzjs zzjsVar2 = zzjs.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED;
            BillingResult billingResult2 = m.D;
            I0(zzjsVar2, 16, billingResult2);
            return billingResult2;
        }
        Handler handler = this.e;
        final zzbr zzbrVar = new zzbr(this, handler, alternativeBillingOnlyInformationDialogListener);
        if (r(new Callable() { // from class: com.android.billingclient.api.zzah
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.g(this.zza, alternativeBillingOnlyInformationDialogListener, activity, zzbrVar);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzai
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.Z0(alternativeBillingOnlyInformationDialogListener, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, handler, q()) != null) {
            return m.i;
        }
        BillingResult billingResultK = K();
        I0(zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, 16, billingResultK);
        return billingResultK;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void showBillingProgramInformationDialog(final Activity activity, final BillingProgramInformationDialogParams billingProgramInformationDialogParams, final BillingProgramInformationDialogListener billingProgramInformationDialogListener) {
        a aVar;
        if (activity == null) {
            kn.a("Please provide a valid activity.");
            return;
        }
        try {
            aVar = this;
        } catch (Exception e) {
            e = e;
            aVar = this;
        }
        try {
            aVar.a0(new Callable() { // from class: com.android.billingclient.api.zzam
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    a.k(this.zza, billingProgramInformationDialogListener, billingProgramInformationDialogParams, activity);
                    return null;
                }
            }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzan
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.a1(billingProgramInformationDialogListener, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
                }
            }, H());
        } catch (Exception e2) {
            e = e2;
            aVar.a1(billingProgramInformationDialogListener, aVar.K(), zzjs.SERVICE_CALL_EXCEPTION, e);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public BillingResult showExternalOfferInformationDialog(final Activity activity, final ExternalOfferInformationDialogListener externalOfferInformationDialogListener) {
        if (activity == null) {
            kn.a("Please provide a valid activity.");
            return null;
        }
        if (!k1(ph4.c())) {
            zzjs zzjsVar = zzjs.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = m.j;
            I0(zzjsVar, 25, billingResult);
            return billingResult;
        }
        if (!this.z) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current Play Store version doesn't support external offer.");
            zzjs zzjsVar2 = zzjs.EXTERNAL_OFFER_NOT_SUPPORTED;
            BillingResult billingResult2 = m.u;
            I0(zzjsVar2, 25, billingResult2);
            return billingResult2;
        }
        Handler handler = this.e;
        final zzbs zzbsVar = new zzbs(this, handler, externalOfferInformationDialogListener);
        if (r(new Callable() { // from class: com.android.billingclient.api.zzbf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.m(this.zza, externalOfferInformationDialogListener, activity, zzbsVar);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbg
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.W0(externalOfferInformationDialogListener, m.k, zzjs.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, handler, q()) != null) {
            return m.i;
        }
        BillingResult billingResultK = K();
        I0(zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, 25, billingResultK);
        return billingResultK;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showInAppMessages(final Activity activity, InAppMessageParams inAppMessageParams, InAppMessageResponseListener inAppMessageResponseListener) {
        if (!k1(ph4.c())) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Service disconnected.");
            return m.j;
        }
        if (!this.q) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Current client doesn't support showing in-app messages.");
            return m.t;
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        IBinder windowToken = viewFindViewById.getWindowToken();
        if (windowToken == null) {
            com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Could not retrieve the window token from the activity instance.");
        }
        Rect rect = new Rect();
        viewFindViewById.getGlobalVisibleRect(rect);
        final Bundle bundle = new Bundle();
        fo.a(bundle, "KEY_WINDOW_TOKEN", windowToken);
        bundle.putInt("KEY_DIMEN_LEFT", rect.left);
        bundle.putInt("KEY_DIMEN_TOP", rect.top);
        bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
        bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
        bundle.putString("playBillingLibraryVersion", this.c);
        String str = this.d;
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putIntegerArrayList("KEY_CATEGORY_IDS", inAppMessageParams.a());
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("accountName", null);
        }
        Handler handler = this.e;
        final zzbq zzbqVar = new zzbq(this, handler, inAppMessageResponseListener);
        r(new Callable() { // from class: com.android.billingclient.api.zzbl
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a.L1(this.zza, bundle, activity, zzbqVar);
                return null;
            }
        }, 5000L, null, handler, q());
        return m.i;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void startConnection(BillingClientStateListener billingClientStateListener) {
        i1(billingClientStateListener, 0);
    }

    public final hh4 u1(QueryProductDetailsParams queryProductDetailsParams) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strZzb = queryProductDetailsParams.zzb();
        zzca zzcaVarZza = queryProductDetailsParams.zza();
        int size = zzcaVarZza.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 20;
            ArrayList arrayList3 = new ArrayList(zzcaVarZza.subList(i3, i4 > size ? size : i4));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i5 = 0; i5 < size2; i5++) {
                arrayList4.add(((QueryProductDetailsParams.Product) arrayList3.get(i5)).zza());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.c;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.a) {
                    zzarVar = this.i;
                }
                if (zzarVar == null) {
                    return I(m.j, zzjs.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                }
                boolean z = this.w && this.G.b();
                Q(queryProductDetailsParams);
                Q(queryProductDetailsParams);
                Q(queryProductDetailsParams);
                Q(queryProductDetailsParams);
                com.google.android.gms.internal.play_billing.zza zzaVarA = com.google.android.gms.internal.play_billing.zza.a(z, true, true, true, false, true);
                Bundle bundleR1 = zzarVar.r1(true != this.x ? 17 : 20, this.g.getPackageName(), strZzb, bundle, com.google.android.gms.internal.play_billing.zzc.g(str, this.d, arrayList3, null, null, zzaVarA, this.M.longValue()));
                if (bundleR1 == null) {
                    return I(m.B, zzjs.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                }
                if (!bundleR1.containsKey("DETAILS_LIST")) {
                    int iB = com.google.android.gms.internal.play_billing.zzc.b(bundleR1, "BillingClient");
                    String strJ = com.google.android.gms.internal.play_billing.zzc.j(bundleR1, "BillingClient");
                    return iB != 0 ? I(m.a(iB, strJ), zzjs.BILLING_RESULT_RECEIVED_FROM_PHONESKY, zza.a(iB, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : I(m.a(6, strJ), zzjs.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                }
                ArrayList<String> stringArrayList = bundleR1.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    return I(m.B, zzjs.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = stringArrayList.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    try {
                        ProductDetails productDetails = new ProductDetails(stringArrayList.get(i6));
                        com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Got product details: ".concat(productDetails.toString()));
                        arrayList5.add(productDetails);
                    } catch (JSONException e) {
                        return I(m.a(6, "Error trying to decode SkuDetails."), zzjs.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                    }
                }
                ArrayList<String> stringArrayList2 = bundleR1.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                new ArrayList();
                try {
                    ArrayList arrayList6 = new ArrayList();
                    if (stringArrayList2 != null) {
                        int size4 = stringArrayList2.size();
                        int i7 = 0;
                        while (i7 < size4) {
                            String str2 = stringArrayList2.get(i7);
                            i7++;
                            UnfetchedProduct unfetchedProduct = new UnfetchedProduct(str2);
                            com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Got unfetchedProduct: ".concat(unfetchedProduct.toString()));
                            arrayList6.add(unfetchedProduct);
                        }
                    } else {
                        int size5 = arrayList3.size();
                        int i8 = 0;
                        while (i8 < size5) {
                            Object obj = arrayList3.get(i8);
                            int i9 = i8 + 1;
                            QueryProductDetailsParams.Product product = (QueryProductDetailsParams.Product) obj;
                            int size6 = arrayList5.size();
                            int i10 = 0;
                            while (true) {
                                if (i10 >= size6) {
                                    i = size5;
                                    i2 = i9;
                                    arrayList6.add(new UnfetchedProduct(new JSONObject().put("productId", product.zza()).put("type", product.zzb()).put("statusCode", 0).toString()));
                                    break;
                                }
                                Object obj2 = arrayList5.get(i10);
                                i10++;
                                ProductDetails productDetails2 = (ProductDetails) obj2;
                                i = size5;
                                i2 = i9;
                                if (!product.zza().equals(productDetails2.getProductId()) || !product.zzb().equals(productDetails2.getProductType())) {
                                    size5 = i;
                                    i9 = i2;
                                }
                            }
                            size5 = i;
                            i8 = i2;
                        }
                    }
                    arrayList.addAll(arrayList5);
                    arrayList2.addAll(arrayList6);
                    i3 = i4;
                } catch (JSONException e2) {
                    return I(m.a(6, "Error trying to decode SkuDetails."), zzjs.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                }
            } catch (DeadObjectException e3) {
                return I(m.j, zzjs.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e3);
            } catch (Exception e4) {
                return I(m.h, zzjs.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e4);
            }
        }
        return new hh4(0, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, arrayList, arrayList2);
    }

    public final lh4 x1() {
        return this.h;
    }

    public a(String str, Context context, lh4 lh4Var, ExecutorService executorService, BillingClient.Builder builder) {
        this.a = new Object();
        this.b = 0;
        this.e = new Handler(Looper.getMainLooper());
        this.m = 0;
        this.J = zzcf.q();
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.M = lValueOf;
        this.N = com.google.android.gms.internal.play_billing.zzbf.a();
        this.c = "9.1.0";
        String strR = R();
        this.d = strR;
        this.g = context.getApplicationContext();
        zzke zzkeVarO = zzkg.O();
        zzkeVarO.G("9.1.0");
        if (strR != null) {
            zzkeVarO.H(strR);
        }
        zzkeVarO.z(this.g.getPackageName());
        zzkeVarO.v(lValueOf.longValue());
        zzkeVarO.F(builder.l);
        zzkeVarO.s(Build.VERSION.SDK_INT);
        zzkeVarO.y(926300087L);
        E0(zzkeVarO, context);
        try {
            zzkeVarO.t(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Error getting app version code.", th);
        }
        this.h = new qh4(this.g, (zzkg) zzkeVarO.j());
        this.g.getPackageName();
        this.H = builder.l;
    }

    public a(String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, lh4 lh4Var, ExecutorService executorService, BillingClient.Builder builder) {
        this.a = new Object();
        this.b = 0;
        this.e = new Handler(Looper.getMainLooper());
        this.m = 0;
        this.J = zzcf.q();
        this.M = Long.valueOf(new Random().nextLong());
        this.N = com.google.android.gms.internal.play_billing.zzbf.a();
        this.c = "9.1.0";
        this.d = R();
        b(context, purchasesUpdatedListener, pendingPurchasesParams, "9.1.0", null, builder);
    }

    public a(String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, lh4 lh4Var, ExecutorService executorService, BillingClient.Builder builder) {
        this.a = new Object();
        this.b = 0;
        this.e = new Handler(Looper.getMainLooper());
        this.m = 0;
        this.J = zzcf.q();
        this.M = Long.valueOf(new Random().nextLong());
        this.N = com.google.android.gms.internal.play_billing.zzbf.a();
        this.c = "9.1.0";
        this.d = R();
        a(context, purchasesUpdatedListener, pendingPurchasesParams, userChoiceBillingListener, developerProvidedBillingListener, "9.1.0", null, builder);
    }
}
