package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.la4;
import defpackage.z54;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class pl3 extends nc1 implements z54 {
    public ja4 c;

    public /* synthetic */ pl3() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(pl3 pl3Var, r10 r10Var) {
        ol3 ol3Var;
        if (r10Var instanceof ol3) {
            ol3Var = (ol3) r10Var;
            int i = ol3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ol3Var.d = i - Integer.MIN_VALUE;
            } else {
                ol3Var = new ol3(pl3Var, r10Var);
            }
        }
        Object objS = ol3Var.b;
        Object objF = xz0.f();
        int i2 = ol3Var.d;
        if (i2 == 0) {
            n32.b(objS);
            ol3Var.a = pl3Var;
            ol3Var.d = 1;
            objS = pl3Var.s(ol3Var);
            if (objS == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pl3Var = ol3Var.a;
            n32.b(objS);
        }
        pl3Var.c = (ja4) objS;
        return new q01(j03.a);
    }

    @Override // defpackage.z54
    public final Object b(r10 r10Var) {
        s11 s11Var = s11.CUI_NAME_SIGNAL;
        WeakHashMap weakHashMap = hs3.a;
        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
        try {
            hs3.a().e().t = new gh3(f(), q11.CACHED, 4);
            ja4 ja4Var = this.c;
            if (ja4Var == null) {
                vz0.l("result");
                ja4Var = null;
            }
            if (ja4Var instanceof i01) {
                xs3.a((i01) ja4Var, false);
            }
            fu.a(rr3VarA, (Throwable) null);
            return ja4Var;
        } catch (Throwable th) {
            try {
                rr3VarA.b(th);
                if (th instanceof la4) {
                    throw th;
                }
                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                    rr3VarA.a(th);
                }
                if (th instanceof dw2) {
                    throw new i21((dw2) th);
                }
                if (th instanceof CancellationException) {
                    throw new wz0(th);
                }
                if (th instanceof w01) {
                    throw th;
                }
                throw new b01(th);
            } finally {
            }
        }
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        return a(this, r10Var);
    }

    public pl3(s11 s11Var) {
        super(s11Var, 2);
    }
}
