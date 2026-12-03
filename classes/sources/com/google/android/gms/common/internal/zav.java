package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new zaw();
    public final int f;
    public final IBinder g;
    public final ConnectionResult h;
    public final boolean i;
    public final boolean j;

    public zav(int i, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.f = i;
        this.g = iBinder;
        this.h = connectionResult;
        this.i = z;
        this.j = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        return this.h.equals(zavVar.h) && Objects.a(g(), zavVar.g());
    }

    public final ConnectionResult f() {
        return this.h;
    }

    public final IAccountAccessor g() {
        IBinder iBinder = this.g;
        if (iBinder == null) {
            return null;
        }
        return IAccountAccessor.Stub.J1(iBinder);
    }

    public final boolean h() {
        return this.i;
    }

    public final boolean j() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f);
        SafeParcelWriter.h(parcel, 2, this.g, false);
        SafeParcelWriter.o(parcel, 3, this.h, i, false);
        SafeParcelWriter.c(parcel, 4, this.i);
        SafeParcelWriter.c(parcel, 5, this.j);
        SafeParcelWriter.b(parcel, iA);
    }
}
