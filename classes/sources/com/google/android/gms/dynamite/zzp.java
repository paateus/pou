package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzp extends com.google.android.gms.internal.common.zza implements IInterface {
    public zzp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final IObjectWrapper L1(IObjectWrapper iObjectWrapper, String str, int i) {
        Parcel parcelK1 = K1();
        com.google.android.gms.internal.common.zzc.e(parcelK1, iObjectWrapper);
        parcelK1.writeString(str);
        parcelK1.writeInt(i);
        Parcel parcelX0 = x0(2, parcelK1);
        IObjectWrapper iObjectWrapperJ1 = IObjectWrapper.Stub.J1(parcelX0.readStrongBinder());
        parcelX0.recycle();
        return iObjectWrapperJ1;
    }

    public final int M1(IObjectWrapper iObjectWrapper, String str, boolean z) {
        Parcel parcelK1 = K1();
        com.google.android.gms.internal.common.zzc.e(parcelK1, iObjectWrapper);
        parcelK1.writeString(str);
        parcelK1.writeInt(z ? 1 : 0);
        Parcel parcelX0 = x0(3, parcelK1);
        int i = parcelX0.readInt();
        parcelX0.recycle();
        return i;
    }

    public final IObjectWrapper N1(IObjectWrapper iObjectWrapper, String str, int i) {
        Parcel parcelK1 = K1();
        com.google.android.gms.internal.common.zzc.e(parcelK1, iObjectWrapper);
        parcelK1.writeString(str);
        parcelK1.writeInt(i);
        Parcel parcelX0 = x0(4, parcelK1);
        IObjectWrapper iObjectWrapperJ1 = IObjectWrapper.Stub.J1(parcelX0.readStrongBinder());
        parcelX0.recycle();
        return iObjectWrapperJ1;
    }

    public final int O1(IObjectWrapper iObjectWrapper, String str, boolean z) {
        Parcel parcelK1 = K1();
        com.google.android.gms.internal.common.zzc.e(parcelK1, iObjectWrapper);
        parcelK1.writeString(str);
        parcelK1.writeInt(z ? 1 : 0);
        Parcel parcelX0 = x0(5, parcelK1);
        int i = parcelX0.readInt();
        parcelX0.recycle();
        return i;
    }

    public final int P1() {
        Parcel parcelX0 = x0(6, K1());
        int i = parcelX0.readInt();
        parcelX0.recycle();
        return i;
    }

    public final IObjectWrapper Q1(IObjectWrapper iObjectWrapper, String str, boolean z, long j) {
        Parcel parcelK1 = K1();
        com.google.android.gms.internal.common.zzc.e(parcelK1, iObjectWrapper);
        parcelK1.writeString(str);
        parcelK1.writeInt(z ? 1 : 0);
        parcelK1.writeLong(j);
        Parcel parcelX0 = x0(7, parcelK1);
        IObjectWrapper iObjectWrapperJ1 = IObjectWrapper.Stub.J1(parcelX0.readStrongBinder());
        parcelX0.recycle();
        return iObjectWrapperJ1;
    }

    public final IObjectWrapper R1(IObjectWrapper iObjectWrapper, String str, int i, IObjectWrapper iObjectWrapper2) {
        Parcel parcelK1 = K1();
        com.google.android.gms.internal.common.zzc.e(parcelK1, iObjectWrapper);
        parcelK1.writeString(str);
        parcelK1.writeInt(i);
        com.google.android.gms.internal.common.zzc.e(parcelK1, iObjectWrapper2);
        Parcel parcelX0 = x0(8, parcelK1);
        IObjectWrapper iObjectWrapperJ1 = IObjectWrapper.Stub.J1(parcelX0.readStrongBinder());
        parcelX0.recycle();
        return iObjectWrapperJ1;
    }
}
