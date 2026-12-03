package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zae implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        int iA = 0;
        int iA2 = 0;
        int iA3 = 0;
        Long lD = null;
        Long lD2 = null;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU == 2) {
                iA2 = SafeParcelReader.A(parcel, iY);
            } else if (iU == 3) {
                lD = SafeParcelReader.D(parcel, iY);
            } else if (iU == 4) {
                lD2 = SafeParcelReader.D(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.G(parcel, iY);
            } else {
                iA3 = SafeParcelReader.A(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new ModuleInstallStatusUpdate(iA, iA2, lD, lD2, iA3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ModuleInstallStatusUpdate[i];
    }
}
