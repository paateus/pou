package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zaq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        Parcel parcelL = null;
        int iA = 0;
        zan zanVar = null;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU == 2) {
                parcelL = SafeParcelReader.l(parcel, iY);
            } else if (iU != 3) {
                SafeParcelReader.G(parcel, iY);
            } else {
                zanVar = (zan) SafeParcelReader.n(parcel, iY, zan.CREATOR);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new SafeParcelResponse(iA, parcelL, zanVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SafeParcelResponse[i];
    }
}
