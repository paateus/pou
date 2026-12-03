package ads_mobile_sdk;

import defpackage.d94;
import defpackage.ja4;
import defpackage.wc4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bu3 extends ou {
    public final g30 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu3(g30 g30Var, ex0 ex0Var, f0 f0Var, g83 g83Var, d94 d94Var, o20 o20Var) {
        super(d94Var, o20Var, g83Var, ex0Var, f0Var);
        ex0Var.getClass();
        d94Var.getClass();
        o20Var.getClass();
        g83Var.getClass();
        f0Var.getClass();
        g30Var.getClass();
        this.l = g30Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.TRUSTLESS_TOKEN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r9 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        if (r9 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        zt3 zt3Var;
        if (r10Var instanceof zt3) {
            zt3Var = (zt3) r10Var;
            int i = zt3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zt3Var.c = i - Integer.MIN_VALUE;
            } else {
                zt3Var = new zt3(this, r10Var);
            }
        }
        Object objK = zt3Var.a;
        Object objF = xz0.f();
        int i2 = zt3Var.c;
        String str = null;
        if (i2 == 0) {
            n32.b(objK);
            wc4 wc4Var = this.f.r;
            wc4Var.getClass();
            boolean zBooleanValue = ((Boolean) wc4Var.a("gads:trustless_token_caching_in_signal_source_enabled", Boolean.FALSE, yr.b)).booleanValue();
            g30 g30Var = this.l;
            if (zBooleanValue) {
                zt3Var.c = 1;
                g30Var.getClass();
                objK = g30.j(g30Var, zt3Var);
            } else {
                zt3Var.c = 2;
                g30Var.getClass();
                objK = g30.k(g30Var, zt3Var);
            }
            return objF;
        }
        if (i2 == 1) {
            n32.b(objK);
            ja4 ja4Var = (ja4) objK;
            if (ja4Var != null) {
                if (ja4Var instanceof i01) {
                    return (i01) ja4Var;
                }
                str = (String) ((q01) ja4Var).b;
            }
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objK);
            ja4 ja4Var2 = (ja4) objK;
            if (ja4Var2 != null) {
                if (ja4Var2 instanceof i01) {
                    return (i01) ja4Var2;
                }
                str = (String) ((q01) ja4Var2).b;
            }
        }
        return new q01(new yt3(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.ou
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(r10 r10Var) {
        au3 au3Var;
        if (r10Var instanceof au3) {
            au3Var = (au3) r10Var;
            int i = au3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                au3Var.d = i - Integer.MIN_VALUE;
            } else {
                au3Var = new au3(this, r10Var);
            }
        }
        Object objM = au3Var.b;
        Object objF = xz0.f();
        int i2 = au3Var.d;
        if (i2 == 0) {
            n32.b(objM);
            wc4 wc4Var = this.f.r;
            wc4Var.getClass();
            if (((Boolean) wc4Var.a("gads:trustless_token_caching_in_signal_source_enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                g30 g30Var = this.l;
                au3Var.a = this;
                au3Var.d = 1;
                g30Var.getClass();
                objM = g30.m(g30Var, au3Var);
                if (objM != objF) {
                }
            }
            return null;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objM);
                return objM;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = au3Var.a;
        n32.b(objM);
        if (((Boolean) objM).booleanValue()) {
            au3Var.a = null;
            au3Var.d = 2;
            this.getClass();
            Object objB = ou.b(this, au3Var);
            return objB == objF ? objF : objB;
        }
        return null;
    }
}
