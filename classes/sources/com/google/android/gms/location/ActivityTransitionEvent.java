package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ActivityTransitionEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = new zzm();
    public final int f;
    public final int g;
    public final long h;

    public ActivityTransitionEvent(int i, int i2, long j) {
        ActivityTransition.h(i2);
        this.f = i;
        this.g = i2;
        this.h = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransitionEvent)) {
            return false;
        }
        ActivityTransitionEvent activityTransitionEvent = (ActivityTransitionEvent) obj;
        return this.f == activityTransitionEvent.f && this.g == activityTransitionEvent.g && this.h == activityTransitionEvent.h;
    }

    public int f() {
        return this.f;
    }

    public long g() {
        return this.h;
    }

    public int h() {
        return this.g;
    }

    public int hashCode() {
        return Objects.b(Integer.valueOf(this.f), Integer.valueOf(this.g), Long.valueOf(this.h));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.f;
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("ActivityType ");
        sb2.append(i);
        sb.append(sb2.toString());
        sb.append(" ");
        int i2 = this.g;
        StringBuilder sb3 = new StringBuilder(26);
        sb3.append("TransitionType ");
        sb3.append(i2);
        sb.append(sb3.toString());
        sb.append(" ");
        long j = this.h;
        StringBuilder sb4 = new StringBuilder(41);
        sb4.append("ElapsedRealTimeNanos ");
        sb4.append(j);
        sb.append(sb4.toString());
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Preconditions.i(parcel);
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, f());
        SafeParcelWriter.i(parcel, 2, h());
        SafeParcelWriter.l(parcel, 3, g());
        SafeParcelWriter.b(parcel, iA);
    }
}
