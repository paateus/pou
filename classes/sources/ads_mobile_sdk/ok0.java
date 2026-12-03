package ads_mobile_sdk;

import ads_mobile_sdk.ok0;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.AdInspectorError;
import com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener;
import com.google.common.base.Splitter;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import defpackage.ja4;
import defpackage.la4;
import defpackage.z94;
import java.io.Closeable;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ok0 {
    public static final Uri q = Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push");
    public final a20 a;
    public final o20 b;
    public final g83 c;
    public final z94 d;
    public final f0 e;
    public final ex0 f;
    public final o21 g;
    public final qn h;
    public final defpackage.dm3 i;
    public final if1 j;
    public final AtomicBoolean k;
    public String l;
    public String m;
    public JsonObject n;
    public ks3 o;
    public String p;

    public ok0(a20 a20Var, o20 o20Var, g83 g83Var, z94 z94Var, f0 f0Var, ex0 ex0Var, o21 o21Var, qn qnVar, defpackage.dm3 dm3Var, if1 if1Var, String str) {
        a20Var.getClass();
        o20Var.getClass();
        g83Var.getClass();
        z94Var.getClass();
        f0Var.getClass();
        ex0Var.getClass();
        o21Var.getClass();
        qnVar.getClass();
        dm3Var.getClass();
        if1Var.getClass();
        str.getClass();
        this.a = a20Var;
        this.b = o20Var;
        this.c = g83Var;
        this.d = z94Var;
        this.e = f0Var;
        this.f = ex0Var;
        this.g = o21Var;
        this.h = qnVar;
        this.i = dm3Var;
        this.j = if1Var;
        this.k = new AtomicBoolean(false);
        this.o = defpackage.qu3.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0211 A[Catch: all -> 0x01d3, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x01d3, blocks: (B:67:0x015a, B:70:0x0173, B:72:0x0177, B:106:0x0211), top: B:254:0x015a }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x023c A[Catch: all -> 0x0248, TryCatch #4 {all -> 0x0248, blocks: (B:116:0x0235, B:118:0x023c, B:120:0x0240, B:122:0x0244, B:125:0x024b, B:127:0x024f, B:129:0x0253, B:131:0x0257, B:132:0x0258, B:133:0x025d, B:134:0x025e, B:135:0x0265, B:136:0x0266, B:137:0x026d, B:138:0x026e), top: B:238:0x0235 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026e A[Catch: all -> 0x0248, TRY_LEAVE, TryCatch #4 {all -> 0x0248, blocks: (B:116:0x0235, B:118:0x023c, B:120:0x0240, B:122:0x0244, B:125:0x024b, B:127:0x024f, B:129:0x0253, B:131:0x0257, B:132:0x0258, B:133:0x025d, B:134:0x025e, B:135:0x0265, B:136:0x0266, B:137:0x026d, B:138:0x026e), top: B:238:0x0235 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x035a A[Catch: all -> 0x0367, TRY_LEAVE, TryCatch #3 {all -> 0x0367, blocks: (B:172:0x033f, B:175:0x0349, B:178:0x035a), top: B:236:0x033f }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0373 A[Catch: all -> 0x0335, TRY_ENTER, TRY_LEAVE, TryCatch #17 {all -> 0x0335, blocks: (B:153:0x02bb, B:156:0x02d4, B:158:0x02d8, B:192:0x0373), top: B:260:0x02bb }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x039f A[Catch: all -> 0x03ab, TryCatch #8 {all -> 0x03ab, blocks: (B:204:0x0398, B:206:0x039f, B:208:0x03a3, B:210:0x03a7, B:213:0x03ae, B:215:0x03b2, B:217:0x03b6, B:219:0x03ba, B:220:0x03bb, B:221:0x03c0, B:222:0x03c1, B:223:0x03c8, B:224:0x03c9, B:225:0x03d0, B:226:0x03d1), top: B:243:0x0398 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03d1 A[Catch: all -> 0x03ab, TRY_LEAVE, TryCatch #8 {all -> 0x03ab, blocks: (B:204:0x0398, B:206:0x039f, B:208:0x03a3, B:210:0x03a7, B:213:0x03ae, B:215:0x03b2, B:217:0x03b6, B:219:0x03ba, B:220:0x03bb, B:221:0x03c0, B:222:0x03c1, B:223:0x03c8, B:224:0x03c9, B:225:0x03d0, B:226:0x03d1), top: B:243:0x0398 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f7 A[Catch: all -> 0x0205, TRY_LEAVE, TryCatch #0 {all -> 0x0205, blocks: (B:86:0x01dd, B:89:0x01e6, B:92:0x01f7), top: B:231:0x01dd }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01fd  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ok0 ok0Var, r10 r10Var) {
        mk0 mk0Var;
        ?? r7;
        rr3 rr3Var;
        ?? r72;
        rr3 rr3Var2;
        Activity activityG;
        boolean z;
        rr3 rr3Var3;
        ?? url;
        Activity activityG2;
        boolean z2;
        rr3 rr3Var4;
        ?? url2;
        Closeable closeable;
        Activity activity;
        Closeable closeable2;
        ok0 ok0Var2;
        ok0 ok0Var3;
        defpackage.dm3 dm3Var;
        Closeable closeable3;
        rr3 rr3Var5;
        rr3 rr3Var6;
        Closeable closeable4;
        Object objA;
        Closeable closeable5;
        Closeable closeable6;
        Activity activity2;
        Closeable closeable7;
        ok0 ok0Var4;
        ok0 ok0Var5;
        defpackage.dm3 dm3Var2;
        Closeable closeable8;
        rr3 rr3Var7;
        rr3 rr3Var8;
        Closeable closeable9;
        Object objA2;
        Closeable closeable10;
        ok0 ok0Var6 = ok0Var;
        ok0Var6.getClass();
        if (r10Var instanceof mk0) {
            mk0Var = (mk0) r10Var;
            int i = mk0Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                mk0Var.i = i - Integer.MIN_VALUE;
            } else {
                mk0Var = new mk0(ok0Var6, r10Var);
            }
        }
        mk0 mk0Var2 = mk0Var;
        Object obj = mk0Var2.g;
        Object objF = xz0.f();
        ?? r3 = mk0Var2.i;
        try {
            try {
                switch (r3) {
                    case 0:
                        n32.b(obj);
                        g83 g83Var = ok0Var6.c;
                        s11 s11Var = s11.CUI_NAME_DEBUG_MENU_DEBUG_SIGNALS;
                        ks3 ks3Var = ok0Var6.o;
                        List listL = tv.l();
                        if (hs3.b().a == null) {
                            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                            try {
                                activityG2 = ok0Var6.e.g();
                                if (activityG2 == null) {
                                    xs3.a("No Activity context available for starting debug signals.", null, 6);
                                    ok0Var6.k.set(false);
                                    j03 j03Var = j03.a;
                                    fu.a(tu2VarA, (Throwable) null);
                                    return j03Var;
                                }
                                z2 = ok0Var6.h.h.get();
                                if1 if1Var = ok0Var6.j;
                                String str = ok0Var6.l;
                                JsonObject jsonObject = ok0Var6.n;
                                mk0Var2.a = ok0Var6;
                                mk0Var2.b = tu2VarA;
                                mk0Var2.c = tu2VarA;
                                mk0Var2.d = activityG2;
                                mk0Var2.f = z2;
                                mk0Var2.i = 1;
                                if1Var.getClass();
                                Object objA3 = if1.a(if1Var, str, jsonObject, (r10) mk0Var2);
                                if (objA3 != objF) {
                                    rr3Var4 = tu2VarA;
                                    obj = objA3;
                                    url2 = rr3Var4;
                                    try {
                                        ok0Var6.h.h.set(((Boolean) obj).booleanValue());
                                        if (ok0Var6.h.h.get()) {
                                            mk0Var2.a = rr3Var4;
                                            mk0Var2.b = url2;
                                            mk0Var2.c = null;
                                            mk0Var2.d = null;
                                            mk0Var2.i = 5;
                                            if (ok0Var6.c(mk0Var2) != objF) {
                                                closeable = url2;
                                                j03 j03Var2 = j03.a;
                                                fu.a(closeable, (Throwable) null);
                                                return j03.a;
                                            }
                                        } else if (z2 || ok0Var6.n == null) {
                                            activity = activityG2;
                                            closeable2 = url2;
                                            ok0Var2 = ok0Var6;
                                            try {
                                                mk0Var2.a = rr3Var4;
                                                try {
                                                    mk0Var2.b = closeable2;
                                                    mk0Var2.c = null;
                                                    mk0Var2.d = null;
                                                    mk0Var2.i = 4;
                                                    ok0Var2.getClass();
                                                    url2 = 1;
                                                    objA = a(ok0Var2, false, "The device is successfully linked for troubleshooting.", activity, false, (r10) mk0Var2, 1);
                                                    if (objA != xz0.f()) {
                                                        objA = j03.a;
                                                    }
                                                    if (objA != objF) {
                                                        closeable5 = closeable2;
                                                        j03 j03Var3 = j03.a;
                                                        fu.a(closeable5, (Throwable) null);
                                                        return j03Var3;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    r7 = closeable2;
                                                    rr3Var = rr3Var4;
                                                    try {
                                                        rr3Var.b(th);
                                                        if (th instanceof la4) {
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
                                            } catch (Throwable th2) {
                                                th = th2;
                                                closeable4 = closeable2;
                                                rr3Var6 = rr3Var4;
                                                r7 = closeable4;
                                                rr3Var = rr3Var6;
                                                rr3Var.b(th);
                                                if (th instanceof la4) {
                                                }
                                            }
                                        } else {
                                            defpackage.dm3 dm3Var3 = ok0Var6.i;
                                            ex0 ex0Var = ok0Var6.f;
                                            ex0Var.getClass();
                                            String str2 = (String) ex0Var.a("gads:drx_debug:send_debug_data_url", "https://www.google.com/dfp/sendDebugData", yr.o);
                                            mk0Var2.a = ok0Var6;
                                            mk0Var2.b = rr3Var4;
                                            mk0Var2.c = url2;
                                            mk0Var2.d = activityG2;
                                            mk0Var2.e = dm3Var3;
                                            mk0Var2.i = 2;
                                            String str3 = ok0Var6.l;
                                            JsonObject jsonObject2 = ok0Var6.n;
                                            if1 if1Var2 = ok0Var6.j;
                                            if1Var2.getClass();
                                            Object objA4 = if1.a(if1Var2, str2, str3, jsonObject2, mk0Var2);
                                            if (objA4 != objF) {
                                                ok0Var3 = ok0Var6;
                                                dm3Var = dm3Var3;
                                                obj = objA4;
                                                closeable3 = url2;
                                                rr3Var5 = rr3Var4;
                                                url2 = new URL(((Uri) obj).toString());
                                                mk0Var2.a = ok0Var3;
                                                mk0Var2.b = rr3Var5;
                                                mk0Var2.c = closeable3;
                                                mk0Var2.d = activityG2;
                                                mk0Var2.e = null;
                                                mk0Var2.i = 3;
                                                if (defpackage.dm3.a(dm3Var, url2, null, mk0Var2, 30) != objF) {
                                                    closeable2 = closeable3;
                                                    rr3Var4 = rr3Var5;
                                                    activity = activityG2;
                                                    ok0Var2 = ok0Var3;
                                                    mk0Var2.a = rr3Var4;
                                                    mk0Var2.b = closeable2;
                                                    mk0Var2.c = null;
                                                    mk0Var2.d = null;
                                                    mk0Var2.i = 4;
                                                    ok0Var2.getClass();
                                                    url2 = 1;
                                                    objA = a(ok0Var2, false, "The device is successfully linked for troubleshooting.", activity, false, (r10) mk0Var2, 1);
                                                    if (objA != xz0.f()) {
                                                    }
                                                    if (objA != objF) {
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r7 = url2;
                                        rr3Var = rr3Var4;
                                        rr3Var.b(th);
                                        if (th instanceof la4) {
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                r7 = tu2VarA;
                                rr3Var = r7;
                                rr3Var.b(th);
                                if (th instanceof la4) {
                                }
                            }
                        } else {
                            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                            try {
                                activityG = ok0Var6.e.g();
                                if (activityG == null) {
                                    xs3.a("No Activity context available for starting debug signals.", null, 6);
                                    ok0Var6.k.set(false);
                                    j03 j03Var4 = j03.a;
                                    fu.a(rr3VarA, (Throwable) null);
                                    return j03Var4;
                                }
                                z = ok0Var6.h.h.get();
                                if1 if1Var3 = ok0Var6.j;
                                String str4 = ok0Var6.l;
                                JsonObject jsonObject3 = ok0Var6.n;
                                mk0Var2.a = ok0Var6;
                                mk0Var2.b = rr3VarA;
                                mk0Var2.c = rr3VarA;
                                mk0Var2.d = activityG;
                                mk0Var2.f = z;
                                mk0Var2.i = 6;
                                if1Var3.getClass();
                                Object objA5 = if1.a(if1Var3, str4, jsonObject3, (r10) mk0Var2);
                                if (objA5 != objF) {
                                    rr3Var3 = rr3VarA;
                                    obj = objA5;
                                    url = rr3Var3;
                                    try {
                                        ok0Var6.h.h.set(((Boolean) obj).booleanValue());
                                        if (ok0Var6.h.h.get()) {
                                            mk0Var2.a = rr3Var3;
                                            mk0Var2.b = url;
                                            mk0Var2.c = null;
                                            mk0Var2.d = null;
                                            mk0Var2.i = 10;
                                            if (ok0Var6.c(mk0Var2) != objF) {
                                                closeable6 = url;
                                                j03 j03Var5 = j03.a;
                                                fu.a(closeable6, (Throwable) null);
                                                return j03.a;
                                            }
                                        } else if (z || ok0Var6.n == null) {
                                            activity2 = activityG;
                                            closeable7 = url;
                                            ok0Var4 = ok0Var6;
                                            try {
                                                mk0Var2.a = rr3Var3;
                                                try {
                                                    mk0Var2.b = closeable7;
                                                    mk0Var2.c = null;
                                                    mk0Var2.d = null;
                                                    mk0Var2.i = 9;
                                                    ok0Var4.getClass();
                                                    url = 1;
                                                    objA2 = a(ok0Var4, false, "The device is successfully linked for troubleshooting.", activity2, false, (r10) mk0Var2, 1);
                                                    if (objA2 != xz0.f()) {
                                                        objA2 = j03.a;
                                                    }
                                                    if (objA2 != objF) {
                                                        closeable10 = closeable7;
                                                        j03 j03Var6 = j03.a;
                                                        fu.a(closeable10, (Throwable) null);
                                                        return j03Var6;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    r72 = closeable7;
                                                    rr3Var2 = rr3Var3;
                                                    try {
                                                        rr3Var2.b(th);
                                                        if (th instanceof la4) {
                                                            throw th;
                                                        }
                                                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                                            rr3Var2.a(th);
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
                                            } catch (Throwable th6) {
                                                th = th6;
                                                closeable9 = closeable7;
                                                rr3Var8 = rr3Var3;
                                                r72 = closeable9;
                                                rr3Var2 = rr3Var8;
                                                rr3Var2.b(th);
                                                if (th instanceof la4) {
                                                }
                                            }
                                        } else {
                                            defpackage.dm3 dm3Var4 = ok0Var6.i;
                                            ex0 ex0Var2 = ok0Var6.f;
                                            ex0Var2.getClass();
                                            String str5 = (String) ex0Var2.a("gads:drx_debug:send_debug_data_url", "https://www.google.com/dfp/sendDebugData", yr.o);
                                            mk0Var2.a = ok0Var6;
                                            mk0Var2.b = rr3Var3;
                                            mk0Var2.c = url;
                                            mk0Var2.d = activityG;
                                            mk0Var2.e = dm3Var4;
                                            mk0Var2.i = 7;
                                            String str6 = ok0Var6.l;
                                            JsonObject jsonObject4 = ok0Var6.n;
                                            if1 if1Var4 = ok0Var6.j;
                                            if1Var4.getClass();
                                            Object objA6 = if1.a(if1Var4, str5, str6, jsonObject4, mk0Var2);
                                            if (objA6 != objF) {
                                                ok0Var5 = ok0Var6;
                                                dm3Var2 = dm3Var4;
                                                obj = objA6;
                                                closeable8 = url;
                                                rr3Var7 = rr3Var3;
                                                url = new URL(((Uri) obj).toString());
                                                mk0Var2.a = ok0Var5;
                                                mk0Var2.b = rr3Var7;
                                                mk0Var2.c = closeable8;
                                                mk0Var2.d = activityG;
                                                mk0Var2.e = null;
                                                mk0Var2.i = 8;
                                                if (defpackage.dm3.a(dm3Var2, url, null, mk0Var2, 30) != objF) {
                                                    closeable7 = closeable8;
                                                    rr3Var3 = rr3Var7;
                                                    activity2 = activityG;
                                                    ok0Var4 = ok0Var5;
                                                    mk0Var2.a = rr3Var3;
                                                    mk0Var2.b = closeable7;
                                                    mk0Var2.c = null;
                                                    mk0Var2.d = null;
                                                    mk0Var2.i = 9;
                                                    ok0Var4.getClass();
                                                    url = 1;
                                                    objA2 = a(ok0Var4, false, "The device is successfully linked for troubleshooting.", activity2, false, (r10) mk0Var2, 1);
                                                    if (objA2 != xz0.f()) {
                                                    }
                                                    if (objA2 != objF) {
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        r72 = url;
                                        rr3Var2 = rr3Var3;
                                        rr3Var2.b(th);
                                        if (th instanceof la4) {
                                        }
                                    }
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                r72 = rr3VarA;
                                rr3Var2 = r72;
                                rr3Var2.b(th);
                                if (th instanceof la4) {
                                }
                            }
                        }
                        return objF;
                    case 1:
                        boolean z3 = mk0Var2.f;
                        activityG2 = mk0Var2.d;
                        r7 = mk0Var2.c;
                        rr3Var = (rr3) mk0Var2.b;
                        ok0 ok0Var7 = (ok0) mk0Var2.a;
                        try {
                            n32.b(obj);
                            z2 = z3;
                            ok0Var6 = ok0Var7;
                            rr3Var4 = rr3Var;
                            url2 = r7;
                            ok0Var6.h.h.set(((Boolean) obj).booleanValue());
                            if (ok0Var6.h.h.get()) {
                            }
                            return objF;
                        } catch (Throwable th9) {
                            th = th9;
                            rr3Var.b(th);
                            if (th instanceof la4) {
                            }
                        }
                        break;
                    case 2:
                        dm3Var = mk0Var2.e;
                        activityG2 = mk0Var2.d;
                        closeable3 = mk0Var2.c;
                        rr3Var5 = (rr3) mk0Var2.b;
                        ok0Var3 = (ok0) mk0Var2.a;
                        try {
                            n32.b(obj);
                            url2 = new URL(((Uri) obj).toString());
                            mk0Var2.a = ok0Var3;
                            mk0Var2.b = rr3Var5;
                            mk0Var2.c = closeable3;
                            mk0Var2.d = activityG2;
                            mk0Var2.e = null;
                            mk0Var2.i = 3;
                            if (defpackage.dm3.a(dm3Var, url2, null, mk0Var2, 30) != objF) {
                            }
                            return objF;
                        } catch (Throwable th10) {
                            th = th10;
                            r7 = closeable3;
                            rr3Var = rr3Var5;
                            rr3Var.b(th);
                            if (th instanceof la4) {
                            }
                        }
                        break;
                    case 3:
                        Activity activity3 = mk0Var2.d;
                        closeable4 = mk0Var2.c;
                        rr3Var6 = (rr3) mk0Var2.b;
                        ok0 ok0Var8 = (ok0) mk0Var2.a;
                        try {
                            n32.b(obj);
                            activity = activity3;
                            closeable2 = closeable4;
                            rr3Var4 = rr3Var6;
                            ok0Var2 = ok0Var8;
                            mk0Var2.a = rr3Var4;
                            mk0Var2.b = closeable2;
                            mk0Var2.c = null;
                            mk0Var2.d = null;
                            mk0Var2.i = 4;
                            ok0Var2.getClass();
                            url2 = 1;
                            objA = a(ok0Var2, false, "The device is successfully linked for troubleshooting.", activity, false, (r10) mk0Var2, 1);
                            if (objA != xz0.f()) {
                            }
                            if (objA != objF) {
                            }
                            return objF;
                        } catch (Throwable th11) {
                            th = th11;
                            r7 = closeable4;
                            rr3Var = rr3Var6;
                            rr3Var.b(th);
                            if (th instanceof la4) {
                            }
                        }
                        break;
                    case 4:
                        closeable5 = mk0Var2.b;
                        n32.b(obj);
                        j03 j03Var32 = j03.a;
                        fu.a(closeable5, (Throwable) null);
                        return j03Var32;
                    case 5:
                        closeable = mk0Var2.b;
                        n32.b(obj);
                        j03 j03Var22 = j03.a;
                        fu.a(closeable, (Throwable) null);
                        return j03.a;
                    case 6:
                        boolean z4 = mk0Var2.f;
                        activityG = mk0Var2.d;
                        r72 = mk0Var2.c;
                        rr3Var2 = (rr3) mk0Var2.b;
                        ok0 ok0Var9 = (ok0) mk0Var2.a;
                        try {
                            n32.b(obj);
                            z = z4;
                            ok0Var6 = ok0Var9;
                            rr3Var3 = rr3Var2;
                            url = r72;
                            ok0Var6.h.h.set(((Boolean) obj).booleanValue());
                            if (ok0Var6.h.h.get()) {
                            }
                            return objF;
                        } catch (Throwable th12) {
                            th = th12;
                            rr3Var2.b(th);
                            if (th instanceof la4) {
                            }
                        }
                        break;
                    case 7:
                        dm3Var2 = mk0Var2.e;
                        activityG = mk0Var2.d;
                        closeable8 = mk0Var2.c;
                        rr3Var7 = (rr3) mk0Var2.b;
                        ok0Var5 = (ok0) mk0Var2.a;
                        try {
                            n32.b(obj);
                            url = new URL(((Uri) obj).toString());
                            mk0Var2.a = ok0Var5;
                            mk0Var2.b = rr3Var7;
                            mk0Var2.c = closeable8;
                            mk0Var2.d = activityG;
                            mk0Var2.e = null;
                            mk0Var2.i = 8;
                            if (defpackage.dm3.a(dm3Var2, url, null, mk0Var2, 30) != objF) {
                            }
                            return objF;
                        } catch (Throwable th13) {
                            th = th13;
                            r72 = closeable8;
                            rr3Var2 = rr3Var7;
                            rr3Var2.b(th);
                            if (th instanceof la4) {
                            }
                        }
                        break;
                    case 8:
                        Activity activity4 = mk0Var2.d;
                        closeable9 = mk0Var2.c;
                        rr3Var8 = (rr3) mk0Var2.b;
                        ok0 ok0Var10 = (ok0) mk0Var2.a;
                        try {
                            n32.b(obj);
                            activity2 = activity4;
                            closeable7 = closeable9;
                            rr3Var3 = rr3Var8;
                            ok0Var4 = ok0Var10;
                            mk0Var2.a = rr3Var3;
                            mk0Var2.b = closeable7;
                            mk0Var2.c = null;
                            mk0Var2.d = null;
                            mk0Var2.i = 9;
                            ok0Var4.getClass();
                            url = 1;
                            objA2 = a(ok0Var4, false, "The device is successfully linked for troubleshooting.", activity2, false, (r10) mk0Var2, 1);
                            if (objA2 != xz0.f()) {
                            }
                            if (objA2 != objF) {
                            }
                            return objF;
                        } catch (Throwable th14) {
                            th = th14;
                            r72 = closeable9;
                            rr3Var2 = rr3Var8;
                            rr3Var2.b(th);
                            if (th instanceof la4) {
                            }
                        }
                        break;
                    case 9:
                        closeable10 = mk0Var2.b;
                        n32.b(obj);
                        j03 j03Var62 = j03.a;
                        fu.a(closeable10, (Throwable) null);
                        return j03Var62;
                    case 10:
                        closeable6 = mk0Var2.b;
                        n32.b(obj);
                        j03 j03Var52 = j03.a;
                        fu.a(closeable6, (Throwable) null);
                        return j03.a;
                    default:
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th15) {
                th = th15;
                r72 = objF;
                rr3Var2 = r3;
            }
        } catch (Throwable th16) {
            th = th16;
            r7 = objF;
            rr3Var = r3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01e3, code lost:
    
        if (r1.a(r4, r12, r6) == r0) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0112, code lost:
    
        if (r1.a(r4, r12, r6) == r0) goto L118;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a5 A[Catch: all -> 0x01c8, TryCatch #7 {all -> 0x01c8, blocks: (B:104:0x019f, B:106:0x01a5, B:109:0x01c3, B:114:0x01cb, B:116:0x01cf), top: B:166:0x019f }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01cb A[Catch: all -> 0x01c8, TryCatch #7 {all -> 0x01c8, blocks: (B:104:0x019f, B:106:0x01a5, B:109:0x01c3, B:114:0x01cb, B:116:0x01cf), top: B:166:0x019f }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0201 A[Catch: all -> 0x020d, TryCatch #9 {all -> 0x020d, blocks: (B:128:0x01fa, B:130:0x0201, B:132:0x0205, B:134:0x0209, B:137:0x0210, B:139:0x0214, B:141:0x0218, B:143:0x021c, B:144:0x021d, B:145:0x0222, B:146:0x0223, B:147:0x022a, B:148:0x022b, B:149:0x0232, B:150:0x0233), top: B:168:0x01fa }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0233 A[Catch: all -> 0x020d, TRY_LEAVE, TryCatch #9 {all -> 0x020d, blocks: (B:128:0x01fa, B:130:0x0201, B:132:0x0205, B:134:0x0209, B:137:0x0210, B:139:0x0214, B:141:0x0218, B:143:0x021c, B:144:0x021d, B:145:0x0222, B:146:0x0223, B:147:0x022a, B:148:0x022b, B:149:0x0232, B:150:0x0233), top: B:168:0x01fa }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d2 A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:45:0x00cc, B:47:0x00d2, B:50:0x00f0, B:55:0x00f9, B:57:0x00fd), top: B:160:0x00cc }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9 A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:45:0x00cc, B:47:0x00d2, B:50:0x00f0, B:55:0x00f9, B:57:0x00fd), top: B:160:0x00cc }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0130 A[Catch: all -> 0x013c, TryCatch #8 {all -> 0x013c, blocks: (B:67:0x0129, B:69:0x0130, B:71:0x0134, B:73:0x0138, B:76:0x013f, B:78:0x0143, B:80:0x0147, B:82:0x014b, B:83:0x014c, B:84:0x0151, B:85:0x0152, B:86:0x0159, B:87:0x015a, B:88:0x0161, B:89:0x0162), top: B:167:0x0129 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0162 A[Catch: all -> 0x013c, TRY_LEAVE, TryCatch #8 {all -> 0x013c, blocks: (B:67:0x0129, B:69:0x0130, B:71:0x0134, B:73:0x0138, B:76:0x013f, B:78:0x0143, B:80:0x0147, B:82:0x014b, B:83:0x014c, B:84:0x0151, B:85:0x0152, B:86:0x0159, B:87:0x015a, B:88:0x0161, B:89:0x0162), top: B:167:0x0129 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v34, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v35, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(ok0 ok0Var, r10 r10Var) {
        nk0 nk0Var;
        rr3 rr3VarA;
        CancellationException cancellationException;
        rr3 rr3Var;
        Activity activity;
        rr3 rr3Var2;
        ok0 ok0Var2;
        rr3 rr3Var3;
        rr3 rr3VarA2;
        CancellationException cancellationException2;
        rr3 rr3Var4;
        Activity activity2;
        rr3 rr3Var5;
        ok0 ok0Var3;
        rr3 rr3Var6;
        ja4 ja4Var;
        rr3 rr3Var7;
        ?? r11;
        ja4 ja4Var2;
        rr3 rr3Var8;
        ?? r112;
        ok0Var.getClass();
        if (r10Var instanceof nk0) {
            nk0Var = (nk0) r10Var;
            int i = nk0Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                nk0Var.g = i - Integer.MIN_VALUE;
            } else {
                nk0Var = new nk0(ok0Var, r10Var);
            }
        }
        nk0 nk0Var2 = nk0Var;
        Object obj = nk0Var2.e;
        Object objF = xz0.f();
        switch (nk0Var2.g) {
            case 0:
                n32.b(obj);
                g83 g83Var = ok0Var.c;
                s11 s11Var = s11.CUI_NAME_DEBUG_MENU_CREATIVE_PREVIEW;
                ks3 ks3Var = ok0Var.o;
                List listL = tv.l();
                if (hs3.b().a == null) {
                    rr3VarA2 = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        Activity activityG = ok0Var.e.g();
                        if (activityG == null) {
                            xs3.a("No Activity context available for starting in app preview.", null, 6);
                            ok0Var.k.set(false);
                            j03 j03Var = j03.a;
                            fu.a(rr3VarA2, (Throwable) null);
                            return j03Var;
                        }
                        nk0Var2.a = ok0Var;
                        nk0Var2.b = rr3VarA2;
                        nk0Var2.c = rr3VarA2;
                        nk0Var2.d = activityG;
                        nk0Var2.g = 1;
                        Object objA = ok0Var.a((r10) nk0Var2);
                        if (objA != objF) {
                            activity2 = activityG;
                            rr3Var5 = rr3VarA2;
                            obj = objA;
                            ok0Var3 = ok0Var;
                            rr3Var6 = rr3Var5;
                            try {
                                ja4Var = (ja4) obj;
                                if (ja4Var instanceof i01) {
                                    if (ja4Var instanceof q01) {
                                        String str = (String) ((q01) ja4Var).b;
                                        nk0Var2.a = rr3Var5;
                                        nk0Var2.b = rr3Var6;
                                        nk0Var2.c = null;
                                        nk0Var2.d = null;
                                        nk0Var2.g = 3;
                                        break;
                                    }
                                    rr3Var7 = rr3Var5;
                                    r11 = rr3Var6;
                                } else {
                                    nk0Var2.a = rr3Var5;
                                    nk0Var2.b = rr3Var6;
                                    nk0Var2.c = null;
                                    nk0Var2.d = null;
                                    nk0Var2.g = 2;
                                    ok0Var3.getClass();
                                    Object objA2 = a(ok0Var3, true, (String) null, activity2, false, (r10) nk0Var2, 10);
                                    if (objA2 != xz0.f()) {
                                        objA2 = j03.a;
                                    }
                                    if (objA2 == objF) {
                                    }
                                    rr3Var7 = rr3Var5;
                                    r11 = rr3Var6;
                                }
                                j03 j03Var2 = j03.a;
                                fu.a((Closeable) r11, (Throwable) null);
                                return j03.a;
                            } catch (Throwable th) {
                                rr3VarA2 = rr3Var6;
                                cancellationException2 = th;
                                rr3Var4 = rr3Var5;
                                try {
                                    rr3Var4.b(cancellationException2);
                                    if (!(cancellationException2 instanceof la4)) {
                                    }
                                } finally {
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        cancellationException2 = th2;
                        rr3Var4 = rr3VarA2;
                        rr3Var4.b(cancellationException2);
                        if (!(cancellationException2 instanceof la4)) {
                            throw cancellationException2;
                        }
                        if (!(cancellationException2 instanceof dw2) && !(cancellationException2 instanceof CancellationException)) {
                            rr3Var4.a(cancellationException2);
                        }
                        if (cancellationException2 instanceof dw2) {
                            throw new i21((dw2) cancellationException2);
                        }
                        if (cancellationException2 instanceof CancellationException) {
                            throw new wz0(cancellationException2);
                        }
                        if (cancellationException2 instanceof w01) {
                            throw cancellationException2;
                        }
                        throw new b01(cancellationException2);
                    }
                } else {
                    rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        Activity activityG2 = ok0Var.e.g();
                        if (activityG2 == null) {
                            xs3.a("No Activity context available for starting in app preview.", null, 6);
                            ok0Var.k.set(false);
                            j03 j03Var3 = j03.a;
                            fu.a(rr3VarA, (Throwable) null);
                            return j03Var3;
                        }
                        nk0Var2.a = ok0Var;
                        nk0Var2.b = rr3VarA;
                        nk0Var2.c = rr3VarA;
                        nk0Var2.d = activityG2;
                        nk0Var2.g = 4;
                        Object objA3 = ok0Var.a((r10) nk0Var2);
                        if (objA3 != objF) {
                            activity = activityG2;
                            rr3Var2 = rr3VarA;
                            obj = objA3;
                            ok0Var2 = ok0Var;
                            rr3Var3 = rr3Var2;
                            try {
                                ja4Var2 = (ja4) obj;
                                if (ja4Var2 instanceof i01) {
                                    if (ja4Var2 instanceof q01) {
                                        String str2 = (String) ((q01) ja4Var2).b;
                                        nk0Var2.a = rr3Var2;
                                        nk0Var2.b = rr3Var3;
                                        nk0Var2.c = null;
                                        nk0Var2.d = null;
                                        nk0Var2.g = 6;
                                        break;
                                    }
                                    rr3Var8 = rr3Var2;
                                    r112 = rr3Var3;
                                } else {
                                    nk0Var2.a = rr3Var2;
                                    nk0Var2.b = rr3Var3;
                                    nk0Var2.c = null;
                                    nk0Var2.d = null;
                                    nk0Var2.g = 5;
                                    ok0Var2.getClass();
                                    Object objA4 = a(ok0Var2, true, (String) null, activity, false, (r10) nk0Var2, 10);
                                    if (objA4 != xz0.f()) {
                                        objA4 = j03.a;
                                    }
                                    if (objA4 == objF) {
                                    }
                                    rr3Var8 = rr3Var2;
                                    r112 = rr3Var3;
                                }
                                j03 j03Var4 = j03.a;
                                fu.a((Closeable) r112, (Throwable) null);
                                return j03.a;
                            } catch (Throwable th3) {
                                rr3VarA = rr3Var3;
                                cancellationException = th3;
                                rr3Var = rr3Var2;
                                try {
                                    rr3Var.b(cancellationException);
                                    if (!(cancellationException instanceof la4)) {
                                    }
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        cancellationException = th4;
                        rr3Var = rr3VarA;
                        rr3Var.b(cancellationException);
                        if (!(cancellationException instanceof la4)) {
                            throw cancellationException;
                        }
                        if (!(cancellationException instanceof dw2) && !(cancellationException instanceof CancellationException)) {
                            rr3Var.a(cancellationException);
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
                return objF;
            case 1:
                Activity activity3 = nk0Var2.d;
                rr3VarA2 = nk0Var2.c;
                rr3Var4 = (rr3) nk0Var2.b;
                ok0 ok0Var4 = (ok0) nk0Var2.a;
                try {
                    n32.b(obj);
                    activity2 = activity3;
                    rr3Var6 = rr3VarA2;
                    rr3Var5 = rr3Var4;
                    ok0Var3 = ok0Var4;
                    ja4Var = (ja4) obj;
                    if (ja4Var instanceof i01) {
                    }
                    j03 j03Var22 = j03.a;
                    fu.a((Closeable) r11, (Throwable) null);
                    return j03.a;
                } catch (Throwable th5) {
                    cancellationException2 = th5;
                    rr3Var4.b(cancellationException2);
                    if (!(cancellationException2 instanceof la4)) {
                    }
                }
                break;
            case 2:
            case 3:
                r11 = nk0Var2.b;
                rr3Var7 = (rr3) nk0Var2.a;
                try {
                    n32.b(obj);
                    r11 = r11;
                    j03 j03Var222 = j03.a;
                    fu.a((Closeable) r11, (Throwable) null);
                    return j03.a;
                } catch (Throwable th6) {
                    rr3Var4 = rr3Var7;
                    rr3VarA2 = r11;
                    cancellationException2 = th6;
                    rr3Var4.b(cancellationException2);
                    if (!(cancellationException2 instanceof la4)) {
                    }
                }
                break;
            case 4:
                Activity activity4 = nk0Var2.d;
                rr3VarA = nk0Var2.c;
                rr3Var = (rr3) nk0Var2.b;
                ok0 ok0Var5 = (ok0) nk0Var2.a;
                try {
                    n32.b(obj);
                    activity = activity4;
                    rr3Var3 = rr3VarA;
                    ok0Var2 = ok0Var5;
                    rr3Var2 = rr3Var;
                    ja4Var2 = (ja4) obj;
                    if (ja4Var2 instanceof i01) {
                    }
                    j03 j03Var42 = j03.a;
                    fu.a((Closeable) r112, (Throwable) null);
                    return j03.a;
                } catch (Throwable th7) {
                    cancellationException = th7;
                    rr3Var.b(cancellationException);
                    if (!(cancellationException instanceof la4)) {
                    }
                }
                break;
            case 5:
            case 6:
                r112 = nk0Var2.b;
                rr3Var8 = (rr3) nk0Var2.a;
                try {
                    n32.b(obj);
                    r112 = r112;
                    j03 j03Var422 = j03.a;
                    fu.a((Closeable) r112, (Throwable) null);
                    return j03.a;
                } catch (Throwable th8) {
                    rr3Var = rr3Var8;
                    rr3VarA = r112;
                    cancellationException = th8;
                    rr3Var.b(cancellationException);
                    if (!(cancellationException instanceof la4)) {
                    }
                }
                break;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(r10 r10Var) {
        uj0 uj0Var;
        o21 o21Var;
        ok0 ok0Var;
        if (r10Var instanceof uj0) {
            uj0Var = (uj0) r10Var;
            int i = uj0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                uj0Var.f = i - Integer.MIN_VALUE;
            } else {
                uj0Var = new uj0(this, r10Var);
            }
        }
        Object obj = uj0Var.d;
        Object objF = xz0.f();
        int i2 = uj0Var.f;
        String str = null;
        if (i2 == 0) {
            n32.b(obj);
            o21 o21Var2 = this.g;
            ex0 ex0Var = this.f;
            ex0Var.getClass();
            String str2 = (String) ex0Var.a("gads:drx_debug:debug_device_linking_url", "https://www.google.com/dfp/linkDevice", yr.o);
            uj0Var.a = this;
            uj0Var.b = o21Var2;
            uj0Var.c = this;
            uj0Var.f = 1;
            String str3 = this.l;
            if1 if1Var = this.j;
            if1Var.getClass();
            Object objA = if1.a(if1Var, str2, str3, null, uj0Var);
            if (objA == objF) {
                return objF;
            }
            o21Var = o21Var2;
            obj = objA;
            ok0Var = this;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = uj0Var.c;
            o21Var = uj0Var.b;
            ok0Var = uj0Var.a;
            n32.b(obj);
        }
        this.getClass();
        Intent intent = new Intent("android.intent.action.VIEW", (Uri) obj);
        Bundle bundle = new Bundle();
        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
        String str4 = this.p;
        if (str4 != null) {
            str = str4;
        } else {
            vz0.l("packageName");
        }
        bundle.putString("com.android.browser.application_id", str);
        intent.putExtras(bundle);
        o21Var.a(intent);
        ok0Var.k.set(false);
        return j03.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x022f A[Catch: all -> 0x023b, TryCatch #13 {all -> 0x023b, blocks: (B:123:0x0228, B:125:0x022f, B:127:0x0233, B:129:0x0237, B:132:0x023e, B:134:0x0242, B:136:0x0246, B:138:0x024a, B:139:0x024b, B:140:0x0250, B:141:0x0251, B:142:0x0258, B:143:0x0259, B:144:0x0260, B:145:0x0261), top: B:173:0x0228 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0261 A[Catch: all -> 0x023b, TRY_LEAVE, TryCatch #13 {all -> 0x023b, blocks: (B:123:0x0228, B:125:0x022f, B:127:0x0233, B:129:0x0237, B:132:0x023e, B:134:0x0242, B:136:0x0246, B:138:0x024a, B:139:0x024b, B:140:0x0250, B:141:0x0251, B:142:0x0258, B:143:0x0259, B:144:0x0260, B:145:0x0261), top: B:173:0x0228 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0134 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:60:0x012d, B:62:0x0134, B:64:0x0138, B:66:0x013c, B:69:0x0143, B:71:0x0147, B:73:0x014b, B:75:0x014f, B:76:0x0150, B:77:0x0155, B:78:0x0156, B:79:0x015d, B:80:0x015e, B:81:0x0165, B:82:0x0166), top: B:150:0x012d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0166 A[Catch: all -> 0x0140, TRY_LEAVE, TryCatch #0 {all -> 0x0140, blocks: (B:60:0x012d, B:62:0x0134, B:64:0x0138, B:66:0x013c, B:69:0x0143, B:71:0x0147, B:73:0x014b, B:75:0x014f, B:76:0x0150, B:77:0x0155, B:78:0x0156, B:79:0x015d, B:80:0x015e, B:81:0x0165, B:82:0x0166), top: B:150:0x012d }] */
    /* JADX WARN: Type inference failed for: r1v20, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v9, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(r10 r10Var) {
        vj0 vj0Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        a20 a20Var;
        xj0 xj0Var;
        tu2 tu2VarA;
        tu2 tu2Var;
        tu2 tu2Var2;
        a20 a20Var2;
        xj0 xj0Var2;
        tu2 tu2Var3;
        final ok0 ok0Var = this;
        if (r10Var instanceof vj0) {
            vj0Var = (vj0) r10Var;
            int i = vj0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                vj0Var.f = i - Integer.MIN_VALUE;
            } else {
                vj0Var = new vj0(ok0Var, r10Var);
            }
        }
        Object obj = vj0Var.d;
        Object objF = xz0.f();
        int i2 = vj0Var.f;
        if (i2 == 0) {
            n32.b(obj);
            g83 g83Var = ok0Var.c;
            s11 s11Var = s11.CUI_NAME_DEBUG_MENU_AD_INFO;
            ks3 ks3Var = ok0Var.o;
            List listL = tv.l();
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    Activity activityG = ok0Var.e.g();
                    if (activityG == null) {
                        xs3.a("No Activity context available for displaying the ad info dialog.", null, 6);
                        ok0Var.k.set(false);
                        j03 j03Var = j03.a;
                        fu.a(tu2VarA, (Throwable) null);
                        return j03Var;
                    }
                    String str = ok0Var.m;
                    if (str == null) {
                        str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    final String strA = ok0Var.a(str, false);
                    String str2 = ok0Var.m;
                    if (str2 == null) {
                        str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    try {
                        AlertDialog.Builder negativeButton = new AlertDialog.Builder(activityG, R.style.Theme.Material.Dialog.Alert).setMessage(ok0Var.a(str2, true)).setTitle("Ad Information").setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: m24
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                ok0.a(this.a, dialogInterface);
                            }
                        }).setNegativeButton("Close", new DialogInterface.OnClickListener() { // from class: n24
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i3) {
                                ok0.a(this.a, dialogInterface, i3);
                            }
                        });
                        if (ok0Var.f.M0()) {
                            negativeButton.setNeutralButton("Copy", new DialogInterface.OnClickListener() { // from class: b24
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i3) {
                                    ok0.a(this.a, strA, dialogInterface, i3);
                                }
                            });
                        }
                        negativeButton.setPositiveButton("Share", new DialogInterface.OnClickListener() { // from class: c24
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i3) {
                                ok0.b(this.a, strA, dialogInterface, i3);
                            }
                        });
                        a20Var2 = ok0Var.a;
                        xj0Var2 = new xj0(negativeButton, null);
                        vj0Var.a = ok0Var;
                        vj0Var.b = tu2VarA;
                        vj0Var.c = tu2VarA;
                        vj0Var.f = 1;
                    } catch (Throwable th) {
                        th = th;
                        tu2Var2 = tu2VarA;
                        rr3 rr3VarA2 = hs3.a();
                        rr3VarA2.e().m = false;
                        rr3VarA2.a(th);
                        ok0Var.k.set(false);
                        ((as3) ok0Var.d).a("Failed to show ad info dialog", th);
                        tu2Var = tu2VarA;
                        tu2Var3 = tu2Var2;
                        tu2VarA = tu2Var3;
                        j03 j03Var2 = j03.a;
                        fu.a(tu2Var, (Throwable) null);
                        return j03.a;
                    }
                    if (zn.g(a20Var2, xj0Var2, vj0Var) != objF) {
                        tu2 tu2Var4 = tu2VarA;
                        tu2Var3 = tu2Var4;
                        tu2Var = tu2Var4;
                        tu2VarA = tu2Var3;
                        j03 j03Var22 = j03.a;
                        fu.a(tu2Var, (Throwable) null);
                        return j03.a;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    tu2Var = tu2VarA;
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                    }
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    Activity activityG2 = ok0Var.e.g();
                    if (activityG2 == null) {
                        xs3.a("No Activity context available for displaying the ad info dialog.", null, 6);
                        ok0Var.k.set(false);
                        j03 j03Var3 = j03.a;
                        fu.a(rr3VarA, (Throwable) null);
                        return j03Var3;
                    }
                    String str3 = ok0Var.m;
                    if (str3 == null) {
                        str3 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    final String strA2 = ok0Var.a(str3, false);
                    String str4 = ok0Var.m;
                    if (str4 == null) {
                        str4 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    try {
                        AlertDialog.Builder negativeButton2 = new AlertDialog.Builder(activityG2, R.style.Theme.Material.Dialog.Alert).setMessage(ok0Var.a(str4, true)).setTitle("Ad Information").setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: m24
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                ok0.a(this.a, dialogInterface);
                            }
                        }).setNegativeButton("Close", new DialogInterface.OnClickListener() { // from class: n24
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i3) {
                                ok0.a(this.a, dialogInterface, i3);
                            }
                        });
                        if (ok0Var.f.M0()) {
                            negativeButton2.setNeutralButton("Copy", new DialogInterface.OnClickListener() { // from class: b24
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i3) {
                                    ok0.a(this.a, strA2, dialogInterface, i3);
                                }
                            });
                        }
                        negativeButton2.setPositiveButton("Share", new DialogInterface.OnClickListener() { // from class: c24
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i3) {
                                ok0.b(this.a, strA2, dialogInterface, i3);
                            }
                        });
                        a20Var = ok0Var.a;
                        xj0Var = new xj0(negativeButton2, null);
                        vj0Var.a = ok0Var;
                        vj0Var.b = rr3VarA;
                        vj0Var.c = rr3VarA;
                        vj0Var.f = 2;
                    } catch (Throwable th3) {
                        th = th3;
                        rr3Var2 = rr3VarA;
                        rr3 rr3VarA3 = hs3.a();
                        rr3VarA3.e().m = false;
                        rr3VarA3.a(th);
                        ok0Var.k.set(false);
                        ((as3) ok0Var.d).a("Failed to show ad info dialog", th);
                        rr3Var = rr3VarA;
                        rr3VarA = rr3Var2;
                        j03 j03Var4 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                        return j03.a;
                    }
                    if (zn.g(a20Var, xj0Var, vj0Var) != objF) {
                        rr3Var = rr3VarA;
                        rr3Var2 = rr3Var;
                        rr3VarA = rr3Var2;
                        j03 j03Var42 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                        return j03.a;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    rr3Var = rr3VarA;
                    rr3VarA.b(th);
                    if (th instanceof la4) {
                    }
                }
            }
            return objF;
        }
        if (i2 == 1) {
            ?? r1 = vj0Var.c;
            ?? r3 = vj0Var.b;
            ok0 ok0Var2 = vj0Var.a;
            try {
                try {
                    n32.b(obj);
                    tu2Var = r1;
                    tu2Var3 = r3;
                } catch (Throwable th5) {
                    th = th5;
                    tu2VarA = r1;
                    ok0Var = ok0Var2;
                    tu2Var2 = r3;
                    try {
                        rr3 rr3VarA22 = hs3.a();
                        rr3VarA22.e().m = false;
                        rr3VarA22.a(th);
                        ok0Var.k.set(false);
                        ((as3) ok0Var.d).a("Failed to show ad info dialog", th);
                        tu2Var = tu2VarA;
                        tu2Var3 = tu2Var2;
                        tu2VarA = tu2Var3;
                        j03 j03Var222 = j03.a;
                        fu.a(tu2Var, (Throwable) null);
                        return j03.a;
                    } catch (Throwable th6) {
                        th = th6;
                        tu2Var = tu2VarA;
                        tu2VarA = tu2Var2;
                        try {
                            tu2VarA.b(th);
                            if (th instanceof la4) {
                            }
                        } finally {
                        }
                    }
                }
                j03 j03Var2222 = j03.a;
                fu.a(tu2Var, (Throwable) null);
                return j03.a;
            } catch (Throwable th7) {
                th = th7;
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
            }
            tu2VarA = tu2Var3;
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = vj0Var.c;
            rr3Var2 = vj0Var.b;
            ok0 ok0Var3 = vj0Var.a;
            try {
                try {
                    n32.b(obj);
                } catch (Throwable th8) {
                    th = th8;
                    rr3VarA = rr3Var;
                    ok0Var = ok0Var3;
                    try {
                        rr3 rr3VarA32 = hs3.a();
                        rr3VarA32.e().m = false;
                        rr3VarA32.a(th);
                        ok0Var.k.set(false);
                        ((as3) ok0Var.d).a("Failed to show ad info dialog", th);
                        rr3Var = rr3VarA;
                        rr3VarA = rr3Var2;
                        j03 j03Var422 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                        return j03.a;
                    } catch (Throwable th9) {
                        th = th9;
                        rr3Var = rr3VarA;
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
                j03 j03Var4222 = j03.a;
                fu.a(rr3Var, (Throwable) null);
                return j03.a;
            } catch (Throwable th10) {
                th = th10;
                rr3VarA.b(th);
                if (th instanceof la4) {
                    throw th;
                }
                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                    rr3VarA.a(th);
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
            rr3VarA = rr3Var2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02bb A[Catch: all -> 0x02c7, TryCatch #3 {all -> 0x02c7, blocks: (B:116:0x02b4, B:118:0x02bb, B:120:0x02bf, B:122:0x02c3, B:125:0x02ca, B:127:0x02ce, B:129:0x02d2, B:131:0x02d6, B:132:0x02d7, B:133:0x02dc, B:134:0x02dd, B:135:0x02e4, B:136:0x02e5, B:137:0x02ec, B:138:0x02ed), top: B:239:0x02b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02ed A[Catch: all -> 0x02c7, TRY_LEAVE, TryCatch #3 {all -> 0x02c7, blocks: (B:116:0x02b4, B:118:0x02bb, B:120:0x02bf, B:122:0x02c3, B:125:0x02ca, B:127:0x02ce, B:129:0x02d2, B:131:0x02d6, B:132:0x02d7, B:133:0x02dc, B:134:0x02dd, B:135:0x02e4, B:136:0x02e5, B:137:0x02ec, B:138:0x02ed), top: B:239:0x02b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0337 A[Catch: all -> 0x006e, TryCatch #7 {all -> 0x006e, blocks: (B:196:0x0472, B:18:0x0064, B:24:0x0078, B:164:0x0375, B:27:0x008a, B:159:0x0358, B:161:0x0360, B:169:0x0383, B:30:0x009c, B:153:0x032f, B:155:0x0337), top: B:246:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0360 A[Catch: all -> 0x006e, TryCatch #7 {all -> 0x006e, blocks: (B:196:0x0472, B:18:0x0064, B:24:0x0078, B:164:0x0375, B:27:0x008a, B:159:0x0358, B:161:0x0360, B:169:0x0383, B:30:0x009c, B:153:0x032f, B:155:0x0337), top: B:246:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x048d A[Catch: all -> 0x0499, TryCatch #14 {all -> 0x0499, blocks: (B:207:0x0486, B:209:0x048d, B:211:0x0491, B:213:0x0495, B:216:0x049c, B:218:0x04a0, B:220:0x04a4, B:222:0x04a8, B:223:0x04a9, B:224:0x04ae, B:225:0x04af, B:226:0x04b6, B:227:0x04b7, B:228:0x04be, B:229:0x04bf), top: B:256:0x0486 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04bf A[Catch: all -> 0x0499, TRY_LEAVE, TryCatch #14 {all -> 0x0499, blocks: (B:207:0x0486, B:209:0x048d, B:211:0x0491, B:213:0x0495, B:216:0x049c, B:218:0x04a0, B:220:0x04a4, B:222:0x04a8, B:223:0x04a9, B:224:0x04ae, B:225:0x04af, B:226:0x04b6, B:227:0x04b7, B:228:0x04be, B:229:0x04bf), top: B:256:0x0486 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0168 A[Catch: all -> 0x00d8, TryCatch #13 {all -> 0x00d8, blocks: (B:107:0x02a1, B:38:0x00ce, B:44:0x00e2, B:75:0x01a5, B:47:0x00f4, B:70:0x0189, B:72:0x0191, B:80:0x01b3, B:50:0x0106, B:64:0x0160, B:66:0x0168), top: B:246:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0191 A[Catch: all -> 0x00d8, TryCatch #13 {all -> 0x00d8, blocks: (B:107:0x02a1, B:38:0x00ce, B:44:0x00e2, B:75:0x01a5, B:47:0x00f4, B:70:0x0189, B:72:0x0191, B:80:0x01b3, B:50:0x0106, B:64:0x0160, B:66:0x0168), top: B:246:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027a  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v76 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(r10 r10Var) {
        yj0 yj0Var;
        Closeable closeable;
        ?? r1;
        Closeable closeable2;
        ?? r12;
        Activity activityG;
        Closeable closeable3;
        Activity activityG2;
        Closeable closeable4;
        Activity activity;
        final ok0 ok0Var;
        ok0 ok0Var2;
        Object objB;
        ArrayList arrayList;
        Activity activity2;
        final int i;
        final int i2;
        int i3;
        Closeable closeable5;
        int i4;
        Closeable closeable6;
        ok0 ok0Var3;
        final ok0 ok0Var4;
        a20 a20Var;
        zj0 zj0Var;
        Activity activity3;
        final ok0 ok0Var5;
        ok0 ok0Var6;
        Object objB2;
        ArrayList arrayList2;
        Activity activity4;
        final int i5;
        final int i6;
        int i7;
        Closeable closeable7;
        int i8;
        Closeable closeable8;
        ok0 ok0Var7;
        final ok0 ok0Var8;
        a20 a20Var2;
        zj0 zj0Var2;
        ok0 ok0Var9 = this;
        if (r10Var instanceof yj0) {
            yj0Var = (yj0) r10Var;
            int i9 = yj0Var.k;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                yj0Var.k = i9 - Integer.MIN_VALUE;
            } else {
                yj0Var = new yj0(ok0Var9, r10Var);
            }
        }
        Object objA = yj0Var.i;
        Object objF = xz0.f();
        try {
            try {
                switch (yj0Var.k) {
                    case 0:
                        n32.b(objA);
                        g83 g83Var = ok0Var9.c;
                        s11 s11Var = s11.CUI_NAME_DEBUG_MENU_INSPECTOR_SETTINGS;
                        ks3 ks3Var = ok0Var9.o;
                        List listL = tv.l();
                        if (hs3.b().a == null) {
                            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                            try {
                                activityG2 = ok0Var9.e.g();
                                if (activityG2 == null) {
                                    xs3.a("No Activity context available for opening ad inspector settings.", null, 6);
                                    ok0Var9.k.set(false);
                                    j03 j03Var = j03.a;
                                    fu.a(tu2VarA, (Throwable) null);
                                    return j03Var;
                                }
                                if1 if1Var = ok0Var9.j;
                                yj0Var.a = ok0Var9;
                                yj0Var.b = tu2VarA;
                                yj0Var.c = tu2VarA;
                                yj0Var.d = activityG2;
                                yj0Var.k = 1;
                                if1Var.getClass();
                                Object objA2 = if1.a(if1Var, (r10) yj0Var);
                                if (objA2 != objF) {
                                    closeable = tu2VarA;
                                    closeable4 = closeable;
                                    objA = objA2;
                                    if (((Boolean) objA).booleanValue()) {
                                        if1 if1Var2 = ok0Var9.j;
                                        String str = ok0Var9.l;
                                        JsonObject jsonObject = ok0Var9.n;
                                        yj0Var.a = ok0Var9;
                                        yj0Var.b = closeable4;
                                        yj0Var.c = closeable;
                                        yj0Var.d = activityG2;
                                        ok0 ok0Var10 = ok0Var9;
                                        yj0Var.k = 2;
                                        if1Var2.getClass();
                                        objA = if1.a(if1Var2, str, jsonObject, (r10) yj0Var);
                                        if (objA != objF) {
                                            activity = activityG2;
                                            ok0Var2 = ok0Var10;
                                            if (((Boolean) objA).booleanValue()) {
                                                yj0Var.a = closeable4;
                                                yj0Var.b = closeable;
                                                yj0Var.c = null;
                                                yj0Var.d = null;
                                                yj0Var.k = 3;
                                                if (ok0Var2.c(yj0Var) == objF) {
                                                }
                                                j03 j03Var2 = j03.a;
                                                fu.a(closeable, (Throwable) null);
                                                return j03Var2;
                                            }
                                            ok0Var = ok0Var2;
                                            ArrayList arrayList3 = new ArrayList();
                                            arrayList3.add("None");
                                            int size = arrayList3.size() - 1;
                                            arrayList3.add("Shake");
                                            int size2 = arrayList3.size() - 1;
                                            arrayList3.add("Flick");
                                            int size3 = arrayList3.size() - 1;
                                            if1 if1Var3 = ok0Var.j;
                                            yj0Var.a = ok0Var;
                                            yj0Var.b = closeable4;
                                            yj0Var.c = closeable;
                                            yj0Var.d = activity;
                                            yj0Var.e = arrayList3;
                                            yj0Var.f = size;
                                            yj0Var.g = size2;
                                            yj0Var.h = size3;
                                            yj0Var.k = 4;
                                            if1Var3.getClass();
                                            objB = if1.b(if1Var3, yj0Var);
                                            if (objB != objF) {
                                                arrayList = arrayList3;
                                                objA = objB;
                                                activity2 = activity;
                                                i = size2;
                                                i2 = size3;
                                                i3 = size;
                                                closeable5 = closeable4;
                                                try {
                                                    i4 = defpackage.y14.a[((og1) objA).y().ordinal()];
                                                    if (i4 != 1) {
                                                        i3 = i2;
                                                    } else if (i4 == 2) {
                                                        i3 = i;
                                                    }
                                                    final AtomicInteger atomicInteger = new AtomicInteger(i3);
                                                    try {
                                                        AlertDialog.Builder builder = new AlertDialog.Builder(activity2, R.style.Theme.Material.Dialog.Alert);
                                                        builder.setTitle("Setup gesture");
                                                        builder.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), i3, new DialogInterface.OnClickListener() { // from class: i24
                                                            @Override // android.content.DialogInterface.OnClickListener
                                                            public final void onClick(DialogInterface dialogInterface, int i10) {
                                                                ok0.a(atomicInteger, dialogInterface, i10);
                                                            }
                                                        });
                                                        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: j24
                                                            @Override // android.content.DialogInterface.OnCancelListener
                                                            public final void onCancel(DialogInterface dialogInterface) {
                                                                ok0.b(this.a, dialogInterface);
                                                            }
                                                        });
                                                        builder.setNegativeButton("Dismiss", new DialogInterface.OnClickListener() { // from class: k24
                                                            @Override // android.content.DialogInterface.OnClickListener
                                                            public final void onClick(DialogInterface dialogInterface, int i10) {
                                                                ok0.b(this.a, dialogInterface, i10);
                                                            }
                                                        });
                                                        final int i10 = i3;
                                                        ok0Var4 = ok0Var;
                                                        try {
                                                            ok0Var = ok0Var4;
                                                            builder.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: l24
                                                                @Override // android.content.DialogInterface.OnClickListener
                                                                public final void onClick(DialogInterface dialogInterface, int i11) {
                                                                    ok0.a(this.a, atomicInteger, i10, i2, i, dialogInterface, i11);
                                                                }
                                                            });
                                                            a20Var = ok0Var.a;
                                                            zj0Var = new zj0(builder, null);
                                                            yj0Var.a = ok0Var;
                                                            yj0Var.b = closeable5;
                                                            yj0Var.c = closeable;
                                                            yj0Var.d = null;
                                                            yj0Var.e = null;
                                                            yj0Var.k = 5;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            ok0Var = ok0Var4;
                                                            closeable6 = closeable;
                                                            ok0Var3 = ok0Var;
                                                            try {
                                                                rr3 rr3VarA = hs3.a();
                                                                rr3VarA.e().m = false;
                                                                rr3VarA.a(th);
                                                                ok0Var3.k.set(false);
                                                                ((as3) ok0Var3.d).a("Failed to show inspector settings dialog", th);
                                                                Closeable closeable9 = closeable6;
                                                                j03 j03Var3 = j03.a;
                                                                fu.a(closeable9, (Throwable) null);
                                                                return j03.a;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                closeable = closeable6;
                                                                Closeable closeable10 = closeable5;
                                                                r1 = closeable10;
                                                                try {
                                                                    r1.b(th);
                                                                    if (th instanceof la4) {
                                                                        throw th;
                                                                    }
                                                                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                                                        r1.a(th);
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
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                    }
                                                    if (zn.g(a20Var, zj0Var, yj0Var) != objF) {
                                                        closeable6 = closeable;
                                                        Closeable closeable92 = closeable6;
                                                        j03 j03Var32 = j03.a;
                                                        fu.a(closeable92, (Throwable) null);
                                                        return j03.a;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    r1 = closeable5;
                                                    r1.b(th);
                                                    if (th instanceof la4) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        ok0 ok0Var11 = ok0Var9;
                                        activity = activityG2;
                                        ok0Var = ok0Var11;
                                        ArrayList arrayList32 = new ArrayList();
                                        arrayList32.add("None");
                                        int size4 = arrayList32.size() - 1;
                                        arrayList32.add("Shake");
                                        int size22 = arrayList32.size() - 1;
                                        arrayList32.add("Flick");
                                        int size32 = arrayList32.size() - 1;
                                        if1 if1Var32 = ok0Var.j;
                                        yj0Var.a = ok0Var;
                                        yj0Var.b = closeable4;
                                        yj0Var.c = closeable;
                                        yj0Var.d = activity;
                                        yj0Var.e = arrayList32;
                                        yj0Var.f = size4;
                                        yj0Var.g = size22;
                                        yj0Var.h = size32;
                                        yj0Var.k = 4;
                                        if1Var32.getClass();
                                        objB = if1.b(if1Var32, yj0Var);
                                        if (objB != objF) {
                                        }
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                closeable = tu2VarA;
                                r1 = tu2VarA;
                                r1.b(th);
                                if (th instanceof la4) {
                                }
                            }
                        } else {
                            rr3 rr3VarA2 = hs3.a(s11Var, tv.l(), true);
                            try {
                                activityG = ok0Var9.e.g();
                                if (activityG == null) {
                                    xs3.a("No Activity context available for opening ad inspector settings.", null, 6);
                                    ok0Var9.k.set(false);
                                    j03 j03Var4 = j03.a;
                                    fu.a(rr3VarA2, (Throwable) null);
                                    return j03Var4;
                                }
                                if1 if1Var4 = ok0Var9.j;
                                yj0Var.a = ok0Var9;
                                yj0Var.b = rr3VarA2;
                                yj0Var.c = rr3VarA2;
                                yj0Var.d = activityG;
                                yj0Var.k = 6;
                                if1Var4.getClass();
                                Object objA3 = if1.a(if1Var4, (r10) yj0Var);
                                if (objA3 != objF) {
                                    closeable2 = rr3VarA2;
                                    closeable3 = closeable2;
                                    objA = objA3;
                                    if (((Boolean) objA).booleanValue()) {
                                        if1 if1Var5 = ok0Var9.j;
                                        String str2 = ok0Var9.l;
                                        JsonObject jsonObject2 = ok0Var9.n;
                                        yj0Var.a = ok0Var9;
                                        yj0Var.b = closeable3;
                                        yj0Var.c = closeable2;
                                        yj0Var.d = activityG;
                                        ok0 ok0Var12 = ok0Var9;
                                        yj0Var.k = 7;
                                        if1Var5.getClass();
                                        objA = if1.a(if1Var5, str2, jsonObject2, (r10) yj0Var);
                                        if (objA != objF) {
                                            activity3 = activityG;
                                            ok0Var6 = ok0Var12;
                                            if (((Boolean) objA).booleanValue()) {
                                                yj0Var.a = closeable3;
                                                yj0Var.b = closeable2;
                                                yj0Var.c = null;
                                                yj0Var.d = null;
                                                yj0Var.k = 8;
                                                if (ok0Var6.c(yj0Var) == objF) {
                                                }
                                                j03 j03Var5 = j03.a;
                                                fu.a(closeable2, (Throwable) null);
                                                return j03Var5;
                                            }
                                            ok0Var5 = ok0Var6;
                                            ArrayList arrayList4 = new ArrayList();
                                            arrayList4.add("None");
                                            int size5 = arrayList4.size() - 1;
                                            arrayList4.add("Shake");
                                            int size6 = arrayList4.size() - 1;
                                            arrayList4.add("Flick");
                                            int size7 = arrayList4.size() - 1;
                                            if1 if1Var6 = ok0Var5.j;
                                            yj0Var.a = ok0Var5;
                                            yj0Var.b = closeable3;
                                            yj0Var.c = closeable2;
                                            yj0Var.d = activity3;
                                            yj0Var.e = arrayList4;
                                            yj0Var.f = size5;
                                            yj0Var.g = size6;
                                            yj0Var.h = size7;
                                            yj0Var.k = 9;
                                            if1Var6.getClass();
                                            objB2 = if1.b(if1Var6, yj0Var);
                                            if (objB2 != objF) {
                                                arrayList2 = arrayList4;
                                                objA = objB2;
                                                activity4 = activity3;
                                                i5 = size6;
                                                i6 = size7;
                                                i7 = size5;
                                                closeable7 = closeable3;
                                                try {
                                                    i8 = defpackage.y14.a[((og1) objA).y().ordinal()];
                                                    if (i8 != 1) {
                                                        i7 = i6;
                                                    } else if (i8 == 2) {
                                                        i7 = i5;
                                                    }
                                                    final AtomicInteger atomicInteger2 = new AtomicInteger(i7);
                                                    try {
                                                        AlertDialog.Builder builder2 = new AlertDialog.Builder(activity4, R.style.Theme.Material.Dialog.Alert);
                                                        builder2.setTitle("Setup gesture");
                                                        builder2.setSingleChoiceItems((CharSequence[]) arrayList2.toArray(new String[0]), i7, new DialogInterface.OnClickListener() { // from class: i24
                                                            @Override // android.content.DialogInterface.OnClickListener
                                                            public final void onClick(DialogInterface dialogInterface, int i102) {
                                                                ok0.a(atomicInteger2, dialogInterface, i102);
                                                            }
                                                        });
                                                        builder2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: j24
                                                            @Override // android.content.DialogInterface.OnCancelListener
                                                            public final void onCancel(DialogInterface dialogInterface) {
                                                                ok0.b(this.a, dialogInterface);
                                                            }
                                                        });
                                                        builder2.setNegativeButton("Dismiss", new DialogInterface.OnClickListener() { // from class: k24
                                                            @Override // android.content.DialogInterface.OnClickListener
                                                            public final void onClick(DialogInterface dialogInterface, int i102) {
                                                                ok0.b(this.a, dialogInterface, i102);
                                                            }
                                                        });
                                                        final int i11 = i7;
                                                        ok0Var8 = ok0Var5;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                    }
                                                    try {
                                                        ok0Var5 = ok0Var8;
                                                        builder2.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: l24
                                                            @Override // android.content.DialogInterface.OnClickListener
                                                            public final void onClick(DialogInterface dialogInterface, int i112) {
                                                                ok0.a(this.a, atomicInteger2, i11, i6, i5, dialogInterface, i112);
                                                            }
                                                        });
                                                        a20Var2 = ok0Var5.a;
                                                        zj0Var2 = new zj0(builder2, null);
                                                        yj0Var.a = ok0Var5;
                                                        yj0Var.b = closeable7;
                                                        yj0Var.c = closeable2;
                                                        yj0Var.d = null;
                                                        yj0Var.e = null;
                                                        yj0Var.k = 10;
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        ok0Var5 = ok0Var8;
                                                        closeable8 = closeable2;
                                                        ok0Var7 = ok0Var5;
                                                        try {
                                                            rr3 rr3VarA3 = hs3.a();
                                                            rr3VarA3.e().m = false;
                                                            rr3VarA3.a(th);
                                                            ok0Var7.k.set(false);
                                                            ((as3) ok0Var7.d).a("Failed to show inspector settings dialog", th);
                                                            Closeable closeable11 = closeable8;
                                                            j03 j03Var6 = j03.a;
                                                            fu.a(closeable11, (Throwable) null);
                                                            return j03.a;
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            closeable2 = closeable8;
                                                            Closeable closeable12 = closeable7;
                                                            r12 = closeable12;
                                                            try {
                                                                r12.b(th);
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
                                                    if (zn.g(a20Var2, zj0Var2, yj0Var) != objF) {
                                                        closeable8 = closeable2;
                                                        Closeable closeable112 = closeable8;
                                                        j03 j03Var62 = j03.a;
                                                        fu.a(closeable112, (Throwable) null);
                                                        return j03.a;
                                                    }
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    r12 = closeable7;
                                                    r12.b(th);
                                                    if (th instanceof la4) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        ok0 ok0Var13 = ok0Var9;
                                        activity3 = activityG;
                                        ok0Var5 = ok0Var13;
                                        ArrayList arrayList42 = new ArrayList();
                                        arrayList42.add("None");
                                        int size52 = arrayList42.size() - 1;
                                        arrayList42.add("Shake");
                                        int size62 = arrayList42.size() - 1;
                                        arrayList42.add("Flick");
                                        int size72 = arrayList42.size() - 1;
                                        if1 if1Var62 = ok0Var5.j;
                                        yj0Var.a = ok0Var5;
                                        yj0Var.b = closeable3;
                                        yj0Var.c = closeable2;
                                        yj0Var.d = activity3;
                                        yj0Var.e = arrayList42;
                                        yj0Var.f = size52;
                                        yj0Var.g = size62;
                                        yj0Var.h = size72;
                                        yj0Var.k = 9;
                                        if1Var62.getClass();
                                        objB2 = if1.b(if1Var62, yj0Var);
                                        if (objB2 != objF) {
                                        }
                                    }
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                closeable2 = rr3VarA2;
                                r12 = rr3VarA2;
                                r12.b(th);
                                if (th instanceof la4) {
                                    throw th;
                                }
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    r12.a(th);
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
                        return objF;
                    case 1:
                        Activity activity5 = yj0Var.d;
                        closeable = yj0Var.c;
                        closeable4 = (rr3) yj0Var.b;
                        ok0 ok0Var14 = (ok0) yj0Var.a;
                        n32.b(objA);
                        activityG2 = activity5;
                        ok0Var9 = ok0Var14;
                        if (((Boolean) objA).booleanValue()) {
                        }
                        break;
                    case 2:
                        activity = yj0Var.d;
                        closeable = yj0Var.c;
                        closeable4 = (rr3) yj0Var.b;
                        ok0Var2 = (ok0) yj0Var.a;
                        n32.b(objA);
                        if (((Boolean) objA).booleanValue()) {
                        }
                        break;
                    case 3:
                        closeable = yj0Var.b;
                        n32.b(objA);
                        j03 j03Var22 = j03.a;
                        fu.a(closeable, (Throwable) null);
                        return j03Var22;
                    case 4:
                        int i12 = yj0Var.h;
                        int i13 = yj0Var.g;
                        i3 = yj0Var.f;
                        arrayList = yj0Var.e;
                        activity2 = yj0Var.d;
                        closeable = yj0Var.c;
                        closeable4 = (rr3) yj0Var.b;
                        ok0Var = (ok0) yj0Var.a;
                        n32.b(objA);
                        i2 = i12;
                        i = i13;
                        closeable5 = closeable4;
                        i4 = defpackage.y14.a[((og1) objA).y().ordinal()];
                        if (i4 != 1) {
                        }
                        final AtomicInteger atomicInteger3 = new AtomicInteger(i3);
                        AlertDialog.Builder builder3 = new AlertDialog.Builder(activity2, R.style.Theme.Material.Dialog.Alert);
                        builder3.setTitle("Setup gesture");
                        builder3.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), i3, new DialogInterface.OnClickListener() { // from class: i24
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i102) {
                                ok0.a(atomicInteger3, dialogInterface, i102);
                            }
                        });
                        builder3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: j24
                            @Override // android.content.DialogInterface.OnCancelListener
                            public final void onCancel(DialogInterface dialogInterface) {
                                ok0.b(this.a, dialogInterface);
                            }
                        });
                        builder3.setNegativeButton("Dismiss", new DialogInterface.OnClickListener() { // from class: k24
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i102) {
                                ok0.b(this.a, dialogInterface, i102);
                            }
                        });
                        final int i102 = i3;
                        ok0Var4 = ok0Var;
                        ok0Var = ok0Var4;
                        builder3.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: l24
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i112) {
                                ok0.a(this.a, atomicInteger3, i102, i2, i, dialogInterface, i112);
                            }
                        });
                        a20Var = ok0Var.a;
                        zj0Var = new zj0(builder3, null);
                        yj0Var.a = ok0Var;
                        yj0Var.b = closeable5;
                        yj0Var.c = closeable;
                        yj0Var.d = null;
                        yj0Var.e = null;
                        yj0Var.k = 5;
                        if (zn.g(a20Var, zj0Var, yj0Var) != objF) {
                        }
                        return objF;
                    case 5:
                        closeable6 = yj0Var.c;
                        closeable5 = (rr3) yj0Var.b;
                        ok0Var3 = (ok0) yj0Var.a;
                        try {
                            n32.b(objA);
                        } catch (Throwable th11) {
                            th = th11;
                            rr3 rr3VarA4 = hs3.a();
                            rr3VarA4.e().m = false;
                            rr3VarA4.a(th);
                            ok0Var3.k.set(false);
                            ((as3) ok0Var3.d).a("Failed to show inspector settings dialog", th);
                            Closeable closeable922 = closeable6;
                            j03 j03Var322 = j03.a;
                            fu.a(closeable922, (Throwable) null);
                            return j03.a;
                        }
                        Closeable closeable9222 = closeable6;
                        j03 j03Var3222 = j03.a;
                        fu.a(closeable9222, (Throwable) null);
                        return j03.a;
                    case 6:
                        Activity activity6 = yj0Var.d;
                        closeable2 = yj0Var.c;
                        closeable3 = (rr3) yj0Var.b;
                        ok0 ok0Var15 = (ok0) yj0Var.a;
                        n32.b(objA);
                        activityG = activity6;
                        ok0Var9 = ok0Var15;
                        if (((Boolean) objA).booleanValue()) {
                        }
                        break;
                    case 7:
                        activity3 = yj0Var.d;
                        closeable2 = yj0Var.c;
                        closeable3 = (rr3) yj0Var.b;
                        ok0Var6 = (ok0) yj0Var.a;
                        n32.b(objA);
                        if (((Boolean) objA).booleanValue()) {
                        }
                        break;
                    case 8:
                        closeable2 = yj0Var.b;
                        n32.b(objA);
                        j03 j03Var52 = j03.a;
                        fu.a(closeable2, (Throwable) null);
                        return j03Var52;
                    case 9:
                        int i14 = yj0Var.h;
                        int i15 = yj0Var.g;
                        i7 = yj0Var.f;
                        arrayList2 = yj0Var.e;
                        activity4 = yj0Var.d;
                        closeable2 = yj0Var.c;
                        closeable3 = (rr3) yj0Var.b;
                        ok0Var5 = (ok0) yj0Var.a;
                        n32.b(objA);
                        i6 = i14;
                        i5 = i15;
                        closeable7 = closeable3;
                        i8 = defpackage.y14.a[((og1) objA).y().ordinal()];
                        if (i8 != 1) {
                        }
                        final AtomicInteger atomicInteger22 = new AtomicInteger(i7);
                        AlertDialog.Builder builder22 = new AlertDialog.Builder(activity4, R.style.Theme.Material.Dialog.Alert);
                        builder22.setTitle("Setup gesture");
                        builder22.setSingleChoiceItems((CharSequence[]) arrayList2.toArray(new String[0]), i7, new DialogInterface.OnClickListener() { // from class: i24
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i1022) {
                                ok0.a(atomicInteger22, dialogInterface, i1022);
                            }
                        });
                        builder22.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: j24
                            @Override // android.content.DialogInterface.OnCancelListener
                            public final void onCancel(DialogInterface dialogInterface) {
                                ok0.b(this.a, dialogInterface);
                            }
                        });
                        builder22.setNegativeButton("Dismiss", new DialogInterface.OnClickListener() { // from class: k24
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i1022) {
                                ok0.b(this.a, dialogInterface, i1022);
                            }
                        });
                        final int i112 = i7;
                        ok0Var8 = ok0Var5;
                        ok0Var5 = ok0Var8;
                        builder22.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: l24
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i1122) {
                                ok0.a(this.a, atomicInteger22, i112, i6, i5, dialogInterface, i1122);
                            }
                        });
                        a20Var2 = ok0Var5.a;
                        zj0Var2 = new zj0(builder22, null);
                        yj0Var.a = ok0Var5;
                        yj0Var.b = closeable7;
                        yj0Var.c = closeable2;
                        yj0Var.d = null;
                        yj0Var.e = null;
                        yj0Var.k = 10;
                        if (zn.g(a20Var2, zj0Var2, yj0Var) != objF) {
                        }
                        return objF;
                    case 10:
                        closeable8 = yj0Var.c;
                        closeable7 = (rr3) yj0Var.b;
                        ok0Var7 = (ok0) yj0Var.a;
                        try {
                            n32.b(objA);
                        } catch (Throwable th12) {
                            th = th12;
                            rr3 rr3VarA32 = hs3.a();
                            rr3VarA32.e().m = false;
                            rr3VarA32.a(th);
                            ok0Var7.k.set(false);
                            ((as3) ok0Var7.d).a("Failed to show inspector settings dialog", th);
                            Closeable closeable1122 = closeable8;
                            j03 j03Var622 = j03.a;
                            fu.a(closeable1122, (Throwable) null);
                            return j03.a;
                        }
                        Closeable closeable11222 = closeable8;
                        j03 j03Var6222 = j03.a;
                        fu.a(closeable11222, (Throwable) null);
                        return j03.a;
                    default:
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th13) {
                th = th13;
            }
        } catch (Throwable th14) {
            th = th14;
        }
    }

    public static final void c(ok0 ok0Var, DialogInterface dialogInterface, int i) {
        ok0Var.getClass();
        ok0Var.k.set(false);
    }

    public static final void c(ok0 ok0Var, DialogInterface dialogInterface) {
        ok0Var.getClass();
        ok0Var.k.set(false);
    }

    public final Object b(r10 r10Var) {
        if1 if1Var = this.j;
        ae1 ae1Var = ae1.d;
        OnAdInspectorClosedListener onAdInspectorClosedListener = new OnAdInspectorClosedListener() { // from class: h24
            @Override // com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener
            public final void a(AdInspectorError adInspectorError) {
                ok0.a(this.a, adInspectorError);
            }
        };
        if1Var.getClass();
        Object objA = if1.a(if1Var, ae1Var, onAdInspectorClosedListener, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public static final void b(ok0 ok0Var, String str, DialogInterface dialogInterface, int i) {
        ok0Var.getClass();
        str.getClass();
        boolean zM0 = ok0Var.f.M0();
        Activity activityG = ok0Var.e.g();
        if (activityG == null) {
            return;
        }
        if (zM0) {
            byte[] bytes = str.getBytes(defpackage.zs.b);
            bytes.getClass();
            if (bytes.length > 100000) {
                Toast.makeText(activityG.getApplicationContext(), "Text too large to share, please use Copy", 1).show();
                o20 o20Var = ok0Var.b;
                rj0 rj0Var = new rj0(ok0Var, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(rj0Var, null), 2, (Object) null);
                return;
            }
        }
        ok0Var.g.a(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str), "Share via"));
        if (zM0) {
            return;
        }
        ok0Var.k.set(false);
    }

    public static final void b(ok0 ok0Var, DialogInterface dialogInterface) {
        ok0Var.getClass();
        o20 o20Var = ok0Var.b;
        ak0 ak0Var = new ak0(ok0Var, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(ak0Var, null), 2, (Object) null);
    }

    public static final void b(ok0 ok0Var, DialogInterface dialogInterface, int i) {
        ok0Var.getClass();
        o20 o20Var = ok0Var.b;
        bk0 bk0Var = new bk0(ok0Var, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(bk0Var, null), 2, (Object) null);
    }

    public static final void d(ok0 ok0Var, DialogInterface dialogInterface) {
        ok0Var.getClass();
        ok0Var.k.set(false);
    }

    public static final void d(ok0 ok0Var, DialogInterface dialogInterface, int i) {
        ok0Var.getClass();
        o21 o21Var = ok0Var.g;
        Intent intent = new Intent("android.intent.action.VIEW", q);
        Bundle bundle = new Bundle();
        String str = null;
        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
        String str2 = ok0Var.p;
        if (str2 != null) {
            str = str2;
        } else {
            vz0.l("packageName");
        }
        bundle.putString("com.android.browser.application_id", str);
        intent.putExtras(bundle);
        o21Var.a(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x020e A[Catch: all -> 0x021a, TryCatch #9 {all -> 0x021a, blocks: (B:102:0x0207, B:104:0x020e, B:106:0x0212, B:108:0x0216, B:111:0x021d, B:113:0x0221, B:115:0x0225, B:117:0x0229, B:118:0x022a, B:119:0x022f, B:120:0x0230, B:121:0x0237, B:122:0x0238, B:123:0x023f, B:124:0x0240), top: B:145:0x0207 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0240 A[Catch: all -> 0x021a, TRY_LEAVE, TryCatch #9 {all -> 0x021a, blocks: (B:102:0x0207, B:104:0x020e, B:106:0x0212, B:108:0x0216, B:111:0x021d, B:113:0x0221, B:115:0x0225, B:117:0x0229, B:118:0x022a, B:119:0x022f, B:120:0x0230, B:121:0x0237, B:122:0x0238, B:123:0x023f, B:124:0x0240), top: B:145:0x0207 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013f A[Catch: all -> 0x0145, TryCatch #4 {all -> 0x0145, blocks: (B:47:0x0139, B:49:0x013f, B:54:0x0149), top: B:137:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0149 A[Catch: all -> 0x0145, TRY_LEAVE, TryCatch #4 {all -> 0x0145, blocks: (B:47:0x0139, B:49:0x013f, B:54:0x0149), top: B:137:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        pj0 pj0Var;
        Closeable closeableA;
        rr3 rr3Var;
        rr3 rr3Var2;
        rr3 rr3Var3;
        e81 e81Var;
        defpackage.dm3 dm3Var;
        Closeable closeable;
        ok0 ok0Var;
        rr3 rr3Var4;
        ja4 ja4Var;
        Closeable closeable2;
        i01 m01Var;
        Closeable closeable3;
        String str;
        int i;
        rr3 rr3Var5;
        if1 if1Var;
        String str2;
        String str3;
        ok0 ok0Var2 = this;
        if (r10Var instanceof pj0) {
            pj0Var = (pj0) r10Var;
            int i2 = pj0Var.i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pj0Var.i = i2 - Integer.MIN_VALUE;
            } else {
                pj0Var = new pj0(ok0Var2, r10Var);
            }
        }
        pj0 pj0Var2 = pj0Var;
        Object objB = pj0Var2.g;
        Object objF = xz0.f();
        ?? r3 = pj0Var2.i;
        String str4 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        try {
            if (r3 == 0) {
                n32.b(objB);
                s11 s11Var = s11.CUI_NAME_CREATIVE_PREVIEW_LINKING;
                WeakHashMap weakHashMap = hs3.a;
                closeableA = hs3.a(s11Var, tv.l(), true);
                try {
                    defpackage.dm3 dm3Var2 = ok0Var2.i;
                    e81 e81Var2 = new e81();
                    ex0 ex0Var = ok0Var2.f;
                    ex0Var.getClass();
                    String str5 = (String) ex0Var.a("gads:drx_debug:in_app_preview_status_url", "https://www.google.com/dfp/inAppPreview", yr.o);
                    pj0Var2.a = ok0Var2;
                    pj0Var2.b = closeableA;
                    pj0Var2.c = closeableA;
                    pj0Var2.d = e81Var2;
                    pj0Var2.e = dm3Var2;
                    pj0Var2.i = 1;
                    String str6 = ok0Var2.l;
                    if1 if1Var2 = ok0Var2.j;
                    if1Var2.getClass();
                    Object objA = if1.a(if1Var2, str5, str6, null, pj0Var2);
                    if (objA != objF) {
                        rr3Var2 = closeableA;
                        rr3Var3 = rr3Var2;
                        e81Var = e81Var2;
                        dm3Var = dm3Var2;
                        objB = objA;
                        String string = ((Uri) objB).toString();
                        string.getClass();
                        f81 f81VarA = e81Var.b(string).a();
                        ex0 ex0Var2 = ok0Var2.f;
                        ex0Var2.getClass();
                        a aVar = s80.b;
                        s80 s80VarK = s80.k(((s80) ex0Var2.a("gads:drx_debug:timeout_ms", s80.k(u80.s(5, defpackage.w80.e)), yr.j)).W());
                        pj0Var2.a = ok0Var2;
                        pj0Var2.b = rr3Var3;
                        pj0Var2.c = rr3Var2;
                        pj0Var2.d = null;
                        pj0Var2.e = null;
                        pj0Var2.i = 2;
                        objB = defpackage.dm3.b(dm3Var, f81VarA, s80VarK, false, pj0Var2, 28);
                        if (objB != objF) {
                        }
                    }
                    return objF;
                } catch (Throwable th) {
                    th = th;
                    rr3Var = closeableA;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else if (r3 == 1) {
                defpackage.dm3 dm3Var3 = pj0Var2.e;
                e81 e81Var3 = (e81) pj0Var2.d;
                closeableA = (Closeable) pj0Var2.c;
                rr3Var = (rr3) pj0Var2.b;
                ok0 ok0Var3 = (ok0) pj0Var2.a;
                try {
                    n32.b(objB);
                    rr3Var2 = closeableA;
                    rr3Var3 = rr3Var;
                    e81Var = e81Var3;
                    dm3Var = dm3Var3;
                    ok0Var2 = ok0Var3;
                    try {
                        String string2 = ((Uri) objB).toString();
                        string2.getClass();
                        f81 f81VarA2 = e81Var.b(string2).a();
                        ex0 ex0Var22 = ok0Var2.f;
                        ex0Var22.getClass();
                        a aVar2 = s80.b;
                        s80 s80VarK2 = s80.k(((s80) ex0Var22.a("gads:drx_debug:timeout_ms", s80.k(u80.s(5, defpackage.w80.e)), yr.j)).W());
                        pj0Var2.a = ok0Var2;
                        pj0Var2.b = rr3Var3;
                        pj0Var2.c = rr3Var2;
                        pj0Var2.d = null;
                        pj0Var2.e = null;
                        pj0Var2.i = 2;
                        objB = defpackage.dm3.b(dm3Var, f81VarA2, s80VarK2, false, pj0Var2, 28);
                        if (objB != objF) {
                            closeable = rr3Var2;
                            ok0Var = ok0Var2;
                            ja4Var = (ja4) objB;
                            if (ja4Var instanceof i01) {
                            }
                            rr3Var4 = rr3Var3;
                        }
                        return objF;
                    } catch (Throwable th2) {
                        th = th2;
                        closeableA = rr3Var2;
                        rr3Var = rr3Var3;
                        rr3Var.b(th);
                        if (!(th instanceof la4)) {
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
                } catch (Throwable th3) {
                    th = th3;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else if (r3 == 2) {
                closeable = (Closeable) pj0Var2.c;
                rr3Var4 = (rr3) pj0Var2.b;
                ok0Var2 = (ok0) pj0Var2.a;
                try {
                    n32.b(objB);
                    rr3Var3 = rr3Var4;
                    ok0Var = ok0Var2;
                } catch (Throwable th4) {
                    th = th4;
                    closeableA = closeable;
                    rr3Var = rr3Var4;
                    try {
                        rr3Var.b(th);
                        if (!(th instanceof la4)) {
                        }
                    } finally {
                    }
                }
                try {
                    ja4Var = (ja4) objB;
                    if (ja4Var instanceof i01) {
                        ja4Var.getClass();
                        try {
                            p53 p53Var = ((h81) ((q01) ja4Var).b).d;
                            if (p53Var != null) {
                                JsonObject jsonObject = (JsonObject) new Gson().fromJson(p53.a(p53Var), JsonObject.class);
                                ok0Var.h.g.set(ds1.a(jsonObject, "gct", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED));
                                String strA = ds1.a(jsonObject, "status", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                ?? r13 = (vz0.a(strA, "0") || vz0.a(strA, "2")) ? 1 : 0;
                                if1 if1Var3 = ok0Var.j;
                                pj0Var2.a = ok0Var;
                                pj0Var2.b = rr3Var3;
                                pj0Var2.c = closeable;
                                pj0Var2.d = strA;
                                pj0Var2.f = r13;
                                pj0Var2.i = 3;
                                if1Var3.getClass();
                                if (if1.a(if1Var3, (boolean) r13, (r10) pj0Var2) != objF) {
                                    closeable3 = closeable;
                                    str = strA;
                                    i = r13;
                                    if1Var = ok0Var.j;
                                    if (i != 0) {
                                        str4 = str3;
                                    }
                                    pj0Var2.a = rr3Var3;
                                    pj0Var2.b = closeable3;
                                    pj0Var2.c = str;
                                    pj0Var2.d = null;
                                    pj0Var2.i = 4;
                                    if1Var.getClass();
                                    if (if1.a(if1Var, str4, (r10) pj0Var2) != objF) {
                                    }
                                }
                                return objF;
                            }
                            m01Var = new m01("Null response body when fetching creative preview token", kk1.a);
                        } catch (Throwable th5) {
                            th = th5;
                            closeable2 = closeable;
                            rr3Var5 = rr3Var3;
                            m01Var = new j01(th, null, null, 6);
                            rr3Var4 = rr3Var5;
                            closeable = closeable2;
                            xs3.a(m01Var, false);
                            fu.a(closeable, (Throwable) null);
                            return m01Var;
                        }
                    } else {
                        m01Var = (i01) ja4Var;
                    }
                    rr3Var4 = rr3Var3;
                } catch (Throwable th6) {
                    th = th6;
                    rr3Var4 = rr3Var3;
                    closeableA = closeable;
                    rr3Var = rr3Var4;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else {
                if (r3 == 3) {
                    i = pj0Var2.f;
                    str = (String) pj0Var2.d;
                    closeable3 = (Closeable) pj0Var2.c;
                    rr3 rr3Var6 = (rr3) pj0Var2.b;
                    ok0Var = (ok0) pj0Var2.a;
                    try {
                        n32.b(objB);
                        rr3Var3 = rr3Var6;
                        try {
                            if1Var = ok0Var.j;
                            if (i != 0 && (str3 = ok0Var.l) != null) {
                                str4 = str3;
                            }
                            pj0Var2.a = rr3Var3;
                            pj0Var2.b = closeable3;
                            pj0Var2.c = str;
                            pj0Var2.d = null;
                            pj0Var2.i = 4;
                            if1Var.getClass();
                            if (if1.a(if1Var, str4, (r10) pj0Var2) != objF) {
                                str2 = str;
                                closeable2 = closeable3;
                                q01 q01Var = new q01(str2);
                                fu.a(closeable2, (Throwable) null);
                                return q01Var;
                            }
                            return objF;
                        } catch (Throwable th7) {
                            th = th7;
                            closeable2 = closeable3;
                            rr3Var5 = rr3Var3;
                            m01Var = new j01(th, null, null, 6);
                            rr3Var4 = rr3Var5;
                            closeable = closeable2;
                            xs3.a(m01Var, false);
                            fu.a(closeable, (Throwable) null);
                            return m01Var;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        closeable2 = closeable3;
                        rr3Var5 = rr3Var6;
                    }
                } else {
                    if (r3 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str2 = (String) pj0Var2.c;
                    closeable2 = pj0Var2.b;
                    rr3Var5 = (rr3) pj0Var2.a;
                    try {
                        n32.b(objB);
                        q01 q01Var2 = new q01(str2);
                        fu.a(closeable2, (Throwable) null);
                        return q01Var2;
                    } catch (Throwable th9) {
                        th = th9;
                    }
                }
                m01Var = new j01(th, null, null, 6);
                rr3Var4 = rr3Var5;
                closeable = closeable2;
            }
            xs3.a(m01Var, false);
            fu.a(closeable, (Throwable) null);
            return m01Var;
        } catch (Throwable th10) {
            th = th10;
            closeableA = objF;
            rr3Var = r3;
        }
    }

    public final String a(String str, boolean z) {
        if (str.length() == 0) {
            return "No debug information";
        }
        Uri uriBuild = new Uri.Builder().encodedQuery(new i12("\\+").g(str, "%20")).build();
        o21 o21Var = this.g;
        uriBuild.getClass();
        String string = es2.a1(bw.c0(o21Var.d(uriBuild).entrySet(), "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new qj0(this, z), 30, (Object) null)).toString();
        return es2.f0(string) ? "No debug information" : string;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Activity activity, String str, nk0 nk0Var) {
        ok0 ok0Var;
        Activity activity2;
        nk0 nk0Var2;
        Object objA;
        switch (str.hashCode()) {
            case 48:
                ok0Var = this;
                activity2 = activity;
                nk0Var2 = nk0Var;
                if (str.equals("0")) {
                    Object objA2 = a(ok0Var, false, "The device is successfully linked for creative preview.", activity2, false, (r10) nk0Var2, 1);
                    if (objA2 != xz0.f()) {
                        objA2 = j03.a;
                    }
                    return objA2 == xz0.f() ? objA2 : j03.a;
                }
                xs3.a("Invalid creative preview status: ".concat(str.substring(0, Math.min(50, str.length()))), null, 6);
                objA = a(ok0Var, true, (String) null, activity2, false, (r10) nk0Var2, 10);
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
                return objA == xz0.f() ? objA : j03.a;
            case 49:
                ok0Var = this;
                activity2 = activity;
                nk0Var2 = nk0Var;
                if (str.equals("1")) {
                    Object objC = ok0Var.c(nk0Var2);
                    return objC == xz0.f() ? objC : j03.a;
                }
                xs3.a("Invalid creative preview status: ".concat(str.substring(0, Math.min(50, str.length()))), null, 6);
                objA = a(ok0Var, true, (String) null, activity2, false, (r10) nk0Var2, 10);
                if (objA != xz0.f()) {
                }
                if (objA == xz0.f()) {
                }
                break;
            case 50:
                if (str.equals("2")) {
                    Object objA3 = a(this, false, "There was no creative pushed from DFP to the device.", activity, true, (r10) nk0Var, 1);
                    if (objA3 != xz0.f()) {
                        objA3 = j03.a;
                    }
                    return objA3 == xz0.f() ? objA3 : j03.a;
                }
            default:
                ok0Var = this;
                activity2 = activity;
                nk0Var2 = nk0Var;
                xs3.a("Invalid creative preview status: ".concat(str.substring(0, Math.min(50, str.length()))), null, 6);
                objA = a(ok0Var, true, (String) null, activity2, false, (r10) nk0Var2, 10);
                if (objA != xz0.f()) {
                }
                if (objA == xz0.f()) {
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a8 A[Catch: all -> 0x01b4, TryCatch #8 {all -> 0x01b4, blocks: (B:109:0x01a1, B:111:0x01a8, B:113:0x01ac, B:115:0x01b0, B:118:0x01b7, B:120:0x01bb, B:122:0x01bf, B:124:0x01c3, B:125:0x01c4, B:126:0x01c9, B:127:0x01ca, B:128:0x01d1, B:129:0x01d2, B:130:0x01d9, B:131:0x01da), top: B:149:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01da A[Catch: all -> 0x01b4, TRY_LEAVE, TryCatch #8 {all -> 0x01b4, blocks: (B:109:0x01a1, B:111:0x01a8, B:113:0x01ac, B:115:0x01b0, B:118:0x01b7, B:120:0x01bb, B:122:0x01bf, B:124:0x01c3, B:125:0x01c4, B:126:0x01c9, B:127:0x01ca, B:128:0x01d1, B:129:0x01d2, B:130:0x01d9, B:131:0x01da), top: B:149:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa A[Catch: all -> 0x0106, TryCatch #1 {all -> 0x0106, blocks: (B:55:0x00f3, B:57:0x00fa, B:59:0x00fe, B:61:0x0102, B:64:0x0109, B:66:0x010d, B:68:0x0111, B:70:0x0115, B:71:0x0116, B:72:0x011b, B:73:0x011c, B:74:0x0123, B:75:0x0124, B:76:0x012b, B:77:0x012c), top: B:137:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012c A[Catch: all -> 0x0106, TRY_LEAVE, TryCatch #1 {all -> 0x0106, blocks: (B:55:0x00f3, B:57:0x00fa, B:59:0x00fe, B:61:0x0102, B:64:0x0109, B:66:0x010d, B:68:0x0111, B:70:0x0115, B:71:0x0116, B:72:0x011b, B:73:0x011c, B:74:0x0123, B:75:0x0124, B:76:0x012b, B:77:0x012c), top: B:137:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v19, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r4v9, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(ok0 ok0Var, String str, String str2, JsonObject jsonObject, ks3 ks3Var, r10 r10Var) {
        sj0 sj0Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        tu2 tu2VarA;
        tu2 tu2Var;
        tu2 tu2Var2;
        tu2 tu2Var3;
        ok0 ok0Var2 = ok0Var;
        if (r10Var instanceof sj0) {
            sj0Var = (sj0) r10Var;
            int i = sj0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                sj0Var.f = i - Integer.MIN_VALUE;
            } else {
                sj0Var = new sj0(ok0Var2, r10Var);
            }
        }
        Object obj = sj0Var.d;
        Object objF = xz0.f();
        int i2 = sj0Var.f;
        if (i2 == 0) {
            n32.b(obj);
            if (ok0Var2.k.getAndSet(true)) {
                return j03.a;
            }
            ok0Var2.l = str;
            ok0Var2.m = str2;
            ok0Var2.n = jsonObject;
            ok0Var2.o = ks3Var;
            g83 g83Var = ok0Var2.c;
            s11 s11Var = s11.CUI_NAME_DEBUG_MENU;
            List listL = tv.l();
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    Activity activityG = ok0Var2.e.g();
                    if (activityG == null) {
                        f01.c("Can not display debug menu without an Activity context.", null);
                        xs3.a("No Activity context available for displaying the debug menu.", null, 6);
                        ok0Var2.k.set(false);
                        j03 j03Var = j03.a;
                        fu.a(tu2VarA, (Throwable) null);
                        return j03Var;
                    }
                    String packageName = activityG.getPackageName();
                    packageName.getClass();
                    packageName.getClass();
                    ok0Var2.p = packageName;
                    try {
                        sj0Var.a = ok0Var2;
                        sj0Var.b = tu2VarA;
                        sj0Var.c = tu2VarA;
                        sj0Var.f = 1;
                    } catch (Throwable th) {
                        th = th;
                        tu2Var2 = tu2VarA;
                        ok0Var2.k.set(false);
                        rr3 rr3VarA2 = hs3.a();
                        rr3VarA2.e().m = false;
                        rr3VarA2.a(th);
                        ((as3) ok0Var2.d).a("Failed to show debug menu dialog", th);
                        tu2Var = tu2VarA;
                        tu2Var3 = tu2Var2;
                        tu2VarA = tu2Var3;
                        j03 j03Var2 = j03.a;
                        fu.a(tu2Var, (Throwable) null);
                        return j03.a;
                    }
                    if (ok0Var2.a(activityG, (r10) sj0Var) != objF) {
                        tu2 tu2Var4 = tu2VarA;
                        tu2Var3 = tu2Var4;
                        tu2Var = tu2Var4;
                        tu2VarA = tu2Var3;
                        j03 j03Var22 = j03.a;
                        fu.a(tu2Var, (Throwable) null);
                        return j03.a;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    tu2Var = tu2VarA;
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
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
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    Activity activityG2 = ok0Var2.e.g();
                    if (activityG2 == null) {
                        f01.c("Can not display debug menu without an Activity context.", null);
                        xs3.a("No Activity context available for displaying the debug menu.", null, 6);
                        ok0Var2.k.set(false);
                        j03 j03Var3 = j03.a;
                        fu.a(rr3VarA, (Throwable) null);
                        return j03Var3;
                    }
                    String packageName2 = activityG2.getPackageName();
                    packageName2.getClass();
                    packageName2.getClass();
                    ok0Var2.p = packageName2;
                    try {
                        sj0Var.a = ok0Var2;
                        sj0Var.b = rr3VarA;
                        sj0Var.c = rr3VarA;
                        sj0Var.f = 2;
                    } catch (Throwable th3) {
                        th = th3;
                        rr3Var2 = rr3VarA;
                        ok0Var2.k.set(false);
                        rr3 rr3VarA3 = hs3.a();
                        rr3VarA3.e().m = false;
                        rr3VarA3.a(th);
                        ((as3) ok0Var2.d).a("Failed to show debug menu dialog", th);
                        rr3Var = rr3VarA;
                        rr3VarA = rr3Var2;
                        j03 j03Var4 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                        return j03.a;
                    }
                    if (ok0Var2.a(activityG2, (r10) sj0Var) != objF) {
                        rr3Var = rr3VarA;
                        rr3Var2 = rr3Var;
                        rr3VarA = rr3Var2;
                        j03 j03Var42 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                        return j03.a;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    rr3Var = rr3VarA;
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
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
            ?? r1 = sj0Var.c;
            ?? r4 = sj0Var.b;
            ok0 ok0Var3 = sj0Var.a;
            try {
                try {
                    n32.b(obj);
                    tu2Var = r1;
                    tu2Var3 = r4;
                } catch (Throwable th5) {
                    th = th5;
                    tu2VarA = r1;
                    ok0Var2 = ok0Var3;
                    tu2Var2 = r4;
                    try {
                        ok0Var2.k.set(false);
                        rr3 rr3VarA22 = hs3.a();
                        rr3VarA22.e().m = false;
                        rr3VarA22.a(th);
                        ((as3) ok0Var2.d).a("Failed to show debug menu dialog", th);
                        tu2Var = tu2VarA;
                        tu2Var3 = tu2Var2;
                        tu2VarA = tu2Var3;
                        j03 j03Var222 = j03.a;
                        fu.a(tu2Var, (Throwable) null);
                        return j03.a;
                    } catch (Throwable th6) {
                        th = th6;
                        tu2Var = tu2VarA;
                        tu2VarA = tu2Var2;
                        try {
                            tu2VarA.b(th);
                            if (!(th instanceof la4)) {
                            }
                        } finally {
                        }
                    }
                }
                j03 j03Var2222 = j03.a;
                fu.a(tu2Var, (Throwable) null);
                return j03.a;
            } catch (Throwable th7) {
                th = th7;
                tu2VarA.b(th);
                if (!(th instanceof la4)) {
                }
            }
            tu2VarA = tu2Var3;
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = sj0Var.c;
            rr3Var2 = sj0Var.b;
            ok0 ok0Var4 = sj0Var.a;
            try {
                try {
                    n32.b(obj);
                } catch (Throwable th8) {
                    th = th8;
                    rr3VarA = rr3Var;
                    ok0Var2 = ok0Var4;
                    try {
                        ok0Var2.k.set(false);
                        rr3 rr3VarA32 = hs3.a();
                        rr3VarA32.e().m = false;
                        rr3VarA32.a(th);
                        ((as3) ok0Var2.d).a("Failed to show debug menu dialog", th);
                        rr3Var = rr3VarA;
                        rr3VarA = rr3Var2;
                        j03 j03Var422 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                        return j03.a;
                    } catch (Throwable th9) {
                        th = th9;
                        rr3Var = rr3VarA;
                        rr3VarA = rr3Var2;
                        try {
                            rr3VarA.b(th);
                            if (!(th instanceof la4)) {
                            }
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                j03 j03Var4222 = j03.a;
                fu.a(rr3Var, (Throwable) null);
                return j03.a;
            } catch (Throwable th10) {
                th = th10;
                rr3VarA.b(th);
                if (!(th instanceof la4)) {
                }
            }
            rr3VarA = rr3Var2;
        }
    }

    public static final void a(ok0 ok0Var, AdInspectorError adInspectorError) {
        ok0Var.getClass();
        if (adInspectorError != null) {
            o20 o20Var = ok0Var.b;
            tj0 tj0Var = new tj0(ok0Var, adInspectorError, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(tj0Var, null), 2, (Object) null);
        }
    }

    public static final void a(ok0 ok0Var, DialogInterface dialogInterface) {
        ok0Var.getClass();
        ok0Var.k.set(false);
    }

    public static final void a(ok0 ok0Var, DialogInterface dialogInterface, int i) {
        ok0Var.getClass();
        ok0Var.k.set(false);
    }

    public static final void a(ok0 ok0Var, String str, DialogInterface dialogInterface, int i) {
        ok0Var.getClass();
        str.getClass();
        Activity activityG = ok0Var.e.g();
        if (activityG != null) {
            ClipboardManager clipboardManager = (ClipboardManager) activityG.getSystemService(ClipboardManager.class);
            if (clipboardManager == null) {
                Toast.makeText(activityG.getApplicationContext(), "Copy failed, unable to access clipboard", 0).show();
            } else {
                try {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("Ad Information", str));
                    Toast.makeText(activityG.getApplicationContext(), "Copied to clipboard", 0).show();
                } catch (Throwable unused) {
                    Toast.makeText(activityG.getApplicationContext(), "Copy failed, possibly due to size", 1).show();
                }
            }
        }
        o20 o20Var = ok0Var.b;
        wj0 wj0Var = new wj0(ok0Var, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(wj0Var, null), 2, (Object) null);
    }

    public static final void a(AtomicInteger atomicInteger, DialogInterface dialogInterface, int i) {
        atomicInteger.getClass();
        atomicInteger.set(i);
    }

    public static final void a(ok0 ok0Var, AtomicInteger atomicInteger, int i, int i2, int i3, DialogInterface dialogInterface, int i4) {
        ok0Var.getClass();
        atomicInteger.getClass();
        o20 o20Var = ok0Var.b;
        ck0 ck0Var = new ck0(atomicInteger, i, i2, ok0Var, i3, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(ck0Var, null), 2, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0162, code lost:
    
        if (zn.g(r1, r4, r2) == r3) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Activity activity, r10 r10Var) {
        dk0 dk0Var;
        ArrayList arrayList;
        int size;
        String str;
        int size2;
        String str2;
        c12 c12Var;
        Activity activity2;
        final int i;
        c12 c12Var2;
        final ok0 ok0Var;
        if (r10Var instanceof dk0) {
            dk0Var = (dk0) r10Var;
            int i2 = dk0Var.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dk0Var.k = i2 - Integer.MIN_VALUE;
            } else {
                dk0Var = new dk0(this, r10Var);
            }
        }
        Object obj = dk0Var.i;
        Object objF = xz0.f();
        int i3 = dk0Var.k;
        if (i3 == 0) {
            n32.b(obj);
            Activity activityG = activity == null ? this.e.g() : activity;
            if (activityG == null) {
                xs3.a("No Activity context available for displaying the debug menu.", null, 6);
                this.k.set(false);
                return j03.a;
            }
            arrayList = new ArrayList();
            arrayList.add("Ad information");
            size = arrayList.size() - 1;
            Object obj2 = this.h.g.get();
            obj2.getClass();
            if (es2.f0((CharSequence) obj2)) {
                str = "Creative preview";
            } else {
                str = "Creative preview (enabled)";
            }
            arrayList.add(str);
            size2 = arrayList.size() - 1;
            if (this.h.h.get()) {
                str2 = "Troubleshooting (enabled)";
            } else {
                str2 = "Troubleshooting";
            }
            arrayList.add(str2);
            int size3 = arrayList.size() - 1;
            c12Var = new c12();
            c12Var.a = -1;
            c12 c12Var3 = new c12();
            c12Var3.a = -1;
            if1 if1Var = this.j;
            dk0Var.a = this;
            dk0Var.b = activityG;
            dk0Var.c = arrayList;
            dk0Var.d = c12Var;
            dk0Var.e = c12Var3;
            dk0Var.f = size;
            dk0Var.g = size2;
            dk0Var.h = size3;
            dk0Var.k = 1;
            if1Var.getClass();
            Object objC = if1.c(if1Var, dk0Var);
            if (objC != objF) {
                activity2 = activityG;
                obj = objC;
                i = size3;
                c12Var2 = c12Var3;
                ok0Var = this;
            }
            return objF;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i4 = dk0Var.h;
        size2 = dk0Var.g;
        size = dk0Var.f;
        c12Var2 = dk0Var.e;
        c12Var = dk0Var.d;
        arrayList = dk0Var.c;
        activity2 = dk0Var.b;
        ok0Var = dk0Var.a;
        n32.b(obj);
        i = i4;
        final int i5 = size2;
        final int i6 = size;
        if (!((Boolean) obj).booleanValue()) {
            arrayList.add("Open ad inspector");
            c12Var.a = arrayList.size() - 1;
            arrayList.add("Ad inspector settings");
            c12Var2.a = arrayList.size() - 1;
        }
        final c12 c12Var4 = c12Var2;
        final c12 c12Var5 = c12Var;
        final ok0 ok0Var2 = ok0Var;
        AlertDialog.Builder items = new AlertDialog.Builder(activity2, R.style.Theme.Material.Dialog.Alert).setTitle("Select a debug mode").setNegativeButton("Close", new DialogInterface.OnClickListener() { // from class: a24
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i7) {
                ok0.c(this.a, dialogInterface, i7);
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: f24
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ok0.c(this.a, dialogInterface);
            }
        }).setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: g24
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i7) {
                ok0.a(i6, ok0Var2, c12Var4, c12Var5, i5, i, dialogInterface, i7);
            }
        });
        a20 a20Var = ok0Var.a;
        ek0 ek0Var = new ek0(items, null);
        dk0Var.a = null;
        dk0Var.b = null;
        dk0Var.c = null;
        dk0Var.d = null;
        dk0Var.e = null;
        dk0Var.k = 2;
    }

    public static final void a(int i, ok0 ok0Var, c12 c12Var, c12 c12Var2, int i2, int i3, DialogInterface dialogInterface, int i4) {
        ok0Var.getClass();
        c12Var.getClass();
        c12Var2.getClass();
        if (i4 == i) {
            xs3.a(ok0Var.b, new fk0(ok0Var, null));
            return;
        }
        if (i4 == c12Var.a) {
            xs3.a(ok0Var.b, new gk0(ok0Var, null));
            return;
        }
        if (i4 == c12Var2.a) {
            xs3.a(ok0Var.b, new hk0(ok0Var, null));
            return;
        }
        if (i4 == i2) {
            xs3.a(ok0Var.b, new ik0(ok0Var, null));
            return;
        }
        if (i4 == i3) {
            xs3.a(ok0Var.b, new jk0(ok0Var, null));
            return;
        }
        Splitter splitter = f01.a;
        f01.c("Unsupported debug menu option: " + i4, null);
        ok0Var.k.set(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, String str, Activity activity, boolean z2, r10 r10Var) {
        kk0 kk0Var;
        String str2;
        if (r10Var instanceof kk0) {
            kk0Var = (kk0) r10Var;
            int i = kk0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                kk0Var.d = i - Integer.MIN_VALUE;
            } else {
                kk0Var = new kk0(this, r10Var);
            }
        }
        Object obj = kk0Var.b;
        Object objF = xz0.f();
        int i2 = kk0Var.d;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (activity == null) {
                    activity = this.e.g();
                }
                if (activity == null) {
                    xs3.a("No Activity context available for showing status dialog.", null, 6);
                    this.k.set(false);
                    return j03.a;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.Theme.Material.Dialog.Alert);
                if (z) {
                    str2 = "Error";
                } else {
                    str2 = "Info";
                }
                builder.setTitle(str2);
                builder.setMessage(str);
                builder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: d24
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        ok0.d(this.a, dialogInterface);
                    }
                });
                if (z2) {
                    builder.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
                    builder.setPositiveButton("Learn More", new DialogInterface.OnClickListener() { // from class: e24
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ok0.d(this.a, dialogInterface, i3);
                        }
                    });
                } else {
                    builder.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
                }
                a20 a20Var = this.a;
                lk0 lk0Var = new lk0(builder, null);
                kk0Var.a = this;
                kk0Var.d = 1;
                if (zn.g(a20Var, lk0Var, kk0Var) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ok0 ok0Var = kk0Var.a;
                n32.b(obj);
            }
        } catch (Throwable th) {
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(th);
            this.k.set(false);
            ((as3) this.d).a("Failed to show status dialog", th);
        }
        return j03.a;
    }

    public static /* synthetic */ Object a(ok0 ok0Var, boolean z, String str, Activity activity, boolean z2, r10 r10Var, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            str = "In-app preview failed to load because of a system error. Please try again later.";
        }
        if ((i & 4) != 0) {
            activity = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return ok0Var.a(z, str, activity, z2, r10Var);
    }
}
