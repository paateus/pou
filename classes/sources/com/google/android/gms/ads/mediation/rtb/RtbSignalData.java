package com.google.android.gms.ads.mediation.rtb;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import defpackage.eq3;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class RtbSignalData {
    public final Context a;
    public final List b;
    public final Bundle c;
    public final AdSize d;

    public RtbSignalData(Context context, List<MediationConfiguration> list, Bundle bundle, AdSize adSize) {
        context.getClass();
        list.getClass();
        bundle.getClass();
        this.a = context;
        this.b = list;
        this.c = bundle;
        this.d = adSize;
    }

    public final Context component1() {
        return this.a;
    }

    public final List<MediationConfiguration> component2() {
        return this.b;
    }

    public final Bundle component3() {
        return this.c;
    }

    public final AdSize component4() {
        return this.d;
    }

    public final RtbSignalData copy(Context context, List<MediationConfiguration> list, Bundle bundle, AdSize adSize) {
        context.getClass();
        list.getClass();
        bundle.getClass();
        return new RtbSignalData(context, list, bundle, adSize);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RtbSignalData)) {
            return false;
        }
        RtbSignalData rtbSignalData = (RtbSignalData) obj;
        return vz0.a(this.a, rtbSignalData.a) && vz0.a(this.b, rtbSignalData.b) && vz0.a(this.c, rtbSignalData.c) && vz0.a(this.d, rtbSignalData.d);
    }

    public final AdSize getAdSize() {
        return this.d;
    }

    public final MediationConfiguration getConfiguration() {
        return (MediationConfiguration) bw.W(this.b);
    }

    public final List<MediationConfiguration> getConfigurations() {
        return this.b;
    }

    public final Context getContext() {
        return this.a;
    }

    public final Bundle getNetworkExtras() {
        return this.c;
    }

    public int hashCode() {
        int iHashCode = (this.c.hashCode() + eq3.a(this.b, this.a.hashCode() * 31, 31)) * 31;
        AdSize adSize = this.d;
        return iHashCode + (adSize == null ? 0 : adSize.hashCode());
    }

    public String toString() {
        return "RtbSignalData(context=" + this.a + ", configurations=" + this.b + ", networkExtras=" + this.c + ", adSize=" + this.d + ")";
    }
}
