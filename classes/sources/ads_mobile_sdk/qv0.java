package ads_mobile_sdk;

import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qv0 extends lt2 implements bn0 {
    public final /* synthetic */ rv0 a;
    public final /* synthetic */ s11 b;
    public final /* synthetic */ on3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv0(rv0 rv0Var, s11 s11Var, on3 on3Var, r10 r10Var) {
        super(2, r10Var);
        this.a = rv0Var;
        this.b = s11Var;
        this.c = on3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new qv0(this.a, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        g83 g83Var = this.a.g;
        s11 s11Var = this.b;
        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
        on3 on3Var = this.c;
        List listL = tv.l();
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                hs3.a().e().M = on3Var;
                j03 j03Var = j03.a;
                fu.a(tu2VarA, (Throwable) null);
            } catch (Throwable th) {
                try {
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        tu2VarA.a(th);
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
        } else {
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                hs3.a().e().M = on3Var;
                j03 j03Var2 = j03.a;
                fu.a(rr3VarA, (Throwable) null);
            } catch (Throwable th2) {
                try {
                    rr3VarA.b(th2);
                    if (th2 instanceof la4) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3VarA.a(th2);
                    }
                    if (th2 instanceof dw2) {
                        throw new i21((dw2) th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new wz0(th2);
                    }
                    if (th2 instanceof w01) {
                        throw th2;
                    }
                    throw new b01(th2);
                } finally {
                }
            }
        }
        return j03.a;
    }
}
