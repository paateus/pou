package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbu implements Parcelable.Creator<SleepClassifyEvent> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SleepClassifyEvent createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        int iA = 0;
        int iA2 = 0;
        int iA3 = 0;
        int iA4 = 0;
        int iA5 = 0;
        int iA6 = 0;
        int iA7 = 0;
        boolean zV = false;
        int iA8 = 0;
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
                    iA3 = SafeParcelReader.A(parcel, iY);
                    break;
                case 4:
                    iA4 = SafeParcelReader.A(parcel, iY);
                    break;
                case 5:
                    iA5 = SafeParcelReader.A(parcel, iY);
                    break;
                case 6:
                    iA6 = SafeParcelReader.A(parcel, iY);
                    break;
                case 7:
                    iA7 = SafeParcelReader.A(parcel, iY);
                    break;
                case 8:
                    zV = SafeParcelReader.v(parcel, iY);
                    break;
                case 9:
                    iA8 = SafeParcelReader.A(parcel, iY);
                    break;
                default:
                    SafeParcelReader.G(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new SleepClassifyEvent(iA, iA2, iA3, iA4, iA5, iA6, iA7, zV, iA8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SleepClassifyEvent[] newArray(int i) {
        return new SleepClassifyEvent[i];
    }
}
