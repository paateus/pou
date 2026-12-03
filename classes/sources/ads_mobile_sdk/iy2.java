package ads_mobile_sdk;

import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class iy2 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ wy2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy2(wy2 wy2Var, r10 r10Var) {
        super(2, r10Var);
        this.d = wy2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new iy2(this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new iy2(this.d, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:30:0x0072, B:32:0x0079, B:34:0x007d, B:36:0x0081, B:39:0x0087, B:41:0x008b, B:43:0x008f, B:45:0x0093, B:46:0x0094, B:47:0x0099, B:48:0x009a, B:49:0x00a1, B:50:0x00a2, B:51:0x00a9, B:52:0x00aa), top: B:94:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00aa A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #0 {all -> 0x0085, blocks: (B:30:0x0072, B:32:0x0079, B:34:0x007d, B:36:0x0081, B:39:0x0087, B:41:0x008b, B:43:0x008f, B:45:0x0093, B:46:0x0094, B:47:0x0099, B:48:0x009a, B:49:0x00a1, B:50:0x00a2, B:51:0x00a9, B:52:0x00aa), top: B:94:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00da A[Catch: all -> 0x00e6, TryCatch #1 {all -> 0x00e6, blocks: (B:67:0x00d3, B:69:0x00da, B:71:0x00de, B:73:0x00e2, B:76:0x00e8, B:78:0x00ec, B:80:0x00f0, B:82:0x00f4, B:83:0x00f5, B:84:0x00fa, B:85:0x00fb, B:86:0x0102, B:87:0x0103, B:88:0x010a, B:89:0x010b), top: B:95:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010b A[Catch: all -> 0x00e6, TRY_LEAVE, TryCatch #1 {all -> 0x00e6, blocks: (B:67:0x00d3, B:69:0x00da, B:71:0x00de, B:73:0x00e2, B:76:0x00e8, B:78:0x00ec, B:80:0x00f0, B:82:0x00f4, B:83:0x00f5, B:84:0x00fa, B:85:0x00fb, B:86:0x0102, B:87:0x0103, B:88:0x010a, B:89:0x010b), top: B:95:0x00d3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3Var;
        CancellationException th;
        rr3 rr3Var2;
        rr3 rr3Var3;
        CancellationException th2;
        rr3 rr3Var4;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            wy2 wy2Var = this.d;
            v61[] v61VarArr = wy2.C;
            g83 g83Var = wy2Var.e;
            s11 s11Var = s11.CUI_NAME_ADREQUEST;
            String string = wy2Var.g.toString();
            ps3[] ps3VarArr = ps3.a;
            List listO = tv.o(new String[]{string, "BANNER_AD_REFRESH"});
            wy2 wy2Var2 = this.d;
            ks3 ks3Var = wy2Var2.c;
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listO, ks3Var);
                try {
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                    this.c = 1;
                    Object objA = wy2.a(wy2Var2, (r10) this);
                    if (objA != objF) {
                        rr3Var3 = tu2VarA;
                        obj = objA;
                        rr3Var4 = rr3Var3;
                        defpackage.lo1 lo1Var = (defpackage.lo1) obj;
                        fu.a(rr3Var3, (Throwable) null);
                        return lo1Var;
                    }
                } catch (Throwable th3) {
                    rr3Var3 = tu2VarA;
                    th2 = th3;
                    rr3Var4 = rr3Var3;
                    rr3Var4.b(th2);
                    if (!(th2 instanceof la4)) {
                    }
                }
            } else {
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                    this.c = 2;
                    Object objA2 = wy2.a(wy2Var2, (r10) this);
                    if (objA2 != objF) {
                        rr3Var = rr3VarA;
                        obj = objA2;
                        rr3Var2 = rr3Var;
                        defpackage.lo1 lo1Var2 = (defpackage.lo1) obj;
                        fu.a(rr3Var, (Throwable) null);
                        return lo1Var2;
                    }
                } catch (Throwable th4) {
                    rr3Var = rr3VarA;
                    th = th4;
                    rr3Var2 = rr3Var;
                    rr3Var2.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = this.b;
            rr3Var2 = this.a;
            try {
                n32.b(obj);
                defpackage.lo1 lo1Var22 = (defpackage.lo1) obj;
                fu.a(rr3Var, (Throwable) null);
                return lo1Var22;
            } catch (Throwable th5) {
                th = th5;
                try {
                    rr3Var2.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3Var2.a(th);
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
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        rr3Var3 = this.b;
        rr3Var4 = this.a;
        try {
            n32.b(obj);
            defpackage.lo1 lo1Var3 = (defpackage.lo1) obj;
            fu.a(rr3Var3, (Throwable) null);
            return lo1Var3;
        } catch (Throwable th6) {
            th2 = th6;
            try {
                rr3Var4.b(th2);
                if (!(th2 instanceof la4)) {
                    throw th2;
                }
                if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                    rr3Var4.a(th2);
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
}
