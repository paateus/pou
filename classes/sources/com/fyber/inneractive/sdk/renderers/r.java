package com.fyber.inneractive.sdk.renderers;

import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r implements Runnable {
    public final /* synthetic */ t a;

    public r(t tVar) {
        this.a = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.a;
        if (tVar.t != null) {
            IAlog.a("%sIdle state reached!", IAlog.a(tVar));
            com.fyber.inneractive.sdk.ui.controller.b bVar = this.a.k;
            if (bVar != null) {
                ((com.fyber.inneractive.sdk.player.controller.s) bVar).h(true);
            }
            this.a.t = null;
        }
    }
}
