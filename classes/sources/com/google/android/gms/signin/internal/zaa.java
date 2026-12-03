package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zaa extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator<zaa> CREATOR = new zab();
    public final int f;
    public int g;
    public Intent h;

    public zaa(int i, int i2, Intent intent) {
        this.f = i;
        this.g = i2;
        this.h = intent;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status c() {
        return this.g == 0 ? Status.k : Status.o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, i2);
        SafeParcelWriter.i(parcel, 2, this.g);
        SafeParcelWriter.o(parcel, 3, this.h, i, false);
        SafeParcelWriter.b(parcel, iA);
    }

    public zaa() {
        this(2, 0, null);
    }
}
