package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.location.Geofence;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbe extends AbstractSafeParcelable implements Geofence {
    public static final Parcelable.Creator<zzbe> CREATOR = new zzbf();
    public final String f;
    public final long g;
    public final short h;
    public final double i;
    public final double j;
    public final float k;
    public final int l;
    public final int m;
    public final int n;

    public zzbe(String str, int i, short s, double d, double d2, float f, long j, int i2, int i3) {
        if (str == null || str.length() > 100) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "requestId is null or too long: ".concat(strValueOf) : new String("requestId is null or too long: "));
        }
        if (f <= 0.0f) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("invalid radius: ");
            sb.append(f);
            throw new IllegalArgumentException(sb.toString());
        }
        if (d > 90.0d || d < -90.0d) {
            StringBuilder sb2 = new StringBuilder(42);
            sb2.append("invalid latitude: ");
            sb2.append(d);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (d2 > 180.0d || d2 < -180.0d) {
            StringBuilder sb3 = new StringBuilder(43);
            sb3.append("invalid longitude: ");
            sb3.append(d2);
            throw new IllegalArgumentException(sb3.toString());
        }
        int i4 = i & 7;
        if (i4 == 0) {
            StringBuilder sb4 = new StringBuilder(46);
            sb4.append("No supported transition specified: ");
            sb4.append(i);
            throw new IllegalArgumentException(sb4.toString());
        }
        this.h = s;
        this.f = str;
        this.i = d;
        this.j = d2;
        this.k = f;
        this.g = j;
        this.l = i4;
        this.m = i2;
        this.n = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbe) {
            zzbe zzbeVar = (zzbe) obj;
            if (this.k == zzbeVar.k && this.i == zzbeVar.i && this.j == zzbeVar.j && this.h == zzbeVar.h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.i);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.j);
        return ((((((((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.k)) * 31) + this.h) * 31) + this.l;
    }

    public final String toString() {
        Locale locale = Locale.US;
        short s = this.h;
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", s != -1 ? s != 1 ? "UNKNOWN" : "CIRCLE" : "INVALID", this.f.replaceAll("\\p{C}", "?"), Integer.valueOf(this.l), Double.valueOf(this.i), Double.valueOf(this.j), Float.valueOf(this.k), Integer.valueOf(this.m / 1000), Integer.valueOf(this.n), Long.valueOf(this.g));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.q(parcel, 1, this.f, false);
        SafeParcelWriter.l(parcel, 2, this.g);
        SafeParcelWriter.p(parcel, 3, this.h);
        SafeParcelWriter.f(parcel, 4, this.i);
        SafeParcelWriter.f(parcel, 5, this.j);
        SafeParcelWriter.g(parcel, 6, this.k);
        SafeParcelWriter.i(parcel, 7, this.l);
        SafeParcelWriter.i(parcel, 8, this.m);
        SafeParcelWriter.i(parcel, 9, this.n);
        SafeParcelWriter.b(parcel, iA);
    }
}
