package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import defpackage.bg4;
import defpackage.wm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class px2 {
    public final o20 a;
    public final o20 b;
    public final ks3 c;
    public final ex0 d;
    public final g83 e;
    public final String f;
    public final j53 g;
    public final BaseRequest h;
    public final boolean i;
    public final ja1 j;
    public final md1 k;
    public final fk2 l;
    public final qn m;

    public px2(o20 o20Var, o20 o20Var2, ks3 ks3Var, ex0 ex0Var, g83 g83Var, String str, j53 j53Var, BaseRequest baseRequest, boolean z, ja1 ja1Var, md1 md1Var, fk2 fk2Var, qn qnVar) {
        o20Var.getClass();
        o20Var2.getClass();
        ks3Var.getClass();
        ex0Var.getClass();
        g83Var.getClass();
        str.getClass();
        j53Var.getClass();
        ja1Var.getClass();
        md1Var.getClass();
        fk2Var.getClass();
        qnVar.getClass();
        this.a = o20Var;
        this.b = o20Var2;
        this.c = ks3Var;
        this.d = ex0Var;
        this.e = g83Var;
        this.f = str;
        this.g = j53Var;
        this.h = baseRequest;
        this.i = z;
        this.j = ja1Var;
        this.k = md1Var;
        this.l = fk2Var;
        this.m = qnVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x012f, code lost:
    
        if (r11.c(r0) == r1) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        bx2 bx2Var;
        Throwable th;
        px2 px2Var;
        String strC;
        if (r10Var instanceof bx2) {
            bx2Var = (bx2) r10Var;
            int i = bx2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bx2Var.e = i - Integer.MIN_VALUE;
            } else {
                bx2Var = new bx2(this, r10Var);
            }
        }
        Object objB = bx2Var.c;
        Object objF = xz0.f();
        int i2 = bx2Var.e;
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        try {
        } catch (Throwable th2) {
            th = th2;
            f01.b("Ad failed to load", th);
            if (!(th instanceof dz2)) {
                bx2Var.a = this;
                bx2Var.b = th;
                bx2Var.e = 2;
            }
            px2Var = this;
        }
        if (i2 == 0) {
            n32.b(objB);
            InitializationConfig initializationConfigA = this.j.a();
            if (initializationConfigA == null || (strC = initializationConfigA.c()) == null) {
                strC = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            if (this.h != null && !o21.h.e(strC)) {
                String str2 = vz0.a(strC, "webview_api_for_ads_application_id") ? "InitializationConfig.WEBVIEW_APIS_FOR_ADS_APPLICATION_ID was provided as your application ID. This ID should be used if WebView APIs are the only integration point with the SDK. To make standard ad requests, you must provide your application ID of the form ca-app-pub-################~##########." : "An invalid application ID was provided during initialization, it should be of the form ca-app-pub-################~##########.";
                xs3.a((i01) new m01(str2, kk1.a), false);
                return rh0.w(new qx2(new LoadAdError(LoadAdError.ErrorCode.c, str2, null)));
            }
            ex0 ex0Var = this.d;
            ex0Var.getClass();
            Boolean bool = Boolean.FALSE;
            ir irVar = yr.b;
            if (((Boolean) ex0Var.a("gads:pre_request_webview_capping_check:enabled", bool, irVar)).booleanValue()) {
                rs1 rs1Var = (rs1) this.m.a;
                ex0 ex0Var2 = rs1Var.a;
                ex0Var2.getClass();
                if (((Boolean) ex0Var2.a("gads:webview_capping:enabled", bool, irVar)).booleanValue()) {
                    int i3 = rs1Var.b.get();
                    ex0 ex0Var3 = rs1Var.a;
                    if (i3 >= ((Number) ex0Var3.a("gads:max_live_webviews", defpackage.hh3.a(ex0Var3, "gads:max_live_webviews", "key", 5), yr.f)).intValue()) {
                        t01 t01Var = t01.c;
                        xs3.a((i01) t01Var, false);
                        t01Var.getClass();
                        return rh0.w(new qx2(new LoadAdError(t01Var.a().d(), defpackage.sp3.a(t01Var), null)));
                    }
                }
            }
            bx2Var.a = this;
            bx2Var.e = 1;
            objB = b(bx2Var);
            if (objB == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = bx2Var.b;
                px2Var = bx2Var.a;
                n32.b(objB);
                th.getClass();
                rr3 rr3Var = hs3.b().a;
                if (rr3Var != null) {
                    rr3Var.e().m = false;
                    if (th != null) {
                        rr3Var.a(th);
                    }
                }
                j01 j01Var = th instanceof dz2 ? new j01(th, kk1.k, str, 4) : new j01(th, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 6);
                px2Var.getClass();
                return rh0.w(new qx2(new LoadAdError(j01Var.a().d(), defpackage.sp3.a(j01Var), null)));
            }
            this = bx2Var.a;
            n32.b(objB);
        }
        return rh0.f(new ax2((mh0) objB, this), new cx2(this, null));
    }

    public abstract Object b(r10 r10Var);

    public Object c(r10 r10Var) {
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
    
        if (r9.collect(r2, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(px2 px2Var, wm3 wm3Var, r10 r10Var) {
        dx2 dx2Var;
        px2 px2Var2;
        a20 a20Var;
        px2Var.getClass();
        if (r10Var instanceof dx2) {
            dx2Var = (dx2) r10Var;
            int i = dx2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dx2Var.f = i - Integer.MIN_VALUE;
            } else {
                dx2Var = new dx2(px2Var, r10Var);
            }
        }
        Object obj = dx2Var.d;
        Object objF = xz0.f();
        int i2 = dx2Var.f;
        if (i2 == 0) {
            n32.b(obj);
            h20 h20Var = px2Var.b.getCoroutineContext().get(t10.Qo);
            h20 h20Var2 = h20Var instanceof h20 ? h20Var : null;
            h20 h20VarO = h20Var2 != null ? h20Var2.o(1, "Publisher Callback") : null;
            if (h20VarO == null) {
                h20VarO = px2Var.b.getCoroutineContext();
            }
            a20 a20VarPlus = h20VarO.plus(rk1.b);
            dx2Var.a = px2Var;
            dx2Var.b = wm3Var;
            dx2Var.c = a20VarPlus;
            dx2Var.f = 1;
            Object objA = px2Var.a((r10) dx2Var);
            if (objA != objF) {
                px2Var2 = px2Var;
                a20Var = a20VarPlus;
                obj = objA;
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
        a20Var = dx2Var.c;
        wm3Var = dx2Var.b;
        px2Var2 = dx2Var.a;
        n32.b(obj);
        mh0 mh0VarF = rh0.f(rh0.B((mh0) obj, new gx2(a20Var, wm3Var, null)), new jx2(px2Var2, a20Var, wm3Var, null));
        ox2 ox2Var = new ox2(a20Var, wm3Var);
        dx2Var.a = null;
        dx2Var.b = null;
        dx2Var.c = null;
        dx2Var.f = 2;
    }

    public final defpackage.wg3 a(defpackage.wg3 wg3Var, BaseRequest baseRequest) {
        wg3Var.getClass();
        baseRequest.getClass();
        return (defpackage.wg3) ((defpackage.wg3) ((defpackage.wg3) ((defpackage.wg3) ((defpackage.wg3) ((defpackage.wg3) ((defpackage.wg3) ((defpackage.wg3) ((defpackage.wg3) ((defpackage.wg3) wg3Var.a(this.c.a)).a(this.c.b)).a(this.g)).a(baseRequest)).a(this.i)).a(this.k)).a(new m13())).b(false)).c(false)).a(new pb(this.d));
    }

    public static LoadAdError a(i01 i01Var, ResponseInfo responseInfo) {
        i01Var.getClass();
        return new LoadAdError(i01Var.a().d(), defpackage.sp3.a(i01Var), responseInfo);
    }

    public final ks3 a() {
        return this.c;
    }

    public final Object a(oh2 oh2Var) {
        return a(this, (r10) oh2Var);
    }

    public final void a(wm3 wm3Var) {
        wm3Var.getClass();
        o20 o20Var = this.a;
        ww2 ww2Var = new ww2(this, wm3Var, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        b21 b21VarD = zn.d(o20Var, sb0Var, (s20) null, new ws3(ww2Var, null), 2, (Object) null);
        o20 o20Var2 = this.b;
        vw2 vw2Var = new vw2(this, b21VarD, null);
        o20Var2.getClass();
        sb0Var.getClass();
        b21VarD.a0(new sw2(zn.d(o20Var2, sb0Var, (s20) null, new ws3(vw2Var, null), 2, (Object) null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(px2 px2Var, r10 r10Var) {
        tw2 tw2Var;
        if (r10Var instanceof tw2) {
            tw2Var = (tw2) r10Var;
            int i = tw2Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tw2Var.c = i - Integer.MIN_VALUE;
            } else {
                tw2Var = new tw2(px2Var, r10Var);
            }
        }
        Object objG = tw2Var.a;
        Object objF = xz0.f();
        int i2 = tw2Var.c;
        if (i2 == 0) {
            n32.b(objG);
            tw2Var.c = 1;
            objG = zn.g(px2Var.a.getCoroutineContext(), new xw2(px2Var, null), tw2Var);
            if (objG != objF) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objG);
                return objG;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(objG);
        tw2Var.c = 2;
        Object objR = rh0.r((mh0) objG, tw2Var);
        return objR == objF ? objF : objR;
    }

    public Object a(bg4 bg4Var, yw2 yw2Var) {
        return j03.a;
    }
}
