package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbn implements Parcelable.Creator<LocationSettingsStates> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationSettingsStates createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        boolean zV = false;
        boolean zV2 = false;
        boolean zV3 = false;
        boolean zV4 = false;
        boolean zV5 = false;
        boolean zV6 = false;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    zV = SafeParcelReader.v(parcel, iY);
                    break;
                case 2:
                    zV2 = SafeParcelReader.v(parcel, iY);
                    break;
                case 3:
                    zV3 = SafeParcelReader.v(parcel, iY);
                    break;
                case 4:
                    zV4 = SafeParcelReader.v(parcel, iY);
                    break;
                case 5:
                    zV5 = SafeParcelReader.v(parcel, iY);
                    break;
                case 6:
                    zV6 = SafeParcelReader.v(parcel, iY);
                    break;
                default:
                    SafeParcelReader.G(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new LocationSettingsStates(zV, zV2, zV3, zV4, zV5, zV6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationSettingsStates[] newArray(int i) {
        return new LocationSettingsStates[i];
    }
}
