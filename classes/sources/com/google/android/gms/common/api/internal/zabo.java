package com.google.android.gms.common.api.internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zabo implements Runnable {
    public final /* synthetic */ zabp a;

    public zabo(zabp zabpVar) {
        this.a = zabpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zabq zabqVar = this.a.a;
        zabqVar.b.disconnect(zabqVar.b.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
