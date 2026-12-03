package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import defpackage.la4;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zk2 extends lt2 implements bn0 {
    public Serializable a;
    public defpackage.lo1 b;
    public int c;
    public final /* synthetic */ al2 d;
    public final /* synthetic */ j53 e;
    public final /* synthetic */ om2 f;
    public final /* synthetic */ AdRequest g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk2(al2 al2Var, j53 j53Var, om2 om2Var, AdRequest adRequest, int i, r10 r10Var) {
        super(2, r10Var);
        this.d = al2Var;
        this.e = j53Var;
        this.f = om2Var;
        this.g = adRequest;
        this.h = i;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new zk2(this.d, this.e, this.f, this.g, this.h, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0145, code lost:
    
        if (zn.g(r2, r3, r16) == r7) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strA;
        Object objA;
        defpackage.lo1 lo1Var;
        String str;
        defpackage.lo1 lo1Var2;
        rk1 rk1Var;
        yk2 yk2Var;
        Object objF = xz0.f();
        int i = this.c;
        try {
        } catch (Exception e) {
            ((as3) this.d.k).a("Persistent cache fill task failure", (Throwable) e);
        }
        if (i == 0) {
            n32.b(obj);
            al2 al2Var = this.d;
            g83 g83Var = al2Var.f;
            s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_KEY_GENERATE;
            AdRequest adRequest = this.g;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    strA = al2Var.e.a(adRequest);
                    fu.a(tu2VarA, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        tu2VarA.b(th);
                        if (th instanceof la4) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            tu2VarA.a(th);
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
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    strA = al2Var.e.a(adRequest);
                    fu.a(rr3VarA, (Throwable) null);
                } catch (Throwable th2) {
                    try {
                        rr3VarA.b(th2);
                        if (th2 instanceof la4) {
                            throw th2;
                        }
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            rr3VarA.a(th2);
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
            defpackage.lo1 lo1Var3 = new defpackage.lo1(this.e, strA);
            al2 al2Var2 = this.d;
            om2 om2Var = this.f;
            this.a = strA;
            this.b = lo1Var3;
            this.c = 1;
            objA = al2.a(al2Var2, lo1Var3, om2Var, (r10) this);
            if (objA == objF) {
                return objF;
            }
            lo1Var = lo1Var3;
            str = strA;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        n32.b(obj);
                        return j03.a;
                    }
                    if (i != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = (Throwable) this.a;
                    n32.b(obj);
                    throw th;
                }
                lo1Var2 = (defpackage.lo1) this.a;
                try {
                    n32.b(obj);
                    rk1Var = rk1.b;
                    yk2Var = new yk2(this.d, lo1Var2, null);
                    this.a = null;
                    this.c = 3;
                } catch (Throwable th3) {
                    th = th3;
                    rk1 rk1Var2 = rk1.b;
                    yk2 yk2Var2 = new yk2(this.d, lo1Var2, null);
                    this.a = th;
                    this.b = null;
                    this.c = 4;
                }
                if (zn.g(rk1Var, yk2Var, this) == objF) {
                    return objF;
                }
                return j03.a;
            }
            defpackage.lo1 lo1Var4 = this.b;
            String str2 = (String) this.a;
            n32.b(obj);
            lo1Var = lo1Var4;
            str = str2;
            objA = obj;
        }
        if (!((Boolean) objA).booleanValue()) {
            return j03.a;
        }
        try {
            al2 al2Var3 = this.d;
            AdRequest adRequest2 = this.g;
            j53 j53Var = this.e;
            int i2 = this.h;
            om2 om2Var2 = this.f;
            this.a = lo1Var;
            this.b = null;
            this.c = 2;
            if (al2.a(al2Var3, adRequest2, j53Var, str, i2, om2Var2, (r10) this) != objF) {
                lo1Var2 = lo1Var;
                rk1Var = rk1.b;
                yk2Var = new yk2(this.d, lo1Var2, null);
                this.a = null;
                this.c = 3;
                if (zn.g(rk1Var, yk2Var, this) == objF) {
                }
                return j03.a;
            }
        } catch (Throwable th4) {
            th = th4;
            lo1Var2 = lo1Var;
            rk1 rk1Var22 = rk1.b;
            yk2 yk2Var22 = new yk2(this.d, lo1Var2, null);
            this.a = th;
            this.b = null;
            this.c = 4;
        }
        return objF;
    }
}
