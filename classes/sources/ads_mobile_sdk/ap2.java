package ads_mobile_sdk;

import android.net.Uri;
import android.util.Base64;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.d94;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ap2 implements defpackage.em3 {
    public final i2 a;
    public final d94 b;
    public final zy c;
    public final o20 d;
    public final g83 e;
    public final d63 f;
    public final ex0 g;
    public final du1 h;
    public final ec3 i;
    public final Object j;
    public final c5 k;
    public boolean l;
    public boolean m;
    public b21 n;

    public ap2(i2 i2Var, d94 d94Var, zy zyVar, o20 o20Var, g83 g83Var, d63 d63Var, ex0 ex0Var, du1 du1Var, ec3 ec3Var) {
        i2Var.getClass();
        d94Var.getClass();
        zyVar.getClass();
        o20Var.getClass();
        g83Var.getClass();
        d63Var.getClass();
        ex0Var.getClass();
        du1Var.getClass();
        ec3Var.getClass();
        this.a = i2Var;
        this.b = d94Var;
        this.c = zyVar;
        this.d = o20Var;
        this.e = g83Var;
        this.f = d63Var;
        this.g = ex0Var;
        this.h = du1Var;
        this.i = ec3Var;
        this.j = new Object();
        c5 c5VarV = ep2.v();
        c5VarV.getClass();
        this.k = c5VarV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0209 A[Catch: all -> 0x0215, TryCatch #1 {all -> 0x0215, blocks: (B:104:0x0202, B:106:0x0209, B:108:0x020d, B:110:0x0211, B:113:0x0218, B:115:0x021c, B:117:0x0220, B:119:0x0224, B:120:0x0225, B:121:0x022a, B:122:0x022b, B:123:0x0232, B:124:0x0233, B:125:0x023a, B:126:0x023b), top: B:135:0x0202 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023b A[Catch: all -> 0x0215, TRY_LEAVE, TryCatch #1 {all -> 0x0215, blocks: (B:104:0x0202, B:106:0x0209, B:108:0x020d, B:110:0x0211, B:113:0x0218, B:115:0x021c, B:117:0x0220, B:119:0x0224, B:120:0x0225, B:121:0x022a, B:122:0x022b, B:123:0x0232, B:124:0x0233, B:125:0x023a, B:126:0x023b), top: B:135:0x0202 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b A[Catch: all -> 0x0147, TryCatch #2 {all -> 0x0147, blocks: (B:59:0x0134, B:61:0x013b, B:63:0x013f, B:65:0x0143, B:68:0x014a, B:70:0x014e, B:72:0x0152, B:74:0x0156, B:75:0x0157, B:76:0x015c, B:77:0x015d, B:78:0x0164, B:79:0x0165, B:80:0x016c, B:81:0x016d), top: B:136:0x0134 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016d A[Catch: all -> 0x0147, TRY_LEAVE, TryCatch #2 {all -> 0x0147, blocks: (B:59:0x0134, B:61:0x013b, B:63:0x013f, B:65:0x0143, B:68:0x014a, B:70:0x014e, B:72:0x0152, B:74:0x0156, B:75:0x0157, B:76:0x015c, B:77:0x015d, B:78:0x0164, B:79:0x0165, B:80:0x016c, B:81:0x016d), top: B:136:0x0134 }] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v16, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ep2 ep2Var, r10 r10Var) {
        yo2 yo2Var;
        String strC;
        String strD;
        String strB;
        Object obj;
        Throwable th;
        rr3 rr3Var;
        rr3 rr3Var2;
        rr3 rr3Var3;
        Object objA;
        rr3 rr3Var4;
        tu2 tu2Var;
        ?? r3;
        rr3 rr3Var5;
        Throwable th2;
        Object objA2;
        tu2 tu2Var2;
        ap2 ap2Var = this;
        if (r10Var instanceof yo2) {
            yo2Var = (yo2) r10Var;
            int i = yo2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                yo2Var.f = i - Integer.MIN_VALUE;
            } else {
                yo2Var = new yo2(ap2Var, r10Var);
            }
        }
        Object obj2 = yo2Var.d;
        Object objF = xz0.f();
        int i2 = yo2Var.f;
        if (i2 == 0) {
            n32.b(obj2);
            if (!ap2Var.g.L() || (strC = ap2Var.a.c()) == null || strC.length() == 0 || (strD = ap2Var.a.d()) == null || strD.length() == 0 || (strB = ap2Var.a.b()) == null || strB.length() == 0) {
                return j03.a;
            }
            g83 g83Var = ap2Var.e;
            s11 s11Var = s11.CUI_NAME_POST_CLICK_LIFECYCLE_MONITORING_INTERACTION;
            List listL = tv.l();
            ks3 ks3VarA = defpackage.qu3.a();
            if (hs3.c() == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3VarA);
                try {
                    byte[] bArrEncode = Base64.encode(ep2Var.c(), 10);
                    bArrEncode.getClass();
                    String str = new String(bArrEncode, defpackage.zs.b);
                    Uri uri = Uri.parse(ap2Var.a.b() + ap2Var.a.d());
                    du1 du1Var = ap2Var.h;
                    List listE = sv.e(uri);
                    ec3 ec3Var = ap2Var.i;
                    i2 i2Var = ap2Var.a;
                    String strC2 = i2Var.c();
                    yo2Var.a = ap2Var;
                    yo2Var.b = tu2VarA;
                    yo2Var.c = tu2VarA;
                    yo2Var.f = 1;
                    yo2 yo2Var2 = yo2Var;
                    obj = objF;
                    tu2Var = tu2VarA;
                    th2 = null;
                    try {
                        objA2 = du1Var.a(listE, ec3Var, i2Var, (4080 & 8) != 0 ? null : null, (4080 & 16) != 0 ? null : null, (4080 & 32) != 0 ? null : null, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : null, (4080 & 128) != 0 ? null : null, (4080 & 256) != 0 ? null : null, (4080 & 512) != 0 ? null : null, (4080 & 1024) != 0 ? null : str, (4080 & 2048) != 0 ? null : strC2, (r10) yo2Var2);
                        if (objA2 != obj) {
                            tu2Var2 = tu2Var;
                            rr3Var5 = tu2Var2;
                            d63.a(ap2Var.f, (List) objA2);
                            j03 j03Var = j03.a;
                            fu.a(tu2Var2, th2);
                            return j03.a;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r3 = tu2Var;
                        rr3Var5 = r3;
                        rr3Var5.b(th);
                        if (th instanceof la4) {
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    tu2Var = tu2VarA;
                }
            } else {
                yo2 yo2Var3 = yo2Var;
                obj = objF;
                th = null;
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    byte[] bArrEncode2 = Base64.encode(ep2Var.c(), 10);
                    bArrEncode2.getClass();
                    String str2 = new String(bArrEncode2, defpackage.zs.b);
                    Uri uri2 = Uri.parse(ap2Var.a.b() + ap2Var.a.d());
                    du1 du1Var2 = ap2Var.h;
                    List listE2 = sv.e(uri2);
                    ec3 ec3Var2 = ap2Var.i;
                    i2 i2Var2 = ap2Var.a;
                    String strC3 = i2Var2.c();
                    yo2Var3.a = ap2Var;
                    yo2Var3.b = rr3VarA;
                    yo2Var3.c = rr3VarA;
                    yo2Var3.f = 2;
                    rr3Var = rr3VarA;
                    try {
                        objA = du1Var2.a(listE2, ec3Var2, i2Var2, (4080 & 8) != 0 ? null : null, (4080 & 16) != 0 ? null : null, (4080 & 32) != 0 ? null : null, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : null, (4080 & 128) != 0 ? null : null, (4080 & 256) != 0 ? null : null, (4080 & 512) != 0 ? null : null, (4080 & 1024) != 0 ? null : str2, (4080 & 2048) != 0 ? null : strC3, (r10) yo2Var3);
                        if (objA != obj) {
                            rr3Var4 = rr3Var;
                            rr3Var3 = rr3Var4;
                            d63.a(ap2Var.f, (List) objA);
                            j03 j03Var2 = j03.a;
                            fu.a(rr3Var4, th);
                            return j03.a;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        rr3Var2 = rr3Var;
                        rr3Var3 = rr3Var2;
                        rr3Var3.b(th);
                        if (th instanceof la4) {
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    rr3Var = rr3VarA;
                }
            }
            return obj;
        }
        if (i2 == 1) {
            r3 = yo2Var.c;
            rr3Var5 = yo2Var.b;
            ap2Var = yo2Var.a;
            try {
                n32.b(obj2);
                tu2Var2 = r3;
                objA2 = obj2;
                th2 = null;
            } catch (Throwable th7) {
                th = th7;
                try {
                    rr3Var5.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3Var5.a(th);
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
            try {
                d63.a(ap2Var.f, (List) objA2);
                j03 j03Var3 = j03.a;
                fu.a(tu2Var2, th2);
                return j03.a;
            } catch (Throwable th8) {
                th = th8;
                r3 = tu2Var2;
                rr3Var5.b(th);
                if (th instanceof la4) {
                }
            }
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var2 = yo2Var.c;
            rr3Var3 = yo2Var.b;
            ap2Var = yo2Var.a;
            try {
                n32.b(obj2);
                rr3Var4 = rr3Var2;
                objA = obj2;
                th = null;
                try {
                    d63.a(ap2Var.f, (List) objA);
                    j03 j03Var22 = j03.a;
                    fu.a(rr3Var4, th);
                    return j03.a;
                } catch (Throwable th9) {
                    th = th9;
                    rr3Var2 = rr3Var4;
                    try {
                        rr3Var3.b(th);
                        if (th instanceof la4) {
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
            } catch (Throwable th10) {
                th = th10;
                rr3Var3.b(th);
                if (th instanceof la4) {
                }
            }
        }
    }

    @Override // defpackage.em3
    public final void b() {
        a(ki.ON_USER_LEAVE_HINT);
    }

    @Override // defpackage.em3
    public final void c() {
        a(ki.ON_RESTART);
    }

    @Override // defpackage.em3
    public final void d() {
        a(ki.ON_CREATE);
    }

    public final c5 f() {
        c5 c5Var;
        synchronized (this.j) {
            c5Var = this.k;
        }
        return c5Var;
    }

    public final void g() {
        synchronized (this.j) {
            if (s80.o(this.a.C0, s80.b.c()) > 0 && !this.l && !this.m) {
                c5 c5Var = this.k;
                this.b.getClass();
                c5Var.h(System.currentTimeMillis());
                this.l = true;
                o20 o20Var = this.d;
                zo2 zo2Var = new zo2(this, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                this.n = zn.d(o20Var, sb0Var, (s20) null, new ws3(zo2Var, null), 2, (Object) null);
                j03 j03Var = j03.a;
            }
        }
    }

    @Override // defpackage.em3
    public final void onDestroy() {
        a(ki.ON_DESTROY);
    }

    @Override // defpackage.em3
    public final void onPause() {
        a(ki.ON_PAUSE);
    }

    @Override // defpackage.em3
    public final void onResume() {
        a(ki.ON_RESUME);
    }

    @Override // defpackage.em3
    public final void onStop() {
        a(ki.ON_STOP);
    }

    public final void a(ki kiVar) {
        synchronized (this.j) {
            try {
                if (!this.m && this.l) {
                    c5 c5Var = this.k;
                    bb bbVarV = li.v();
                    bbVarV.getClass();
                    bbVarV.getClass();
                    kiVar.getClass();
                    bbVarV.i(kiVar);
                    this.b.getClass();
                    bbVarV.h(System.currentTimeMillis());
                    vz0 vz0VarB = bbVarV.b();
                    vz0VarB.getClass();
                    c5Var.i((li) vz0VarB);
                    if (kiVar == ki.ON_DESTROY) {
                        b21 b21Var = this.n;
                        if (b21Var != null) {
                            a.a(b21Var, (CancellationException) null, 1, (Object) null);
                        }
                        o20 o20Var = this.d;
                        xo2 xo2Var = new xo2(this, null);
                        sb0 sb0Var = sb0.a;
                        o20Var.getClass();
                        sb0Var.getClass();
                        zn.d(o20Var, sb0Var, (s20) null, new ws3(xo2Var, null), 2, (Object) null);
                    }
                    j03 j03Var = j03.a;
                }
            } finally {
            }
        }
    }

    @Override // defpackage.em3
    public final void a() {
        a(ki.ON_START);
    }

    public static final Object a(ap2 ap2Var, r10 r10Var) {
        synchronized (ap2Var.j) {
            if (ap2Var.m) {
                return j03.a;
            }
            ap2Var.m = true;
            j03 j03Var = j03.a;
            ep2 ep2Var = (ep2) ap2Var.f().b();
            ep2Var.getClass();
            ex0 ex0Var = ap2Var.g;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:enable_pclm_rcs_logger:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                g83 g83Var = ap2Var.e;
                s11 s11Var = s11.CUI_NAME_POST_CLICK_LIFECYCLE_MONITORING;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        hs3.a().e().H = ep2Var;
                        hs3.a().a.b.b = ap2Var.c.h;
                        fu.a(tu2VarA, (Throwable) null);
                    } catch (Throwable th) {
                        try {
                            tu2VarA.b(th);
                            if (!(th instanceof la4)) {
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    tu2VarA.a(th);
                                }
                                if (!(th instanceof dw2)) {
                                    if (!(th instanceof CancellationException)) {
                                        if (th instanceof w01) {
                                            throw th;
                                        }
                                        throw new b01(th);
                                    }
                                    throw new wz0(th);
                                }
                                throw new i21((dw2) th);
                            }
                            throw th;
                        } finally {
                        }
                    }
                } else {
                    rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        hs3.a().e().H = ep2Var;
                        hs3.a().a.b.b = ap2Var.c.h;
                        fu.a(rr3VarA, (Throwable) null);
                    } catch (Throwable th2) {
                        try {
                            rr3VarA.b(th2);
                            if (!(th2 instanceof la4)) {
                                if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                                    rr3VarA.a(th2);
                                }
                                if (!(th2 instanceof dw2)) {
                                    if (!(th2 instanceof CancellationException)) {
                                        if (th2 instanceof w01) {
                                            throw th2;
                                        }
                                        throw new b01(th2);
                                    }
                                    throw new wz0(th2);
                                }
                                throw new i21((dw2) th2);
                            }
                            throw th2;
                        } finally {
                        }
                    }
                }
            }
            Object objA = ap2Var.a(ep2Var, r10Var);
            return objA == xz0.f() ? objA : j03Var;
        }
    }
}
