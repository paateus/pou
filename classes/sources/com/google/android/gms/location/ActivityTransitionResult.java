package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ActivityTransitionResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionResult> CREATOR = new zzp();
    public final List f;
    public Bundle g;

    public ActivityTransitionResult(List list) {
        this.g = null;
        Preconditions.j(list, "transitionEvents list can't be null.");
        if (!list.isEmpty()) {
            for (int i = 1; i < list.size(); i++) {
                Preconditions.a(((ActivityTransitionEvent) list.get(i)).g() >= ((ActivityTransitionEvent) list.get(i + (-1))).g());
            }
        }
        this.f = Collections.unmodifiableList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f.equals(((ActivityTransitionResult) obj).f);
    }

    public List f() {
        return this.f;
    }

    public int hashCode() {
        return this.f.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Preconditions.i(parcel);
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.u(parcel, 1, f(), false);
        SafeParcelWriter.d(parcel, 2, this.g, false);
        SafeParcelWriter.b(parcel, iA);
    }

    public ActivityTransitionResult(List list, Bundle bundle) {
        this(list);
        this.g = bundle;
    }
}
