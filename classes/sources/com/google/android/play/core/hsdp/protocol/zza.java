package com.google.android.play.core.hsdp.protocol;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zza extends com.google.android.gms.internal.playcore_hsdp.zza implements zzc {
    public zza(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.hsdp.protocol.IHpoaService");
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzc
    public final void T0(Bundle bundle, zze zzeVar) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.playcore_hsdp.zzc.c(parcelX0, bundle);
        com.google.android.gms.internal.playcore_hsdp.zzc.d(parcelX0, zzeVar);
        J1(1, parcelX0);
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzc
    public final void b(Bundle bundle) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.playcore_hsdp.zzc.c(parcelX0, bundle);
        J1(3, parcelX0);
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzc
    public final void e0(Bundle bundle) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.playcore_hsdp.zzc.c(parcelX0, bundle);
        J1(2, parcelX0);
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzc
    public final void f0(Bundle bundle, zze zzeVar) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.playcore_hsdp.zzc.c(parcelX0, bundle);
        com.google.android.gms.internal.playcore_hsdp.zzc.d(parcelX0, zzeVar);
        J1(4, parcelX0);
    }
}
