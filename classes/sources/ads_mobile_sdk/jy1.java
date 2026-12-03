package ads_mobile_sdk;

import android.content.Context;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jy1 implements o54 {
    public final Context a;
    public final f0 b;
    public final ix1 c;
    public final String d;
    public final o20 e;
    public final an0 f;

    public jy1(Context context, f0 f0Var, ix1 ix1Var, String str, o20 o20Var, an0 an0Var) {
        context.getClass();
        f0Var.getClass();
        ix1Var.getClass();
        str.getClass();
        o20Var.getClass();
        an0Var.getClass();
        this.a = context;
        this.b = f0Var;
        this.c = ix1Var;
        this.d = str;
        this.e = o20Var;
        this.f = an0Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        zn.d(this.e, (a20) null, (s20) null, new fy1(this, r31Var, null), 3, (Object) null);
        zn.d(this.e, (a20) null, (s20) null, new gy1(this, r31Var, null), 3, (Object) null);
        zn.d(this.e, (a20) null, (s20) null, new hy1(this, r31Var, null), 3, (Object) null);
        zn.d(this.e, (a20) null, (s20) null, new iy1(this, r31Var, null), 3, (Object) null);
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_MRAID_LOADED;
    }
}
