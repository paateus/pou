package ads_mobile_sdk;

import android.content.Context;
import android.os.BatteryManager;
import defpackage.d94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ps extends ou {
    public final BatteryManager l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps(ex0 ex0Var, Context context, o20 o20Var, d94 d94Var, g83 g83Var, f0 f0Var) {
        super(d94Var, o20Var, g83Var, ex0Var, f0Var);
        ex0Var.getClass();
        context.getClass();
        o20Var.getClass();
        d94Var.getClass();
        g83Var.getClass();
        f0Var.getClass();
        this.l = (BatteryManager) context.getSystemService(BatteryManager.class);
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.BATTERY;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        return new q01(new os(this.l.getIntProperty(4) / 100.0d, this.l.isCharging()));
    }
}
