package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzk implements Parcelable.Creator<zzj> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzj createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        com.google.android.gms.location.zzs zzsVar = zzj.j;
        List listS = zzj.i;
        String strO = null;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                zzsVar = (com.google.android.gms.location.zzs) SafeParcelReader.n(parcel, iY, com.google.android.gms.location.zzs.CREATOR);
            } else if (iU == 2) {
                listS = SafeParcelReader.s(parcel, iY, ClientIdentity.CREATOR);
            } else if (iU != 3) {
                SafeParcelReader.G(parcel, iY);
            } else {
                strO = SafeParcelReader.o(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new zzj(zzsVar, listS, strO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzj[] newArray(int i) {
        return new zzj[i];
    }
}
