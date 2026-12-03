package com.fyber.inneractive.sdk.util.backpresshandler;

import android.window.OnBackInvokedCallback;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c implements OnBackInvokedCallback {
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    public final void onBackInvoked() {
        IAlog.a("%s: back button pressed (predictive-back path).", "IAWebviewBackPressHandler");
        e eVar = this.a.b;
        if (eVar != null) {
            eVar.a();
        }
    }
}
