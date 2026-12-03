package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.zav;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new zal();
    public final int f;
    public final ConnectionResult g;
    public final zav h;

    public zak(int i, ConnectionResult connectionResult, zav zavVar) {
        this.f = i;
        this.g = connectionResult;
        this.h = zavVar;
    }

    public final ConnectionResult f() {
        return this.g;
    }

    public final zav g() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f);
        SafeParcelWriter.o(parcel, 2, this.g, i, false);
        SafeParcelWriter.o(parcel, 3, this.h, i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
