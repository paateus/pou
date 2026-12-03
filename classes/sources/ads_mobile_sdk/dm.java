package ads_mobile_sdk;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.PersonallyIdentifiableInformation;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dm implements defpackage.v14 {
    public final AppSetIdInfo a;

    public dm(AppSetIdInfo appSetIdInfo) {
        this.a = appSetIdInfo;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        AppSetIdInfo appSetIdInfo = this.a;
        if (appSetIdInfo != null) {
            PersonallyIdentifiableInformation personallyIdentifiableInformation = signals.T;
            personallyIdentifiableInformation.a = appSetIdInfo.a();
            personallyIdentifiableInformation.b = Integer.valueOf(this.a.b());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dm) && vz0.a(this.a, ((dm) obj).a);
    }

    public final int hashCode() {
        AppSetIdInfo appSetIdInfo = this.a;
        if (appSetIdInfo == null) {
            return 0;
        }
        return appSetIdInfo.hashCode();
    }

    public final String toString() {
        return "AppSetIdInfoSignal(appSetIdInfo=" + this.a + ")";
    }
}
