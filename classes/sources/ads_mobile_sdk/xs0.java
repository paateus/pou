package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xs0 implements z54 {
    public final g30 a;
    public final ls0 b;

    public xs0(g30 g30Var, ls0 ls0Var) {
        g30Var.getClass();
        ls0Var.getClass();
        this.a = g30Var;
        this.b = ls0Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.FIREBASE_ANALYTICS;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        ws0 ws0Var;
        String str;
        Object objF;
        String str2;
        String str3;
        xs0 xs0Var;
        if (r10Var instanceof ws0) {
            ws0Var = (ws0) r10Var;
            int i = ws0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ws0Var.f = i - Integer.MIN_VALUE;
            } else {
                ws0Var = new ws0(this, r10Var);
            }
        }
        Object objG = ws0Var.d;
        Object objF2 = xz0.f();
        int i2 = ws0Var.f;
        if (i2 == 0) {
            n32.b(objG);
            if (this.b.e.getValue() == null) {
                return new q01(new vs0(null, null, null, null, false));
            }
            g30 g30Var = this.a;
            ws0Var.a = this;
            ws0Var.f = 1;
            objG = g30Var.G(ws0Var);
            if (objG != objF2) {
            }
            return objF2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str4 = ws0Var.c;
                String str5 = ws0Var.b;
                xs0Var = ws0Var.a;
                n32.b(objG);
                str2 = str4;
                str3 = str5;
                return new q01(new vs0(str3, str2, (String) objG, xs0Var.b.e.getValue() != null ? "fa" : null, true));
            }
            String str6 = ws0Var.b;
            xs0 xs0Var2 = ws0Var.a;
            n32.b(objG);
            str = str6;
            this = xs0Var2;
            String str7 = (String) objG;
            g30 g30Var2 = this.a;
            ws0Var.a = this;
            ws0Var.b = str;
            ws0Var.c = str7;
            ws0Var.f = 3;
            objF = g30Var2.F(ws0Var);
            if (objF != objF2) {
                str2 = str7;
                objG = objF;
                str3 = str;
                xs0Var = this;
                return new q01(new vs0(str3, str2, (String) objG, xs0Var.b.e.getValue() != null ? "fa" : null, true));
            }
            return objF2;
        }
        this = ws0Var.a;
        n32.b(objG);
        String str8 = (String) objG;
        g30 g30Var3 = this.a;
        ws0Var.a = this;
        ws0Var.b = str8;
        ws0Var.f = 2;
        Object objH = g30Var3.H(ws0Var);
        if (objH != objF2) {
            str = str8;
            objG = objH;
            String str72 = (String) objG;
            g30 g30Var22 = this.a;
            ws0Var.a = this;
            ws0Var.b = str;
            ws0Var.c = str72;
            ws0Var.f = 3;
            objF = g30Var22.F(ws0Var);
            if (objF != objF2) {
            }
        }
        return objF2;
    }
}
