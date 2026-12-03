package ads_mobile_sdk;

import defpackage.aw3;
import defpackage.d94;
import defpackage.ib4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rn0 implements ib4 {
    public final aw3 a;
    public final ts3 b;
    public final d94 c;
    public final long d;

    public rn0(aw3 aw3Var, ts3 ts3Var, d94 d94Var, long j) {
        this.a = aw3Var;
        this.b = ts3Var;
        this.c = d94Var;
        this.d = j;
    }

    @Override // defpackage.ib4
    public final boolean a(iv2 iv2Var) {
        if (iv2Var == null || iv2Var.equals(iv2.x())) {
            this.b.b(lq0.EVENT_ID_DG_VALIDATOR_UPDATE_METADATA_NOT_FOUND);
            return true;
        }
        if (iv2Var.w() != this.a.get()) {
            this.b.b(lq0.EVENT_ID_DG_VALIDATOR_UPDATE_METADATA_ARCH_MISMATCH);
            return true;
        }
        long jX = iv2Var.y().x() * 1000;
        this.c.getClass();
        boolean z = jX - System.currentTimeMillis() <= this.d;
        if (z) {
            this.b.b(lq0.EVENT_ID_DG_VALIDATOR_UPDATE_PROGRAM_ALMOST_EXPIRED);
        }
        return z;
    }

    @Override // defpackage.ib4
    public final boolean b(iv2 iv2Var) {
        if (iv2Var == null || iv2Var.equals(iv2.x())) {
            this.b.b(lq0.EVENT_ID_DG_VALIDATOR_INIT_METADATA_NOT_FOUND);
            return false;
        }
        if (iv2Var.w() == this.a.get()) {
            return true;
        }
        this.b.b(lq0.EVENT_ID_DG_VALIDATOR_INIT_METADATA_ARCH_MISMATCH);
        return false;
    }
}
