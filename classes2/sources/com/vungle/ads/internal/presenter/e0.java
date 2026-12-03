package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.webkit.WebView;
import defpackage.j03;
import defpackage.l32;
import defpackage.lm0;
import defpackage.n32;
import defpackage.t71;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class e0 extends t71 implements lm0 {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context) {
        super(0);
        this.a = context;
    }

    @Override // defpackage.lm0
    public final Object invoke() {
        Object objB;
        ReentrantLock reentrantLock = f0.a;
        Context context = this.a;
        try {
            l32.a aVar = l32.b;
            new WebView(context).loadData("<html><head></head><body></body></html>", "text/html", "UTF-8");
            boolean z = com.vungle.ads.internal.util.u.a;
            objB = l32.b(Integer.valueOf(com.vungle.ads.internal.util.t.a("WebViewManager", "Prewarmed webview loaded blank html")));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("WebViewManager", "Prewarm webview failed", thE);
            f0.c.set(false);
        }
        return j03.a;
    }
}
