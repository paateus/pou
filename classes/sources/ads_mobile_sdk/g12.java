package ads_mobile_sdk;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import defpackage.ie4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.z94;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g12 {
    public final Context a;
    public final a20 b;
    public final v42 c;
    public final g52 d;
    public final NativeRequest e;
    public final ex0 f;
    public final z94 g;

    public g12(Context context, a20 a20Var, v42 v42Var, g52 g52Var, NativeRequest nativeRequest, ex0 ex0Var, z94 z94Var) {
        context.getClass();
        a20Var.getClass();
        v42Var.getClass();
        g52Var.getClass();
        nativeRequest.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        this.a = context;
        this.b = a20Var;
        this.c = v42Var;
        this.d = g52Var;
        this.e = nativeRequest;
        this.f = ex0Var;
        this.g = z94Var;
    }

    public final ja4 a(Context context, s02 s02Var, i2 i2Var, JsonObject jsonObject) throws Resources.NotFoundException {
        String strR;
        String strR2;
        String strR3;
        String strR4;
        String strR5;
        String strR6;
        String strA = ds1.a(jsonObject, "extra_response_info", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        if (strA.length() > 0) {
            try {
                s02Var.w = JsonParser.c(strA).i();
            } catch (Exception e) {
                ((as3) this.g).a("Failed to parse extra_response_info", (Throwable) e);
            }
        }
        int iA = ds1.a(jsonObject, "template_id", -1);
        s02Var.a = iA;
        if (iA == 3) {
            s02Var.b = q02.b;
        } else {
            if (iA != 6) {
                return new m01("Invalid native ad template id!");
            }
            s02Var.b = q02.a;
        }
        JsonElement jsonElementE = jsonObject.E("custom_template_id");
        String strR7 = jsonElementE != null ? jsonElementE.r() : null;
        s02Var.c = strR7;
        if (s02Var.b == q02.b && strR7 == null) {
            return new m01("No custom template id for custom template ad response.");
        }
        s02Var.e = Double.valueOf(Double.parseDouble(ds1.a(jsonObject, "rating", "-1.0")));
        JsonElement jsonElementE2 = jsonObject.E("headline");
        String strR8 = jsonElementE2 != null ? jsonElementE2.r() : null;
        if (i2Var.d0) {
            int i = zn3.a;
            strR8 = ie4.a(context) + ": " + strR8;
        }
        if (strR8 != null) {
            s02Var.d.put("headline", strR8);
        }
        JsonElement jsonElementE3 = jsonObject.E("body");
        if (jsonElementE3 != null && (strR6 = jsonElementE3.r()) != null) {
            s02Var.d.put("body", strR6);
        }
        JsonElement jsonElementE4 = jsonObject.E("call_to_action");
        if (jsonElementE4 != null && (strR5 = jsonElementE4.r()) != null) {
            s02Var.d.put("call_to_action", strR5);
        }
        JsonElement jsonElementE5 = jsonObject.E("store");
        if (jsonElementE5 != null && (strR4 = jsonElementE5.r()) != null) {
            s02Var.d.put("store", strR4);
        }
        JsonElement jsonElementE6 = jsonObject.E("price");
        if (jsonElementE6 != null && (strR3 = jsonElementE6.r()) != null) {
            s02Var.d.put("price", strR3);
        }
        JsonElement jsonElementE7 = jsonObject.E("advertiser");
        if (jsonElementE7 != null && (strR2 = jsonElementE7.r()) != null) {
            s02Var.d.put("advertiser", strR2);
        }
        JsonElement jsonElementE8 = jsonObject.E("creative_summary");
        if (jsonElementE8 != null && (strR = jsonElementE8.r()) != null) {
            s02Var.d.put("creative_summary", strR);
        }
        String strA2 = ds1.a(jsonObject, "app_id", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        if (strA2.length() > 0) {
            s02Var.d.put("package_name", strA2);
        }
        s02Var.u = this.e.i();
        return new q01(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(i2 i2Var, JsonObject jsonObject, eo2 eo2Var, r10 r10Var) throws Resources.NotFoundException {
        u02 u02Var;
        s02 s02Var;
        if (r10Var instanceof u02) {
            u02Var = (u02) r10Var;
            int i = u02Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                u02Var.d = i - Integer.MIN_VALUE;
            } else {
                u02Var = new u02(this, r10Var);
            }
        }
        Object obj = u02Var.b;
        Object objF = xz0.f();
        int i2 = u02Var.d;
        try {
            if (i2 == 0) {
                n32.b(obj);
                s02 s02Var2 = new s02();
                ja4 ja4VarA = a(this.a, s02Var2, i2Var, jsonObject);
                if (ja4VarA instanceof i01) {
                    return (i01) ja4VarA;
                }
                ja4VarA.getClass();
                d12 d12Var = new d12(eo2Var, s02Var2, this, jsonObject, null);
                u02Var.a = s02Var2;
                u02Var.d = 1;
                if (p20.e(d12Var, u02Var) == objF) {
                    return objF;
                }
                s02Var = s02Var2;
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                s02Var = u02Var.a;
                n32.b(obj);
            }
            return new q01(s02Var);
        } catch (w01 e) {
            return e.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0072 A[Catch: all -> 0x007e, TryCatch #2 {all -> 0x007e, blocks: (B:31:0x006b, B:33:0x0072, B:35:0x0076, B:37:0x007a, B:40:0x0080, B:42:0x0084, B:44:0x0088, B:46:0x008c, B:47:0x008d, B:48:0x0092, B:49:0x0093, B:50:0x009a, B:51:0x009b, B:52:0x00a2, B:53:0x00a3), top: B:62:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a3 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #2 {all -> 0x007e, blocks: (B:31:0x006b, B:33:0x0072, B:35:0x0076, B:37:0x007a, B:40:0x0080, B:42:0x0084, B:44:0x0088, B:46:0x008c, B:47:0x008d, B:48:0x0092, B:49:0x0093, B:50:0x009a, B:51:0x009b, B:52:0x00a2, B:53:0x00a3), top: B:62:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(i2 i2Var, JsonObject jsonObject, eo2 eo2Var, r10 r10Var) {
        t02 t02Var;
        rr3 rr3VarA;
        CancellationException th;
        rr3 rr3Var;
        rr3 rr3Var2;
        if (r10Var instanceof t02) {
            t02Var = (t02) r10Var;
            int i = t02Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                t02Var.e = i - Integer.MIN_VALUE;
            } else {
                t02Var = new t02(this, r10Var);
            }
        }
        Object obj = t02Var.c;
        Object objF = xz0.f();
        int i2 = t02Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s11 s11Var = s11.CUI_NAME_LOAD_NATIVE_ASSETS;
            WeakHashMap weakHashMap = hs3.a;
            rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                t02Var.a = rr3VarA;
                t02Var.b = rr3VarA;
                t02Var.e = 1;
                Object objB = b(i2Var, jsonObject, eo2Var, t02Var);
                if (objB == objF) {
                    return objF;
                }
                rr3Var2 = rr3VarA;
                obj = objB;
                rr3Var = rr3Var2;
            } catch (Throwable th2) {
                th = th2;
                rr3Var = rr3VarA;
                rr3VarA.b(th);
                if (th instanceof la4) {
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3VarA.a(th);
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
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = t02Var.b;
            rr3Var2 = t02Var.a;
            try {
                n32.b(obj);
            } catch (Throwable th3) {
                th = th3;
                rr3VarA = rr3Var2;
                try {
                    rr3VarA.b(th);
                    if (th instanceof la4) {
                    }
                } finally {
                }
            }
        }
        ja4 ja4Var = (ja4) obj;
        if (ja4Var instanceof i01) {
            xs3.a((i01) ja4Var, false);
        }
        fu.a(rr3Var, (Throwable) null);
        return ja4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(g12 g12Var, s02 s02Var, r31 r31Var, r10 r10Var) {
        e12 e12Var;
        ?? r10;
        ?? r7;
        dw2 e;
        rr3 rr3Var;
        g12Var.getClass();
        if (r10Var instanceof e12) {
            e12Var = (e12) r10Var;
            int i = e12Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                e12Var.e = i - Integer.MIN_VALUE;
            } else {
                e12Var = new e12(g12Var, r10Var);
            }
        }
        Object obj = e12Var.c;
        Object objF = xz0.f();
        int i2 = e12Var.e;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rr3Var = e12Var.b;
                rr3 rr3Var2 = e12Var.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    fu.a(rr3Var, (Throwable) null);
                    return j03Var;
                } catch (dw2 e2) {
                    e = e2;
                    throw new w01(new j01(e, kk1.j, "Immersive video media data timed out."));
                }
            }
            n32.b(obj);
            s11 s11Var = s11.CUI_NAME_LOAD_NATIVE_IMMERSIVE_VIDEO_MEDIA_DATA;
            WeakHashMap weakHashMap = hs3.a;
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                q41 q41VarD = r31Var.d();
                if (q41VarD != null) {
                    try {
                        long jY = g12Var.f.Y();
                        f12 f12Var = new f12(q41VarD, s02Var, null);
                        e12Var.a = rr3VarA;
                        e12Var.b = rr3VarA;
                        e12Var.e = 1;
                        if (fw2.d(jY, f12Var, e12Var) == objF) {
                            return objF;
                        }
                        rr3Var = rr3VarA;
                        j03 j03Var2 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                        return j03Var2;
                    } catch (dw2 e3) {
                        e = e3;
                        throw new w01(new j01(e, kk1.j, "Immersive video media data timed out."));
                    }
                }
                throw new w01(new m01("Video controller is null.", kk1.a));
            } catch (Throwable th) {
                th = th;
                r7 = rr3VarA;
                r10 = rr3VarA;
                try {
                    r10.b(th);
                    if (!(th instanceof la4)) {
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            r10.a(th);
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
        } catch (Throwable th2) {
            th = th2;
            r10 = s02Var;
            r7 = g12Var;
        }
    }
}
