package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vr1 extends lt2 implements nm0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ yr1 d;
    public final /* synthetic */ t53 e;
    public final /* synthetic */ JsonObject f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr1(yr1 yr1Var, t53 t53Var, JsonObject jsonObject, r10 r10Var) {
        super(1, r10Var);
        this.d = yr1Var;
        this.e = t53Var;
        this.f = jsonObject;
    }

    public final r10 create(r10 r10Var) {
        return new vr1(this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[Catch: all -> 0x0089, TryCatch #5 {all -> 0x0089, blocks: (B:29:0x0076, B:31:0x007d, B:33:0x0081, B:35:0x0085, B:38:0x008b, B:40:0x008f, B:42:0x0093, B:44:0x0097, B:45:0x0098, B:46:0x009d, B:47:0x009e, B:48:0x00a5, B:49:0x00a6, B:50:0x00ad, B:51:0x00ae), top: B:104:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae A[Catch: all -> 0x0089, TRY_LEAVE, TryCatch #5 {all -> 0x0089, blocks: (B:29:0x0076, B:31:0x007d, B:33:0x0081, B:35:0x0085, B:38:0x008b, B:40:0x008f, B:42:0x0093, B:44:0x0097, B:45:0x0098, B:46:0x009d, B:47:0x009e, B:48:0x00a5, B:49:0x00a6, B:50:0x00ad, B:51:0x00ae), top: B:104:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ee A[Catch: all -> 0x00fa, TryCatch #7 {all -> 0x00fa, blocks: (B:67:0x00e7, B:69:0x00ee, B:71:0x00f2, B:73:0x00f6, B:76:0x00fc, B:78:0x0100, B:80:0x0104, B:82:0x0108, B:83:0x0109, B:84:0x010e, B:85:0x010f, B:86:0x0116, B:87:0x0117, B:88:0x011e, B:89:0x011f), top: B:107:0x00e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011f A[Catch: all -> 0x00fa, TRY_LEAVE, TryCatch #7 {all -> 0x00fa, blocks: (B:67:0x00e7, B:69:0x00ee, B:71:0x00f2, B:73:0x00f6, B:76:0x00fc, B:78:0x0100, B:80:0x0104, B:82:0x0108, B:83:0x0109, B:84:0x010e, B:85:0x010f, B:86:0x0116, B:87:0x0117, B:88:0x011e, B:89:0x011f), top: B:107:0x00e7 }] */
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
            g83 g83Var = this.d.a;
            s11 s11Var = s11.CUI_NAME_GMSG;
            List listL = tv.l();
            ks3 ks3Var = this.d.b;
            t53 t53Var = this.e;
            JsonObject jsonObject = this.f;
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    uj2 uj2VarE = hs3.a().e();
                    t53Var.getClass();
                    uj2VarE.l = u11.GMSG_NAME_RESULT;
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                    this.c = 1;
                    if (t53Var.a(jsonObject, this) != objF) {
                        rr3Var3 = tu2VarA;
                        j03 j03Var = j03.a;
                        fu.a(rr3Var3, (Throwable) null);
                    }
                } catch (Throwable th3) {
                    rr3Var3 = tu2VarA;
                    th2 = th3;
                    rr3Var4 = rr3Var3;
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
                }
            } else {
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    uj2 uj2VarE2 = hs3.a().e();
                    t53Var.getClass();
                    uj2VarE2.l = u11.GMSG_NAME_RESULT;
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                    this.c = 2;
                    if (t53Var.a(jsonObject, this) != objF) {
                        rr3Var = rr3VarA;
                        j03 j03Var2 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                    }
                } catch (Throwable th4) {
                    rr3Var = rr3VarA;
                    th = th4;
                    rr3Var2 = rr3Var;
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
                }
            }
            return objF;
        }
        if (i == 1) {
            rr3Var3 = this.b;
            rr3Var4 = this.a;
            try {
                n32.b(obj);
                j03 j03Var3 = j03.a;
                fu.a(rr3Var3, (Throwable) null);
            } catch (Throwable th5) {
                th2 = th5;
                try {
                    rr3Var4.b(th2);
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
            rr3Var2 = this.a;
            try {
                n32.b(obj);
                j03 j03Var22 = j03.a;
                fu.a(rr3Var, (Throwable) null);
            } catch (Throwable th6) {
                th = th6;
                try {
                    rr3Var2.b(th);
                    if (!(th instanceof la4)) {
                    }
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
