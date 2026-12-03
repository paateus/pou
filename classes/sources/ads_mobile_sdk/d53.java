package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d53 implements defpackage.wd3 {
    public final b53 a;
    public final BaseRequest b;
    public final j53 c;

    public d53(b53 b53Var, BaseRequest baseRequest, j53 j53Var) {
        b53Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        this.a = b53Var;
        this.b = baseRequest;
        this.c = j53Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (ads_mobile_sdk.b53.c(r8, r2, r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(r10 r10Var) {
        c53 c53Var;
        if (r10Var instanceof c53) {
            c53Var = (c53) r10Var;
            int i = c53Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c53Var.d = i - Integer.MIN_VALUE;
            } else {
                c53Var = new c53(this, r10Var);
            }
        }
        Object objA = c53Var.b;
        Object objF = xz0.f();
        int i2 = c53Var.d;
        if (i2 == 0) {
            n32.b(objA);
            b53 b53Var = this.a;
            String strS = this.b.s();
            j53 j53Var = this.c;
            c53Var.a = this;
            c53Var.d = 1;
            b53Var.getClass();
            objA = b53.a(b53Var, strS, j53Var, c53Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = c53Var.a;
        n32.b(objA);
        if (((zr0) objA) != zr0.f) {
            return j03.a;
        }
        b53 b53Var2 = this.a;
        String strS2 = this.b.s();
        j53 j53Var2 = this.c;
        c53Var.a = null;
        c53Var.d = 2;
        b53Var2.getClass();
    }
}
