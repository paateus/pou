package ads_mobile_sdk;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import defpackage.d94;
import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a4 extends ou {
    public final g30 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(g30 g30Var, ex0 ex0Var, f0 f0Var, g83 g83Var, d94 d94Var, o20 o20Var) {
        super(d94Var, o20Var, g83Var, ex0Var, f0Var);
        o20Var.getClass();
        g30Var.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        g83Var.getClass();
        f0Var.getClass();
        this.l = g30Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(a4 a4Var, r10 r10Var) {
        y3 y3Var;
        if (r10Var instanceof y3) {
            y3Var = (y3) r10Var;
            int i = y3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                y3Var.c = i - Integer.MIN_VALUE;
            } else {
                y3Var = new y3(a4Var, r10Var);
            }
        }
        Object objG = y3Var.a;
        Object objF = xz0.f();
        int i2 = y3Var.c;
        AdvertisingIdClient.Info info = null;
        if (i2 == 0) {
            n32.b(objG);
            o20 o20Var = a4Var.d;
            z3 z3Var = new z3(a4Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            o50 o50VarB = zn.b(o20Var, sb0Var, (s20) null, new vs3(z3Var, null), 2, (Object) null);
            y3Var.c = 1;
            objG = o50VarB.G(y3Var);
            if (objG == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objG);
        }
        ja4 ja4Var = (ja4) objG;
        if (ja4Var != null) {
            if (ja4Var instanceof i01) {
                return (i01) ja4Var;
            }
            info = (AdvertisingIdClient.Info) ((q01) ja4Var).b;
        }
        return new q01(new x3(info));
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.AD_ID_INFO;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        return a(this, r10Var);
    }

    @Override // ads_mobile_sdk.ou, ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        ex0 ex0Var = this.f;
        ex0Var.getClass();
        return ((Boolean) ex0Var.a("gads:ad_id_init_from_signal_source_enabled", Boolean.FALSE, yr.b)).booleanValue() ? ou.c(this, r10Var) : new q01(j03.a);
    }
}
