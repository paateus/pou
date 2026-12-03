package ads_mobile_sdk;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.signal.Signal;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import defpackage.b40;
import defpackage.bd3;
import defpackage.d94;
import defpackage.ja4;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uc0 extends b40 {
    public final o20 a;
    public final d94 b;
    public final ex0 c;
    public final xe3 d;
    public final Object e;
    public boolean f;
    public b21 g;
    public long h;
    public long i;
    public String j;
    public defpackage.g40 k;
    public b40 l;
    public final JsonArray m;
    public final List n;

    public uc0(o20 o20Var, d94 d94Var, ex0 ex0Var, xe3 xe3Var) {
        JsonArray jsonArray;
        o20Var.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        xe3Var.getClass();
        this.a = o20Var;
        this.b = d94Var;
        this.c = ex0Var;
        this.d = xe3Var;
        this.e = new Object();
        a aVar = s80.b;
        this.h = aVar.c();
        this.i = aVar.c();
        ds1 ds1Var = ds1.a;
        try {
            jsonArray = (JsonArray) new Gson().fromJson(ex0Var.l0(), JsonArray.class);
        } catch (Exception e) {
            xs3.a(e);
            jsonArray = null;
        }
        this.m = jsonArray == null ? new JsonArray() : jsonArray;
        this.n = this.c.A();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(uc0 uc0Var, String str, r10 r10Var) {
        qc0 qc0Var;
        uc0Var.getClass();
        if (r10Var instanceof qc0) {
            qc0Var = (qc0) r10Var;
            int i = qc0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                qc0Var.e = i - Integer.MIN_VALUE;
            } else {
                qc0Var = new qc0(uc0Var, r10Var);
            }
        }
        Object objB = qc0Var.c;
        Object objF = xz0.f();
        int i2 = qc0Var.e;
        if (i2 == 0) {
            n32.b(objB);
            xe3 xe3Var = uc0Var.d;
            qc0Var.a = uc0Var;
            qc0Var.b = str;
            qc0Var.e = 1;
            xe3Var.getClass();
            objB = xe3.b(xe3Var, false, qc0Var);
            if (objB == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = qc0Var.b;
            uc0Var = qc0Var.a;
            n32.b(objB);
        }
        ja4 ja4Var = (ja4) objB;
        if (ja4Var instanceof q01) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.x("eids", uc0Var.m);
            jsonObject.B("paw_id", str);
            jsonObject.z("sdk_ttl_ms", fn.d(uc0Var.c.E0() ? s80.y(uc0Var.c.F0()) : 0L));
            jsonObject.B("signal", ((Signal) ((q01) ja4Var).b).a());
            synchronized (uc0Var.e) {
                try {
                    defpackage.g40 g40Var = uc0Var.k;
                    if (g40Var == null) {
                        vz0.l("session");
                        g40Var = null;
                    }
                    g40Var.g(jsonObject.toString(), null);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (ja4Var instanceof i01) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.x("eids", uc0Var.m);
            jsonObject2.B("paw_id", str);
            jsonObject2.z("sdk_ttl_ms", fn.d(uc0Var.c.E0() ? s80.y(uc0Var.c.F0()) : 0L));
            jsonObject2.B("error", ja4Var.toString());
            synchronized (uc0Var.e) {
                try {
                    defpackage.g40 g40Var2 = uc0Var.k;
                    if (g40Var2 == null) {
                        vz0.l("session");
                        g40Var2 = null;
                    }
                    g40Var2.g(jsonObject2.toString(), null);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return j03.a;
    }

    @Override // defpackage.b40
    public final void extraCallback(String str, Bundle bundle) {
        b40 b40Var;
        str.getClass();
        synchronized (this.e) {
            b40Var = this.l;
        }
        if (b40Var != null) {
            b40Var.extraCallback(str, bundle);
        }
    }

    @Override // defpackage.b40
    public final Bundle extraCallbackWithResult(String str, Bundle bundle) {
        b40 b40Var;
        str.getClass();
        synchronized (this.e) {
            b40Var = this.l;
        }
        if (b40Var != null) {
            return b40Var.extraCallbackWithResult(str, bundle);
        }
        return null;
    }

    @Override // defpackage.b40
    public final void onActivityResized(int i, int i2, Bundle bundle) {
        b40 b40Var;
        bundle.getClass();
        try {
            synchronized (this.e) {
                b40Var = this.l;
            }
            if (b40Var != null) {
                b40Var.onActivityResized(i, i2, bundle);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.b40
    public final void onMessageChannelReady(Bundle bundle) {
        synchronized (this.e) {
            try {
                this.f = false;
                b40 b40Var = this.l;
                if (b40Var != null) {
                    b40Var.onMessageChannelReady(bundle);
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.b40
    public final void onNavigationEvent(int i, Bundle bundle) {
        long jW;
        synchronized (this.e) {
            try {
                this.f = false;
                b40 b40Var = this.l;
                if (b40Var != null) {
                    b40Var.onNavigationEvent(i, bundle);
                }
                a aVar = s80.b;
                this.b.getClass();
                this.h = u80.t(System.currentTimeMillis(), defpackage.w80.d);
                if (this.n.contains(String.valueOf(i))) {
                    long j = this.h;
                    ex0 ex0Var = this.c;
                    ex0Var.getClass();
                    if (((Boolean) ex0Var.a("gads:pact_polling_forever:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                        jW = aVar.a();
                    } else {
                        ex0 ex0Var2 = this.c;
                        ex0Var2.getClass();
                        jW = ((s80) ex0Var2.a("gads:pact_polling_duration_ms", s80.k(u80.s(60, defpackage.w80.e)), yr.j)).W();
                    }
                    this.i = s80.O(j, jW);
                    b21 b21Var = this.g;
                    if (b21Var == null || b21Var.b()) {
                        o20 o20Var = this.a;
                        rc0 rc0Var = new rc0(this, null);
                        sb0 sb0Var = sb0.a;
                        o20Var.getClass();
                        sb0Var.getClass();
                        this.g = zn.d(o20Var, sb0Var, (s20) null, new ws3(rc0Var, null), 2, (Object) null);
                    }
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.b40
    public final void onPostMessage(String str, Bundle bundle) {
        JsonObject jsonObject;
        b40 b40Var;
        str.getClass();
        ds1 ds1Var = ds1.a;
        try {
            jsonObject = (JsonObject) new Gson().fromJson(str, JsonObject.class);
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            jsonObject = null;
        }
        if (jsonObject != null && ds1.a(jsonObject, "gpa", -1) == 0) {
            synchronized (this.e) {
                this.f = true;
                j03 j03Var = j03.a;
            }
            a(ds1.a(jsonObject, "paw_id", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED));
        }
        synchronized (this.e) {
            b40Var = this.l;
        }
        if (b40Var != null) {
            b40Var.onPostMessage(str, bundle);
        }
    }

    @Override // defpackage.b40
    public final void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
        b40 b40Var;
        uri.getClass();
        synchronized (this.e) {
            b40Var = this.l;
        }
        if (b40Var != null) {
            b40Var.onRelationshipValidationResult(i, uri, z, bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(uc0 uc0Var, r10 r10Var) {
        oc0 oc0Var;
        uc0Var.getClass();
        if (r10Var instanceof oc0) {
            oc0Var = (oc0) r10Var;
            int i = oc0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                oc0Var.d = i - Integer.MIN_VALUE;
            } else {
                oc0Var = new oc0(uc0Var, r10Var);
            }
        }
        Object obj = oc0Var.b;
        Object objF = xz0.f();
        int i2 = oc0Var.d;
        if (i2 == 0) {
            n32.b(obj);
            synchronized (uc0Var.e) {
                try {
                    if (!uc0Var.f) {
                        a aVar = s80.b;
                        uc0Var.b.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        defpackage.w80 w80Var = defpackage.w80.d;
                        if (s80.o(u80.t(jCurrentTimeMillis, w80Var), uc0Var.i) <= 0) {
                            defpackage.g40 g40Var = uc0Var.k;
                            if (g40Var == null) {
                                vz0.l("session");
                                g40Var = null;
                            }
                            String str = uc0Var.j;
                            if (str == null) {
                                vz0.l("origin");
                                str = null;
                            }
                            g40Var.h(Uri.parse(str));
                            ex0 ex0Var = uc0Var.c;
                            ex0Var.getClass();
                            long jW = ((s80) ex0Var.a("gads:pact_polling_interval_ms", s80.k(u80.s(100, w80Var)), yr.j)).W();
                            oc0Var.a = uc0Var;
                            oc0Var.d = 1;
                            if (t50.b(jW, oc0Var) == objF) {
                                return objF;
                            }
                        }
                    }
                    return j03.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        uc0Var = oc0Var.a;
        n32.b(obj);
        o20 o20Var = uc0Var.a;
        pc0 pc0Var = new pc0(uc0Var, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(pc0Var, null), 2, (Object) null);
        return j03.a;
    }

    public final void a(String str) {
        synchronized (this.e) {
            try {
                JsonObject jsonObject = new JsonObject();
                jsonObject.x("eids", this.m);
                jsonObject.y("gsppack", Boolean.TRUE);
                jsonObject.B("fpt", String.valueOf(s80.y(this.h)));
                defpackage.g40 g40Var = this.k;
                if (g40Var == null) {
                    vz0.l("session");
                    g40Var = null;
                }
                g40Var.g(jsonObject.toString(), null);
                o20 o20Var = this.a;
                tc0 tc0Var = new tc0(this, str, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(tc0Var, null), 2, (Object) null);
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
