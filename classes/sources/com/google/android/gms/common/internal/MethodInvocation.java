package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new zan();
    public final int f;
    public final int g;
    public final int h;
    public final long i;
    public final long j;
    public final String k;
    public final String l;
    public final int m;
    public final int n;

    public MethodInvocation(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = j;
        this.j = j2;
        this.k = str;
        this.l = str2;
        this.m = i4;
        this.n = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, i2);
        SafeParcelWriter.i(parcel, 2, this.g);
        SafeParcelWriter.i(parcel, 3, this.h);
        SafeParcelWriter.l(parcel, 4, this.i);
        SafeParcelWriter.l(parcel, 5, this.j);
        SafeParcelWriter.q(parcel, 6, this.k, false);
        SafeParcelWriter.q(parcel, 7, this.l, false);
        SafeParcelWriter.i(parcel, 8, this.m);
        SafeParcelWriter.i(parcel, 9, this.n);
        SafeParcelWriter.b(parcel, iA);
    }
}
