package ads_mobile_sdk;

import defpackage.lg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y40 implements lg4 {
    public final /* synthetic */ ry1 a;

    public y40(ry1 ry1Var) {
        this.a = ry1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.fc3 fc3Var, r10 r10Var) {
        x40 x40Var;
        if (r10Var instanceof x40) {
            x40Var = (x40) r10Var;
            int i = x40Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                x40Var.c = i - Integer.MIN_VALUE;
            } else {
                x40Var = new x40(this, r10Var);
            }
        }
        Object obj = x40Var.a;
        Object objF = xz0.f();
        int i2 = x40Var.c;
        if (i2 == 0) {
            n32.b(obj);
            bn0 w40Var = new w40(this.a, null);
            x40Var.c = 1;
            if (fc3Var.a(w40Var, x40Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }

    @Override // defpackage.lg4
    public final /* bridge */ /* synthetic */ Object a(Object obj, or1 or1Var) {
        return a((defpackage.fc3) obj, (r10) or1Var);
    }
}
