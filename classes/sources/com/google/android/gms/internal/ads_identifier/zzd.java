package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzd extends zza implements zzf {
    public zzd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final boolean J(boolean z) {
        Parcel parcelX0 = x0();
        zzc.a(parcelX0, true);
        Parcel parcelJ1 = J1(2, parcelX0);
        boolean zB = zzc.b(parcelJ1);
        parcelJ1.recycle();
        return zB;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final boolean h() {
        Parcel parcelJ1 = J1(6, x0());
        boolean zB = zzc.b(parcelJ1);
        parcelJ1.recycle();
        return zB;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final String m() {
        Parcel parcelJ1 = J1(1, x0());
        String string = parcelJ1.readString();
        parcelJ1.recycle();
        return string;
    }
}
