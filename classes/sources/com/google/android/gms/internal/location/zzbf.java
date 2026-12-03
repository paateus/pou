package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbf implements Parcelable.Creator<zzbe> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzbe createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        String strO = null;
        int iA = 0;
        short sE = 0;
        int iA2 = 0;
        double dW = 0.0d;
        double dW2 = 0.0d;
        float fX = 0.0f;
        long jC = 0;
        int iA3 = -1;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    strO = SafeParcelReader.o(parcel, iY);
                    break;
                case 2:
                    jC = SafeParcelReader.C(parcel, iY);
                    break;
                case 3:
                    sE = SafeParcelReader.E(parcel, iY);
                    break;
                case 4:
                    dW = SafeParcelReader.w(parcel, iY);
                    break;
                case 5:
                    dW2 = SafeParcelReader.w(parcel, iY);
                    break;
                case 6:
                    fX = SafeParcelReader.x(parcel, iY);
                    break;
                case 7:
                    iA = SafeParcelReader.A(parcel, iY);
                    break;
                case 8:
                    iA2 = SafeParcelReader.A(parcel, iY);
                    break;
                case 9:
                    iA3 = SafeParcelReader.A(parcel, iY);
                    break;
                default:
                    SafeParcelReader.G(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new zzbe(strO, iA, sE, dW, dW2, fX, jC, iA2, iA3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzbe[] newArray(int i) {
        return new zzbe[i];
    }
}
