package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zag extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator<zag> CREATOR = new zah();
    public final List f;
    public final String g;

    public zag(List list, String str) {
        this.f = list;
        this.g = str;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status c() {
        return this.g != null ? Status.k : Status.o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.s(parcel, 1, list, false);
        SafeParcelWriter.q(parcel, 2, this.g, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
