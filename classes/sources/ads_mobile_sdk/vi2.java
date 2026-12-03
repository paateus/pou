package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.bg4;
import defpackage.d94;
import defpackage.dq3;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vi2 {
    public final o20 a;
    public final a20 b;
    public final u43 c;
    public final d94 d;
    public final v33 e;
    public final defpackage.kv3 f;
    public List g;
    public ec3 h;
    public final ng1 i;
    public q01 j;
    public int k;
    public boolean l;
    public final HashSet m;
    public final ArrayList n;
    public defpackage.dx o;
    public List p;

    public vi2(o20 o20Var, a20 a20Var, u43 u43Var, d94 d94Var, v33 v33Var, defpackage.kv3 kv3Var) {
        o20Var.getClass();
        a20Var.getClass();
        u43Var.getClass();
        d94Var.getClass();
        v33Var.getClass();
        kv3Var.getClass();
        this.a = o20Var;
        this.b = a20Var;
        this.c = u43Var;
        this.d = d94Var;
        this.e = v33Var;
        this.f = kv3Var;
        this.i = tg1.b(false, 1, (Object) null);
        this.k = Integer.MAX_VALUE;
        this.m = new HashSet();
        this.n = new ArrayList();
        defpackage.dx dxVarB = j21.b((b21) null, 1, (Object) null);
        dxVarB.a();
        this.o = dxVarB;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:8))(0)|7|9|(1:(3:(1:(1:(2:16|17)(2:18|19))(4:20|71|21|22))(9:24|79|25|26|53|54|73|55|(1:67)(1:58))|65|(0)(1:68))(4:28|75|29|30))(6:33|(1:35)|36|81|37|(2:38|(3:40|(3:86|45|(1:48))|87)(3:83|61|(0)(1:64))))|77|49|(6:52|53|54|73|55|(0))|67) */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0129 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(i2 i2Var, r10 r10Var) {
        ni2 ni2Var;
        String str;
        vi2 vi2Var;
        defpackage.vt3 vt3Var;
        d94 d94Var;
        long jElapsedRealtime;
        i2 i2Var2;
        ja4 ja4Var;
        long jW;
        v33 v33Var;
        rk1 rk1Var;
        oi2 oi2Var;
        if (r10Var instanceof ni2) {
            ni2Var = (ni2) r10Var;
            int i = ni2Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                ni2Var.h = i - Integer.MIN_VALUE;
            } else {
                ni2Var = new ni2(this, r10Var);
            }
        }
        ni2 ni2Var2 = ni2Var;
        Object objA = ni2Var2.f;
        Object objF = xz0.f();
        int i2 = ni2Var2.h;
        if (i2 == 0) {
            n32.b(objA);
            defpackage.kv3 kv3Var = this.f;
            ec3 ec3Var = this.h;
            if (ec3Var == null) {
                vz0.l("serverTransaction");
                ec3Var = null;
            }
            dq3 dq3VarA = kv3Var.a(ec3Var, i2Var);
            try {
                Iterator it = i2Var.b0.iterator();
                while (true) {
                    if (it.hasNext()) {
                        str = (String) it.next();
                        defpackage.vt3 vt3VarA = dq3VarA.a(str);
                        if (vt3VarA != null && vt3VarA.b()) {
                            v33 v33Var2 = this.e;
                            ni2Var2.a = this;
                            ni2Var2.b = i2Var;
                            ni2Var2.c = str;
                            ni2Var2.d = vt3VarA;
                            ni2Var2.h = 1;
                            if (v33Var2.a(i2Var, (r10) ni2Var2) != objF) {
                                vi2Var = this;
                                vt3Var = vt3VarA;
                            }
                        }
                    } else {
                        n01 n01Var = new n01(b(), 2);
                        v33 v33Var3 = this.e;
                        long jC = s80.b.c();
                        ni2Var2.a = n01Var;
                        ni2Var2.h = 5;
                        if (v33Var3.a(n01Var, i2Var, jC, ni2Var2) != objF) {
                            return n01Var;
                        }
                    }
                }
            } catch (CancellationException unused) {
                i2Var2 = i2Var;
                i2Var = i2Var2;
                n01 n01Var2 = new n01(this.b(), 2);
                rk1Var = rk1.b;
                oi2Var = new oi2(this, n01Var2, i2Var, null);
                ni2Var2.a = n01Var2;
                ni2Var2.b = null;
                ni2Var2.c = null;
                ni2Var2.d = null;
                ni2Var2.h = 4;
                if (zn.g(rk1Var, oi2Var, ni2Var2) != objF) {
                }
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                long j = ni2Var2.e;
                d94Var = (d94) ni2Var2.c;
                i2 i2Var3 = ni2Var2.b;
                vi2 vi2Var2 = (vi2) ni2Var2.a;
                try {
                    n32.b(objA);
                    jElapsedRealtime = j;
                    i2Var = i2Var3;
                    this = vi2Var2;
                    a aVar = s80.b;
                    d94Var.getClass();
                    defpackage.lo1 lo1Var = new defpackage.lo1((ja4) objA, s80.k(u80.t(SystemClock.elapsedRealtime() - jElapsedRealtime, defpackage.w80.d)));
                    ja4Var = (ja4) lo1Var.a();
                    jW = ((s80) lo1Var.b()).W();
                    v33Var = this.e;
                    ni2Var2.a = this;
                    ni2Var2.b = i2Var;
                    ni2Var2.c = ja4Var;
                    ni2Var2.h = 3;
                    i2Var2 = i2Var;
                    try {
                    } catch (CancellationException unused2) {
                        i2Var = i2Var2;
                        n01 n01Var22 = new n01(this.b(), 2);
                        rk1Var = rk1.b;
                        oi2Var = new oi2(this, n01Var22, i2Var, null);
                        ni2Var2.a = n01Var22;
                        ni2Var2.b = null;
                        ni2Var2.c = null;
                        ni2Var2.d = null;
                        ni2Var2.h = 4;
                        if (zn.g(rk1Var, oi2Var, ni2Var2) != objF) {
                        }
                    }
                } catch (CancellationException unused3) {
                    i2Var = i2Var3;
                    this = vi2Var2;
                }
                return v33Var.a(ja4Var, i2Var2, jW, ni2Var2) != objF ? objF : ja4Var;
            }
            if (i2 != 3) {
                if (i2 != 4 && i2 != 5) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n01 n01Var3 = (n01) ni2Var2.a;
                n32.b(objA);
                return n01Var3;
            }
            ja4 ja4Var2 = (ja4) ni2Var2.c;
            i2Var = ni2Var2.b;
            vi2 vi2Var3 = (vi2) ni2Var2.a;
            try {
                n32.b(objA);
                return ja4Var2;
            } catch (CancellationException unused4) {
                this = vi2Var3;
            }
            n01 n01Var222 = new n01(this.b(), 2);
            rk1Var = rk1.b;
            oi2Var = new oi2(this, n01Var222, i2Var, null);
            ni2Var2.a = n01Var222;
            ni2Var2.b = null;
            ni2Var2.c = null;
            ni2Var2.d = null;
            ni2Var2.h = 4;
            if (zn.g(rk1Var, oi2Var, ni2Var2) != objF) {
                return n01Var222;
            }
        } else {
            vt3Var = ni2Var2.d;
            String str2 = (String) ni2Var2.c;
            i2 i2Var4 = ni2Var2.b;
            vi2Var = (vi2) ni2Var2.a;
            try {
                n32.b(objA);
                str = str2;
                i2Var = i2Var4;
            } catch (CancellationException unused5) {
                i2Var = i2Var4;
                this = vi2Var;
                n01 n01Var2222 = new n01(this.b(), 2);
                rk1Var = rk1.b;
                oi2Var = new oi2(this, n01Var2222, i2Var, null);
                ni2Var2.a = n01Var2222;
                ni2Var2.b = null;
                ni2Var2.c = null;
                ni2Var2.d = null;
                ni2Var2.h = 4;
                if (zn.g(rk1Var, oi2Var, ni2Var2) != objF) {
                }
            }
        }
        defpackage.wx3 wx3Var = o21.f;
        d94Var = vi2Var.d;
        d94Var.getClass();
        jElapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = i2Var.w;
        ni2Var2.a = vi2Var;
        ni2Var2.b = i2Var;
        ni2Var2.c = d94Var;
        ni2Var2.d = null;
        ni2Var2.e = jElapsedRealtime;
        ni2Var2.h = 2;
        objA = vt3Var.a(str, i3, ni2Var2);
        if (objA != objF) {
            this = vi2Var;
            a aVar2 = s80.b;
            d94Var.getClass();
            defpackage.lo1 lo1Var2 = new defpackage.lo1((ja4) objA, s80.k(u80.t(SystemClock.elapsedRealtime() - jElapsedRealtime, defpackage.w80.d)));
            ja4Var = (ja4) lo1Var2.a();
            jW = ((s80) lo1Var2.b()).W();
            v33Var = this.e;
            ni2Var2.a = this;
            ni2Var2.b = i2Var;
            ni2Var2.c = ja4Var;
            ni2Var2.h = 3;
            i2Var2 = i2Var;
            if (v33Var.a(ja4Var, i2Var2, jW, ni2Var2) != objF) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055 A[PHI: r7
      0x0055: PHI (r7v5 'this' ads_mobile_sdk.vi2) = (r7v3 'this' ads_mobile_sdk.vi2), (r7v7 'this' ads_mobile_sdk.vi2) binds: [B:29:0x00a1, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096 A[PHI: r7
      0x0096: PHI (r7v3 'this' ads_mobile_sdk.vi2) = (r7v1 'this' ads_mobile_sdk.vi2), (r7v4 'this' ads_mobile_sdk.vi2) binds: [B:26:0x0093, B:17:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb A[EXC_TOP_SPLITTER, PHI: r2 r7 r8
      0x00cb: PHI (r2v6 ads_mobile_sdk.vi2) = (r2v4 ads_mobile_sdk.vi2), (r2v9 ads_mobile_sdk.vi2) binds: [B:36:0x00c8, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r7v12 ng1) = (r7v9 ng1), (r7v18 ng1) binds: [B:36:0x00c8, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r8v18 ads_mobile_sdk.q01) = (r8v17 ads_mobile_sdk.q01), (r8v22 ads_mobile_sdk.q01) binds: [B:36:0x00c8, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00b4 A[EXC_TOP_SPLITTER, PHI: r2 r7
      0x00b4: PHI (r2v4 ads_mobile_sdk.vi2) = (r2v3 ads_mobile_sdk.vi2), (r2v5 ads_mobile_sdk.vi2) binds: [B:32:0x00b1, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r7v8 ng1) = (r7v6 ng1), (r7v11 ng1) binds: [B:32:0x00b1, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        pi2 pi2Var;
        ec3 ec3Var;
        ri2 ri2Var;
        v33 v33Var;
        vi2 vi2Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        q01 q01Var;
        q01 q01Var2;
        ja4 ja4Var;
        mh0 mh0Var;
        vi2 vi2Var2;
        q01 q01Var3;
        bg4 bg4Var;
        ks3 ks3VarA;
        if (r10Var instanceof pi2) {
            pi2Var = (pi2) r10Var;
            int i = pi2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                pi2Var.f = i - Integer.MIN_VALUE;
            } else {
                pi2Var = new pi2(this, r10Var);
            }
        }
        Object obj = pi2Var.d;
        Object objF = xz0.f();
        m33 m33Var = null;
        switch (pi2Var.f) {
            case 0:
                n32.b(obj);
                pi2Var.a = this;
                pi2Var.f = 1;
                if (c(pi2Var) != objF) {
                    ec3Var = this.h;
                    if (ec3Var == null) {
                        vz0.l("serverTransaction");
                        ec3Var = null;
                    }
                    ri2Var = new ri2(this, Integer.max(1, ec3Var.b.b.l), null);
                    pi2Var.a = this;
                    pi2Var.f = 2;
                    if (at2.c(ri2Var, pi2Var) != objF) {
                        v33Var = this.e;
                        pi2Var.a = this;
                        pi2Var.f = 3;
                        if (v33Var.a(pi2Var) != objF) {
                            vi2Var = this;
                            ng1Var = vi2Var.i;
                            pi2Var.a = vi2Var;
                            pi2Var.b = ng1Var;
                            pi2Var.f = 4;
                            if (ng1Var.c(null, pi2Var) != objF) {
                                try {
                                    q01Var = vi2Var.j;
                                    ng1Var2.b(null);
                                    ng1Var2 = vi2Var.i;
                                    pi2Var.a = vi2Var;
                                    pi2Var.b = q01Var;
                                    pi2Var.c = ng1Var2;
                                    pi2Var.f = 5;
                                    if (ng1Var2.c(null, pi2Var) != objF) {
                                        try {
                                            if (!vi2Var.l) {
                                                if (q01Var == null || (mh0Var = (mh0) q01Var.b) == null) {
                                                    q01Var2 = q01Var;
                                                    ja4Var = null;
                                                    q01Var3 = ja4Var instanceof q01 ? (q01) ja4Var : null;
                                                    if (q01Var3 != null && (bg4Var = (bg4) q01Var3.b) != null && (ks3VarA = bg4Var.a()) != null) {
                                                        m33Var = ks3VarA.c;
                                                    }
                                                    if (m33Var != null) {
                                                        m33Var.f = fn.a(true);
                                                    }
                                                    q01Var = q01Var2;
                                                } else {
                                                    pi2Var.a = vi2Var;
                                                    pi2Var.b = q01Var;
                                                    pi2Var.c = null;
                                                    pi2Var.f = 6;
                                                    Object objR = rh0.r(mh0Var, pi2Var);
                                                    if (objR != objF) {
                                                        q01 q01Var4 = q01Var;
                                                        obj = objR;
                                                        q01Var2 = q01Var4;
                                                        vi2Var2 = vi2Var;
                                                        ja4Var = (ja4) obj;
                                                        vi2Var = vi2Var2;
                                                        if (ja4Var instanceof q01) {
                                                        }
                                                        if (q01Var3 != null) {
                                                            m33Var = ks3VarA.c;
                                                        }
                                                        if (m33Var != null) {
                                                        }
                                                        q01Var = q01Var2;
                                                    }
                                                }
                                            }
                                            return q01Var != null ? q01Var : new n01(vi2Var.b(), 2);
                                        } finally {
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                }
                return objF;
            case 1:
                this = pi2Var.a;
                n32.b(obj);
                ec3Var = this.h;
                if (ec3Var == null) {
                }
                ri2Var = new ri2(this, Integer.max(1, ec3Var.b.b.l), null);
                pi2Var.a = this;
                pi2Var.f = 2;
                if (at2.c(ri2Var, pi2Var) != objF) {
                }
                return objF;
            case 2:
                this = pi2Var.a;
                n32.b(obj);
                v33Var = this.e;
                pi2Var.a = this;
                pi2Var.f = 3;
                if (v33Var.a(pi2Var) != objF) {
                }
                return objF;
            case 3:
                this = pi2Var.a;
                n32.b(obj);
                vi2Var = this;
                ng1Var = vi2Var.i;
                pi2Var.a = vi2Var;
                pi2Var.b = ng1Var;
                pi2Var.f = 4;
                if (ng1Var.c(null, pi2Var) != objF) {
                }
                return objF;
            case 4:
                ng1Var = (ng1) pi2Var.b;
                vi2Var = pi2Var.a;
                n32.b(obj);
                q01Var = vi2Var.j;
                ng1Var2.b(null);
                ng1Var2 = vi2Var.i;
                pi2Var.a = vi2Var;
                pi2Var.b = q01Var;
                pi2Var.c = ng1Var2;
                pi2Var.f = 5;
                if (ng1Var2.c(null, pi2Var) != objF) {
                }
                return objF;
            case 5:
                ng1Var2 = pi2Var.c;
                q01 q01Var5 = (q01) pi2Var.b;
                vi2 vi2Var3 = pi2Var.a;
                n32.b(obj);
                q01Var = q01Var5;
                vi2Var = vi2Var3;
                if (!vi2Var.l) {
                }
                if (q01Var != null) {
                }
                break;
            case 6:
                q01Var2 = (q01) pi2Var.b;
                vi2Var2 = pi2Var.a;
                n32.b(obj);
                ja4Var = (ja4) obj;
                vi2Var = vi2Var2;
                if (ja4Var instanceof q01) {
                }
                if (q01Var3 != null) {
                }
                if (m33Var != null) {
                }
                q01Var = q01Var2;
                if (q01Var != null) {
                }
                break;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (r7.a(r6, (r10) r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(r10 r10Var) {
        ui2 ui2Var;
        ng1 ng1Var;
        if (r10Var instanceof ui2) {
            ui2Var = (ui2) r10Var;
            int i = ui2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ui2Var.e = i - Integer.MIN_VALUE;
            } else {
                ui2Var = new ui2(this, r10Var);
            }
        }
        Object obj = ui2Var.c;
        Object objF = xz0.f();
        int i2 = ui2Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.i;
                ui2Var.a = this;
                ui2Var.b = ng1Var;
                ui2Var.e = 1;
                if (ng1Var.c(null, ui2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = ui2Var.b;
            vi2 vi2Var = ui2Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = vi2Var;
            ec3 ec3Var = this.h;
            if (ec3Var == null) {
                vz0.l("serverTransaction");
                ec3Var = null;
            }
            this.p = bw.x0(ec3Var.b.a);
            j03 j03Var = j03.a;
            ng1Var.b(null);
            v33 v33Var = this.e;
            ec3 ec3Var2 = this.h;
            if (ec3Var2 == null) {
                vz0.l("serverTransaction");
                ec3Var2 = null;
            }
            ui2Var.a = null;
            ui2Var.b = null;
            ui2Var.e = 2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    public final i2 c() {
        Object next;
        List list = this.p;
        if (list == null) {
            vz0.l("remainingAdConfigs");
            list = null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!bw.P(this.m, ((i2) next).U)) {
                break;
            }
        }
        i2 i2Var = (i2) next;
        if (i2Var == null || i2Var.w > this.k) {
            return null;
        }
        this.n.add(i2Var);
        List list2 = this.p;
        if (list2 == null) {
            vz0.l("remainingAdConfigs");
            list2 = null;
        }
        list2.remove(i2Var);
        String str = i2Var.U;
        if (str != null && str.length() != 0) {
            this.m.add(str);
        }
        if (i2Var.c0) {
            this.o = j21.b((b21) null, 1, (Object) null);
        }
        return i2Var;
    }

    public final String b() {
        ec3 ec3Var = this.h;
        if (ec3Var == null) {
            vz0.l("serverTransaction");
            ec3Var = null;
        }
        et etVar = ec3Var.b.b.g;
        if (etVar != null) {
            return String.valueOf(etVar);
        }
        ir0 ir0Var = ir0.b;
        return "No fill.";
    }

    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((i2) obj).w < this.k) {
                    return true;
                }
            }
        }
        List list = this.p;
        if (list == null) {
            vz0.l("remainingAdConfigs");
            list = null;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((i2) it.next()).w < this.k) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
    
        if (r9 == r1) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:30:0x0071, B:32:0x0079, B:37:0x008a, B:20:0x004d), top: B:52:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a A[Catch: all -> 0x0051, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:30:0x0071, B:32:0x0079, B:37:0x008a, B:20:0x004d), top: B:52:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00ad -> B:26:0x0060). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        li2 li2Var;
        ng1 ng1Var;
        vi2 vi2Var;
        ng1 ng1Var2;
        defpackage.dx dxVar;
        ng1 ng1Var3;
        ?? r8;
        if (r10Var instanceof li2) {
            li2Var = (li2) r10Var;
            int i = li2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                li2Var.e = i - Integer.MIN_VALUE;
            } else {
                li2Var = new li2(this, r10Var);
            }
        }
        Object objC = li2Var.c;
        Object objF = xz0.f();
        int i2 = li2Var.e;
        try {
            if (i2 == 0) {
                n32.b(objC);
                this = this;
            } else {
                if (i2 == 1) {
                    ng1Var3 = li2Var.b;
                    vi2Var = (vi2) li2Var.a;
                    n32.b(objC);
                    if (!vi2Var.o.b()) {
                        li2Var.a = ng1Var3;
                        li2Var.b = null;
                        li2Var.e = 2;
                        objC = vi2Var.c();
                    } else {
                        j03 j03Var = j03.a;
                        ng1Var3.b(null);
                        ng1Var = vi2Var.i;
                        li2Var.a = vi2Var;
                        li2Var.b = ng1Var;
                        li2Var.e = 3;
                        if (ng1Var.c(null, li2Var) != objF) {
                            ng1Var2 = ng1Var;
                            vi2 vi2Var2 = vi2Var;
                            dxVar = vi2Var2.o;
                            ng1Var2.b(null);
                            li2Var.a = vi2Var2;
                            li2Var.b = null;
                            li2Var.e = 4;
                            r8 = vi2Var2;
                            if (dxVar.h0(li2Var) != objF) {
                            }
                        }
                    }
                    return objF;
                }
                if (i2 == 2) {
                    ng1Var3 = (ng1) li2Var.a;
                    n32.b(objC);
                    ng1Var3.b(null);
                    return objC;
                }
                if (i2 == 3) {
                    ng1Var = li2Var.b;
                    vi2Var = (vi2) li2Var.a;
                    n32.b(objC);
                    ng1Var2 = ng1Var;
                    vi2 vi2Var22 = vi2Var;
                    try {
                        dxVar = vi2Var22.o;
                        ng1Var2.b(null);
                        li2Var.a = vi2Var22;
                        li2Var.b = null;
                        li2Var.e = 4;
                        r8 = vi2Var22;
                        if (dxVar.h0(li2Var) != objF) {
                        }
                        return objF;
                    } catch (Throwable th) {
                        ng1Var2.b(null);
                        throw th;
                    }
                }
                if (i2 != 4) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                vi2 vi2Var3 = (vi2) li2Var.a;
                n32.b(objC);
                r8 = vi2Var3;
            }
            ng1 ng1Var4 = r8.i;
            li2Var.a = r8;
            li2Var.b = ng1Var4;
            li2Var.e = 1;
            if (ng1Var4.c(null, li2Var) != objF) {
                vi2Var = r8;
                ng1Var3 = ng1Var4;
                if (!vi2Var.o.b()) {
                }
            }
            return objF;
        } catch (Throwable th2) {
            b((Object) null);
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cc, code lost:
    
        if (ads_mobile_sdk.u43.a(r7, r2, r0) == r1) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:14:0x0034, B:43:0x00e7, B:45:0x00ed, B:21:0x004e, B:24:0x0064), top: B:83:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0109 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:52:0x0102, B:54:0x0109, B:56:0x010d, B:58:0x0111, B:61:0x0117, B:63:0x011b, B:65:0x011f, B:67:0x0123, B:68:0x0124, B:69:0x0129, B:70:0x012a, B:71:0x0131, B:72:0x0132, B:73:0x0139, B:74:0x013a), top: B:82:0x0102 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013a A[Catch: all -> 0x0115, TRY_LEAVE, TryCatch #1 {all -> 0x0115, blocks: (B:52:0x0102, B:54:0x0109, B:56:0x010d, B:58:0x0111, B:61:0x0117, B:63:0x011b, B:65:0x011f, B:67:0x0123, B:68:0x0124, B:69:0x0129, B:70:0x012a, B:71:0x0131, B:72:0x0132, B:73:0x0139, B:74:0x013a), top: B:82:0x0102 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v21, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ads_mobile_sdk.vi2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v5, types: [ads_mobile_sdk.vi2] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ec3 ec3Var, r10 r10Var) {
        mi2 mi2Var;
        ?? r2;
        rr3 rr3Var;
        rr3 rr3VarA;
        ec3 ec3Var2;
        ?? r9;
        ja4 ja4Var;
        rr3 rr3Var2;
        rr3 rr3Var3;
        ec3 ec3Var3;
        vi2 vi2Var;
        if (r10Var instanceof mi2) {
            mi2Var = (mi2) r10Var;
            int i = mi2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                mi2Var.g = i - Integer.MIN_VALUE;
            } else {
                mi2Var = new mi2(this, r10Var);
            }
        }
        Object obj = mi2Var.e;
        Object objF = xz0.f();
        int i2 = mi2Var.g;
        try {
        } catch (Throwable th) {
            th = th;
            r2 = ec3Var;
            rr3Var = this;
        }
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    rr3Var2 = mi2Var.d;
                    rr3Var3 = mi2Var.c;
                    ec3Var3 = (ec3) mi2Var.b;
                    vi2Var = (vi2) mi2Var.a;
                    n32.b(obj);
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Closeable closeable = (Closeable) mi2Var.b;
                        ?? r10 = (rr3) mi2Var.a;
                        n32.b(obj);
                        this = closeable;
                        ec3Var = r10;
                        ja4Var = (ja4) obj;
                        if (ja4Var instanceof i01) {
                            xs3.a((i01) ja4Var, false);
                        }
                        fu.a((Closeable) this, (Throwable) null);
                        return ja4Var;
                    }
                    rr3Var2 = mi2Var.d;
                    rr3Var3 = mi2Var.c;
                    ec3Var3 = (ec3) mi2Var.b;
                    vi2Var = (vi2) mi2Var.a;
                    n32.b(obj);
                }
                ec3 ec3Var4 = ec3Var3;
                r2 = rr3Var3;
                ec3Var2 = ec3Var4;
                rr3VarA = rr3Var2;
                r9 = vi2Var;
            } else {
                n32.b(obj);
                rr3VarA = hs3.a(s11.CUI_NAME_ADREQUEST_MEDIATION, sv.e("Mediation"), true);
                try {
                    hs3.a().a.b.e = ec3Var.b.a.size();
                    boolean zIsEmpty = ec3Var.b.a.isEmpty();
                    u43 u43Var = this.c;
                    if (!zIsEmpty) {
                        String strS = ec3Var.a.a.s();
                        mi2Var.a = this;
                        mi2Var.b = ec3Var;
                        mi2Var.c = rr3VarA;
                        mi2Var.d = rr3VarA;
                        mi2Var.g = 1;
                        u43Var.getClass();
                        if (u43.b(u43Var, strS, mi2Var) == objF) {
                            return objF;
                        }
                        r2 = rr3VarA;
                        this = this;
                        ec3Var2 = ec3Var;
                    } else {
                        String strS2 = ec3Var.a.a.s();
                        mi2Var.a = this;
                        mi2Var.b = ec3Var;
                        mi2Var.c = rr3VarA;
                        mi2Var.d = rr3VarA;
                        mi2Var.g = 2;
                        u43Var.getClass();
                    }
                } catch (Throwable th2) {
                    r2 = rr3VarA;
                    th = th2;
                    rr3Var = r2;
                    try {
                        r2.b(th);
                        if (th instanceof la4) {
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                r2.a(th);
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
            }
            r9.h = ec3Var2;
            mi2Var.a = r2;
            mi2Var.b = rr3VarA;
            mi2Var.c = null;
            mi2Var.d = null;
            mi2Var.g = 3;
            Object objB = r9.b(mi2Var);
            if (objB != objF) {
                rr3 rr3Var4 = rr3VarA;
                obj = objB;
                this = rr3Var4;
                ec3Var = r2;
                ja4Var = (ja4) obj;
                if (ja4Var instanceof i01) {
                }
                fu.a((Closeable) this, (Throwable) null);
                return ja4Var;
            }
            return objF;
        } catch (Throwable th3) {
            rr3 rr3Var5 = rr3VarA;
            th = th3;
            rr3Var = rr3Var5;
            r2.b(th);
            if (th instanceof la4) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f2, code lost:
    
        if (r0 == r3) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067 A[PHI: r0 r2
      0x0067: PHI (r0v18 java.lang.Object) = (r0v21 java.lang.Object), (r0v1 java.lang.Object) binds: [B:27:0x007a, B:23:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0067: PHI (r2v6 ads_mobile_sdk.vi2) = (r2v9 ads_mobile_sdk.vi2), (r2v13 ads_mobile_sdk.vi2) binds: [B:27:0x007a, B:23:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:15:0x0040, B:53:0x00f5, B:55:0x00f9, B:40:0x00ad, B:42:0x00b1, B:43:0x00b6, B:45:0x00ca, B:47:0x00d0, B:49:0x00d4, B:50:0x00dd), top: B:67:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:15:0x0040, B:53:0x00f5, B:55:0x00f9, B:40:0x00ad, B:42:0x00b1, B:43:0x00b6, B:45:0x00ca, B:47:0x00d0, B:49:0x00d4, B:50:0x00dd), top: B:67:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dd A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:15:0x0040, B:53:0x00f5, B:55:0x00f9, B:40:0x00ad, B:42:0x00b1, B:43:0x00b6, B:45:0x00ca, B:47:0x00d0, B:49:0x00d4, B:50:0x00dd), top: B:67:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010c A[Catch: all -> 0x0127, TryCatch #1 {all -> 0x0127, blocks: (B:57:0x0106, B:59:0x010c, B:62:0x0129), top: B:69:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c8 -> B:56:0x0104). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00ce -> B:56:0x0104). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00d4 -> B:56:0x0104). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00f2 -> B:53:0x00f5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(vi2 vi2Var, r10 r10Var) throws Throwable {
        si2 si2Var;
        vi2 vi2Var2;
        ng1 ng1Var;
        ng1 ng1Var2;
        vi2 vi2Var3;
        i2 i2Var;
        ja4 ja4Var;
        int i;
        vi2 vi2Var4;
        i2 i2Var2;
        ng1 ng1Var3;
        vi2Var.getClass();
        if (r10Var instanceof si2) {
            si2Var = (si2) r10Var;
            int i2 = si2Var.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                si2Var.g = i2 - Integer.MIN_VALUE;
                vi2Var2 = vi2Var;
            } else {
                vi2Var2 = vi2Var;
                si2Var = new si2(vi2Var2, r10Var);
            }
        }
        Object objR = si2Var.e;
        Object objF = xz0.f();
        int i3 = si2Var.g;
        if (i3 == 0) {
            n32.b(objR);
            si2Var.a = vi2Var2;
            si2Var.b = null;
            si2Var.c = null;
            si2Var.d = null;
            si2Var.g = 1;
            objR = vi2Var2.a(si2Var);
            if (objR != objF) {
            }
            return objF;
        }
        if (i3 == 1) {
            vi2Var2 = si2Var.a;
            n32.b(objR);
            vi2Var4 = vi2Var2;
            i2Var2 = (i2) objR;
            if (i2Var2 != null) {
            }
        } else {
            if (i3 == 2) {
                i2Var2 = si2Var.b;
                vi2Var4 = si2Var.a;
                n32.b(objR);
                ja4 ja4Var2 = (ja4) objR;
                ng1Var3 = vi2Var4.i;
                si2Var.a = vi2Var4;
                si2Var.b = i2Var2;
                si2Var.c = ja4Var2;
                si2Var.d = ng1Var3;
                si2Var.g = 3;
                if (ng1Var3.c(null, si2Var) != objF) {
                }
                return objF;
            }
            if (i3 == 3) {
                ng1Var = si2Var.d;
                ja4Var = si2Var.c;
                i2Var = si2Var.b;
                vi2Var3 = si2Var.a;
                n32.b(objR);
                if (i2Var.c0) {
                }
                vi2Var3.n.remove(i2Var);
                ey2.a(vi2Var3.m).remove(i2Var.U);
                if (ja4Var instanceof q01) {
                    if (!i2Var.A0) {
                    }
                }
                ng1Var2 = ng1Var;
                vi2Var2 = vi2Var3;
                if (!vi2Var2.a()) {
                }
                j03 j03Var = j03.a;
                ng1Var2.b(null);
                si2Var.a = vi2Var2;
                si2Var.b = null;
                si2Var.c = null;
                si2Var.d = null;
                si2Var.g = 1;
                objR = vi2Var2.a(si2Var);
                if (objR != objF) {
                }
                return objF;
            }
            if (i3 != 4) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = si2Var.d;
            ja4Var = si2Var.c;
            i2Var = si2Var.b;
            vi2Var3 = si2Var.a;
            try {
                n32.b(objR);
            } catch (Throwable th) {
                th = th;
                ng1Var2 = ng1Var;
                ng1Var2.b(null);
                throw th;
            }
            try {
                if (objR instanceof q01) {
                    vi2Var3.k = i2Var.w;
                    vi2Var3.j = (q01) ja4Var;
                    vi2Var3.l = false;
                }
                if (!vi2Var2.a()) {
                    o20 o20Var = vi2Var2.a;
                    ti2 ti2Var = new ti2(vi2Var2, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    zn.d(o20Var, sb0Var, (s20) null, new ws3(ti2Var, null), 2, (Object) null);
                }
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                si2Var.a = vi2Var2;
                si2Var.b = null;
                si2Var.c = null;
                si2Var.d = null;
                si2Var.g = 1;
                objR = vi2Var2.a(si2Var);
                if (objR != objF) {
                    vi2Var4 = vi2Var2;
                    i2Var2 = (i2) objR;
                    if (i2Var2 != null) {
                        return j03.a;
                    }
                    si2Var.a = vi2Var4;
                    si2Var.b = i2Var2;
                    si2Var.g = 2;
                    objR = vi2Var4.a(i2Var2, (r10) si2Var);
                    if (objR != objF) {
                        ja4 ja4Var22 = (ja4) objR;
                        ng1Var3 = vi2Var4.i;
                        si2Var.a = vi2Var4;
                        si2Var.b = i2Var2;
                        si2Var.c = ja4Var22;
                        si2Var.d = ng1Var3;
                        si2Var.g = 3;
                        if (ng1Var3.c(null, si2Var) != objF) {
                            i2Var = i2Var2;
                            ng1Var = ng1Var3;
                            vi2Var3 = vi2Var4;
                            ja4Var = ja4Var22;
                            if (i2Var.c0) {
                                vi2Var3.o.a();
                            }
                            vi2Var3.n.remove(i2Var);
                            ey2.a(vi2Var3.m).remove(i2Var.U);
                            if ((ja4Var instanceof q01) && (i = i2Var.w) < vi2Var3.k) {
                                if (!i2Var.A0) {
                                    vi2Var3.k = i;
                                    vi2Var3.j = (q01) ja4Var;
                                    vi2Var3.l = true;
                                } else {
                                    mh0 mh0Var = (mh0) ((q01) ja4Var).b;
                                    si2Var.a = vi2Var3;
                                    si2Var.b = i2Var;
                                    si2Var.c = ja4Var;
                                    si2Var.d = ng1Var;
                                    si2Var.g = 4;
                                    objR = rh0.r(mh0Var, si2Var);
                                }
                            }
                            ng1Var2 = ng1Var;
                            vi2Var2 = vi2Var3;
                            if (!vi2Var2.a()) {
                            }
                            j03 j03Var22 = j03.a;
                            ng1Var2.b(null);
                            si2Var.a = vi2Var2;
                            si2Var.b = null;
                            si2Var.c = null;
                            si2Var.d = null;
                            si2Var.g = 1;
                            objR = vi2Var2.a(si2Var);
                            if (objR != objF) {
                            }
                        }
                    }
                }
                return objF;
            } catch (Throwable th2) {
                th = th2;
                ng1Var2.b(null);
                throw th;
            }
            ng1Var2 = ng1Var;
            vi2Var2 = vi2Var3;
        }
    }
}
