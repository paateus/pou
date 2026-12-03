package com.vungle.ads.internal.platform;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.vungle.ads.internal.model.f0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.l32;
import defpackage.n32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class g {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059 A[PHI: r2
      0x0059: PHI (r2v2 int) = (r2v1 int), (r2v0 int) binds: [B:26:0x0063, B:21:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(WebView webView, f0 f0Var) {
        Boolean boolB;
        Boolean boolA;
        webView.getClass();
        WebSettings settings = webView.getSettings();
        settings.getClass();
        int i = 0;
        settings.setBuiltInZoomControls(false);
        int i2 = 1;
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSaveFormData(true);
        settings.setUseWideViewPort(false);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs((f0Var == null || (boolA = f0Var.a()) == null) ? false : boolA.booleanValue());
        settings.setAllowUniversalAccessFromFileURLs((f0Var == null || (boolB = f0Var.b()) == null) ? false : boolB.booleanValue());
        webView.setVisibility(4);
        settings.setMediaPlaybackRequiresUserGesture(false);
        Integer numC = f0Var != null ? f0Var.c() : null;
        if (numC != null && numC.intValue() == 1) {
            i = i2;
        } else if (numC != null) {
            i2 = 2;
            if (numC.intValue() == 2) {
            }
        }
        webView.setLayerType(i, null);
    }

    public static void a(Context context, k00 k00Var) {
        Object objB;
        context.getClass();
        k00Var.getClass();
        try {
            l32.a aVar = l32.b;
            objB = l32.b(WebSettings.getDefaultUserAgent(context));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.h(objB)) {
            k00Var.accept((String) objB);
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z = u.a;
            t.a("WebViewUtil", "Failed to get user agent", thE);
            k00Var.accept((Object) null);
        }
    }
}
