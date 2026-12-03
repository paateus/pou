package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zaj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        String strO = null;
        String strO2 = null;
        com.google.android.gms.common.server.converter.zaa zaaVar = null;
        int iA = 0;
        int iA2 = 0;
        boolean zV = false;
        int iA3 = 0;
        boolean zV2 = false;
        int iA4 = 0;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    iA = SafeParcelReader.A(parcel, iY);
                    break;
                case 2:
                    iA2 = SafeParcelReader.A(parcel, iY);
                    break;
                case 3:
                    zV = SafeParcelReader.v(parcel, iY);
                    break;
                case 4:
                    iA3 = SafeParcelReader.A(parcel, iY);
                    break;
                case 5:
                    zV2 = SafeParcelReader.v(parcel, iY);
                    break;
                case 6:
                    strO = SafeParcelReader.o(parcel, iY);
                    break;
                case 7:
                    iA4 = SafeParcelReader.A(parcel, iY);
                    break;
                case 8:
                    strO2 = SafeParcelReader.o(parcel, iY);
                    break;
                case 9:
                    zaaVar = (com.google.android.gms.common.server.converter.zaa) SafeParcelReader.n(parcel, iY, com.google.android.gms.common.server.converter.zaa.CREATOR);
                    break;
                default:
                    SafeParcelReader.G(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new FastJsonResponse.Field(iA, iA2, zV, iA3, zV2, strO, iA4, strO2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new FastJsonResponse.Field[i];
    }
}
