package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g20 extends lt2 implements nm0 {
    public Object a;
    public Object b;
    public g30 c;
    public int d;
    public final /* synthetic */ g30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g20(g30 g30Var, r10 r10Var) {
        super(1, r10Var);
        this.e = g30Var;
    }

    public final r10 create(r10 r10Var) {
        return new g20(this.e, r10Var);
    }

    public final Object invoke(Object obj) {
        return new g20(this.e, (r10) obj).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0194 A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #7 {all -> 0x016f, blocks: (B:88:0x015c, B:90:0x0163, B:92:0x0167, B:94:0x016b, B:97:0x0171, B:99:0x0175, B:101:0x0179, B:103:0x017d, B:104:0x017e, B:105:0x0183, B:106:0x0184, B:107:0x018b, B:108:0x018c, B:109:0x0193, B:110:0x0194), top: B:128:0x015c }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0044, blocks: (B:16:0x0040, B:27:0x008f, B:29:0x0095), top: B:117:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae A[Catch: all -> 0x00ba, TryCatch #6 {all -> 0x00ba, blocks: (B:35:0x00a7, B:37:0x00ae, B:39:0x00b2, B:41:0x00b6, B:44:0x00bc, B:46:0x00c0, B:48:0x00c4, B:50:0x00c8, B:51:0x00c9, B:52:0x00ce, B:53:0x00cf, B:54:0x00d6, B:55:0x00d7, B:56:0x00de, B:57:0x00df), top: B:127:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df A[Catch: all -> 0x00ba, TRY_LEAVE, TryCatch #6 {all -> 0x00ba, blocks: (B:35:0x00a7, B:37:0x00ae, B:39:0x00b2, B:41:0x00b6, B:44:0x00bc, B:46:0x00c0, B:48:0x00c4, B:50:0x00c8, B:51:0x00c9, B:52:0x00ce, B:53:0x00cf, B:54:0x00d6, B:55:0x00d7, B:56:0x00de, B:57:0x00df), top: B:127:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010a A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #3 {all -> 0x0035, blocks: (B:11:0x0030, B:67:0x0104, B:69:0x010a), top: B:121:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0163 A[Catch: all -> 0x016f, TryCatch #7 {all -> 0x016f, blocks: (B:88:0x015c, B:90:0x0163, B:92:0x0167, B:94:0x016b, B:97:0x0171, B:99:0x0175, B:101:0x0179, B:103:0x017d, B:104:0x017e, B:105:0x0183, B:106:0x0184, B:107:0x018b, B:108:0x018c, B:109:0x0193, B:110:0x0194), top: B:128:0x015c }] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3Var;
        rr3 rr3Var2;
        tu2 tu2Var;
        ?? r4;
        tu2 tu2Var2;
        ?? r1;
        ja4 ja4Var;
        rr3 rr3Var3;
        ?? r12;
        ja4 ja4Var2;
        g30 g30Var;
        ng1 ng1Var;
        Object objF = xz0.f();
        int i = this.d;
        if (i == 0) {
            n32.b(obj);
            g30 g30Var2 = this.e;
            g83 g83Var = g30Var2.o;
            s11 s11Var = s11.CUI_NAME_GET_TRUSTLESS_TOKEN;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    wt3 wt3Var = (wt3) g30Var2.q.get();
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                    this.d = 1;
                    obj = wt3Var.a((r10) this);
                    if (obj != objF) {
                        r4 = tu2VarA;
                        r1 = tu2VarA;
                        ja4Var = (ja4) obj;
                        if (ja4Var instanceof i01) {
                        }
                        fu.a((Closeable) r1, (Throwable) null);
                    }
                } catch (Throwable th) {
                    th = th;
                    tu2Var = tu2VarA;
                    tu2Var2 = tu2VarA;
                    tu2Var2.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else {
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    wt3 wt3Var2 = (wt3) g30Var2.q.get();
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                    this.d = 2;
                    obj = wt3Var2.a((r10) this);
                    if (obj != objF) {
                        rr3Var2 = rr3VarA;
                        r12 = rr3VarA;
                        ja4Var = (ja4) obj;
                        if (ja4Var instanceof i01) {
                        }
                        fu.a((Closeable) r12, (Throwable) null);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    rr3Var = rr3VarA;
                    rr3Var3 = rr3VarA;
                    rr3Var3.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            }
            return objF;
        }
        if (i == 1) {
            r1 = (Closeable) this.b;
            r4 = (rr3) this.a;
            try {
                n32.b(obj);
                r1 = r1;
                ja4Var = (ja4) obj;
                if (ja4Var instanceof i01) {
                    xs3.a((i01) ja4Var, false);
                }
                fu.a((Closeable) r1, (Throwable) null);
            } catch (Throwable th3) {
                th = th3;
                tu2Var = r1;
                tu2Var2 = r4;
                try {
                    tu2Var2.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        tu2Var2.a(th);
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
            if (i != 2) {
                if (i != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                g30Var = this.c;
                ng1Var = (ng1) this.b;
                ja4Var2 = (ja4) this.a;
                n32.b(obj);
                try {
                    g30Var.N = (String) ((q01) ja4Var2).b;
                    a aVar = s80.b;
                    g30Var.n.getClass();
                    g30Var.P = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                    j03 j03Var = j03.a;
                    return ja4Var2;
                } finally {
                    ng1Var.b(null);
                }
            }
            r12 = (Closeable) this.b;
            rr3Var2 = (rr3) this.a;
            try {
                n32.b(obj);
                r12 = r12;
                ja4Var = (ja4) obj;
                if (ja4Var instanceof i01) {
                    xs3.a((i01) ja4Var, false);
                }
                fu.a((Closeable) r12, (Throwable) null);
            } catch (Throwable th4) {
                th = th4;
                rr3Var = r12;
                rr3Var3 = rr3Var2;
                try {
                    rr3Var3.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3Var3.a(th);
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
        if (!(ja4Var instanceof q01)) {
            return ja4Var;
        }
        g30 g30Var3 = this.e;
        ng1 ng1Var2 = g30Var3.M;
        this.a = ja4Var;
        this.b = ng1Var2;
        this.c = g30Var3;
        this.d = 3;
        if (ng1Var2.c(null, this) != objF) {
            ja4Var2 = ja4Var;
            g30Var = g30Var3;
            ng1Var = ng1Var2;
            g30Var.N = (String) ((q01) ja4Var2).b;
            a aVar2 = s80.b;
            g30Var.n.getClass();
            g30Var.P = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
            j03 j03Var2 = j03.a;
            return ja4Var2;
        }
        return objF;
    }
}
