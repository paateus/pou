package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.la4;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class nc1 {
    public final s11 a;
    public final boolean b;

    public /* synthetic */ nc1(s11 s11Var, int i) {
        this((i & 1) != 0 ? null : s11Var, (i & 2) != 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c7, code lost:
    
        if (r8 == r1) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #2 {all -> 0x0043, blocks: (B:20:0x003f, B:32:0x006b, B:34:0x0071), top: B:82:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0087 A[Catch: all -> 0x0093, TryCatch #1 {all -> 0x0093, blocks: (B:41:0x0080, B:43:0x0087, B:45:0x008b, B:47:0x008f, B:50:0x0095, B:52:0x0099, B:54:0x009d, B:56:0x00a1, B:57:0x00a2, B:58:0x00a7, B:59:0x00a8, B:60:0x00af, B:61:0x00b0, B:62:0x00b7, B:63:0x00b8), top: B:81:0x0080, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b8 A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #1 {all -> 0x0093, blocks: (B:41:0x0080, B:43:0x0087, B:45:0x008b, B:47:0x008f, B:50:0x0095, B:52:0x0099, B:54:0x009d, B:56:0x00a1, B:57:0x00a2, B:58:0x00a7, B:59:0x00a8, B:60:0x00af, B:61:0x00b0, B:62:0x00b7, B:63:0x00b8), top: B:81:0x0080, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(r10 r10Var) {
        mc1 mc1Var;
        nc1 nc1Var;
        Exception e;
        Object j01Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        if (r10Var instanceof mc1) {
            mc1Var = (mc1) r10Var;
            int i = mc1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                mc1Var.f = i - Integer.MIN_VALUE;
            } else {
                mc1Var = new mc1(this, r10Var);
            }
        }
        Object objU = mc1Var.d;
        Object objF = xz0.f();
        int i2 = mc1Var.f;
        try {
            if (i2 == 0) {
                n32.b(objU);
                s11 s11Var = this.a;
                if (s11Var != null) {
                    rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        mc1Var.a = this;
                        mc1Var.b = rr3VarA;
                        mc1Var.c = rr3VarA;
                        mc1Var.f = 1;
                        Object objU2 = u(mc1Var);
                        if (objU2 != objF) {
                            rr3Var = rr3VarA;
                            objU = objU2;
                            nc1Var = this;
                            rr3Var2 = rr3Var;
                            j01Var = (ja4) objU;
                            if (j01Var instanceof i01) {
                            }
                            fu.a(rr3Var2, (Throwable) null);
                        }
                    } catch (Throwable th) {
                        th = th;
                        rr3Var = rr3VarA;
                        rr3Var.b(th);
                        if (!(th instanceof la4)) {
                        }
                    }
                } else {
                    mc1Var.a = this;
                    mc1Var.f = 2;
                    objU = u(mc1Var);
                }
                return objF;
            }
            if (i2 == 1) {
                rr3Var2 = mc1Var.c;
                rr3Var = mc1Var.b;
                nc1Var = mc1Var.a;
                try {
                    n32.b(objU);
                    j01Var = (ja4) objU;
                    if (j01Var instanceof i01) {
                        xs3.a((i01) j01Var, false);
                    }
                    try {
                        fu.a(rr3Var2, (Throwable) null);
                    } catch (Exception e2) {
                        e = e2;
                        j01Var = new j01(e, null, null, 6);
                        if (!nc1Var.b) {
                        }
                    }
                } catch (Throwable th2) {
                    rr3VarA = rr3Var2;
                    this = nc1Var;
                    th = th2;
                    try {
                        rr3Var.b(th);
                        if (!(th instanceof la4)) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            rr3Var.a(th);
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
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = mc1Var.a;
                n32.b(objU);
                j01Var = (ja4) objU;
                nc1Var = this;
            }
        } catch (Exception e3) {
            nc1Var = this;
            e = e3;
        }
        return !nc1Var.b ? j01Var : new q01(j03.a);
    }

    public abstract Object u(r10 r10Var);

    public nc1(s11 s11Var, boolean z) {
        this.a = s11Var;
        this.b = z;
    }
}
