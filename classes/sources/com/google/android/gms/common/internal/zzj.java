package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new zzk();
    public Bundle f;
    public Feature[] g;
    public int h;
    public ConnectionTelemetryConfiguration i;

    public zzj(Bundle bundle, Feature[] featureArr, int i, ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.f = bundle;
        this.g = featureArr;
        this.h = i;
        this.i = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.d(parcel, 1, this.f, false);
        SafeParcelWriter.t(parcel, 2, this.g, i, false);
        SafeParcelWriter.i(parcel, 3, this.h);
        SafeParcelWriter.o(parcel, 4, this.i, i, false);
        SafeParcelWriter.b(parcel, iA);
    }

    public zzj() {
    }
}
