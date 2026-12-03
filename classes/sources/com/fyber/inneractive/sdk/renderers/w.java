package com.fyber.inneractive.sdk.renderers;

import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w implements Runnable {
    public final /* synthetic */ com.fyber.inneractive.sdk.flow.promo.observer.c a;
    public final /* synthetic */ y b;

    public w(y yVar, com.fyber.inneractive.sdk.flow.promo.observer.c cVar) {
        this.b = yVar;
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.web.m mVar;
        com.fyber.inneractive.sdk.web.m mVar2;
        y yVar = this.b;
        IAmraidWebViewController iAmraidWebViewController = yVar.B;
        if (iAmraidWebViewController == null) {
            IAlog.a("%sUnable to to send MRAID events - web view controller is null", IAlog.a(yVar));
            return;
        }
        if (this.a.a) {
            iAmraidWebViewController.t0 = true;
            if (iAmraidWebViewController.C && iAmraidWebViewController.D && iAmraidWebViewController.A && (mVar2 = iAmraidWebViewController.b) != null) {
                mVar2.a("FyberMraidVideoController.pause();");
                return;
            }
            return;
        }
        iAmraidWebViewController.t0 = false;
        if (iAmraidWebViewController.C && iAmraidWebViewController.D && iAmraidWebViewController.A && (mVar = iAmraidWebViewController.b) != null && mVar.hasWindowFocus()) {
            iAmraidWebViewController.b.a("FyberMraidVideoController.play();");
            iAmraidWebViewController.a(new com.fyber.inneractive.sdk.mraid.g0(true));
        }
    }
}
