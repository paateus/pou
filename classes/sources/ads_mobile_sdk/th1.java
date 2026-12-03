package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class th1 extends defpackage.go3 {
    public final o20 c;
    public final o20 d;
    public final ex0 e;
    public final zd3 f;
    public final g83 g;
    public final eh1 h;

    public th1(o20 o20Var, o20 o20Var2, ex0 ex0Var, zd3 zd3Var, g83 g83Var, eh1 eh1Var) {
        o20Var.getClass();
        o20Var2.getClass();
        ex0Var.getClass();
        zd3Var.getClass();
        g83Var.getClass();
        eh1Var.getClass();
        this.c = o20Var;
        this.d = o20Var2;
        this.e = ex0Var;
        this.f = zd3Var;
        this.g = g83Var;
        this.h = eh1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.nc1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(r10 r10Var) {
        qh1 qh1Var;
        if (r10Var instanceof qh1) {
            qh1Var = (qh1) r10Var;
            int i = qh1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                qh1Var.d = i - Integer.MIN_VALUE;
            } else {
                qh1Var = new qh1(this, r10Var);
            }
        }
        Object objC = qh1Var.b;
        Object objF = xz0.f();
        int i2 = qh1Var.d;
        if (i2 == 0) {
            n32.b(objC);
            ex0 ex0Var = this.e;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:install_referrer_details:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                zd3 zd3Var = this.f;
                qh1Var.a = this;
                qh1Var.d = 1;
                zd3Var.getClass();
                objC = zd3.c(zd3Var, qh1Var);
                if (objC == objF) {
                    return objF;
                }
            }
            return new q01(j03.a);
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = qh1Var.a;
        n32.b(objC);
        if (!((od3) objC).x()) {
            zn.d(this.d, (a20) null, (s20) null, new sh1(this, null), 3, (Object) null);
        }
        return new q01(j03.a);
    }
}
