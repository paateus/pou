package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a92 implements defpackage.hp3 {
    public final ex0 a;
    public final defpackage.kj3 b;

    public a92(ex0 ex0Var, defpackage.vl3 vl3Var) {
        ex0Var.getClass();
        vl3Var.getClass();
        this.a = ex0Var;
        this.b = vl3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (r8.d(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.hp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(BaseRequest baseRequest, r10 r10Var) {
        z82 z82Var;
        if (r10Var instanceof z82) {
            z82Var = (z82) r10Var;
            int i = z82Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                z82Var.d = i - Integer.MIN_VALUE;
            } else {
                z82Var = new z82(this, r10Var);
            }
        }
        Object obj = z82Var.b;
        Object objF = xz0.f();
        int i2 = z82Var.d;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = this.a;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:preload_native_singleton:enabled", Boolean.FALSE, yr.b)).booleanValue() || !(baseRequest instanceof NativeRequest)) {
                return j03.a;
            }
            z82Var.a = this;
            z82Var.d = 1;
            if (ub3.a(z82Var) != objF) {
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
        this = z82Var.a;
        n32.b(obj);
        mk3 mk3Var = (mk3) this.b.get();
        z82Var.a = null;
        z82Var.d = 2;
    }
}
