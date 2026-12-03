package ads_mobile_sdk;

import com.google.common.io.BaseEncoding;
import defpackage.o54;
import defpackage.z94;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lw3 implements o54 {
    public final g30 a;
    public final z94 b;

    public lw3(g30 g30Var, z94 z94Var) {
        g30Var.getClass();
        z94Var.getClass();
        this.a = g30Var;
        this.b = z94Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        kw3 kw3Var;
        if (r10Var instanceof kw3) {
            kw3Var = (kw3) r10Var;
            int i = kw3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                kw3Var.d = i - Integer.MIN_VALUE;
            } else {
                kw3Var = new kw3(this, r10Var);
            }
        }
        Object obj = kw3Var.b;
        Object objF = xz0.f();
        int i2 = kw3Var.d;
        try {
            if (i2 == 0) {
                n32.b(obj);
                String str = (String) map.get("allowlist");
                if (str == null) {
                    xs3.a("Allowlist is missing from an updateAllowlist GMSG: " + map, null, 6);
                    return j03.a;
                }
                try {
                    byte[] bArrD = BaseEncoding.c().d(str);
                    bArrD.getClass();
                    g30 g30Var = this.a;
                    u00 u00VarA = u00.a(bArrD);
                    u00VarA.getClass();
                    kw3Var.a = this;
                    kw3Var.d = 1;
                    if (g30Var.b(u00VarA, (r10) kw3Var) == objF) {
                        return objF;
                    }
                } catch (IllegalArgumentException e) {
                    xs3.a(xs3.a, e);
                    ((as3) this.b).a("Allowlist gmsg param is not a valid encoded string.", (Throwable) e);
                    return j03.a;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lw3 lw3Var = kw3Var.a;
                n32.b(obj);
            }
            this = j03.a;
            return this;
        } catch (np1 e2) {
            xs3.a(xs3.a, e2);
            ((as3) this.b).a("Allowlist proto deserialization failed.", (Throwable) e2);
            return j03.a;
        }
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_UPDATE_CONSENT_ALLOWLIST;
    }
}
