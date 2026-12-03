package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import defpackage.rk3;
import defpackage.ut3;
import defpackage.z94;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pg2 extends ez0 {
    public final Optional T;
    public i04 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg2(Context context, o20 o20Var, a20 a20Var, o20 o20Var2, a20 a20Var2, ex0 ex0Var, z94 z94Var, String str, Optional optional, j53 j53Var, zy zyVar, i2 i2Var, f0 f0Var, v3 v3Var, rk3 rk3Var, o21 o21Var, ut3 ut3Var) {
        super(context, o20Var, a20Var, o20Var2, a20Var2, ex0Var, z94Var, str, j53Var, zyVar, i2Var, f0Var, v3Var, rk3Var, o21Var, ut3Var);
        context.getClass();
        o20Var.getClass();
        a20Var.getClass();
        o20Var2.getClass();
        a20Var2.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        str.getClass();
        optional.getClass();
        j53Var.getClass();
        zyVar.getClass();
        i2Var.getClass();
        f0Var.getClass();
        v3Var.getClass();
        rk3Var.getClass();
        o21Var.getClass();
        ut3Var.getClass();
        this.T = optional;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (zn.g(r6.c, new ads_mobile_sdk.mg2(r6, null), r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(pg2 pg2Var, r10 r10Var) {
        lg2 lg2Var;
        if (r10Var instanceof lg2) {
            lg2Var = (lg2) r10Var;
            int i = lg2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                lg2Var.d = i - Integer.MIN_VALUE;
            } else {
                lg2Var = new lg2(pg2Var, r10Var);
            }
        }
        Object objB = lg2Var.b;
        Object objF = xz0.f();
        int i2 = lg2Var.d;
        if (i2 == 0) {
            n32.b(objB);
            lg2Var.a = pg2Var;
            lg2Var.d = 1;
            pg2Var.getClass();
            objB = ez0.b((ez0) pg2Var, (r10) lg2Var);
            if (objB != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objB);
                return fn.a(true);
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        pg2Var = lg2Var.a;
        n32.b(objB);
        if (!((Boolean) objB).booleanValue()) {
            return fn.a(false);
        }
        lg2Var.a = null;
        lg2Var.d = 2;
    }

    @Override // ads_mobile_sdk.yy0
    public final Object c(r10 r10Var) {
        return a(this, r10Var);
    }

    @Override // ads_mobile_sdk.ez0, ads_mobile_sdk.yy0, defpackage.vp3
    public final Object a(FullScreenContentError fullScreenContentError, r10 r10Var) {
        return a(this, fullScreenContentError, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (super.a(r7, (r10) r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(pg2 pg2Var, FullScreenContentError fullScreenContentError, r10 r10Var) {
        ng2 ng2Var;
        if (r10Var instanceof ng2) {
            ng2Var = (ng2) r10Var;
            int i = ng2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ng2Var.e = i - Integer.MIN_VALUE;
            } else {
                ng2Var = new ng2(pg2Var, r10Var);
            }
        }
        Object obj = ng2Var.c;
        Object objF = xz0.f();
        int i2 = ng2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng2Var.a = pg2Var;
            ng2Var.b = fullScreenContentError;
            ng2Var.e = 1;
            if (zn.g(pg2Var.c, new mg2(pg2Var, null), ng2Var) != objF) {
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
        fullScreenContentError = ng2Var.b;
        pg2Var = ng2Var.a;
        n32.b(obj);
        ng2Var.a = null;
        ng2Var.b = null;
        ng2Var.e = 2;
    }
}
