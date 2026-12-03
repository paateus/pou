package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbd implements Parcelable.Creator<zzbc> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzbc createFromParcel(Parcel parcel) {
        int iH = SafeParcelReader.H(parcel);
        int iA = 1;
        zzba zzbaVar = null;
        IBinder iBinderZ = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderZ2 = null;
        IBinder iBinderZ3 = null;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    iA = SafeParcelReader.A(parcel, iY);
                    break;
                case 2:
                    zzbaVar = (zzba) SafeParcelReader.n(parcel, iY, zzba.CREATOR);
                    break;
                case 3:
                    iBinderZ = SafeParcelReader.z(parcel, iY);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.n(parcel, iY, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderZ2 = SafeParcelReader.z(parcel, iY);
                    break;
                case 6:
                    iBinderZ3 = SafeParcelReader.z(parcel, iY);
                    break;
                default:
                    SafeParcelReader.G(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iH);
        return new zzbc(iA, zzbaVar, iBinderZ, pendingIntent, iBinderZ2, iBinderZ3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzbc[] newArray(int i) {
        return new zzbc[i];
    }
}
