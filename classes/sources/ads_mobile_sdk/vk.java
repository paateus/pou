package ads_mobile_sdk;

import defpackage.wg4;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vk implements defpackage.uw3 {
    public final sj1 a;
    public final wg4 b;
    public final AtomicBoolean c;

    public vk(sj1 sj1Var, wg4 wg4Var) {
        sj1Var.getClass();
        wg4Var.getClass();
        this.a = sj1Var;
        this.b = wg4Var;
        this.c = new AtomicBoolean(false);
    }

    @Override // defpackage.uw3
    public final Object a(ey3 ey3Var, r10 r10Var) {
        if (ey3Var.b && this.c.compareAndSet(false, true) && this.a.i().u) {
            this.b.d();
        }
        return j03.a;
    }
}
