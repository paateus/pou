package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pn3 implements defpackage.v14 {
    public final boolean a;
    public final Integer b;
    public final Boolean c;
    public final Integer d;
    public final Boolean e;

    public pn3(boolean z, Integer num, Boolean bool, Integer num2, Boolean bool2) {
        this.a = z;
        this.b = num;
        this.c = bool;
        this.d = num2;
        this.e = bool2;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        if (this.a) {
            signals.f2 = Boolean.TRUE;
            signals.g2 = this.b;
            Boolean bool = this.c;
            if (bool == null || !bool.booleanValue()) {
                bool = null;
            }
            signals.w1 = bool;
            Integer num = this.d;
            signals.x1 = num;
            signals.y1 = num != null ? this.e : null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pn3)) {
            return false;
        }
        pn3 pn3Var = (pn3) obj;
        return this.a == pn3Var.a && vz0.a(this.b, pn3Var.b) && vz0.a(this.c, pn3Var.c) && vz0.a(this.d, pn3Var.d) && vz0.a(this.e, pn3Var.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Integer num = this.b;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.e;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "SwipeableInterstitialSignal(isSwipeableInterstitial=" + this.a + ", maxScreenHoldDurationSeconds=" + this.b + ", customClickGestureEnabled=" + this.c + ", customClickSwipeGestureDirection=" + this.d + ", customClickSwipeGestureTapsAllowed=" + this.e + ")";
    }
}
