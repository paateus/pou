package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbe implements Parcelable.Creator<LocationAvailability> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationAvailability createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        int iA = 1000;
        int iA2 = 1;
        int iA3 = 1;
        long jC = 0;
        zzbo[] zzboVarArr = null;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                iA2 = SafeParcelReader.A(parcel, iY);
            } else if (iU == 2) {
                iA3 = SafeParcelReader.A(parcel, iY);
            } else if (iU == 3) {
                jC = SafeParcelReader.C(parcel, iY);
            } else if (iU == 4) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.G(parcel, iY);
            } else {
                zzboVarArr = (zzbo[]) SafeParcelReader.r(parcel, iY, zzbo.CREATOR);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new LocationAvailability(iA, iA2, iA3, jC, zzboVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationAvailability[] newArray(int i) {
        return new LocationAvailability[i];
    }
}
