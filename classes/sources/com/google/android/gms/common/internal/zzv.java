package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzv extends com.google.android.gms.internal.common.zza implements zzx {
    public zzv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.zzx
    public final int g() {
        Parcel parcelX0 = x0(2, K1());
        int i = parcelX0.readInt();
        parcelX0.recycle();
        return i;
    }

    @Override // com.google.android.gms.common.internal.zzx
    public final IObjectWrapper h() {
        Parcel parcelX0 = x0(1, K1());
        IObjectWrapper iObjectWrapperJ1 = IObjectWrapper.Stub.J1(parcelX0.readStrongBinder());
        parcelX0.recycle();
        return iObjectWrapperJ1;
    }
}
