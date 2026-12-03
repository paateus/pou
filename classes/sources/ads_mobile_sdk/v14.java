package ads_mobile_sdk;

import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v14 {
    public final u14 a;
    public final int b;
    public final int c;
    public final boolean d;

    public /* synthetic */ v14(u14 u14Var, int i, int i2, int i3) {
        this(u14Var, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, false);
    }

    public final boolean a() {
        return this.a == u14.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v14)) {
            return false;
        }
        v14 v14Var = (v14) obj;
        return this.a == v14Var.a && this.b == v14Var.b && this.c == v14Var.c && this.d == v14Var.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = ud4.a(this.c, ud4.a(this.b, this.a.hashCode() * 31, 31), 31);
        boolean z = this.d;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iA + i;
    }

    public final String toString() {
        return "WebViewSize(type=" + this.a + ", widthInPixels=" + this.b + ", heightInPixels=" + this.c + ", isFluidHeight=" + this.d + ")";
    }

    public v14(u14 u14Var, int i, int i2, boolean z) {
        u14Var.getClass();
        this.a = u14Var;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
