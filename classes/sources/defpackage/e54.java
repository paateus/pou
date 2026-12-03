package defpackage;

import ads_mobile_sdk.pz0;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e54 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        int iA = 0;
        String strO = null;
        String strO2 = null;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU == 2) {
                strO = SafeParcelReader.o(parcel, iY);
            } else if (iU != 3) {
                SafeParcelReader.G(parcel, iY);
            } else {
                strO2 = SafeParcelReader.o(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new pz0(iA, strO, strO2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new pz0[i];
    }
}
