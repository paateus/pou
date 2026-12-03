package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.SleepSegmentRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzal extends zza implements zzam {
    public zzal(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void B(zzbc zzbcVar) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, zzbcVar);
        K1(59, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void B1(PendingIntent pendingIntent, zzak zzakVar, String str) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, pendingIntent);
        zzc.d(parcelX0, zzakVar);
        parcelX0.writeString(str);
        K1(2, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void C1(PendingIntent pendingIntent, SleepSegmentRequest sleepSegmentRequest, IStatusCallback iStatusCallback) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, pendingIntent);
        zzc.c(parcelX0, sleepSegmentRequest);
        zzc.d(parcelX0, iStatusCallback);
        K1(79, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final LocationAvailability H(String str) {
        Parcel parcelX0 = x0();
        parcelX0.writeString(str);
        Parcel parcelJ1 = J1(34, parcelX0);
        LocationAvailability locationAvailability = (LocationAvailability) zzc.b(parcelJ1, LocationAvailability.CREATOR);
        parcelJ1.recycle();
        return locationAvailability;
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void H1(boolean z) {
        Parcel parcelX0 = x0();
        zzc.a(parcelX0, z);
        K1(12, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void N0(Location location) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, location);
        K1(13, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void P0(String[] strArr, zzak zzakVar, String str) {
        Parcel parcelX0 = x0();
        parcelX0.writeStringArray(strArr);
        zzc.d(parcelX0, zzakVar);
        parcelX0.writeString(str);
        K1(3, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void U(PendingIntent pendingIntent) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, pendingIntent);
        K1(6, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void a1(zzai zzaiVar) {
        Parcel parcelX0 = x0();
        zzc.d(parcelX0, zzaiVar);
        K1(67, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void f(LocationSettingsRequest locationSettingsRequest, zzao zzaoVar, String str) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, locationSettingsRequest);
        zzc.d(parcelX0, zzaoVar);
        parcelX0.writeString(null);
        K1(63, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void f1(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent, IStatusCallback iStatusCallback) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, activityTransitionRequest);
        zzc.c(parcelX0, pendingIntent);
        zzc.d(parcelX0, iStatusCallback);
        K1(72, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void h0(PendingIntent pendingIntent, IStatusCallback iStatusCallback) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, pendingIntent);
        zzc.d(parcelX0, iStatusCallback);
        K1(69, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final Location i0(String str) {
        Parcel parcelX0 = x0();
        parcelX0.writeString(str);
        Parcel parcelJ1 = J1(80, parcelX0);
        Location location = (Location) zzc.b(parcelJ1, Location.CREATOR);
        parcelJ1.recycle();
        return location;
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void k(PendingIntent pendingIntent, IStatusCallback iStatusCallback) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, pendingIntent);
        zzc.d(parcelX0, iStatusCallback);
        K1(73, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void m1(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, zzak zzakVar) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, geofencingRequest);
        zzc.c(parcelX0, pendingIntent);
        zzc.d(parcelX0, zzakVar);
        K1(57, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final Location v() {
        Parcel parcelJ1 = J1(7, x0());
        Location location = (Location) zzc.b(parcelJ1, Location.CREATOR);
        parcelJ1.recycle();
        return location;
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void v0(com.google.android.gms.location.zzbq zzbqVar, zzak zzakVar) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, zzbqVar);
        zzc.d(parcelX0, zzakVar);
        K1(74, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void w0(long j, boolean z, PendingIntent pendingIntent) {
        Parcel parcelX0 = x0();
        parcelX0.writeLong(j);
        zzc.a(parcelX0, true);
        zzc.c(parcelX0, pendingIntent);
        K1(5, parcelX0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void z0(zzl zzlVar) {
        Parcel parcelX0 = x0();
        zzc.c(parcelX0, zzlVar);
        K1(75, parcelX0);
    }
}
