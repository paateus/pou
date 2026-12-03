package com.google.android.gms.common.api.internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zaak implements Runnable {
    public final /* synthetic */ zaaw a;

    public zaak(zaaw zaawVar) {
        this.a = zaawVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zaaw zaawVar = this.a;
        zaawVar.d.a(zaawVar.c);
    }
}
