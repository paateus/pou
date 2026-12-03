package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ d b = null;

    public d(WeakReference weakReference) {
        this.a = weakReference;
    }

    public final void a(boolean z) {
        m mVar = (m) this.a.get();
        if (mVar == null || mVar.i) {
            return;
        }
        if (mVar.t.compareAndSet(false, true)) {
            mVar.d("onCancelResult(" + z + ");");
            mVar.u.set(false);
        }
        d dVar = this.b;
        if (dVar != null) {
            dVar.a(z);
        }
    }
}
