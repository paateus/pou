package ads_mobile_sdk;

import android.content.Context;
import defpackage.vg4;
import defpackage.yg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nj0 {
    public vh1 a;
    public vh1 b;
    public vh1 c;
    public defpackage.vl3 d;
    public vh1 e;
    public defpackage.vl3 f;
    public defpackage.vl3 g;

    public nj0(Context context, Integer num, Long l, vg4 vg4Var, defpackage.dm3 dm3Var, o20 o20Var) {
        a(context, num, l, vg4Var, dm3Var, o20Var);
    }

    public final void a(Context context, Integer num, Long l, vg4 vg4Var, defpackage.dm3 dm3Var, o20 o20Var) {
        this.a = vh1.a(context);
        this.b = vh1.a(o20Var);
        this.c = vh1.a(num);
        defpackage.ne3 ne3Var = yg4.a;
        Object obj = do0.c;
        this.d = new do0(ne3Var);
        this.e = vh1.a(l);
        this.f = new do0(new mc2(this.a, this.c, this.e, vh1.a(vg4Var)));
        this.g = new do0(new bc2(this.a, this.b, this.c, this.d, this.f, new do0(new ww3(this.b, vh1.a(dm3Var)))));
    }
}
