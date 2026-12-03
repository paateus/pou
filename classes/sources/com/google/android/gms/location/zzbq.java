package com.google.android.gms.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbq> CREATOR = new zzbr();
    public final List f;
    public final PendingIntent g;
    public final String h;

    public zzbq(List list, PendingIntent pendingIntent, String str) {
        this.f = list == null ? com.google.android.gms.internal.location.zzbs.o() : com.google.android.gms.internal.location.zzbs.q(list);
        this.g = pendingIntent;
        this.h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.s(parcel, 1, this.f, false);
        SafeParcelWriter.o(parcel, 2, this.g, i, false);
        SafeParcelWriter.q(parcel, 3, this.h, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
