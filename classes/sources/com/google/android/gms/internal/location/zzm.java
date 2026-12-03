package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzm implements Parcelable.Creator<zzl> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzl createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        zzj zzjVar = null;
        int iA = 1;
        IBinder iBinderZ = null;
        IBinder iBinderZ2 = null;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU == 2) {
                zzjVar = (zzj) SafeParcelReader.n(parcel, iY, zzj.CREATOR);
            } else if (iU == 3) {
                iBinderZ = SafeParcelReader.z(parcel, iY);
            } else if (iU != 4) {
                SafeParcelReader.G(parcel, iY);
            } else {
                iBinderZ2 = SafeParcelReader.z(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new zzl(iA, zzjVar, iBinderZ, iBinderZ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzl[] newArray(int i) {
        return new zzl[i];
    }
}
