package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbv implements Parcelable.Creator<SleepSegmentEvent> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SleepSegmentEvent createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        long jC = 0;
        long jC2 = 0;
        int iA = 0;
        int iA2 = 0;
        int iA3 = 0;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                jC = SafeParcelReader.C(parcel, iY);
            } else if (iU == 2) {
                jC2 = SafeParcelReader.C(parcel, iY);
            } else if (iU == 3) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU == 4) {
                iA2 = SafeParcelReader.A(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.G(parcel, iY);
            } else {
                iA3 = SafeParcelReader.A(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new SleepSegmentEvent(jC, jC2, iA, iA2, iA3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SleepSegmentEvent[] newArray(int i) {
        return new SleepSegmentEvent[i];
    }
}
