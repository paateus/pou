package com.vungle.ads.internal.ui;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import com.vungle.ads.AdCantPlayWithoutWebView;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.ConcurrentPlaybackUnsupported;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.model.s3;
import com.vungle.ads.internal.presenter.f0;
import com.vungle.ads.internal.presenter.z;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.u0;
import com.vungle.ads.internal.ui.l;
import defpackage.bw3;
import defpackage.i81;
import defpackage.j03;
import defpackage.k81;
import defpackage.l32;
import defpackage.n32;
import defpackage.vz0;
import defpackage.xx2;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class l extends Activity {
    public static volatile u0 h;
    public static volatile com.vungle.ads.internal.presenter.a i;
    public com.vungle.ads.internal.presenter.r a;
    public s3 b;
    public Object c;
    public com.vungle.ads.internal.util.s e;
    public final com.vungle.ads.internal.util.w d = new com.vungle.ads.internal.util.w();
    public final b f = new b(this);
    public final AtomicBoolean g = new AtomicBoolean(false);

    static {
        new a();
    }

    public static final e83 a(l lVar, View view, e83 e83Var) {
        lVar.getClass();
        view.getClass();
        e83Var.getClass();
        if (!lVar.g.get()) {
            hz0 hz0VarF = e83Var.f(l.e() | l.a());
            hz0VarF.getClass();
            view.setPadding(hz0VarF.a, hz0VarF.b, hz0VarF.c, hz0VarF.d);
        }
        return e83Var;
    }

    public static final void b(l lVar) {
        lVar.getClass();
        com.vungle.ads.internal.presenter.r rVar = lVar.a;
        if (rVar != null) {
            rVar.d();
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) throws Throwable {
        super.onActivityResult(i2, i3, intent);
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("AdActivity", new c(i2, i3, intent));
        if (i2 == 10001) {
            this.g.set(false);
            com.vungle.ads.internal.presenter.r rVar = this.a;
            if (rVar != null) {
                String str = "onActivityResultCode=" + i3;
                i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
                i2Var.c = 3L;
                AnalyticsClient.INSTANCE.a(i2Var, rVar.b(), str);
            }
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            rVar.d();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        try {
            super.onConfigurationChanged(configuration);
            int i2 = configuration.orientation;
            if (i2 == 2) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdActivity", "landscape");
            } else if (i2 == 1) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdActivity", "portrait");
            }
            com.vungle.ads.internal.presenter.r rVar = this.a;
            if (rVar != null) {
                rVar.g();
            }
        } catch (Exception e) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onConfigurationChanged: ");
            sbA.append(e.getLocalizedMessage());
            com.vungle.ads.internal.util.t.b("AdActivity", sbA.toString());
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String watermark$vungle_ads_release;
        View decorView;
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(16777216, 16777216);
        u0 u0Var = h;
        com.vungle.ads.internal.presenter.a aVar = i;
        if (u0Var == null) {
            Intent intent = getIntent();
            intent.getClass();
            String strB = a.b(intent);
            if (strB == null) {
                strB = "";
            }
            if (aVar != null) {
                aVar.a(new AdNotLoadedCantPlay("Can not play fullscreen ad. placement=" + strB + " pendingData is null").setLogEntry$vungle_ads_release(this.e).logError$vungle_ads_release(), strB);
            }
            finish();
            return;
        }
        i0 i0VarA = u0Var.a();
        j3 j3VarB = u0Var.b();
        z zVarC = u0Var.c();
        this.e = i0VarA.q();
        try {
            com.vungle.ads.internal.ui.view.j jVar = new com.vungle.ads.internal.ui.view.j(this, i0VarA.h());
            z73.b(getWindow(), false);
            long j = getIntent().getBooleanExtra("ad_invisible_logged", false) ? 3L : 2L;
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
            i2Var.a(Long.valueOf(j));
            AnalyticsClient.a(analyticsClient, i2Var, this.e, 4);
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("AdActivity", "Log metric AD_VISIBILITY: " + j);
            k81 k81Var = k81.a;
            g81 g81VarB = i81.b(k81Var, new d(this));
            Intent intent2 = getIntent();
            intent2.getClass();
            String strA = a.a(intent2);
            FrameLayout frameLayout = null;
            s3 s3Var = strA != null ? new s3(strA) : null;
            this.b = s3Var;
            if (s3Var != null) {
                ((com.vungle.ads.internal.signals.j) g81VarB.getValue()).a(s3Var);
            }
            jVar.setCloseDelegate(new h(this, g81VarB));
            jVar.setOnViewTouchListener(new i(this));
            jVar.setOrientationDelegate(new j(this));
            g81 g81VarB2 = i81.b(k81Var, new e(this));
            g81 g81VarB3 = i81.b(k81Var, new f(this));
            com.vungle.ads.internal.executor.j jVarF = ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) g81VarB2.getValue())).f();
            ReentrantLock reentrantLock = f0.a;
            x xVarA = f0.a(i0VarA, j3VarB, jVarF, (com.vungle.ads.internal.platform.f) g81VarB3.getValue());
            com.vungle.ads.internal.omsdk.d dVar = (com.vungle.ads.internal.omsdk.d) i81.b(k81Var, new g(this)).getValue();
            boolean z2 = i0VarA.z();
            dVar.getClass();
            com.vungle.ads.internal.omsdk.e eVarA = com.vungle.ads.internal.omsdk.d.a(z2);
            com.vungle.ads.internal.executor.j jVarD = ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) g81VarB2.getValue())).d();
            xVarA.a(eVarA);
            this.d.a(xVarA);
            com.vungle.ads.internal.presenter.r rVar = new com.vungle.ads.internal.presenter.r(jVar, i0VarA, j3VarB, xVarA, jVarD, eVarA, (com.vungle.ads.internal.platform.f) g81VarB3.getValue());
            rVar.a(aVar);
            rVar.a(zVarC);
            rVar.a(new k(this));
            rVar.h();
            setContentView(jVar, jVar.getLayoutParams());
            try {
                l32.a aVar2 = l32.b;
                getWindow().getDecorView().setBackgroundColor(-16777216);
                l32.b(j03.a);
            } catch (Throwable th) {
                l32.a aVar3 = l32.b;
                l32.b(n32.a(th));
            }
            j33.Z(jVar, new gm1() { // from class: dw3
                public final e83 a(View view, e83 e83Var) {
                    return l.a(this.a, view, e83Var);
                }
            });
            b93 b93VarA = z73.a(getWindow(), getWindow().getDecorView());
            b93VarA.getClass();
            b93VarA.b(2);
            b93VarA.a(l.e());
            AdConfig adConfigJ = i0VarA.j();
            if (adConfigJ != null && (watermark$vungle_ads_release = adConfigJ.getWatermark$vungle_ads_release()) != null) {
                Window window = getWindow();
                if (window != null && (decorView = window.getDecorView()) != null) {
                    frameLayout = (FrameLayout) decorView.findViewById(R.id.content);
                }
                if (frameLayout != null) {
                    y yVar = new y(this, watermark$vungle_ads_release);
                    frameLayout.addView(yVar);
                    yVar.bringToFront();
                }
            }
            this.a = rVar;
            if (Build.VERSION.SDK_INT >= 33) {
                a();
            }
            com.vungle.ads.internal.util.d dVar2 = com.vungle.ads.internal.util.d.f;
            com.vungle.ads.internal.util.a.a(this.f);
            try {
                l32.b(registerReceiver(this.d, new IntentFilter("android.media.RINGER_MODE_CHANGED")));
            } catch (Throwable th2) {
                l32.a aVar4 = l32.b;
                l32.b(n32.a(th2));
            }
        } catch (InstantiationException e) {
            if (aVar != null) {
                aVar.a(new AdCantPlayWithoutWebView(e.getMessage()).setLogEntry$vungle_ads_release(this.e).logError$vungle_ads_release(), j3VarB.b());
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object obj = this.c;
            OnBackInvokedCallback onBackInvokedCallbackA = bw3.a(obj) ? oh.a(obj) : null;
            if (onBackInvokedCallbackA != null) {
                qh.a(rh.a(this), onBackInvokedCallbackA);
            }
            this.c = null;
        }
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            rVar.a((isChangingConfigurations() ? 1 : 0) | 2);
        }
        com.vungle.ads.internal.presenter.r rVar2 = this.a;
        if (rVar2 != null) {
            rVar2.a((k) null);
        }
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        com.vungle.ads.internal.util.a.b(this.f);
        try {
            l32.a aVar = l32.b;
            unregisterReceiver(this.d);
            l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
        this.a = null;
        i = null;
        h = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Intent intent2 = getIntent();
        intent2.getClass();
        lo1 lo1VarA = xx2.a(a.b(intent2), a.b(intent));
        String str = (String) lo1VarA.a();
        String str2 = (String) lo1VarA.b();
        Intent intent3 = getIntent();
        intent3.getClass();
        lo1 lo1VarA2 = xx2.a(a.a(intent3), a.a(intent));
        String str3 = (String) lo1VarA2.a();
        String str4 = (String) lo1VarA2.b();
        if ((str == null || str2 == null || vz0.a(str, str2)) && (str3 == null || str4 == null || vz0.a(str3, str4))) {
            return;
        }
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("AdActivity", "Tried to play another placement " + str2 + " while playing " + str);
        VungleError vungleErrorLogError$vungle_ads_release = new ConcurrentPlaybackUnsupported("Trying to show " + str2 + " but " + str + " is already showing").setLogEntry$vungle_ads_release(this.e).logError$vungle_ads_release();
        com.vungle.ads.internal.presenter.a aVar = i;
        if (aVar != null) {
            aVar.a(vungleErrorLogError$vungle_ads_release, str2);
        }
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onConcurrentPlaybackError: ");
        sbA.append(vungleErrorLogError$vungle_ads_release.getLocalizedMessage());
        com.vungle.ads.internal.util.t.b("AdActivity", sbA.toString());
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("MRAIDPresenter", "stop()");
            rVar.a.b();
            rVar.d.b(false);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        com.vungle.ads.internal.presenter.r rVar = this.a;
        if (rVar != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("MRAIDPresenter", "start()");
            rVar.a.d();
            rVar.d.b(true);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            b93 b93VarA = z73.a(getWindow(), getWindow().getDecorView());
            b93VarA.getClass();
            b93VarA.b(2);
            b93VarA.a(l.e());
        }
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i2) {
        super.setRequestedOrientation(i2);
    }

    public static final com.vungle.ads.internal.signals.j a(g81 g81Var) {
        return (com.vungle.ads.internal.signals.j) g81Var.getValue();
    }

    public final void a() {
        OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: cw3
            @Override // android.window.OnBackInvokedCallback
            public final void onBackInvoked() {
                l.b(this.a);
            }
        };
        this.c = onBackInvokedCallback;
        sh.a(rh.a(this), 0, onBackInvokedCallback);
    }
}
