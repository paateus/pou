package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new zzbm();
    public final Status f;
    public final LocationSettingsStates g;

    public LocationSettingsResult(Status status, LocationSettingsStates locationSettingsStates) {
        this.f = status;
        this.g = locationSettingsStates;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status c() {
        return this.f;
    }

    public LocationSettingsStates f() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.o(parcel, 1, c(), i, false);
        SafeParcelWriter.o(parcel, 2, f(), i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
