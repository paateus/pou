package com.google.android.gms.common.api.internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zacr implements Runnable {
    public final /* synthetic */ com.google.android.gms.signin.internal.zak a;
    public final /* synthetic */ zact b;

    public zacr(zact zactVar, com.google.android.gms.signin.internal.zak zakVar) {
        this.b = zactVar;
        this.a = zakVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zact.L1(this.b, this.a);
    }
}
