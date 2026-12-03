package com.vungle.ads.internal.executor;

import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class e extends com.vungle.ads.internal.task.i {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ Runnable b;

    public e(Runnable runnable, Runnable runnable2) {
        this.a = runnable;
        this.b = runnable2;
    }

    @Override // com.vungle.ads.internal.task.i
    public final int a() {
        return ((com.vungle.ads.internal.task.i) this.a).a();
    }

    @Override // com.vungle.ads.internal.task.i, java.lang.Comparable
    public final int compareTo(Object obj) {
        obj.getClass();
        if (!(obj instanceof com.vungle.ads.internal.task.i)) {
            return 0;
        }
        return vz0.b(((com.vungle.ads.internal.task.i) obj).a(), a());
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = j.b;
        Runnable runnable = this.a;
        Runnable runnable2 = this.b;
        try {
            runnable.run();
        } catch (OutOfMemoryError unused) {
            runnable2.run();
        }
    }
}
