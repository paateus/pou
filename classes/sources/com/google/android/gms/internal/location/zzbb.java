package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbb implements Parcelable.Creator<zzba> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzba createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        List listS = zzba.q;
        LocationRequest locationRequest = null;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        boolean zV = false;
        boolean zV2 = false;
        boolean zV3 = false;
        boolean zV4 = false;
        boolean zV5 = false;
        long jC = Long.MAX_VALUE;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU != 1) {
                switch (iU) {
                    case 5:
                        listS = SafeParcelReader.s(parcel, iY, ClientIdentity.CREATOR);
                        break;
                    case 6:
                        strO = SafeParcelReader.o(parcel, iY);
                        break;
                    case 7:
                        zV = SafeParcelReader.v(parcel, iY);
                        break;
                    case 8:
                        zV2 = SafeParcelReader.v(parcel, iY);
                        break;
                    case 9:
                        zV3 = SafeParcelReader.v(parcel, iY);
                        break;
                    case 10:
                        strO2 = SafeParcelReader.o(parcel, iY);
                        break;
                    case 11:
                        zV4 = SafeParcelReader.v(parcel, iY);
                        break;
                    case 12:
                        zV5 = SafeParcelReader.v(parcel, iY);
                        break;
                    case 13:
                        strO3 = SafeParcelReader.o(parcel, iY);
                        break;
                    case 14:
                        jC = SafeParcelReader.C(parcel, iY);
                        break;
                    default:
                        SafeParcelReader.G(parcel, iY);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) SafeParcelReader.n(parcel, iY, LocationRequest.CREATOR);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new zzba(locationRequest, listS, strO, zV, zV2, zV3, strO2, zV4, zV5, strO3, jC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzba[] newArray(int i) {
        return new zzba[i];
    }
}
