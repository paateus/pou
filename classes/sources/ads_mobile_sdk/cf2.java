package ads_mobile_sdk;

import android.os.Handler;
import android.os.Looper;
import defpackage.e64;
import defpackage.t44;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cf2 implements e64, defpackage.hz3 {
    public static cf2 f;
    public float a = 0.0f;
    public final t44 b;
    public final defpackage.gx3 c;
    public pn0 d;
    public q9 e;

    public cf2(t44 t44Var, defpackage.gx3 gx3Var) {
        this.b = t44Var;
        this.c = gx3Var;
    }

    @Override // defpackage.e64
    public final void a(boolean z) {
        if (!z) {
            rt3.g.getClass();
            Handler handler = rt3.i;
            if (handler != null) {
                handler.removeCallbacks(rt3.k);
                rt3.i = null;
                return;
            }
            return;
        }
        rt3.g.getClass();
        if (rt3.i == null) {
            Handler handler2 = new Handler(Looper.getMainLooper());
            rt3.i = handler2;
            handler2.post(rt3.j);
            rt3.i.postDelayed(rt3.k, 200L);
        }
    }

    public static cf2 a() {
        if (f == null) {
            f = new cf2(new t44(), new defpackage.gx3());
        }
        return f;
    }
}
