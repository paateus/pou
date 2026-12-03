package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import defpackage.ud4;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ak1 {
    public final String a;
    public final List b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;
    public final AdChoicesPlacement g;
    public final boolean h;

    public ak1(String str, List list, int i, int i2, int i3, long j, AdChoicesPlacement adChoicesPlacement, boolean z) {
        str.getClass();
        list.getClass();
        adChoicesPlacement.getClass();
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = j;
        this.g = adChoicesPlacement;
        this.h = z;
    }

    public final long a() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak1)) {
            return false;
        }
        ak1 ak1Var = (ak1) obj;
        return vz0.a(this.a, ak1Var.a) && vz0.a(this.b, ak1Var.b) && this.c == ak1Var.c && this.d == ak1Var.d && this.e == ak1Var.e && s80.s(this.f, ak1Var.f) && this.g == ak1Var.g && this.h == ak1Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + ((s80.G(this.f) + ud4.a(this.e, ud4.a(this.d, ud4.a(this.c, defpackage.eq3.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31)) * 31;
        boolean z = this.h;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final String toString() {
        return "InternalAttributionInfo(text=" + this.a + ", icons=" + this.b + ", backgroundColor=" + this.c + ", textColor=" + this.d + ", textSize=" + this.e + ", animationInterval=" + s80.U(this.f) + ", attributionInfoPlacement=" + this.g + ", allowPubRendering=" + this.h + ")";
    }
}
