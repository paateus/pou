package com.google.android.gms.common.api.internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zav implements Runnable {
    public final /* synthetic */ zaaa a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.u.lock();
        try {
            zaaa.v(this.a);
        } finally {
            this.a.u.unlock();
        }
    }
}
