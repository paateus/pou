package com.vungle.ads.internal.task;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q implements Runnable {
    public WeakReference a;

    public q(WeakReference weakReference) {
        weakReference.getClass();
        this.a = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = (r) this.a.get();
        if (rVar != null) {
            rVar.a();
        }
    }
}
