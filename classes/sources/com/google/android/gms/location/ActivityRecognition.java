package com.google.android.gms.location;

import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ActivityRecognition {
    public static final Api a;
    public static final ActivityRecognitionApi b;
    public static final Api.ClientKey c;
    public static final Api.AbstractClientBuilder d;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        c = clientKey;
        zza zzaVar = new zza();
        d = zzaVar;
        a = new Api("ActivityRecognition.API", zzaVar, clientKey);
        b = new com.google.android.gms.internal.location.zzg();
    }

    private ActivityRecognition() {
    }
}
