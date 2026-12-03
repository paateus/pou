package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzba extends AbstractSafeParcelable {
    public final LocationRequest f;
    public final List g;
    public final String h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final String l;
    public final boolean m;
    public boolean n;
    public String o;
    public long p;
    public static final List q = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<zzba> CREATOR = new zzbb();

    public zzba(LocationRequest locationRequest, List list, String str, boolean z, boolean z2, boolean z3, String str2, boolean z4, boolean z5, String str3, long j) {
        this.f = locationRequest;
        this.g = list;
        this.h = str;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = str2;
        this.m = z4;
        this.n = z5;
        this.o = str3;
        this.p = j;
    }

    public static zzba b(String str, LocationRequest locationRequest) {
        return new zzba(locationRequest, q, null, false, false, false, null, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzba) {
            zzba zzbaVar = (zzba) obj;
            if (Objects.a(this.f, zzbaVar.f) && Objects.a(this.g, zzbaVar.g) && Objects.a(this.h, zzbaVar.h) && this.i == zzbaVar.i && this.j == zzbaVar.j && this.k == zzbaVar.k && Objects.a(this.l, zzbaVar.l) && this.m == zzbaVar.m && this.n == zzbaVar.n && Objects.a(this.o, zzbaVar.o)) {
                return true;
            }
        }
        return false;
    }

    public final zzba f(String str) {
        this.o = str;
        return this;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f);
        if (this.h != null) {
            sb.append(" tag=");
            sb.append(this.h);
        }
        if (this.l != null) {
            sb.append(" moduleId=");
            sb.append(this.l);
        }
        if (this.o != null) {
            sb.append(" contextAttributionTag=");
            sb.append(this.o);
        }
        sb.append(" hideAppOps=");
        sb.append(this.i);
        sb.append(" clients=");
        sb.append(this.g);
        sb.append(" forceCoarseLocation=");
        sb.append(this.j);
        if (this.k) {
            sb.append(" exemptFromBackgroundThrottle");
        }
        if (this.m) {
            sb.append(" locationSettingsIgnored");
        }
        if (this.n) {
            sb.append(" inaccurateLocationsDelayed");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.o(parcel, 1, this.f, i, false);
        SafeParcelWriter.u(parcel, 5, this.g, false);
        SafeParcelWriter.q(parcel, 6, this.h, false);
        SafeParcelWriter.c(parcel, 7, this.i);
        SafeParcelWriter.c(parcel, 8, this.j);
        SafeParcelWriter.c(parcel, 9, this.k);
        SafeParcelWriter.q(parcel, 10, this.l, false);
        SafeParcelWriter.c(parcel, 11, this.m);
        SafeParcelWriter.c(parcel, 12, this.n);
        SafeParcelWriter.q(parcel, 13, this.o, false);
        SafeParcelWriter.l(parcel, 14, this.p);
        SafeParcelWriter.b(parcel, iA);
    }
}
