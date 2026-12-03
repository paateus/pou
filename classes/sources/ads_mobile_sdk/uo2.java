package ads_mobile_sdk;

import defpackage.ud4;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uo2 {
    public final boolean a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final int f;
    public final String g;
    public final Map h;

    public uo2(boolean z, String str, boolean z2, boolean z3, String str2, int i, String str3, Map map) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        map.getClass();
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = z3;
        this.e = str2;
        this.f = i;
        this.g = str3;
        this.h = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uo2)) {
            return false;
        }
        uo2 uo2Var = (uo2) obj;
        return this.a == uo2Var.a && vz0.a(this.b, uo2Var.b) && this.c == uo2Var.c && this.d == uo2Var.d && vz0.a(this.e, uo2Var.e) && this.f == uo2Var.f && vz0.a(this.g, uo2Var.g) && vz0.a(this.h, uo2Var.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iA = defpackage.r14.a(this.b, r0 * 31, 31);
        ?? r3 = this.c;
        int i = r3;
        if (r3 != 0) {
            i = 1;
        }
        int i2 = (iA + i) * 31;
        boolean z2 = this.d;
        return this.h.hashCode() + defpackage.r14.a(this.g, ud4.a(this.f, defpackage.r14.a(this.e, (i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "PlayPrewarmOptions(enablePrewarming=" + this.a + ", prefetchUrl=" + this.b + ", skipOfflineNotificationFlow=" + this.c + ", enableHsdpService=" + this.d + ", hsdpServiceTargetAppPackageName=" + this.e + ", hsdpInvocationCallbackBitmask=" + this.f + ", hsdpServiceReferrer=" + this.g + ", hsdpServiceExtraQueryParams=" + this.h + ")";
    }
}
