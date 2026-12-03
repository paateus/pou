package com.google.android.play.core.hsdp.protocol;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzd extends com.google.android.gms.internal.playcore_hsdp.zzb implements zze {
    public zzd() {
        super("com.google.android.play.core.hsdp.protocol.IHpoaServiceListener");
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzb
    public final boolean x0(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) com.google.android.gms.internal.playcore_hsdp.zzc.a(parcel, Bundle.CREATOR);
        com.google.android.gms.internal.playcore_hsdp.zzc.b(parcel);
        c(bundle);
        return true;
    }
}
