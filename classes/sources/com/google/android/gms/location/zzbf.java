package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbf implements Parcelable.Creator<LocationRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationRequest createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        int iA = 102;
        long jC = 3600000;
        long jC2 = 600000;
        boolean zV = false;
        boolean zV2 = false;
        long jC3 = Long.MAX_VALUE;
        int iA2 = Integer.MAX_VALUE;
        float fX = 0.0f;
        long jC4 = 0;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    iA = SafeParcelReader.A(parcel, iY);
                    break;
                case 2:
                    jC = SafeParcelReader.C(parcel, iY);
                    break;
                case 3:
                    jC2 = SafeParcelReader.C(parcel, iY);
                    break;
                case 4:
                    zV = SafeParcelReader.v(parcel, iY);
                    break;
                case 5:
                    jC3 = SafeParcelReader.C(parcel, iY);
                    break;
                case 6:
                    iA2 = SafeParcelReader.A(parcel, iY);
                    break;
                case 7:
                    fX = SafeParcelReader.x(parcel, iY);
                    break;
                case 8:
                    jC4 = SafeParcelReader.C(parcel, iY);
                    break;
                case 9:
                    zV2 = SafeParcelReader.v(parcel, iY);
                    break;
                default:
                    SafeParcelReader.G(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new LocationRequest(iA, jC, jC2, zV, jC3, iA2, fX, jC4, zV2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ LocationRequest[] newArray(int i) {
        return new LocationRequest[i];
    }
}
