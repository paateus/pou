package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbl implements Parcelable.Creator<LocationSettingsRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationSettingsRequest createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        ArrayList arrayListS = null;
        boolean zV = false;
        boolean zV2 = false;
        zzbj zzbjVar = null;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                arrayListS = SafeParcelReader.s(parcel, iY, LocationRequest.CREATOR);
            } else if (iU == 2) {
                zV = SafeParcelReader.v(parcel, iY);
            } else if (iU == 3) {
                zV2 = SafeParcelReader.v(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.G(parcel, iY);
            } else {
                zzbjVar = (zzbj) SafeParcelReader.n(parcel, iY, zzbj.CREATOR);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new LocationSettingsRequest(arrayListS, zV, zV2, zzbjVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationSettingsRequest[] newArray(int i) {
        return new LocationSettingsRequest[i];
    }
}
