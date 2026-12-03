package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.bg4;
import defpackage.bz3;
import defpackage.ja4;
import defpackage.wm3;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class wy2 extends px2 {
    public static final /* synthetic */ v61[] C = {sv3.a(wy2.class, "refreshCallback", "getRefreshCallback()Lcom/google/android/libraries/ads/mobile/sdk/banner/BannerAdRefreshCallback;", 0)};
    public b21 A;
    public ViewGroup B;
    public final Context n;
    public final a20 o;
    public final a20 p;
    public final defpackage.kj3 q;
    public final e33 r;
    public final ao0 s;
    public final BannerAdRequest t;
    public final js1 u;
    public final tn3 v;
    public final AtomicBoolean w;
    public final AtomicBoolean x;
    public wm3 y;
    public o53 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy2(Context context, a20 a20Var, a20 a20Var2, o20 o20Var, o20 o20Var2, defpackage.vl3 vl3Var, e33 e33Var, ao0 ao0Var, BannerAdRequest bannerAdRequest, ks3 ks3Var, ex0 ex0Var, g83 g83Var, String str, j53 j53Var, ja1 ja1Var, boolean z, md1 md1Var, fk2 fk2Var, qn qnVar) {
        super(o20Var, o20Var2, ks3Var, ex0Var, g83Var, str, j53Var, bannerAdRequest, z, ja1Var, md1Var, fk2Var, qnVar);
        context.getClass();
        a20Var.getClass();
        a20Var2.getClass();
        o20Var.getClass();
        o20Var2.getClass();
        vl3Var.getClass();
        e33Var.getClass();
        ao0Var.getClass();
        bannerAdRequest.getClass();
        ks3Var.getClass();
        ex0Var.getClass();
        g83Var.getClass();
        str.getClass();
        j53Var.getClass();
        ja1Var.getClass();
        md1Var.getClass();
        fk2Var.getClass();
        qnVar.getClass();
        this.n = context;
        this.o = a20Var;
        this.p = a20Var2;
        this.q = vl3Var;
        this.r = e33Var;
        this.s = ao0Var;
        this.t = bannerAdRequest;
        this.u = new js1();
        this.v = new tn3(null);
        this.w = new AtomicBoolean(false);
        this.x = new AtomicBoolean(false);
    }

    public abstract o53 a(Context context, AdSize adSize);

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
    
        if (zn.g(r11, r12, r0) != r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bd, code lost:
    
        if (zn.g(r12, r2, r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ja4 ja4Var, ResponseInfo responseInfo, r10 r10Var) {
        my2 my2Var;
        ck1 ck1Var;
        wy2 wy2Var;
        ja4 ja4Var2;
        if (r10Var instanceof my2) {
            my2Var = (my2) r10Var;
            int i = my2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                my2Var.e = i - Integer.MIN_VALUE;
            } else {
                my2Var = new my2(this, r10Var);
            }
        }
        Object obj = my2Var.c;
        Object objF = xz0.f();
        int i2 = my2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            if (ja4Var instanceof q01) {
                q01 q01Var = (q01) ja4Var;
                this.c.a(((ck1) q01Var.b).a());
                ck1 ck1Var2 = (ck1) q01Var.b;
                my2Var.a = this;
                my2Var.b = ja4Var;
                my2Var.e = 1;
                if (ck1Var2.a((r10) my2Var) != objF) {
                    ck1Var = (ck1) ((q01) ja4Var).b;
                    my2Var.a = this;
                    my2Var.b = ja4Var;
                    my2Var.e = 2;
                    if (this.b(ck1Var, my2Var) != objF) {
                    }
                }
            } else {
                if (!(ja4Var instanceof i01)) {
                    return j03.a;
                }
                a20 coroutineContext = this.b.getCoroutineContext();
                ty2 ty2Var = new ty2(responseInfo, this, ja4Var, null);
                my2Var.e = 4;
            }
            return objF;
        }
        if (i2 == 1) {
            ja4Var = my2Var.b;
            this = my2Var.a;
            n32.b(obj);
            ck1Var = (ck1) ((q01) ja4Var).b;
            my2Var.a = this;
            my2Var.b = ja4Var;
            my2Var.e = 2;
            if (this.b(ck1Var, my2Var) != objF) {
                ja4 ja4Var3 = ja4Var;
                wy2Var = this;
                ja4Var2 = ja4Var3;
                a20 coroutineContext2 = wy2Var.b.getCoroutineContext();
                qy2 qy2Var = new qy2(wy2Var, ja4Var2, null);
                my2Var.a = null;
                my2Var.b = null;
                my2Var.e = 3;
            }
            return objF;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                n32.b(obj);
                return j03.a;
            }
            if (i2 == 4) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ja4Var2 = my2Var.b;
        wy2Var = my2Var.a;
        n32.b(obj);
        a20 coroutineContext22 = wy2Var.b.getCoroutineContext();
        qy2 qy2Var2 = new qy2(wy2Var, ja4Var2, null);
        my2Var.a = null;
        my2Var.b = null;
        my2Var.e = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ck1 ck1Var, r10 r10Var) {
        uy2 uy2Var;
        ck1 ck1Var2;
        if (r10Var instanceof uy2) {
            uy2Var = (uy2) r10Var;
            int i = uy2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                uy2Var.d = i - Integer.MIN_VALUE;
            } else {
                uy2Var = new uy2(this, r10Var);
            }
        }
        Object obj = uy2Var.b;
        Object objF = xz0.f();
        int i2 = uy2Var.d;
        if (i2 == 0) {
            n32.b(obj);
            ck1 ck1Var3 = this.u.b() ? (ck1) this.u.a("The backing field has not yet been initialized.") : null;
            this.u.a(ck1Var);
            if (ck1Var3 != null) {
                ((ck1) this.u.a("The backing field has not yet been initialized.")).c().a.set(ck1Var3.c().a.get());
                a(ck1Var3);
            }
            uy2Var.a = ck1Var3;
            uy2Var.d = 1;
            Object objG = zn.g(this.o, new vy2(ck1Var3, this, ck1Var, null), uy2Var);
            if (objG != xz0.f()) {
                objG = j03.a;
            }
            if (objG == objF) {
                return objF;
            }
            ck1Var2 = ck1Var3;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck1Var2 = uy2Var.a;
            n32.b(obj);
        }
        if (ck1Var2 != null) {
            ck1Var2.destroy();
        }
        return j03.a;
    }

    @Override // ads_mobile_sdk.px2
    public final Object c(r10 r10Var) {
        if (this.y == null) {
            return j03.a;
        }
        Object objA = this.r.a(this, this.l, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(r10 r10Var) {
        fy2 fy2Var;
        if (r10Var instanceof fy2) {
            fy2Var = (fy2) r10Var;
            int i = fy2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fy2Var.d = i - Integer.MIN_VALUE;
            } else {
                fy2Var = new fy2(this, r10Var);
            }
        }
        Object obj = fy2Var.b;
        Object objF = xz0.f();
        int i2 = fy2Var.d;
        if (i2 == 0) {
            n32.b(obj);
            b21 b21Var = this.A;
            if (b21Var == null) {
                vz0.l("adFrameJob");
                b21Var = null;
            }
            fy2Var.a = this;
            fy2Var.d = 1;
            if (b21Var.h0(fy2Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = fy2Var.a;
            n32.b(obj);
        }
        o53 o53Var = this.z;
        if (o53Var != null) {
            return o53Var;
        }
        vz0.l("_adFrame");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(r10 r10Var) {
        ly2 ly2Var;
        wy2 wy2Var;
        ao0 ao0Var;
        if (r10Var instanceof ly2) {
            ly2Var = (ly2) r10Var;
            int i = ly2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ly2Var.e = i - Integer.MIN_VALUE;
            } else {
                ly2Var = new ly2(this, r10Var);
            }
        }
        Object objD = ly2Var.c;
        Object objF = xz0.f();
        int i2 = ly2Var.e;
        if (i2 == 0) {
            n32.b(objD);
            ly2Var.a = this;
            ly2Var.e = 1;
            objD = d(ly2Var);
            if (objD != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ao0Var = ly2Var.b;
            wy2Var = ly2Var.a;
            n32.b(objD);
            return fn.a(ao0Var.a((View) objD, wy2Var.w.get()));
        }
        this = ly2Var.a;
        n32.b(objD);
        if (!(((o53) objD).getParent() instanceof View)) {
            return fn.a(false);
        }
        ao0 ao0Var2 = this.s;
        ly2Var.a = this;
        ly2Var.b = ao0Var2;
        ly2Var.e = 2;
        Object objD2 = this.d(ly2Var);
        if (objD2 != objF) {
            wy2Var = this;
            ao0Var = ao0Var2;
            objD = objD2;
            return fn.a(ao0Var.a((View) objD, wy2Var.w.get()));
        }
        return objF;
    }

    public final o53 c() {
        o53 o53Var = this.z;
        if (o53Var != null) {
            return o53Var;
        }
        vz0.l("_adFrame");
        return null;
    }

    public BaseRequest d() {
        return this.t;
    }

    public final js1 e() {
        return this.u;
    }

    @Override // ads_mobile_sdk.px2
    public final Object b(r10 r10Var) {
        if (this.A == null) {
            o20 o20Var = this.b;
            hy2 hy2Var = new hy2(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            b21 b21VarD = zn.d(o20Var, sb0Var, (s20) null, new ws3(hy2Var, null), 2, (Object) null);
            b21VarD.getClass();
            this.A = b21VarD;
        }
        ks3 ks3Var = this.c;
        ks3Var.getClass();
        ks3Var.b = new tn1();
        ks3Var.c = new m33();
        ks3Var.d = new zb();
        Object obj = this.q.get();
        obj.getClass();
        ig0 ig0Var = (ig0) ((defpackage.wq3) a((defpackage.wg3) obj, d()));
        ig0Var.n = Boolean.valueOf(this.x.getAndSet(true));
        ig0Var.m = new h33(this.r);
        e33 e33Var = this.r;
        e33Var.getClass();
        ig0Var.l = e33Var;
        BannerAdRequest bannerAdRequest = this.t;
        bannerAdRequest.getClass();
        ig0Var.o = bannerAdRequest;
        return ((si1) ((bz3) ig0Var.a().J0.get())).a(r10Var);
    }

    public void b() {
        o20 o20Var = this.b;
        ey2 ey2Var = new ey2(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(ey2Var, null), 2, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
    
        if (r8 == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(wy2 wy2Var, r10 r10Var) {
        jy2 jy2Var;
        wy2Var.getClass();
        if (r10Var instanceof jy2) {
            jy2Var = (jy2) r10Var;
            int i = jy2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                jy2Var.d = i - Integer.MIN_VALUE;
            } else {
                jy2Var = new jy2(wy2Var, r10Var);
            }
        }
        Object objB = jy2Var.b;
        Object objF = xz0.f();
        int i2 = jy2Var.d;
        try {
            if (i2 == 0) {
                n32.b(objB);
                jy2Var.a = wy2Var;
                jy2Var.d = 1;
                objB = wy2Var.b(jy2Var);
                if (objB == objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wy2Var = jy2Var.a;
                n32.b(objB);
                defpackage.lo1 lo1Var = (defpackage.lo1) objB;
                ja4 ja4Var = (ja4) lo1Var.c();
                if (ja4Var instanceof q01) {
                    wy2Var.w.set(wy2Var.s.a(wy2Var.g, ((ck1) ((q01) ja4Var).b).b()));
                    return lo1Var;
                }
                if (ja4Var instanceof i01) {
                    xs3.a((i01) ja4Var, false);
                }
                return lo1Var;
            }
            wy2Var = jy2Var.a;
            n32.b(objB);
            jy2Var.a = wy2Var;
            jy2Var.d = 2;
            objB = rh0.r((mh0) objB, jy2Var);
        } catch (Exception e) {
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(e);
            return new defpackage.lo1(new j01(e, null, null, 6), null);
        }
    }

    @Override // ads_mobile_sdk.px2
    public /* bridge */ /* synthetic */ Object a(bg4 bg4Var, yw2 yw2Var) {
        return a((ck1) bg4Var, (r10) yw2Var);
    }

    public Object a(ck1 ck1Var, r10 r10Var) {
        return a(this, ck1Var, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b6, code lost:
    
        if (r9.a(r8, r10, (r10) r0) != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(wy2 wy2Var, ck1 ck1Var, r10 r10Var) {
        ky2 ky2Var;
        if (r10Var instanceof ky2) {
            ky2Var = (ky2) r10Var;
            int i = ky2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ky2Var.e = i - Integer.MIN_VALUE;
            } else {
                ky2Var = new ky2(wy2Var, r10Var);
            }
        }
        Object obj = ky2Var.c;
        Object objF = xz0.f();
        int i2 = ky2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            b21 b21Var = wy2Var.A;
            if (b21Var == null) {
                vz0.l("adFrameJob");
                b21Var = null;
            }
            ky2Var.a = wy2Var;
            ky2Var.b = ck1Var;
            ky2Var.e = 1;
            if (b21Var.h0(ky2Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            ck1Var = ky2Var.b;
            wy2Var = ky2Var.a;
            n32.b(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wy2Var = ky2Var.a;
            n32.b(obj);
            e33 e33Var = wy2Var.r;
            fk2 fk2Var = wy2Var.l;
            ky2Var.a = null;
            ky2Var.e = 3;
        }
        wy2Var.y = null;
        wy2Var.w.set(wy2Var.s.a(wy2Var.g, ck1Var.b()));
        ck1 ck1Var2 = wy2Var.u.b() ? (ck1) wy2Var.u.a("The backing field has not yet been initialized.") : null;
        wy2Var.u.a(ck1Var);
        ky2Var.a = wy2Var;
        ky2Var.b = null;
        ky2Var.e = 2;
        Object objG = zn.g(wy2Var.o, new vy2(ck1Var2, wy2Var, ck1Var, null), ky2Var);
        if (objG != xz0.f()) {
            objG = j03.a;
        }
        if (objG != objF) {
            e33 e33Var2 = wy2Var.r;
            fk2 fk2Var2 = wy2Var.l;
            ky2Var.a = null;
            ky2Var.e = 3;
        }
        return objF;
    }

    public void a(ck1 ck1Var) {
        BannerAdEventCallback bannerAdEventCallback;
        ck1Var.getClass();
        fm0 fm0VarJ = ck1Var.j();
        synchronized (fm0VarJ) {
            bannerAdEventCallback = fm0VarJ.g;
        }
        ck1Var.j().a((BannerAdEventCallback) null);
        ((ck1) this.u.a("The backing field has not yet been initialized.")).j().a(bannerAdEventCallback);
    }
}
