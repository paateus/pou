package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* loaded from: /content/classes.dex */
public class PlaceReport extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<PlaceReport> CREATOR = new zza();
    public final int f;
    public final String g;
    public final String h;
    public final String i;

    public PlaceReport(int i, String str, String str2, String str3) {
        this.f = i;
        this.g = str;
        this.h = str2;
        this.i = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PlaceReport)) {
            return false;
        }
        PlaceReport placeReport = (PlaceReport) obj;
        return Objects.a(this.g, placeReport.g) && Objects.a(this.h, placeReport.h) && Objects.a(this.i, placeReport.i);
    }

    public String f() {
        return this.g;
    }

    public String g() {
        return this.h;
    }

    public int hashCode() {
        return Objects.b(this.g, this.h, this.i);
    }

    public String toString() {
        Objects.ToStringHelper toStringHelperC = Objects.c(this);
        toStringHelperC.a("placeId", this.g);
        toStringHelperC.a("tag", this.h);
        if (!"unknown".equals(this.i)) {
            toStringHelperC.a("source", this.i);
        }
        return toStringHelperC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f);
        SafeParcelWriter.q(parcel, 2, f(), false);
        SafeParcelWriter.q(parcel, 3, g(), false);
        SafeParcelWriter.q(parcel, 4, this.i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
