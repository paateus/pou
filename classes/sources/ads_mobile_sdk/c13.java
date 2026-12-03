package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.AdUnitQualitySignals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AppStats;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.QualitySignals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c13 implements defpackage.v14 {
    public final AppStats a;
    public final int b;
    public final AdUnitQualitySignals c;

    public c13(AppStats appStats, int i, AdUnitQualitySignals adUnitQualitySignals) {
        appStats.getClass();
        adUnitQualitySignals.getClass();
        this.a = appStats;
        this.b = i;
        this.c = adUnitQualitySignals;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        int i = this.b;
        if (i > 0) {
            signals.C1 = Integer.valueOf(i);
        }
        signals.U = new QualitySignals(this.a);
        signals.o1 = this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c13)) {
            return false;
        }
        c13 c13Var = (c13) obj;
        return vz0.a(this.a, c13Var.a) && this.b == c13Var.b && vz0.a(this.c, c13Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ud4.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "QualitySignal(appStats=" + this.a + ", numberOfRegisteredWebViews=" + this.b + ", adUnitQualitySignals=" + this.c + ")";
    }
}
