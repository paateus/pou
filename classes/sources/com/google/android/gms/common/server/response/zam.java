package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new zak();
    public final int f;
    public final String g;
    public final FastJsonResponse.Field h;

    public zam(String str, FastJsonResponse.Field field) {
        this.f = 1;
        this.g = str;
        this.h = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, i2);
        SafeParcelWriter.q(parcel, 2, this.g, false);
        SafeParcelWriter.o(parcel, 3, this.h, i, false);
        SafeParcelWriter.b(parcel, iA);
    }

    public zam(int i, String str, FastJsonResponse.Field field) {
        this.f = i;
        this.g = str;
        this.h = field;
    }
}
