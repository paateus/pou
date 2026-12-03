package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzt implements Parcelable.Creator<zzs> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzs createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        boolean zV = true;
        long jC = 50;
        float fX = 0.0f;
        long jC2 = Long.MAX_VALUE;
        int iA = Integer.MAX_VALUE;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                zV = SafeParcelReader.v(parcel, iY);
            } else if (iU == 2) {
                jC = SafeParcelReader.C(parcel, iY);
            } else if (iU == 3) {
                fX = SafeParcelReader.x(parcel, iY);
            } else if (iU == 4) {
                jC2 = SafeParcelReader.C(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.G(parcel, iY);
            } else {
                iA = SafeParcelReader.A(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new zzs(zV, jC, fX, jC2, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzs[] newArray(int i) {
        return new zzs[i];
    }
}
