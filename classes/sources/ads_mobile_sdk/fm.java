package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fm implements z54 {
    public final g30 a;

    public fm(g30 g30Var) {
        g30Var.getClass();
        this.a = g30Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.APP_SET_ID;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        em emVar;
        fu fuVar;
        if (r10Var instanceof em) {
            emVar = (em) r10Var;
            int i = emVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                emVar.c = i - Integer.MIN_VALUE;
            } else {
                emVar = new em(this, r10Var);
            }
        }
        Object objE = emVar.a;
        Object objF = xz0.f();
        int i2 = emVar.c;
        if (i2 == 0) {
            n32.b(objE);
            g30 g30Var = this.a;
            emVar.c = 1;
            objE = g30Var.E(emVar);
            if (objE == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objE);
        }
        ja4 ja4Var = (ja4) objE;
        if (ja4Var == null) {
            fuVar = null;
        } else {
            if (ja4Var instanceof i01) {
                return (i01) ja4Var;
            }
            fuVar = (fu) ((q01) ja4Var).b;
        }
        return new q01(new dm(fuVar != null ? fuVar.a : null));
    }
}
