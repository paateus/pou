package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class SdkEnvironment {

    @SerializedName("instant_app")
    public Boolean a;

    @SerializedName("is_privileged_process")
    public boolean b;

    public SdkEnvironment(Boolean bool, boolean z) {
        this.a = bool;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkEnvironment)) {
            return false;
        }
        SdkEnvironment sdkEnvironment = (SdkEnvironment) obj;
        return vz0.a(this.a, sdkEnvironment.a) && this.b == sdkEnvironment.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        boolean z = this.b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final String toString() {
        return "SdkEnvironment(isInstantApp=" + this.a + ", isPrivilegedProcess=" + this.b + ")";
    }

    public SdkEnvironment() {
        this(0);
    }

    public /* synthetic */ SdkEnvironment(int i) {
        this(null, false);
    }
}
