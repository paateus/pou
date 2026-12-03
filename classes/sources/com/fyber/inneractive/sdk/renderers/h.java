package com.fyber.inneractive.sdk.renderers;

import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h implements Runnable {
    public final /* synthetic */ com.fyber.inneractive.sdk.flow.promo.observer.c a;
    public final /* synthetic */ p b;

    public h(p pVar, com.fyber.inneractive.sdk.flow.promo.observer.c cVar) {
        this.b = pVar;
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.web.m mVar;
        com.fyber.inneractive.sdk.web.m mVar2;
        com.fyber.inneractive.sdk.flow.c cVar = this.b.C;
        com.fyber.inneractive.sdk.flow.b bVar = com.fyber.inneractive.sdk.flow.b.PROMO;
        boolean zContains = cVar.a.contains(bVar);
        boolean z = this.a.a;
        p pVar = this.b;
        if (z) {
            com.fyber.inneractive.sdk.flow.c cVar2 = pVar.C;
            cVar2.a.add(bVar);
            cVar2.a(bVar);
        } else {
            com.fyber.inneractive.sdk.flow.c cVar3 = pVar.C;
            cVar3.a.remove(bVar);
            cVar3.a(bVar);
        }
        boolean z2 = this.a.a;
        if (zContains == z2) {
            return;
        }
        p pVar2 = this.b;
        IAmraidWebViewController iAmraidWebViewController = pVar2.m;
        if (iAmraidWebViewController == null) {
            IAlog.a("%sUnable to to send MRAID events - web view controller is null", IAlog.a(pVar2));
            return;
        }
        if (z2) {
            iAmraidWebViewController.t0 = true;
            if (iAmraidWebViewController.C && iAmraidWebViewController.D && iAmraidWebViewController.A && (mVar2 = iAmraidWebViewController.b) != null) {
                mVar2.a("FyberMraidVideoController.pause();");
            }
            this.b.d(true);
            return;
        }
        iAmraidWebViewController.t0 = false;
        if (iAmraidWebViewController.C && iAmraidWebViewController.D && iAmraidWebViewController.A && (mVar = iAmraidWebViewController.b) != null && mVar.hasWindowFocus()) {
            iAmraidWebViewController.b.a("FyberMraidVideoController.play();");
            iAmraidWebViewController.a(new com.fyber.inneractive.sdk.mraid.g0(true));
        }
        this.b.N();
    }
}
