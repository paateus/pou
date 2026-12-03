package com.google.android.gms.common.api.internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zaav implements Runnable {
    public final /* synthetic */ zaaw a;

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                this.a.a.m(e);
            }
        } finally {
            this.a.b.unlock();
        }
    }
}
