package com.google.android.play.core.hsdp.protocol;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzk extends com.google.android.gms.internal.playcore_hsdp.zzb implements zzl {
    public zzk() {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServicePrewarmListener");
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzb
    public final boolean x0(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            Bundle bundle = (Bundle) com.google.android.gms.internal.playcore_hsdp.zzc.a(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.playcore_hsdp.zzc.b(parcel);
            b(bundle);
        } else {
            if (i != 2) {
                return false;
            }
            Bundle bundle2 = (Bundle) com.google.android.gms.internal.playcore_hsdp.zzc.a(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.playcore_hsdp.zzc.b(parcel);
            c(bundle2);
        }
        return true;
    }
}
