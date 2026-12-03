package com.google.android.gms.location;

import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class LocationServices {
    public static final Api a;
    public static final FusedLocationProviderApi b;
    public static final GeofencingApi c;
    public static final SettingsApi d;
    public static final Api.ClientKey e;
    public static final Api.AbstractClientBuilder f;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        e = clientKey;
        zzbh zzbhVar = new zzbh();
        f = zzbhVar;
        a = new Api("LocationServices.API", zzbhVar, clientKey);
        b = new com.google.android.gms.internal.location.zzz();
        c = new com.google.android.gms.internal.location.zzaf();
        d = new com.google.android.gms.internal.location.zzbi();
    }

    private LocationServices() {
    }
}
