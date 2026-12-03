package com.google.android.libraries.ads.mobile.sdk.common;

import android.os.Bundle;
import com.google.android.gms.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@KeepForSdk
/* loaded from: /content/classes.dex */
public abstract class BaseRequest {
    public final String a;
    public final Set b;
    public final String c;
    public final Map d;
    public final Bundle e;
    public final Set f;
    public final Set g;
    public final Map h;
    public final String i;
    public final String j;
    public final long k;
    public final boolean l;

    public /* synthetic */ BaseRequest(String str, Set set, String str2, Map map, Bundle bundle, Set set2, Set set3, Map map2, String str3, String str4, long j, boolean z, int i, d50 d50Var) {
        this(str, set, (i & 4) != 0 ? null : str2, map, bundle, set2, set3, map2, (i & 256) != 0 ? null : str3, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? 0L : j, (i & 2048) != 0 ? false : z);
    }

    public final String A() {
        return this.i;
    }

    public final String B() {
        return this.j;
    }

    public final boolean C() {
        return this.l;
    }

    public final Bundle q(Class cls) {
        cls.getClass();
        return vz0.a(cls, AdMobAdapter.class) ? this.e : (Bundle) this.h.get(cls.getName());
    }

    public final Map r() {
        return this.h;
    }

    public String s() {
        return this.a;
    }

    public final Set t() {
        return this.b;
    }

    public final String u() {
        return this.c;
    }

    public final Map v() {
        return this.d;
    }

    public final Bundle w() {
        return this.e;
    }

    public final Set x() {
        return this.f;
    }

    public final Set y() {
        return this.g;
    }

    public final long z() {
        return this.k;
    }

    public BaseRequest(String str, Set set, String str2, Map map, Bundle bundle, Set set2, Set set3, Map map2, String str3, String str4, long j, boolean z) {
        set.getClass();
        map.getClass();
        bundle.getClass();
        set2.getClass();
        set3.getClass();
        map2.getClass();
        this.a = str;
        this.b = set;
        this.c = str2;
        this.d = map;
        this.e = bundle;
        this.f = set2;
        this.g = set3;
        this.h = map2;
        this.i = str3;
        this.j = str4;
        this.k = j;
        this.l = z;
    }
}
