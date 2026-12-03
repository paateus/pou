package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import defpackage.ix3;
import defpackage.rk3;
import defpackage.z94;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class yx0 extends yy0 {
    public final j53 F;
    public final i2 G;
    public final rk3 H;
    public h41 I;
    public final defpackage.g81 J;
    public final boolean K;
    public int L;
    public final boolean M;
    public final boolean N;
    public final yy O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx0(Context context, o20 o20Var, a20 a20Var, o20 o20Var2, a20 a20Var2, ex0 ex0Var, z94 z94Var, String str, j53 j53Var, zy zyVar, i2 i2Var, rk3 rk3Var, o21 o21Var, ix3 ix3Var, Optional optional) {
        super(context, o20Var, a20Var, o20Var2, a20Var2, ex0Var, z94Var, str, o21Var, ix3Var, optional);
        context.getClass();
        o20Var.getClass();
        a20Var.getClass();
        o20Var2.getClass();
        a20Var2.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        str.getClass();
        j53Var.getClass();
        zyVar.getClass();
        i2Var.getClass();
        rk3Var.getClass();
        o21Var.getClass();
        ix3Var.getClass();
        optional.getClass();
        this.F = j53Var;
        this.G = i2Var;
        this.H = rk3Var;
        this.J = i81.a(new vx0(this));
        this.K = i2Var.F;
        this.L = i2Var.L;
        this.M = i2Var.O;
        this.N = i2Var.M;
        this.O = zyVar.v;
    }

    @Override // ads_mobile_sdk.yy0
    public final void a(dy dyVar) {
        dyVar.getClass();
        o20 o20Var = this.d;
        wx0 wx0Var = new wx0(this, dyVar, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(wx0Var, null), 2, (Object) null);
    }

    @Override // ads_mobile_sdk.yy0
    public final boolean f() {
        return this.N;
    }

    @Override // ads_mobile_sdk.yy0
    public final boolean h() {
        return this.M;
    }

    @Override // ads_mobile_sdk.yy0
    public final boolean i() {
        return this.K;
    }

    @Override // ads_mobile_sdk.yy0
    public final r31 j() {
        return (r31) this.J.getValue();
    }

    @Override // ads_mobile_sdk.yy0
    public final yy k() {
        return this.O;
    }

    @Override // ads_mobile_sdk.yy0
    public final int l() {
        return this.L;
    }

    @Override // ads_mobile_sdk.yy0
    public Object a(View view, r10 r10Var) {
        o20 o20Var = this.d;
        xx0 xx0Var = new xx0(this, view, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(xx0Var, null), 2, (Object) null);
        return j03.a;
    }

    @Override // defpackage.me3
    public final Object a(boolean z, hl0 hl0Var) throws Throwable {
        Object objA = a(z, (r10) hl0Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public final void a(h41 h41Var) {
        h41Var.getClass();
        this.I = h41Var;
    }

    @Override // ads_mobile_sdk.yy0
    public final void a(int i) {
        this.L = i;
    }
}
