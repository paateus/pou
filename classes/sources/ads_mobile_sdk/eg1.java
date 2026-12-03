package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener;
import com.google.gson.Gson;
import defpackage.ix3;
import defpackage.z94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class eg1 extends yy0 {
    public final if1 F;
    public final OnAdInspectorClosedListener G;
    public final f0 H;
    public final r31 I;
    public int J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg1(if1 if1Var, r31 r31Var, OnAdInspectorClosedListener onAdInspectorClosedListener, f0 f0Var, Context context, o20 o20Var, a20 a20Var, o20 o20Var2, a20 a20Var2, ex0 ex0Var, z94 z94Var, String str, o21 o21Var, ix3 ix3Var) {
        super(context, o20Var, a20Var, o20Var2, a20Var2, ex0Var, z94Var, str, o21Var, ix3Var);
        if1Var.getClass();
        r31Var.getClass();
        onAdInspectorClosedListener.getClass();
        f0Var.getClass();
        context.getClass();
        o20Var.getClass();
        a20Var.getClass();
        o20Var2.getClass();
        a20Var2.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        str.getClass();
        o21Var.getClass();
        ix3Var.getClass();
        this.F = if1Var;
        this.G = onAdInspectorClosedListener;
        this.H = f0Var;
        this.I = r31Var;
        this.J = -1;
        a(r31Var);
        n();
    }

    @Override // ads_mobile_sdk.yy0, defpackage.vp3
    public final Object a(FullScreenContentError fullScreenContentError, r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new ag1(this, null), 3, (Object) null);
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.yy0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        zf1 zf1Var;
        if (r10Var instanceof zf1) {
            zf1Var = (zf1) r10Var;
            int i = zf1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zf1Var.d = i - Integer.MIN_VALUE;
            } else {
                zf1Var = new zf1(this, r10Var);
            }
        }
        Object obj = zf1Var.b;
        Object objF = xz0.f();
        int i2 = zf1Var.d;
        if (i2 == 0) {
            n32.b(obj);
            zf1Var.a = this;
            zf1Var.d = 1;
            j().p = null;
            if (j03.a == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = zf1Var.a;
            n32.b(obj);
        }
        if (!this.m.get()) {
            return j03.a;
        }
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(zf1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new yf1(this, null), 3, (Object) null);
        return j03.a;
    }

    @Override // ads_mobile_sdk.yy0
    public final Object e(r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new bg1(this, null), 3, (Object) null);
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (r7.a(r8, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(r10 r10Var) throws Throwable {
        cg1 cg1Var;
        Gson gson;
        Object objY;
        if (r10Var instanceof cg1) {
            cg1Var = (cg1) r10Var;
            int i = cg1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cg1Var.e = i - Integer.MIN_VALUE;
            } else {
                cg1Var = new cg1(this, r10Var);
            }
        }
        Object obj = cg1Var.c;
        Object objF = xz0.f();
        int i2 = cg1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            gson = new Gson();
            if1 if1Var = this.F;
            cg1Var.a = this;
            cg1Var.b = gson;
            cg1Var.e = 1;
            objY = if1Var.y(cg1Var);
            if (objY != objF) {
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
        Gson gson2 = cg1Var.b;
        eg1 eg1Var = cg1Var.a;
        n32.b(obj);
        gson = gson2;
        this = eg1Var;
        objY = obj;
        String json = gson.toJson(objY);
        r31 r31Var = this.I;
        json.getClass();
        cg1Var.a = null;
        cg1Var.b = null;
        cg1Var.e = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(r10 r10Var) {
        dg1 dg1Var;
        if (r10Var instanceof dg1) {
            dg1Var = (dg1) r10Var;
            int i = dg1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dg1Var.d = i - Integer.MIN_VALUE;
            } else {
                dg1Var = new dg1(this, r10Var);
            }
        }
        Object obj = dg1Var.b;
        Object objF = xz0.f();
        int i2 = dg1Var.d;
        if (i2 == 0) {
            n32.b(obj);
            dg1Var.a = this;
            dg1Var.d = 1;
            if (f(dg1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = dg1Var.a;
            n32.b(obj);
        }
        Context contextG = this.H.g();
        if (contextG == null) {
            contextG = this.a;
        }
        return fn.a(this.a(contextG));
    }

    @Override // ads_mobile_sdk.yy0
    public final r31 j() {
        return this.I;
    }

    @Override // ads_mobile_sdk.yy0
    public final int l() {
        return this.J;
    }

    @Override // ads_mobile_sdk.yy0
    public final void a(int i) {
        this.J = i;
    }
}
