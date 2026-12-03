package ads_mobile_sdk;

import ads_mobile_sdk.yh1;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.webkit.CookieManager;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.common.io.BaseEncoding;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import defpackage.bn3;
import defpackage.d94;
import defpackage.hc4;
import defpackage.ia4;
import defpackage.in3;
import defpackage.ja4;
import defpackage.la4;
import defpackage.md4;
import defpackage.n84;
import defpackage.na4;
import defpackage.ng1;
import defpackage.wc4;
import defpackage.z94;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g30 extends nc1 implements SharedPreferences.OnSharedPreferenceChangeListener, defpackage.wz3 {
    public static final Pattern Q = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);
    public static final JsonObject R;
    public static final JsonObject S;
    public static final Bundle T;
    public JsonObject A;
    public final p02 B;
    public final defpackage.dx C;
    public CookieManager D;
    public SharedPreferences E;
    public final p02 F;
    public final ng1 G;
    public b21 H;
    public boolean I;
    public final ng1 J;
    public fu K;
    public o50 L;
    public final ng1 M;
    public String N;
    public o50 O;
    public long P;
    public final Context c;
    public final o20 d;
    public final defpackage.au3 e;
    public final z94 f;
    public final Gson g;
    public final ex0 h;
    public final o21 i;
    public final n84 j;
    public final bm k;
    public final fi2 l;
    public final ls0 m;
    public final d94 n;
    public final g83 o;
    public final in3 p;
    public final defpackage.kj3 q;
    public final md4 r;
    public final rw0 s;
    public final jw0 t;
    public final xb0 u;
    public final im2 v;
    public final dq0 w;
    public final ng1 x;
    public Bundle y;
    public final ng1 z;

    static {
        JsonObject jsonObject = new JsonObject();
        Boolean bool = Boolean.TRUE;
        jsonObject.y("gad_idless", bool);
        Boolean bool2 = Boolean.FALSE;
        jsonObject.y("has_special_purposes", bool2);
        R = jsonObject;
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.y("gad_idless", bool2);
        jsonObject2.y("has_special_purposes", bool);
        S = jsonObject2;
        T = defpackage.go.a(xx2.a("fake_key", "fake_val"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g30(Context context, o20 o20Var, defpackage.au3 au3Var, z94 z94Var, Gson gson, ex0 ex0Var, o21 o21Var, n84 n84Var, bm bmVar, fi2 fi2Var, ls0 ls0Var, d94 d94Var, g83 g83Var, in3 in3Var, defpackage.vl3 vl3Var, md4 md4Var, rw0 rw0Var, jw0 jw0Var, xb0 xb0Var, im2 im2Var, dq0 dq0Var) {
        super(s11.CUI_NAME_SDKINIT_INIT_CONSENT_STATE, 2);
        context.getClass();
        o20Var.getClass();
        au3Var.getClass();
        z94Var.getClass();
        gson.getClass();
        ex0Var.getClass();
        o21Var.getClass();
        n84Var.getClass();
        bmVar.getClass();
        fi2Var.getClass();
        ls0Var.getClass();
        d94Var.getClass();
        g83Var.getClass();
        in3Var.getClass();
        vl3Var.getClass();
        md4Var.getClass();
        rw0Var.getClass();
        jw0Var.getClass();
        xb0Var.getClass();
        im2Var.getClass();
        dq0Var.getClass();
        this.c = context;
        this.d = o20Var;
        this.e = au3Var;
        this.f = z94Var;
        this.g = gson;
        this.h = ex0Var;
        this.i = o21Var;
        this.j = n84Var;
        this.k = bmVar;
        this.l = fi2Var;
        this.m = ls0Var;
        this.n = d94Var;
        this.o = g83Var;
        this.p = in3Var;
        this.q = vl3Var;
        this.r = md4Var;
        this.s = rw0Var;
        this.t = jw0Var;
        this.u = xb0Var;
        this.v = im2Var;
        this.w = dq0Var;
        this.x = tg1.b(false, 1, (Object) null);
        this.y = T;
        this.z = tg1.b(false, 1, (Object) null);
        this.A = R;
        gl glVarZ = u00.z();
        glVarZ.getClass();
        this.B = new p02(ia4.a(glVarZ).a());
        this.C = j21.b((b21) null, 1, (Object) null);
        this.F = new p02(g());
        this.G = tg1.b(false, 1, (Object) null);
        this.J = tg1.b(false, 1, (Object) null);
        this.M = tg1.b(false, 1, (Object) null);
        this.P = s80.b.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02c5 A[PHI: r1
      0x02c5: PHI (r1v35 ads_mobile_sdk.g30) = (r1v32 ads_mobile_sdk.g30), (r1v36 ads_mobile_sdk.g30) binds: [B:142:0x02c4, B:138:0x02b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(g30 g30Var, boolean z, boolean z2, r10 r10Var) {
        r20 r20Var;
        Bundle bundle;
        boolean z3;
        ng1 ng1Var;
        g30 g30Var2;
        Bundle bundle2;
        ng1 ng1Var2;
        Bundle bundle3;
        ng1 ng1Var3;
        g30 g30Var3;
        boolean z4;
        Bundle bundle4;
        ng1 ng1Var4;
        Bundle bundle5;
        ng1 ng1Var5;
        Bundle bundle6;
        g30 g30Var4;
        g30 g30Var5;
        ng1 ng1Var6;
        g30 g30Var6;
        ng1 ng1Var7;
        g30 g30Var7 = g30Var;
        g30Var7.getClass();
        if (r10Var instanceof r20) {
            r20Var = (r20) r10Var;
            int i = r20Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                r20Var.i = i - Integer.MIN_VALUE;
            } else {
                r20Var = new r20(g30Var7, r10Var);
            }
        }
        Object objV = r20Var.g;
        Object objF = xz0.f();
        switch (r20Var.i) {
            case 0:
                n32.b(objV);
                bundle = new Bundle();
                g83 g83Var = g30Var7.o;
                s11 s11Var = s11.CUI_NAME_CONSENT_STRING_READING;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        try {
                            try {
                                JsonArray jsonArray = (JsonArray) new Gson().fromJson(g30Var7.h.r.g(), JsonArray.class);
                                SharedPreferences sharedPreferences = g30Var7.E;
                                if (sharedPreferences == null) {
                                    vz0.l("sharedPreferences");
                                    sharedPreferences = null;
                                }
                                Map<String, ?> all = sharedPreferences.getAll();
                                Iterator<JsonElement> it = jsonArray.iterator();
                                while (it.hasNext()) {
                                    JsonElement next = it.next();
                                    all.getClass();
                                    next.getClass();
                                    g30Var7.a(all, next, bundle);
                                }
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
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        fu.a(tu2VarA, th2);
                                        throw th3;
                                    }
                                }
                            }
                        } catch (NullPointerException e) {
                            ((as3) g30Var7.f).a("Failure reading consent strings from shared preferences", (Throwable) e);
                        }
                    } catch (JsonSyntaxException e2) {
                        ((as3) g30Var7.f).a("JSON shared preference consent key set parsing failure", e2);
                    }
                    j03 j03Var = j03.a;
                    fu.a(tu2VarA, (Throwable) null);
                } else {
                    rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        try {
                            try {
                                JsonArray jsonArray2 = (JsonArray) new Gson().fromJson(g30Var7.h.r.g(), JsonArray.class);
                                SharedPreferences sharedPreferences2 = g30Var7.E;
                                if (sharedPreferences2 == null) {
                                    vz0.l("sharedPreferences");
                                    sharedPreferences2 = null;
                                }
                                Map<String, ?> all2 = sharedPreferences2.getAll();
                                Iterator<JsonElement> it2 = jsonArray2.iterator();
                                while (it2.hasNext()) {
                                    JsonElement next2 = it2.next();
                                    all2.getClass();
                                    next2.getClass();
                                    g30Var7.a(all2, next2, bundle);
                                }
                            } catch (Throwable th4) {
                                try {
                                    rr3VarA.b(th4);
                                    if (th4 instanceof la4) {
                                        throw th4;
                                    }
                                    if (!(th4 instanceof dw2) && !(th4 instanceof CancellationException)) {
                                        rr3VarA.a(th4);
                                    }
                                    if (th4 instanceof dw2) {
                                        throw new i21((dw2) th4);
                                    }
                                    if (th4 instanceof CancellationException) {
                                        throw new wz0(th4);
                                    }
                                    if (th4 instanceof w01) {
                                        throw th4;
                                    }
                                    throw new b01(th4);
                                } catch (Throwable th5) {
                                    try {
                                        throw th5;
                                    } catch (Throwable th6) {
                                        fu.a(rr3VarA, th5);
                                        throw th6;
                                    }
                                }
                            }
                        } catch (NullPointerException e3) {
                            ((as3) g30Var7.f).a("Failure reading consent strings from shared preferences", (Throwable) e3);
                        }
                    } catch (JsonSyntaxException e4) {
                        ((as3) g30Var7.f).a("JSON shared preference consent key set parsing failure", e4);
                    }
                    j03 j03Var2 = j03.a;
                    fu.a(rr3VarA, (Throwable) null);
                }
                ex0 ex0Var = g30Var7.h;
                if (!ex0Var.w && ex0Var.x <= 0.0d) {
                    ng1 ng1Var8 = g30Var7.x;
                    r20Var.a = g30Var7;
                    r20Var.b = bundle;
                    r20Var.c = ng1Var8;
                    r20Var.i = 8;
                    if (ng1Var8.c(null, r20Var) == objF) {
                        return objF;
                    }
                    ng1Var2 = ng1Var8;
                    bundle3 = bundle;
                    try {
                        g30Var7.y = bundle3;
                        j03 j03Var3 = j03.a;
                        ng1Var2.b(null);
                        r20Var.a = null;
                        r20Var.b = null;
                        r20Var.c = null;
                        r20Var.i = 9;
                        if (g30Var7.b(bundle3, (r10) r20Var) == objF) {
                            return objF;
                        }
                        return j03.a;
                    } finally {
                    }
                }
                if (!z) {
                    ng1Var = g30Var7.x;
                    r20Var.a = g30Var7;
                    r20Var.b = bundle;
                    r20Var.c = ng1Var;
                    r20Var.d = g30Var7;
                    r20Var.e = bundle;
                    z3 = z2;
                    r20Var.f = z3;
                    r20Var.i = 1;
                    if (ng1Var.c(null, r20Var) == objF) {
                        return objF;
                    }
                    g30Var2 = g30Var7;
                    bundle2 = bundle;
                    try {
                        bundle5 = g30Var2.y;
                        ng1Var2.b(null);
                        g30Var7.getClass();
                        if (!a(bundle, bundle5)) {
                            bundle = bundle2;
                            g30Var7 = g30Var2;
                            ng1Var3 = g30Var7.G;
                            r20Var.a = g30Var7;
                            r20Var.b = bundle;
                            r20Var.c = ng1Var3;
                            r20Var.d = null;
                            r20Var.e = null;
                            r20Var.f = z3;
                            r20Var.i = 2;
                            if (ng1Var3.c(null, r20Var) != objF) {
                                return objF;
                            }
                            g30Var3 = g30Var7;
                            z4 = z3;
                            bundle4 = bundle;
                            ng1Var4 = ng1Var3;
                            try {
                                g30Var3.I = true;
                                j03 j03Var4 = j03.a;
                                ng1Var2.b(null);
                                ng1Var5 = g30Var3.x;
                                r20Var.a = g30Var3;
                                r20Var.b = bundle4;
                                r20Var.c = ng1Var5;
                                r20Var.f = z4;
                                r20Var.i = 3;
                                if (ng1Var5.c(null, r20Var) != objF) {
                                    return objF;
                                }
                                bundle6 = bundle4;
                                g30Var4 = g30Var3;
                                try {
                                    g30Var4.y = bundle6;
                                    j03 j03Var5 = j03.a;
                                    if (z4) {
                                        g30Var5 = g30Var4;
                                        ng1Var6 = g30Var5.G;
                                        r20Var.a = g30Var5;
                                        r20Var.b = ng1Var6;
                                        r20Var.c = null;
                                        r20Var.i = 7;
                                        if (ng1Var6.c(null, r20Var) == objF) {
                                        }
                                    } else {
                                        wc4 wc4Var = g30Var4.h.r;
                                        wc4Var.getClass();
                                        if (((Boolean) wc4Var.a("gads:enable_full_consent_fallback_check", Boolean.TRUE, yr.b)).booleanValue()) {
                                            r20Var.a = g30Var4;
                                            r20Var.b = null;
                                            r20Var.c = null;
                                            r20Var.i = 4;
                                            objV = g30Var4.v(r20Var);
                                            if (objV == objF) {
                                                return objF;
                                            }
                                            g30Var5 = g30Var4;
                                            if (((Boolean) objV).booleanValue()) {
                                                r20Var.a = g30Var5;
                                                r20Var.b = null;
                                                r20Var.c = null;
                                                r20Var.i = 6;
                                                if (g30Var5.N(r20Var) == objF) {
                                                    return objF;
                                                }
                                            } else {
                                                r20Var.a = g30Var5;
                                                r20Var.i = 5;
                                                if (g30Var5.O(r20Var) == objF) {
                                                    return objF;
                                                }
                                            }
                                            ng1Var6 = g30Var5.G;
                                            r20Var.a = g30Var5;
                                            r20Var.b = ng1Var6;
                                            r20Var.c = null;
                                            r20Var.i = 7;
                                            if (ng1Var6.c(null, r20Var) == objF) {
                                                return objF;
                                            }
                                            g30Var6 = g30Var5;
                                            ng1Var7 = ng1Var6;
                                            try {
                                                o20 o20Var = g30Var6.d;
                                                s20 s20Var = new s20(g30Var6, null);
                                                sb0 sb0Var = sb0.a;
                                                o20Var.getClass();
                                                sb0Var.getClass();
                                                g30Var6.H = zn.d(o20Var, sb0Var, (s20) null, new ws3(s20Var, null), 2, (Object) null);
                                                j03 j03Var6 = j03.a;
                                            } finally {
                                            }
                                        } else {
                                            g30Var5 = g30Var4;
                                            r20Var.a = g30Var5;
                                            r20Var.b = null;
                                            r20Var.c = null;
                                            r20Var.i = 6;
                                            if (g30Var5.N(r20Var) == objF) {
                                            }
                                            ng1Var6 = g30Var5.G;
                                            r20Var.a = g30Var5;
                                            r20Var.b = ng1Var6;
                                            r20Var.c = null;
                                            r20Var.i = 7;
                                            if (ng1Var6.c(null, r20Var) == objF) {
                                            }
                                        }
                                    }
                                } finally {
                                }
                            } finally {
                            }
                        }
                        return j03.a;
                    } finally {
                    }
                }
                z3 = z2;
                ng1Var3 = g30Var7.G;
                r20Var.a = g30Var7;
                r20Var.b = bundle;
                r20Var.c = ng1Var3;
                r20Var.d = null;
                r20Var.e = null;
                r20Var.f = z3;
                r20Var.i = 2;
                if (ng1Var3.c(null, r20Var) != objF) {
                }
                break;
            case 1:
                boolean z5 = r20Var.f;
                bundle = r20Var.e;
                g30 g30Var8 = r20Var.d;
                ng1Var = r20Var.c;
                bundle2 = (Bundle) r20Var.b;
                g30Var2 = r20Var.a;
                n32.b(objV);
                z3 = z5;
                g30Var7 = g30Var8;
                bundle5 = g30Var2.y;
                ng1Var2.b(null);
                g30Var7.getClass();
                if (!a(bundle, bundle5)) {
                }
                return j03.a;
            case 2:
                z4 = r20Var.f;
                ng1Var4 = r20Var.c;
                bundle4 = (Bundle) r20Var.b;
                g30Var3 = r20Var.a;
                n32.b(objV);
                g30Var3.I = true;
                j03 j03Var42 = j03.a;
                ng1Var2.b(null);
                ng1Var5 = g30Var3.x;
                r20Var.a = g30Var3;
                r20Var.b = bundle4;
                r20Var.c = ng1Var5;
                r20Var.f = z4;
                r20Var.i = 3;
                if (ng1Var5.c(null, r20Var) != objF) {
                }
                break;
            case 3:
                z4 = r20Var.f;
                ng1Var5 = r20Var.c;
                bundle6 = (Bundle) r20Var.b;
                g30Var4 = r20Var.a;
                n32.b(objV);
                g30Var4.y = bundle6;
                j03 j03Var52 = j03.a;
                if (z4) {
                }
                break;
            case 4:
                g30Var5 = r20Var.a;
                n32.b(objV);
                if (((Boolean) objV).booleanValue()) {
                }
                ng1Var6 = g30Var5.G;
                r20Var.a = g30Var5;
                r20Var.b = ng1Var6;
                r20Var.c = null;
                r20Var.i = 7;
                if (ng1Var6.c(null, r20Var) == objF) {
                }
                break;
            case 5:
            case 6:
                g30Var5 = r20Var.a;
                n32.b(objV);
                ng1Var6 = g30Var5.G;
                r20Var.a = g30Var5;
                r20Var.b = ng1Var6;
                r20Var.c = null;
                r20Var.i = 7;
                if (ng1Var6.c(null, r20Var) == objF) {
                }
                break;
            case 7:
                ng1Var7 = (ng1) r20Var.b;
                g30Var6 = r20Var.a;
                n32.b(objV);
                o20 o20Var2 = g30Var6.d;
                s20 s20Var2 = new s20(g30Var6, null);
                sb0 sb0Var2 = sb0.a;
                o20Var2.getClass();
                sb0Var2.getClass();
                g30Var6.H = zn.d(o20Var2, sb0Var2, (s20) null, new ws3(s20Var2, null), 2, (Object) null);
                j03 j03Var62 = j03.a;
                return j03.a;
            case 8:
                ng1 ng1Var9 = r20Var.c;
                Bundle bundle7 = (Bundle) r20Var.b;
                g30 g30Var9 = r20Var.a;
                n32.b(objV);
                bundle3 = bundle7;
                ng1Var2 = ng1Var9;
                g30Var7 = g30Var9;
                g30Var7.y = bundle3;
                j03 j03Var32 = j03.a;
                ng1Var2.b(null);
                r20Var.a = null;
                r20Var.b = null;
                r20Var.c = null;
                r20Var.i = 9;
                if (g30Var7.b(bundle3, (r10) r20Var) == objF) {
                }
                return j03.a;
            case 9:
                n32.b(objV);
                return j03.a;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object c(g30 g30Var, r10 r10Var) {
        s10 s10Var;
        ng1 ng1Var;
        if (r10Var instanceof s10) {
            s10Var = (s10) r10Var;
            int i = s10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                s10Var.e = i - Integer.MIN_VALUE;
            } else {
                s10Var = new s10(g30Var, r10Var);
            }
        }
        Object obj = s10Var.c;
        Object objF = xz0.f();
        int i2 = s10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = g30Var.z;
            s10Var.a = g30Var;
            s10Var.b = ng1Var;
            s10Var.e = 1;
            if (ng1Var.c(null, s10Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = s10Var.b;
            g30 g30Var2 = s10Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            g30Var = g30Var2;
        }
        try {
            return g30Var.A;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object d(g30 g30Var, r10 r10Var) {
        t10 t10Var;
        ng1 ng1Var;
        if (r10Var instanceof t10) {
            t10Var = (t10) r10Var;
            int i = t10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                t10Var.e = i - Integer.MIN_VALUE;
            } else {
                t10Var = new t10(g30Var, r10Var);
            }
        }
        Object obj = t10Var.c;
        Object objF = xz0.f();
        int i2 = t10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = g30Var.x;
            t10Var.a = g30Var;
            t10Var.b = ng1Var;
            t10Var.e = 1;
            if (ng1Var.c(null, t10Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = t10Var.b;
            g30 g30Var2 = t10Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            g30Var = g30Var2;
        }
        try {
            return g30Var.y;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object e(g30 g30Var, r10 r10Var) {
        u10 u10Var;
        ng1 ng1Var;
        g30 g30Var2;
        Gson gson;
        Gson gson2;
        if (r10Var instanceof u10) {
            u10Var = (u10) r10Var;
            int i = u10Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                u10Var.g = i - Integer.MIN_VALUE;
            } else {
                u10Var = new u10(g30Var, r10Var);
            }
        }
        Object obj = u10Var.e;
        Object objF = xz0.f();
        int i2 = u10Var.g;
        if (i2 == 0) {
            n32.b(obj);
            Gson gson3 = g30Var.g;
            ng1Var = g30Var.x;
            u10Var.a = g30Var;
            u10Var.b = ng1Var;
            u10Var.c = gson3;
            u10Var.d = gson3;
            u10Var.g = 1;
            if (ng1Var.c(null, u10Var) == objF) {
                return objF;
            }
            g30Var2 = g30Var;
            gson = gson3;
            gson2 = gson;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gson = u10Var.d;
            gson2 = u10Var.c;
            ng1Var = u10Var.b;
            g30Var2 = u10Var.a;
            n32.b(obj);
        }
        try {
            Bundle bundle = g30Var2.y;
            ng1Var.b(null);
            return gson2.fromJson(gson.toJson(bundle), JsonObject.class);
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0175, code lost:
    
        if (r8 != r1) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1 A[PHI: r6 r9
      0x00c1: PHI (r6v4 ads_mobile_sdk.g30) = (r6v2 ads_mobile_sdk.g30), (r6v5 ads_mobile_sdk.g30) binds: [B:23:0x00bd, B:16:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x00c1: PHI (r9v8 java.lang.Object) = (r9v7 java.lang.Object), (r9v1 java.lang.Object) binds: [B:23:0x00bd, B:16:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014c A[PHI: r2 r3 r8
      0x014c: PHI (r2v17 ads_mobile_sdk.k30) = (r2v14 ads_mobile_sdk.k30), (r2v20 ads_mobile_sdk.k30) binds: [B:49:0x0149, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x014c: PHI (r3v5 ads_mobile_sdk.g30) = (r3v3 ads_mobile_sdk.g30), (r3v6 ads_mobile_sdk.g30) binds: [B:49:0x0149, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x014c: PHI (r8v21 ads_mobile_sdk.qb0) = (r8v18 ads_mobile_sdk.qb0), (r8v26 ads_mobile_sdk.qb0) binds: [B:49:0x0149, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object f(g30 g30Var, r10 r10Var) {
        v10 v10Var;
        Object obj;
        String str;
        g30 g30Var2;
        rw0 rw0Var;
        ja4 ja4Var;
        JsonObject jsonObject;
        ma1 ma1Var;
        JsonObject jsonObject2;
        k30 k30VarA;
        k30 k30Var;
        qb0 qb0Var;
        g30 g30Var3;
        xb0 xb0Var;
        Object objA;
        if (r10Var instanceof v10) {
            v10Var = (v10) r10Var;
            int i = v10Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                v10Var.g = i - Integer.MIN_VALUE;
            } else {
                v10Var = new v10(g30Var, r10Var);
            }
        }
        Object objA2 = v10Var.e;
        Object objF = xz0.f();
        switch (v10Var.g) {
            case 0:
                n32.b(objA2);
                obj = g30Var.e;
                rw0 rw0Var2 = g30Var.s;
                v10Var.a = g30Var;
                v10Var.b = obj;
                str = "google.afma.sdkConstants.getEcoConfiguration";
                v10Var.c = "google.afma.sdkConstants.getEcoConfiguration";
                v10Var.d = rw0Var2;
                v10Var.g = 1;
                Object objE = e(g30Var, v10Var);
                if (objE != objF) {
                    g30Var2 = g30Var;
                    rw0Var = rw0Var2;
                    objA2 = objE;
                    objA2.getClass();
                    JsonObject jsonObjectA = rw0Var.a((JsonObject) objA2);
                    v10Var.a = g30Var2;
                    v10Var.b = null;
                    v10Var.c = null;
                    v10Var.d = null;
                    v10Var.g = 2;
                    obj.getClass();
                    String string = jsonObjectA.toString();
                    string.getClass();
                    objA2 = ((rp0) obj).a(str, string, (r10) v10Var);
                    if (objA2 != objF) {
                        ja4Var = (ja4) objA2;
                        if (!(ja4Var instanceof i01)) {
                            return (i01) ja4Var;
                        }
                        ja4Var.getClass();
                        jsonObject = (JsonObject) ((q01) ja4Var).b;
                        ma1Var = ma1.a;
                        v10Var.a = g30Var2;
                        v10Var.b = jsonObject;
                        v10Var.c = ma1Var;
                        v10Var.d = jsonObject;
                        v10Var.g = 3;
                        g30Var2.getClass();
                        objA2 = e(g30Var2, v10Var);
                        if (objA2 != objF) {
                            jsonObject2 = jsonObject;
                            objA2.getClass();
                            ma1Var.getClass();
                            k30VarA = ma1.a(jsonObject, (JsonObject) objA2);
                            if (k30VarA == null) {
                                qb0 qb0VarD = ma1.d(jsonObject2);
                                if (qb0VarD != null) {
                                    jw0 jw0Var = g30Var2.t;
                                    v10Var.a = g30Var2;
                                    v10Var.b = k30VarA;
                                    v10Var.c = qb0VarD;
                                    v10Var.d = null;
                                    v10Var.g = 4;
                                    jw0Var.getClass();
                                    Object objA3 = jw0.a(jw0Var, k30VarA, null, true, v10Var);
                                    if (objA3 != xz0.f()) {
                                        objA3 = j03.a;
                                    }
                                    if (objA3 != objF) {
                                        k30Var = k30VarA;
                                        qb0Var = qb0VarD;
                                        g30Var3 = g30Var2;
                                        xb0Var = g30Var3.u;
                                        v10Var.a = g30Var3;
                                        v10Var.b = k30Var;
                                        v10Var.c = qb0Var;
                                        v10Var.g = 5;
                                        xb0Var.getClass();
                                        if (xb0.a(xb0Var, qb0Var, v10Var) != objF) {
                                            hr hrVar = (hr) g30Var3.r;
                                            hrVar.getClass();
                                            k30Var.getClass();
                                            hrVar.k.set(k30Var);
                                            md4 md4Var = g30Var3.r;
                                            v10Var.a = null;
                                            v10Var.b = null;
                                            v10Var.c = null;
                                            v10Var.g = 6;
                                            objA = ((hr) md4Var).a(qb0Var, (r10) v10Var);
                                            if (objA != xz0.f()) {
                                                objA = j03.a;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    return new m01("Error parsing csrb data from getEcoConfiguration result. ", kk1.a);
                                }
                            } else {
                                return new m01("Error parsing consent state from getEcoConfiguration result. ", kk1.a);
                            }
                        }
                    }
                }
                return objF;
            case 1:
                rw0Var = (rw0) v10Var.d;
                str = (String) v10Var.c;
                obj = (defpackage.au3) v10Var.b;
                g30Var2 = v10Var.a;
                n32.b(objA2);
                objA2.getClass();
                JsonObject jsonObjectA2 = rw0Var.a((JsonObject) objA2);
                v10Var.a = g30Var2;
                v10Var.b = null;
                v10Var.c = null;
                v10Var.d = null;
                v10Var.g = 2;
                obj.getClass();
                String string2 = jsonObjectA2.toString();
                string2.getClass();
                objA2 = ((rp0) obj).a(str, string2, (r10) v10Var);
                if (objA2 != objF) {
                }
                return objF;
            case 2:
                g30 g30Var4 = v10Var.a;
                n32.b(objA2);
                g30Var2 = g30Var4;
                ja4Var = (ja4) objA2;
                if (!(ja4Var instanceof i01)) {
                }
                break;
            case 3:
                jsonObject = (JsonObject) v10Var.d;
                ma1Var = (ma1) v10Var.c;
                jsonObject2 = (JsonObject) v10Var.b;
                g30Var2 = v10Var.a;
                n32.b(objA2);
                objA2.getClass();
                ma1Var.getClass();
                k30VarA = ma1.a(jsonObject, (JsonObject) objA2);
                if (k30VarA == null) {
                }
                break;
            case 4:
                qb0Var = (qb0) v10Var.c;
                k30Var = (k30) v10Var.b;
                g30Var3 = v10Var.a;
                n32.b(objA2);
                xb0Var = g30Var3.u;
                v10Var.a = g30Var3;
                v10Var.b = k30Var;
                v10Var.c = qb0Var;
                v10Var.g = 5;
                xb0Var.getClass();
                if (xb0.a(xb0Var, qb0Var, v10Var) != objF) {
                }
                return objF;
            case 5:
                qb0Var = (qb0) v10Var.c;
                k30Var = (k30) v10Var.b;
                g30Var3 = v10Var.a;
                n32.b(objA2);
                hr hrVar2 = (hr) g30Var3.r;
                hrVar2.getClass();
                k30Var.getClass();
                hrVar2.k.set(k30Var);
                md4 md4Var2 = g30Var3.r;
                v10Var.a = null;
                v10Var.b = null;
                v10Var.c = null;
                v10Var.g = 6;
                objA = ((hr) md4Var2).a(qb0Var, (r10) v10Var);
                if (objA != xz0.f()) {
                }
                break;
            case 6:
                n32.b(objA2);
                return new q01(j03.a);
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        if (r8 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object g(g30 g30Var, r10 r10Var) {
        w10 w10Var;
        g30 g30Var2;
        s00 s00Var;
        if (r10Var instanceof w10) {
            w10Var = (w10) r10Var;
            int i = w10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                w10Var.e = i - Integer.MIN_VALUE;
            } else {
                w10Var = new w10(g30Var, r10Var);
            }
        }
        Object objC = w10Var.c;
        Object objF = xz0.f();
        int i2 = w10Var.e;
        if (i2 == 0) {
            n32.b(objC);
            s00 s00Var2 = s00.API_READ_EOID;
            p02 p02Var = g30Var.B;
            w10Var.a = g30Var;
            w10Var.b = s00Var2;
            w10Var.e = 1;
            Object objA = p02Var.a(w10Var);
            if (objA != objF) {
                g30Var2 = g30Var;
                s00Var = s00Var2;
                objC = objA;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objC);
                return (xp0) objC;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        s00Var = w10Var.b;
        g30Var2 = w10Var.a;
        n32.b(objC);
        if (!((u00) objC).w().contains(s00Var)) {
            return null;
        }
        dq0 dq0Var = g30Var2.w;
        w10Var.a = null;
        w10Var.b = null;
        w10Var.e = 2;
        dq0Var.getClass();
        objC = dq0.c(dq0Var, w10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        if (r8 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object h(g30 g30Var, r10 r10Var) {
        c20 c20Var;
        g30 g30Var2;
        s00 s00Var;
        if (r10Var instanceof c20) {
            c20Var = (c20) r10Var;
            int i = c20Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20Var.e = i - Integer.MIN_VALUE;
            } else {
                c20Var = new c20(g30Var, r10Var);
            }
        }
        Object objC = c20Var.c;
        Object objF = xz0.f();
        int i2 = c20Var.e;
        if (i2 == 0) {
            n32.b(objC);
            s00 s00Var2 = s00.API_READ_PERSISTENT_SDK_CORE_DATA;
            p02 p02Var = g30Var.B;
            c20Var.a = g30Var;
            c20Var.b = s00Var2;
            c20Var.e = 1;
            Object objA = p02Var.a(c20Var);
            if (objA != objF) {
                g30Var2 = g30Var;
                s00Var = s00Var2;
                objC = objA;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objC);
                return (Map) objC;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        s00Var = c20Var.b;
        g30Var2 = c20Var.a;
        n32.b(objC);
        if (!((u00) objC).w().contains(s00Var)) {
            return null;
        }
        jw0 jw0Var = g30Var2.t;
        c20Var.a = null;
        c20Var.b = null;
        c20Var.e = 2;
        jw0Var.getClass();
        objC = jw0.c(jw0Var, c20Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:13:0x0031, B:31:0x008f, B:33:0x0095), top: B:71:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af A[Catch: all -> 0x00bb, TryCatch #3 {all -> 0x00bb, blocks: (B:39:0x00a8, B:41:0x00af, B:43:0x00b3, B:45:0x00b7, B:48:0x00bd, B:50:0x00c1, B:52:0x00c5, B:54:0x00c9, B:55:0x00ca, B:56:0x00cf, B:57:0x00d0, B:58:0x00d7, B:59:0x00d8, B:60:0x00df, B:61:0x00e0), top: B:73:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e0 A[Catch: all -> 0x00bb, TRY_LEAVE, TryCatch #3 {all -> 0x00bb, blocks: (B:39:0x00a8, B:41:0x00af, B:43:0x00b3, B:45:0x00b7, B:48:0x00bd, B:50:0x00c1, B:52:0x00c5, B:54:0x00c9, B:55:0x00ca, B:56:0x00cf, B:57:0x00d0, B:58:0x00d7, B:59:0x00d8, B:60:0x00df, B:61:0x00e0), top: B:73:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object j(g30 g30Var, r10 r10Var) {
        e20 e20Var;
        g30 g30Var2;
        s00 s00Var;
        CancellationException cancellationException;
        rr3 rr3Var;
        rr3 rr3Var2;
        rr3 rr3Var3;
        ?? r7;
        ja4 ja4Var;
        if (r10Var instanceof e20) {
            e20Var = (e20) r10Var;
            int i = e20Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                e20Var.e = i - Integer.MIN_VALUE;
            } else {
                e20Var = new e20(g30Var, r10Var);
            }
        }
        Object objA = e20Var.c;
        Object objF = xz0.f();
        int i2 = e20Var.e;
        if (i2 == 0) {
            n32.b(objA);
            s00 s00Var2 = s00.API_READ_TRUSTLESS_TOKEN;
            p02 p02Var = g30Var.B;
            e20Var.a = g30Var;
            e20Var.b = s00Var2;
            e20Var.e = 1;
            Object objA2 = p02Var.a(e20Var);
            if (objA2 != objF) {
                g30Var2 = g30Var;
                s00Var = s00Var2;
                objA = objA2;
            }
            return objF;
        }
        if (i2 == 1) {
            s00Var = (s00) e20Var.b;
            g30Var2 = (g30) e20Var.a;
            n32.b(objA);
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r7 = (Closeable) e20Var.b;
            rr3Var2 = (rr3) e20Var.a;
            try {
                n32.b(objA);
                r7 = r7;
                ja4Var = (ja4) objA;
                if (ja4Var instanceof i01) {
                    xs3.a((i01) ja4Var, false);
                }
                fu.a((Closeable) r7, (Throwable) null);
                return ja4Var;
            } catch (Throwable th) {
                rr3Var = r7;
                rr3Var3 = rr3Var2;
                cancellationException = th;
                try {
                    rr3Var3.b(cancellationException);
                    if (!(cancellationException instanceof la4)) {
                    }
                } finally {
                }
            }
        }
        if (!((u00) objA).w().contains(s00Var)) {
            return null;
        }
        s11 s11Var = s11.CUI_NAME_GET_TRUSTLESS_TOKEN;
        WeakHashMap weakHashMap = hs3.a;
        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
        try {
            wt3 wt3Var = (wt3) g30Var2.q.get();
            e20Var.a = rr3VarA;
            e20Var.b = rr3VarA;
            e20Var.e = 2;
            objA = wt3Var.a((r10) e20Var);
            if (objA != objF) {
                rr3Var2 = rr3VarA;
                r7 = rr3VarA;
                ja4Var = (ja4) objA;
                if (ja4Var instanceof i01) {
                }
                fu.a((Closeable) r7, (Throwable) null);
                return ja4Var;
            }
            return objF;
        } catch (Throwable th2) {
            cancellationException = th2;
            rr3Var = rr3VarA;
            rr3Var3 = rr3VarA;
            rr3Var3.b(cancellationException);
            if (!(cancellationException instanceof la4)) {
                throw cancellationException;
            }
            if (!(cancellationException instanceof dw2) && !(cancellationException instanceof CancellationException)) {
                rr3Var3.a(cancellationException);
            }
            if (cancellationException instanceof dw2) {
                throw new i21((dw2) cancellationException);
            }
            if (cancellationException instanceof CancellationException) {
                throw new wz0(cancellationException);
            }
            if (cancellationException instanceof w01) {
                throw cancellationException;
            }
            throw new b01(cancellationException);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        if (r14.c(null, r0) == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0138, code lost:
    
        if (r15 == r1) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object k(g30 g30Var, r10 r10Var) {
        f20 f20Var;
        g30 g30Var2;
        s00 s00Var;
        ax axVarB;
        ng1 ng1Var;
        if (r10Var instanceof f20) {
            f20Var = (f20) r10Var;
            int i = f20Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                f20Var.e = i - Integer.MIN_VALUE;
            } else {
                f20Var = new f20(g30Var, r10Var);
            }
        }
        Object objG = f20Var.c;
        Object objF = xz0.f();
        int i2 = f20Var.e;
        if (i2 == 0) {
            n32.b(objG);
            s00 s00Var2 = s00.API_READ_TRUSTLESS_TOKEN;
            p02 p02Var = g30Var.B;
            f20Var.a = g30Var;
            f20Var.b = s00Var2;
            f20Var.e = 1;
            Object objA = p02Var.a(f20Var);
            if (objA != objF) {
                g30Var2 = g30Var;
                s00Var = s00Var2;
                objG = objA;
            }
            return objF;
        }
        if (i2 == 1) {
            s00Var = (s00) f20Var.b;
            g30Var2 = f20Var.a;
            n32.b(objG);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(objG);
                    return (ja4) objG;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = (ng1) f20Var.b;
            g30Var2 = f20Var.a;
            n32.b(objG);
            try {
                wc4 wc4Var = g30Var2.h.r;
                wc4Var.getClass();
                if (((Boolean) wc4Var.a("gads:trustless_token_collection:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                    if (g30Var2.N != null) {
                        a aVar = s80.b;
                        g30Var2.n.getClass();
                        long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                        long j = g30Var2.P;
                        ex0 ex0Var = g30Var2.h;
                        ex0Var.getClass();
                        if (s80.o(jT, s80.O(j, ((s80) ex0Var.a("gads:trustless_token_expiration_secs", s80.k(u80.s(AdSize.MEDIUM_RECTANGLE_WIDTH, defpackage.w80.e)), yr.l)).W())) < 0) {
                            String str = g30Var2.N;
                            str.getClass();
                            axVarB = cx.b(new q01(str));
                        }
                    }
                    o50 o50Var = g30Var2.O;
                    if (o50Var == null || !o50Var.isActive()) {
                        o20 o20Var = g30Var2.d;
                        g20 g20Var = new g20(g30Var2, null);
                        sb0 sb0Var = sb0.a;
                        o20Var.getClass();
                        sb0Var.getClass();
                        axVarB = zn.b(o20Var, sb0Var, (s20) null, new vs3(g20Var, null), 2, (Object) null);
                        g30Var2.O = axVarB;
                        ng1Var.b(null);
                        if (axVarB == null) {
                            return null;
                        }
                        f20Var.a = null;
                        f20Var.b = null;
                        f20Var.e = 3;
                        objG = axVarB.G(f20Var);
                    } else {
                        axVarB = g30Var2.O;
                    }
                } else {
                    axVarB = cx.b(new q01(null));
                }
                ng1Var.b(null);
                if (axVarB == null) {
                }
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        if (((u00) objG).w().contains(s00Var)) {
            ng1Var = g30Var2.M;
            f20Var.a = g30Var2;
            f20Var.b = ng1Var;
            f20Var.e = 2;
        } else {
            axVarB = null;
            if (axVarB == null) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object l(g30 g30Var, r10 r10Var) {
        h20 h20Var;
        s00 s00Var;
        Object objA;
        g30 g30Var2 = g30Var;
        if (r10Var instanceof h20) {
            h20Var = (h20) r10Var;
            int i = h20Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                h20Var.e = i - Integer.MIN_VALUE;
            } else {
                h20Var = new h20(g30Var2, r10Var);
            }
        }
        Object obj = h20Var.c;
        Object objF = xz0.f();
        int i2 = h20Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00Var = s00.API_GET_WEBVIEW_COOKIE;
            p02 p02Var = g30Var2.B;
            h20Var.a = g30Var2;
            h20Var.b = s00Var;
            h20Var.e = 1;
            objA = p02Var.a(h20Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00 s00Var2 = h20Var.b;
            g30 g30Var3 = h20Var.a;
            n32.b(obj);
            s00Var = s00Var2;
            g30Var2 = g30Var3;
            objA = obj;
        }
        if (((u00) objA).w().contains(s00Var)) {
            CookieManager cookieManager = g30Var2.D;
            String cookie = cookieManager != null ? cookieManager.getCookie(g30Var2.h.Q0()) : null;
            if (cookie != null && cookie.length() != 0) {
                Matcher matcher = Q.matcher(cookie);
                ArrayList arrayList = new ArrayList();
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (strGroup != null && (as2.J(strGroup, "id=", true) || as2.J(strGroup, "ide=", true))) {
                        arrayList.add(strGroup);
                    }
                }
                return bw.c0(arrayList, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object m(g30 g30Var, r10 r10Var) {
        k20 k20Var;
        if (r10Var instanceof k20) {
            k20Var = (k20) r10Var;
            int i = k20Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                k20Var.c = i - Integer.MIN_VALUE;
            } else {
                k20Var = new k20(g30Var, r10Var);
            }
        }
        Object objA = k20Var.a;
        Object objF = xz0.f();
        int i2 = k20Var.c;
        if (i2 == 0) {
            n32.b(objA);
            p02 p02Var = g30Var.B;
            k20Var.c = 1;
            objA = p02Var.a(k20Var);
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
        return fn.a(((u00) objA).w().contains(s00.API_READ_TRUSTLESS_TOKEN));
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a3, code lost:
    
        if (a(r13, false, (r10) r0, 3) != r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object n(g30 g30Var, r10 r10Var) {
        u20 u20Var;
        if (r10Var instanceof u20) {
            u20Var = (u20) r10Var;
            int i = u20Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                u20Var.d = i - Integer.MIN_VALUE;
            } else {
                u20Var = new u20(g30Var, r10Var);
            }
        }
        Object obj = u20Var.b;
        Object objF = xz0.f();
        int i2 = u20Var.d;
        if (i2 == 0) {
            n32.b(obj);
            o20 o20Var = g30Var.d;
            v20 v20Var = new v20(g30Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(v20Var, null), 2, (Object) null);
            p02 p02Var = g30Var.B;
            u00 u00VarI = g30Var.i();
            u20Var.a = g30Var;
            u20Var.d = 1;
            if (p02Var.a(u00VarI, u20Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            g30Var = u20Var.a;
            n32.b(obj);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                g30Var = u20Var.a;
                n32.b(obj);
                g30Var.C.a();
                SharedPreferences sharedPreferences = g30Var.E;
                if (sharedPreferences == null) {
                    vz0.l("sharedPreferences");
                    sharedPreferences = null;
                }
                sharedPreferences.registerOnSharedPreferenceChangeListener(g30Var);
                o20 o20Var2 = g30Var.d;
                w20 w20Var = new w20(g30Var, null);
                sb0 sb0Var2 = sb0.a;
                o20Var2.getClass();
                sb0Var2.getClass();
                zn.d(o20Var2, sb0Var2, (s20) null, new ws3(w20Var, null), 2, (Object) null);
                wc4 wc4Var = g30Var.h.r;
                wc4Var.getClass();
                Boolean bool = Boolean.TRUE;
                ir irVar = yr.b;
                if (((Boolean) wc4Var.a("gads:trustless_token_collection:enabled", bool, irVar)).booleanValue()) {
                    wc4 wc4Var2 = g30Var.h.r;
                    wc4Var2.getClass();
                    if (!((Boolean) wc4Var2.a("gads:trustless_token_caching_in_signal_source_enabled", Boolean.FALSE, irVar)).booleanValue()) {
                        o20 o20Var3 = g30Var.d;
                        x20 x20Var = new x20(g30Var, null);
                        o20Var3.getClass();
                        sb0Var2.getClass();
                        zn.d(o20Var3, sb0Var2, (s20) null, new ws3(x20Var, null), 2, (Object) null);
                    }
                }
                return new q01(j03.a);
            }
            g30Var = u20Var.a;
            n32.b(obj);
            u20Var.a = g30Var;
            u20Var.d = 3;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(g30Var.c);
        defaultSharedPreferences.getClass();
        defaultSharedPreferences.getClass();
        g30Var.E = defaultSharedPreferences;
        ex0 ex0Var = g30Var.h;
        if (ex0Var.w || ex0Var.x > 0.0d) {
            u20Var.a = g30Var;
            u20Var.d = 2;
            if (g30Var.K(u20Var) != objF) {
            }
            return objF;
        }
        u20Var.a = g30Var;
        u20Var.d = 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        if (r9.x(r0) != r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078 A[PHI: r9
      0x0078: PHI (r9v3 'this' ads_mobile_sdk.g30) = (r9v2 'this' ads_mobile_sdk.g30), (r9v9 'this' ads_mobile_sdk.g30) binds: [B:29:0x0075, B:19:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083 A[PHI: r9
      0x0083: PHI (r9v4 'this' ads_mobile_sdk.g30) = (r9v3 'this' ads_mobile_sdk.g30), (r9v10 'this' ads_mobile_sdk.g30) binds: [B:32:0x0080, B:18:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(r10 r10Var) {
        k10 k10Var;
        if (r10Var instanceof k10) {
            k10Var = (k10) r10Var;
            int i = k10Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                k10Var.d = i - Integer.MIN_VALUE;
            } else {
                k10Var = new k10(this, r10Var);
            }
        }
        Object obj = k10Var.b;
        Object objF = xz0.f();
        int i2 = k10Var.d;
        if (i2 == 0) {
            n32.b(obj);
            k10Var.a = this;
            k10Var.d = 1;
            if (B(k10Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            this = k10Var.a;
            n32.b(obj);
        } else {
            if (i2 == 2) {
                this = k10Var.a;
                n32.b(obj);
                k10Var.a = this;
                k10Var.d = 3;
                if (this.z(k10Var) != objF) {
                    k10Var.a = this;
                    k10Var.d = 4;
                    if (this.w(k10Var) != objF) {
                    }
                }
                return objF;
            }
            if (i2 == 3) {
                this = k10Var.a;
                n32.b(obj);
                k10Var.a = this;
                k10Var.d = 4;
                if (this.w(k10Var) != objF) {
                    k10Var.a = null;
                    k10Var.d = 5;
                }
                return objF;
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = k10Var.a;
            n32.b(obj);
            k10Var.a = null;
            k10Var.d = 5;
        }
        k10Var.a = this;
        k10Var.d = 2;
        if (this.y(k10Var) != objF) {
            k10Var.a = this;
            k10Var.d = 3;
            if (this.z(k10Var) != objF) {
            }
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B(r10 r10Var) {
        l10 l10Var;
        g30 g30Var;
        s00 s00Var;
        if (r10Var instanceof l10) {
            l10Var = (l10) r10Var;
            int i = l10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                l10Var.e = i - Integer.MIN_VALUE;
            } else {
                l10Var = new l10(this, r10Var);
            }
        }
        Object obj = l10Var.c;
        Object objF = xz0.f();
        int i2 = l10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_CLEAR_WEBVIEW_COOKIE;
            p02 p02Var = this.B;
            l10Var.a = this;
            l10Var.b = s00Var2;
            l10Var.e = 1;
            Object objA = p02Var.a(l10Var);
            if (objA == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = l10Var.b;
            g30Var = l10Var.a;
            n32.b(obj);
        }
        if (((u00) obj).w().contains(s00Var)) {
            CookieManager cookieManager = g30Var.D;
            String cookie = cookieManager != null ? cookieManager.getCookie(g30Var.h.Q0()) : null;
            if (cookie != null) {
                List listF0 = es2.F0(cookie, new String[]{";"}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listF0) {
                    if (!es2.f0((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    String str = es2.W0((String) obj3, "=", (String) null, 2, (Object) null) + "=; Max-Age=-1; path=/; domain=.doubleclick.net";
                    CookieManager cookieManager2 = g30Var.D;
                    if (cookieManager2 != null) {
                        cookieManager2.setCookie(g30Var.h.Q0(), str);
                    }
                }
            }
        }
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
    
        if (r8 != r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(r10 r10Var) {
        o10 o10Var;
        g30 g30Var;
        s00 s00Var;
        if (r10Var instanceof o10) {
            o10Var = (o10) r10Var;
            int i = o10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                o10Var.e = i - Integer.MIN_VALUE;
            } else {
                o10Var = new o10(this, r10Var);
            }
        }
        Object j01Var = o10Var.c;
        Object objF = xz0.f();
        int i2 = o10Var.e;
        int i3 = 2;
        kk1 kk1Var = null;
        if (i2 == 0) {
            n32.b(j01Var);
            s00 s00Var2 = s00.API_READ_ADVERTISING_ID;
            p02 p02Var = this.B;
            o10Var.a = this;
            o10Var.b = s00Var2;
            o10Var.e = 1;
            Object objA = p02Var.a(o10Var);
            if (objA != objF) {
                g30Var = this;
                s00Var = s00Var2;
                j01Var = objA;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(j01Var);
                return (ja4) j01Var;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        s00Var = o10Var.b;
        g30Var = o10Var.a;
        n32.b(j01Var);
        if (!((u00) j01Var).w().contains(s00Var)) {
            return null;
        }
        n84 n84Var = g30Var.j;
        Context context = g30Var.c;
        o10Var.a = null;
        o10Var.b = null;
        o10Var.e = 2;
        n84Var.getClass();
        try {
            j01Var = new q01(AdvertisingIdClient.getAdvertisingIdInfo(context));
        } catch (Exception e) {
            j01Var = new j01(e, kk1Var, "Exception caught fetching Ad ID", i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(r10 r10Var) {
        p10 p10Var;
        g30 g30Var;
        s00 s00Var;
        ContentResolver contentResolver;
        if (r10Var instanceof p10) {
            p10Var = (p10) r10Var;
            int i = p10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                p10Var.e = i - Integer.MIN_VALUE;
            } else {
                p10Var = new p10(this, r10Var);
            }
        }
        Object obj = p10Var.c;
        Object objF = xz0.f();
        int i2 = p10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_READ_AMAZON_FIRE_AD_ID;
            p02 p02Var = this.B;
            p10Var.a = this;
            p10Var.b = s00Var2;
            p10Var.e = 1;
            Object objA = p02Var.a(p10Var);
            if (objA == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = p10Var.b;
            g30Var = p10Var.a;
            n32.b(obj);
        }
        if (!((u00) obj).w().contains(s00Var) || (contentResolver = g30Var.c.getContentResolver()) == null) {
            return null;
        }
        return Settings.Secure.getString(contentResolver, "advertising_id");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        if (r14.c(null, r0) == r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0119, code lost:
    
        if (r15 == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(r10 r10Var) {
        q10 q10Var;
        g30 g30Var;
        s00 s00Var;
        ax axVarB;
        ng1 ng1Var;
        if (r10Var instanceof q10) {
            q10Var = (q10) r10Var;
            int i = q10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                q10Var.e = i - Integer.MIN_VALUE;
            } else {
                q10Var = new q10(this, r10Var);
            }
        }
        Object objG = q10Var.c;
        Object objF = xz0.f();
        int i2 = q10Var.e;
        if (i2 == 0) {
            n32.b(objG);
            s00 s00Var2 = s00.API_READ_APP_SET_ID;
            p02 p02Var = this.B;
            q10Var.a = this;
            q10Var.b = s00Var2;
            q10Var.e = 1;
            Object objA = p02Var.a(q10Var);
            if (objA != objF) {
                g30Var = this;
                s00Var = s00Var2;
                objG = objA;
            }
            return objF;
        }
        if (i2 == 1) {
            s00Var = (s00) q10Var.b;
            g30Var = q10Var.a;
            n32.b(objG);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(objG);
                    return (ja4) objG;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = (ng1) q10Var.b;
            g30Var = q10Var.a;
            n32.b(objG);
            try {
                if (g30Var.K != null) {
                    a aVar = s80.b;
                    g30Var.n.getClass();
                    long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                    fu fuVar = g30Var.K;
                    fuVar.getClass();
                    long j = fuVar.b;
                    ex0 ex0Var = g30Var.h;
                    ex0Var.getClass();
                    if (s80.o(jT, s80.O(j, ((s80) ex0Var.a("gads:app_set_id_cache_expiration_in_days", s80.k(u80.s(365, defpackage.w80.h)), yr.k)).W())) < 0) {
                        fu fuVar2 = g30Var.K;
                        fuVar2.getClass();
                        axVarB = cx.b(new q01(fuVar2));
                    }
                    ng1Var.b(null);
                    if (axVarB != null) {
                        return null;
                    }
                    q10Var.a = null;
                    q10Var.b = null;
                    q10Var.e = 3;
                    objG = axVarB.G(q10Var);
                }
                o50 o50Var = g30Var.L;
                if (o50Var == null || !o50Var.isActive()) {
                    o20 o20Var = g30Var.d;
                    r10 r10Var2 = new r10(g30Var, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    axVarB = zn.b(o20Var, sb0Var, (s20) null, new vs3(r10Var2, null), 2, (Object) null);
                    g30Var.L = axVarB;
                    ng1Var.b(null);
                    if (axVarB != null) {
                    }
                } else {
                    axVarB = g30Var.L;
                    ng1Var.b(null);
                    if (axVarB != null) {
                    }
                }
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        if (((u00) objG).w().contains(s00Var)) {
            ng1Var = g30Var.J;
            q10Var.a = g30Var;
            q10Var.b = ng1Var;
            q10Var.e = 2;
        } else {
            axVarB = null;
            if (axVarB != null) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(r10 r10Var) {
        x10 x10Var;
        g30 g30Var;
        s00 s00Var;
        Object objA;
        if (r10Var instanceof x10) {
            x10Var = (x10) r10Var;
            int i = x10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                x10Var.e = i - Integer.MIN_VALUE;
            } else {
                x10Var = new x10(this, r10Var);
            }
        }
        Object obj = x10Var.c;
        Object objF = xz0.f();
        int i2 = x10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_READ_FIREBASE_AD_EVENT_ID;
            p02 p02Var = this.B;
            x10Var.a = this;
            x10Var.b = s00Var2;
            x10Var.e = 1;
            Object objA2 = p02Var.a(x10Var);
            if (objA2 == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = x10Var.b;
            g30Var = x10Var.a;
            n32.b(obj);
        }
        if (!((u00) obj).w().contains(s00Var) || (objA = g30Var.m.a("generateEventId")) == null) {
            return null;
        }
        return objA.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        if (r8 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(r10 r10Var) {
        y10 y10Var;
        g30 g30Var;
        s00 s00Var;
        if (r10Var instanceof y10) {
            y10Var = (y10) r10Var;
            int i = y10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                y10Var.e = i - Integer.MIN_VALUE;
            } else {
                y10Var = new y10(this, r10Var);
            }
        }
        Object objA = y10Var.c;
        Object objF = xz0.f();
        int i2 = y10Var.e;
        if (i2 == 0) {
            n32.b(objA);
            s00 s00Var2 = s00.API_READ_FIREBASE_APP_ID;
            p02 p02Var = this.B;
            y10Var.a = this;
            y10Var.b = s00Var2;
            y10Var.e = 1;
            Object objA2 = p02Var.a(y10Var);
            if (objA2 != objF) {
                g30Var = this;
                s00Var = s00Var2;
                objA = objA2;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return (String) objA;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        s00Var = y10Var.b;
        g30Var = y10Var.a;
        n32.b(objA);
        if (!((u00) objA).w().contains(s00Var)) {
            return null;
        }
        ls0 ls0Var = g30Var.m;
        y10Var.a = null;
        y10Var.b = null;
        y10Var.e = 2;
        ls0Var.getClass();
        objA = ls0.a(ls0Var, y10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(r10 r10Var) {
        z10 z10Var;
        g30 g30Var;
        s00 s00Var;
        Object objA;
        if (r10Var instanceof z10) {
            z10Var = (z10) r10Var;
            int i = z10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                z10Var.e = i - Integer.MIN_VALUE;
            } else {
                z10Var = new z10(this, r10Var);
            }
        }
        Object obj = z10Var.c;
        Object objF = xz0.f();
        int i2 = z10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_READ_FIREBASE_APP_INSTANCE_ID;
            p02 p02Var = this.B;
            z10Var.a = this;
            z10Var.b = s00Var2;
            z10Var.e = 1;
            Object objA2 = p02Var.a(z10Var);
            if (objA2 == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = z10Var.b;
            g30Var = z10Var.a;
            n32.b(obj);
        }
        if (!((u00) obj).w().contains(s00Var) || (objA = g30Var.m.a("getAppInstanceId")) == null) {
            return null;
        }
        return objA.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I(r10 r10Var) {
        a20 a20Var;
        g30 g30Var;
        s00 s00Var;
        u41 u41VarA;
        if (r10Var instanceof a20) {
            a20Var = (a20) r10Var;
            int i = a20Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                a20Var.e = i - Integer.MIN_VALUE;
            } else {
                a20Var = new a20(this, r10Var);
            }
        }
        Object obj = a20Var.c;
        Object objF = xz0.f();
        int i2 = a20Var.e;
        kk1 kk1Var = null;
        Object[] objArr = 0;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_PER_APP_ID_V1;
            p02 p02Var = this.B;
            a20Var.a = this;
            a20Var.b = s00Var2;
            a20Var.e = 1;
            Object objA = p02Var.a(a20Var);
            if (objA == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = a20Var.b;
            g30Var = a20Var.a;
            n32.b(obj);
        }
        if (!((u00) obj).w().contains(s00Var)) {
            return null;
        }
        fi2 fi2Var = g30Var.l;
        fi2Var.getClass();
        try {
            Object value = fi2Var.c.getValue();
            value.getClass();
            wc4 wc4Var = fi2Var.a.r;
            wc4Var.getClass();
            a aVar = s80.b;
            long jLongValue = ((Number) wc4Var.a("gads:signal:paid_v1_ttl", Long.valueOf(s80.y(u80.s(182, defpackage.w80.h))), yr.d)).longValue();
            ii2 ii2Var = (ii2) ((defpackage.lq3) value);
            ii2Var.getClass();
            synchronized (ii2.class) {
                u41VarA = ii2Var.a(jLongValue);
            }
            return new q01(u41VarA);
        } catch (Exception e) {
            xs3.a("Exception while getting PAIDV1", e, 4);
            return new j01(e, kk1Var, objArr == true ? 1 : 0, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J(r10 r10Var) {
        b20 b20Var;
        g30 g30Var;
        s00 s00Var;
        u41 u41Var;
        if (r10Var instanceof b20) {
            b20Var = (b20) r10Var;
            int i = b20Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                b20Var.e = i - Integer.MIN_VALUE;
            } else {
                b20Var = new b20(this, r10Var);
            }
        }
        Object obj = b20Var.c;
        Object objF = xz0.f();
        int i2 = b20Var.e;
        kk1 kk1Var = null;
        Object[] objArr = 0;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_PER_APP_ID_V2;
            p02 p02Var = this.B;
            b20Var.a = this;
            b20Var.b = s00Var2;
            b20Var.e = 1;
            Object objA = p02Var.a(b20Var);
            if (objA == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = b20Var.b;
            g30Var = b20Var.a;
            n32.b(obj);
        }
        if (!((u00) obj).w().contains(s00Var)) {
            return null;
        }
        fi2 fi2Var = g30Var.l;
        fi2Var.getClass();
        try {
            Object value = fi2Var.d.getValue();
            value.getClass();
            wc4 wc4Var = fi2Var.a.r;
            wc4Var.getClass();
            a aVar = s80.b;
            long jLongValue = ((Number) wc4Var.a("gads:signal:paid_v2_ttl", Long.valueOf(s80.y(u80.s(390, defpackage.w80.h))), yr.d)).longValue();
            ki2 ki2Var = (ki2) ((defpackage.iu3) value);
            ki2Var.getClass();
            synchronized (ki2.class) {
                try {
                    u41Var = !ki2Var.g.a() ? new u41() : ki2Var.a(jLongValue);
                } finally {
                }
            }
            Object value2 = fi2Var.e.getValue();
            value2.getClass();
            boolean zA = ((w41) ((na4) value2)).a();
            Object value3 = fi2Var.e.getValue();
            value3.getClass();
            boolean zB = ((w41) ((na4) value3)).b();
            u41Var.getClass();
            return new q01(new pj2(u41Var, zA, zB));
        } catch (Exception e) {
            xs3.a("Exception while getting PAIDV2", e, 4);
            return new j01(e, kk1Var, objArr == true ? 1 : 0, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x021a A[Catch: all -> 0x01f4, TRY_LEAVE, TryCatch #8 {all -> 0x01f4, blocks: (B:95:0x01e1, B:97:0x01e8, B:99:0x01ec, B:101:0x01f0, B:104:0x01f7, B:106:0x01fb, B:108:0x01ff, B:110:0x0203, B:111:0x0204, B:112:0x0209, B:113:0x020a, B:114:0x0211, B:115:0x0212, B:116:0x0219, B:117:0x021a), top: B:127:0x01e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e8 A[Catch: all -> 0x01f4, TryCatch #8 {all -> 0x01f4, blocks: (B:95:0x01e1, B:97:0x01e8, B:99:0x01ec, B:101:0x01f0, B:104:0x01f7, B:106:0x01fb, B:108:0x01ff, B:110:0x0203, B:111:0x0204, B:112:0x0209, B:113:0x020a, B:114:0x0211, B:115:0x0212, B:116:0x0219, B:117:0x021a), top: B:127:0x01e1 }] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object K(r10 r10Var) {
        l20 l20Var;
        rr3 rr3VarA;
        ?? r10;
        rr3 rr3Var;
        g30 g30Var;
        Closeable closeable;
        g30 g30Var2;
        ng1 ng1Var;
        k30 k30Var;
        String str;
        rr3 rr3Var2;
        rr3 rr3Var3;
        String strX;
        ng1 ng1Var2;
        rr3 rr3Var4;
        k30 k30Var2;
        p02 p02Var;
        u00 u00VarW;
        rr3 rr3Var5;
        rr3 rr3Var6;
        g30 g30Var3;
        Closeable closeable2;
        ng1 ng1Var3;
        if (r10Var instanceof l20) {
            l20Var = (l20) r10Var;
            int i = l20Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                l20Var.i = i - Integer.MIN_VALUE;
            } else {
                l20Var = new l20(this, r10Var);
            }
        }
        Object obj = l20Var.g;
        Object objF = xz0.f();
        int i2 = l20Var.i;
        if (i2 == 0) {
            n32.b(obj);
            k30 k30Var3 = (k30) ((hr) this.r).k.get();
            if (k30Var3.w().v() <= 0) {
                return j03.a;
            }
            s11 s11Var = s11.CUI_NAME_LOAD_CONSENT_FROM_DISK;
            WeakHashMap weakHashMap = hs3.a;
            rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                String strY = k30Var3.y();
                ng1 ng1Var4 = this.x;
                l20Var.a = this;
                l20Var.b = k30Var3;
                l20Var.c = rr3VarA;
                l20Var.d = rr3VarA;
                l20Var.e = strY;
                l20Var.f = ng1Var4;
                l20Var.i = 1;
                if (ng1Var4.c(null, l20Var) != objF) {
                    g30Var2 = this;
                    rr3 rr3Var7 = rr3VarA;
                    ng1Var = ng1Var4;
                    k30Var = k30Var3;
                    str = strY;
                    rr3Var2 = rr3Var7;
                    rr3Var3 = rr3Var7;
                    ds1 ds1Var = ds1.a;
                    Object objFromJson = new Gson().fromJson(str, JsonObject.class);
                    objFromJson.getClass();
                    g30Var2.y = ds1.b((JsonObject) objFromJson);
                    j03 j03Var = j03.a;
                    ng1Var.b(null);
                    strX = k30Var.x();
                    ng1Var2 = g30Var2.z;
                    l20Var.a = g30Var2;
                    l20Var.b = k30Var;
                    l20Var.c = rr3Var2;
                    l20Var.d = rr3Var3;
                    l20Var.e = strX;
                    l20Var.f = ng1Var2;
                    l20Var.i = 2;
                    if (ng1Var2.c(null, l20Var) != objF) {
                    }
                }
            } catch (Exception e) {
                e = e;
                g30Var = this;
                closeable = rr3VarA;
            } catch (Throwable th) {
                th = th;
                r10 = rr3VarA;
                rr3Var = r10;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
            return objF;
        }
        if (i2 == 1) {
            ng1Var = l20Var.f;
            str = l20Var.e;
            ?? r11 = (Closeable) l20Var.d;
            rr3Var2 = (rr3) l20Var.c;
            k30Var = (k30) l20Var.b;
            g30Var2 = (g30) l20Var.a;
            try {
                n32.b(obj);
                rr3Var3 = r11;
                try {
                    ds1 ds1Var2 = ds1.a;
                    Object objFromJson2 = new Gson().fromJson(str, JsonObject.class);
                    objFromJson2.getClass();
                    g30Var2.y = ds1.b((JsonObject) objFromJson2);
                    j03 j03Var2 = j03.a;
                    ng1Var.b(null);
                    strX = k30Var.x();
                    ng1Var2 = g30Var2.z;
                    l20Var.a = g30Var2;
                    l20Var.b = k30Var;
                    l20Var.c = rr3Var2;
                    l20Var.d = rr3Var3;
                    l20Var.e = strX;
                    l20Var.f = ng1Var2;
                    l20Var.i = 2;
                    if (ng1Var2.c(null, l20Var) != objF) {
                        rr3Var4 = rr3Var3;
                        rr3Var = rr3Var2;
                        k30Var2 = k30Var;
                        g30Var = g30Var2;
                        Object objFromJson3 = new Gson().fromJson(strX, JsonObject.class);
                        objFromJson3.getClass();
                        g30Var.A = (JsonObject) objFromJson3;
                        j03 j03Var3 = j03.a;
                        ng1Var2.b(null);
                        p02Var = g30Var.B;
                        u00VarW = k30Var2.w();
                        u00VarW.getClass();
                        l20Var.a = g30Var;
                        l20Var.b = rr3Var;
                        l20Var.c = rr3Var4;
                        l20Var.d = null;
                        l20Var.e = null;
                        l20Var.f = null;
                        l20Var.i = 3;
                        if (p02Var.a(u00VarW, l20Var) != objF) {
                        }
                    }
                } finally {
                }
            } catch (Exception e2) {
                e = e2;
                closeable = r11;
                rr3VarA = rr3Var2;
                g30Var = g30Var2;
            } catch (Throwable th2) {
                th = th2;
                r10 = r11;
                rr3Var = rr3Var2;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
            return objF;
        }
        if (i2 == 2) {
            ng1Var2 = l20Var.f;
            strX = l20Var.e;
            r10 = (Closeable) l20Var.d;
            rr3Var = (rr3) l20Var.c;
            k30Var2 = (k30) l20Var.b;
            g30Var = (g30) l20Var.a;
            try {
                n32.b(obj);
                rr3Var4 = r10;
                try {
                    Object objFromJson32 = new Gson().fromJson(strX, JsonObject.class);
                    objFromJson32.getClass();
                    g30Var.A = (JsonObject) objFromJson32;
                    j03 j03Var32 = j03.a;
                    ng1Var2.b(null);
                    p02Var = g30Var.B;
                    u00VarW = k30Var2.w();
                    u00VarW.getClass();
                    l20Var.a = g30Var;
                    l20Var.b = rr3Var;
                    l20Var.c = rr3Var4;
                    l20Var.d = null;
                    l20Var.e = null;
                    l20Var.f = null;
                    l20Var.i = 3;
                } finally {
                }
            } catch (Exception e3) {
                e = e3;
                closeable = r10;
                rr3VarA = rr3Var;
            } catch (Throwable th3) {
                th = th3;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
            if (p02Var.a(u00VarW, l20Var) != objF) {
                return objF;
            }
            closeable = rr3Var4;
            rr3Var5 = rr3Var;
            j03 j03Var4 = j03.a;
            fu.a(closeable, (Throwable) null);
            return j03Var4;
        }
        if (i2 == 3) {
            closeable = l20Var.c;
            rr3VarA = (rr3) l20Var.b;
            g30 g30Var4 = (g30) l20Var.a;
            try {
                try {
                    n32.b(obj);
                    rr3Var5 = rr3VarA;
                } catch (Exception e4) {
                    e = e4;
                    g30Var = g30Var4;
                }
            } catch (Throwable th4) {
                th = th4;
                rr3Var5 = rr3VarA;
                r10 = closeable;
                rr3Var = rr3Var5;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else if (i2 == 4) {
            ng1Var3 = (ng1) l20Var.d;
            closeable2 = l20Var.c;
            rr3Var6 = (rr3) l20Var.b;
            g30Var3 = (g30) l20Var.a;
            try {
                n32.b(obj);
                try {
                    g30Var3.y = T;
                    j03 j03Var5 = j03.a;
                    ng1Var3.b(null);
                    l20Var.a = rr3Var6;
                    l20Var.b = closeable2;
                    l20Var.c = null;
                    l20Var.d = null;
                    l20Var.i = 5;
                    if (g30Var3.N(l20Var) != objF) {
                        closeable = closeable2;
                        rr3Var5 = rr3Var6;
                    }
                    return objF;
                } finally {
                }
            } catch (Throwable th5) {
                th = th5;
                r10 = closeable2;
                rr3Var = rr3Var6;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else {
            if (i2 != 5) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            closeable = (Closeable) l20Var.b;
            rr3Var5 = (rr3) l20Var.a;
            try {
                n32.b(obj);
            } catch (Throwable th6) {
                th = th6;
                r10 = closeable;
                rr3Var = rr3Var5;
                try {
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3Var.a(th);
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
        }
        j03 j03Var42 = j03.a;
        fu.a(closeable, (Throwable) null);
        return j03Var42;
        rr3 rr3VarA2 = hs3.a();
        rr3VarA2.e().m = false;
        rr3VarA2.a(e);
        ng1 ng1Var5 = g30Var.x;
        l20Var.a = g30Var;
        l20Var.b = rr3VarA;
        l20Var.c = closeable;
        l20Var.d = ng1Var5;
        l20Var.e = null;
        l20Var.f = null;
        l20Var.i = 4;
        if (ng1Var5.c(null, l20Var) != objF) {
            rr3Var6 = rr3VarA;
            g30Var3 = g30Var;
            closeable2 = closeable;
            ng1Var3 = ng1Var5;
            g30Var3.y = T;
            j03 j03Var52 = j03.a;
            ng1Var3.b(null);
            l20Var.a = rr3Var6;
            l20Var.b = closeable2;
            l20Var.c = null;
            l20Var.d = null;
            l20Var.i = 5;
            if (g30Var3.N(l20Var) != objF) {
            }
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object L(r10 r10Var) {
        m20 m20Var;
        g30 g30Var;
        s00 s00Var;
        ContentResolver contentResolver;
        if (r10Var instanceof m20) {
            m20Var = (m20) r10Var;
            int i = m20Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                m20Var.e = i - Integer.MIN_VALUE;
            } else {
                m20Var = new m20(this, r10Var);
            }
        }
        Object obj = m20Var.c;
        Object objF = xz0.f();
        int i2 = m20Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_READ_AMAZON_FIRE_AD_ID;
            p02 p02Var = this.B;
            m20Var.a = this;
            m20Var.b = s00Var2;
            m20Var.e = 1;
            Object objA = p02Var.a(m20Var);
            if (objA == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = m20Var.b;
            g30Var = m20Var.a;
            n32.b(obj);
        }
        if (!((u00) obj).w().contains(s00Var) || (contentResolver = g30Var.c.getContentResolver()) == null) {
            return null;
        }
        return fn.a(Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 0) == 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00df, code lost:
    
        if (r3.N(r0) == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object M(r10 r10Var) {
        o20 o20Var;
        k30 k30Var;
        k30 k30Var2;
        g30 g30Var;
        Exception e;
        ng1 ng1Var;
        ng1 ng1Var2;
        if (r10Var instanceof o20) {
            o20Var = (o20) r10Var;
            int i = o20Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                o20Var.f = i - Integer.MIN_VALUE;
            } else {
                o20Var = new o20(this, r10Var);
            }
        }
        Object obj = o20Var.d;
        Object objF = xz0.f();
        int i2 = o20Var.f;
        if (i2 == 0) {
            n32.b(obj);
            k30Var = (k30) ((hr) this.r).k.get();
            u00 u00VarW = k30Var.w();
            u00VarW.getClass();
            o20Var.a = this;
            o20Var.b = k30Var;
            o20Var.f = 1;
            if (a(u00VarW, (r10) o20Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = o20Var.c;
                k30Var2 = o20Var.b;
                g30Var = o20Var.a;
                try {
                    n32.b(obj);
                    try {
                        Object objFromJson = new Gson().fromJson(k30Var2.x(), JsonObject.class);
                        objFromJson.getClass();
                        g30Var.A = (JsonObject) objFromJson;
                        j03 j03Var = j03.a;
                        ng1Var2.b(null);
                    } catch (Throwable th) {
                        ng1Var2.b(null);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    xs3.a("Failed to read the updated in memory consent state", e, 4);
                    o20Var.a = null;
                    o20Var.b = null;
                    o20Var.c = null;
                    o20Var.f = 4;
                }
                return j03.a;
            }
            k30 k30Var3 = o20Var.b;
            g30 g30Var2 = o20Var.a;
            n32.b(obj);
            k30Var2 = k30Var3;
            this = g30Var2;
            try {
                ng1Var = this.z;
                o20Var.a = this;
                o20Var.b = k30Var2;
                o20Var.c = ng1Var;
                o20Var.f = 3;
            } catch (Exception e3) {
                g30Var = this;
                e = e3;
                xs3.a("Failed to read the updated in memory consent state", e, 4);
                o20Var.a = null;
                o20Var.b = null;
                o20Var.c = null;
                o20Var.f = 4;
            }
            if (ng1Var.c(null, o20Var) != objF) {
                g30Var = this;
                ng1Var2 = ng1Var;
                Object objFromJson2 = new Gson().fromJson(k30Var2.x(), JsonObject.class);
                objFromJson2.getClass();
                g30Var.A = (JsonObject) objFromJson2;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03.a;
            }
            return objF;
        }
        k30 k30Var4 = o20Var.b;
        g30 g30Var3 = o20Var.a;
        n32.b(obj);
        k30Var = k30Var4;
        this = g30Var3;
        p02 p02Var = this.B;
        u00 u00VarW2 = k30Var.w();
        u00VarW2.getClass();
        o20Var.a = this;
        o20Var.b = k30Var;
        o20Var.f = 2;
        if (p02Var.a(u00VarW2, o20Var) != objF) {
            k30Var2 = k30Var;
            ng1Var = this.z;
            o20Var.a = this;
            o20Var.b = k30Var2;
            o20Var.c = ng1Var;
            o20Var.f = 3;
            if (ng1Var.c(null, o20Var) != objF) {
            }
        }
        return objF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (r7.a(r6, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N(r10 r10Var) {
        t20 t20Var;
        ng1 ng1Var;
        if (r10Var instanceof t20) {
            t20Var = (t20) r10Var;
            int i = t20Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                t20Var.e = i - Integer.MIN_VALUE;
            } else {
                t20Var = new t20(this, r10Var);
            }
        }
        Object obj = t20Var.c;
        Object objF = xz0.f();
        int i2 = t20Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.z;
                t20Var.a = this;
                t20Var.b = ng1Var;
                t20Var.e = 1;
                if (ng1Var.c(null, t20Var) != objF) {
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
            ng1 ng1Var2 = t20Var.b;
            g30 g30Var = t20Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = g30Var;
            this.A = R;
            j03 j03Var = j03.a;
            ng1Var.b(null);
            p02 p02Var = this.B;
            u00 u00VarI = this.i();
            t20Var.a = null;
            t20Var.b = null;
            t20Var.e = 2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0195, code lost:
    
        if (r11.a((ads_mobile_sdk.u00) r10, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O(r10 r10Var) {
        f30 f30Var;
        ng1 ng1Var;
        if (r10Var instanceof f30) {
            f30Var = (f30) r10Var;
            int i = f30Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                f30Var.e = i - Integer.MIN_VALUE;
            } else {
                f30Var = new f30(this, r10Var);
            }
        }
        Object obj = f30Var.c;
        Object objF = xz0.f();
        int i2 = f30Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.z;
                f30Var.a = this;
                f30Var.b = ng1Var;
                f30Var.e = 1;
                if (ng1Var.c(null, f30Var) != objF) {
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
            ng1 ng1Var2 = f30Var.b;
            g30 g30Var = f30Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = g30Var;
            this.A = S;
            j03 j03Var = j03.a;
            ng1Var.b(null);
            p02 p02Var = this.B;
            gl glVarZ = u00.z();
            glVarZ.getClass();
            glVarZ.getClass();
            yh1.d dVarJ = glVarZ.j();
            dVarJ.getClass();
            new lo0(dVarJ);
            wc4 wc4Var = this.h.r;
            wc4Var.getClass();
            gl glVarZ2 = u00.z();
            glVarZ2.getClass();
            glVarZ2.getClass();
            w00 w00Var = new w00(glVarZ2);
            lo0 lo0VarB = w00Var.b();
            s00 s00Var = s00.API_READ_SHARED_PREFERENCES_CONSENT_DATA;
            lo0VarB.getClass();
            lo0 lo0VarA = defpackage.af3.a(s00Var, "value", glVarZ2, s00Var, w00Var);
            s00 s00Var2 = s00.API_GET_WEBVIEW_COOKIE;
            lo0VarA.getClass();
            lo0 lo0VarA2 = defpackage.af3.a(s00Var2, "value", glVarZ2, s00Var2, w00Var);
            s00 s00Var3 = s00.API_SET_WEBVIEW_COOKIE;
            lo0VarA2.getClass();
            lo0 lo0VarA3 = defpackage.af3.a(s00Var3, "value", glVarZ2, s00Var3, w00Var);
            s00 s00Var4 = s00.API_READ_SESSION_ID;
            lo0VarA3.getClass();
            lo0 lo0VarA4 = defpackage.af3.a(s00Var4, "value", glVarZ2, s00Var4, w00Var);
            s00 s00Var5 = s00.API_READ_ANDROID_ID;
            lo0VarA4.getClass();
            lo0 lo0VarA5 = defpackage.af3.a(s00Var5, "value", glVarZ2, s00Var5, w00Var);
            s00 s00Var6 = s00.API_READ_ADVERTISING_ID;
            lo0VarA5.getClass();
            lo0 lo0VarA6 = defpackage.af3.a(s00Var6, "value", glVarZ2, s00Var6, w00Var);
            s00 s00Var7 = s00.API_READ_APP_SET_ID;
            lo0VarA6.getClass();
            lo0 lo0VarA7 = defpackage.af3.a(s00Var7, "value", glVarZ2, s00Var7, w00Var);
            s00 s00Var8 = s00.API_READ_TRUSTLESS_TOKEN;
            lo0VarA7.getClass();
            lo0 lo0VarA8 = defpackage.af3.a(s00Var8, "value", glVarZ2, s00Var8, w00Var);
            s00 s00Var9 = s00.API_READ_FLAG_VALUES;
            lo0VarA8.getClass();
            lo0 lo0VarA9 = defpackage.af3.a(s00Var9, "value", glVarZ2, s00Var9, w00Var);
            s00 s00Var10 = s00.API_WRITE_FLAG_VALUES;
            lo0VarA9.getClass();
            lo0 lo0VarA10 = defpackage.af3.a(s00Var10, "value", glVarZ2, s00Var10, w00Var);
            s00 s00Var11 = s00.API_READ_CLD_RESPONSE;
            lo0VarA10.getClass();
            lo0 lo0VarA11 = defpackage.af3.a(s00Var11, "value", glVarZ2, s00Var11, w00Var);
            s00 s00Var12 = s00.API_WRITE_CLD_RESPONSE;
            lo0VarA11.getClass();
            lo0 lo0VarA12 = defpackage.af3.a(s00Var12, "value", glVarZ2, s00Var12, w00Var);
            s00 s00Var13 = s00.API_PER_APP_ID_V1;
            lo0VarA12.getClass();
            lo0 lo0VarA13 = defpackage.af3.a(s00Var13, "value", glVarZ2, s00Var13, w00Var);
            s00 s00Var14 = s00.API_PER_APP_ID_V2;
            lo0VarA13.getClass();
            lo0 lo0VarA14 = defpackage.af3.a(s00Var14, "value", glVarZ2, s00Var14, w00Var);
            s00 s00Var15 = s00.API_READ_FIREBASE_APP_ID;
            lo0VarA14.getClass();
            lo0 lo0VarA15 = defpackage.af3.a(s00Var15, "value", glVarZ2, s00Var15, w00Var);
            s00 s00Var16 = s00.API_READ_FIREBASE_APP_INSTANCE_ID;
            lo0VarA15.getClass();
            lo0 lo0VarA16 = defpackage.af3.a(s00Var16, "value", glVarZ2, s00Var16, w00Var);
            s00 s00Var17 = s00.API_READ_FIREBASE_AD_EVENT_ID;
            lo0VarA16.getClass();
            lo0 lo0VarA17 = defpackage.af3.a(s00Var17, "value", glVarZ2, s00Var17, w00Var);
            s00 s00Var18 = s00.API_READ_AMAZON_FIRE_AD_ID;
            lo0VarA17.getClass();
            lo0 lo0VarA18 = defpackage.af3.a(s00Var18, "value", glVarZ2, s00Var18, w00Var);
            s00 s00Var19 = s00.API_PERSISTENT_CACHE;
            lo0VarA18.getClass();
            lo0 lo0VarA19 = defpackage.af3.a(s00Var19, "value", glVarZ2, s00Var19, w00Var);
            s00 s00Var20 = s00.API_READ_EOID;
            lo0VarA19.getClass();
            s00Var20.getClass();
            glVarZ2.h(s00Var20);
            yh1.c cVarX = w00Var.a().x();
            cVarX.getClass();
            cVarX.getClass();
            List list = (List) wc4Var.a("gads:consent_allowlist_full_consent:string", cVarX, yr.h);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                s00 s00VarA = s00.a(((Number) it.next()).intValue());
                if (s00VarA != null) {
                    arrayList.add(s00VarA);
                }
            }
            glVarZ.i(arrayList);
            vz0 vz0VarB = glVarZ.b();
            vz0VarB.getClass();
            f30Var.a = null;
            f30Var.b = null;
            f30Var.e = 2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0251 A[Catch: all -> 0x025d, TryCatch #22 {all -> 0x025d, blocks: (B:122:0x024a, B:124:0x0251, B:126:0x0255, B:128:0x0259, B:131:0x0260, B:133:0x0264, B:135:0x0268, B:137:0x026c, B:138:0x026d, B:139:0x0272, B:140:0x0273, B:141:0x027a, B:142:0x027b, B:143:0x0282, B:144:0x0283), top: B:267:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0283 A[Catch: all -> 0x025d, TRY_LEAVE, TryCatch #22 {all -> 0x025d, blocks: (B:122:0x024a, B:124:0x0251, B:126:0x0255, B:128:0x0259, B:131:0x0260, B:133:0x0264, B:135:0x0268, B:137:0x026c, B:138:0x026d, B:139:0x0272, B:140:0x0273, B:141:0x027a, B:142:0x027b, B:143:0x0282, B:144:0x0283), top: B:267:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02ba A[Catch: all -> 0x02d6, TRY_LEAVE, TryCatch #18 {all -> 0x02d6, blocks: (B:154:0x02b4, B:156:0x02ba, B:165:0x02d9, B:166:0x02e2, B:167:0x02ee, B:194:0x0355), top: B:261:0x02b4, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02d9 A[Catch: all -> 0x02d6, TRY_ENTER, TRY_LEAVE, TryCatch #18 {all -> 0x02d6, blocks: (B:154:0x02b4, B:156:0x02ba, B:165:0x02d9, B:166:0x02e2, B:167:0x02ee, B:194:0x0355), top: B:261:0x02b4, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0381 A[Catch: all -> 0x038d, TryCatch #8 {all -> 0x038d, blocks: (B:205:0x037a, B:207:0x0381, B:209:0x0385, B:211:0x0389, B:214:0x0390, B:216:0x0394, B:218:0x0398, B:220:0x039c, B:221:0x039d, B:222:0x03a2, B:223:0x03a3, B:224:0x03aa, B:225:0x03ab, B:226:0x03b2, B:227:0x03b3), top: B:245:0x037a }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03b3 A[Catch: all -> 0x038d, TRY_LEAVE, TryCatch #8 {all -> 0x038d, blocks: (B:205:0x037a, B:207:0x0381, B:209:0x0385, B:211:0x0389, B:214:0x0390, B:216:0x0394, B:218:0x0398, B:220:0x039c, B:221:0x039d, B:222:0x03a2, B:223:0x03a3, B:224:0x03aa, B:225:0x03ab, B:226:0x03b2, B:227:0x03b3), top: B:245:0x037a }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018b A[Catch: all -> 0x01a6, TRY_LEAVE, TryCatch #3 {all -> 0x01a6, blocks: (B:71:0x0185, B:73:0x018b, B:82:0x01a9, B:83:0x01b2, B:84:0x01be, B:111:0x0225), top: B:239:0x0185, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a9 A[Catch: all -> 0x01a6, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01a6, blocks: (B:71:0x0185, B:73:0x018b, B:82:0x01a9, B:83:0x01b2, B:84:0x01be, B:111:0x0225), top: B:239:0x0185, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ed  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v53, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v58, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v26, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r5v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v36, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Bundle bundle, r10 r10Var) {
        b30 b30Var;
        ?? r5;
        g30 g30Var;
        Object obj;
        g30 g30Var2;
        Object obj2;
        ?? r2;
        ja4 ja4Var;
        Closeable closeable;
        g30 g30Var3;
        Closeable closeable2;
        ng1 ng1Var;
        Object objC;
        g30 g30Var4;
        Closeable closeable3;
        Closeable closeable4;
        Closeable closeable5;
        ?? r22;
        ja4 ja4Var2;
        Closeable closeable6;
        g30 g30Var5;
        Closeable closeable7;
        ng1 ng1Var2;
        Object objC2;
        g30 g30Var6;
        Closeable closeable8;
        Closeable closeable9;
        Closeable closeable10;
        ?? r1 = bundle;
        if (r10Var instanceof b30) {
            b30Var = (b30) r10Var;
            int i = b30Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                b30Var.g = i - Integer.MIN_VALUE;
            } else {
                b30Var = new b30(this, r10Var);
            }
        }
        Object obj3 = b30Var.e;
        Object objF = xz0.f();
        ?? r52 = b30Var.g;
        try {
            try {
                try {
                    switch (r52) {
                        case 0:
                            n32.b(obj3);
                            g83 g83Var = this.o;
                            s11 s11Var = s11.CUI_NAME_CONSENT_ALLOWLIST_UPDATE;
                            List listL = tv.l();
                            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                            if (hs3.b().a == null) {
                                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                                try {
                                    bn3 bn3Var = this.e;
                                    String json = this.g.toJson((Object) r1);
                                    json.getClass();
                                    b30Var.a = this;
                                    b30Var.b = tu2VarA;
                                    b30Var.c = tu2VarA;
                                    b30Var.g = 1;
                                    Object objA = ((rp0) bn3Var).a("google.afma.request.updateConsentAllowlist", json, (r10) b30Var);
                                    if (objA != objF) {
                                        g30Var2 = this;
                                        obj2 = objA;
                                        r5 = tu2VarA;
                                        r2 = tu2VarA;
                                        try {
                                            ja4Var = (ja4) obj2;
                                            if (ja4Var instanceof i01) {
                                                ja4Var.getClass();
                                                try {
                                                    try {
                                                        u00 u00VarA = u00.a(BaseEncoding.c().d(ds1.a((JsonObject) ((q01) ja4Var).b, "allowlist")));
                                                        u00VarA.getClass();
                                                        b30Var.a = g30Var2;
                                                        b30Var.b = r5;
                                                        b30Var.c = r2;
                                                        b30Var.g = 4;
                                                        r2 = r2;
                                                        r5 = r5;
                                                        if (g30Var2.b(u00VarA, (r10) b30Var) != objF) {
                                                            g30Var3 = g30Var2;
                                                            r1 = r2;
                                                            r5 = r5;
                                                            ng1Var = g30Var3.G;
                                                            b30Var.a = g30Var3;
                                                            b30Var.b = r5;
                                                            b30Var.c = r1;
                                                            b30Var.d = ng1Var;
                                                            b30Var.g = 6;
                                                            objC = ng1Var.c(null, b30Var);
                                                            r2 = objC;
                                                            r5 = r5;
                                                            if (objC != objF) {
                                                                objF = r5;
                                                                g30Var4 = g30Var3;
                                                                closeable4 = r1;
                                                                closeable5 = closeable4;
                                                                ng1 ng1Var3 = ng1Var;
                                                                try {
                                                                    try {
                                                                        g30Var4.I = false;
                                                                        j03 j03Var = j03.a;
                                                                        fu.a(closeable5, (Throwable) null);
                                                                        return j03Var;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        r1 = closeable5;
                                                                        r5 = objF;
                                                                        try {
                                                                            r5.b(th);
                                                                            if (th instanceof la4) {
                                                                            }
                                                                        } finally {
                                                                        }
                                                                    }
                                                                } finally {
                                                                }
                                                            }
                                                        }
                                                    } catch (np1 e) {
                                                        e = e;
                                                        g30Var3 = g30Var2;
                                                        r1 = r2;
                                                        b30Var.a = r5;
                                                        b30Var.b = r1;
                                                        b30Var.c = e;
                                                        b30Var.g = 5;
                                                        if (g30Var3.a((Exception) e, (r10) b30Var) != objF) {
                                                            closeable3 = r1;
                                                            xs3.a("Allowlist proto deserialization failed.", e, 4);
                                                            j03 j03Var2 = j03.a;
                                                            fu.a(closeable3, (Throwable) null);
                                                            return j03Var2;
                                                        }
                                                        return objF;
                                                    }
                                                } catch (IllegalArgumentException e2) {
                                                    e = e2;
                                                    b30Var.a = r5;
                                                    b30Var.b = r2;
                                                    b30Var.c = e;
                                                    b30Var.g = 3;
                                                    r2 = r2;
                                                    r5 = r5;
                                                    if (g30Var2.a((Exception) e, (r10) b30Var) != objF) {
                                                        closeable = r2;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                b30Var.a = r5;
                                                b30Var.b = r2;
                                                b30Var.c = null;
                                                b30Var.g = 2;
                                                r2 = r2;
                                                r5 = r5;
                                                if (g30Var2.a((i01) ja4Var, (r10) b30Var) != objF) {
                                                    closeable2 = r2;
                                                    j03 j03Var3 = j03.a;
                                                    fu.a(closeable2, (Throwable) null);
                                                    return j03Var3;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r1 = r2;
                                            r5.b(th);
                                            if (th instanceof la4) {
                                                throw th;
                                            }
                                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                                r5.a(th);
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
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    r1 = tu2VarA;
                                    r5 = r1;
                                    r5.b(th);
                                    if (th instanceof la4) {
                                    }
                                }
                            } else {
                                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                                try {
                                    bn3 bn3Var2 = this.e;
                                    String json2 = this.g.toJson((Object) r1);
                                    json2.getClass();
                                    b30Var.a = this;
                                    b30Var.b = rr3VarA;
                                    b30Var.c = rr3VarA;
                                    b30Var.g = 7;
                                    Object objA2 = ((rp0) bn3Var2).a("google.afma.request.updateConsentAllowlist", json2, (r10) b30Var);
                                    if (objA2 != objF) {
                                        g30Var = this;
                                        obj = objA2;
                                        r52 = rr3VarA;
                                        r22 = rr3VarA;
                                        try {
                                            ja4Var2 = (ja4) obj;
                                            if (ja4Var2 instanceof i01) {
                                                ja4Var2.getClass();
                                                try {
                                                } catch (IllegalArgumentException e3) {
                                                    e = e3;
                                                    b30Var.a = r52;
                                                    b30Var.b = r22;
                                                    b30Var.c = e;
                                                    b30Var.g = 9;
                                                    r22 = r22;
                                                    r52 = r52;
                                                    if (g30Var.a((Exception) e, (r10) b30Var) != objF) {
                                                        closeable6 = r22;
                                                        break;
                                                    }
                                                }
                                                try {
                                                    u00 u00VarA2 = u00.a(BaseEncoding.c().d(ds1.a((JsonObject) ((q01) ja4Var2).b, "allowlist")));
                                                    u00VarA2.getClass();
                                                    b30Var.a = g30Var;
                                                    b30Var.b = r52;
                                                    b30Var.c = r22;
                                                    b30Var.g = 10;
                                                    r22 = r22;
                                                    r52 = r52;
                                                    if (g30Var.b(u00VarA2, (r10) b30Var) != objF) {
                                                        g30Var5 = g30Var;
                                                        r1 = r22;
                                                        r52 = r52;
                                                        ng1Var2 = g30Var5.G;
                                                        b30Var.a = g30Var5;
                                                        b30Var.b = r52;
                                                        b30Var.c = r1;
                                                        b30Var.d = ng1Var2;
                                                        b30Var.g = 12;
                                                        objC2 = ng1Var2.c(null, b30Var);
                                                        r22 = objC2;
                                                        r52 = r52;
                                                        if (objC2 != objF) {
                                                            objF = r52;
                                                            g30Var6 = g30Var5;
                                                            closeable9 = r1;
                                                            closeable10 = closeable9;
                                                            ng1 ng1Var4 = ng1Var2;
                                                            try {
                                                                try {
                                                                    g30Var6.I = false;
                                                                    j03 j03Var4 = j03.a;
                                                                    fu.a(closeable10, (Throwable) null);
                                                                    return j03Var4;
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    r1 = closeable10;
                                                                    r52 = objF;
                                                                    try {
                                                                        r52.b(th);
                                                                        if (!(th instanceof la4)) {
                                                                            throw th;
                                                                        }
                                                                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                                                            r52.a(th);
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
                                                            } finally {
                                                            }
                                                        }
                                                    }
                                                } catch (np1 e4) {
                                                    e = e4;
                                                    g30Var5 = g30Var;
                                                    r1 = r22;
                                                    b30Var.a = r52;
                                                    b30Var.b = r1;
                                                    b30Var.c = e;
                                                    b30Var.g = 11;
                                                    if (g30Var5.a((Exception) e, (r10) b30Var) != objF) {
                                                        closeable8 = r1;
                                                        xs3.a("Allowlist proto deserialization failed.", e, 4);
                                                        j03 j03Var5 = j03.a;
                                                        fu.a(closeable8, (Throwable) null);
                                                        return j03Var5;
                                                    }
                                                    return objF;
                                                }
                                            } else {
                                                b30Var.a = r52;
                                                b30Var.b = r22;
                                                b30Var.c = null;
                                                b30Var.g = 8;
                                                r22 = r22;
                                                r52 = r52;
                                                if (g30Var.a((i01) ja4Var2, (r10) b30Var) != objF) {
                                                    closeable7 = r22;
                                                    j03 j03Var6 = j03.a;
                                                    fu.a(closeable7, (Throwable) null);
                                                    return j03Var6;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            r1 = r22;
                                            r52.b(th);
                                            if (!(th instanceof la4)) {
                                            }
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    r1 = rr3VarA;
                                    r52 = r1;
                                    r52.b(th);
                                    if (!(th instanceof la4)) {
                                    }
                                }
                            }
                            return objF;
                        case 1:
                            r1 = (Closeable) b30Var.c;
                            r5 = (rr3) b30Var.b;
                            g30 g30Var7 = (g30) b30Var.a;
                            try {
                                n32.b(obj3);
                                g30Var2 = g30Var7;
                                obj2 = obj3;
                                r2 = r1;
                                r5 = r5;
                                ja4Var = (ja4) obj2;
                                if (ja4Var instanceof i01) {
                                }
                                return objF;
                            } catch (Throwable th7) {
                                th = th7;
                                r5.b(th);
                                if (th instanceof la4) {
                                }
                            }
                            break;
                        case 2:
                            closeable2 = b30Var.b;
                            n32.b(obj3);
                            j03 j03Var32 = j03.a;
                            fu.a(closeable2, (Throwable) null);
                            return j03Var32;
                        case 3:
                            e = (IllegalArgumentException) b30Var.c;
                            closeable = b30Var.b;
                            n32.b(obj3);
                            xs3.a("The allowlist is not a valid encoded string.", e, 4);
                            j03 j03Var7 = j03.a;
                            fu.a(closeable, (Throwable) null);
                            return j03Var7;
                        case 4:
                            r1 = (Closeable) b30Var.c;
                            r5 = (rr3) b30Var.b;
                            g30Var3 = (g30) b30Var.a;
                            try {
                                try {
                                    n32.b(obj3);
                                    r1 = r1;
                                    r5 = r5;
                                    ng1Var = g30Var3.G;
                                    b30Var.a = g30Var3;
                                    b30Var.b = r5;
                                    b30Var.c = r1;
                                    b30Var.d = ng1Var;
                                    b30Var.g = 6;
                                    objC = ng1Var.c(null, b30Var);
                                    r2 = objC;
                                    r5 = r5;
                                    if (objC != objF) {
                                    }
                                } catch (np1 e5) {
                                    e = e5;
                                    b30Var.a = r5;
                                    b30Var.b = r1;
                                    b30Var.c = e;
                                    b30Var.g = 5;
                                    if (g30Var3.a((Exception) e, (r10) b30Var) != objF) {
                                    }
                                    return objF;
                                }
                                return objF;
                            } catch (Throwable th8) {
                                th = th8;
                                objF = r5;
                                r5 = objF;
                                r5.b(th);
                                if (th instanceof la4) {
                                }
                            }
                            break;
                        case 5:
                            e = (np1) b30Var.c;
                            Closeable closeable11 = b30Var.b;
                            n32.b(obj3);
                            closeable3 = closeable11;
                            xs3.a("Allowlist proto deserialization failed.", e, 4);
                            j03 j03Var22 = j03.a;
                            fu.a(closeable3, (Throwable) null);
                            return j03Var22;
                        case 6:
                            ng1Var = b30Var.d;
                            Closeable closeable12 = (Closeable) b30Var.c;
                            objF = (rr3) b30Var.b;
                            g30Var4 = (g30) b30Var.a;
                            n32.b(obj3);
                            closeable4 = closeable12;
                            closeable5 = closeable4;
                            ng1 ng1Var32 = ng1Var;
                            g30Var4.I = false;
                            j03 j03Var8 = j03.a;
                            fu.a(closeable5, (Throwable) null);
                            return j03Var8;
                        case 7:
                            Closeable closeable13 = (Closeable) b30Var.c;
                            rr3 rr3Var = (rr3) b30Var.b;
                            g30 g30Var8 = (g30) b30Var.a;
                            n32.b(obj3);
                            g30Var = g30Var8;
                            obj = obj3;
                            r22 = closeable13;
                            r52 = rr3Var;
                            ja4Var2 = (ja4) obj;
                            if (ja4Var2 instanceof i01) {
                            }
                            return objF;
                        case 8:
                            closeable7 = b30Var.b;
                            n32.b(obj3);
                            j03 j03Var62 = j03.a;
                            fu.a(closeable7, (Throwable) null);
                            return j03Var62;
                        case 9:
                            e = (IllegalArgumentException) b30Var.c;
                            closeable6 = b30Var.b;
                            n32.b(obj3);
                            xs3.a("The allowlist is not a valid encoded string.", e, 4);
                            j03 j03Var9 = j03.a;
                            fu.a(closeable6, (Throwable) null);
                            return j03Var9;
                        case 10:
                            r1 = (Closeable) b30Var.c;
                            r52 = (rr3) b30Var.b;
                            g30Var5 = (g30) b30Var.a;
                            try {
                                try {
                                    n32.b(obj3);
                                    r1 = r1;
                                    r52 = r52;
                                    ng1Var2 = g30Var5.G;
                                    b30Var.a = g30Var5;
                                    b30Var.b = r52;
                                    b30Var.c = r1;
                                    b30Var.d = ng1Var2;
                                    b30Var.g = 12;
                                    objC2 = ng1Var2.c(null, b30Var);
                                    r22 = objC2;
                                    r52 = r52;
                                    if (objC2 != objF) {
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    objF = r52;
                                    r52 = objF;
                                    r52.b(th);
                                    if (!(th instanceof la4)) {
                                    }
                                }
                            } catch (np1 e6) {
                                e = e6;
                                b30Var.a = r52;
                                b30Var.b = r1;
                                b30Var.c = e;
                                b30Var.g = 11;
                                if (g30Var5.a((Exception) e, (r10) b30Var) != objF) {
                                }
                                return objF;
                            }
                            return objF;
                        case 11:
                            e = (np1) b30Var.c;
                            Closeable closeable14 = b30Var.b;
                            n32.b(obj3);
                            closeable8 = closeable14;
                            xs3.a("Allowlist proto deserialization failed.", e, 4);
                            j03 j03Var52 = j03.a;
                            fu.a(closeable8, (Throwable) null);
                            return j03Var52;
                        case 12:
                            ng1Var2 = b30Var.d;
                            Closeable closeable15 = (Closeable) b30Var.c;
                            objF = (rr3) b30Var.b;
                            g30Var6 = (g30) b30Var.a;
                            n32.b(obj3);
                            closeable9 = closeable15;
                            closeable10 = closeable9;
                            ng1 ng1Var42 = ng1Var2;
                            g30Var6.I = false;
                            j03 j03Var42 = j03.a;
                            fu.a(closeable10, (Throwable) null);
                            return j03Var42;
                        default:
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Throwable th11) {
                th = th11;
            }
        } catch (Throwable th12) {
            th = th12;
        }
    }

    public final u00 i() {
        gl glVarZ = u00.z();
        glVarZ.getClass();
        glVarZ.getClass();
        yh1.d dVarJ = glVarZ.j();
        dVarJ.getClass();
        new lo0(dVarJ);
        wc4 wc4Var = this.h.r;
        wc4Var.getClass();
        gl glVarZ2 = u00.z();
        glVarZ2.getClass();
        glVarZ2.getClass();
        w00 w00Var = new w00(glVarZ2);
        lo0 lo0VarB = w00Var.b();
        s00 s00Var = s00.API_READ_SHARED_PREFERENCES_CONSENT_DATA;
        lo0VarB.getClass();
        lo0 lo0VarA = defpackage.af3.a(s00Var, "value", glVarZ2, s00Var, w00Var);
        s00 s00Var2 = s00.API_READ_FLAG_VALUES;
        lo0VarA.getClass();
        lo0 lo0VarA2 = defpackage.af3.a(s00Var2, "value", glVarZ2, s00Var2, w00Var);
        s00 s00Var3 = s00.API_WRITE_FLAG_VALUES;
        lo0VarA2.getClass();
        lo0 lo0VarA3 = defpackage.af3.a(s00Var3, "value", glVarZ2, s00Var3, w00Var);
        s00 s00Var4 = s00.API_READ_CLD_RESPONSE;
        lo0VarA3.getClass();
        lo0 lo0VarA4 = defpackage.af3.a(s00Var4, "value", glVarZ2, s00Var4, w00Var);
        s00 s00Var5 = s00.API_CLEAR_WEBVIEW_COOKIE;
        lo0VarA4.getClass();
        lo0 lo0VarA5 = defpackage.af3.a(s00Var5, "value", glVarZ2, s00Var5, w00Var);
        s00 s00Var6 = s00.API_READ_ANDROID_ID;
        lo0VarA5.getClass();
        lo0 lo0VarA6 = defpackage.af3.a(s00Var6, "value", glVarZ2, s00Var6, w00Var);
        s00 s00Var7 = s00.API_READ_ADVERTISING_ID;
        lo0VarA6.getClass();
        lo0 lo0VarA7 = defpackage.af3.a(s00Var7, "value", glVarZ2, s00Var7, w00Var);
        s00 s00Var8 = s00.API_READ_APP_SET_ID;
        lo0VarA7.getClass();
        lo0 lo0VarA8 = defpackage.af3.a(s00Var8, "value", glVarZ2, s00Var8, w00Var);
        s00 s00Var9 = s00.API_CLEAR_PER_APP_ID_V1;
        lo0VarA8.getClass();
        lo0 lo0VarA9 = defpackage.af3.a(s00Var9, "value", glVarZ2, s00Var9, w00Var);
        s00 s00Var10 = s00.API_CLEAR_PER_APP_ID_V2;
        lo0VarA9.getClass();
        lo0 lo0VarA10 = defpackage.af3.a(s00Var10, "value", glVarZ2, s00Var10, w00Var);
        s00 s00Var11 = s00.API_READ_FIREBASE_APP_ID;
        lo0VarA10.getClass();
        lo0 lo0VarA11 = defpackage.af3.a(s00Var11, "value", glVarZ2, s00Var11, w00Var);
        s00 s00Var12 = s00.API_READ_FIREBASE_APP_INSTANCE_ID;
        lo0VarA11.getClass();
        s00Var12.getClass();
        glVarZ2.h(s00Var12);
        lo0 lo0VarB2 = w00Var.b();
        s00 s00Var13 = s00.API_READ_FIREBASE_AD_EVENT_ID;
        lo0VarB2.getClass();
        lo0 lo0VarA12 = defpackage.af3.a(s00Var13, "value", glVarZ2, s00Var13, w00Var);
        s00 s00Var14 = s00.API_CLEAR_PERSISTENT_CACHE;
        lo0VarA12.getClass();
        s00Var14.getClass();
        glVarZ2.h(s00Var14);
        j03 j03Var = j03.a;
        yh1.c cVarX = w00Var.a().x();
        cVarX.getClass();
        cVarX.getClass();
        List list = (List) wc4Var.a("gads:consent_allowlist_default:string", cVarX, yr.h);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s00 s00VarA = s00.a(((Number) it.next()).intValue());
            if (s00VarA != null) {
                arrayList.add(s00VarA);
            }
        }
        glVarZ.i(arrayList);
        vz0 vz0VarB = glVarZ.b();
        vz0VarB.getClass();
        return (u00) vz0VarB;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        wc4 wc4Var = this.h.r;
        wc4Var.getClass();
        List listO = tv.o(new String[]{"IABTCF_AddtlConsent", "IABConsent_CMPPresent", "IABTCF_CmpSdkID", "IABConsent_ConsentString", "IABTCF_gdprApplies", "IABGPP_HDR_GppString", "IABGPP_GppSID", "gad_has_consent_for_cookies", "IABConsent_ParsedPurposeConsents", "personalized_ad_status", "IABTCF_PolicyVersion", "IABUSPrivacy_String", "IABTCF_PurposeConsents", "gad_rdp", "IABConsent_SubjectToGDPR", "IABTCF_TCString", "IABConsent_ParsedVendorConsents", "UMP_eids"});
        listO.getClass();
        if (bw.P((List) wc4Var.a("gads:sp:consent_keys_list", listO, yr.g), str)) {
            o20 o20Var = this.d;
            n20 n20Var = new n20(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(n20Var, null), 2, (Object) null);
        }
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        return n(this, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0076 A[Catch: JsonSyntaxException -> 0x009c, TRY_LEAVE, TryCatch #2 {JsonSyntaxException -> 0x009c, blocks: (B:30:0x0070, B:32:0x0076), top: B:54:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x008c -> B:36:0x008f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(r10 r10Var) {
        c10 c10Var;
        g30 g30Var;
        Iterator<JsonElement> it;
        g30 g30Var2;
        boolean z;
        if (r10Var instanceof c10) {
            c10Var = (c10) r10Var;
            int i = c10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10Var.e = i - Integer.MIN_VALUE;
            } else {
                c10Var = new c10(this, r10Var);
            }
        }
        Object obj = c10Var.c;
        Object objF = xz0.f();
        int i2 = c10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            try {
            } catch (JsonSyntaxException e) {
                g30Var2 = this;
                e = e;
                e = e;
                this = g30Var2;
                ((as3) this.f).a("JSON fallback consent keys set parsing failure", (Throwable) e);
                return fn.a(false);
            }
            try {
                JsonElement jsonElement = (JsonArray) new Gson().fromJson(this.h.r.f(), JsonArray.class);
                jsonElement.getClass();
                if (!(jsonElement instanceof Collection) || !((Collection) jsonElement).isEmpty()) {
                    Iterator<JsonElement> it2 = jsonElement.iterator();
                    g30Var = this;
                    it = it2;
                    if (it.hasNext()) {
                    }
                }
                z = false;
                return fn.a(!z);
            } catch (JsonSyntaxException e2) {
                e = e2;
                ((as3) this.f).a("JSON fallback consent keys set parsing failure", (Throwable) e);
                return fn.a(false);
            }
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        it = c10Var.b;
        g30Var2 = c10Var.a;
        try {
            n32.b(obj);
            if (!((Boolean) obj).booleanValue()) {
                z = true;
                return fn.a(!z);
            }
            g30Var = g30Var2;
            try {
                if (it.hasNext()) {
                    z = false;
                    return fn.a(!z);
                }
                JsonElement next = it.next();
                next.getClass();
                c10Var.a = g30Var;
                c10Var.b = it;
                c10Var.e = 1;
                Object objA = g30Var.a(next, (r10) c10Var);
                if (objA == objF) {
                    return objF;
                }
                g30Var2 = g30Var;
                obj = objA;
                if (!((Boolean) obj).booleanValue()) {
                }
            } catch (JsonSyntaxException e3) {
                g30 g30Var3 = g30Var;
                e = e3;
                this = g30Var3;
                ((as3) this.f).a("JSON fallback consent keys set parsing failure", (Throwable) e);
                return fn.a(false);
            }
        } catch (JsonSyntaxException e4) {
            e = e4;
            e = e;
            this = g30Var2;
            ((as3) this.f).a("JSON fallback consent keys set parsing failure", (Throwable) e);
            return fn.a(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(r10 r10Var) {
        f10 f10Var;
        g30 g30Var;
        s00 s00Var;
        if (r10Var instanceof f10) {
            f10Var = (f10) r10Var;
            int i = f10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                f10Var.e = i - Integer.MIN_VALUE;
            } else {
                f10Var = new f10(this, r10Var);
            }
        }
        Object obj = f10Var.c;
        Object objF = xz0.f();
        int i2 = f10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_CLEAR_PERSISTENT_CACHE;
            p02 p02Var = this.B;
            f10Var.a = this;
            f10Var.b = s00Var2;
            f10Var.e = 1;
            Object objA = p02Var.a(f10Var);
            if (objA == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = f10Var.b;
            g30Var = f10Var.a;
            n32.b(obj);
        }
        if (((u00) obj).w().contains(s00Var)) {
            o20 o20Var = g30Var.d;
            g10 g10Var = new g10(g30Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(g10Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        if (ads_mobile_sdk.dq0.a(r7, (r10) r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(r10 r10Var) {
        h10 h10Var;
        g30 g30Var;
        s00 s00Var;
        if (r10Var instanceof h10) {
            h10Var = (h10) r10Var;
            int i = h10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                h10Var.e = i - Integer.MIN_VALUE;
            } else {
                h10Var = new h10(this, r10Var);
            }
        }
        Object obj = h10Var.c;
        Object objF = xz0.f();
        int i2 = h10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_CLEAR_EOID;
            p02 p02Var = this.B;
            h10Var.a = this;
            h10Var.b = s00Var2;
            h10Var.e = 1;
            Object objA = p02Var.a(h10Var);
            if (objA != objF) {
                g30Var = this;
                s00Var = s00Var2;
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
        s00Var = h10Var.b;
        g30Var = h10Var.a;
        n32.b(obj);
        if (((u00) obj).w().contains(s00Var)) {
            dq0 dq0Var = g30Var.w;
            h10Var.a = null;
            h10Var.b = null;
            h10Var.e = 2;
            dq0Var.getClass();
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(r10 r10Var) {
        i10 i10Var;
        g30 g30Var;
        s00 s00Var;
        if (r10Var instanceof i10) {
            i10Var = (i10) r10Var;
            int i = i10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                i10Var.e = i - Integer.MIN_VALUE;
            } else {
                i10Var = new i10(this, r10Var);
            }
        }
        Object obj = i10Var.c;
        Object objF = xz0.f();
        int i2 = i10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_CLEAR_PER_APP_ID_V1;
            p02 p02Var = this.B;
            i10Var.a = this;
            i10Var.b = s00Var2;
            i10Var.e = 1;
            Object objA = p02Var.a(i10Var);
            if (objA == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = i10Var.b;
            g30Var = i10Var.a;
            n32.b(obj);
        }
        if (((u00) obj).w().contains(s00Var)) {
            g30Var.l.a();
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(r10 r10Var) {
        j10 j10Var;
        g30 g30Var;
        s00 s00Var;
        if (r10Var instanceof j10) {
            j10Var = (j10) r10Var;
            int i = j10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                j10Var.e = i - Integer.MIN_VALUE;
            } else {
                j10Var = new j10(this, r10Var);
            }
        }
        Object obj = j10Var.c;
        Object objF = xz0.f();
        int i2 = j10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_CLEAR_PER_APP_ID_V2;
            p02 p02Var = this.B;
            j10Var.a = this;
            j10Var.b = s00Var2;
            j10Var.e = 1;
            Object objA = p02Var.a(j10Var);
            if (objA == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = j10Var.b;
            g30Var = j10Var.a;
            n32.b(obj);
        }
        if (((u00) obj).w().contains(s00Var)) {
            g30Var.l.b();
        }
        return j03.a;
    }

    public final String g() {
        this.p.getClass();
        return String.valueOf(d02.a.g(Integer.MAX_VALUE));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
    
        if (r8 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object i(g30 g30Var, r10 r10Var) {
        d20 d20Var;
        g30 g30Var2;
        s00 s00Var;
        if (r10Var instanceof d20) {
            d20Var = (d20) r10Var;
            int i = d20Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                d20Var.e = i - Integer.MIN_VALUE;
            } else {
                d20Var = new d20(g30Var, r10Var);
            }
        }
        Object objA = d20Var.c;
        Object objF = xz0.f();
        int i2 = d20Var.e;
        if (i2 == 0) {
            n32.b(objA);
            s00 s00Var2 = s00.API_READ_SESSION_ID;
            p02 p02Var = g30Var.B;
            d20Var.a = g30Var;
            d20Var.b = s00Var2;
            d20Var.e = 1;
            Object objA2 = p02Var.a(d20Var);
            if (objA2 != objF) {
                g30Var2 = g30Var;
                s00Var = s00Var2;
                objA = objA2;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return (String) objA;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        s00Var = d20Var.b;
        g30Var2 = d20Var.a;
        n32.b(objA);
        if (!((u00) objA).w().contains(s00Var)) {
            return null;
        }
        p02 p02Var2 = g30Var2.F;
        d20Var.a = null;
        d20Var.b = null;
        d20Var.e = 2;
        objA = p02Var2.a(d20Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e4 A[Catch: all -> 0x01bf, TRY_LEAVE, TryCatch #15 {all -> 0x01bf, blocks: (B:95:0x01ac, B:97:0x01b3, B:99:0x01b7, B:101:0x01bb, B:104:0x01c1, B:106:0x01c5, B:108:0x01c9, B:110:0x01cd, B:111:0x01ce, B:112:0x01d3, B:113:0x01d4, B:114:0x01db, B:115:0x01dc, B:116:0x01e3, B:117:0x01e4), top: B:219:0x01ac }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x020e A[Catch: all -> 0x021f, TryCatch #17 {all -> 0x021f, blocks: (B:28:0x006f, B:127:0x0208, B:129:0x020e, B:134:0x0222, B:136:0x0226), top: B:222:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0222 A[Catch: all -> 0x021f, TryCatch #17 {all -> 0x021f, blocks: (B:28:0x006f, B:127:0x0208, B:129:0x020e, B:134:0x0222, B:136:0x0226), top: B:222:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x028d A[Catch: all -> 0x0299, TryCatch #11 {all -> 0x0299, blocks: (B:166:0x0286, B:168:0x028d, B:170:0x0291, B:172:0x0295, B:175:0x029b, B:177:0x029f, B:179:0x02a3, B:181:0x02a7, B:182:0x02a8, B:183:0x02ad, B:184:0x02ae, B:185:0x02b5, B:186:0x02b6, B:187:0x02bd, B:188:0x02be), top: B:212:0x0286 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02be A[Catch: all -> 0x0299, TRY_LEAVE, TryCatch #11 {all -> 0x0299, blocks: (B:166:0x0286, B:168:0x028d, B:170:0x0291, B:172:0x0295, B:175:0x029b, B:177:0x029f, B:179:0x02a3, B:181:0x02a7, B:182:0x02a8, B:183:0x02ad, B:184:0x02ae, B:185:0x02b5, B:186:0x02b6, B:187:0x02bd, B:188:0x02be), top: B:212:0x0286 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136 A[Catch: all -> 0x0147, TryCatch #5 {all -> 0x0147, blocks: (B:46:0x00b3, B:59:0x0130, B:61:0x0136, B:66:0x014a, B:68:0x014e), top: B:203:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014a A[Catch: all -> 0x0147, TryCatch #5 {all -> 0x0147, blocks: (B:46:0x00b3, B:59:0x0130, B:61:0x0136, B:66:0x014a, B:68:0x014e), top: B:203:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b3 A[Catch: all -> 0x01bf, TryCatch #15 {all -> 0x01bf, blocks: (B:95:0x01ac, B:97:0x01b3, B:99:0x01b7, B:101:0x01bb, B:104:0x01c1, B:106:0x01c5, B:108:0x01c9, B:110:0x01cd, B:111:0x01ce, B:112:0x01d3, B:113:0x01d4, B:114:0x01db, B:115:0x01dc, B:116:0x01e3, B:117:0x01e4), top: B:219:0x01ac }] */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v29, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v31, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v35, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v49, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v50, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v55 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r13v57 */
    /* JADX WARN: Type inference failed for: r13v60 */
    /* JADX WARN: Type inference failed for: r13v63 */
    /* JADX WARN: Type inference failed for: r13v64 */
    /* JADX WARN: Type inference failed for: r13v65 */
    /* JADX WARN: Type inference failed for: r13v66 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(g30 g30Var, r10 r10Var) {
        c30 c30Var;
        rr3 rr3Var;
        CancellationException th;
        rr3 rr3Var2;
        g30 g30Var2;
        rr3 rr3Var3;
        CancellationException th2;
        rr3 rr3Var4;
        g30 g30Var3;
        tu2 tu2Var;
        ja4 ja4Var;
        ?? r13;
        rr3 rr3Var5;
        ng1 ng1Var;
        g30 g30Var4;
        rr3 rr3Var6;
        ?? r2;
        ng1 ng1Var2;
        rr3 rr3Var7;
        ja4 ja4Var2;
        ?? r132;
        rr3 rr3Var8;
        g30 g30Var5;
        ng1 ng1Var3;
        rr3 rr3Var9;
        ?? r22;
        ng1 ng1Var4;
        g30Var.getClass();
        if (r10Var instanceof c30) {
            c30Var = (c30) r10Var;
            int i = c30Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                c30Var.g = i - Integer.MIN_VALUE;
            } else {
                c30Var = new c30(g30Var, r10Var);
            }
        }
        Object obj = c30Var.e;
        Object objF = xz0.f();
        switch (c30Var.g) {
            case 0:
                n32.b(obj);
                wc4 wc4Var = g30Var.h.r;
                wc4Var.getClass();
                a aVar = s80.b;
                long jW = ((s80) wc4Var.a("gads:consent_update_delay", hc4.a(5, defpackage.w80.e, "gads:consent_update_delay", "key"), yr.l)).W();
                c30Var.a = g30Var;
                c30Var.g = 1;
                if (t50.b(jW, c30Var) != objF) {
                    g83 g83Var = g30Var.o;
                    s11 s11Var = s11.CUI_NAME_CONSENT_UPDATE_FOR_CSRB;
                    List listL = tv.l();
                    ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                    if (hs3.b().a != null) {
                        tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                        try {
                            c30Var.a = g30Var;
                            c30Var.b = tu2VarA;
                            c30Var.c = tu2VarA;
                            c30Var.g = 2;
                            Object objF2 = f(g30Var, c30Var);
                            if (objF2 != objF) {
                                g30Var3 = g30Var;
                                tu2 tu2Var2 = tu2VarA;
                                obj = objF2;
                                rr3Var3 = tu2Var2;
                                tu2Var = tu2Var2;
                                ja4Var = (ja4) obj;
                                if (ja4Var instanceof q01) {
                                    r13 = tu2Var;
                                    if (ja4Var instanceof i01) {
                                        c30Var.a = g30Var3;
                                        c30Var.b = rr3Var3;
                                        c30Var.c = tu2Var;
                                        c30Var.g = 4;
                                        r13 = tu2Var;
                                        if (g30Var3.N(c30Var) != objF) {
                                        }
                                    }
                                    ng1Var = g30Var3.G;
                                    c30Var.a = g30Var3;
                                    c30Var.b = rr3Var3;
                                    c30Var.c = r13;
                                    c30Var.d = ng1Var;
                                    c30Var.g = 5;
                                    if (ng1Var.c(null, c30Var) != objF) {
                                    }
                                } else {
                                    c30Var.a = g30Var3;
                                    c30Var.b = rr3Var3;
                                    c30Var.c = tu2Var;
                                    c30Var.g = 3;
                                    r13 = tu2Var;
                                    if (g30Var3.M(c30Var) != objF) {
                                        ng1Var = g30Var3.G;
                                        c30Var.a = g30Var3;
                                        c30Var.b = rr3Var3;
                                        c30Var.c = r13;
                                        c30Var.d = ng1Var;
                                        c30Var.g = 5;
                                        if (ng1Var.c(null, c30Var) != objF) {
                                            g30Var4 = g30Var3;
                                            rr3Var6 = rr3Var3;
                                            r2 = r13;
                                            ng1Var2 = ng1Var;
                                            try {
                                                g30Var4.I = false;
                                                j03 j03Var = j03.a;
                                                ng1Var2.b(null);
                                                c30Var.a = rr3Var6;
                                                try {
                                                    c30Var.b = r2;
                                                    c30Var.c = null;
                                                    c30Var.d = null;
                                                    c30Var.g = 6;
                                                    if (g30Var4.A(c30Var) != objF) {
                                                        r13 = r2;
                                                        rr3Var5 = rr3Var6;
                                                        j03 j03Var2 = j03.a;
                                                        fu.a((Closeable) r13, (Throwable) null);
                                                        return j03.a;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    th2 = th;
                                                    rr3Var4 = r2;
                                                    rr3Var3 = rr3Var6;
                                                    try {
                                                        rr3Var3.b(th2);
                                                        if (th2 instanceof la4) {
                                                        }
                                                    } finally {
                                                    }
                                                }
                                            } finally {
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            rr3Var3 = tu2VarA;
                            th2 = th4;
                            rr3Var4 = rr3Var3;
                            rr3Var3.b(th2);
                            if (th2 instanceof la4) {
                            }
                        }
                    } else {
                        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                        try {
                            c30Var.a = g30Var;
                            c30Var.b = rr3VarA;
                            c30Var.c = rr3VarA;
                            c30Var.g = 7;
                            Object objF3 = f(g30Var, c30Var);
                            if (objF3 != objF) {
                                g30Var2 = g30Var;
                                rr3 rr3Var10 = rr3VarA;
                                obj = objF3;
                                rr3Var = rr3Var10;
                                rr3Var7 = rr3Var10;
                                ja4Var2 = (ja4) obj;
                                if (ja4Var2 instanceof q01) {
                                    r132 = rr3Var7;
                                    if (ja4Var2 instanceof i01) {
                                        c30Var.a = g30Var2;
                                        c30Var.b = rr3Var;
                                        c30Var.c = rr3Var7;
                                        c30Var.g = 9;
                                        r132 = rr3Var7;
                                        if (g30Var2.N(c30Var) != objF) {
                                        }
                                    }
                                    g30Var5 = g30Var2;
                                    ng1Var3 = g30Var5.G;
                                    c30Var.a = g30Var5;
                                    c30Var.b = rr3Var;
                                    c30Var.c = r132;
                                    c30Var.d = ng1Var3;
                                    c30Var.g = 10;
                                    if (ng1Var3.c(null, c30Var) != objF) {
                                    }
                                } else {
                                    c30Var.a = g30Var2;
                                    c30Var.b = rr3Var;
                                    c30Var.c = rr3Var7;
                                    c30Var.g = 8;
                                    r132 = rr3Var7;
                                    if (g30Var2.M(c30Var) != objF) {
                                        g30Var5 = g30Var2;
                                        ng1Var3 = g30Var5.G;
                                        c30Var.a = g30Var5;
                                        c30Var.b = rr3Var;
                                        c30Var.c = r132;
                                        c30Var.d = ng1Var3;
                                        c30Var.g = 10;
                                        if (ng1Var3.c(null, c30Var) != objF) {
                                            rr3Var9 = rr3Var;
                                            r22 = r132;
                                            ng1Var4 = ng1Var3;
                                            try {
                                                g30Var5.I = false;
                                                j03 j03Var3 = j03.a;
                                                ng1Var4.b(null);
                                                c30Var.a = rr3Var9;
                                                try {
                                                    c30Var.b = r22;
                                                    c30Var.c = null;
                                                    c30Var.d = null;
                                                    c30Var.g = 11;
                                                    if (g30Var5.A(c30Var) != objF) {
                                                        r132 = r22;
                                                        rr3Var8 = rr3Var9;
                                                        j03 j03Var4 = j03.a;
                                                        fu.a((Closeable) r132, (Throwable) null);
                                                        return j03.a;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    th = th;
                                                    rr3Var2 = r22;
                                                    rr3Var = rr3Var9;
                                                    try {
                                                        rr3Var.b(th);
                                                        if (th instanceof la4) {
                                                        }
                                                    } finally {
                                                        try {
                                                            throw th;
                                                        } finally {
                                                        }
                                                    }
                                                }
                                            } finally {
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th6) {
                            rr3Var = rr3VarA;
                            th = th6;
                            rr3Var2 = rr3Var;
                            rr3Var.b(th);
                            if (th instanceof la4) {
                            }
                        }
                    }
                }
                return objF;
            case 1:
                g30Var = (g30) c30Var.a;
                n32.b(obj);
                g83 g83Var2 = g30Var.o;
                s11 s11Var2 = s11.CUI_NAME_CONSENT_UPDATE_FOR_CSRB;
                List listL2 = tv.l();
                ks3 ks3Var2 = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a != null) {
                }
                return objF;
            case 2:
                ?? r133 = c30Var.c;
                rr3Var3 = (rr3) c30Var.b;
                g30Var3 = (g30) c30Var.a;
                try {
                    n32.b(obj);
                    tu2Var = r133;
                    ja4Var = (ja4) obj;
                    if (ja4Var instanceof q01) {
                    }
                } catch (Throwable th7) {
                    th2 = th7;
                    rr3Var4 = r133;
                    rr3Var3.b(th2);
                    if (th2 instanceof la4) {
                    }
                }
                break;
            case 3:
            case 4:
                r13 = c30Var.c;
                rr3Var3 = (rr3) c30Var.b;
                g30Var3 = (g30) c30Var.a;
                try {
                    n32.b(obj);
                    r13 = r13;
                    ng1Var = g30Var3.G;
                    c30Var.a = g30Var3;
                    c30Var.b = rr3Var3;
                    c30Var.c = r13;
                    c30Var.d = ng1Var;
                    c30Var.g = 5;
                    if (ng1Var.c(null, c30Var) != objF) {
                    }
                    return objF;
                } catch (Throwable th8) {
                    th2 = th8;
                    rr3Var5 = rr3Var3;
                    rr3Var3 = rr3Var5;
                    rr3Var4 = r13;
                    rr3Var3.b(th2);
                    if (th2 instanceof la4) {
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            rr3Var3.a(th2);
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
                }
            case 5:
                ng1Var2 = c30Var.d;
                r2 = c30Var.c;
                rr3Var6 = (rr3) c30Var.b;
                g30Var4 = (g30) c30Var.a;
                try {
                    n32.b(obj);
                    g30Var4.I = false;
                    j03 j03Var5 = j03.a;
                    ng1Var2.b(null);
                    c30Var.a = rr3Var6;
                    c30Var.b = r2;
                    c30Var.c = null;
                    c30Var.d = null;
                    c30Var.g = 6;
                    if (g30Var4.A(c30Var) != objF) {
                    }
                    return objF;
                } catch (Throwable th9) {
                    th = th9;
                    th2 = th;
                    rr3Var4 = r2;
                    rr3Var3 = rr3Var6;
                    rr3Var3.b(th2);
                    if (th2 instanceof la4) {
                    }
                }
                break;
            case 6:
                r13 = c30Var.b;
                rr3Var5 = (rr3) c30Var.a;
                try {
                    n32.b(obj);
                    r13 = r13;
                    j03 j03Var22 = j03.a;
                    fu.a((Closeable) r13, (Throwable) null);
                    return j03.a;
                } catch (Throwable th10) {
                    th2 = th10;
                    rr3Var3 = rr3Var5;
                    rr3Var4 = r13;
                    rr3Var3.b(th2);
                    if (th2 instanceof la4) {
                    }
                }
                break;
            case 7:
                ?? r134 = c30Var.c;
                rr3Var = (rr3) c30Var.b;
                g30Var2 = (g30) c30Var.a;
                try {
                    n32.b(obj);
                    rr3Var7 = r134;
                    ja4Var2 = (ja4) obj;
                    if (ja4Var2 instanceof q01) {
                    }
                } catch (Throwable th11) {
                    th = th11;
                    rr3Var2 = r134;
                    rr3Var.b(th);
                    if (th instanceof la4) {
                    }
                }
                break;
            case 8:
            case 9:
                r132 = c30Var.c;
                rr3Var = (rr3) c30Var.b;
                g30Var2 = (g30) c30Var.a;
                try {
                    n32.b(obj);
                    r132 = r132;
                    g30Var5 = g30Var2;
                    ng1Var3 = g30Var5.G;
                    c30Var.a = g30Var5;
                    c30Var.b = rr3Var;
                    c30Var.c = r132;
                    c30Var.d = ng1Var3;
                    c30Var.g = 10;
                    if (ng1Var3.c(null, c30Var) != objF) {
                    }
                    return objF;
                } catch (Throwable th12) {
                    th = th12;
                    rr3Var8 = rr3Var;
                    rr3Var = rr3Var8;
                    rr3Var2 = r132;
                    rr3Var.b(th);
                    if (th instanceof la4) {
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            rr3Var.a(th);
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
            case 10:
                ng1Var4 = c30Var.d;
                r22 = c30Var.c;
                rr3Var9 = (rr3) c30Var.b;
                g30Var5 = (g30) c30Var.a;
                try {
                    n32.b(obj);
                    g30Var5.I = false;
                    j03 j03Var32 = j03.a;
                    ng1Var4.b(null);
                    c30Var.a = rr3Var9;
                    c30Var.b = r22;
                    c30Var.c = null;
                    c30Var.d = null;
                    c30Var.g = 11;
                    if (g30Var5.A(c30Var) != objF) {
                    }
                    return objF;
                } catch (Throwable th13) {
                    th = th13;
                    th = th;
                    rr3Var2 = r22;
                    rr3Var = rr3Var9;
                    rr3Var.b(th);
                    if (th instanceof la4) {
                    }
                }
                break;
            case 11:
                r132 = c30Var.b;
                rr3Var8 = (rr3) c30Var.a;
                try {
                    n32.b(obj);
                    r132 = r132;
                    j03 j03Var42 = j03.a;
                    fu.a((Closeable) r132, (Throwable) null);
                    return j03.a;
                } catch (Throwable th14) {
                    th = th14;
                    rr3Var = rr3Var8;
                    rr3Var2 = r132;
                    rr3Var.b(th);
                    if (th instanceof la4) {
                    }
                }
                break;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public static boolean a(Bundle bundle, Bundle bundle2) {
        bundle.getClass();
        bundle2.getClass();
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        Set<String> setKeySet = bundle.keySet();
        Set<String> setKeySet2 = bundle2.keySet();
        setKeySet2.getClass();
        if (!setKeySet.containsAll(setKeySet2)) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle)) {
                if (!a((Bundle) obj, (Bundle) obj2)) {
                    return false;
                }
            } else if (!vz0.a(obj, obj2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(u00 u00Var, r10 r10Var) {
        d10 d10Var;
        if (r10Var instanceof d10) {
            d10Var = (d10) r10Var;
            int i = d10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                d10Var.e = i - Integer.MIN_VALUE;
            } else {
                d10Var = new d10(this, r10Var);
            }
        }
        Object objA = d10Var.c;
        Object objF = xz0.f();
        int i2 = d10Var.e;
        if (i2 == 0) {
            n32.b(objA);
            p02 p02Var = this.B;
            d10Var.a = this;
            d10Var.b = u00Var;
            d10Var.e = 1;
            objA = p02Var.a(d10Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u00Var = d10Var.b;
            this = d10Var.a;
            n32.b(objA);
        }
        u00 u00Var2 = (u00) objA;
        if (u00Var2.v() > 0 && !vz0.a(u00Var2, u00Var)) {
            o20 o20Var = this.d;
            e10 e10Var = new e10(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(e10Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
    
        if (r13.h0(r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(g30 g30Var, boolean z, boolean z2, r10 r10Var) {
        p20 p20Var;
        ng1 ng1Var;
        if (r10Var instanceof p20) {
            p20Var = (p20) r10Var;
            int i = p20Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                p20Var.g = i - Integer.MIN_VALUE;
            } else {
                p20Var = new p20(g30Var, r10Var);
            }
        }
        Object obj = p20Var.e;
        Object objF = xz0.f();
        int i2 = p20Var.g;
        boolean z3 = true;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = g30Var.G;
                p20Var.a = g30Var;
                p20Var.b = ng1Var;
                p20Var.c = z;
                p20Var.d = z2;
                p20Var.g = 1;
                if (ng1Var.c(null, p20Var) != objF) {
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
            z2 = p20Var.d;
            z = p20Var.c;
            ng1 ng1Var2 = p20Var.b;
            g30 g30Var2 = p20Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            g30Var = g30Var2;
            b21 b21Var = g30Var.H;
            if (b21Var != null) {
                a.a(b21Var, (CancellationException) null, 1, (Object) null);
            }
            if (!g30Var.I && !z) {
                z3 = false;
            }
            g30Var.I = z3;
            o20 o20Var = g30Var.d;
            q20 q20Var = new q20(g30Var, z3, z2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            b21 b21VarD = zn.d(o20Var, sb0Var, (s20) null, new ws3(q20Var, null), 2, (Object) null);
            g30Var.H = b21VarD;
            ng1Var.b(null);
            p20Var.a = null;
            p20Var.b = null;
            p20Var.g = 2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [ads_mobile_sdk.m10, r10] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [ads_mobile_sdk.g30] */
    /* JADX WARN: Type inference failed for: r9v7, types: [ng1] */
    /* JADX WARN: Type inference failed for: r9v8, types: [ng1] */
    /* JADX WARN: Type inference failed for: r9v9, types: [ng1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JsonElement jsonElement, r10 r10Var) {
        ?? m10Var;
        Exception e;
        String strR;
        String str;
        String str2;
        ng1 ng1Var;
        String str3;
        String str4;
        ng1 ng1Var2;
        int i;
        ng1 ng1Var3;
        boolean z;
        if (r10Var instanceof m10) {
            m10 m10Var2 = (m10) r10Var;
            int i2 = m10Var2.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m10Var2.g = i2 - Integer.MIN_VALUE;
                m10Var = m10Var2;
            } else {
                m10Var = new m10(this, r10Var);
            }
        }
        Object obj = m10Var.e;
        Object objF = xz0.f();
        int i3 = m10Var.g;
        boolean z2 = true;
        try {
            if (i3 == 0) {
                n32.b(obj);
                try {
                    JsonObject jsonObjectI = jsonElement.i();
                    String strR2 = jsonObjectI.E("consent_key").r();
                    strR = jsonObjectI.E("consent_value_match").r();
                    int iG = jsonObjectI.E("consent_value_type").g();
                    o30 o30Var = o30.b;
                    try {
                        if (iG == 0) {
                            ?? r9 = this.x;
                            m10Var.a = this;
                            m10Var.b = strR2;
                            m10Var.c = strR;
                            m10Var.d = r9;
                            m10Var.g = 1;
                            if (r9.c(null, m10Var) != objF) {
                                m10Var = this;
                                ng1Var = r9;
                                str3 = strR2;
                                str4 = strR;
                                boolean zA = vz0.a(m10Var.y.getString(str3), str4);
                                ng1Var.b(null);
                                z2 = zA;
                            }
                        } else if (iG == 1) {
                            ?? r92 = this.x;
                            m10Var.a = this;
                            m10Var.b = strR2;
                            m10Var.c = strR;
                            m10Var.d = r92;
                            m10Var.g = 2;
                            if (r92.c(null, m10Var) != objF) {
                                str2 = strR2;
                                ng1Var2 = r92;
                                i = this.y.getInt(str2, -1);
                                ng1Var2.b(null);
                                strR.getClass();
                                if (i != Integer.parseInt(strR)) {
                                }
                            }
                        } else {
                            if (iG == 2) {
                                ?? r93 = this.x;
                                m10Var.a = this;
                                m10Var.b = strR2;
                                m10Var.c = strR;
                                m10Var.d = r93;
                                m10Var.g = 3;
                                if (r93.c(null, m10Var) != objF) {
                                    str = strR2;
                                    ng1Var3 = r93;
                                    z = this.y.getBoolean(str);
                                    ng1Var3.b(null);
                                    if (z == Boolean.parseBoolean(strR)) {
                                    }
                                }
                            }
                            z2 = false;
                        }
                        return objF;
                    } catch (Exception e2) {
                        e = e2;
                        ((as3) this.f).a("Error while parsing JSON shared preference key match object", (Throwable) e);
                        return fn.a(z2);
                    }
                } catch (Exception e3) {
                    m10Var = this;
                    e = e3;
                    e = e;
                    this = m10Var;
                    ((as3) this.f).a("Error while parsing JSON shared preference key match object", (Throwable) e);
                    return fn.a(z2);
                }
            }
            if (i3 == 1) {
                ng1Var = m10Var.d;
                str4 = m10Var.c;
                str3 = m10Var.b;
                g30 g30Var = m10Var.a;
                n32.b(obj);
                m10Var = g30Var;
                try {
                    boolean zA2 = vz0.a(m10Var.y.getString(str3), str4);
                    ng1Var.b(null);
                    z2 = zA2;
                } finally {
                }
            } else if (i3 == 2) {
                ng1 ng1Var4 = m10Var.d;
                String str5 = m10Var.c;
                str2 = m10Var.b;
                g30 g30Var2 = m10Var.a;
                n32.b(obj);
                strR = str5;
                ng1Var2 = ng1Var4;
                this = g30Var2;
                try {
                    i = this.y.getInt(str2, -1);
                    ng1Var2.b(null);
                    strR.getClass();
                    if (i != Integer.parseInt(strR)) {
                    }
                } finally {
                }
            } else {
                if (i3 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1 ng1Var5 = m10Var.d;
                String str6 = m10Var.c;
                str = m10Var.b;
                g30 g30Var3 = m10Var.a;
                n32.b(obj);
                strR = str6;
                ng1Var3 = ng1Var5;
                this = g30Var3;
                try {
                    z = this.y.getBoolean(str);
                    ng1Var3.b(null);
                    if (z == Boolean.parseBoolean(strR)) {
                        z2 = false;
                    }
                } finally {
                }
            }
        } catch (Exception e4) {
            e = e4;
            e = e;
            this = m10Var;
            ((as3) this.f).a("Error while parsing JSON shared preference key match object", (Throwable) e);
            return fn.a(z2);
        }
        return fn.a(z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if (r12.A(r0) != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        if (b(r12, true, false, r0) != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(u00 u00Var, r10 r10Var) {
        y20 y20Var;
        if (r10Var instanceof y20) {
            y20Var = (y20) r10Var;
            int i = y20Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                y20Var.d = i - Integer.MIN_VALUE;
            } else {
                y20Var = new y20(this, r10Var);
            }
        }
        Object obj = y20Var.b;
        Object objF = xz0.f();
        int i2 = y20Var.d;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = this.h;
            if (!ex0Var.w && ex0Var.x <= 0.0d) {
                p02 p02Var = this.B;
                y20Var.a = this;
                y20Var.d = 3;
                if (p02Var.a(u00Var, y20Var) != objF) {
                    y20Var.a = null;
                    y20Var.d = 4;
                }
            } else {
                p02 p02Var2 = this.B;
                y20Var.a = this;
                y20Var.d = 1;
                if (p02Var2.a(u00Var, y20Var) != objF) {
                    y20Var.a = null;
                    y20Var.d = 2;
                    this.getClass();
                }
            }
            return objF;
        }
        if (i2 == 1) {
            this = y20Var.a;
            n32.b(obj);
            y20Var.a = null;
            y20Var.d = 2;
            this.getClass();
        } else {
            if (i2 == 2) {
                n32.b(obj);
                return j03.a;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = y20Var.a;
            n32.b(obj);
            y20Var.a = null;
            y20Var.d = 4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, r10 r10Var) {
        z20 z20Var;
        g30 g30Var;
        s00 s00Var;
        CookieManager cookieManager;
        if (r10Var instanceof z20) {
            z20Var = (z20) r10Var;
            int i = z20Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                z20Var.f = i - Integer.MIN_VALUE;
            } else {
                z20Var = new z20(this, r10Var);
            }
        }
        Object obj = z20Var.d;
        Object objF = xz0.f();
        int i2 = z20Var.f;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_SET_WEBVIEW_COOKIE;
            p02 p02Var = this.B;
            z20Var.a = this;
            z20Var.b = str;
            z20Var.c = s00Var2;
            z20Var.f = 1;
            Object objA = p02Var.a(z20Var);
            if (objA == objF) {
                return objF;
            }
            g30Var = this;
            s00Var = s00Var2;
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s00Var = z20Var.c;
            str = z20Var.b;
            g30Var = z20Var.a;
            n32.b(obj);
        }
        if (((u00) obj).w().contains(s00Var) && (cookieManager = g30Var.D) != null) {
            cookieManager.setCookie(g30Var.h.Q0(), str);
        }
        return j03.a;
    }

    public final void a(Map map, JsonElement jsonElement, Bundle bundle) {
        map.getClass();
        jsonElement.getClass();
        bundle.getClass();
        try {
            JsonObject jsonObjectI = jsonElement.i();
            JsonElement jsonElementE = jsonObjectI.E("bk");
            String strR = jsonElementE != null ? jsonElementE.r() : null;
            JsonElement jsonElementE2 = jsonObjectI.E("sk");
            String strR2 = jsonElementE2 != null ? jsonElementE2.r() : null;
            JsonElement jsonElementE3 = jsonObjectI.E("type");
            Integer numValueOf = jsonElementE3 != null ? Integer.valueOf(jsonElementE3.g()) : null;
            Object obj = map.get(strR2);
            o30 o30Var = o30.b;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                if (obj instanceof String) {
                    bundle.putString(strR, (String) obj);
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                if (obj instanceof Integer) {
                    bundle.putInt(strR, ((Number) obj).intValue());
                    return;
                } else if (obj instanceof Long) {
                    bundle.putLong(strR, ((Number) obj).longValue());
                    return;
                } else {
                    if (obj instanceof Float) {
                        bundle.putFloat(strR, ((Number) obj).floatValue());
                        return;
                    }
                    return;
                }
            }
            if (numValueOf != null && numValueOf.intValue() == 2 && (obj instanceof Boolean)) {
                bundle.putBoolean(strR, ((Boolean) obj).booleanValue());
            }
        } catch (IllegalStateException e) {
            ((as3) this.f).a("JSON shared preference consent key object parsing failure", (Throwable) e);
        } catch (NumberFormatException e2) {
            ((as3) this.f).a("JSON shared preference consent key object parsing failure", (Throwable) e2);
        } catch (UnsupportedOperationException e3) {
            ((as3) this.f).a("JSON shared preference consent key object parsing failure", (Throwable) e3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        if (ads_mobile_sdk.dq0.b(r7, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(g30 g30Var, r10 r10Var) {
        n10 n10Var;
        g30 g30Var2;
        s00 s00Var;
        if (r10Var instanceof n10) {
            n10Var = (n10) r10Var;
            int i = n10Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                n10Var.e = i - Integer.MIN_VALUE;
            } else {
                n10Var = new n10(g30Var, r10Var);
            }
        }
        Object obj = n10Var.c;
        Object objF = xz0.f();
        int i2 = n10Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_READ_EOID;
            p02 p02Var = g30Var.B;
            n10Var.a = g30Var;
            n10Var.b = s00Var2;
            n10Var.e = 1;
            Object objA = p02Var.a(n10Var);
            if (objA != objF) {
                g30Var2 = g30Var;
                s00Var = s00Var2;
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
        s00Var = n10Var.b;
        g30Var2 = n10Var.a;
        n32.b(obj);
        if (((u00) obj).w().contains(s00Var)) {
            dq0 dq0Var = g30Var2.w;
            n10Var.a = null;
            n10Var.b = null;
            n10Var.e = 2;
            dq0Var.getClass();
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Exception exc, r10 r10Var) {
        i20 i20Var;
        if (r10Var instanceof i20) {
            i20Var = (i20) r10Var;
            int i = i20Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                i20Var.d = i - Integer.MIN_VALUE;
            } else {
                i20Var = new i20(this, r10Var);
            }
        }
        Object obj = i20Var.b;
        Object objF = xz0.f();
        int i2 = i20Var.d;
        if (i2 == 0) {
            n32.b(obj);
            u00 u00VarI = i();
            i20Var.a = exc;
            i20Var.d = 1;
            if (b(u00VarI, (r10) i20Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            exc = i20Var.a;
            n32.b(obj);
        }
        exc.getClass();
        rr3 rr3VarA = hs3.a();
        rr3VarA.e().m = false;
        if (exc != null) {
            rr3VarA.a(exc);
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(i01 i01Var, r10 r10Var) {
        j20 j20Var;
        if (r10Var instanceof j20) {
            j20Var = (j20) r10Var;
            int i = j20Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                j20Var.d = i - Integer.MIN_VALUE;
            } else {
                j20Var = new j20(this, r10Var);
            }
        }
        Object obj = j20Var.b;
        Object objF = xz0.f();
        int i2 = j20Var.d;
        if (i2 == 0) {
            n32.b(obj);
            if ((i01Var instanceof j01) && (((j01) i01Var).c instanceof CancellationException)) {
                return j03.a;
            }
            u00 u00VarI = i();
            j20Var.a = i01Var;
            j20Var.d = 1;
            if (b(u00VarI, (r10) j20Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i01Var = j20Var.a;
            n32.b(obj);
        }
        xs3.a(i01Var, false);
        return j03.a;
    }

    public static Object a(g30 g30Var, boolean z, r10 r10Var, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        g30Var.getClass();
        return b(g30Var, z, true, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (ads_mobile_sdk.jw0.a(r7, r8, r9, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(g30 g30Var, String str, String str2, r10 r10Var) {
        a30 a30Var;
        g30 g30Var2;
        s00 s00Var;
        if (r10Var instanceof a30) {
            a30Var = (a30) r10Var;
            int i = a30Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                a30Var.g = i - Integer.MIN_VALUE;
            } else {
                a30Var = new a30(g30Var, r10Var);
            }
        }
        Object obj = a30Var.e;
        Object objF = xz0.f();
        int i2 = a30Var.g;
        if (i2 == 0) {
            n32.b(obj);
            s00 s00Var2 = s00.API_WRITE_PERSISTENT_SDK_CORE_DATA;
            p02 p02Var = g30Var.B;
            a30Var.a = g30Var;
            a30Var.b = str;
            a30Var.c = str2;
            a30Var.d = s00Var2;
            a30Var.g = 1;
            Object objA = p02Var.a(a30Var);
            if (objA != objF) {
                g30Var2 = g30Var;
                s00Var = s00Var2;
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
        s00Var = a30Var.d;
        str2 = a30Var.c;
        str = a30Var.b;
        g30Var2 = a30Var.a;
        n32.b(obj);
        if (((u00) obj).w().contains(s00Var)) {
            jw0 jw0Var = g30Var2.t;
            a30Var.a = null;
            a30Var.b = null;
            a30Var.c = null;
            a30Var.d = null;
            a30Var.g = 2;
            jw0Var.getClass();
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(g30 g30Var, String str, long j, r10 r10Var) {
        d30 d30Var;
        if (r10Var instanceof d30) {
            d30Var = (d30) r10Var;
            int i = d30Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                d30Var.d = i - Integer.MIN_VALUE;
            } else {
                d30Var = new d30(g30Var, r10Var);
            }
        }
        Object objA = d30Var.b;
        Object objF = xz0.f();
        int i2 = d30Var.d;
        if (i2 == 0) {
            n32.b(objA);
            dq0 dq0Var = g30Var.w;
            d30Var.a = g30Var;
            d30Var.d = 1;
            dq0Var.getClass();
            objA = dq0.a(dq0Var, str, j, d30Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g30Var = d30Var.a;
            n32.b(objA);
        }
        xp0 xp0Var = (xp0) objA;
        ex0 ex0Var = g30Var.h;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("enableDeleteWebEoid", Boolean.FALSE, yr.b)).booleanValue() && xp0Var != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.B("eoid", xp0Var.w());
            jsonObject.z("eoid_timestamp_ms", fn.d(xp0Var.x()));
            o20 o20Var = g30Var.d;
            e30 e30Var = new e30(g30Var, jsonObject, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(e30Var, null), 2, (Object) null);
        }
        return j03.a;
    }
}
