package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzk implements Parcelable.Creator<ActivityRecognitionResult> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ActivityRecognitionResult createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        ArrayList arrayListS = null;
        Bundle bundleF = null;
        long jC = 0;
        long jC2 = 0;
        int iA = 0;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                arrayListS = SafeParcelReader.s(parcel, iY, DetectedActivity.CREATOR);
            } else if (iU == 2) {
                jC = SafeParcelReader.C(parcel, iY);
            } else if (iU == 3) {
                jC2 = SafeParcelReader.C(parcel, iY);
            } else if (iU == 4) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.G(parcel, iY);
            } else {
                bundleF = SafeParcelReader.f(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new ActivityRecognitionResult(arrayListS, jC, jC2, iA, bundleF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ActivityRecognitionResult[] newArray(int i) {
        return new ActivityRecognitionResult[i];
    }
}
