package com.google.android.libraries.ads.mobile.sdk.initialization;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class InitializationConfig {
    public static final Companion i = new Companion(0);
    public final String a;
    public final boolean b;
    public final boolean c;
    public final RequestConfiguration d;
    public final Bundle e;
    public final AdapterInitializationConfig f;
    public final String g;
    public final boolean h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public final String a;
        public Bundle b;
        public RequestConfiguration c;
        public boolean d;
        public boolean e;
        public AdapterInitializationConfig f;
        public String g;
        public boolean h;

        public Builder(String str) {
            str.getClass();
            this.a = str;
            this.b = new Bundle();
            this.c = new RequestConfiguration.Builder().b();
        }

        public final InitializationConfig a() {
            return new InitializationConfig(this.a, this.d, this.e, this.c, this.b, this.f, this.g, this.h, 0);
        }
    }

    public InitializationConfig(String str, boolean z, boolean z2, RequestConfiguration requestConfiguration, Bundle bundle, AdapterInitializationConfig adapterInitializationConfig, String str2, boolean z3) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = requestConfiguration;
        this.e = bundle;
        this.f = adapterInitializationConfig;
        this.g = str2;
        this.h = z3;
    }

    public final /* synthetic */ String a() {
        return this.g;
    }

    public final AdapterInitializationConfig b() {
        return this.f;
    }

    public final String c() {
        return this.a;
    }

    public final Bundle d() {
        return this.e;
    }

    public final boolean e() {
        return this.c;
    }

    public final boolean f() {
        return this.b;
    }

    public final RequestConfiguration g() {
        return this.d;
    }

    public final boolean h() {
        return this.h;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ InitializationConfig(String str, boolean z, boolean z2, RequestConfiguration requestConfiguration, Bundle bundle, AdapterInitializationConfig adapterInitializationConfig, String str2, boolean z3, int i2) {
        this(str, z, z2, requestConfiguration, bundle, adapterInitializationConfig, str2, z3);
    }
}
