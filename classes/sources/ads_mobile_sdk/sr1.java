package ads_mobile_sdk;

import android.net.Uri;
import defpackage.la4;
import defpackage.o54;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sr1 extends lt2 implements nm0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ yr1 d;
    public final /* synthetic */ o54 e;
    public final /* synthetic */ r31 f;
    public final /* synthetic */ Uri g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr1(yr1 yr1Var, o54 o54Var, r31 r31Var, Uri uri, r10 r10Var) {
        super(1, r10Var);
        this.d = yr1Var;
        this.e = o54Var;
        this.f = r31Var;
        this.g = uri;
    }

    public final r10 create(r10 r10Var) {
        return new sr1(this.d, this.e, this.f, this.g, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0084 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:29:0x007d, B:31:0x0084, B:33:0x0088, B:35:0x008c, B:38:0x0092, B:40:0x0096, B:42:0x009a, B:44:0x009e, B:45:0x009f, B:46:0x00a4, B:47:0x00a5, B:48:0x00ac, B:49:0x00ad, B:50:0x00b4, B:51:0x00b5), top: B:94:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b5 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:29:0x007d, B:31:0x0084, B:33:0x0088, B:35:0x008c, B:38:0x0092, B:40:0x0096, B:42:0x009a, B:44:0x009e, B:45:0x009f, B:46:0x00a4, B:47:0x00a5, B:48:0x00ac, B:49:0x00ad, B:50:0x00b4, B:51:0x00b5), top: B:94:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fa A[Catch: all -> 0x0106, TryCatch #1 {all -> 0x0106, blocks: (B:67:0x00f3, B:69:0x00fa, B:71:0x00fe, B:73:0x0102, B:76:0x0108, B:78:0x010c, B:80:0x0110, B:82:0x0114, B:83:0x0115, B:84:0x011a, B:85:0x011b, B:86:0x0122, B:87:0x0123, B:88:0x012a, B:89:0x012b), top: B:95:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012b A[Catch: all -> 0x0106, TRY_LEAVE, TryCatch #1 {all -> 0x0106, blocks: (B:67:0x00f3, B:69:0x00fa, B:71:0x00fe, B:73:0x0102, B:76:0x0108, B:78:0x010c, B:80:0x0110, B:82:0x0114, B:83:0x0115, B:84:0x011a, B:85:0x011b, B:86:0x0122, B:87:0x0123, B:88:0x012a, B:89:0x012b), top: B:95:0x00f3 }] */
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
            yr1 yr1Var = this.d;
            ks3 ks3Var = yr1Var.b;
            o54 o54Var = this.e;
            r31 r31Var = this.f;
            Uri uri = this.g;
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    hs3.a().e().l = o54Var.g();
                    Map mapD = yr1Var.c.d(uri);
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                    this.c = 1;
                    if (o54Var.a(r31Var, mapD, this) != objF) {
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
                    hs3.a().e().l = o54Var.g();
                    Map mapD2 = yr1Var.c.d(uri);
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                    this.c = 2;
                    if (o54Var.a(r31Var, mapD2, this) != objF) {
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
                    }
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
        return j03.a;
    }
}
