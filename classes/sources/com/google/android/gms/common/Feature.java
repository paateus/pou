package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new zzb();
    public final String f;
    public final int g;
    public final long h;
    public final boolean i;

    public Feature(String str, int i, long j, boolean z) {
        this.f = str;
        this.g = i;
        this.h = j;
        this.i = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (Objects.a(g(), feature.g()) && h() == feature.h() && f() == feature.f()) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.i;
    }

    public String g() {
        return this.f;
    }

    public long h() {
        long j = this.h;
        return j == -1 ? this.g : j;
    }

    public final int hashCode() {
        return Objects.b(g(), Long.valueOf(h()), Boolean.valueOf(f()));
    }

    public final String toString() {
        Objects.ToStringHelper toStringHelperC = Objects.c(this);
        toStringHelperC.a("name", g());
        toStringHelperC.a("version", Long.valueOf(h()));
        toStringHelperC.a("is_fully_rolled_out", Boolean.valueOf(f()));
        return toStringHelperC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.q(parcel, 1, g(), false);
        SafeParcelWriter.i(parcel, 2, this.g);
        SafeParcelWriter.l(parcel, 3, h());
        SafeParcelWriter.c(parcel, 4, f());
        SafeParcelWriter.b(parcel, iA);
    }

    public Feature(String str, long j) {
        this(str, -1, j, false);
    }
}
