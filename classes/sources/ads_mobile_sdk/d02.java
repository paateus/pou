package ads_mobile_sdk;

import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d02 implements defpackage.vt3 {
    public final /* synthetic */ defpackage.vt3 a;
    public final /* synthetic */ e02 b;

    public d02(defpackage.vt3 vt3Var, e02 e02Var) {
        this.a = vt3Var;
        this.b = e02Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, int i, r10 r10Var) {
        c02 c02Var;
        if (r10Var instanceof c02) {
            c02Var = (c02) r10Var;
            int i2 = c02Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02Var.d = i2 - Integer.MIN_VALUE;
            } else {
                c02Var = new c02(this, r10Var);
            }
        }
        Object objA = c02Var.b;
        Object objF = xz0.f();
        int i3 = c02Var.d;
        if (i3 == 0) {
            n32.b(objA);
            defpackage.vt3 vt3Var = this.a;
            c02Var.a = this;
            c02Var.d = 1;
            objA = vt3Var.a(str, i, c02Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = c02Var.a;
            n32.b(objA);
        }
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            return (i01) ja4Var;
        }
        ja4Var.getClass();
        return new q01(new b02((mh0) ((q01) ja4Var).b, this.b));
    }

    @Override // defpackage.vt3
    public final boolean b() {
        return this.a.b();
    }
}
