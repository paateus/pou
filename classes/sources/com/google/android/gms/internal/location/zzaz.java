package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.StatusCallback;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzaz extends zzi {
    public final zzav g;

    public zzaz(Context context, Looper looper, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, String str, ClientSettings clientSettings) {
        super(context, looper, connectionCallbacks, onConnectionFailedListener, str, clientSettings);
        this.g = new zzav(context, this.f);
    }

    public final void A(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, BaseImplementation.ResultHolder resultHolder) {
        checkConnected();
        Preconditions.j(geofencingRequest, "geofencingRequest can't be null.");
        Preconditions.j(pendingIntent, "PendingIntent must be specified.");
        Preconditions.j(resultHolder, "ResultHolder not provided.");
        ((zzam) getService()).m1(geofencingRequest, pendingIntent, new zzaw(resultHolder));
    }

    public final void B(com.google.android.gms.location.zzbq zzbqVar, BaseImplementation.ResultHolder resultHolder) {
        checkConnected();
        Preconditions.j(zzbqVar, "removeGeofencingRequest can't be null.");
        Preconditions.j(resultHolder, "ResultHolder not provided.");
        ((zzam) getService()).v0(zzbqVar, new zzax(resultHolder));
    }

    public final void C(PendingIntent pendingIntent, BaseImplementation.ResultHolder resultHolder) {
        checkConnected();
        Preconditions.j(pendingIntent, "PendingIntent must be specified.");
        Preconditions.j(resultHolder, "ResultHolder not provided.");
        ((zzam) getService()).B1(pendingIntent, new zzax(resultHolder), getContext().getPackageName());
    }

    public final void D(List list, BaseImplementation.ResultHolder resultHolder) {
        checkConnected();
        Preconditions.b(list != null && list.size() > 0, "geofenceRequestIds can't be null nor empty.");
        Preconditions.j(resultHolder, "ResultHolder not provided.");
        ((zzam) getService()).P0((String[]) list.toArray(new String[0]), new zzax(resultHolder), getContext().getPackageName());
    }

    public final Location E(String str) {
        boolean zB = ArrayUtils.b(getAvailableFeatures(), com.google.android.gms.location.zzu.c);
        zzav zzavVar = this.g;
        return zB ? zzavVar.a(str) : zzavVar.b();
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final void disconnect() {
        synchronized (this.g) {
            if (isConnected()) {
                try {
                    this.g.n();
                    this.g.o();
                } catch (Exception e) {
                    Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e);
                }
                super.disconnect();
            } else {
                super.disconnect();
            }
        }
    }

    public final LocationAvailability g() {
        return this.g.c();
    }

    public final void h(zzba zzbaVar, ListenerHolder listenerHolder, zzai zzaiVar) {
        synchronized (this.g) {
            this.g.e(zzbaVar, listenerHolder, zzaiVar);
        }
    }

    public final void i(LocationRequest locationRequest, ListenerHolder listenerHolder, zzai zzaiVar) {
        synchronized (this.g) {
            this.g.d(locationRequest, listenerHolder, zzaiVar);
        }
    }

    public final void j(zzba zzbaVar, PendingIntent pendingIntent, zzai zzaiVar) {
        this.g.f(zzbaVar, pendingIntent, zzaiVar);
    }

    public final void k(LocationRequest locationRequest, PendingIntent pendingIntent, zzai zzaiVar) {
        this.g.g(locationRequest, pendingIntent, zzaiVar);
    }

    public final void l(ListenerHolder.ListenerKey listenerKey, zzai zzaiVar) {
        this.g.h(listenerKey, zzaiVar);
    }

    public final void p(PendingIntent pendingIntent, zzai zzaiVar) {
        this.g.j(pendingIntent, zzaiVar);
    }

    public final void q(ListenerHolder.ListenerKey listenerKey, zzai zzaiVar) {
        this.g.i(listenerKey, zzaiVar);
    }

    public final void r(boolean z) {
        this.g.k(z);
    }

    public final void s(Location location) {
        this.g.l(location);
    }

    public final void t(zzai zzaiVar) {
        this.g.m(zzaiVar);
    }

    public final void u(LocationSettingsRequest locationSettingsRequest, BaseImplementation.ResultHolder resultHolder, String str) {
        checkConnected();
        Preconditions.b(locationSettingsRequest != null, "locationSettingsRequest can't be null nor empty.");
        Preconditions.b(resultHolder != null, "listener can't be null.");
        ((zzam) getService()).f(locationSettingsRequest, new zzay(resultHolder), null);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final boolean usesClientTelemetry() {
        return true;
    }

    public final void v(long j, PendingIntent pendingIntent) {
        checkConnected();
        Preconditions.i(pendingIntent);
        Preconditions.b(j >= 0, "detectionIntervalMillis must be >= 0");
        ((zzam) getService()).w0(j, true, pendingIntent);
    }

    public final void w(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent, BaseImplementation.ResultHolder resultHolder) {
        checkConnected();
        Preconditions.j(activityTransitionRequest, "activityTransitionRequest must be specified.");
        Preconditions.j(pendingIntent, "PendingIntent must be specified.");
        Preconditions.j(resultHolder, "ResultHolder not provided.");
        ((zzam) getService()).f1(activityTransitionRequest, pendingIntent, new StatusCallback(resultHolder));
    }

    public final void x(PendingIntent pendingIntent, BaseImplementation.ResultHolder resultHolder) {
        checkConnected();
        Preconditions.j(resultHolder, "ResultHolder not provided.");
        ((zzam) getService()).k(pendingIntent, new StatusCallback(resultHolder));
    }

    public final void y(PendingIntent pendingIntent) {
        checkConnected();
        Preconditions.i(pendingIntent);
        ((zzam) getService()).U(pendingIntent);
    }

    public final void z(PendingIntent pendingIntent, BaseImplementation.ResultHolder resultHolder) {
        checkConnected();
        Preconditions.j(pendingIntent, "PendingIntent must be specified.");
        Preconditions.j(resultHolder, "ResultHolder not provided.");
        ((zzam) getService()).h0(pendingIntent, new StatusCallback(resultHolder));
    }
}
