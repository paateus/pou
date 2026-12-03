package com.google.android.libraries.ads.mobile.sdk.common;

import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import defpackage.r14;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class MediationAdError extends BaseError<Integer> {
    public static final Companion d = new Companion(0);

    @SerializedName("Code")
    private final int a;

    @SerializedName("Message")
    private final String b;

    @SerializedName("Domain")
    private final String c;

    public MediationAdError(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public Integer a() {
        return Integer.valueOf(this.a);
    }

    public final String b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediationAdError)) {
            return false;
        }
        MediationAdError mediationAdError = (MediationAdError) obj;
        return this.a == mediationAdError.a && vz0.a(this.b, mediationAdError.b) && vz0.a(this.c, mediationAdError.c);
    }

    public int hashCode() {
        return this.c.hashCode() + r14.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public String toString() {
        String json = new GsonBuilder().setPrettyPrinting().serializeNulls().create().toJson(this);
        json.getClass();
        return json;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }
}
