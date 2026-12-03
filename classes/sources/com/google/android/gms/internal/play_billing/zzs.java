package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzs extends zzo {
    public final /* synthetic */ zzt h;

    public zzs(zzt zztVar) {
        Objects.requireNonNull(zztVar);
        this.h = zztVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzo
    public final String a() {
        zzp zzpVar = (zzp) this.h.a.get();
        if (zzpVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + String.valueOf(zzpVar.a) + "]";
    }
}
