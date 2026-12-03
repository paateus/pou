package com.google.android.play.core.hsdp.protocol;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzf extends com.google.android.gms.internal.playcore_hsdp.zza implements zzh {
    public zzf(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.hsdp.protocol.IHsdpService");
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzh
    public final void R0(String str, String str2, String str3, Bundle bundle, zzj zzjVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        parcelX0.writeString(str3);
        com.google.android.gms.internal.playcore_hsdp.zzc.c(parcelX0, bundle);
        com.google.android.gms.internal.playcore_hsdp.zzc.d(parcelX0, zzjVar);
        J1(2, parcelX0);
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzh
    public final void d0(String str, String str2, Bundle bundle, zzj zzjVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        com.google.android.gms.internal.playcore_hsdp.zzc.c(parcelX0, bundle);
        com.google.android.gms.internal.playcore_hsdp.zzc.d(parcelX0, zzjVar);
        J1(3, parcelX0);
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzh
    public final void g1(Bundle bundle, zzj zzjVar) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.playcore_hsdp.zzc.c(parcelX0, bundle);
        com.google.android.gms.internal.playcore_hsdp.zzc.d(parcelX0, zzjVar);
        J1(4, parcelX0);
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzh
    public final void q1(String str, List list, zzl zzlVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeString(str);
        parcelX0.writeTypedList(list);
        com.google.android.gms.internal.playcore_hsdp.zzc.d(parcelX0, zzlVar);
        J1(1, parcelX0);
    }
}
