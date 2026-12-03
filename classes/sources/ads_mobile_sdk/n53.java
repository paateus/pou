package ads_mobile_sdk;

import android.graphics.Point;
import android.graphics.Rect;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n53 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final gy f;
    public final Rect g;
    public final defpackage.lo1 h;
    public final defpackage.lo1 i;

    public n53(int i, int i2, int i3, int i4, boolean z, gy gyVar, Rect rect, defpackage.lo1 lo1Var, defpackage.lo1 lo1Var2) {
        gyVar.getClass();
        rect.getClass();
        lo1Var.getClass();
        lo1Var2.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
        this.f = gyVar;
        this.g = rect;
        this.h = lo1Var;
        this.i = lo1Var2;
    }

    public final Point a() {
        Rect rect = this.g;
        int i = rect.left + this.c;
        int i2 = rect.top + this.d;
        if (!this.e) {
            defpackage.lo1 lo1Var = this.i;
            int iIntValue = ((Number) lo1Var.a()).intValue();
            int iIntValue2 = ((Number) lo1Var.b()).intValue();
            int iIntValue3 = ((Number) this.h.a()).intValue();
            if (i < 0) {
                i = 0;
            } else {
                int i3 = this.a;
                if (i + i3 > iIntValue3) {
                    i = iIntValue3 - i3;
                }
            }
            if (i2 < iIntValue) {
                i2 = iIntValue;
            } else {
                int i4 = this.b;
                if (i2 + i4 > iIntValue2) {
                    i2 = iIntValue2 - i4;
                }
            }
        }
        return new Point(i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n53)) {
            return false;
        }
        n53 n53Var = (n53) obj;
        return this.a == n53Var.a && this.b == n53Var.b && this.c == n53Var.c && this.d == n53Var.d && this.e == n53Var.e && this.f == n53Var.f && vz0.a(this.g, n53Var.g) && vz0.a(this.h, n53Var.h) && vz0.a(this.i, n53Var.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = ud4.a(this.d, ud4.a(this.c, ud4.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
        boolean z = this.e;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((iA + i) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ResizeParams(widthDips=" + this.a + ", heightDips=" + this.b + ", offsetXDips=" + this.c + ", offsetYDips=" + this.d + ", allowOffScreen=" + this.e + ", closeButtonPosition=" + this.f + ", originalAdPosition=" + this.g + ", activityWindowDimensions=" + this.h + ", activityVerticalLimits=" + this.i + ")";
    }
}
