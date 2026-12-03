package com.google.android.gms.common.api.internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zabn implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zabq b;

    public zabn(zabq zabqVar, int i) {
        this.b = zabqVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.i(this.a);
    }
}
