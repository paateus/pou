package ads_mobile_sdk;

import android.content.Context;
import android.view.ViewGroup;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i04 {
    public final ViewGroup.LayoutParams a;
    public final int b;
    public final ViewGroup c;
    public final Context d;

    public i04(ViewGroup.LayoutParams layoutParams, int i, ViewGroup viewGroup, Context context) {
        layoutParams.getClass();
        viewGroup.getClass();
        context.getClass();
        this.a = layoutParams;
        this.b = i;
        this.c = viewGroup;
        this.d = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i04)) {
            return false;
        }
        i04 i04Var = (i04) obj;
        return vz0.a(this.a, i04Var.a) && this.b == i04Var.b && vz0.a(this.c, i04Var.c) && vz0.a(this.d, i04Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ud4.a(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "WebViewParentLayoutInfo(layoutParams=" + this.a + ", index=" + this.b + ", parent=" + this.c + ", originalContext=" + this.d + ")";
    }
}
