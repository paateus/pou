package com.fyber.inneractive.sdk.util.backpresshandler;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b implements View.OnKeyListener {
    public final /* synthetic */ d a;

    public b(d dVar) {
        this.a = dVar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        WebView webView;
        if (i == 4 && keyEvent.getAction() == 1 && (webView = this.a.c) != null && webView.isShown()) {
            IAlog.a("%s: back button pressed (legacy path).", "IAWebviewBackPressHandler");
            e eVar = this.a.b;
            if (eVar != null && eVar.a()) {
                return true;
            }
        }
        return false;
    }
}
