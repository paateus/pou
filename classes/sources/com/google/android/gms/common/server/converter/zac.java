package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new zae();
    public final int f;
    public final String g;
    public final int h;

    public zac(String str, int i) {
        this.f = 1;
        this.g = str;
        this.h = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, i2);
        SafeParcelWriter.q(parcel, 2, this.g, false);
        SafeParcelWriter.i(parcel, 3, this.h);
        SafeParcelWriter.b(parcel, iA);
    }

    public zac(int i, String str, int i2) {
        this.f = i;
        this.g = str;
        this.h = i2;
    }
}
