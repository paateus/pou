package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class Common {
    public static final Api.ClientKey a;
    public static final Api b;
    public static final Api.AbstractClientBuilder c;
    public static final zae d;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        a = clientKey;
        zab zabVar = new zab();
        c = zabVar;
        b = new Api("Common.API", zabVar, clientKey);
        d = new zae();
    }
}
