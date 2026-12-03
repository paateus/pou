package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zan implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        int iA = -1;
        int iA2 = 0;
        int iA3 = 0;
        int iA4 = 0;
        int iA5 = 0;
        String strO = null;
        String strO2 = null;
        long jC = 0;
        long jC2 = 0;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    iA2 = SafeParcelReader.A(parcel, iY);
                    break;
                case 2:
                    iA3 = SafeParcelReader.A(parcel, iY);
                    break;
                case 3:
                    iA4 = SafeParcelReader.A(parcel, iY);
                    break;
                case 4:
                    jC = SafeParcelReader.C(parcel, iY);
                    break;
                case 5:
                    jC2 = SafeParcelReader.C(parcel, iY);
                    break;
                case 6:
                    strO = SafeParcelReader.o(parcel, iY);
                    break;
                case 7:
                    strO2 = SafeParcelReader.o(parcel, iY);
                    break;
                case 8:
                    iA5 = SafeParcelReader.A(parcel, iY);
                    break;
                case 9:
                    iA = SafeParcelReader.A(parcel, iY);
                    break;
                default:
                    SafeParcelReader.G(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new MethodInvocation(iA2, iA3, iA4, jC, jC2, strO, strO2, iA5, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new MethodInvocation[i];
    }
}
