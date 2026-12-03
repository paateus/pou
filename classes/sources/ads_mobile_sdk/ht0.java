package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import defpackage.la4;
import defpackage.rk3;
import defpackage.ut3;
import defpackage.wg4;
import defpackage.z94;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ht0 extends yx0 implements wg4 {
    public final v3 P;
    public final g83 Q;
    public final ks3 R;

    /* JADX WARN: Illegal instructions before constructor call */
    public ht0(Context context, o20 o20Var, a20 a20Var, o20 o20Var2, a20 a20Var2, ex0 ex0Var, z94 z94Var, String str, v3 v3Var, defpackage.ei3 ei3Var, h41 h41Var, g83 g83Var, ks3 ks3Var, j53 j53Var, zy zyVar, i2 i2Var, rk3 rk3Var, o21 o21Var, ut3 ut3Var) {
        context.getClass();
        o20Var.getClass();
        a20Var.getClass();
        o20Var2.getClass();
        a20Var2.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        str.getClass();
        v3Var.getClass();
        ei3Var.getClass();
        h41Var.getClass();
        g83Var.getClass();
        ks3Var.getClass();
        j53Var.getClass();
        zyVar.getClass();
        i2Var.getClass();
        rk3Var.getClass();
        o21Var.getClass();
        ut3Var.getClass();
        Optional optionalOf = Optional.of(ei3Var);
        optionalOf.getClass();
        super(context, o20Var, a20Var, o20Var2, a20Var2, ex0Var, z94Var, str, j53Var, zyVar, i2Var, rk3Var, o21Var, ut3Var, optionalOf);
        this.P = v3Var;
        this.Q = g83Var;
        this.R = ks3Var;
        a((View) h41Var);
        a(h41Var);
    }

    @Override // defpackage.wg4
    public final void a(Context context, boolean z, boolean z2) {
        context.getClass();
        g83 g83Var = this.Q;
        s11 s11Var = s11.CUI_NAME_ADSHOW;
        List listE = sv.e(this.F.toString());
        ks3 ks3Var = this.R;
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listE, ks3Var);
            try {
                f01.a("show() is not supported for cross-process ad. Use getView() instead.", (Throwable) null);
                xs3.a(this.d, new gt0(this, null));
                xs3.a("show() is not supported for cross-process ad.", null, 6);
                j03 j03Var = j03.a;
                fu.a(tu2VarA, (Throwable) null);
            } catch (Throwable th) {
                try {
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        tu2VarA.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (!(th instanceof w01)) {
                        throw new b01(th);
                    }
                    throw th;
                } finally {
                }
            }
        } else {
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                f01.a("show() is not supported for cross-process ad. Use getView() instead.", (Throwable) null);
                xs3.a(this.d, new gt0(this, null));
                xs3.a("show() is not supported for cross-process ad.", null, 6);
                j03 j03Var2 = j03.a;
                fu.a(rr3VarA, (Throwable) null);
            } catch (Throwable th2) {
                try {
                    rr3VarA.b(th2);
                    if (th2 instanceof la4) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3VarA.a(th2);
                    }
                    if (th2 instanceof dw2) {
                        throw new i21((dw2) th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new wz0(th2);
                    }
                    if (!(th2 instanceof w01)) {
                        throw new b01(th2);
                    }
                    throw th2;
                } finally {
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
    
        if (r8.a(r0) != r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.yy0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        bt0 bt0Var;
        if (r10Var instanceof bt0) {
            bt0Var = (bt0) r10Var;
            int i = bt0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bt0Var.d = i - Integer.MIN_VALUE;
            } else {
                bt0Var = new bt0(this, r10Var);
            }
        }
        Object obj = bt0Var.b;
        Object objF = xz0.f();
        int i2 = bt0Var.d;
        if (i2 == 0) {
            n32.b(obj);
            bt0Var.a = this;
            bt0Var.d = 1;
            j().p = null;
            if (j03.a != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            this = bt0Var.a;
            n32.b(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = bt0Var.a;
            n32.b(obj);
            v3 v3Var = this.P;
            bt0Var.a = null;
            bt0Var.d = 3;
        }
        ex0 ex0Var = this.e;
        ex0Var.getClass();
        if (!((Boolean) ex0Var.a("gad:interstitial_notify_publisher_without_delay", Boolean.FALSE, yr.b)).booleanValue()) {
            bt0Var.a = this;
            bt0Var.d = 2;
            if (this.d(bt0Var) != objF) {
            }
            return objF;
        }
        v3 v3Var2 = this.P;
        bt0Var.a = null;
        bt0Var.d = 3;
    }

    @Override // defpackage.wg4
    public final void d() {
        g83 g83Var = this.Q;
        s11 s11Var = s11.CUI_NAME_ADSHOW_WITH_VIEW;
        List listE = sv.e(this.F.toString());
        ks3 ks3Var = this.R;
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listE, ks3Var);
            try {
                this.m.set(true);
                ((r31) this.J.getValue()).p = this;
                zn.f((a20) null, new dt0(this, null), 1, (Object) null);
                a();
                j03 j03Var = j03.a;
                fu.a(tu2VarA, (Throwable) null);
            } catch (Throwable th) {
                try {
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        tu2VarA.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (!(th instanceof w01)) {
                        throw new b01(th);
                    }
                    throw th;
                } finally {
                }
            }
        } else {
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                this.m.set(true);
                ((r31) this.J.getValue()).p = this;
                zn.f((a20) null, new dt0(this, null), 1, (Object) null);
                a();
                j03 j03Var2 = j03.a;
                fu.a(rr3VarA, (Throwable) null);
            } catch (Throwable th2) {
                try {
                    rr3VarA.b(th2);
                    if (th2 instanceof la4) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3VarA.a(th2);
                    }
                    if (th2 instanceof dw2) {
                        throw new i21((dw2) th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new wz0(th2);
                    }
                    if (!(th2 instanceof w01)) {
                        throw new b01(th2);
                    }
                    throw th2;
                } finally {
                }
            }
        }
    }

    @Override // defpackage.me3
    public final j03 a(r10 r10Var) {
        j03 j03VarD = d(r10Var);
        return j03VarD == xz0.f() ? j03VarD : j03.a;
    }

    @Override // ads_mobile_sdk.yy0, defpackage.me3
    public final void a(ky kyVar) {
        kyVar.getClass();
        o20 o20Var = this.d;
        ct0 ct0Var = new ct0(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(ct0Var, null), 2, (Object) null);
    }

    @Override // ads_mobile_sdk.yy0
    public final j03 d(r10 r10Var) {
        if (this.m.get()) {
            Object objH = this.P.h(r10Var);
            return objH == xz0.f() ? (j03) objH : j03.a;
        }
        return j03.a;
    }
}
