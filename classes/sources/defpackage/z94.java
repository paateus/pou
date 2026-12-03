package defpackage;

import ads_mobile_sdk.as3;
import ads_mobile_sdk.ed2;
import ads_mobile_sdk.tr3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface z94 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object a(z94 z94Var, String str, ed2 ed2Var, r10 r10Var) {
        tr3 tr3Var;
        if (r10Var instanceof tr3) {
            tr3Var = (tr3) r10Var;
            int i = tr3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                tr3Var.e = i - Integer.MIN_VALUE;
            } else {
                tr3Var = new tr3(z94Var, r10Var);
            }
        }
        Object obj = tr3Var.c;
        Object objF = xz0.f();
        int i2 = tr3Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                tr3Var.a = z94Var;
                tr3Var.b = str;
                tr3Var.e = 1;
                Object objInvoke = ed2Var.invoke(tr3Var);
                return objInvoke == objF ? objF : objInvoke;
            }
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str2 = tr3Var.b;
            z94 z94Var2 = tr3Var.a;
            n32.b(obj);
            return obj;
        } catch (Exception e) {
            ((as3) z94Var).a(str, (Throwable) e);
            return null;
        }
    }

    default Object b(String str, lm0 lm0Var) {
        str.getClass();
        lm0Var.getClass();
        try {
            return lm0Var.invoke();
        } catch (Exception e) {
            ((as3) this).a(str, (Throwable) e);
            return null;
        }
    }
}
