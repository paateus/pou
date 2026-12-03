package ads_mobile_sdk;

import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uz3 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ yz3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz3(yz3 yz3Var, r10 r10Var) {
        super(2, r10Var);
        this.d = yz3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new uz3(this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new uz3(this.d, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007d A[Catch: all -> 0x0089, TryCatch #5 {all -> 0x0089, blocks: (B:33:0x0076, B:35:0x007d, B:37:0x0081, B:39:0x0085, B:42:0x008b, B:44:0x008f, B:46:0x0093, B:48:0x0097, B:49:0x0098, B:50:0x009d, B:51:0x009e, B:52:0x00a5, B:53:0x00a6, B:54:0x00ad, B:55:0x00ae), top: B:109:0x0076, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ae A[Catch: all -> 0x0089, TRY_LEAVE, TryCatch #5 {all -> 0x0089, blocks: (B:33:0x0076, B:35:0x007d, B:37:0x0081, B:39:0x0085, B:42:0x008b, B:44:0x008f, B:46:0x0093, B:48:0x0097, B:49:0x0098, B:50:0x009d, B:51:0x009e, B:52:0x00a5, B:53:0x00a6, B:54:0x00ad, B:55:0x00ae), top: B:109:0x0076, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e3 A[Catch: all -> 0x00ef, TryCatch #8 {all -> 0x00ef, blocks: (B:71:0x00dc, B:73:0x00e3, B:75:0x00e7, B:77:0x00eb, B:80:0x00f1, B:82:0x00f5, B:84:0x00f9, B:86:0x00fd, B:87:0x00fe, B:88:0x0103, B:89:0x0104, B:90:0x010b, B:91:0x010c, B:92:0x0113, B:93:0x0114), top: B:114:0x00dc, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114 A[Catch: all -> 0x00ef, TRY_LEAVE, TryCatch #8 {all -> 0x00ef, blocks: (B:71:0x00dc, B:73:0x00e3, B:75:0x00e7, B:77:0x00eb, B:80:0x00f1, B:82:0x00f5, B:84:0x00f9, B:86:0x00fd, B:87:0x00fe, B:88:0x0103, B:89:0x0104, B:90:0x010b, B:91:0x010c, B:92:0x0113, B:93:0x0114), top: B:114:0x00dc, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3VarA2;
        rr3 rr3Var2;
        Object objF = xz0.f();
        int i = this.c;
        try {
            if (i == 0) {
                n32.b(obj);
                yz3 yz3Var = this.d;
                g83 g83Var = yz3Var.h;
                s11 s11Var = s11.CUI_NAME_STARTUP_WEBVIEW;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    rr3VarA2 = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        this.a = rr3VarA2;
                        this.b = rr3VarA2;
                        this.c = 1;
                        if (yz3.a(yz3Var, this) != objF) {
                            rr3Var2 = rr3VarA2;
                            j03 j03Var = j03.a;
                            fu.a(rr3Var2, (Throwable) null);
                        }
                    } catch (Throwable th) {
                        th = th;
                        rr3Var2 = rr3VarA2;
                        rr3VarA2.b(th);
                        if (!(th instanceof la4)) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            rr3VarA2.a(th);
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
                    }
                } else {
                    rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        this.a = rr3VarA;
                        this.b = rr3VarA;
                        this.c = 2;
                        if (yz3.a(yz3Var, this) != objF) {
                            rr3Var = rr3VarA;
                            j03 j03Var2 = j03.a;
                            fu.a(rr3Var, (Throwable) null);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        rr3Var = rr3VarA;
                        rr3VarA.b(th);
                        if (!(th instanceof la4)) {
                        }
                    }
                }
                return objF;
            }
            if (i == 1) {
                rr3Var2 = this.b;
                rr3VarA2 = this.a;
                try {
                    n32.b(obj);
                    j03 j03Var3 = j03.a;
                    fu.a(rr3Var2, (Throwable) null);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        rr3VarA2.b(th);
                        if (!(th instanceof la4)) {
                        }
                    } finally {
                    }
                }
            } else {
                if (i != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rr3Var = this.b;
                rr3VarA = this.a;
                try {
                    n32.b(obj);
                    j03 j03Var22 = j03.a;
                    fu.a(rr3Var, (Throwable) null);
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        rr3VarA.b(th);
                        if (!(th instanceof la4)) {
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
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            this.d.k.a();
            return j03.a;
        } catch (Throwable th5) {
            this.d.k.a();
            throw th5;
        }
    }
}
