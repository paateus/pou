package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bd0 extends nc1 implements defpackage.hp3, defpackage.bx3, defpackage.wd3 {
    public final zc0 c;
    public final o20 d;
    public final ex0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd0(zc0 zc0Var, o20 o20Var, ex0 ex0Var) {
        super((s11) null, 1);
        zc0Var.getClass();
        o20Var.getClass();
        ex0Var.getClass();
        this.c = zc0Var;
        this.d = o20Var;
        this.e = ex0Var;
    }

    @Override // defpackage.bx3
    public final Object a(ec3 ec3Var, i2 i2Var, ResponseInfo responseInfo, r10 r10Var) {
        ex0 ex0Var = this.e;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:cct_v2_prewarm_on_ad_loaded:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
            g();
        }
        return j03.a;
    }

    public final void g() {
        o20 o20Var = this.d;
        ad0 ad0Var = new ad0(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(ad0Var, null), 2, (Object) null);
    }

    @Override // defpackage.hp3
    public final j03 j() {
        ex0 ex0Var = this.e;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:cct_v2_prewarm_on_signal_generated:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
            g();
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object r(r10 r10Var) {
        ex0 ex0Var = this.e;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:cct_v2_prewarm_on_impression:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
            g();
        }
        return j03.a;
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        ex0 ex0Var = this.e;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:cct_v2_prewarm_at_init:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
            g();
        }
        return new q01(j03.a);
    }
}
