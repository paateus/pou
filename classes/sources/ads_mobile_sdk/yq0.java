package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yq0 implements defpackage.v14 {
    public final String a;

    public yq0(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        if (es2.f0(this.a)) {
            return;
        }
        signals.l1 = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yq0) && vz0.a(this.a, ((yq0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ExperimentIdsSignal(experimentIds=" + this.a + ")";
    }
}
