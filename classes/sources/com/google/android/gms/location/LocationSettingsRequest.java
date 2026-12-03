package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new zzbl();
    public final List f;
    public final boolean g;
    public final boolean h;
    public zzbj i;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public final ArrayList a = new ArrayList();
        public boolean b = false;
        public boolean c = false;
    }

    public LocationSettingsRequest(List list, boolean z, boolean z2, zzbj zzbjVar) {
        this.f = list;
        this.g = z;
        this.h = z2;
        this.i = zzbjVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.u(parcel, 1, Collections.unmodifiableList(this.f), false);
        SafeParcelWriter.c(parcel, 2, this.g);
        SafeParcelWriter.c(parcel, 3, this.h);
        SafeParcelWriter.o(parcel, 5, this.i, i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
