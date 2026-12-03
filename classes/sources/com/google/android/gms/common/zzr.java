package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new zzs();
    public final boolean f;
    public final String g;
    public final int h;
    public final int i;
    public final long j;

    public zzr(boolean z, String str, int i, int i2, long j) {
        this.f = z;
        this.g = str;
        this.h = zzz.a(i) - 1;
        this.i = zzc.a(i2) - 1;
        this.j = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.c(parcel, 1, this.f);
        SafeParcelWriter.q(parcel, 2, this.g, false);
        SafeParcelWriter.i(parcel, 3, this.h);
        SafeParcelWriter.i(parcel, 4, this.i);
        SafeParcelWriter.l(parcel, 5, this.j);
        SafeParcelWriter.b(parcel, iA);
    }
}
