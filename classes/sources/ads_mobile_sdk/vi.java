package ads_mobile_sdk;

import defpackage.aw3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vi {
    public final aw3 a;

    public vi(aw3 aw3Var) {
        aw3Var.getClass();
        this.a = aw3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        ui uiVar;
        if (r10Var instanceof ui) {
            uiVar = (ui) r10Var;
            int i = uiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                uiVar.c = i - Integer.MIN_VALUE;
            } else {
                uiVar = new ui(this, r10Var);
            }
        }
        Object objT = uiVar.a;
        Object objF = xz0.f();
        int i2 = uiVar.c;
        if (i2 == 0) {
            n32.b(objT);
            mh0 data = ((defpackage.n40) this.a.get()).getData();
            uiVar.c = 1;
            objT = rh0.t(data, uiVar);
            if (objT == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objT);
        }
        ri riVar = (ri) objT;
        if (riVar != null) {
            return riVar.w();
        }
        return null;
    }
}
