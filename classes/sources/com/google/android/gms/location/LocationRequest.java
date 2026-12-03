package com.google.android.gms.location;

import ads_mobile_sdk.fh;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new zzbf();
    public int f;
    public long g;
    public long h;
    public boolean i;
    public long j;
    public int k;
    public float l;
    public long m;
    public boolean n;

    @Deprecated
    public LocationRequest() {
        this.f = fh.U0;
        this.g = 3600000L;
        this.h = 600000L;
        this.i = false;
        this.j = Long.MAX_VALUE;
        this.k = Integer.MAX_VALUE;
        this.l = 0.0f;
        this.m = 0L;
        this.n = false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f == locationRequest.f && this.g == locationRequest.g && this.h == locationRequest.h && this.i == locationRequest.i && this.j == locationRequest.j && this.k == locationRequest.k && this.l == locationRequest.l && f() == locationRequest.f() && this.n == locationRequest.n) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        long j = this.m;
        long j2 = this.g;
        return j < j2 ? j2 : j;
    }

    public int hashCode() {
        return Objects.b(Integer.valueOf(this.f), Long.valueOf(this.g), Float.valueOf(this.l), Long.valueOf(this.m));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request[");
        int i = this.f;
        sb.append(i != 100 ? i != 102 ? i != 104 ? i != 105 ? "???" : "PRIORITY_NO_POWER" : "PRIORITY_LOW_POWER" : "PRIORITY_BALANCED_POWER_ACCURACY" : "PRIORITY_HIGH_ACCURACY");
        if (this.f != 105) {
            sb.append(" requested=");
            sb.append(this.g);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.h);
        sb.append("ms");
        if (this.m > this.g) {
            sb.append(" maxWait=");
            sb.append(this.m);
            sb.append("ms");
        }
        if (this.l > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(this.l);
            sb.append("m");
        }
        long j = this.j;
        if (j != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(j - jElapsedRealtime);
            sb.append("ms");
        }
        if (this.k != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.k);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, this.f);
        SafeParcelWriter.l(parcel, 2, this.g);
        SafeParcelWriter.l(parcel, 3, this.h);
        SafeParcelWriter.c(parcel, 4, this.i);
        SafeParcelWriter.l(parcel, 5, this.j);
        SafeParcelWriter.i(parcel, 6, this.k);
        SafeParcelWriter.g(parcel, 7, this.l);
        SafeParcelWriter.l(parcel, 8, this.m);
        SafeParcelWriter.c(parcel, 9, this.n);
        SafeParcelWriter.b(parcel, iA);
    }

    public LocationRequest(int i, long j, long j2, boolean z, long j3, int i2, float f, long j4, boolean z2) {
        this.f = i;
        this.g = j;
        this.h = j2;
        this.i = z;
        this.j = j3;
        this.k = i2;
        this.l = f;
        this.m = j4;
        this.n = z2;
    }
}
