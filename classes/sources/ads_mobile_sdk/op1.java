package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class op1 implements defpackage.v14 {
    public final Boolean a;

    public op1(Boolean bool) {
        this.a = bool;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        Boolean bool = this.a;
        if (bool != null) {
            signals.V1 = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof op1) && vz0.a(this.a, ((op1) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "IsDeviceHeldSignal(isHeld=" + this.a + ")";
    }
}
