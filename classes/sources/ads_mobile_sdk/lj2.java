package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.PersonallyIdentifiableInformation;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lj2 implements defpackage.v14 {
    public final u41 a;

    public lj2(u41 u41Var) {
        this.a = u41Var;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        String str;
        signals.getClass();
        u41 u41Var = this.a;
        if (u41Var == null || (str = u41Var.a) == null) {
            return;
        }
        long j = u41Var.b;
        if (j > 0) {
            long j2 = (j - 978307200000L) / 1000;
            PersonallyIdentifiableInformation personallyIdentifiableInformation = signals.T;
            personallyIdentifiableInformation.c = str;
            personallyIdentifiableInformation.d = Long.valueOf(j);
            personallyIdentifiableInformation.e = j2 < 0 ? 0L : Long.valueOf(j2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lj2) && vz0.a(this.a, ((lj2) obj).a);
    }

    public final int hashCode() {
        u41 u41Var = this.a;
        if (u41Var == null) {
            return 0;
        }
        return u41Var.hashCode();
    }

    public final String toString() {
        return "PerAppIdV1Signal(paidV1Info=" + this.a + ")";
    }
}
