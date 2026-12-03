package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import defpackage.l74;
import defpackage.la4;
import defpackage.rk3;
import defpackage.ut3;
import defpackage.wg4;
import defpackage.z94;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ju0 extends yx0 implements wg4 {
    public final rb P;
    public final v3 Q;
    public final g83 R;
    public final ks3 S;
    public final vn T;
    public final AtomicBoolean U;

    /* JADX WARN: Illegal instructions before constructor call */
    public ju0(Context context, o20 o20Var, a20 a20Var, o20 o20Var2, a20 a20Var2, ex0 ex0Var, z94 z94Var, rb rbVar, String str, v3 v3Var, defpackage.ei3 ei3Var, h41 h41Var, g83 g83Var, ks3 ks3Var, j53 j53Var, zy zyVar, i2 i2Var, rk3 rk3Var, o21 o21Var, ut3 ut3Var, vn vnVar) {
        context.getClass();
        o20Var.getClass();
        a20Var.getClass();
        o20Var2.getClass();
        a20Var2.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        rbVar.getClass();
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
        vnVar.getClass();
        Optional optionalOf = Optional.of(ei3Var);
        optionalOf.getClass();
        super(context, o20Var, a20Var, o20Var2, a20Var2, ex0Var, z94Var, str, j53Var, zyVar, i2Var, rk3Var, o21Var, ut3Var, optionalOf);
        this.P = rbVar;
        this.Q = v3Var;
        this.R = g83Var;
        this.S = ks3Var;
        this.T = vnVar;
        a((View) h41Var);
        a(h41Var);
        this.U = new AtomicBoolean(false);
    }

    @Override // defpackage.wg4
    public final void a(Context context, boolean z, boolean z2) {
        context.getClass();
        g83 g83Var = this.R;
        s11 s11Var = s11.CUI_NAME_ADSHOW;
        List listE = sv.e(this.F.toString());
        ks3 ks3Var = this.S;
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listE, ks3Var);
            try {
                rb rbVar = this.P;
                StackTraceElement[] stackTrace = new Exception().getStackTrace();
                stackTrace.getClass();
                rbVar.b(oj.k0(stackTrace));
                if (!q()) {
                    fu.a(tu2VarA, (Throwable) null);
                    return;
                }
                ex0 ex0Var = this.e;
                ex0Var.getClass();
                Boolean bool = Boolean.TRUE;
                ir irVar = yr.b;
                if (((Boolean) ex0Var.a("gads:default_to_immersive:enabled", bool, irVar)).booleanValue()) {
                    ex0 ex0Var2 = this.e;
                    ex0Var2.getClass();
                    if (((Boolean) ex0Var2.a("gads:override_pub_immersive_setting:enabled", bool, irVar)).booleanValue() || !z2) {
                        this.v = true;
                    } else {
                        this.v = z;
                    }
                } else {
                    this.v = z;
                }
                a(context);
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
                rb rbVar2 = this.P;
                StackTraceElement[] stackTrace2 = new Exception().getStackTrace();
                stackTrace2.getClass();
                rbVar2.b(oj.k0(stackTrace2));
                if (!q()) {
                    fu.a(rr3VarA, (Throwable) null);
                    return;
                }
                ex0 ex0Var3 = this.e;
                ex0Var3.getClass();
                Boolean bool2 = Boolean.TRUE;
                ir irVar2 = yr.b;
                if (((Boolean) ex0Var3.a("gads:default_to_immersive:enabled", bool2, irVar2)).booleanValue()) {
                    ex0 ex0Var4 = this.e;
                    ex0Var4.getClass();
                    if (((Boolean) ex0Var4.a("gads:override_pub_immersive_setting:enabled", bool2, irVar2)).booleanValue() || !z2) {
                        this.v = true;
                    } else {
                        this.v = z;
                    }
                } else {
                    this.v = z;
                }
                a(context);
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
        hu0 hu0Var;
        if (r10Var instanceof hu0) {
            hu0Var = (hu0) r10Var;
            int i = hu0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                hu0Var.d = i - Integer.MIN_VALUE;
            } else {
                hu0Var = new hu0(this, r10Var);
            }
        }
        Object obj = hu0Var.b;
        Object objF = xz0.f();
        int i2 = hu0Var.d;
        if (i2 == 0) {
            n32.b(obj);
            hu0Var.a = this;
            hu0Var.d = 1;
            j().p = null;
            if (j03.a != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            this = hu0Var.a;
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
            this = hu0Var.a;
            n32.b(obj);
            v3 v3Var = this.Q;
            hu0Var.a = null;
            hu0Var.d = 3;
        }
        ex0 ex0Var = this.e;
        ex0Var.getClass();
        if (!((Boolean) ex0Var.a("gad:interstitial_notify_publisher_without_delay", Boolean.FALSE, yr.b)).booleanValue()) {
            hu0Var.a = this;
            hu0Var.d = 2;
            if (this.d(hu0Var) != objF) {
            }
            return objF;
        }
        v3 v3Var2 = this.Q;
        hu0Var.a = null;
        hu0Var.d = 3;
    }

    @Override // ads_mobile_sdk.yy0
    public final j03 d(r10 r10Var) {
        if (!this.m.get()) {
            return j03.a;
        }
        Object objH = this.Q.h(r10Var);
        return objH == xz0.f() ? (j03) objH : j03.a;
    }

    @Override // ads_mobile_sdk.yy0
    public final Object e(r10 r10Var) {
        Object objA = a(new FullScreenContentError(FullScreenContentError.ErrorCode.b, "There was an internal error when attempting to show fullscreen content.", null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public final boolean q() {
        int i;
        if (l74.a(this.a)) {
            f01.a("Fullscreen ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies", (Throwable) null);
            xs3.a(this.d, new eu0(this, null));
            xs3.a("Application process is in background", null, 6);
            return false;
        }
        i2 i2Var = this.G;
        if (i2Var.H0) {
            int i2 = i2Var.I0;
            vn vnVar = this.T;
            synchronized (vnVar.c) {
                i = vnVar.e;
            }
            if (i2 != i) {
                f01.c("The consent form has already been shown.", null);
                xs3.a(this.d, new fu0(this, null));
                xs3.a("The consent form has already been shown.", null, 6);
                return false;
            }
        }
        if (!this.U.getAndSet(true)) {
            return true;
        }
        f01.a("This ad has already been shown.", (Throwable) null);
        xs3.a(this.d, new gu0(this, null));
        xs3.a("The ad has already been shown", null, 6);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r6.p(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.yx0, ads_mobile_sdk.yy0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(View view, r10 r10Var) {
        iu0 iu0Var;
        if (r10Var instanceof iu0) {
            iu0Var = (iu0) r10Var;
            int i = iu0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                iu0Var.d = i - Integer.MIN_VALUE;
            } else {
                iu0Var = new iu0(this, r10Var);
            }
        }
        Object obj = iu0Var.b;
        Object objF = xz0.f();
        int i2 = iu0Var.d;
        if (i2 == 0) {
            n32.b(obj);
            iu0Var.a = this;
            iu0Var.d = 1;
            if (super.a(view, (r10) iu0Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = iu0Var.a;
        n32.b(obj);
        v3 v3Var = this.Q;
        iu0Var.a = null;
        iu0Var.d = 2;
    }

    @Override // ads_mobile_sdk.yy0, defpackage.vp3
    public final Object a(FullScreenContentError fullScreenContentError, r10 r10Var) {
        Object objA = this.Q.a(fullScreenContentError, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }
}
