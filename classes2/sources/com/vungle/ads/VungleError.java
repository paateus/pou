package com.vungle.ads;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.s;
import defpackage.d50;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class VungleError extends Exception {
    public final Sdk.SDKError.Reason a;
    public final String b;
    public final int c;
    public s d;

    public VungleError(Sdk.SDKError.Reason reason, String str) {
        super(str);
        this.a = reason;
        this.b = str;
        this.c = reason.getNumber();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!vz0.a(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        VungleError vungleError = (VungleError) obj;
        return this.a == vungleError.a && vz0.a(this.b, vungleError.b) && vz0.a(this.d, vungleError.d);
    }

    public final int getCode() {
        return this.c;
    }

    public final String getErrorMessage() {
        return this.b;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        s sVar = this.d;
        return iHashCode + (sVar != null ? sVar.hashCode() : 0);
    }

    public final VungleError logError$vungle_ads_release() {
        logErrorNoReturnValue$vungle_ads_release();
        return this;
    }

    public final void logErrorNoReturnValue$vungle_ads_release() {
        AnalyticsClient.INSTANCE.c(this.a, this.b, this.d);
    }

    public final VungleError setLogEntry$vungle_ads_release(s sVar) {
        this.d = sVar;
        return this;
    }

    public /* synthetic */ VungleError(Sdk.SDKError.Reason reason, String str, d50 d50Var) {
        this(reason, str);
    }
}
