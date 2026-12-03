package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kd3 implements z54 {
    public final g30 a;

    public kd3(g30 g30Var) {
        g30Var.getClass();
        this.a = g30Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.CONSENT_STRINGS;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        jd3 jd3Var;
        if (r10Var instanceof jd3) {
            jd3Var = (jd3) r10Var;
            int i = jd3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                jd3Var.c = i - Integer.MIN_VALUE;
            } else {
                jd3Var = new jd3(this, r10Var);
            }
        }
        Object objD = jd3Var.a;
        Object objF = xz0.f();
        int i2 = jd3Var.c;
        if (i2 == 0) {
            n32.b(objD);
            g30 g30Var = this.a;
            jd3Var.c = 1;
            g30Var.getClass();
            objD = g30.d(g30Var, jd3Var);
            if (objD == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objD);
        }
        return new q01(new id3((Bundle) objD));
    }
}
