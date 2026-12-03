package ads_mobile_sdk;

import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ll1 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ cm1 d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll1(cm1 cm1Var, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.d = cm1Var;
        this.e = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ll1(this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ll1(this.d, this.e, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Throwable th;
        rr3 rr3Var;
        rr3 rr3Var2;
        Throwable th2;
        rr3 rr3Var3;
        rr3 rr3Var4;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            cm1 cm1Var = this.d;
            g83 g83Var = cm1Var.g;
            s11 s11Var = s11.CUI_NAME_SDKINIT_INIT_CONTENT_PROVIDER;
            boolean z = this.e;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    hs3.a().e().P = z ? r11.CONTENT_PROVIDER_TYPE_EARLY_INIT_WITH_WEBVIEW : r11.CONTENT_PROVIDER_TYPE_EARLY_INIT;
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                    this.c = 1;
                } catch (Throwable th3) {
                    th2 = th3;
                    rr3Var3 = tu2VarA;
                    rr3Var4 = rr3Var3;
                    f01.a("Early initialization failed", th2);
                    j03 j03Var = j03.a;
                    fu.a(rr3Var4, (Throwable) null);
                    return j03.a;
                }
                if (cm1Var.b(this) != objF) {
                    rr3Var4 = tu2VarA;
                    j03 j03Var2 = j03.a;
                    fu.a(rr3Var4, (Throwable) null);
                }
            } else {
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    hs3.a().e().P = z ? r11.CONTENT_PROVIDER_TYPE_EARLY_INIT_WITH_WEBVIEW : r11.CONTENT_PROVIDER_TYPE_EARLY_INIT;
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                    this.c = 2;
                } catch (Throwable th4) {
                    th = th4;
                    rr3Var = rr3VarA;
                    rr3Var2 = rr3Var;
                    f01.a("Early initialization failed", th);
                    j03 j03Var3 = j03.a;
                    fu.a(rr3Var2, (Throwable) null);
                    return j03.a;
                }
                if (cm1Var.b(this) != objF) {
                    rr3Var2 = rr3VarA;
                    j03 j03Var32 = j03.a;
                    fu.a(rr3Var2, (Throwable) null);
                }
            }
            return objF;
        }
        if (i == 1) {
            rr3Var4 = this.b;
            rr3Var3 = this.a;
            try {
                n32.b(obj);
            } catch (Throwable th5) {
                th2 = th5;
                try {
                    f01.a("Early initialization failed", th2);
                    j03 j03Var22 = j03.a;
                    fu.a(rr3Var4, (Throwable) null);
                    return j03.a;
                } catch (Throwable th6) {
                    try {
                        rr3Var3.b(th6);
                        if (th6 instanceof la4) {
                            throw th6;
                        }
                        if (!(th6 instanceof dw2) && !(th6 instanceof CancellationException)) {
                            rr3Var3.a(th6);
                        }
                        if (th6 instanceof dw2) {
                            throw new i21((dw2) th6);
                        }
                        if (th6 instanceof CancellationException) {
                            throw new wz0(th6);
                        }
                        if (th6 instanceof w01) {
                            throw th6;
                        }
                        throw new b01(th6);
                    } finally {
                    }
                }
            }
            j03 j03Var222 = j03.a;
            fu.a(rr3Var4, (Throwable) null);
        } else {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var2 = this.b;
            rr3Var = this.a;
            try {
                n32.b(obj);
            } catch (Throwable th7) {
                th = th7;
                try {
                    f01.a("Early initialization failed", th);
                    j03 j03Var322 = j03.a;
                    fu.a(rr3Var2, (Throwable) null);
                    return j03.a;
                } catch (Throwable th8) {
                    try {
                        rr3Var.b(th8);
                        if (th8 instanceof la4) {
                            throw th8;
                        }
                        if (!(th8 instanceof dw2) && !(th8 instanceof CancellationException)) {
                            rr3Var.a(th8);
                        }
                        if (th8 instanceof dw2) {
                            throw new i21((dw2) th8);
                        }
                        if (th8 instanceof CancellationException) {
                            throw new wz0(th8);
                        }
                        if (th8 instanceof w01) {
                            throw th8;
                        }
                        throw new b01(th8);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            j03 j03Var3222 = j03.a;
            fu.a(rr3Var2, (Throwable) null);
        }
        return j03.a;
    }
}
