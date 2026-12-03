package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzab extends com.google.android.gms.internal.common.zza implements zzad {
    public zzab(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final boolean G1(com.google.android.gms.common.zzt zztVar, IObjectWrapper iObjectWrapper) {
        Parcel parcelK1 = K1();
        com.google.android.gms.internal.common.zzc.c(parcelK1, zztVar);
        com.google.android.gms.internal.common.zzc.e(parcelK1, iObjectWrapper);
        Parcel parcelX0 = x0(5, parcelK1);
        boolean zA = com.google.android.gms.internal.common.zzc.a(parcelX0);
        parcelX0.recycle();
        return zA;
    }
}
