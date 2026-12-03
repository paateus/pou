package com.google.android.libraries.ads.mobile.sdk.common;

import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b {
    public final String a;
    public final Bundle b;
    public final Map c;
    public final BaseRequest d;

    public b(String str, Bundle bundle, Map map, BaseRequest baseRequest) {
        str.getClass();
        bundle.getClass();
        map.getClass();
        baseRequest.getClass();
        this.a = str;
        this.b = bundle;
        this.c = map;
        this.d = baseRequest;
    }

    public final AdRequest a() {
        return new AdRequest(this.a, this.d.t(), this.d.u(), this.d.v(), this.b, this.d.x(), this.d.y(), this.c, this.d.A(), this.d.B(), this.d.z(), this.d.C());
    }
}
