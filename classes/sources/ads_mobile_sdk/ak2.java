package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ak2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ ek2 c;
    public final /* synthetic */ ko d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak2(long j, ek2 ek2Var, ko koVar, r10 r10Var) {
        super(2, r10Var);
        this.b = j;
        this.c = ek2Var;
        this.d = koVar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ak2(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (ads_mobile_sdk.ek2.a(r13, (r10) r12) == r0) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        nm2 nm2Var;
        nm2 nm2Var2;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            if (s80.o(this.b, s80.b.c()) > 0) {
                long j = this.b;
                this.a = 1;
                if (t50.b(j, this) != objF) {
                }
                return objF;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                this.c.e.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ko koVar = this.d;
                long j2 = jCurrentTimeMillis - koVar.f;
                ek2 ek2Var = this.c;
                g83 g83Var = ek2Var.d;
                s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_AUTO_REFRESH;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        rr3 rr3VarA = hs3.a();
                        nm2 nm2Var3 = rr3VarA.a.b.f;
                        if (nm2Var3 != null) {
                            vz0.a aVarU = nm2Var3.u();
                            aVarU.getClass();
                            ld ldVar = (ld) aVarU;
                            ldVar.getClass();
                            ldVar.i(j2);
                            vz0 vz0VarB = ldVar.b();
                            vz0VarB.getClass();
                            nm2Var2 = (nm2) vz0VarB;
                            if (nm2Var2 == null) {
                                ld ldVarV = nm2.v();
                                ldVarV.getClass();
                                ldVarV.getClass();
                                ldVarV.i(j2);
                                vz0 vz0VarB2 = ldVarV.b();
                                vz0VarB2.getClass();
                                nm2Var2 = (nm2) vz0VarB2;
                            }
                            rr3VarA.a.b.f = nm2Var2;
                            ((al2) ek2Var.b.get()).a(koVar.b, koVar.c, koVar.d, koVar.e);
                            j03 j03Var = j03.a;
                            fu.a(tu2VarA, (Throwable) null);
                        } else {
                            ld ldVarV2 = nm2.v();
                            ldVarV2.getClass();
                            ldVarV2.getClass();
                            ldVarV2.i(j2);
                            vz0 vz0VarB22 = ldVarV2.b();
                            vz0VarB22.getClass();
                            nm2Var2 = (nm2) vz0VarB22;
                            rr3VarA.a.b.f = nm2Var2;
                            ((al2) ek2Var.b.get()).a(koVar.b, koVar.c, koVar.d, koVar.e);
                            j03 j03Var2 = j03.a;
                            fu.a(tu2VarA, (Throwable) null);
                        }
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
                    rr3 rr3VarA2 = hs3.a(s11Var, tv.l(), true);
                    try {
                        rr3 rr3VarA3 = hs3.a();
                        nm2 nm2Var4 = rr3VarA3.a.b.f;
                        if (nm2Var4 != null) {
                            vz0.a aVarU2 = nm2Var4.u();
                            aVarU2.getClass();
                            ld ldVar2 = (ld) aVarU2;
                            ldVar2.getClass();
                            ldVar2.i(j2);
                            vz0 vz0VarB3 = ldVar2.b();
                            vz0VarB3.getClass();
                            nm2Var = (nm2) vz0VarB3;
                            if (nm2Var == null) {
                                ld ldVarV3 = nm2.v();
                                ldVarV3.getClass();
                                ldVarV3.getClass();
                                ldVarV3.i(j2);
                                vz0 vz0VarB4 = ldVarV3.b();
                                vz0VarB4.getClass();
                                nm2Var = (nm2) vz0VarB4;
                            }
                            rr3VarA3.a.b.f = nm2Var;
                            ((al2) ek2Var.b.get()).a(koVar.b, koVar.c, koVar.d, koVar.e);
                            j03 j03Var3 = j03.a;
                            fu.a(rr3VarA2, (Throwable) null);
                        } else {
                            ld ldVarV32 = nm2.v();
                            ldVarV32.getClass();
                            ldVarV32.getClass();
                            ldVarV32.i(j2);
                            vz0 vz0VarB42 = ldVarV32.b();
                            vz0VarB42.getClass();
                            nm2Var = (nm2) vz0VarB42;
                            rr3VarA3.a.b.f = nm2Var;
                            ((al2) ek2Var.b.get()).a(koVar.b, koVar.c, koVar.d, koVar.e);
                            j03 j03Var32 = j03.a;
                            fu.a(rr3VarA2, (Throwable) null);
                        }
                    } catch (Throwable th2) {
                        try {
                            rr3VarA2.b(th2);
                            if (th2 instanceof la4) {
                                throw th2;
                            }
                            if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                                rr3VarA2.a(th2);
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
            n32.b(obj);
        }
        defpackage.cj3 cj3Var = this.c.c;
        cj3Var.getClass();
        if (!((Boolean) cj3Var.a("gads:pc:enable_auto_refresh", Boolean.FALSE, yr.b)).booleanValue()) {
            return j03.a;
        }
        ek2 ek2Var2 = this.c;
        this.a = 2;
    }
}
