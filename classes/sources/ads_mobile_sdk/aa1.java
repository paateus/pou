package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class aa1 implements defpackage.v14 {
    public final Map a;

    public aa1(Map map) {
        map.getClass();
        this.a = map;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        if (this.a.isEmpty()) {
            return;
        }
        signals.Y1 = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aa1) && vz0.a(this.a, ((aa1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "InMemorySdkCoreDataSignal(inMemorySdkCoreData=" + this.a + ")";
    }
}
