package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e implements Runnable {
    public final /* synthetic */ m a;

    public e(m mVar) {
        this.a = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.t.compareAndSet(false, true)) {
            this.a.d("onCancelResult(true);");
            this.a.u.set(false);
        }
    }
}
