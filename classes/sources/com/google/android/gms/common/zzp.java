package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new zzq();
    public final String f;
    public final boolean g;
    public final boolean h;
    public final Context i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    public zzp(String str, boolean z, boolean z2, IBinder iBinder, boolean z3, boolean z4, boolean z5) {
        this.f = str;
        this.g = z;
        this.h = z2;
        this.i = (Context) ObjectWrapper.K1(IObjectWrapper.Stub.J1(iBinder));
        this.j = z3;
        this.k = z4;
        this.l = z5;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.q(parcel, 1, str, false);
        SafeParcelWriter.c(parcel, 2, this.g);
        SafeParcelWriter.c(parcel, 3, this.h);
        SafeParcelWriter.h(parcel, 4, ObjectWrapper.L1(this.i), false);
        SafeParcelWriter.c(parcel, 5, this.j);
        SafeParcelWriter.c(parcel, 6, this.k);
        SafeParcelWriter.c(parcel, 8, this.l);
        SafeParcelWriter.b(parcel, iA);
    }
}
