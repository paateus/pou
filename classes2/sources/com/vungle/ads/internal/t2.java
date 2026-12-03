package com.vungle.ads.internal;

import android.content.Context;
import android.os.Handler;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.InvalidAppId;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.t2;
import com.vungle.ads.internal.util.PathProvider;
import defpackage.es2;
import defpackage.i81;
import defpackage.k81;
import defpackage.tv;
import defpackage.uv;
import defpackage.v21;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class t2 {
    public AtomicBoolean a = new AtomicBoolean(false);
    public AtomicBoolean b = new AtomicBoolean(false);
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public final j2 d = new j2(Sdk.SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.List] */
    public static final void a(t2 t2Var, Context context, String str, g81 g81Var) {
        boolean z;
        ?? L;
        t2Var.getClass();
        context.getClass();
        str.getClass();
        g81Var.getClass();
        t2Var.getClass();
        int i = 0;
        boolean z2 = m10.a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        boolean z3 = m10.a(context, "android.permission.INTERNET") == 0;
        if (!z2 || !z3) {
            boolean z4 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.b("VungleInitializer", "Network permissions not granted");
            Handler handler = com.vungle.ads.internal.util.y.a;
            com.vungle.ads.internal.util.y.a(new q2(t2Var));
            return;
        }
        PrivacyManager.INSTANCE.a(context);
        ((VungleApiClient) g81Var.getValue()).c(str);
        try {
            k81 k81Var = k81.a;
            g81 g81VarB = i81.b(k81Var, new k2(context));
            ConfigManager configManager = ConfigManager.INSTANCE;
            FilePreferences filePreferences = (FilePreferences) g81VarB.getValue();
            configManager.getClass();
            com.vungle.ads.internal.model.w2 w2VarA = ConfigManager.a(filePreferences, str);
            if (w2VarA != null) {
                configManager.a(context, w2VarA, p0.INIT_CACHED, null);
                ConfigManager.c();
                z = true;
            } else {
                z = false;
            }
            File[] fileArrListFiles = ((PathProvider) i81.b(k81Var, new l2(context)).getValue()).getVmDir().listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.isDirectory()) {
                        arrayList.add(file);
                    }
                }
                L = new ArrayList(uv.w(arrayList, 10));
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    L.add(((File) obj).getName());
                }
            } else {
                L = tv.l();
            }
            g81 g81VarB2 = i81.b(k81.a, new m2(context));
            boolean z5 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("VungleInitializer", "Running cleanup jobs.");
            ((com.vungle.ads.internal.task.r) ((com.vungle.ads.internal.task.g) g81VarB2.getValue())).a(com.vungle.ads.internal.task.a.a(null, L, 1));
            t2Var.a.set(true);
            t2Var.b();
            a(context);
            if (z) {
                return;
            }
            ConfigManager configManager2 = ConfigManager.INSTANCE;
            n2 n2Var = new n2(t2Var, context);
            configManager2.getClass();
            ConfigManager.a(context, n2Var);
        } catch (Throwable th) {
            boolean z6 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("VungleInitializer", "Cannot get config", th);
        }
    }

    public final void b() throws Throwable {
        this.b.set(false);
        this.d.a(Sdk.SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);
        this.d.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.d, (com.vungle.ads.internal.util.s) null, 6);
        boolean z = com.vungle.ads.internal.util.u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onSuccess ");
        sbA.append(Thread.currentThread().getId());
        com.vungle.ads.internal.util.t.a("VungleInitializer", sbA.toString());
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new s2(this));
    }

    public final void a(final Context context, final String str, InitializationListener initializationListener) throws Throwable {
        str.getClass();
        context.getClass();
        initializationListener.getClass();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, new i2(Sdk.SDKMetric.SDKMetricType.SDK_INIT_API), (com.vungle.ads.internal.util.s) null, 6);
        this.d.e();
        this.c.add(initializationListener);
        if (!es2.f0(str)) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '.') {
                }
            }
            if (com.vungle.ads.internal.util.z.a()) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.b("VungleInitializer", "Init: SDK is supported only for API versions 25 and above.");
                a(new SdkVersionTooLow("Init: SDK is supported only for API versions 25 and above.").logError$vungle_ads_release());
                return;
            }
            ConfigManager.INSTANCE.getClass();
            ConfigManager.b(str);
            if (this.a.get()) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("VungleInitializer", "init already complete");
                b();
                return;
            } else if (this.b.getAndSet(true)) {
                boolean z3 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("VungleInitializer", "init already in progress");
                return;
            } else {
                k81 k81Var = k81.a;
                g81 g81VarB = i81.b(k81Var, new o2(context));
                final g81 g81VarB2 = i81.b(k81Var, new p2(context));
                ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) g81VarB.getValue())).b().a(new Runnable() { // from class: f84
                    @Override // java.lang.Runnable
                    public final void run() {
                        t2.a(this.a, context, str, g81VarB2);
                    }
                }, new Runnable() { // from class: g84
                    @Override // java.lang.Runnable
                    public final void run() {
                        t2.a(this.a);
                    }
                });
                return;
            }
        }
        a(new InvalidAppId("App id invalid: " + str + ", package name: " + context.getPackageName()).logError$vungle_ads_release());
    }

    public static final void a(t2 t2Var) {
        t2Var.getClass();
        t2Var.a(new OutOfMemory("Config: Out of Memory").logError$vungle_ads_release());
    }

    public final void a(VungleError vungleError) {
        this.b.set(false);
        String localizedMessage = vungleError.getLocalizedMessage();
        if (localizedMessage == null) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Exception code is ");
            sbA.append(vungleError.getCode());
            localizedMessage = sbA.toString();
        }
        this.d.a(Sdk.SDKMetric.SDKMetricType.INIT_TO_FAIL_CALLBACK_DURATION_MS);
        this.d.d();
        AnalyticsClient.INSTANCE.a(this.d, (com.vungle.ads.internal.util.s) null, localizedMessage);
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new r2(this, vungleError));
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("VungleInitializer", localizedMessage);
    }

    public final void a() {
        q1 q1Var = ServiceLocator.d;
        ServiceLocator serviceLocator = ServiceLocator.INSTANCE;
        if (serviceLocator != null && serviceLocator.c()) {
            ((com.vungle.ads.internal.downloader.t) serviceLocator.getService(com.vungle.ads.internal.downloader.t.class)).a();
        }
        synchronized (q1Var) {
            ServiceLocator.INSTANCE = null;
        }
        v21 v21Var = VungleApiClient.n;
        com.vungle.ads.internal.network.f0.a = com.vungle.ads.internal.network.f0.a();
        com.vungle.ads.internal.presenter.f0.c.set(false);
        ConfigManager.INSTANCE.a();
        this.a.set(false);
        this.b.set(false);
        this.c.clear();
    }

    public static void a(Context context) {
        context.getClass();
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.q()) {
            com.vungle.ads.internal.presenter.f0.a(context);
        }
    }

    public final void a(String str, String str2) {
        String str3;
        str.getClass();
        str2.getClass();
        if (es2.f0(str)) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.b("VungleInitializer", "integrationName is empty");
            return;
        }
        String strD = com.vungle.ads.internal.network.f0.d();
        if (es2.f0(str2)) {
            str3 = "";
        } else {
            str3 = "/" + str2;
        }
        String strA = com.iab.omid.library.vungle.d.a(str, str3);
        if (es2.R(strD, strA, false, 2, null)) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("VungleInitializer", "Wrapper info already set");
            return;
        }
        com.vungle.ads.internal.network.f0.c(strD + ';' + strA);
        if (this.a.get()) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("VungleInitializer", "VUNGLE WARNING: SDK already initialized, you should've set wrapper info before");
        }
    }
}
