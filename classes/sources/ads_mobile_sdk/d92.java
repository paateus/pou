package ads_mobile_sdk;

import android.view.View;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d92 implements o54 {
    public final j12 a;
    public final s02 b;

    public d92(j12 j12Var, s02 s02Var) {
        j12Var.getClass();
        s02Var.getClass();
        this.a = j12Var;
        this.b = s02Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        p32 p32Var;
        View viewB;
        q02 q02Var = this.b.b;
        int i = q02Var == null ? -1 : defpackage.si3.a[q02Var.ordinal()];
        if (i == -1) {
            return j03.a;
        }
        if (i == 1) {
            defpackage.m14 m14Var = (defpackage.m14) this.a.c.get();
            if (m14Var != null && (viewB = (p32Var = (p32) m14Var).b("3010")) != null) {
                p32Var.onClick(viewB);
            }
        } else if (i == 2) {
            this.a.a("_videoMediaView");
        }
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_NATIVE_VIDEO_CLICKED;
    }
}
