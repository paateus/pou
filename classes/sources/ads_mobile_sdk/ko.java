package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ko {
    public final String a;
    public final AdRequest b;
    public final j53 c;
    public final int d;
    public final om2 e;
    public final long f;
    public final long g;
    public b21 h;

    public ko(String str, AdRequest adRequest, j53 j53Var, int i, om2 om2Var, long j, long j2, defpackage.dx dxVar) {
        str.getClass();
        adRequest.getClass();
        j53Var.getClass();
        om2Var.getClass();
        dxVar.getClass();
        this.a = str;
        this.b = adRequest;
        this.c = j53Var;
        this.d = i;
        this.e = om2Var;
        this.f = j;
        this.g = j2;
        this.h = dxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ko)) {
            return false;
        }
        ko koVar = (ko) obj;
        return vz0.a(this.a, koVar.a) && vz0.a(this.b, koVar.b) && this.c == koVar.c && this.d == koVar.d && vz0.a(this.e, koVar.e) && this.f == koVar.f && this.g == koVar.g && vz0.a(this.h, koVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((Long.hashCode(this.g) + ((Long.hashCode(this.f) + ((this.e.hashCode() + ud4.a(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AutoRefreshEntry(webProperty=" + this.a + ", adRequest=" + this.b + ", requestType=" + this.c + ", numberOfAdsRequested=" + this.d + ", token=" + this.e + ", scheduleTimeMs=" + this.f + ", targetExecutionTimeMs=" + this.g + ", job=" + this.h + ")";
    }
}
