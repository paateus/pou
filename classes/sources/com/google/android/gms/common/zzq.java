package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        boolean zV = false;
        boolean zV2 = false;
        boolean zV3 = false;
        boolean zV4 = false;
        boolean zV5 = false;
        String strO = null;
        IBinder iBinderZ = null;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    strO = SafeParcelReader.o(parcel, iY);
                    break;
                case 2:
                    zV = SafeParcelReader.v(parcel, iY);
                    break;
                case 3:
                    zV2 = SafeParcelReader.v(parcel, iY);
                    break;
                case 4:
                    iBinderZ = SafeParcelReader.z(parcel, iY);
                    break;
                case 5:
                    zV3 = SafeParcelReader.v(parcel, iY);
                    break;
                case 6:
                    zV4 = SafeParcelReader.v(parcel, iY);
                    break;
                case 7:
                default:
                    SafeParcelReader.G(parcel, iY);
                    break;
                case 8:
                    zV5 = SafeParcelReader.v(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new zzp(strO, zV, zV2, iBinderZ, zV3, zV4, zV5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzp[i];
    }
}
