package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.webkit.WebView;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.i81;
import defpackage.j03;
import defpackage.k81;
import defpackage.l32;
import defpackage.lm0;
import defpackage.n32;
import defpackage.t71;
import defpackage.vz0;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class d0 extends t71 implements lm0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ i0 b;
    public final /* synthetic */ j3 c;
    public final /* synthetic */ com.vungle.ads.internal.load.f d;
    public final /* synthetic */ Long e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ com.vungle.ads.internal.model.f0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Context context, i0 i0Var, j3 j3Var, com.vungle.ads.internal.load.f fVar, Long l, String str, String str2, com.vungle.ads.internal.model.f0 f0Var) {
        super(0);
        this.a = context;
        this.b = i0Var;
        this.c = j3Var;
        this.d = fVar;
        this.e = l;
        this.f = str;
        this.g = str2;
        this.h = f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0073  */
    @Override // defpackage.lm0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() throws Throwable {
        Object objB;
        ReentrantLock reentrantLock = f0.a;
        Context context = this.a;
        i0 i0Var = this.b;
        j3 j3Var = this.c;
        com.vungle.ads.internal.load.f fVar = this.d;
        Long l = this.e;
        String str = this.f;
        String str2 = this.g;
        com.vungle.ads.internal.model.f0 f0Var = this.h;
        try {
            l32.a aVar = l32.b;
            WebView webView = new WebView(context.getApplicationContext());
            com.vungle.ads.internal.platform.g.a(webView, f0Var);
            k81 k81Var = k81.a;
            com.vungle.ads.internal.ui.x xVar = new com.vungle.ads.internal.ui.x(i0Var, j3Var, ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) i81.b(k81Var, new b0(context)).getValue())).f(), (com.vungle.ads.internal.platform.f) i81.b(k81Var, new c0(context)).getValue(), fVar, l);
            ConfigManager.INSTANCE.getClass();
            if (ConfigManager.m()) {
                PrivacyManager.INSTANCE.getClass();
                boolean z = vz0.a("unknown", PrivacyManager.b());
                xVar.a(z, ConfigManager.l(), ConfigManager.k(), ConfigManager.i(), ConfigManager.j());
                webView.setWebViewClient(xVar);
                webView.loadUrl(str);
                f0.b.put(String.valueOf(str2), new a0(xVar, webView));
                AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.CONCURRENT_CACHED_WEBVIEW_COUNT, f0.b.size(), i0Var.q(), null, 8);
                boolean z2 = com.vungle.ads.internal.util.u.a;
                objB = l32.b(Integer.valueOf(com.vungle.ads.internal.util.t.a("WebViewManager", "Preload complete. Cache size: " + f0.b.size())));
            }
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        com.vungle.ads.internal.load.f fVar2 = this.d;
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("WebViewManager", "Preload webview failed", thE);
            fVar2.b();
        }
        return j03.a;
    }
}
