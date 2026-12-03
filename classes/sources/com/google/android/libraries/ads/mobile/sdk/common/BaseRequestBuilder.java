package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.f01;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@KeepForSdk
/* loaded from: /content/classes.dex */
public abstract class BaseRequestBuilder<T extends BaseRequestBuilder<T>> {
    public String a;
    public String c;
    public String i;
    public String j;
    public long k;
    public boolean l;
    public final LinkedHashSet b = new LinkedHashSet();
    public final LinkedHashMap d = new LinkedHashMap();
    public Bundle e = new Bundle();
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final LinkedHashMap h = new LinkedHashMap();

    public BaseRequestBuilder(String str) {
        this.a = str;
    }

    public final LinkedHashMap a() {
        return this.h;
    }

    public final BaseRequestBuilder b(String str) {
        str.getClass();
        this.b.add(str);
        return q();
    }

    public final BaseRequestBuilder c(String str) {
        str.getClass();
        this.f.add(str);
        return q();
    }

    public final String d() {
        return this.a;
    }

    public final LinkedHashSet e() {
        return this.b;
    }

    public final String f() {
        return this.c;
    }

    public final LinkedHashMap g() {
        return this.d;
    }

    public final Bundle h() {
        return this.e;
    }

    public final HashSet i() {
        return this.f;
    }

    public final HashSet j() {
        return this.g;
    }

    public final long k() {
        return this.k;
    }

    public final String l() {
        return this.i;
    }

    public final String m() {
        return this.j;
    }

    public final boolean n() {
        return this.l;
    }

    public final BaseRequestBuilder o(Class cls, Bundle bundle) {
        cls.getClass();
        bundle.getClass();
        if (vz0.a(cls, AdMobAdapter.class)) {
            if (Build.VERSION.SDK_INT >= 26) {
                Bundle bundleDeepCopy = bundle.deepCopy();
                bundleDeepCopy.getClass();
                this.e = bundleDeepCopy;
            } else {
                this.e = bundle;
            }
            return q();
        }
        int i = Build.VERSION.SDK_INT;
        LinkedHashMap linkedHashMap = this.h;
        if (i >= 26) {
            String name = cls.getName();
            Bundle bundleDeepCopy2 = bundle.deepCopy();
            bundleDeepCopy2.getClass();
            linkedHashMap.put(name, bundleDeepCopy2);
        } else {
            linkedHashMap.put(cls.getName(), bundle);
        }
        return q();
    }

    public final BaseRequestBuilder p(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.d.put(str, str2);
        return q();
    }

    public abstract BaseRequestBuilder q();

    public final BaseRequestBuilder r(String str) {
        str.getClass();
        if (str.length() > 0) {
            this.c = str;
            return q();
        }
        kn.a("Content URL must be non-empty.");
        return null;
    }

    public final BaseRequestBuilder s(Bundle bundle) {
        bundle.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            bundle = bundle.deepCopy();
            bundle.getClass();
        }
        this.e = bundle;
        return q();
    }

    public final BaseRequestBuilder t(Set set) {
        set.getClass();
        this.g.clear();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.length() == 0) {
                f01.c("Neighboring content URL should not be empty.", null);
            } else {
                this.g.add(str);
            }
        }
        return q();
    }

    public final BaseRequestBuilder u(String str) {
        str.getClass();
        this.i = str;
        return q();
    }
}
