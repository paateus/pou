package ads_mobile_sdk;

import android.content.Context;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gn2 implements z54 {
    public final Context a;
    public final ao0 b;
    public final ex0 c;
    public final zd3 d;

    public gn2(Context context, ao0 ao0Var, ex0 ex0Var, zd3 zd3Var) {
        context.getClass();
        ao0Var.getClass();
        ex0Var.getClass();
        zd3Var.getClass();
        this.a = context;
        this.b = ao0Var;
        this.c = ex0Var;
        this.d = zd3Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.PHONE_ORIENTATION;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        fn2 fn2Var;
        if (r10Var instanceof fn2) {
            fn2Var = (fn2) r10Var;
            int i = fn2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fn2Var.d = i - Integer.MIN_VALUE;
            } else {
                fn2Var = new fn2(this, r10Var);
            }
        }
        Object objB = fn2Var.b;
        Object objF = xz0.f();
        int i2 = fn2Var.d;
        if (i2 == 0) {
            n32.b(objB);
            ex0 ex0Var = this.c;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:phone_orientation:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                zd3 zd3Var = this.d;
                fn2Var.a = this;
                fn2Var.d = 1;
                zd3Var.getClass();
                objB = zd3.b(zd3Var, fn2Var);
                if (objB == objF) {
                    return objF;
                }
            }
            return new q01(new en2(dn2.b));
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = fn2Var.a;
        n32.b(objB);
        if (!((Boolean) objB).booleanValue()) {
            int i3 = this.b.c(this.a).getResources().getConfiguration().orientation;
            return new q01(new en2(i3 != 1 ? i3 != 2 ? dn2.b : dn2.d : dn2.c));
        }
        return new q01(new en2(dn2.b));
    }
}
