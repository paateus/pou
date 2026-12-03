package com.google.android.gms.ads;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdError {
    public static final Companion Companion = new Companion(0);
    public static final String GOOGLE_MOBILE_ADS_DOMAIN = "com.google.android.libraries.ads.mobile.sdk";
    public static final String UNDEFINED_DOMAIN = "undefined";
    public final int a;
    public final String b;
    public final String c;
    public final AdError d;

    public AdError(int i, String str, String str2, AdError adError) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = adError;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AdError)) {
            return false;
        }
        AdError adError = (AdError) obj;
        return this.a == adError.a && vz0.a(this.b, adError.b) && vz0.a(this.c, adError.c) && vz0.a(this.d, adError.d);
    }

    public final AdError getCause() {
        return this.d;
    }

    public final int getCode() {
        return this.a;
    }

    public final String getDomain() {
        return this.c;
    }

    public final String getMessage() {
        return this.b;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdError(int i, String str, String str2) {
        this(i, str, str2, null);
        str.getClass();
        str2.getClass();
    }
}
