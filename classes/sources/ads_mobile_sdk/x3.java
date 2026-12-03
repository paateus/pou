package ads_mobile_sdk;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.PersonallyIdentifiableInformation;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x3 implements defpackage.v14 {
    public final AdvertisingIdClient.Info a;

    public x3(AdvertisingIdClient.Info info) {
        this.a = info;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        AdvertisingIdClient.Info info = this.a;
        if (info != null) {
            PersonallyIdentifiableInformation personallyIdentifiableInformation = signals.T;
            personallyIdentifiableInformation.j = info.getId();
            personallyIdentifiableInformation.k = Boolean.valueOf(this.a.isLimitAdTrackingEnabled());
            personallyIdentifiableInformation.l = "adid";
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x3) && vz0.a(this.a, ((x3) obj).a);
    }

    public final int hashCode() {
        AdvertisingIdClient.Info info = this.a;
        if (info == null) {
            return 0;
        }
        return info.hashCode();
    }

    public final String toString() {
        return "AdIdInfoSignal(adIdInfo=" + this.a + ")";
    }
}
