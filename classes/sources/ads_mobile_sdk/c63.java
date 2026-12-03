package ads_mobile_sdk;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.libraries.ads.mobile.sdk.common.AdValue;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import defpackage.d94;
import defpackage.la4;
import defpackage.z94;
import defpackage.zb4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c63 {
    public final ex0 a;
    public final ac2 b;
    public final d94 c;
    public final o20 d;
    public final defpackage.dm3 e;
    public final vw3 f;
    public final uv g;
    public final g83 h;
    public final z94 i;

    public c63(ex0 ex0Var, ac2 ac2Var, d94 d94Var, o20 o20Var, defpackage.dm3 dm3Var, vw3 vw3Var, uv uvVar, g83 g83Var, z94 z94Var) {
        ex0Var.getClass();
        ac2Var.getClass();
        d94Var.getClass();
        o20Var.getClass();
        dm3Var.getClass();
        vw3Var.getClass();
        uvVar.getClass();
        g83Var.getClass();
        z94Var.getClass();
        this.a = ex0Var;
        this.b = ac2Var;
        this.c = d94Var;
        this.d = o20Var;
        this.e = dm3Var;
        this.f = vw3Var;
        this.g = uvVar;
        this.h = g83Var;
        this.i = z94Var;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    public final java.lang.Object a(android.net.Uri r23, ads_mobile_sdk.ha2 r24, int r25, long r26, java.lang.String r28, java.util.Map r29, ads_mobile_sdk.v3 r30, ads_mobile_sdk.i2 r31, java.lang.Boolean r32, ads_mobile_sdk.ks3 r33, r10 r34) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.c63.a(android.net.Uri, ads_mobile_sdk.ha2, int, long, java.lang.String, java.util.Map, ads_mobile_sdk.v3, ads_mobile_sdk.i2, java.lang.Boolean, ads_mobile_sdk.ks3, r10):java.lang.Object");
    }

    public static final Map a(c63 c63Var, Uri uri) {
        return c63Var.g.a(uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(v3 v3Var, String str, r10 r10Var) {
        w53 w53Var;
        if (r10Var instanceof w53) {
            w53Var = (w53) r10Var;
            int i = w53Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                w53Var.e = i - Integer.MIN_VALUE;
            } else {
                w53Var = new w53(this, r10Var);
            }
        }
        Object obj = w53Var.c;
        Object objF = xz0.f();
        int i2 = w53Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (str == null || str.length() == 0) {
                    xs3.a(new m01("AdEventValueString is null or empty"), false);
                    return j03.a;
                }
                JsonObject jsonObjectI = JsonParser.c(str).i();
                jsonObjectI.getClass();
                xc xcVarB = zb4.b(jsonObjectI);
                AdValue adValue = new AdValue(xcVarB.c, xcVarB.b, xcVarB.d);
                w53Var.a = this;
                w53Var.b = str;
                w53Var.e = 1;
                if (v3Var.a(adValue, w53Var) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = w53Var.b;
                c63 c63Var = w53Var.a;
                n32.b(obj);
            }
            this = j03.a;
            return this;
        } catch (Exception e) {
            xs3.a(new m01("Failed while emitting ad paid event for " + str), false);
            ((as3) this.i).a("Failed while emitting ad paid event for " + str, (Throwable) e);
            return j03.a;
        } catch (JsonSyntaxException e2) {
            xs3.a(new m01("Failed to parse ad event value from JSON: " + str), false);
            ((as3) this.i).a("Failed to parse ad event value from JSON: " + str, e2);
            return j03.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d9 A[Catch: all -> 0x01b3, TRY_LEAVE, TryCatch #2 {all -> 0x01b3, blocks: (B:93:0x01a0, B:95:0x01a7, B:97:0x01ab, B:99:0x01af, B:102:0x01b6, B:104:0x01ba, B:106:0x01be, B:108:0x01c2, B:109:0x01c3, B:110:0x01c8, B:111:0x01c9, B:112:0x01d0, B:113:0x01d1, B:114:0x01d8, B:115:0x01d9), top: B:124:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ef A[Catch: all -> 0x00fb, TryCatch #4 {all -> 0x00fb, blocks: (B:47:0x00e8, B:49:0x00ef, B:51:0x00f3, B:53:0x00f7, B:56:0x00fe, B:58:0x0102, B:60:0x0106, B:62:0x010a, B:63:0x010b, B:64:0x0110, B:65:0x0111, B:66:0x0118, B:67:0x0119, B:68:0x0120, B:69:0x0121), top: B:126:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0121 A[Catch: all -> 0x00fb, TRY_LEAVE, TryCatch #4 {all -> 0x00fb, blocks: (B:47:0x00e8, B:49:0x00ef, B:51:0x00f3, B:53:0x00f7, B:56:0x00fe, B:58:0x0102, B:60:0x0106, B:62:0x010a, B:63:0x010b, B:64:0x0110, B:65:0x0111, B:66:0x0118, B:67:0x0119, B:68:0x0120, B:69:0x0121), top: B:126:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a7 A[Catch: all -> 0x01b3, TryCatch #2 {all -> 0x01b3, blocks: (B:93:0x01a0, B:95:0x01a7, B:97:0x01ab, B:99:0x01af, B:102:0x01b6, B:104:0x01ba, B:106:0x01be, B:108:0x01c2, B:109:0x01c3, B:110:0x01c8, B:111:0x01c9, B:112:0x01d0, B:113:0x01d1, B:114:0x01d8, B:115:0x01d9), top: B:124:0x01a0 }] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v31, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, q01 q01Var, v3 v3Var, ks3 ks3Var, r10 r10Var) {
        y53 y53Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        q01 q01Var2;
        rr3 rr3Var2;
        tu2 tu2VarA;
        rr3 rr3Var3;
        q01 q01Var3;
        rr3 rr3Var4;
        ?? r2;
        if (r10Var instanceof y53) {
            y53Var = (y53) r10Var;
            int i = y53Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                y53Var.f = i - Integer.MIN_VALUE;
            } else {
                y53Var = new y53(this, r10Var);
            }
        }
        Object obj = y53Var.d;
        Object objF = xz0.f();
        int i2 = y53Var.f;
        if (i2 == 0) {
            n32.b(obj);
            g83 g83Var = this.h;
            s11 s11Var = s11.CUI_NAME_PING_AND_EMIT_PAID_EVENT;
            List listL = tv.l();
            ks3 ks3VarA = ks3Var == null ? defpackage.qu3.a() : ks3Var;
            if (hs3.c() == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3VarA);
                try {
                    if (!a(uri)) {
                        xs3.a(new m01("Untrusted domain for ad event value: " + uri), false);
                        ((h81) q01Var.a()).getClass();
                        rr3Var3 = tu2VarA;
                        r2 = rr3Var3;
                        j03 j03Var = j03.a;
                        fu.a(rr3Var3, (Throwable) null);
                    } else {
                        String str = (String) ((h81) q01Var.a()).c().get("X-Afma-Ad-Event-Value");
                        if (str == null) {
                            str = (String) ((h81) q01Var.a()).c().get("X-Ad-Event-Value");
                        }
                        y53Var.a = q01Var;
                        y53Var.b = tu2VarA;
                        y53Var.c = tu2VarA;
                        y53Var.f = 1;
                        if (a(v3Var, str, y53Var) != objF) {
                            q01Var3 = q01Var;
                            rr3Var3 = tu2VarA;
                            rr3Var4 = rr3Var3;
                            ((h81) q01Var3.a()).getClass();
                            r2 = rr3Var4;
                            j03 j03Var2 = j03.a;
                            fu.a(rr3Var3, (Throwable) null);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    rr3Var3 = tu2VarA;
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                    }
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    if (!a(uri)) {
                        xs3.a(new m01("Untrusted domain for ad event value: " + uri), false);
                        ((h81) q01Var.a()).getClass();
                        rr3Var = rr3VarA;
                        rr3Var2 = rr3Var;
                        j03 j03Var3 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                    } else {
                        String str2 = (String) ((h81) q01Var.a()).c().get("X-Afma-Ad-Event-Value");
                        if (str2 == null) {
                            str2 = (String) ((h81) q01Var.a()).c().get("X-Ad-Event-Value");
                        }
                        y53Var.a = q01Var;
                        y53Var.b = rr3VarA;
                        y53Var.c = rr3VarA;
                        y53Var.f = 2;
                        if (a(v3Var, str2, y53Var) != objF) {
                            q01Var2 = q01Var;
                            rr3Var = rr3VarA;
                            rr3Var2 = rr3Var;
                            ((h81) q01Var2.a()).getClass();
                            j03 j03Var32 = j03.a;
                            fu.a(rr3Var, (Throwable) null);
                        }
                    }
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
            }
            return objF;
        }
        if (i2 == 1) {
            rr3Var3 = y53Var.c;
            r2 = y53Var.b;
            q01Var3 = y53Var.a;
            try {
                n32.b(obj);
                rr3Var4 = r2;
                ((h81) q01Var3.a()).getClass();
                r2 = rr3Var4;
                j03 j03Var22 = j03.a;
                fu.a(rr3Var3, (Throwable) null);
            } catch (Throwable th3) {
                th = th3;
                tu2VarA = r2;
                try {
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            tu2VarA.a(th);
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
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = y53Var.c;
            rr3Var2 = y53Var.b;
            q01Var2 = y53Var.a;
            try {
                n32.b(obj);
                ((h81) q01Var2.a()).getClass();
                j03 j03Var322 = j03.a;
                fu.a(rr3Var, (Throwable) null);
            } catch (Throwable th4) {
                th = th4;
                rr3VarA = rr3Var2;
                try {
                    rr3VarA.b(th);
                    if (th instanceof la4) {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        return j03.a;
    }

    public final boolean a(Uri uri) {
        if (!this.a.O0()) {
            return true;
        }
        String host = uri.getHost();
        if (host == null) {
            return false;
        }
        List listA = this.a.a();
        if (!(listA instanceof Collection) || !listA.isEmpty()) {
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                String strW0 = es2.w0((String) it.next(), ".");
                if (!vz0.a(host, strW0)) {
                    if (as2.y(host, "." + strW0, false, 2, (Object) null)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final String a(Uri uri, int i) {
        if (this.a.Z()) {
            String encodedQuery = uri.getEncodedQuery();
            return uri.buildUpon().clearQuery().appendQueryParameter("pa", String.valueOf(i)).build() + "&" + encodedQuery;
        }
        String string = uri.toString();
        string.getClass();
        return string;
    }

    public final void a(Uri uri, i2 i2Var, zy zyVar, v3 v3Var, Boolean bool, ks3 ks3Var) {
        uri.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ex0 ex0Var = this.a;
        ex0Var.getClass();
        Boolean bool2 = Boolean.TRUE;
        ir irVar = yr.b;
        if (((Boolean) ex0Var.a("gads:use_retry_strategy:enabled", bool2, irVar)).booleanValue() && i2Var.x0 != null) {
            zn.d(this.d, (a20) null, (s20) null, new a63(this, uri, i2Var, zyVar, v3Var, bool, ks3Var, null), 3, (Object) null);
            return;
        }
        if (v3Var != null && vz0.a(bool, bool2)) {
            ex0 ex0Var2 = this.a;
            ex0Var2.getClass();
            if (((Boolean) ex0Var2.a("gads:ad_events_for_scar:enabled", bool2, irVar)).booleanValue() && i2Var.B0) {
                zn.d(this.d, (a20) null, (s20) null, new z53(this, uri, v3Var, ks3Var, null), 3, (Object) null);
                return;
            }
        }
        vw3 vw3Var = this.f;
        Map mapA = this.g.a(uri);
        vw3Var.getClass();
        uri.getClass();
        vw3Var.e.u(new defpackage.lo1(uri, mapA));
    }

    public static void a(c63 c63Var, List list, i2 i2Var, zy zyVar, v3 v3Var, Boolean bool, int i) {
        if ((i & 8) != 0) {
            v3Var = null;
        }
        v3 v3Var2 = v3Var;
        if ((i & 16) != 0) {
            bool = Boolean.FALSE;
        }
        Boolean bool2 = bool;
        c63Var.getClass();
        list.getClass();
        i2Var.getClass();
        zyVar.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c63Var.a((Uri) it.next(), i2Var, zyVar, v3Var2, bool2, (ks3) null);
        }
    }

    public final void a(List list) {
        list.getClass();
        vw3 vw3Var = this.f;
        ArrayList arrayList = new ArrayList(uv.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            arrayList.add(new defpackage.lo1(uri, this.g.a(uri)));
        }
        vw3Var.getClass();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            defpackage.lo1 lo1Var = (defpackage.lo1) obj;
            vw3Var.e.u(new defpackage.lo1((Uri) lo1Var.a(), (Map) lo1Var.b()));
        }
    }

    public final void a(Uri uri, ha2 ha2Var, int i, long j, String str, Map map, v3 v3Var, i2 i2Var, Boolean bool, ks3 ks3Var) {
        if (i >= ha2Var.a) {
            if (ha2Var.c) {
                ac2 ac2Var = this.b;
                this.c.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String strA = a(uri, i + 1);
                rb2 rb2Var = rb2.a;
                sb2 sb2Var = new sb2(jElapsedRealtime, str, strA);
                ac2Var.getClass();
                zn.d(ac2Var.a, (a20) null, (s20) null, new xb2(ac2Var, new wb2(ac2Var, sb2Var, null), null), 3, (Object) null);
                return;
            }
            return;
        }
        zn.d(this.d, (a20) null, (s20) null, new b63(i, j, uri, i2Var, v3Var, ha2Var, ks3Var, this, bool, str, map, null), 3, (Object) null);
    }
}
