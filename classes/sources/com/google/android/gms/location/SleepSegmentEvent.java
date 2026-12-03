package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class SleepSegmentEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SleepSegmentEvent> CREATOR = new zzbv();
    public final long f;
    public final long g;
    public final int h;
    public final int i;
    public final int j;

    public SleepSegmentEvent(long j, long j2, int i, int i2, int i3) {
        Preconditions.b(j <= j2, "endTimeMillis must be greater than or equal to startTimeMillis");
        this.f = j;
        this.g = j2;
        this.h = i;
        this.i = i2;
        this.j = i3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SleepSegmentEvent) {
            SleepSegmentEvent sleepSegmentEvent = (SleepSegmentEvent) obj;
            if (this.f == sleepSegmentEvent.g() && this.g == sleepSegmentEvent.f() && this.h == sleepSegmentEvent.h() && this.i == sleepSegmentEvent.i && this.j == sleepSegmentEvent.j) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        return this.g;
    }

    public long g() {
        return this.f;
    }

    public int h() {
        return this.h;
    }

    public int hashCode() {
        return Objects.b(Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf(this.h));
    }

    public String toString() {
        long j = this.f;
        long j2 = this.g;
        int i = this.h;
        StringBuilder sb = new StringBuilder(84);
        sb.append("startMillis=");
        sb.append(j);
        sb.append(", endMillis=");
        sb.append(j2);
        sb.append(", status=");
        sb.append(i);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Preconditions.i(parcel);
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.l(parcel, 1, g());
        SafeParcelWriter.l(parcel, 2, f());
        SafeParcelWriter.i(parcel, 3, h());
        SafeParcelWriter.i(parcel, 4, this.i);
        SafeParcelWriter.i(parcel, 5, this.j);
        SafeParcelWriter.b(parcel, iA);
    }
}
