package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.IAccountAccessor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa implements IInterface {
    public zaf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void M1(int i) {
        Parcel parcelX0 = x0();
        parcelX0.writeInt(i);
        K1(7, parcelX0);
    }

    public final void N1(IAccountAccessor iAccountAccessor, int i, boolean z) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.base.zac.d(parcelX0, iAccountAccessor);
        parcelX0.writeInt(i);
        parcelX0.writeInt(z ? 1 : 0);
        K1(9, parcelX0);
    }

    public final void O1(zai zaiVar, zae zaeVar) {
        Parcel parcelX0 = x0();
        com.google.android.gms.internal.base.zac.c(parcelX0, zaiVar);
        com.google.android.gms.internal.base.zac.d(parcelX0, zaeVar);
        K1(12, parcelX0);
    }
}
