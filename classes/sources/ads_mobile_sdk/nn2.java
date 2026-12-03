package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nn2 implements defpackage.v14 {
    public final boolean a;

    public nn2(boolean z) {
        this.a = z;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        signals.F1 = Boolean.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nn2) && this.a == ((nn2) obj).a;
    }

    public final int hashCode() {
        boolean z = this.a;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public final String toString() {
        return "PictureInPictureAdSignal(isPipRequest=" + this.a + ")";
    }
}
