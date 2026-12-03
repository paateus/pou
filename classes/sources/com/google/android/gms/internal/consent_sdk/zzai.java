package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzai {
    public Application a;

    public /* synthetic */ zzai(zzal zzalVar) {
    }

    public final zza a() {
        zztj.b(this.a, Application.class);
        return new zzah(this.a);
    }

    public final zzai b(Application application) {
        application.getClass();
        this.a = application;
        return this;
    }

    private zzai() {
        throw null;
    }
}
