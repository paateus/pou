package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.android.billingclient.api.BillingClient;
import com.google.android.gms.internal.play_billing.zzjj;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjq;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzju;
import com.google.android.gms.internal.play_billing.zzjx;
import com.google.android.gms.internal.play_billing.zzle;
import com.google.android.gms.internal.play_billing.zzlg;
import com.google.android.gms.internal.play_billing.zzlk;
import com.google.android.gms.internal.play_billing.zzll;
import com.google.android.gms.internal.play_billing.zzln;
import defpackage.lh4;
import defpackage.ph4;
import defpackage.vh4;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c implements ServiceConnection {
    public final BillingClientStateListener a;
    public final com.google.android.gms.internal.play_billing.zzbn b;
    public final com.google.android.gms.internal.play_billing.zzbn c;
    public final int d;
    public final /* synthetic */ a e;

    public /* synthetic */ c(a aVar, BillingClientStateListener billingClientStateListener, int i, zzcm zzcmVar) {
        Objects.requireNonNull(aVar);
        this.e = aVar;
        this.b = com.google.android.gms.internal.play_billing.zzbn.c(aVar.N);
        this.c = com.google.android.gms.internal.play_billing.zzbn.c(aVar.N);
        this.a = billingClientStateListener;
        this.d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x017a A[EDGE_INSN: B:153:0x017a->B:78:0x017a BREAK  A[LOOP:0: B:30:0x00a7->B:75:0x0159], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object c(c cVar) throws InterruptedException {
        Bundle bundle;
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        int i;
        long j;
        long j2;
        a aVar = cVar.e;
        synchronized (aVar.a) {
            try {
                if (aVar.b != 3) {
                    int i2 = 0;
                    boolean z = true;
                    boolean z2 = aVar.b == 1;
                    if (TextUtils.isEmpty(null)) {
                        bundle = null;
                    } else {
                        bundle = new Bundle();
                        bundle.putString("accountName", null);
                        com.google.android.gms.internal.play_billing.zzc.c(bundle, aVar.c, aVar.d, aVar.M.longValue());
                    }
                    zzjs zzjsVar = zzjs.REASON_UNSPECIFIED;
                    synchronized (aVar.a) {
                        zzarVar = aVar.i;
                    }
                    a aVar2 = cVar.e;
                    if (zzarVar != null) {
                        String packageName = aVar2.g.getPackageName();
                        try {
                            if (zzarVar.t0(25, packageName, BillingClient.ProductType.INAPP) != 0) {
                                Bundle bundle2 = bundle;
                                boolean z3 = z2;
                                int i3 = 29;
                                int iT0 = 3;
                                int i4 = 29;
                                while (true) {
                                    if (i4 < 3) {
                                        i4 = 0;
                                        break;
                                    }
                                    try {
                                        com.google.android.gms.internal.play_billing.zzc.m("BillingClient", zza.a(i4, "trying subs apiVersion: "));
                                        iT0 = bundle2 == null ? zzarVar.t0(i4, packageName, BillingClient.ProductType.SUBS) : zzarVar.n1(i4, packageName, BillingClient.ProductType.SUBS, bundle2);
                                        if (iT0 == 0) {
                                            com.google.android.gms.internal.play_billing.zzc.m("BillingClient", zza.a(i4, "highestLevelSupportedForSubs: "));
                                            break;
                                        }
                                        i4--;
                                    } catch (Exception e) {
                                        cVar.t(e, z3);
                                        return null;
                                    }
                                }
                                a aVar3 = cVar.e;
                                aVar3.l = i4 >= 5;
                                if (i4 < 3) {
                                    z = false;
                                }
                                aVar3.k = z;
                                if (i4 < 3) {
                                    zzjsVar = zzjs.SUBSCRIPTIONS_NOT_SUPPORTED;
                                    com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "In-app billing API does not support subscription on this device.");
                                }
                                while (true) {
                                    if (i3 < 3) {
                                        break;
                                    }
                                    com.google.android.gms.internal.play_billing.zzc.m("BillingClient", zza.a(i3, "trying inapp apiVersion: "));
                                    iT0 = bundle2 == null ? zzarVar.t0(i3, packageName, BillingClient.ProductType.INAPP) : zzarVar.n1(i3, packageName, BillingClient.ProductType.INAPP, bundle2);
                                    if (iT0 == 0) {
                                        aVar3.m = i3;
                                        com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "mHighestLevelSupportedForInApp: " + aVar3.m);
                                        break;
                                    }
                                    i3--;
                                }
                                a.w0(aVar3, aVar3.m);
                                if (aVar3.m < 3) {
                                    zzjsVar = zzjs.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                                    com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                }
                                a.y0(aVar3, iT0);
                                if (iT0 == 0) {
                                    cVar.q(z3, 0);
                                    cVar.r(m.i);
                                    return null;
                                }
                                BillingResult billingResult = m.b;
                                cVar.p(billingResult, zzjsVar, null, z3, 0);
                                cVar.r(billingResult);
                                return null;
                            }
                            a aVar4 = cVar.e;
                            long jB = vh4.b(aVar4.g);
                            long jC = vh4.c(aVar4.g);
                            double dA = vh4.a(aVar4.g);
                            boolean z4 = z2;
                            long jD = vh4.d(aVar4.g);
                            Exception e2 = null;
                            while (true) {
                                long j3 = i2;
                                if (j3 > jB) {
                                    i = i2;
                                    break;
                                }
                                j = jC;
                                try {
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(z4);
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putString("callingPackage", aVar4.g.getPackageName());
                                        j2 = jD;
                                        try {
                                            com.google.android.gms.internal.play_billing.zzc.c(bundle3, aVar4.c, aVar4.d, aVar4.M.longValue());
                                            if (aVar4.G != null && aVar4.G.a()) {
                                                bundle3.putBoolean("enablePendingPurchases", true);
                                            }
                                            if (aVar4.G != null) {
                                                try {
                                                    if (aVar4.G.b()) {
                                                        try {
                                                            bundle3.putBoolean("enablePendingPurchaseForSubscriptions", true);
                                                        } catch (Exception e3) {
                                                            e2 = e3;
                                                            i = i2;
                                                            if (j3 != jB) {
                                                            }
                                                        }
                                                    }
                                                    i = i2;
                                                    try {
                                                        try {
                                                        } catch (Exception e4) {
                                                            e2 = e4;
                                                            if (j3 != jB) {
                                                                cVar.s(e2, z4, i);
                                                                return null;
                                                            }
                                                            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Transient error during initialize(), retrying in " + j + "ms", e2);
                                                            try {
                                                                Thread.sleep(j);
                                                                long j4 = j2;
                                                                i2 = i + 1;
                                                                jC = (long) Math.min(j * dA, j4);
                                                                jD = j4;
                                                                zzarVar = zzarVar;
                                                            } catch (InterruptedException e5) {
                                                                Thread.currentThread().interrupt();
                                                                cVar.s(e5, z4, i);
                                                                return null;
                                                            }
                                                        }
                                                        try {
                                                            zzarVar.S0(25, aVar4.g.getPackageName(), bundle3, new h(aVar4, cVar, boolValueOf, i, null));
                                                            return null;
                                                        } catch (Exception e6) {
                                                            e2 = e6;
                                                            if (j3 != jB) {
                                                            }
                                                        }
                                                    } catch (SecurityException e7) {
                                                        e = e7;
                                                        cVar.s(e, z4, i);
                                                        return null;
                                                    }
                                                } catch (Exception e8) {
                                                    e2 = e8;
                                                    i = i2;
                                                    if (j3 != jB) {
                                                    }
                                                }
                                            }
                                        } catch (Exception e9) {
                                            e2 = e9;
                                            i = i2;
                                        }
                                    } catch (Exception e10) {
                                        e2 = e10;
                                        i = i2;
                                        j2 = jD;
                                    }
                                } catch (SecurityException e11) {
                                    e = e11;
                                    i = i2;
                                }
                                long j42 = j2;
                                i2 = i + 1;
                                jC = (long) Math.min(j * dA, j42);
                                jD = j42;
                                zzarVar = zzarVar;
                            }
                            cVar.s(e2, z4, i);
                            return null;
                        } catch (Exception e12) {
                            cVar.t(e12, z2);
                            return null;
                        }
                    }
                    aVar2.g1(0);
                    int i5 = cVar.d;
                    zzjs zzjsVar2 = zzjs.SERVICE_RESET_TO_NULL;
                    BillingResult billingResult2 = m.j;
                    aVar2.f1(zzjsVar2, billingResult2, i5);
                    cVar.r(billingResult2);
                }
            } finally {
            }
        }
        return null;
    }

    public static /* synthetic */ void d(c cVar) {
        a aVar = cVar.e;
        aVar.g1(0);
        zzjs zzjsVar = zzjs.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = m.k;
        aVar.f1(zzjsVar, billingResult, cVar.d);
        cVar.r(billingResult);
    }

    public final void m() {
        synchronized (this.e.a) {
            com.google.android.gms.internal.play_billing.zzbn zzbnVar = this.b;
            zzbnVar.d();
            zzbnVar.e();
        }
    }

    public final boolean n() {
        return this.d > 0;
    }

    public final Long o(boolean z) {
        a aVar = this.e;
        try {
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception getting connection establishment duration.", th);
        }
        if (z) {
            synchronized (aVar.a) {
                try {
                    com.google.android.gms.internal.play_billing.zzbn zzbnVar = this.b;
                    if (!zzbnVar.g()) {
                        return null;
                    }
                    zzbnVar.f();
                    return Long.valueOf(zzbnVar.a(TimeUnit.MILLISECONDS));
                } finally {
                }
            }
        }
        synchronized (aVar.a) {
            try {
                com.google.android.gms.internal.play_billing.zzbn zzbnVar2 = this.c;
                if (!zzbnVar2.g()) {
                    return null;
                }
                zzbnVar2.f();
                return Long.valueOf(zzbnVar2.a(TimeUnit.MILLISECONDS));
            } finally {
            }
        }
        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception getting connection establishment duration.", th);
        return null;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Billing service died.");
        try {
            a aVar = this.e;
            if (a.C0(aVar)) {
                lh4 lh4Var = aVar.h;
                zzjj zzjjVarH = zzjl.H();
                zzjjVarH.y(6);
                zzjq zzjqVarF = zzju.F();
                zzjqVarF.x(zzjs.BINDING_DIED);
                zzjjVarH.t(zzjqVarF);
                zzll zzllVarE = zzln.E();
                int i = this.d;
                zzllVarE.s(i > 0);
                zzllVarE.t(i);
                zzjjVarH.x(zzllVarE);
                lh4Var.l((zzjl) zzjjVarH.j());
            } else {
                aVar.h.d(zzjx.F());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
        a aVar2 = this.e;
        synchronized (aVar2.a) {
            if (aVar2.b != 3 && aVar2.b != 0) {
                aVar2.g1(0);
                aVar2.j1();
                try {
                    this.a.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.zzc.m("BillingClient", "Billing service connected.");
        a aVar = this.e;
        synchronized (aVar.a) {
            try {
                if (aVar.b == 3) {
                    return;
                }
                aVar.i = com.google.android.gms.internal.play_billing.zzaq.L1(iBinder);
                if (a.r(new Callable() { // from class: com.android.billingclient.api.zzbx
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws InterruptedException {
                        c.c(this.zza);
                        return null;
                    }
                }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzby
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.d(this.zza);
                    }
                }, aVar.H(), aVar.q()) == null) {
                    int i = this.d;
                    BillingResult billingResultK = aVar.K();
                    aVar.f1(zzjs.MISSING_RESULT_FROM_EXECUTE_ASYNC, billingResultK, i);
                    r(billingResultK);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zzc.n("BillingClient", "Billing service disconnected.");
        try {
            a aVar = this.e;
            if (a.C0(aVar)) {
                lh4 lh4Var = aVar.h;
                zzjj zzjjVarH = zzjl.H();
                zzjjVarH.y(6);
                zzjq zzjqVarF = zzju.F();
                zzjqVarF.x(zzjs.SERVICE_DISCONNECTED);
                zzjjVarH.t(zzjqVarF);
                zzll zzllVarE = zzln.E();
                int i = this.d;
                zzllVarE.s(i > 0);
                zzllVarE.t(i);
                zzjjVarH.x(zzllVarE);
                lh4Var.l((zzjl) zzjjVarH.j());
            } else {
                aVar.h.h(zzlk.F());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
        a aVar2 = this.e;
        synchronized (aVar2.a) {
            try {
                if (ph4.i()) {
                    if (aVar2.b != 3 && aVar2.b != 0) {
                        com.google.android.gms.internal.play_billing.zzbn zzbnVar = this.c;
                        zzbnVar.d();
                        zzbnVar.e();
                    }
                    return;
                }
                com.google.android.gms.internal.play_billing.zzbn zzbnVar2 = this.c;
                zzbnVar2.d();
                zzbnVar2.e();
                if (aVar2.b == 3) {
                    return;
                }
                aVar2.g1(0);
                try {
                    this.a.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            } finally {
            }
        }
    }

    public final void p(BillingResult billingResult, zzjs zzjsVar, String str, boolean z, int i) {
        try {
            zzjq zzjqVarF = zzju.F();
            zzjqVarF.y(billingResult.getResponseCode());
            zzjqVarF.t(billingResult.getDebugMessage());
            zzjqVarF.x(zzjsVar);
            zzjqVarF.u(i);
            if (str != null) {
                zzjqVarF.s(str);
            }
            Long lO = o(z);
            if (!z) {
                zzle zzleVarE = zzlg.E();
                zzleVarE.s(zzjqVarF);
                if (lO != null) {
                    zzleVarE.t(lO.longValue());
                }
                this.e.h.a((zzlg) zzleVarE.j());
                return;
            }
            zzll zzllVarE = zzln.E();
            int i2 = this.d;
            zzllVarE.s(i2 > 0);
            zzllVarE.t(i2);
            zzllVarE.v(i);
            if (lO != null) {
                zzllVarE.u(lO.longValue());
            }
            a aVar = this.e;
            zzjj zzjjVarH = zzjl.H();
            zzjjVarH.t(zzjqVarF);
            zzjjVarH.y(6);
            zzjjVarH.x(zzllVarE);
            aVar.c1((zzjl) zzjjVarH.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    public final void q(boolean z, int i) {
        try {
            Long lO = o(z);
            if (!z) {
                zzle zzleVarE = zzlg.E();
                zzjq zzjqVarF = zzju.F();
                zzjqVarF.y(0);
                zzjqVarF.u(i);
                zzleVarE.s(zzjqVarF);
                if (lO != null) {
                    zzleVarE.t(lO.longValue());
                }
                this.e.h.a((zzlg) zzleVarE.j());
                return;
            }
            zzjn zzjnVarF = zzjp.F();
            zzjnVarF.x(6);
            zzll zzllVarE = zzln.E();
            int i2 = this.d;
            zzllVarE.s(i2 > 0);
            zzllVarE.t(i2);
            zzllVarE.v(i);
            if (lO != null) {
                zzllVarE.u(lO.longValue());
            }
            a aVar = this.e;
            zzjnVarF.v(zzllVarE);
            aVar.e1((zzjp) zzjnVarF.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Unable to log.", th);
        }
    }

    public final void r(BillingResult billingResult) {
        a aVar = this.e;
        synchronized (aVar.a) {
            try {
                if (aVar.b == 3) {
                    return;
                }
                try {
                    this.a.onBillingSetupFinished(billingResult);
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void s(Exception exc, boolean z, int i) {
        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception while invoking initialize AIDL method", exc);
        zzjs zzjsVar = exc instanceof DeadObjectException ? zzjs.INITIALIZE_DEAD_OBJECT_EXCEPTION : exc instanceof RemoteException ? zzjs.INITIALIZE_REMOTE_EXCEPTION : exc instanceof SecurityException ? zzjs.INITIALIZE_SECURITY_EXCEPTION : zzjs.INITIALIZE_SERVICE_CALL_EXCEPTION;
        String strZza = zzdc.zza(exc);
        this.e.g1(0);
        p(a.z1(exc), zzjsVar, strZza, z, i);
        r(a.z1(exc));
    }

    public final void t(Exception exc, boolean z) {
        com.google.android.gms.internal.play_billing.zzc.o("BillingClient", "Exception while checking if billing is supported; try to reconnect", exc);
        zzjs zzjsVar = exc instanceof DeadObjectException ? zzjs.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION : exc instanceof RemoteException ? zzjs.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION : exc instanceof SecurityException ? zzjs.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : zzjs.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
        String strZza = zzjsVar.equals(zzjs.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? zzdc.zza(exc) : null;
        this.e.g1(0);
        p(a.z1(exc), zzjsVar, strZza, z, 0);
        r(a.z1(exc));
    }
}
