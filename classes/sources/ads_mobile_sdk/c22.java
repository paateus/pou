package ads_mobile_sdk;

import android.os.Build;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.internal.webview.PerAdNativeJavscriptEngineJsContext;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import defpackage.ja4;
import defpackage.rb4;
import defpackage.u04;
import defpackage.wf4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c22 extends n2 {
    public final mb0 l;
    public final defpackage.kj3 m;
    public final defpackage.kj3 n;
    public final t52 o;
    public final g12 p;
    public final NativeRequest q;
    public final defpackage.xg3 r;
    public final g83 s;
    public final o20 t;
    public final int u;
    public final defpackage.kj3 v;

    /* JADX WARN: Illegal instructions before constructor call */
    public c22(mb0 mb0Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, t52 t52Var, g12 g12Var, NativeRequest nativeRequest, defpackage.xg3 xg3Var, g83 g83Var, ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, o20 o20Var, int i2, defpackage.vl3 vl3Var3) {
        mb0Var.getClass();
        vl3Var.getClass();
        vl3Var2.getClass();
        t52Var.getClass();
        g12Var.getClass();
        nativeRequest.getClass();
        xg3Var.getClass();
        g83Var.getClass();
        ks3Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ec3Var.getClass();
        str.getClass();
        o20Var.getClass();
        vl3Var3.getClass();
        Object obj = vl3Var3.get();
        obj.getClass();
        super(ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, (eo2) obj);
        this.l = mb0Var;
        this.m = vl3Var;
        this.n = vl3Var2;
        this.o = t52Var;
        this.p = g12Var;
        this.q = nativeRequest;
        this.r = xg3Var;
        this.s = g83Var;
        this.t = o20Var;
        this.u = i2;
        this.v = vl3Var3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0255, code lost:
    
        if (r5.a(r2, r3) != r4) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JsonObject jsonObject, defpackage.g44 g44Var, PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext, r10 r10Var) {
        b22 b22Var;
        eo2 eo2Var;
        defpackage.g44 g44Var2;
        PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext2;
        Object objA;
        defpackage.gj3 gj3Var;
        s02 s02Var;
        r31 r31Var;
        defpackage.fc3 km0Var;
        c22 c22Var = this;
        JsonObject jsonObject2 = jsonObject;
        if (r10Var instanceof b22) {
            b22Var = (b22) r10Var;
            int i = b22Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                b22Var.h = i - Integer.MIN_VALUE;
            } else {
                b22Var = new b22(c22Var, r10Var);
            }
        }
        Object obj = b22Var.f;
        Object objF = xz0.f();
        int i2 = b22Var.h;
        if (i2 == 0) {
            n32.b(obj);
            if (jsonObject2 == null || jsonObject2.size() == 0) {
                return new n01((String) null, 3);
            }
            eo2Var = (eo2) c22Var.v.get();
            g12 g12Var = c22Var.p;
            i2 i2Var = c22Var.f;
            eo2Var.getClass();
            b22Var.a = c22Var;
            b22Var.b = jsonObject2;
            g44Var2 = g44Var;
            b22Var.c = g44Var2;
            perAdNativeJavscriptEngineJsContext2 = perAdNativeJavscriptEngineJsContext;
            b22Var.d = perAdNativeJavscriptEngineJsContext2;
            b22Var.e = eo2Var;
            b22Var.h = 1;
            objA = g12Var.a(i2Var, jsonObject2, eo2Var, (r10) b22Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gj3Var = (defpackage.gj3) b22Var.a;
                n32.b(obj);
                return new q01(gj3Var.a());
            }
            gj3Var = (defpackage.gj3) b22Var.b;
            s02Var = (s02) b22Var.a;
            n32.b(obj);
            if ((gj3Var instanceof defpackage.od3) && (r31Var = s02Var.j) != null) {
                nh0 nh0Var = (nh0) ((defpackage.od3) gj3Var);
                ImmutableMap.Builder builderB = ImmutableMap.b(7);
                ah2 ah2Var = (ah2) nh0Var.Q.get();
                ah2Var.getClass();
                builderB.g("/open", new sp2(ah2Var));
                dw dwVar = (dw) nh0Var.M.get();
                dwVar.getClass();
                builderB.g("/click", new sp2(dwVar));
                d92 d92Var = (d92) nh0Var.h1.get();
                d92Var.getClass();
                builderB.g("/videoClicked", new sp2(d92Var));
                zs3 zs3Var = (zs3) nh0Var.i1.get();
                zs3Var.getClass();
                builderB.g("/trackActiveViewUnit", new sp2(zs3Var));
                iw3 iw3Var = (iw3) nh0Var.j1.get();
                iw3Var.getClass();
                builderB.g("/untrackActiveViewUnit", new sp2(iw3Var));
                v32 v32Var = (v32) nh0Var.k1.get();
                v32Var.getClass();
                builderB.g("/getNativeAdViewSignals", new sp2(v32Var));
                x42 x42Var = (x42) nh0Var.l1.get();
                x42Var.getClass();
                builderB.g("/getNativeClickMeta", new sp2(x42Var));
                ImmutableMap immutableMapA = builderB.a();
                immutableMapA.getClass();
                np2 np2Var = new np2(immutableMapA);
                defpackage.gi3 gi3Var = (defpackage.gi3) nh0Var.r1.get();
                gi3Var.getClass();
                rp2 rp2Var = new rp2(gi3Var);
                s93 s93Var = (s93) nh0Var.x.get();
                s93Var.getClass();
                ImmutableMap immutableMapP = ImmutableMap.p("GmsgHandlerInstaller", np2Var, "NativeVideoViewabilityMonitorInitializer", rp2Var, "SafeBrowsingClickListener", new qp2(s93Var));
                immutableMapP.getClass();
                defpackage.kx3 kx3Var = new defpackage.kx3(immutableMapP);
                u04 u04VarC = r31Var.c();
                km0Var = !(u04VarC instanceof defpackage.fc3) ? (defpackage.fc3) u04VarC : null;
                if (km0Var == null) {
                    km0Var = new km0(r31Var);
                }
                b22Var.a = gj3Var;
                b22Var.b = null;
                b22Var.h = 3;
            }
            return new q01(gj3Var.a());
        }
        eo2 eo2Var2 = b22Var.e;
        PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext3 = b22Var.d;
        defpackage.g44 g44Var3 = b22Var.c;
        JsonObject jsonObject3 = (JsonObject) b22Var.b;
        c22 c22Var2 = (c22) b22Var.a;
        n32.b(obj);
        perAdNativeJavscriptEngineJsContext2 = perAdNativeJavscriptEngineJsContext3;
        g44Var2 = g44Var3;
        jsonObject2 = jsonObject3;
        objA = obj;
        eo2Var = eo2Var2;
        c22Var = c22Var2;
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            return (i01) ja4Var;
        }
        ja4Var.getClass();
        s02 s02Var2 = (s02) ((q01) ja4Var).b;
        r31 r31Var2 = s02Var2.j;
        if (r31Var2 != null) {
            Object obj2 = c22Var.n.get();
            obj2.getClass();
            wf4 wf4Var = (wf4) c22Var.a((rb4) obj2, false);
            mb0 mb0Var = c22Var.l;
            mh0 mh0Var = (mh0) wf4Var;
            mb0Var.getClass();
            mh0Var.s = mb0Var;
            mh0Var.q = s02Var2;
            jsonObject2.getClass();
            mh0Var.t = jsonObject2;
            g44Var2.getClass();
            mh0Var.p = g44Var2;
            perAdNativeJavscriptEngineJsContext2.getClass();
            mh0Var.r = perAdNativeJavscriptEngineJsContext2;
            NativeRequest nativeRequest = c22Var.q;
            nativeRequest.getClass();
            mh0Var.u = nativeRequest;
            mh0Var.w = r31Var2;
            mh0Var.v = r31Var2;
            eo2Var.getClass();
            gj3Var = (defpackage.od3) ((mh0) ((wf4) mh0Var.a(eo2Var))).a();
        } else {
            Object obj3 = c22Var.m.get();
            obj3.getClass();
            defpackage.sr3 sr3Var = (defpackage.sr3) c22Var.a((rb4) obj3, false);
            mb0 mb0Var2 = c22Var.l;
            kh0 kh0Var = (kh0) sr3Var;
            mb0Var2.getClass();
            kh0Var.s = mb0Var2;
            kh0Var.q = s02Var2;
            jsonObject2.getClass();
            kh0Var.t = jsonObject2;
            g44Var2.getClass();
            kh0Var.p = g44Var2;
            perAdNativeJavscriptEngineJsContext2.getClass();
            kh0Var.r = perAdNativeJavscriptEngineJsContext2;
            NativeRequest nativeRequest2 = c22Var.q;
            nativeRequest2.getClass();
            kh0Var.u = nativeRequest2;
            eo2Var.getClass();
            gj3Var = (defpackage.gj3) ((kh0) ((defpackage.sr3) kh0Var.a(eo2Var))).a();
        }
        defpackage.yq3 yq3VarD = gj3Var.d();
        b22Var.a = s02Var2;
        b22Var.b = gj3Var;
        b22Var.c = null;
        b22Var.d = null;
        b22Var.e = null;
        b22Var.h = 2;
        if (yq3VarD.a(perAdNativeJavscriptEngineJsContext2, b22Var) != objF) {
            s02Var = s02Var2;
            if (gj3Var instanceof defpackage.od3) {
                nh0 nh0Var2 = (nh0) ((defpackage.od3) gj3Var);
                ImmutableMap.Builder builderB2 = ImmutableMap.b(7);
                ah2 ah2Var2 = (ah2) nh0Var2.Q.get();
                ah2Var2.getClass();
                builderB2.g("/open", new sp2(ah2Var2));
                dw dwVar2 = (dw) nh0Var2.M.get();
                dwVar2.getClass();
                builderB2.g("/click", new sp2(dwVar2));
                d92 d92Var2 = (d92) nh0Var2.h1.get();
                d92Var2.getClass();
                builderB2.g("/videoClicked", new sp2(d92Var2));
                zs3 zs3Var2 = (zs3) nh0Var2.i1.get();
                zs3Var2.getClass();
                builderB2.g("/trackActiveViewUnit", new sp2(zs3Var2));
                iw3 iw3Var2 = (iw3) nh0Var2.j1.get();
                iw3Var2.getClass();
                builderB2.g("/untrackActiveViewUnit", new sp2(iw3Var2));
                v32 v32Var2 = (v32) nh0Var2.k1.get();
                v32Var2.getClass();
                builderB2.g("/getNativeAdViewSignals", new sp2(v32Var2));
                x42 x42Var2 = (x42) nh0Var2.l1.get();
                x42Var2.getClass();
                builderB2.g("/getNativeClickMeta", new sp2(x42Var2));
                ImmutableMap immutableMapA2 = builderB2.a();
                immutableMapA2.getClass();
                np2 np2Var2 = new np2(immutableMapA2);
                defpackage.gi3 gi3Var2 = (defpackage.gi3) nh0Var2.r1.get();
                gi3Var2.getClass();
                rp2 rp2Var2 = new rp2(gi3Var2);
                s93 s93Var2 = (s93) nh0Var2.x.get();
                s93Var2.getClass();
                ImmutableMap immutableMapP2 = ImmutableMap.p("GmsgHandlerInstaller", np2Var2, "NativeVideoViewabilityMonitorInitializer", rp2Var2, "SafeBrowsingClickListener", new qp2(s93Var2));
                immutableMapP2.getClass();
                defpackage.kx3 kx3Var2 = new defpackage.kx3(immutableMapP2);
                u04 u04VarC2 = r31Var.c();
                if (!(u04VarC2 instanceof defpackage.fc3)) {
                }
                if (km0Var == null) {
                }
                b22Var.a = gj3Var;
                b22Var.b = null;
                b22Var.h = 3;
            }
            return new q01(gj3Var.a());
        }
        return objF;
    }

    @Override // defpackage.vt3
    public final boolean b() {
        vc1 vc1Var = this.f.J;
        return (vc1Var != null ? vc1Var.d : null) != null;
    }

    @Override // ads_mobile_sdk.n2
    public final Object a(boolean z, r10 r10Var) {
        return a(this, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00da, code lost:
    
        if (r11 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f4, code lost:
    
        if (r11 == r1) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(c22 c22Var, r10 r10Var) throws ok1 {
        a22 a22Var;
        c22 c22Var2;
        PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext;
        defpackage.g44 g44Var;
        c22 c22Var3;
        ja4 ja4Var;
        if (r10Var instanceof a22) {
            a22Var = (a22) r10Var;
            int i = a22Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                a22Var.f = i - Integer.MIN_VALUE;
            } else {
                a22Var = new a22(c22Var, r10Var);
            }
        }
        Object objA = a22Var.d;
        Object objF = xz0.f();
        int i2 = a22Var.f;
        if (i2 == 0) {
            n32.b(objA);
            t52 t52Var = c22Var.o;
            i2 i2Var = c22Var.f;
            a22Var.a = c22Var;
            a22Var.f = 1;
            t52Var.getClass();
            objA = t52.a(t52Var, i2Var, a22Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                perAdNativeJavscriptEngineJsContext = a22Var.c;
                g44Var = a22Var.b;
                c22Var2 = a22Var.a;
                n32.b(objA);
                i2 i2Var2 = c22Var2.f;
                a22Var.a = c22Var2;
                a22Var.b = g44Var;
                a22Var.c = perAdNativeJavscriptEngineJsContext;
                a22Var.f = 3;
                objA = c22Var2.a(g44Var, i2Var2, (r10) a22Var);
                if (objA != objF) {
                    c22Var3 = c22Var2;
                    ja4Var = (ja4) objA;
                    if (!(ja4Var instanceof i01)) {
                    }
                }
                return objF;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    n32.b(objA);
                    return new q01(objA);
                }
                if (i2 != 5) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(objA);
                ja4 ja4Var2 = (ja4) objA;
                if (ja4Var2 instanceof q01) {
                    return new q01(rh0.w(ja4Var2));
                }
                if (ja4Var2 instanceof i01) {
                    return ja4Var2;
                }
                defpackage.iq3.a();
                return null;
            }
            perAdNativeJavscriptEngineJsContext = a22Var.c;
            g44Var = a22Var.b;
            c22Var3 = a22Var.a;
            n32.b(objA);
            ja4Var = (ja4) objA;
            if (!(ja4Var instanceof i01)) {
                return (i01) ja4Var;
            }
            ja4Var.getClass();
            JsonArray jsonArray = (JsonArray) ((q01) ja4Var).b;
            int i3 = c22Var3.u;
            if (i3 > 1) {
                a22Var.a = null;
                a22Var.b = null;
                a22Var.c = null;
                a22Var.f = 4;
                objA = rh0.h(new z12(i3, c22Var3, jsonArray, null));
            } else {
                JsonObject jsonObjectA = ds1.a(jsonArray, 0);
                a22Var.a = null;
                a22Var.b = null;
                a22Var.c = null;
                a22Var.f = 5;
                objA = c22Var3.a(jsonObjectA, g44Var, perAdNativeJavscriptEngineJsContext, (r10) a22Var);
            }
            return objF;
        }
        c22Var = a22Var.a;
        n32.b(objA);
        ja4 ja4Var3 = (ja4) objA;
        if (ja4Var3 instanceof i01) {
            return (i01) ja4Var3;
        }
        ja4Var3.getClass();
        defpackage.g44 g44Var2 = (defpackage.g44) ((q01) ja4Var3).b;
        PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext2 = new PerAdNativeJavscriptEngineJsContext(g44Var2.a(), null);
        defpackage.xg3 xg3Var = c22Var.r;
        a22Var.a = c22Var;
        a22Var.b = g44Var2;
        a22Var.c = perAdNativeJavscriptEngineJsContext2;
        a22Var.f = 2;
        if (xg3Var.a(perAdNativeJavscriptEngineJsContext2, a22Var) != objF) {
            c22Var2 = c22Var;
            perAdNativeJavscriptEngineJsContext = perAdNativeJavscriptEngineJsContext2;
            g44Var = g44Var2;
            i2 i2Var22 = c22Var2.f;
            a22Var.a = c22Var2;
            a22Var.b = g44Var;
            a22Var.c = perAdNativeJavscriptEngineJsContext;
            a22Var.f = 3;
            objA = c22Var2.a(g44Var, i2Var22, (r10) a22Var);
            if (objA != objF) {
            }
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.g44 g44Var, i2 i2Var, r10 r10Var) {
        x12 x12Var;
        JsonArray jsonArrayE;
        if (r10Var instanceof x12) {
            x12Var = (x12) r10Var;
            int i = x12Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                x12Var.c = i - Integer.MIN_VALUE;
            } else {
                x12Var = new x12(this, r10Var);
            }
        }
        Object objA = x12Var.a;
        Object objF = xz0.f();
        int i2 = x12Var.c;
        if (i2 == 0) {
            n32.b(objA);
            JsonObject jsonObject = new JsonObject();
            jsonObject.y("isNonagon", fn.a(true));
            if (Build.VERSION.SDK_INT >= 30) {
                jsonObject.y("skipDeepLinkValidation", fn.a(true));
            }
            JsonObject jsonObject2 = new JsonObject();
            vc1 vc1Var = i2Var.J;
            vc1Var.getClass();
            jsonObject2.x("response", vc1Var.d);
            jsonObject2.x("sdk_params", jsonObject);
            x12Var.c = 1;
            g44Var.getClass();
            String string = jsonObject2.toString();
            string.getClass();
            objA = g44Var.a("google.afma.nativeAds.preProcessJson", string, (r10) x12Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA);
        }
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            return (i01) ja4Var;
        }
        ja4Var.getClass();
        JsonObject jsonObject3 = (JsonObject) ((q01) ja4Var).b;
        if (!ds1.a(jsonObject3, "success", false)) {
            return new m01("Process native ad json failed", kk1.a);
        }
        JsonObject jsonObjectA = ds1.a(jsonObject3, "json", (JsonObject) null);
        if (jsonObjectA != null && (jsonArrayE = ds1.e(jsonObjectA, "ads")) != null) {
            if (jsonArrayE.isEmpty()) {
                return new n01((String) null, 3);
            }
            return new q01(jsonArrayE);
        }
        return new m01("Invalid processed native ad json", kk1.a);
    }
}
