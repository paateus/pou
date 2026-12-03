package ads_mobile_sdk;

import android.graphics.Insets;
import android.os.Build;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import defpackage.ud4;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lb implements defpackage.v14 {
    public final String a;
    public final float b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final Insets g;
    public final String h;
    public final Boolean i;
    public final String j;
    public final String k;
    public final List l;
    public final j83 m;
    public final boolean n;
    public final Integer o;
    public final Integer p;

    public lb(String str, float f, int i, int i2, int i3, int i4, Insets insets, String str2, Boolean bool, String str3, String str4, ArrayList arrayList, j83 j83Var, boolean z, Integer num, Integer num2) {
        str.getClass();
        arrayList.getClass();
        this.a = str;
        this.b = f;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = insets;
        this.h = str2;
        this.i = bool;
        this.j = str3;
        this.k = str4;
        this.l = arrayList;
        this.m = j83Var;
        this.n = z;
        this.o = num;
        this.p = num2;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        Insets insets;
        signals.getClass();
        signals.f = this.a;
        signals.i = this.b;
        signals.k = this.d;
        signals.j = this.c;
        signals.m = this.f;
        signals.l = this.e;
        if (Build.VERSION.SDK_INT >= 30 && (insets = this.g) != null) {
            signals.t = Integer.valueOf(insets.left);
            signals.u = Integer.valueOf(this.g.top);
            signals.v = Integer.valueOf(this.g.right);
            signals.w = Integer.valueOf(this.g.bottom);
        }
        signals.d = this.h;
        signals.e = this.i;
        signals.g = this.j;
        signals.h = this.k;
        signals.b.addAll(this.l);
        j83 j83Var = this.m;
        if (j83Var != null) {
            signals.x = Integer.valueOf(j83Var.a);
            signals.y = Integer.valueOf(this.m.b);
            signals.z = Integer.valueOf(this.m.d);
            signals.A = Integer.valueOf(this.m.c);
        }
        signals.c = this.n;
        Integer num = this.o;
        if (num != null) {
            signals.h2 = num;
        }
        Integer num2 = this.p;
        if (num2 != null) {
            signals.i2 = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lb)) {
            return false;
        }
        lb lbVar = (lb) obj;
        return vz0.a(this.a, lbVar.a) && Float.compare(this.b, lbVar.b) == 0 && this.c == lbVar.c && this.d == lbVar.d && this.e == lbVar.e && this.f == lbVar.f && vz0.a(this.g, lbVar.g) && vz0.a(this.h, lbVar.h) && vz0.a(this.i, lbVar.i) && vz0.a(this.j, lbVar.j) && vz0.a(this.k, lbVar.k) && vz0.a(this.l, lbVar.l) && vz0.a(this.m, lbVar.m) && this.n == lbVar.n && vz0.a(this.o, lbVar.o) && vz0.a(this.p, lbVar.p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = ud4.a(this.f, ud4.a(this.e, ud4.a(this.d, ud4.a(this.c, (Float.hashCode(this.b) + (this.a.hashCode() * 31)) * 31, 31), 31), 31), 31);
        Insets insets = this.g;
        int iHashCode = (iA + (insets == null ? 0 : insets.hashCode())) * 31;
        String str = this.h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.i;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        int iA2 = defpackage.eq3.a(this.l, (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        j83 j83Var = this.m;
        int iHashCode5 = (iA2 + (j83Var == null ? 0 : j83Var.hashCode())) * 31;
        boolean z = this.n;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode5 + i) * 31;
        Integer num = this.o;
        int iHashCode6 = (i2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.p;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "AdSizeSignal(formatString=" + this.a + ", screenDensity=" + this.b + ", screenWidth=" + this.c + ", screenHeight=" + this.d + ", screenWidthDip=" + this.e + ", screenHeightDip=" + this.f + ", safeAreaMarginsDip=" + this.g + ", responsiveAutoFormat=" + this.h + ", isInlineAdaptive=" + this.i + ", fluidType=" + this.j + ", multipleAdSizeString=" + this.k + ", supportedAdSizes=" + this.l + ", roundedCornerRadii=" + this.m + ", isGreaterThanMaxAllowedBannerSize=" + this.n + ", maxSlotWidth=" + this.o + ", maxSlotHeight=" + this.p + ")";
    }
}
