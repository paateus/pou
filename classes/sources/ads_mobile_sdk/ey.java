package ads_mobile_sdk;

import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ey {
    public final int a;
    public final int b;
    public final int c;

    public ey(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey)) {
            return false;
        }
        ey eyVar = (ey) obj;
        return this.a == eyVar.a && this.b == eyVar.b && this.c == eyVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(50) + ud4.a(this.c, ud4.a(0, ud4.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "CloseButtonConfig(paddingLeft=" + this.a + ", paddingRight=" + this.b + ", paddingTop=0, paddingBottom=" + this.c + ", size=50)";
    }
}
