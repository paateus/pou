package com.vungle.ads.internal.ui.view;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcessClient;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.vungle.ads.internal.presenter.f0;
import com.vungle.ads.internal.ui.view.g;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class g implements Runnable {
    public final j a;

    public g(j jVar) {
        jVar.getClass();
        this.a = jVar;
    }

    public static final void a(g gVar) {
        gVar.getClass();
        gVar.run();
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.a.b;
        if (webView == null) {
            return;
        }
        if (!vz0.a(Looper.myLooper(), Looper.getMainLooper())) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: po3
                @Override // java.lang.Runnable
                public final void run() {
                    g.a(this.a);
                }
            });
            return;
        }
        try {
            try {
                l32.a aVar = l32.b;
                webView.onPause();
                l32.b(j03.a);
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                l32.b(n32.a(th));
            }
            try {
                webView.stopLoading();
                l32.b(j03.a);
            } catch (Throwable th2) {
                l32.a aVar3 = l32.b;
                l32.b(n32.a(th2));
            }
            j03 j03Var = null;
            try {
                webView.setWebChromeClient(null);
                l32.b(j03.a);
            } catch (Throwable th3) {
                l32.a aVar4 = l32.b;
                l32.b(n32.a(th3));
            }
            try {
                webView.setWebViewClient(new WebViewClient());
                l32.b(j03.a);
            } catch (Throwable th4) {
                l32.a aVar5 = l32.b;
                l32.b(n32.a(th4));
            }
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    ae.a(webView, (WebViewRenderProcessClient) null);
                    l32.b(j03.a);
                } catch (Throwable th5) {
                    l32.a aVar6 = l32.b;
                    l32.b(n32.a(th5));
                }
            }
            try {
                webView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
                l32.b(j03.a);
            } catch (Throwable th6) {
                l32.a aVar7 = l32.b;
                l32.b(n32.a(th6));
            }
            try {
                webView.clearHistory();
                l32.b(j03.a);
            } catch (Throwable th7) {
                l32.a aVar8 = l32.b;
                l32.b(n32.a(th7));
            }
            try {
                webView.removeAllViews();
                l32.b(j03.a);
            } catch (Throwable th8) {
                l32.a aVar9 = l32.b;
                l32.b(n32.a(th8));
            }
            try {
                this.a.removeAllViews();
                l32.b(j03.a);
            } catch (Throwable th9) {
                l32.a aVar10 = l32.b;
                l32.b(n32.a(th9));
            }
            try {
                String eventId = this.a.getEventId();
                if (eventId != null) {
                    f0.a(eventId);
                    j03Var = j03.a;
                }
                l32.b(j03Var);
            } catch (Throwable th10) {
                l32.a aVar11 = l32.b;
                l32.b(n32.a(th10));
            }
            try {
                webView.destroy();
                l32.b(j03.a);
            } catch (Throwable th11) {
                l32.a aVar12 = l32.b;
                l32.b(n32.a(th11));
            }
            this.a.b = null;
        } catch (Throwable th12) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Destroy webview: ");
            sbA.append(th12.getMessage());
            t.b("MRAIDAdWidget", sbA.toString());
        }
    }
}
