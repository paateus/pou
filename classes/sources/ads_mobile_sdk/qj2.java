package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.PersonallyIdentifiableInformation;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qj2 implements defpackage.v14 {
    public final pj2 a;

    public qj2(pj2 pj2Var) {
        this.a = pj2Var;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        u41 u41Var;
        String str;
        signals.getClass();
        pj2 pj2Var = this.a;
        if (pj2Var == null || (u41Var = pj2Var.a) == null || (str = u41Var.a) == null) {
            return;
        }
        long j = u41Var.b;
        if (j > 0) {
            PersonallyIdentifiableInformation personallyIdentifiableInformation = signals.T;
            personallyIdentifiableInformation.f = str;
            personallyIdentifiableInformation.g = Long.valueOf(j);
            personallyIdentifiableInformation.i = Boolean.valueOf(this.a.b);
            personallyIdentifiableInformation.h = Boolean.valueOf(this.a.c);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qj2) && vz0.a(this.a, ((qj2) obj).a);
    }

    public final int hashCode() {
        pj2 pj2Var = this.a;
        if (pj2Var == null) {
            return 0;
        }
        return pj2Var.hashCode();
    }

    public final String toString() {
        return "PerAppIdV2Signal(paidV2=" + this.a + ")";
    }
}
