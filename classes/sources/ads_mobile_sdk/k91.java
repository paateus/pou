package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.iconad.IconAdPlacement;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconAdRequest;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k91 implements defpackage.v14 {
    public final IconRequest a;

    public k91(IconRequest iconRequest) {
        iconRequest.getClass();
        this.a = iconRequest;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        signals.getClass();
        signals.E1 = Boolean.TRUE;
        signals.I1 = this.a.o();
        IconAdPlacement iconAdPlacementD = this.a.d();
        if (iconAdPlacementD != null) {
            signals.G1 = Integer.valueOf(iconAdPlacementD.d());
        }
        IconRequest iconRequest = this.a;
        IconAdRequest iconAdRequest = iconRequest instanceof IconAdRequest ? (IconAdRequest) iconRequest : null;
        Set setE = iconAdRequest != null ? iconAdRequest.E() : null;
        if (setE == null || setE.isEmpty()) {
            return;
        }
        signals.H1 = bw.c0(setE, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k91) && vz0.a(this.a, ((k91) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "IconAdSignal(iconRequest=" + this.a + ")";
    }
}
