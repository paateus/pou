package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzay extends zzau implements zzba {
    public zzay(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    @Override // com.google.android.gms.internal.play_billing.zzba
    public final void n0(String str, String str2, zzbc zzbcVar) {
        Parcel parcelX0 = x0();
        parcelX0.writeString(str);
        parcelX0.writeString(str2);
        zzaw.c(parcelX0, zzbcVar);
        L1(1, parcelX0);
    }
}
