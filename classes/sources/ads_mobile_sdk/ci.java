package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.PersonallyIdentifiableInformation;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ci implements defpackage.v14 {
    public final String a;
    public final Boolean b;

    public ci(String str, Boolean bool) {
        this.a = str;
        this.b = bool;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        String str = this.a;
        if (str != null) {
            PersonallyIdentifiableInformation personallyIdentifiableInformation = signals.T;
            personallyIdentifiableInformation.n = str;
            personallyIdentifiableInformation.o = this.b;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci)) {
            return false;
        }
        ci ciVar = (ci) obj;
        return vz0.a(this.a, ciVar.a) && vz0.a(this.b, ciVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "AmazonFireAdIdSignal(advertisingId=" + this.a + ", limitAdTracking=" + this.b + ")";
    }
}
