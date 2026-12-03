package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IInterface;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.SleepSegmentRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface zzam extends IInterface {
    void B(zzbc zzbcVar);

    void B1(PendingIntent pendingIntent, zzak zzakVar, String str);

    void C1(PendingIntent pendingIntent, SleepSegmentRequest sleepSegmentRequest, IStatusCallback iStatusCallback);

    LocationAvailability H(String str);

    void H1(boolean z);

    void N0(Location location);

    void P0(String[] strArr, zzak zzakVar, String str);

    void U(PendingIntent pendingIntent);

    void a1(zzai zzaiVar);

    void f(LocationSettingsRequest locationSettingsRequest, zzao zzaoVar, String str);

    void f1(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent, IStatusCallback iStatusCallback);

    void h0(PendingIntent pendingIntent, IStatusCallback iStatusCallback);

    Location i0(String str);

    void k(PendingIntent pendingIntent, IStatusCallback iStatusCallback);

    void m1(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, zzak zzakVar);

    Location v();

    void v0(com.google.android.gms.location.zzbq zzbqVar, zzak zzakVar);

    void w0(long j, boolean z, PendingIntent pendingIntent);

    void z0(zzl zzlVar);
}
