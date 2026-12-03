package ads_mobile_sdk;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.fw3;
import defpackage.jg4;
import defpackage.md4;
import defpackage.ng1;
import defpackage.z94;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class hr implements md4 {
    public final Context b;
    public final jw0 c;
    public final xb0 d;
    public final cb3 e;
    public final mm f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;
    public final ng1 i;
    public JsonObject j;
    public final AtomicReference k;
    public final AtomicReference l;
    public final AtomicReference m;
    public final AtomicReference n;
    public final AtomicBoolean o;
    public boolean p;
    public boolean q;
    public boolean r;

    public hr(Context context, jw0 jw0Var, xb0 xb0Var, cb3 cb3Var, mm mmVar) {
        context.getClass();
        jw0Var.getClass();
        xb0Var.getClass();
        cb3Var.getClass();
        mmVar.getClass();
        this.b = context;
        this.c = jw0Var;
        this.d = xb0Var;
        this.e = cb3Var;
        this.f = mmVar;
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = tg1.b(false, 1, (Object) null);
        va vaVarD = k30.D();
        vaVarD.getClass();
        this.k = new AtomicReference(fw3.a(vaVarD).a());
        i6 i6VarY = hj2.y();
        i6VarY.getClass();
        this.l = new AtomicReference(defpackage.ts3.a(i6VarY).a());
        ft ftVarY = yp2.y();
        ftVarY.getClass();
        this.m = new AtomicReference(jg4.a(ftVarY).a());
        this.n = new AtomicReference(dc1.i());
        this.o = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1 A[Catch: all -> 0x006c, TRY_LEAVE, TryCatch #1 {all -> 0x006c, blocks: (B:37:0x0090, B:39:0x009a, B:41:0x00a4, B:43:0x00b1, B:46:0x00d7, B:50:0x00e6, B:53:0x00f3, B:57:0x0101, B:59:0x0107, B:61:0x010d, B:63:0x0113, B:64:0x0159, B:66:0x015f, B:67:0x017e, B:24:0x0060, B:31:0x0072), top: B:76:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015f A[Catch: all -> 0x006c, LOOP:0: B:64:0x0159->B:66:0x015f, LOOP_END, TryCatch #1 {all -> 0x006c, blocks: (B:37:0x0090, B:39:0x009a, B:41:0x00a4, B:43:0x00b1, B:46:0x00d7, B:50:0x00e6, B:53:0x00f3, B:57:0x0101, B:59:0x0107, B:61:0x010d, B:63:0x0113, B:64:0x0159, B:66:0x015f, B:67:0x017e, B:24:0x0060, B:31:0x0072), top: B:76:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(qb0 qb0Var, r10 r10Var) {
        ar arVar;
        ng1 ng1Var;
        ng1 ng1Var2;
        hr hrVar;
        String str;
        String str2;
        String str3;
        String str4;
        Map mapV;
        if (r10Var instanceof ar) {
            arVar = (ar) r10Var;
            int i = arVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                arVar.f = i - Integer.MIN_VALUE;
            } else {
                arVar = new ar(this, r10Var);
            }
        }
        Object obj = arVar.d;
        Object objF = xz0.f();
        int i2 = arVar.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.i;
            arVar.a = this;
            arVar.b = qb0Var;
            arVar.c = ng1Var;
            arVar.f = 1;
            if (ng1Var.c(null, arVar) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var2 = (ng1) arVar.b;
            hrVar = arVar.a;
            try {
                n32.b(obj);
                qb0 qb0Var2 = (qb0) obj;
                ng1Var = ng1Var2;
                this = hrVar;
                qb0Var = qb0Var2;
                if (qb0Var.x().w() > 0 && qb0Var.y().w() > 0) {
                    mapV = qb0Var.v();
                    mapV.getClass();
                    if (!mapV.isEmpty()) {
                        this.l.set(qb0Var.x());
                        this.m.set(qb0Var.y());
                        this.n.set(qb0Var.v());
                        this.o.set(true);
                        j03 j03Var = j03.a;
                        ng1Var.b(null);
                        return j03Var;
                    }
                }
                str = (String) this.b("test_pattern_matching_flag", cr.a);
                str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                if (str == null) {
                    str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                }
                str3 = (String) this.b("test_preprocessing_flag", dr.a);
                if (str3 == null) {
                    str3 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                }
                str4 = (String) this.b("test_concatenated_signals_flag", br.a);
                if (str4 == null) {
                    str2 = str4;
                }
                if (!es2.f0(str) && !es2.f0(str3) && !es2.f0(str2)) {
                    this.l.set(hj2.a(Base64.decode(str, 0)));
                    this.m.set(yp2.a(Base64.decode(str3, 0)));
                    AtomicReference atomicReference = this.n;
                    Map mapC = ((JsonObject) new Gson().fromJson(str2, JsonObject.class)).C();
                    mapC.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(cc1.e(mapC.size()));
                    for (Object obj2 : mapC.entrySet()) {
                        linkedHashMap.put(((Map.Entry) obj2).getKey(), ((JsonElement) ((Map.Entry) obj2).getValue()).k().r());
                    }
                    atomicReference.set(linkedHashMap);
                    this.o.set(true);
                }
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            } catch (Throwable th) {
                th = th;
                ng1Var2.b(null);
                throw th;
            }
        }
        ng1 ng1Var3 = arVar.c;
        qb0Var = (qb0) arVar.b;
        hr hrVar2 = arVar.a;
        n32.b(obj);
        ng1Var = ng1Var3;
        this = hrVar2;
        if (qb0Var == null) {
            try {
                if (!this.o.get()) {
                }
                ng1Var2 = ng1Var;
                j03 j03Var22 = j03.a;
                ng1Var2.b(null);
                return j03Var22;
            } catch (Throwable th2) {
                th = th2;
                ng1Var2 = ng1Var;
                ng1Var2.b(null);
                throw th;
            }
        }
        if (qb0Var == null) {
            xb0 xb0Var = this.d;
            arVar.a = this;
            arVar.b = ng1Var;
            arVar.c = null;
            arVar.f = 2;
            xb0Var.getClass();
            Object objA = xb0.a(xb0Var, arVar);
            if (objA != objF) {
                hrVar = this;
                ng1Var2 = ng1Var;
                obj = objA;
                qb0 qb0Var22 = (qb0) obj;
                ng1Var = ng1Var2;
                this = hrVar;
                qb0Var = qb0Var22;
            }
            return objF;
        }
        if (qb0Var.x().w() > 0) {
            mapV = qb0Var.v();
            mapV.getClass();
            if (!mapV.isEmpty()) {
            }
        }
        str = (String) this.b("test_pattern_matching_flag", cr.a);
        str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (str == null) {
        }
        str3 = (String) this.b("test_preprocessing_flag", dr.a);
        if (str3 == null) {
        }
        str4 = (String) this.b("test_concatenated_signals_flag", br.a);
        if (str4 == null) {
        }
        if (!es2.f0(str)) {
            this.l.set(hj2.a(Base64.decode(str, 0)));
            this.m.set(yp2.a(Base64.decode(str3, 0)));
            AtomicReference atomicReference2 = this.n;
            Map mapC2 = ((JsonObject) new Gson().fromJson(str2, JsonObject.class)).C();
            mapC2.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(cc1.e(mapC2.size()));
            while (r0.hasNext()) {
            }
            atomicReference2.set(linkedHashMap2);
            this.o.set(true);
        }
        ng1Var2 = ng1Var;
        j03 j03Var222 = j03.a;
        ng1Var2.b(null);
        return j03Var222;
    }

    public final Object b(String str, nm0 nm0Var) {
        str.getClass();
        nm0Var.getClass();
        try {
            JsonObject jsonObject = this.j;
            if (jsonObject == null) {
                vz0.l("flagJson");
                jsonObject = null;
            }
            JsonElement jsonElementE = jsonObject.E(str);
            if (jsonElementE == null) {
                return null;
            }
            return nm0Var.invoke(jsonElementE);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean a(hr hrVar, ActivityManager activityManager, JsonObject jsonObject) {
        hrVar.getClass();
        double dMax = Math.max(1.0d, Math.min(((Number) a(jsonObject, "gads:previous_exit_reason_reset_threshold", Double.valueOf(2.0d), wq.a)).doubleValue(), 10.0d));
        int iMax = Math.max(1, Math.min(Math.max(((int) dMax) * 2, ((Number) a(jsonObject, "gads:previous_exit_reasons_to_scan", 10, yq.a)).intValue()), 20));
        md4.a.getClass();
        JsonObject jsonObject2 = (JsonObject) a(jsonObject, "gads:previous_exit_reason_values", ww0.b, xq.a);
        double dMin = Math.min(1.0d, ((Number) a(jsonObject, "gads:unspecified_exit_reason_value", Double.valueOf(0.25d), zq.a)).doubleValue());
        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(hrVar.b.getPackageName(), 0, iMax);
        historicalProcessExitReasons.getClass();
        Iterator it = historicalProcessExitReasons.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = defpackage.br3.a(it.next());
            if (vz0.a(applicationExitInfoA.getProcessName(), hrVar.b.getPackageName())) {
                ds1 ds1Var = ds1.a;
                double dA = ds1.a(jsonObject2, String.valueOf(applicationExitInfoA.getReason()), dMin);
                d += dA;
                if (dA < 0.0d) {
                    break;
                }
                if (d >= dMax) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Object a(String str, nm0 nm0Var) {
        z94 z94Var;
        str.getClass();
        nm0Var.getClass();
        if (!this.g.get()) {
            f01.b("Flags have not been initialized!", null);
            IllegalStateException illegalStateException = new IllegalStateException("Flags have not been initialized!");
            illegalStateException.printStackTrace();
            bu buVar = au.a;
            if (buVar != bu.b && buVar != bu.c) {
                if (buVar == bu.a && (z94Var = sr3.a) != null) {
                    ((as3) z94Var).a("Flags have not been initialized!", (Throwable) illegalStateException);
                }
            } else {
                throw illegalStateException;
            }
        }
        return b(str, nm0Var);
    }

    public static Object a(JsonObject jsonObject, String str, Object obj, nm0 nm0Var) {
        try {
            JsonElement jsonElementE = jsonObject.E(str);
            jsonElementE.getClass();
            return nm0Var.invoke(jsonElementE);
        } catch (Exception unused) {
            return obj;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d5, code lost:
    
        if (r11 != r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092 A[PHI: r10
      0x0092: PHI (r10v3 ads_mobile_sdk.hr) = (r10v2 ads_mobile_sdk.hr), (r10v11 ads_mobile_sdk.hr) binds: [B:29:0x008f, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2 A[PHI: r10
      0x00a2: PHI (r10v4 ads_mobile_sdk.hr) = (r10v3 ads_mobile_sdk.hr), (r10v12 ads_mobile_sdk.hr) binds: [B:32:0x009f, B:18:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(hr hrVar, r10 r10Var) {
        vq vqVar;
        cb3 cb3Var;
        cb3 cb3Var2;
        Object objA;
        hrVar.getClass();
        if (r10Var instanceof vq) {
            vqVar = (vq) r10Var;
            int i = vqVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                vqVar.d = i - Integer.MIN_VALUE;
            } else {
                vqVar = new vq(hrVar, r10Var);
            }
        }
        Object obj = vqVar.b;
        Object objF = xz0.f();
        int i2 = vqVar.d;
        if (i2 == 0) {
            n32.b(obj);
            hrVar.q = true;
            hrVar.j = new JsonObject();
            jw0 jw0Var = hrVar.c;
            vqVar.a = hrVar;
            vqVar.d = 1;
            if (jw0Var.b(vqVar) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            hrVar = vqVar.a;
            n32.b(obj);
        } else {
            if (i2 == 2) {
                hrVar = vqVar.a;
                n32.b(obj);
                cb3Var = hrVar.e;
                vqVar.a = hrVar;
                vqVar.d = 3;
                cb3Var.getClass();
                if (cb3.b(cb3Var, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, vqVar) != objF) {
                    cb3Var2 = hrVar.e;
                    vqVar.a = hrVar;
                    vqVar.d = 4;
                    cb3Var2.getClass();
                    if (cb3.a(cb3Var2, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, vqVar) != objF) {
                    }
                }
                return objF;
            }
            if (i2 == 3) {
                hrVar = vqVar.a;
                n32.b(obj);
                cb3Var2 = hrVar.e;
                vqVar.a = hrVar;
                vqVar.d = 4;
                cb3Var2.getClass();
                if (cb3.a(cb3Var2, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, vqVar) != objF) {
                    mm mmVar = hrVar.f;
                    vqVar.a = hrVar;
                    vqVar.d = 5;
                    mmVar.getClass();
                    jm jmVarE = jm.E();
                    jmVarE.getClass();
                    objA = ((defpackage.n40) mmVar.a.get()).a(new lm(jmVarE, null), vqVar);
                    if (objA != xz0.f()) {
                    }
                    if (objA != xz0.f()) {
                    }
                }
                return objF;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hrVar = vqVar.a;
                n32.b(obj);
                hrVar.o.set(false);
                xs3.a("Flags were reset because too many sessions have passed without updating flags", null, 6);
                return j03.a;
            }
            hrVar = vqVar.a;
            n32.b(obj);
            mm mmVar2 = hrVar.f;
            vqVar.a = hrVar;
            vqVar.d = 5;
            mmVar2.getClass();
            jm jmVarE2 = jm.E();
            jmVarE2.getClass();
            objA = ((defpackage.n40) mmVar2.a.get()).a(new lm(jmVarE2, null), vqVar);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA != xz0.f()) {
                objA = j03.a;
            }
        }
        xb0 xb0Var = hrVar.d;
        vqVar.a = hrVar;
        vqVar.d = 2;
        if (xb0Var.a(vqVar) != objF) {
            cb3Var = hrVar.e;
            vqVar.a = hrVar;
            vqVar.d = 3;
            cb3Var.getClass();
            if (cb3.b(cb3Var, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, vqVar) != objF) {
            }
        }
        return objF;
    }

    public final void a() {
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("GoogleMobileAds", 0);
        if (vz0.a(b("gads:initialize_webview_before_dagger", er.a), Boolean.TRUE)) {
            sharedPreferences.getClass();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Integer num = (Integer) b("gads:initialize_webview_before_dagger:count", fr.a);
            editorEdit.putInt("early_webview_init_count", num != null ? num.intValue() : 5);
            editorEdit.apply();
            String str = (String) b("gads:initialize_webview_before_dagger:profiles", gr.a);
            if (str == null) {
                str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            if (es2.f0(str)) {
                return;
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.putString("early_webview_init_profiles", str);
            editorEdit2.apply();
            return;
        }
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
        editorEdit3.remove("early_webview_init_count");
        editorEdit3.remove("early_webview_init_profiles");
        editorEdit3.apply();
    }
}
