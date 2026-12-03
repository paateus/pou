package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.vungle.ads.internal.model.f0;
import com.vungle.ads.internal.ui.view.j;
import com.vungle.ads.internal.ui.x;
import com.vungle.ads.internal.util.a0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j extends RelativeLayout {
    public final String a;
    public WebView b;
    public h c;
    public f d;
    public i e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, String str) throws InstantiationException {
        super(context);
        context.getClass();
        this.a = str;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(layoutParams);
        WebView webViewA = a0.a(context, str);
        this.b = webViewA;
        if (webViewA != null) {
            webViewA.setLayoutParams(layoutParams);
        }
        WebView webView = this.b;
        if (webView != null) {
            webView.setTag("VungleWebView");
        }
        addView(this.b, layoutParams);
        a();
        c();
    }

    public final void a(long j) {
        try {
            l32.a aVar = l32.b;
            ViewParent parent = getParent();
            j03 j03Var = null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this);
                j03Var = j03.a;
            }
            l32.b(j03Var);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
        try {
            removeAllViews();
            l32.b(j03.a);
        } catch (Throwable th2) {
            l32.a aVar3 = l32.b;
            l32.b(n32.a(th2));
        }
        if (j <= 0) {
            new g(this).run();
        } else {
            new com.vungle.ads.internal.util.o().a(new g(this), j);
        }
    }

    public final void b() {
        WebView webView = this.b;
        if (webView != null) {
            webView.onPause();
        }
    }

    public final void c() {
        WebView webView = this.b;
        if (webView != null) {
            webView.setBackgroundColor(0);
            webView.setVisibility(8);
        }
    }

    public final void d() {
        WebView webView = this.b;
        if (webView != null) {
            webView.setVisibility(0);
        }
        WebView webView2 = this.b;
        if (webView2 != null) {
            webView2.onResume();
        }
    }

    public final f getCloseDelegate$vungle_ads_release() {
        return this.d;
    }

    public final String getEventId() {
        return this.a;
    }

    public final h getOnViewTouchListener$vungle_ads_release() {
        return this.c;
    }

    public final i getOrientationDelegate$vungle_ads_release() {
        return this.e;
    }

    public final String getUrl() {
        WebView webView = this.b;
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ViewGroup.LayoutParams layoutParams;
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -1;
            layoutParams2.width = -1;
        }
        WebView webView = this.b;
        if (webView == null || (layoutParams = webView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = -1;
        layoutParams.width = -1;
    }

    public final void setCloseDelegate(f fVar) {
        fVar.getClass();
        this.d = fVar;
    }

    public final void setCloseDelegate$vungle_ads_release(f fVar) {
        this.d = fVar;
    }

    public final void setOnViewTouchListener(h hVar) {
        this.c = hVar;
    }

    public final void setOnViewTouchListener$vungle_ads_release(h hVar) {
        this.c = hVar;
    }

    public final void setOrientation(int i) {
        i iVar = this.e;
        if (iVar != null) {
            ((com.vungle.ads.internal.ui.j) iVar).a.setRequestedOrientation(i);
        }
    }

    public final void setOrientationDelegate(i iVar) {
        this.e = iVar;
    }

    public final void setOrientationDelegate$vungle_ads_release(i iVar) {
        this.e = iVar;
    }

    public static /* synthetic */ void getCloseDelegate$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getOnViewTouchListener$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getOrientationDelegate$vungle_ads_release$annotations() {
    }

    public final void a() {
        WebView webView = this.b;
        if (webView != null) {
            webView.setOnTouchListener(new View.OnTouchListener() { // from class: mt3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return j.a(this.a, view, motionEvent);
                }
            });
        }
    }

    public static final boolean a(j jVar, View view, MotionEvent motionEvent) {
        jVar.getClass();
        h hVar = jVar.c;
        if (hVar != null) {
            return hVar.onTouch(motionEvent);
        }
        return false;
    }

    public final void a(x xVar, f0 f0Var) {
        xVar.getClass();
        WebView webView = this.b;
        if (webView != null) {
            com.vungle.ads.internal.platform.g.a(webView, f0Var);
            webView.setWebViewClient(xVar);
        }
    }

    public final void a(String str) {
        str.getClass();
        boolean z = u.a;
        t.a("MRAIDAdWidget", "loadUrl: " + str);
        WebView webView = this.b;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }
}
