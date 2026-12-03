package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import defpackage.rk3;
import defpackage.ut3;
import defpackage.z94;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ez0 extends yx0 {
    public final f0 P;
    public final v3 Q;
    public boolean R;
    public boolean S;

    /* JADX WARN: Illegal instructions before constructor call */
    public ez0(Context context, o20 o20Var, a20 a20Var, o20 o20Var2, a20 a20Var2, ex0 ex0Var, z94 z94Var, String str, j53 j53Var, zy zyVar, i2 i2Var, f0 f0Var, v3 v3Var, rk3 rk3Var, o21 o21Var, ut3 ut3Var) {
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
        f0Var.getClass();
        v3Var.getClass();
        rk3Var.getClass();
        o21Var.getClass();
        ut3Var.getClass();
        Optional optionalEmpty = Optional.empty();
        optionalEmpty.getClass();
        super(context, o20Var, a20Var, o20Var2, a20Var2, ex0Var, z94Var, str, j53Var, zyVar, i2Var, rk3Var, o21Var, ut3Var, optionalEmpty);
        this.P = f0Var;
        this.Q = v3Var;
        this.R = true;
        this.S = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r7.p(r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(ez0 ez0Var, View view, r10 r10Var) {
        dz0 dz0Var;
        if (r10Var instanceof dz0) {
            dz0Var = (dz0) r10Var;
            int i = dz0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dz0Var.d = i - Integer.MIN_VALUE;
            } else {
                dz0Var = new dz0(ez0Var, r10Var);
            }
        }
        Object obj = dz0Var.b;
        Object objF = xz0.f();
        int i2 = dz0Var.d;
        if (i2 == 0) {
            n32.b(obj);
            dz0Var.a = ez0Var;
            dz0Var.d = 1;
            if (super.a(view, (r10) dz0Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            ez0Var = dz0Var.a;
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
            ez0Var = dz0Var.a;
            n32.b(obj);
            if (ez0Var.S) {
                return j03.a;
            }
            v3 v3Var = ez0Var.Q;
            dz0Var.a = null;
            dz0Var.d = 3;
        }
        if (ez0Var.R) {
            v3 v3Var2 = ez0Var.Q;
            dz0Var.a = ez0Var;
            dz0Var.d = 2;
            if (v3Var2.o(dz0Var) != objF) {
            }
            return objF;
        }
        if (ez0Var.S) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(ez0 ez0Var, r10 r10Var) {
        az0 az0Var;
        if (r10Var instanceof az0) {
            az0Var = (az0) r10Var;
            int i = az0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                az0Var.d = i - Integer.MIN_VALUE;
            } else {
                az0Var = new az0(ez0Var, r10Var);
            }
        }
        Object objA = az0Var.b;
        Object objF = xz0.f();
        int i2 = az0Var.d;
        if (i2 == 0) {
            n32.b(objA);
            az0Var.a = ez0Var;
            az0Var.d = 1;
            ez0Var.getClass();
            objA = yy0.a((yy0) ez0Var, (r10) az0Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ez0Var = az0Var.a;
            n32.b(objA);
        }
        if (!((Boolean) objA).booleanValue()) {
            return fn.a(false);
        }
        o20 o20Var = ez0Var.d;
        bz0 bz0Var = new bz0(ez0Var, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(bz0Var, null), 2, (Object) null);
        return fn.a(true);
    }

    @Override // ads_mobile_sdk.yy0
    public final j03 d(r10 r10Var) {
        if (this.S && this.m.get()) {
            o20 o20Var = this.d;
            cz0 cz0Var = new cz0(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(cz0Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // ads_mobile_sdk.yy0
    public final Object e(r10 r10Var) {
        Object objA = a(new FullScreenContentError(FullScreenContentError.ErrorCode.b, "There was an internal error when attempting to show fullscreen content.", null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // ads_mobile_sdk.yy0, defpackage.vp3
    public final void onStop() {
        o();
    }

    @Override // ads_mobile_sdk.yy0
    public Object b(r10 r10Var) {
        return a(this, r10Var);
    }

    @Override // ads_mobile_sdk.yy0, defpackage.vp3
    public Object a(FullScreenContentError fullScreenContentError, r10 r10Var) {
        if (this.S) {
            Object objA = this.Q.a(fullScreenContentError, r10Var);
            return objA == xz0.f() ? objA : j03.a;
        }
        return j03.a;
    }

    @Override // ads_mobile_sdk.yx0, ads_mobile_sdk.yy0
    public Object a(View view, r10 r10Var) {
        return a(this, view, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r7.d(r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(ez0 ez0Var, r10 r10Var) {
        zy0 zy0Var;
        if (r10Var instanceof zy0) {
            zy0Var = (zy0) r10Var;
            int i = zy0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zy0Var.d = i - Integer.MIN_VALUE;
            } else {
                zy0Var = new zy0(ez0Var, r10Var);
            }
        }
        Object obj = zy0Var.b;
        Object objF = xz0.f();
        int i2 = zy0Var.d;
        if (i2 == 0) {
            n32.b(obj);
            zy0Var.a = ez0Var;
            zy0Var.d = 1;
            ez0Var.j().p = null;
            if (j03.a != objF) {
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
        ez0Var = zy0Var.a;
        n32.b(obj);
        ex0 ex0Var = ez0Var.e;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gad:interstitial_notify_publisher_without_delay", Boolean.FALSE, yr.b)).booleanValue()) {
            return j03.a;
        }
        zy0Var.a = null;
        zy0Var.d = 2;
    }
}
