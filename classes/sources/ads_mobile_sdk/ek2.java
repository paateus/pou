package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import defpackage.d94;
import defpackage.gg4;
import defpackage.hc4;
import defpackage.ng1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ek2 implements gg4, defpackage.u24 {
    public final o20 a;
    public final defpackage.kj3 b;
    public final defpackage.cj3 c;
    public final g83 d;
    public final d94 e;
    public final ng1 f;
    public final ConcurrentHashMap g;
    public boolean h;
    public defpackage.dx i;

    public ek2(o20 o20Var, defpackage.vl3 vl3Var, defpackage.cj3 cj3Var, g83 g83Var, d94 d94Var) {
        o20Var.getClass();
        vl3Var.getClass();
        cj3Var.getClass();
        g83Var.getClass();
        d94Var.getClass();
        this.a = o20Var;
        this.b = vl3Var;
        this.c = cj3Var;
        this.d = g83Var;
        this.e = d94Var;
        this.f = tg1.b(false, 1, (Object) null);
        this.g = new ConcurrentHashMap();
        this.h = true;
        defpackage.dx dxVarB = j21.b((b21) null, 1, (Object) null);
        if (this.h || !cj3Var.b()) {
            dxVarB.a();
        }
        this.i = dxVarB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(ek2 ek2Var, r10 r10Var) {
        bk2 bk2Var;
        ng1 ng1Var;
        if (r10Var instanceof bk2) {
            bk2Var = (bk2) r10Var;
            int i = bk2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bk2Var.e = i - Integer.MIN_VALUE;
            } else {
                bk2Var = new bk2(ek2Var, r10Var);
            }
        }
        Object obj = bk2Var.c;
        Object objF = xz0.f();
        int i2 = bk2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = ek2Var.f;
            bk2Var.a = ek2Var;
            bk2Var.b = ng1Var;
            bk2Var.e = 1;
            if (ng1Var.c(null, bk2Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = bk2Var.b;
            ek2 ek2Var2 = bk2Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            ek2Var = ek2Var2;
        }
        try {
            ek2Var.h = false;
            if (ek2Var.c.b() && ek2Var.i.b()) {
                ek2Var.i = j21.b((b21) null, 1, (Object) null);
            }
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object c(ek2 ek2Var, r10 r10Var) {
        ck2 ck2Var;
        ng1 ng1Var;
        if (r10Var instanceof ck2) {
            ck2Var = (ck2) r10Var;
            int i = ck2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ck2Var.e = i - Integer.MIN_VALUE;
            } else {
                ck2Var = new ck2(ek2Var, r10Var);
            }
        }
        Object obj = ck2Var.c;
        Object objF = xz0.f();
        int i2 = ck2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = ek2Var.f;
            ck2Var.a = ek2Var;
            ck2Var.b = ng1Var;
            ck2Var.e = 1;
            if (ng1Var.c(null, ck2Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = ck2Var.b;
            ek2 ek2Var2 = ck2Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            ek2Var = ek2Var2;
        }
        try {
            defpackage.cj3 cj3Var = ek2Var.c;
            cj3Var.getClass();
            if (((Boolean) cj3Var.a("gads:pc:reschedule_auto_refresh_on_app_foreground", Boolean.FALSE, yr.b)).booleanValue()) {
                ek2Var.a();
            }
            ek2Var.h = true;
            ek2Var.i.a();
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    public final void a(AdRequest adRequest, j53 j53Var, int i, om2 om2Var) {
        long jW;
        adRequest.getClass();
        j53Var.getClass();
        om2Var.getClass();
        defpackage.cj3 cj3Var = this.c;
        cj3Var.getClass();
        if (((Boolean) cj3Var.a("gads:pc:enable_auto_refresh", Boolean.FALSE, yr.b)).booleanValue()) {
            j53Var.getClass();
            int iOrdinal = j53Var.ordinal();
            if (iOrdinal == 1) {
                defpackage.cj3 cj3Var2 = this.c;
                cj3Var2.getClass();
                a aVar = s80.b;
                jW = ((s80) cj3Var2.a("gads:pc:app_open_ad_auto_refresh_interval_millis", hc4.a(6, defpackage.w80.g, "gads:pc:app_open_ad_auto_refresh_interval_millis", "key"), yr.j)).W();
            } else if (iOrdinal == 3) {
                defpackage.cj3 cj3Var3 = this.c;
                cj3Var3.getClass();
                a aVar2 = s80.b;
                jW = ((s80) cj3Var3.a("gads:pc:icon_ad_auto_refresh_interval_millis", hc4.a(12, defpackage.w80.g, "gads:pc:icon_ad_auto_refresh_interval_millis", "key"), yr.j)).W();
            } else if (iOrdinal != 5) {
                jW = s80.b.c();
            } else {
                defpackage.cj3 cj3Var4 = this.c;
                cj3Var4.getClass();
                a aVar3 = s80.b;
                jW = ((s80) cj3Var4.a("gads:pc:native_ad_auto_refresh_interval_millis", hc4.a(6, defpackage.w80.g, "gads:pc:native_ad_auto_refresh_interval_millis", "key"), yr.j)).W();
            }
            long j = jW;
            if (s80.o(j, s80.b.c()) <= 0) {
                return;
            }
            a(om2Var.a);
            defpackage.wx3 wx3Var = o21.f;
            String strK = defpackage.wx3.k(adRequest.s());
            if (strK == null) {
                strK = adRequest.s();
            }
            this.e.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ko koVar = new ko(strK, adRequest, j53Var, i, om2Var, jCurrentTimeMillis, s80.y(j) + jCurrentTimeMillis, j21.b((b21) null, 1, (Object) null));
            b21 b21VarA = a(koVar, j);
            b21VarA.getClass();
            koVar.h = b21VarA;
            this.g.put(om2Var.a, koVar);
        }
    }

    @Override // defpackage.u24
    public final Object d(long j, r10 r10Var) {
        return b(this, r10Var);
    }

    @Override // defpackage.u24
    public final Object b(long j, r10 r10Var) {
        return c(this, r10Var);
    }

    public final void a(String str) {
        b21 b21Var;
        str.getClass();
        ko koVar = (ko) this.g.remove(str);
        if (koVar == null || (b21Var = koVar.h) == null) {
            return;
        }
        a.a(b21Var, (CancellationException) null, 1, (Object) null);
    }

    public final b21 a(ko koVar, long j) {
        o20 o20Var = this.a;
        ak2 ak2Var = new ak2(j, this, koVar, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        return zn.d(o20Var, sb0Var, (s20) null, new ws3(ak2Var, null), 2, (Object) null);
    }

    public final void a() {
        long jT;
        this.e.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (ko koVar : this.g.values()) {
            if (koVar.h.isActive()) {
                long j = koVar.g - jCurrentTimeMillis;
                if (j <= 0) {
                    jT = s80.b.c();
                } else {
                    a aVar = s80.b;
                    jT = u80.t(j, defpackage.w80.d);
                }
                a.a(koVar.h, (CancellationException) null, 1, (Object) null);
                b21 b21VarA = a(koVar, jT);
                b21VarA.getClass();
                koVar.h = b21VarA;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        if (r6.h0(r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ek2 ek2Var, r10 r10Var) {
        dk2 dk2Var;
        ng1 ng1Var;
        ek2Var.getClass();
        if (r10Var instanceof dk2) {
            dk2Var = (dk2) r10Var;
            int i = dk2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dk2Var.e = i - Integer.MIN_VALUE;
            } else {
                dk2Var = new dk2(ek2Var, r10Var);
            }
        }
        Object obj = dk2Var.c;
        Object objF = xz0.f();
        int i2 = dk2Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = ek2Var.f;
                dk2Var.a = ek2Var;
                dk2Var.b = ng1Var;
                dk2Var.e = 1;
                if (ng1Var.c(null, dk2Var) != objF) {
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
            ng1 ng1Var2 = dk2Var.b;
            ek2 ek2Var2 = dk2Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            ek2Var = ek2Var2;
            defpackage.dx dxVar = (!ek2Var.c.b() || ek2Var.i.b()) ? null : ek2Var.i;
            if (dxVar != null) {
                dk2Var.a = null;
                dk2Var.b = null;
                dk2Var.e = 2;
            }
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }
}
