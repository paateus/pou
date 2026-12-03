package ads_mobile_sdk;

import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ko2 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ mo2 d;
    public final /* synthetic */ s11 e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko2(mo2 mo2Var, s11 s11Var, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.d = mo2Var;
        this.e = s11Var;
        this.f = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ko2(this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0080 A[Catch: all -> 0x008c, TryCatch #6 {all -> 0x008c, blocks: (B:30:0x0079, B:32:0x0080, B:34:0x0084, B:36:0x0088, B:39:0x008e, B:41:0x0092, B:43:0x0096, B:45:0x009a, B:46:0x009b, B:47:0x00a0, B:48:0x00a1, B:49:0x00a8, B:50:0x00a9, B:51:0x00b0, B:52:0x00b1), top: B:108:0x0079 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b1 A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #6 {all -> 0x008c, blocks: (B:30:0x0079, B:32:0x0080, B:34:0x0084, B:36:0x0088, B:39:0x008e, B:41:0x0092, B:43:0x0096, B:45:0x009a, B:46:0x009b, B:47:0x00a0, B:48:0x00a1, B:49:0x00a8, B:50:0x00a9, B:51:0x00b0, B:52:0x00b1), top: B:108:0x0079 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e3 A[Catch: all -> 0x00ef, TryCatch #7 {all -> 0x00ef, blocks: (B:69:0x00dc, B:71:0x00e3, B:73:0x00e7, B:75:0x00eb, B:78:0x00f1, B:80:0x00f5, B:82:0x00f9, B:84:0x00fd, B:85:0x00fe, B:86:0x0103, B:87:0x0104, B:88:0x010b, B:89:0x010c, B:90:0x0113, B:91:0x0114), top: B:109:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114 A[Catch: all -> 0x00ef, TRY_LEAVE, TryCatch #7 {all -> 0x00ef, blocks: (B:69:0x00dc, B:71:0x00e3, B:73:0x00e7, B:75:0x00eb, B:78:0x00f1, B:80:0x00f5, B:82:0x00f9, B:84:0x00fd, B:85:0x00fe, B:86:0x0103, B:87:0x0104, B:88:0x010b, B:89:0x010c, B:90:0x0113, B:91:0x0114), top: B:109:0x00dc }] */
    /* JADX WARN: Type inference failed for: r13v32, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3VarA;
        CancellationException th;
        rr3 rr3Var;
        tu2 tu2VarA;
        CancellationException th2;
        rr3 rr3Var2;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            mo2 mo2Var = this.d;
            g83 g83Var = mo2Var.d;
            s11 s11Var = this.e;
            boolean z = this.f;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                    this.c = 1;
                    if (mo2.a(mo2Var, z, (r10) this) != objF) {
                        rr3Var2 = tu2VarA;
                        j03 j03Var = j03.a;
                        fu.a(rr3Var2, (Throwable) null);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    rr3Var2 = tu2VarA;
                    tu2VarA.b(th2);
                    if (!(th2 instanceof la4)) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        tu2VarA.a(th2);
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
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                    this.c = 2;
                    if (mo2.a(mo2Var, z, (r10) this) != objF) {
                        rr3Var = rr3VarA;
                        j03 j03Var2 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                    }
                } catch (Throwable th4) {
                    th = th4;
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
            ?? r13 = this.a;
            try {
                n32.b(obj);
                j03 j03Var3 = j03.a;
                fu.a(rr3Var2, (Throwable) null);
            } catch (Throwable th5) {
                th2 = th5;
                tu2VarA = r13;
                try {
                    tu2VarA.b(th2);
                    if (!(th2 instanceof la4)) {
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
            rr3 rr3Var3 = this.a;
            try {
                n32.b(obj);
                j03 j03Var22 = j03.a;
                fu.a(rr3Var, (Throwable) null);
            } catch (Throwable th6) {
                th = th6;
                rr3VarA = rr3Var3;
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
        return j03.a;
    }
}
