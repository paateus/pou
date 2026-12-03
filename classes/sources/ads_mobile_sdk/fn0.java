package ads_mobile_sdk;

import android.content.Context;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fn0 implements z54 {
    public final cn0 a;

    public fn0(Context context, cn0 cn0Var) {
        context.getClass();
        cn0Var.getClass();
        this.a = cn0Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.DEVICE_TIER;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        om0 om0Var;
        Integer numC = fn.c(((mm0) this.a.b.get()).getNumber());
        Integer numC2 = fn.c(this.a.a().getNumber());
        cn0 cn0Var = this.a;
        ex0 ex0Var = cn0Var.a;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:available_processors_tier:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
            cn0Var.c.set(cn0Var.a(Runtime.getRuntime().availableProcessors()));
            Object obj = cn0Var.c.get();
            obj.getClass();
            om0Var = (om0) obj;
        } else {
            om0Var = om0.PROCESSOR_TIER_UNKNOWN;
        }
        return new q01(new en0(numC, numC2, fn.c(om0Var.getNumber())));
    }
}
