package ads_mobile_sdk;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Splitter;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.c40;
import defpackage.cn1;
import defpackage.d40;
import defpackage.la4;
import defpackage.me3;
import defpackage.o54;
import defpackage.z94;
import java.io.Closeable;
import java.net.URISyntaxException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ah2 implements o54 {
    public final Context a;
    public final ex0 b;
    public final o21 c;
    public final rb d;
    public final v3 e;
    public final f0 f;
    public final defpackage.kj3 g;
    public final defpackage.kj3 h;
    public final bz1 i;
    public final j53 j;
    public final zc0 k;
    public final qs0 l;
    public final i2 m;
    public final s93 n;
    public final gc2 o;
    public final ap2 p;
    public final p61 q;
    public final z94 r;
    public final zy s;
    public final o20 t;

    public ah2(Context context, ex0 ex0Var, o21 o21Var, rb rbVar, v3 v3Var, f0 f0Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, bz1 bz1Var, j53 j53Var, zc0 zc0Var, qs0 qs0Var, i2 i2Var, s93 s93Var, gc2 gc2Var, ap2 ap2Var, p61 p61Var, z94 z94Var, zy zyVar, o20 o20Var) {
        context.getClass();
        ex0Var.getClass();
        o21Var.getClass();
        rbVar.getClass();
        v3Var.getClass();
        f0Var.getClass();
        vl3Var.getClass();
        vl3Var2.getClass();
        bz1Var.getClass();
        j53Var.getClass();
        zc0Var.getClass();
        qs0Var.getClass();
        i2Var.getClass();
        s93Var.getClass();
        gc2Var.getClass();
        ap2Var.getClass();
        p61Var.getClass();
        z94Var.getClass();
        zyVar.getClass();
        o20Var.getClass();
        this.a = context;
        this.b = ex0Var;
        this.c = o21Var;
        this.d = rbVar;
        this.e = v3Var;
        this.f = f0Var;
        this.g = vl3Var;
        this.h = vl3Var2;
        this.i = bz1Var;
        this.j = j53Var;
        this.k = zc0Var;
        this.l = qs0Var;
        this.m = i2Var;
        this.n = s93Var;
        this.o = gc2Var;
        this.p = ap2Var;
        this.q = p61Var;
        this.r = z94Var;
        this.s = zyVar;
        this.t = o20Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0368, code lost:
    
        if (r0.a(r1, r9, r7, r3, r19, r5) == r12) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x043d, code lost:
    
        if (r11.a(r9, r10) != r12) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x04f7, code lost:
    
        if (r0 == r12) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0266, code lost:
    
        if (r0 == r12) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0284, code lost:
    
        if (r0.b(r1, r7, r3, r19, r5) == r12) goto L210;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [boolean, int] */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) throws URISyntaxException {
        xg2 xg2Var;
        boolean z;
        ah2 ah2Var;
        ?? r0;
        Map map2;
        xg2 xg2Var2;
        r31 r31Var2;
        boolean z2;
        Intent intentA;
        String str;
        int i;
        Map map3;
        boolean z3;
        int i2;
        Throwable th;
        Object objG;
        j53 j53Var;
        String str2;
        int i3;
        Intent intent;
        int i4;
        ah2 ah2Var2;
        boolean z4;
        boolean z5;
        Uri data;
        int i5;
        int i6;
        int i7;
        Uri data2;
        Object objA;
        r31 r31Var3;
        Map map4;
        boolean z6;
        Intent intent2;
        int i8;
        xg2 xg2Var3;
        Object objA2;
        r31 r31Var4;
        ah2 ah2Var3;
        Intent intent3;
        boolean z7;
        int i9;
        ah2 ah2Var4 = this;
        Map map5 = map;
        if (r10Var instanceof xg2) {
            xg2Var = (xg2) r10Var;
            int i10 = xg2Var.k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xg2Var.k = i10 - Integer.MIN_VALUE;
            } else {
                xg2Var = new xg2(ah2Var4, r10Var);
            }
        }
        xg2 xg2Var4 = xg2Var;
        Object obj = xg2Var4.i;
        Object objF = xz0.f();
        switch (xg2Var4.k) {
            case 0:
                n32.b(obj);
                String str3 = (String) map5.get("a");
                if (str3 == null || es2.f0(str3)) {
                    xs3.a("Action is missing from an open GMSG: " + map5, null, 6);
                    return j03.a;
                }
                Splitter splitter = f01.a;
                f01.b("Handling \"" + str3 + "\" open GMSG", null);
                if (ah2Var4.n.f()) {
                    z = ah2Var4.s.u;
                    boolean z8 = (as2.A((String) map5.get("sc"), "0", false, 2, (Object) null) || as2.A((String) map5.get("ig_cl"), "true", false, 2, (Object) null) || (j53Var = ah2Var4.j) == j53.i || j53Var == j53.g) ? 0 : 1;
                    if (as2.z("expand", str3, true)) {
                        ah2Var4.i.a(false);
                        xg2Var4.k = 2;
                        pg2 pg2Var = (pg2) ah2Var4.g.get();
                        boolean zA = vz0.a(map5.get("custom_close"), "1");
                        int iB = b(map5);
                        h41 h41Var = (h41) cn1.b(pg2Var.T);
                        if (h41Var != null) {
                            pg2Var.r = h41Var;
                            h41 h41Var2 = (h41) cn1.b(pg2Var.T);
                            if (h41Var2 == null) {
                                objG = j03.a;
                            } else {
                                pg2Var.I = h41Var2;
                                if (((r31) pg2Var.J.getValue()).o.get() || ((r31) pg2Var.J.getValue()).e().a == u14.d) {
                                    xs3.a("Tried to one-piece expand an expanded webview", null, 6);
                                    objG = j03.a;
                                } else {
                                    pg2Var.u = zA;
                                    pg2Var.L = iB;
                                    pg2Var.v = false;
                                    pg2Var.R = z8;
                                    ((r31) pg2Var.J.getValue()).o.set(true);
                                    ViewParent parent = pg2Var.g().getParent();
                                    if (parent == null || !(parent instanceof ViewGroup)) {
                                        xs3.a("Could not get parent of webview for one-piece expandable", null, 6);
                                        objG = j03.a;
                                    } else {
                                        ViewGroup.LayoutParams layoutParams = pg2Var.g().getLayoutParams();
                                        layoutParams.getClass();
                                        ViewGroup viewGroup = (ViewGroup) parent;
                                        int iIndexOfChild = viewGroup.indexOfChild(pg2Var.g());
                                        Context context = ((r31) pg2Var.J.getValue()).getContext();
                                        context.getClass();
                                        pg2Var.U = new i04(layoutParams, iIndexOfChild, viewGroup, context);
                                        objG = zn.g(pg2Var.c, new og2(parent, pg2Var, null), xg2Var4);
                                        if (objG != xz0.f()) {
                                            objG = j03.a;
                                        }
                                    }
                                }
                            }
                        } else {
                            objG = j03.a;
                        }
                        if (objG != xz0.f()) {
                            objG = j03.a;
                            break;
                        }
                    } else {
                        boolean z9 = as2.z("webapp", str3, true);
                        bz1 bz1Var = ah2Var4.i;
                        if (z9) {
                            bz1Var.a(false);
                            xg2Var4.k = 3;
                            break;
                        } else {
                            bz1Var.a(true);
                            boolean z10 = as2.z("intent_async", str3, true) && map5.containsKey("event_id");
                            if (as2.z("chrome_custom_tab", str3, true)) {
                                boolean zI = ah2Var4.b.I();
                                Context context2 = ah2Var4.a;
                                if (zI) {
                                    String strC = c40.c(context2, null);
                                    if (strC != null && !vz0.a(ah2Var4.a.getPackageName(), strC)) {
                                        th = null;
                                        if (ah2Var4.f.g() != null) {
                                            xs3.a("Chrome Custom Tabs can only be launched from an Activity context.", th, 6);
                                        } else if (ah2Var4.b.J() || ah2Var4.b.I()) {
                                            xg2Var4.k = 4;
                                            break;
                                        } else {
                                            xs3.a("None of the CCT Connection and optimization experiments are enabled.", th, 6);
                                        }
                                        Map map6 = map5;
                                        ah2Var = ah2Var4;
                                        r0 = z10;
                                        map2 = map6;
                                        xg2Var2 = xg2Var4;
                                        z2 = true;
                                        r31Var2 = r31Var;
                                    }
                                    Map map7 = map5;
                                    ah2Var = ah2Var4;
                                    r0 = z10;
                                    map2 = map7;
                                    xg2Var2 = xg2Var4;
                                    r31Var2 = r31Var;
                                    xs3.a("Chrome Custom Tabs is not supported.", null, 6);
                                    z2 = true;
                                } else {
                                    PackageManager packageManager = context2.getPackageManager();
                                    Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
                                    ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent4, 0);
                                    if (resolveInfoResolveActivity != null) {
                                        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent4, 65536);
                                        listQueryIntentActivities.getClass();
                                        if (!(listQueryIntentActivities instanceof Collection) || !listQueryIntentActivities.isEmpty()) {
                                            Iterator it = listQueryIntentActivities.iterator();
                                            while (it.hasNext()) {
                                                if (vz0.a(resolveInfoResolveActivity.activityInfo.name, ((ResolveInfo) it.next()).activityInfo.name)) {
                                                    th = null;
                                                    if (vz0.a(resolveInfoResolveActivity.activityInfo.packageName, c40.c(ah2Var4.a, null))) {
                                                        if (ah2Var4.f.g() != null) {
                                                        }
                                                        Map map62 = map5;
                                                        ah2Var = ah2Var4;
                                                        r0 = z10;
                                                        map2 = map62;
                                                        xg2Var2 = xg2Var4;
                                                        z2 = true;
                                                        r31Var2 = r31Var;
                                                    }
                                                }
                                                z10 = z10;
                                                ah2Var4 = ah2Var4;
                                                map5 = map5;
                                                xg2Var4 = xg2Var4;
                                            }
                                        }
                                    }
                                    Map map72 = map5;
                                    ah2Var = ah2Var4;
                                    r0 = z10;
                                    map2 = map72;
                                    xg2Var2 = xg2Var4;
                                    r31Var2 = r31Var;
                                    xs3.a("Chrome Custom Tabs is not supported.", null, 6);
                                    z2 = true;
                                }
                            } else {
                                ah2Var = ah2Var4;
                                r0 = z10;
                                map2 = map5;
                                xg2Var2 = xg2Var4;
                                r31Var2 = r31Var;
                                z2 = true;
                            }
                            if (as2.z("open_app", str3, z2)) {
                                intentA = ah2Var.a(map2);
                            } else {
                                if (as2.z("app", str3, z2)) {
                                    if (as2.z("true", (String) map2.get("system_browser"), z2)) {
                                        xg2Var2.a = ah2Var;
                                        xg2Var2.b = r31Var2;
                                        xg2Var2.c = map2;
                                        xg2Var2.d = str3;
                                        xg2Var2.f = z8;
                                        xg2Var2.h = z;
                                        xg2Var2.g = r0;
                                        xg2Var2.k = 5;
                                        Object objB = ah2Var.b(r31Var2, map2, xg2Var2);
                                        if (objB != objF) {
                                            str = str3;
                                            obj = objB;
                                            i = z8;
                                            map3 = map2;
                                            i3 = r0;
                                            intent = (Intent) obj;
                                            i5 = i3;
                                            int i11 = i;
                                            intentA = intent;
                                            z3 = z;
                                            i2 = i11;
                                            i4 = i5;
                                            if (intentA != null && (data = intentA.getData()) != null) {
                                                s93 s93Var = ah2Var.n;
                                                String string = data.toString();
                                                string.getClass();
                                                xg2Var2.a = ah2Var;
                                                xg2Var2.b = r31Var2;
                                                xg2Var2.c = map3;
                                                xg2Var2.d = str;
                                                xg2Var2.e = intentA;
                                                xg2Var2.f = i2;
                                                xg2Var2.h = z3;
                                                xg2Var2.g = i4;
                                                xg2Var2.k = 7;
                                                break;
                                            }
                                            ah2Var2 = ah2Var;
                                            z4 = z3;
                                            z5 = true;
                                            i7 = i4;
                                            String string2 = !as2.z("open_app", str, z5) ? (String) map3.get("p") : (intentA == null || (data2 = intentA.getData()) == null) ? null : data2.toString();
                                            xg2Var2.a = ah2Var2;
                                            xg2Var2.b = r31Var2;
                                            xg2Var2.c = map3;
                                            xg2Var2.d = intentA;
                                            xg2Var2.e = null;
                                            xg2Var2.f = i2;
                                            xg2Var2.h = z4;
                                            xg2Var2.g = i7;
                                            xg2Var2.k = 8;
                                            objA = ah2Var2.a(r31Var2, string2, (r10) xg2Var2);
                                            if (objA != objF) {
                                                r31Var3 = r31Var2;
                                                map4 = map3;
                                                z6 = z4;
                                                intent2 = intentA;
                                                i8 = i7;
                                                if (!((Boolean) objA).booleanValue()) {
                                                    return j03.a;
                                                }
                                                if (ah2Var2.b.M()) {
                                                    ah2Var2.p.g();
                                                }
                                                boolean z11 = i2 != 0 ? z5 : false;
                                                xg2Var2.a = ah2Var2;
                                                xg2Var2.b = r31Var3;
                                                xg2Var2.c = map4;
                                                xg2Var2.d = intent2;
                                                xg2Var2.f = i2;
                                                xg2Var2.h = z6;
                                                xg2Var2.g = i8;
                                                xg2Var2.k = 9;
                                                xg2Var3 = xg2Var2;
                                                ah2 ah2Var5 = ah2Var2;
                                                objA2 = ah2Var5.a(map4, z11, z6, r31Var3, (r10) xg2Var3);
                                                if (objA2 != objF) {
                                                    r31Var4 = r31Var3;
                                                    ah2Var3 = ah2Var5;
                                                    intent3 = intent2;
                                                    z7 = z6;
                                                    i9 = i8;
                                                    if (!((Boolean) objA2).booleanValue()) {
                                                        return j03.a;
                                                    }
                                                    boolean z12 = i9 != 0 ? z5 : false;
                                                    if (i2 == 0) {
                                                        z5 = false;
                                                    }
                                                    xg2Var3.a = null;
                                                    xg2Var3.b = null;
                                                    xg2Var3.c = null;
                                                    xg2Var3.d = null;
                                                    xg2Var3.k = 10;
                                                    Object objA3 = ah2Var3.a(map4, ah2Var3.c.a(intent3), z12, z5, z7, r31Var4, xg2Var3);
                                                    if (objA3 != xz0.f()) {
                                                        objA3 = j03.a;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        z2 = true;
                                    }
                                }
                                if (as2.z("chrome_custom_tab", str3, z2)) {
                                    Map mapX = dc1.x(map2);
                                    mapX.put("use_first_package", "true");
                                    mapX.put("use_running_process", "true");
                                    xg2Var2.a = ah2Var;
                                    xg2Var2.b = r31Var2;
                                    xg2Var2.c = map2;
                                    xg2Var2.d = str3;
                                    xg2Var2.f = z8;
                                    xg2Var2.h = z;
                                    xg2Var2.g = r0;
                                    xg2Var2.k = 6;
                                    Object objB2 = ah2Var.b(r31Var2, mapX, xg2Var2);
                                    if (objB2 != objF) {
                                        str = str3;
                                        obj = objB2;
                                        i = z8;
                                        map3 = map2;
                                        i6 = r0;
                                        intent = (Intent) obj;
                                        i5 = i6;
                                        int i112 = i;
                                        intentA = intent;
                                        z3 = z;
                                        i2 = i112;
                                        i4 = i5;
                                        if (intentA != null) {
                                            s93 s93Var2 = ah2Var.n;
                                            String string3 = data.toString();
                                            string3.getClass();
                                            xg2Var2.a = ah2Var;
                                            xg2Var2.b = r31Var2;
                                            xg2Var2.c = map3;
                                            xg2Var2.d = str;
                                            xg2Var2.e = intentA;
                                            xg2Var2.f = i2;
                                            xg2Var2.h = z3;
                                            xg2Var2.g = i4;
                                            xg2Var2.k = 7;
                                        }
                                        ah2Var2 = ah2Var;
                                        z4 = z3;
                                        z5 = true;
                                        i7 = i4;
                                        if (!as2.z("open_app", str, z5)) {
                                        }
                                        xg2Var2.a = ah2Var2;
                                        xg2Var2.b = r31Var2;
                                        xg2Var2.c = map3;
                                        xg2Var2.d = intentA;
                                        xg2Var2.e = null;
                                        xg2Var2.f = i2;
                                        xg2Var2.h = z4;
                                        xg2Var2.g = i7;
                                        xg2Var2.k = 8;
                                        objA = ah2Var2.a(r31Var2, string2, (r10) xg2Var2);
                                        if (objA != objF) {
                                        }
                                    }
                                } else {
                                    intentA = ah2Var.a(map2, r31Var2);
                                }
                            }
                            str = str3;
                            z3 = z;
                            i2 = z8;
                            map3 = map2;
                            i4 = r0;
                            if (intentA != null) {
                            }
                            ah2Var2 = ah2Var;
                            z4 = z3;
                            z5 = true;
                            i7 = i4;
                            if (!as2.z("open_app", str, z5)) {
                            }
                            xg2Var2.a = ah2Var2;
                            xg2Var2.b = r31Var2;
                            xg2Var2.c = map3;
                            xg2Var2.d = intentA;
                            xg2Var2.e = null;
                            xg2Var2.f = i2;
                            xg2Var2.h = z4;
                            xg2Var2.g = i7;
                            xg2Var2.k = 8;
                            objA = ah2Var2.a(r31Var2, string2, (r10) xg2Var2);
                            if (objA != objF) {
                            }
                        }
                    }
                } else {
                    String str4 = (String) map5.get("u");
                    if (str4 == null) {
                        str4 = "NO_URL";
                    }
                    s93 s93Var3 = ah2Var4.n;
                    xg2Var4.a = str4;
                    xg2Var4.k = 1;
                    if (s93Var3.b(str4, xg2Var4) != objF) {
                        str2 = str4;
                        xs3.a("Safe browsing blocked auto click: " + str2, null, 6);
                        return j03.a;
                    }
                }
                return objF;
            case 1:
                str2 = (String) xg2Var4.a;
                n32.b(obj);
                xs3.a("Safe browsing blocked auto click: " + str2, null, 6);
                return j03.a;
            case 2:
                n32.b(obj);
                return j03.a;
            case 3:
                n32.b(obj);
                return j03.a;
            case 4:
                n32.b(obj);
                return j03.a;
            case 5:
                int i12 = xg2Var4.g;
                boolean z13 = xg2Var4.h;
                int i13 = xg2Var4.f;
                String str5 = (String) xg2Var4.d;
                map3 = xg2Var4.c;
                r31 r31Var5 = xg2Var4.b;
                ah2 ah2Var6 = (ah2) xg2Var4.a;
                n32.b(obj);
                xg2Var2 = xg2Var4;
                r31Var2 = r31Var5;
                str = str5;
                i = i13;
                z = z13;
                ah2Var = ah2Var6;
                i3 = i12;
                intent = (Intent) obj;
                i5 = i3;
                int i1122 = i;
                intentA = intent;
                z3 = z;
                i2 = i1122;
                i4 = i5;
                if (intentA != null) {
                }
                ah2Var2 = ah2Var;
                z4 = z3;
                z5 = true;
                i7 = i4;
                if (!as2.z("open_app", str, z5)) {
                }
                xg2Var2.a = ah2Var2;
                xg2Var2.b = r31Var2;
                xg2Var2.c = map3;
                xg2Var2.d = intentA;
                xg2Var2.e = null;
                xg2Var2.f = i2;
                xg2Var2.h = z4;
                xg2Var2.g = i7;
                xg2Var2.k = 8;
                objA = ah2Var2.a(r31Var2, string2, (r10) xg2Var2);
                if (objA != objF) {
                }
                return objF;
            case 6:
                int i14 = xg2Var4.g;
                boolean z14 = xg2Var4.h;
                int i15 = xg2Var4.f;
                String str6 = (String) xg2Var4.d;
                map3 = xg2Var4.c;
                r31 r31Var6 = xg2Var4.b;
                ah2 ah2Var7 = (ah2) xg2Var4.a;
                n32.b(obj);
                xg2Var2 = xg2Var4;
                r31Var2 = r31Var6;
                str = str6;
                i = i15;
                z = z14;
                ah2Var = ah2Var7;
                i6 = i14;
                intent = (Intent) obj;
                i5 = i6;
                int i11222 = i;
                intentA = intent;
                z3 = z;
                i2 = i11222;
                i4 = i5;
                if (intentA != null) {
                }
                ah2Var2 = ah2Var;
                z4 = z3;
                z5 = true;
                i7 = i4;
                if (!as2.z("open_app", str, z5)) {
                }
                xg2Var2.a = ah2Var2;
                xg2Var2.b = r31Var2;
                xg2Var2.c = map3;
                xg2Var2.d = intentA;
                xg2Var2.e = null;
                xg2Var2.f = i2;
                xg2Var2.h = z4;
                xg2Var2.g = i7;
                xg2Var2.k = 8;
                objA = ah2Var2.a(r31Var2, string2, (r10) xg2Var2);
                if (objA != objF) {
                }
                return objF;
            case 7:
                int i16 = xg2Var4.g;
                z4 = xg2Var4.h;
                i2 = xg2Var4.f;
                intentA = xg2Var4.e;
                String str7 = (String) xg2Var4.d;
                Map map8 = xg2Var4.c;
                r31 r31Var7 = xg2Var4.b;
                ah2Var2 = (ah2) xg2Var4.a;
                n32.b(obj);
                str = str7;
                map3 = map8;
                xg2Var2 = xg2Var4;
                r31Var2 = r31Var7;
                z5 = true;
                i7 = i16;
                if (!as2.z("open_app", str, z5)) {
                }
                xg2Var2.a = ah2Var2;
                xg2Var2.b = r31Var2;
                xg2Var2.c = map3;
                xg2Var2.d = intentA;
                xg2Var2.e = null;
                xg2Var2.f = i2;
                xg2Var2.h = z4;
                xg2Var2.g = i7;
                xg2Var2.k = 8;
                objA = ah2Var2.a(r31Var2, string2, (r10) xg2Var2);
                if (objA != objF) {
                }
                return objF;
            case 8:
                int i17 = xg2Var4.g;
                boolean z15 = xg2Var4.h;
                i2 = xg2Var4.f;
                Intent intent5 = (Intent) xg2Var4.d;
                Map map9 = xg2Var4.c;
                r31 r31Var8 = xg2Var4.b;
                ah2 ah2Var8 = (ah2) xg2Var4.a;
                n32.b(obj);
                xg2Var2 = xg2Var4;
                map4 = map9;
                ah2Var2 = ah2Var8;
                r31Var3 = r31Var8;
                z6 = z15;
                intent2 = intent5;
                objA = obj;
                z5 = true;
                i8 = i17;
                if (!((Boolean) objA).booleanValue()) {
                }
                break;
            case 9:
                int i18 = xg2Var4.g;
                z7 = xg2Var4.h;
                i2 = xg2Var4.f;
                intent3 = (Intent) xg2Var4.d;
                Map map10 = xg2Var4.c;
                r31 r31Var9 = xg2Var4.b;
                ah2Var3 = (ah2) xg2Var4.a;
                n32.b(obj);
                xg2Var3 = xg2Var4;
                map4 = map10;
                r31Var4 = r31Var9;
                objA2 = obj;
                z5 = true;
                i9 = i18;
                if (!((Boolean) objA2).booleanValue()) {
                }
                break;
            case 10:
                n32.b(obj);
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
    public final Object b(r31 r31Var, Map map, r10 r10Var) {
        rg2 rg2Var;
        Uri uriBuild;
        if (r10Var instanceof rg2) {
            rg2Var = (rg2) r10Var;
            int i = rg2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                rg2Var.f = i - Integer.MIN_VALUE;
            } else {
                rg2Var = new rg2(this, r10Var);
            }
        }
        Object objA = rg2Var.d;
        Object objF = xz0.f();
        int i2 = rg2Var.f;
        Object obj = null;
        if (i2 == 0) {
            n32.b(objA);
            String str = (String) map.get("u");
            if (str == null || es2.f0(str)) {
                xs3.a("Blank URL for browser open GMSG.", null, 6);
                return null;
            }
            qs0 qs0Var = this.l;
            Uri uri = Uri.parse(str);
            is0 is0Var = is0.b;
            Bundle bundle = this.m.q;
            rg2Var.a = this;
            rg2Var.b = map;
            rg2Var.c = r31Var;
            rg2Var.f = 1;
            objA = qs0Var.a(uri, is0Var, bundle, rg2Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r31Var = rg2Var.c;
            map = rg2Var.b;
            this = rg2Var.a;
            n32.b(objA);
        }
        Uri uriA = this.d.a((Uri) objA, r31Var);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.setData(uriA);
        intent.setAction("android.intent.action.VIEW");
        List<ResolveInfo> listQueryIntentActivities = this.a.getPackageManager().queryIntentActivities(intent, 65536);
        listQueryIntentActivities.getClass();
        ResolveInfo resolveInfoA = this.a(intent, listQueryIntentActivities);
        if (resolveInfoA != null) {
            Intent intent2 = new Intent(intent);
            ActivityInfo activityInfo = resolveInfoA.activityInfo;
            intent2.setClassName(activityInfo.packageName, activityInfo.name);
            return intent2;
        }
        if (!as2.z("http", uriA.getScheme(), true)) {
            if (as2.z("https", uriA.getScheme(), true)) {
                uriBuild = uriA.buildUpon().scheme("http").build();
            }
            return intent;
        }
        uriBuild = uriA.buildUpon().scheme("https").build();
        uriBuild.getClass();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        intent3.addFlags(268435456);
        intent3.setData(uriBuild);
        intent3.setAction("android.intent.action.VIEW");
        List<ResolveInfo> listQueryIntentActivities2 = this.a.getPackageManager().queryIntentActivities(intent3, 65536);
        listQueryIntentActivities2.getClass();
        ResolveInfo resolveInfoA2 = this.a(intent3, listQueryIntentActivities2);
        if (resolveInfoA2 != null) {
            Intent intent4 = new Intent(intent3);
            ActivityInfo activityInfo2 = resolveInfoA2.activityInfo;
            intent4.setClassName(activityInfo2.packageName, activityInfo2.name);
            List<ResolveInfo> listQueryIntentActivities3 = this.a.getPackageManager().queryIntentActivities(intent4, 65536);
            listQueryIntentActivities3.getClass();
            if (this.a(intent4, listQueryIntentActivities3) != null) {
                return intent4;
            }
        }
        if (!listQueryIntentActivities.isEmpty()) {
            if (Boolean.parseBoolean((String) map.get("use_running_process"))) {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.a.getSystemService(ActivityManager.class)).getRunningAppProcesses();
                Iterator<T> it = listQueryIntentActivities.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    ResolveInfo resolveInfo = (ResolveInfo) next;
                    runningAppProcesses.getClass();
                    if (!(runningAppProcesses instanceof Collection) || !runningAppProcesses.isEmpty()) {
                        Iterator<T> it2 = runningAppProcesses.iterator();
                        while (it2.hasNext()) {
                            if (vz0.a(resolveInfo.activityInfo.packageName, ((ActivityManager.RunningAppProcessInfo) it2.next()).processName)) {
                                obj = next;
                                break loop0;
                            }
                        }
                    }
                }
                ResolveInfo resolveInfo2 = (ResolveInfo) obj;
                if (resolveInfo2 != null) {
                    Intent intent5 = new Intent(intent);
                    ActivityInfo activityInfo3 = resolveInfo2.activityInfo;
                    intent5.setClassName(activityInfo3.packageName, activityInfo3.name);
                    return intent5;
                }
            }
            if (Boolean.parseBoolean((String) map.get("use_first_package"))) {
                ResolveInfo resolveInfo3 = listQueryIntentActivities.get(0);
                resolveInfo3.getClass();
                Intent intent6 = new Intent(intent);
                ActivityInfo activityInfo4 = resolveInfo3.activityInfo;
                intent6.setClassName(activityInfo4.packageName, activityInfo4.name);
                return intent6;
            }
        }
        return intent;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_NAME_OPEN;
    }

    public final Intent a(String str, Map map, r31 r31Var) {
        String str2 = (String) map.get("m");
        String str3 = (String) map.get("p");
        String str4 = (String) map.get("c");
        String str5 = (String) map.get("f");
        Intent intent = new Intent();
        Uri uriA = this.d.a(Uri.parse(str), r31Var);
        if (str2 != null && !es2.f0(str2)) {
            intent.setDataAndType(uriA, str2);
        } else {
            intent.setData(uriA);
        }
        intent.setAction("android.intent.action.VIEW");
        if (str3 != null && !es2.f0(str3)) {
            intent.setPackage(str3);
        }
        if (str4 != null && !es2.f0(str4)) {
            String[] strArr = (String[]) new i12("/").h(str4, 2).toArray(new String[0]);
            if (strArr.length < 2) {
                xs3.a("Could not parse component name from open GMSG: ".concat(str4), null, 6);
                return null;
            }
            intent.setClassName(strArr[0], strArr[1]);
        }
        if (str5 != null && !es2.f0(str5)) {
            try {
                intent.addFlags(Integer.parseInt(str5));
                return intent;
            } catch (NumberFormatException e) {
                xs3.a("Could not parse intent flags (" + str5 + "): " + e);
            }
        }
        return intent;
    }

    public final Intent a(Map map) {
        String str = (String) map.get("p");
        if (str == null) {
            xs3.a("Package name missing from open app action: " + map, null, 6);
            return null;
        }
        return this.a.getPackageManager().getLaunchIntentForPackage(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent a(Map map, r31 r31Var) throws URISyntaxException {
        Intent uri;
        String str = (String) map.get("intent_url");
        if (str == null || es2.f0(str)) {
            uri = null;
        } else {
            try {
                uri = Intent.parseUri(str, 0);
                try {
                    Uri data = uri.getData();
                    if (data != null) {
                        uri.setDataAndType(this.d.a(data, r31Var), uri.getType());
                    }
                } catch (URISyntaxException e) {
                    e = e;
                    xs3.a("Error parsing the intent url (" + str + "): " + e);
                    if (uri == null) {
                    }
                }
            } catch (URISyntaxException e2) {
                e = e2;
                uri = null;
            }
        }
        if (uri == null) {
            return uri;
        }
        String str2 = (String) map.get("u");
        if (str2 != null && !es2.f0(str2)) {
            return a(str2, map, r31Var);
        }
        xs3.a("Blank URL and invalid intent URL for an open GMSG: " + map, null, 6);
        return uri;
    }

    public final ResolveInfo a(Intent intent, List list) {
        Object next;
        ResolveInfo resolveInfoResolveActivity = this.a.getPackageManager().resolveActivity(intent, 65536);
        if (resolveInfoResolveActivity == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (vz0.a(((ResolveInfo) next).activityInfo.name, resolveInfoResolveActivity.activityInfo.name)) {
                break;
            }
        }
        if (next != null) {
            return resolveInfoResolveActivity;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x01cc, code lost:
    
        if (r4.a(r5, true, r7, r8, r9, r10, r11) != r3) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0230, code lost:
    
        if (r4.a(r5, true, r7, r8, r9, r10, r11) != r3) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Map map, boolean z, boolean z2, boolean z3, r31 r31Var, r10 r10Var) {
        sg2 sg2Var;
        Activity activityG;
        boolean z4;
        boolean z5;
        boolean z6;
        Map map2;
        String str;
        r31 r31Var2;
        ah2 ah2Var;
        String strC;
        Activity activity;
        boolean z7;
        boolean z8;
        Map map3;
        ah2 ah2Var2;
        String str2;
        Uri uri;
        boolean z9;
        Map map4;
        r31 r31Var3;
        boolean z10;
        ah2 ah2Var3;
        boolean z11;
        boolean z12;
        Activity activity2;
        ah2 ah2Var4;
        r31 r31Var4;
        Map map5;
        boolean z13;
        if (r10Var instanceof sg2) {
            sg2Var = (sg2) r10Var;
            int i = sg2Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                sg2Var.m = i - Integer.MIN_VALUE;
            } else {
                sg2Var = new sg2(this, r10Var);
            }
        }
        sg2 sg2Var2 = sg2Var;
        Object objA = sg2Var2.k;
        Object objF = xz0.f();
        switch (sg2Var2.m) {
            case 0:
                n32.b(objA);
                String str3 = (String) map.get("u");
                if (str3 != null && !es2.f0(str3)) {
                    activityG = this.f.g();
                    if (activityG == null) {
                        xs3.a("Chrome Custom Tabs can only be launched from an Activity context.", null, 6);
                        return j03.a;
                    }
                    qs0 qs0Var = this.l;
                    Uri uri2 = Uri.parse(str3);
                    is0 is0Var = is0.b;
                    Bundle bundle = this.m.q;
                    sg2Var2.a = this;
                    sg2Var2.b = map;
                    sg2Var2.c = r31Var;
                    sg2Var2.d = str3;
                    sg2Var2.e = activityG;
                    z4 = z;
                    sg2Var2.h = z4;
                    z5 = z2;
                    sg2Var2.i = z5;
                    z6 = z3;
                    sg2Var2.j = z6;
                    sg2Var2.m = 1;
                    Object objA2 = qs0Var.a(uri2, is0Var, bundle, sg2Var2);
                    if (objA2 != objF) {
                        map2 = map;
                        str = str3;
                        objA = objA2;
                        r31Var2 = r31Var;
                        ah2Var = this;
                        Uri uriA = ah2Var.d.a((Uri) objA, r31Var2);
                        strC = c40.c(activityG, null);
                        if (strC != null) {
                            xs3.a("Unable to get package name for Custom Tabs.", null, 6);
                            return j03.a;
                        }
                        String string = uriA.toString();
                        sg2Var2.a = ah2Var;
                        sg2Var2.b = map2;
                        sg2Var2.c = r31Var2;
                        sg2Var2.d = str;
                        sg2Var2.e = activityG;
                        sg2Var2.f = uriA;
                        sg2Var2.g = strC;
                        sg2Var2.h = z4;
                        sg2Var2.i = z5;
                        sg2Var2.j = z6;
                        sg2Var2.m = 2;
                        objA = ah2Var.a(r31Var2, string, (r10) sg2Var2);
                        if (objA != objF) {
                            activity = activityG;
                            z7 = z4;
                            z8 = z5;
                            map3 = map2;
                            ah2Var2 = ah2Var;
                            str2 = str;
                            uri = uriA;
                            z9 = z6;
                            if (!((Boolean) objA).booleanValue()) {
                                return j03.a;
                            }
                            if (ah2Var2.b.I()) {
                                zc0 zc0Var = ah2Var2.k;
                                if (zc0Var.e == null) {
                                    o20 o20Var = zc0Var.b;
                                    wc0 wc0Var = new wc0(zc0Var, null);
                                    sb0 sb0Var = sb0.a;
                                    o20Var.getClass();
                                    sb0Var.getClass();
                                    activity2 = activity;
                                    zn.d(o20Var, sb0Var, (s20) null, new ws3(wc0Var, null), 2, (Object) null);
                                } else {
                                    activity2 = activity;
                                }
                                Map map6 = map3;
                                ah2 ah2Var5 = ah2Var2;
                                Activity activity3 = activity2;
                                ah2Var5.a(zc0Var.e, activity3, uri, strC, map6);
                                ah2Var4 = ah2Var5;
                                s93 s93Var = ah2Var4.n;
                                sg2Var2.a = ah2Var4;
                                sg2Var2.b = map6;
                                sg2Var2.c = r31Var2;
                                sg2Var2.d = null;
                                sg2Var2.e = null;
                                sg2Var2.f = null;
                                sg2Var2.g = null;
                                sg2Var2.h = z7;
                                sg2Var2.i = z8;
                                sg2Var2.j = z9;
                                sg2Var2.m = 3;
                                s93Var.getClass();
                                if (s93.a(s93Var, str2, (r10) sg2Var2) != objF) {
                                    r31Var4 = r31Var2;
                                    map5 = map6;
                                    z13 = z9;
                                    boolean z14 = z7;
                                    ah2 ah2Var6 = ah2Var4;
                                    boolean z15 = z8;
                                    sg2Var2.a = null;
                                    sg2Var2.b = null;
                                    sg2Var2.c = null;
                                    sg2Var2.m = 4;
                                    break;
                                }
                            } else {
                                Activity activity4 = activity;
                                String str4 = strC;
                                Uri uri3 = uri;
                                Map map7 = map3;
                                ah2 ah2Var7 = ah2Var2;
                                if (ah2Var7.b.J()) {
                                    c40.a(activity4, str4, new ug2(ah2Var7, activity4, uri3, str4, map7));
                                    s93 s93Var2 = ah2Var7.n;
                                    sg2Var2.a = ah2Var7;
                                    sg2Var2.b = map7;
                                    sg2Var2.c = r31Var2;
                                    sg2Var2.d = null;
                                    sg2Var2.e = null;
                                    sg2Var2.f = null;
                                    sg2Var2.g = null;
                                    sg2Var2.h = z7;
                                    sg2Var2.i = z8;
                                    sg2Var2.j = z9;
                                    sg2Var2.m = 5;
                                    s93Var2.getClass();
                                    if (s93.a(s93Var2, str2, (r10) sg2Var2) != objF) {
                                        map4 = map7;
                                        r31Var3 = r31Var2;
                                        z10 = z7;
                                        ah2Var3 = ah2Var7;
                                        z11 = z9;
                                        z12 = z8;
                                        sg2Var2.a = null;
                                        sg2Var2.b = null;
                                        sg2Var2.c = null;
                                        sg2Var2.m = 6;
                                        break;
                                    }
                                } else {
                                    xs3.a("launchCustomTabs invoked when neither experiment arm is enabled.", null, 6);
                                    return j03.a;
                                }
                            }
                        }
                    }
                    return objF;
                }
                xs3.a("Blank URL for browser open GMSG.", null, 6);
                return j03.a;
            case 1:
                boolean z16 = sg2Var2.j;
                boolean z17 = sg2Var2.i;
                boolean z18 = sg2Var2.h;
                Activity activity5 = sg2Var2.e;
                str = sg2Var2.d;
                r31Var2 = sg2Var2.c;
                map2 = sg2Var2.b;
                ah2Var = sg2Var2.a;
                n32.b(objA);
                z6 = z16;
                z5 = z17;
                z4 = z18;
                activityG = activity5;
                Uri uriA2 = ah2Var.d.a((Uri) objA, r31Var2);
                strC = c40.c(activityG, null);
                if (strC != null) {
                }
                break;
            case 2:
                z9 = sg2Var2.j;
                z8 = sg2Var2.i;
                z7 = sg2Var2.h;
                strC = sg2Var2.g;
                uri = sg2Var2.f;
                Activity activity6 = sg2Var2.e;
                str2 = sg2Var2.d;
                r31 r31Var5 = sg2Var2.c;
                map3 = sg2Var2.b;
                ah2Var2 = sg2Var2.a;
                n32.b(objA);
                activity = activity6;
                r31Var2 = r31Var5;
                if (!((Boolean) objA).booleanValue()) {
                }
                break;
            case 3:
                boolean z19 = sg2Var2.j;
                z8 = sg2Var2.i;
                z7 = sg2Var2.h;
                r31 r31Var6 = sg2Var2.c;
                Map map8 = sg2Var2.b;
                ah2Var4 = sg2Var2.a;
                n32.b(objA);
                r31Var4 = r31Var6;
                z13 = z19;
                map5 = map8;
                boolean z142 = z7;
                ah2 ah2Var62 = ah2Var4;
                boolean z152 = z8;
                sg2Var2.a = null;
                sg2Var2.b = null;
                sg2Var2.c = null;
                sg2Var2.m = 4;
                break;
            case 4:
                n32.b(objA);
                return j03.a;
            case 5:
                boolean z20 = sg2Var2.j;
                boolean z21 = sg2Var2.i;
                boolean z22 = sg2Var2.h;
                r31 r31Var7 = sg2Var2.c;
                Map map9 = sg2Var2.b;
                ah2 ah2Var8 = sg2Var2.a;
                n32.b(objA);
                r31Var3 = r31Var7;
                map4 = map9;
                z10 = z22;
                ah2Var3 = ah2Var8;
                z12 = z21;
                z11 = z20;
                sg2Var2.a = null;
                sg2Var2.b = null;
                sg2Var2.c = null;
                sg2Var2.m = 6;
                break;
            case 6:
                n32.b(objA);
                return j03.a;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x014b, code lost:
    
        if (r0.o(r10) != r4) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020d A[Catch: all -> 0x0177, TRY_ENTER, TryCatch #8 {all -> 0x0177, blocks: (B:119:0x020d, B:133:0x024c, B:123:0x0216, B:125:0x0220, B:127:0x0228, B:131:0x023c, B:74:0x0163, B:76:0x0169), top: B:175:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0216 A[Catch: all -> 0x0177, TRY_LEAVE, TryCatch #8 {all -> 0x0177, blocks: (B:119:0x020d, B:133:0x024c, B:123:0x0216, B:125:0x0220, B:127:0x0228, B:131:0x023c, B:74:0x0163, B:76:0x0169), top: B:175:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0283 A[Catch: all -> 0x028f, TryCatch #5 {all -> 0x028f, blocks: (B:146:0x027c, B:148:0x0283, B:150:0x0287, B:152:0x028b, B:155:0x0292, B:157:0x0296, B:159:0x029a, B:161:0x029e, B:162:0x029f, B:163:0x02a4, B:164:0x02a5, B:165:0x02ac, B:166:0x02ad, B:167:0x02b4, B:168:0x02b5), top: B:176:0x027c }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b5 A[Catch: all -> 0x028f, TRY_LEAVE, TryCatch #5 {all -> 0x028f, blocks: (B:146:0x027c, B:148:0x0283, B:150:0x0287, B:152:0x028b, B:155:0x0292, B:157:0x0296, B:159:0x029a, B:161:0x029e, B:162:0x029f, B:163:0x02a4, B:164:0x02a5, B:165:0x02ac, B:166:0x02ad, B:167:0x02b4, B:168:0x02b5), top: B:176:0x027c }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0186 A[Catch: Exception -> 0x0179, all -> 0x017c, TryCatch #10 {Exception -> 0x0179, blocks: (B:87:0x017e, B:89:0x0186, B:94:0x01ac, B:93:0x018f, B:71:0x015d, B:73:0x0161, B:74:0x0163, B:75:0x0165, B:76:0x0169), top: B:179:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018f A[Catch: Exception -> 0x0179, all -> 0x017c, TryCatch #10 {Exception -> 0x0179, blocks: (B:87:0x017e, B:89:0x0186, B:94:0x01ac, B:93:0x018f, B:71:0x015d, B:73:0x0161, B:74:0x0163, B:75:0x0165, B:76:0x0169), top: B:179:0x015d }] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Map map, boolean z, boolean z2, r31 r31Var, r10 r10Var) {
        vg2 vg2Var;
        ?? r5;
        ?? r1;
        uo2 uo2Var;
        String str;
        String str2;
        String str3;
        boolean zA;
        rr3 rr3Var;
        r31 r31Var2;
        boolean z3;
        boolean z4;
        Closeable closeable;
        boolean z5;
        ah2 ah2Var;
        Closeable closeable2;
        uj2 uj2VarE;
        boolean zBooleanValue;
        uj2 uj2VarE2;
        ah2 ah2Var2 = this;
        Object obj = "HSDP service parameters missing.";
        if (r10Var instanceof vg2) {
            vg2Var = (vg2) r10Var;
            int i = vg2Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                vg2Var.i = i - Integer.MIN_VALUE;
            } else {
                vg2Var = new vg2(ah2Var2, r10Var);
            }
        }
        vg2 vg2Var2 = vg2Var;
        Object obj2 = vg2Var2.g;
        Object objF = xz0.f();
        ?? r52 = vg2Var2.i;
        try {
            try {
                if (r52 == 0) {
                    n32.b(obj2);
                    ex0 ex0Var = ah2Var2.b;
                    ex0Var.getClass();
                    if (((Boolean) ex0Var.a("gads:hsdp_service:enabled", Boolean.FALSE, yr.b)).booleanValue() && (uo2Var = ah2Var2.m.w0) != null && uo2Var.d && vz0.a(map.get("hf"), "2") && map.get("hstp") != null) {
                        s11 s11Var = s11.CUI_NAME_HSDP_SERVICE;
                        WeakHashMap weakHashMap = hs3.a;
                        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                        try {
                            str = (String) map.get("hstp");
                            str2 = (String) map.get("hsr");
                            str3 = (String) map.get("hseqp");
                            zA = vz0.a(map.get("hsat"), "true");
                        } catch (Exception e) {
                            e = e;
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                        } catch (Exception e2) {
                            e = e2;
                            r52 = rr3VarA;
                            rr3 rr3Var2 = hs3.b().a;
                            if (rr3Var2 == null) {
                            }
                            if (uj2VarE == null) {
                            }
                            rr3 rr3VarA2 = hs3.a();
                            rr3VarA2.e().m = false;
                            rr3VarA2.a(e);
                            ex0 ex0Var2 = ah2Var2.b;
                            ex0Var2.getClass();
                            zBooleanValue = ((Boolean) ex0Var2.a("gads:hsdp_unsampled_crash_reporting:enabled", Boolean.FALSE, yr.b)).booleanValue();
                            z94 z94Var = ah2Var2.r;
                            if (!zBooleanValue) {
                            }
                            rr3Var = r52;
                            j03 j03Var = j03.a;
                            fu.a(rr3Var, (Throwable) null);
                            return fn.a(false);
                        } catch (Throwable th2) {
                            th = th2;
                            rr3 rr3Var3 = rr3VarA;
                            r5 = rr3Var3;
                            r1 = rr3Var3;
                            r5.b(th);
                            if (th instanceof la4) {
                            }
                        }
                        if (str != null && str2 != null && str3 != null) {
                            Map mapB = ah2Var2.b(str3);
                            p61 p61Var = ah2Var2.q;
                            vg2Var2.a = ah2Var2;
                            r31Var2 = r31Var;
                            vg2Var2.b = r31Var2;
                            vg2Var2.c = rr3VarA;
                            vg2Var2.d = rr3VarA;
                            z3 = z;
                            vg2Var2.e = z3;
                            z4 = z2;
                            vg2Var2.f = z4;
                            vg2Var2.i = 1;
                            if (p61Var.a(str, str2, mapB, zA, vg2Var2) != objF) {
                                rr3 rr3Var4 = rr3VarA;
                                closeable = rr3Var4;
                                ah2Var2 = ah2Var2;
                                r52 = rr3Var4;
                                if (ah2Var2.b.X()) {
                                    v3 v3Var = ah2Var2.e;
                                    vg2Var2.a = ah2Var2;
                                    vg2Var2.b = r31Var2;
                                    vg2Var2.c = closeable;
                                    vg2Var2.d = r52;
                                    vg2Var2.e = z4;
                                    vg2Var2.i = 2;
                                }
                                obj = closeable;
                                z5 = z4;
                                ah2Var2 = ah2Var2;
                                r52 = r52;
                                if (z5) {
                                }
                                rr3 rr3Var5 = hs3.b().a;
                                if (rr3Var5 == null) {
                                }
                                if (uj2VarE2 == null) {
                                }
                                Boolean boolA = fn.a(true);
                                fu.a((Closeable) r52, (Throwable) null);
                                return boolA;
                            }
                            return objF;
                        }
                        f01.b("HSDP service parameters missing.", null);
                        rr3 rr3Var6 = hs3.b().a;
                        uj2 uj2VarE3 = rr3Var6 != null ? rr3Var6.e() : null;
                        if (uj2VarE3 != null) {
                            nk nkVarV = u61.v();
                            nkVarV.getClass();
                            nkVarV.getClass();
                            t61 t61Var = t61.OPEN;
                            t61Var.getClass();
                            nkVarV.h(t61Var);
                            nkVarV.i("HSDP service parameters missing.");
                            vz0 vz0VarB = nkVarV.b();
                            vz0VarB.getClass();
                            uj2VarE3.I = (u61) vz0VarB;
                        }
                        rr3Var = rr3VarA;
                        j03 j03Var2 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                    }
                    return fn.a(false);
                }
                if (r52 == 1) {
                    boolean z6 = vg2Var2.f;
                    boolean z7 = vg2Var2.e;
                    ?? r3 = vg2Var2.d;
                    Closeable closeable3 = (rr3) vg2Var2.c;
                    r31 r31Var3 = (r31) vg2Var2.b;
                    ah2 ah2Var3 = vg2Var2.a;
                    try {
                        n32.b(obj2);
                        z4 = z6;
                        r31Var2 = r31Var3;
                        closeable = closeable3;
                        r52 = r3;
                        z3 = z7;
                        ah2Var2 = ah2Var3;
                        try {
                            if (ah2Var2.b.X() && z3) {
                                v3 v3Var2 = ah2Var2.e;
                                vg2Var2.a = ah2Var2;
                                vg2Var2.b = r31Var2;
                                vg2Var2.c = closeable;
                                vg2Var2.d = r52;
                                vg2Var2.e = z4;
                                vg2Var2.i = 2;
                            }
                            obj = closeable;
                            z5 = z4;
                            ah2Var2 = ah2Var2;
                            r52 = r52;
                            if (z5) {
                            }
                            rr3 rr3Var52 = hs3.b().a;
                            if (rr3Var52 == null) {
                            }
                            if (uj2VarE2 == null) {
                            }
                            Boolean boolA2 = fn.a(true);
                            fu.a((Closeable) r52, (Throwable) null);
                            return boolA2;
                        } catch (Exception e3) {
                            e = e3;
                        } catch (Throwable th3) {
                            th = th3;
                            r1 = r52;
                            r5 = closeable;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        r52 = r3;
                        ah2Var2 = ah2Var3;
                    } catch (Throwable th4) {
                        th = th4;
                        ah2Var2 = r3;
                        obj = closeable3;
                        r5 = obj;
                        r1 = ah2Var2;
                        r5.b(th);
                        if (th instanceof la4) {
                        }
                    }
                } else if (r52 == 2) {
                    z5 = vg2Var2.e;
                    Closeable closeable4 = vg2Var2.d;
                    Object obj3 = (rr3) vg2Var2.c;
                    r31 r31Var4 = (r31) vg2Var2.b;
                    ah2 ah2Var4 = vg2Var2.a;
                    try {
                        n32.b(obj2);
                        r31Var2 = r31Var4;
                        r52 = closeable4;
                        ah2Var2 = ah2Var4;
                        obj = obj3;
                        if (z5) {
                            try {
                                try {
                                    me3 me3Var = r31Var2.p;
                                    if (me3Var != null) {
                                        vg2Var2.a = ah2Var2;
                                        vg2Var2.b = obj;
                                        vg2Var2.c = r52;
                                        vg2Var2.d = null;
                                        vg2Var2.i = 3;
                                        if (me3Var.a((r10) vg2Var2) != objF) {
                                            ah2Var = ah2Var2;
                                            closeable2 = r52;
                                            r52 = closeable2;
                                            ah2Var2 = ah2Var;
                                        }
                                        return objF;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                ah2Var2 = r52;
                                r5 = obj;
                                r1 = ah2Var2;
                                r5.b(th);
                                if (th instanceof la4) {
                                }
                            }
                        }
                        rr3 rr3Var522 = hs3.b().a;
                        if (rr3Var522 == null) {
                        }
                        if (uj2VarE2 == null) {
                        }
                        Boolean boolA22 = fn.a(true);
                        fu.a((Closeable) r52, (Throwable) null);
                        return boolA22;
                    } catch (Exception e6) {
                        e = e6;
                        r52 = closeable4;
                        ah2Var2 = ah2Var4;
                    }
                } else {
                    if (r52 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    closeable2 = vg2Var2.c;
                    ah2Var = vg2Var2.a;
                    try {
                        n32.b(obj2);
                        r52 = closeable2;
                        ah2Var2 = ah2Var;
                        rr3 rr3Var5222 = hs3.b().a;
                        uj2VarE2 = rr3Var5222 == null ? rr3Var5222.e() : null;
                        if (uj2VarE2 == null) {
                            nk nkVarV2 = u61.v();
                            nkVarV2.getClass();
                            nkVarV2.getClass();
                            t61 t61Var2 = t61.OPEN;
                            t61Var2.getClass();
                            nkVarV2.h(t61Var2);
                            vz0 vz0VarB2 = nkVarV2.b();
                            vz0VarB2.getClass();
                            uj2VarE2.I = (u61) vz0VarB2;
                        }
                        Boolean boolA222 = fn.a(true);
                        fu.a((Closeable) r52, (Throwable) null);
                        return boolA222;
                    } catch (Exception e7) {
                        e = e7;
                        r52 = closeable2;
                        ah2Var2 = ah2Var;
                    }
                }
                rr3 rr3Var22 = hs3.b().a;
                uj2VarE = rr3Var22 == null ? rr3Var22.e() : null;
                if (uj2VarE == null) {
                    nk nkVarV3 = u61.v();
                    nkVarV3.getClass();
                    nkVarV3.getClass();
                    t61 t61Var3 = t61.OPEN;
                    t61Var3.getClass();
                    nkVarV3.h(t61Var3);
                    String message = e.getMessage();
                    if (message == null) {
                        message = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    nkVarV3.i(message);
                    vz0 vz0VarB3 = nkVarV3.b();
                    vz0VarB3.getClass();
                    uj2VarE.I = (u61) vz0VarB3;
                }
                rr3 rr3VarA22 = hs3.a();
                rr3VarA22.e().m = false;
                rr3VarA22.a(e);
                ex0 ex0Var22 = ah2Var2.b;
                ex0Var22.getClass();
                zBooleanValue = ((Boolean) ex0Var22.a("gads:hsdp_unsampled_crash_reporting:enabled", Boolean.FALSE, yr.b)).booleanValue();
                z94 z94Var2 = ah2Var2.r;
                if (!zBooleanValue) {
                    ((as3) z94Var2).a("HsdpServiceUnsampled.open", e);
                } else {
                    ((as3) z94Var2).a("HsdpService.open", (Throwable) e);
                }
                rr3Var = r52;
                j03 j03Var22 = j03.a;
                fu.a(rr3Var, (Throwable) null);
                return fn.a(false);
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        try {
            r5.b(th);
            if (th instanceof la4) {
                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                    r5.a(th);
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

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean a(r31 r31Var, String str, r10 r10Var) {
        wg2 wg2Var;
        if (r10Var instanceof wg2) {
            wg2Var = (wg2) r10Var;
            int i = wg2Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wg2Var.c = i - Integer.MIN_VALUE;
            } else {
                wg2Var = new wg2(this, r10Var);
            }
        }
        Object obj = wg2Var.a;
        xz0.f();
        int i2 = wg2Var.c;
        boolean z = true;
        if (i2 == 0) {
            n32.b(obj);
            gc2 gc2Var = this.o;
            gc2Var.getClass();
            r31Var.getClass();
            if (str != null && gc2Var.a.f()) {
                s11 s11Var = s11.CUI_NAME_OFFLINE_OPEN;
                WeakHashMap weakHashMap = hs3.a;
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    if (gc2Var.c.l.get()) {
                        ac2 ac2Var = gc2Var.d;
                        String str2 = gc2Var.b.h;
                        ac2Var.getClass();
                        str2.getClass();
                        zn.d(ac2Var.a, (a20) null, (s20) null, new xb2(ac2Var, new zb2(ac2Var, str2, null), null), 3, (Object) null);
                    } else {
                        i2 i2Var = gc2Var.a;
                        qb2 qb2Var = i2Var.u0;
                        boolean z2 = qb2Var != null ? qb2Var.c : false;
                        uo2 uo2Var = i2Var.w0;
                        if (uo2Var == null || !uo2Var.a || uo2Var.b.length() <= 0 || !uo2Var.c) {
                            z = false;
                        }
                        if (z2 && z) {
                            ex0 ex0Var = gc2Var.e;
                            ex0Var.getClass();
                            ((Boolean) ex0Var.a("gads:skip_offline_notification_flow:enabled", Boolean.FALSE, yr.b)).getClass();
                        }
                    }
                    fu.a(rr3VarA, (Throwable) null);
                } catch (Throwable th) {
                    try {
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
                    } finally {
                    }
                }
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return fn.a(false);
    }

    public final void a(defpackage.g40 g40Var, Activity activity, Uri uri, String str, Map map) {
        d40.d dVar = new d40.d(g40Var);
        ex0 ex0Var = this.b;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:cct_v2_partial_custom_tab_config:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            String str2 = (String) map.get("cct_init_h");
            String str3 = (String) map.get("cct_bp");
            if (str2 != null && !es2.f0(str2) && Integer.parseInt(str2) > 0) {
                dVar.d(Integer.parseInt(str2));
            }
            if (str3 != null && !es2.f0(str3) && Integer.parseInt(str3) >= 0 && Integer.parseInt(str3) <= 2) {
                dVar.b(Integer.parseInt(str3));
            }
        }
        d40 d40VarA = dVar.a();
        d40VarA.getClass();
        d40VarA.a.setPackage(str);
        d40VarA.a(activity, uri);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        if (r7.a((r10) r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ae, code lost:
    
        if (r9.a(r7, "openIntentAsync", r0) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Map map, boolean z, boolean z2, boolean z3, boolean z4, r31 r31Var, r10 r10Var) {
        yg2 yg2Var;
        boolean z5;
        Map map2;
        boolean z6;
        r31 r31Var2;
        if (r10Var instanceof yg2) {
            yg2Var = (yg2) r10Var;
            int i = yg2Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                yg2Var.h = i - Integer.MIN_VALUE;
            } else {
                yg2Var = new yg2(this, r10Var);
            }
        }
        Object obj = yg2Var.f;
        Object objF = xz0.f();
        int i2 = yg2Var.h;
        if (i2 == 0) {
            n32.b(obj);
            if (z && z3) {
                v3 v3Var = this.e;
                yg2Var.a = map;
                yg2Var.b = r31Var;
                yg2Var.c = z;
                yg2Var.d = z2;
                yg2Var.e = z4;
                yg2Var.h = 1;
                if (v3Var.o(yg2Var) != objF) {
                }
                return objF;
            }
        } else if (i2 == 1) {
            z4 = yg2Var.e;
            z2 = yg2Var.d;
            z = yg2Var.c;
            r31Var = yg2Var.b;
            map = yg2Var.a;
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
            z5 = yg2Var.d;
            z6 = yg2Var.c;
            r31Var2 = yg2Var.b;
            map2 = yg2Var.a;
            n32.b(obj);
            if (z5) {
                return j03.a;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.y((String) map2.get("event_id"), fn.a(z6));
            j03 j03Var = j03.a;
            yg2Var.a = null;
            yg2Var.b = null;
            yg2Var.h = 3;
        }
        if (z && z4 && (r7 = r31Var.p) != null) {
            yg2Var.a = map;
            yg2Var.b = r31Var;
            yg2Var.c = z;
            yg2Var.d = z2;
            yg2Var.h = 2;
        }
        z5 = z2;
        map2 = map;
        z6 = z;
        r31Var2 = r31Var;
        if (z5) {
        }
    }

    public static int b(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        int iHashCode = str.hashCode();
        return iHashCode != 99 ? iHashCode != 108 ? (iHashCode == 112 && str.equals("p")) ? 7 : -1 : str.equals("l") ? 6 : -1 : !str.equals("c") ? -1 : 14;
    }

    public final Map b(String str) {
        if (str.length() == 0) {
            return dc1.i();
        }
        try {
            ds1 ds1Var = ds1.a;
            Object objFromJson = new Gson().fromJson(str, JsonObject.class);
            objFromJson.getClass();
            JsonObject jsonObject = (JsonObject) objFromJson;
            jsonObject.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : jsonObject.entrySet()) {
                entry.getClass();
                String str2 = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                str2.getClass();
                String strR = jsonElement.r();
                strR.getClass();
                linkedHashMap.put(str2, strR);
            }
            return linkedHashMap;
        } catch (Exception e) {
            f01.b("Failed to parse extra query params", e);
            ((as3) this.r).a("OpenGmsgHandler.parseHsdpExtraQueryParams", (Throwable) e);
            return dc1.i();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e1, code lost:
    
        if (ads_mobile_sdk.s93.a(r0, r15, (r10) r14) == r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x010e, code lost:
    
        if (r4.a(r5, r6, r10, r15, r9, r12, r11, r7, r13, r14) == r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0110, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Map map, boolean z, boolean z2, r31 r31Var, r10 r10Var) {
        zg2 zg2Var;
        String str;
        String str2;
        boolean z3;
        boolean z4;
        r31 r31Var2;
        r31 r31Var3;
        nu3 nu3Var;
        boolean z5;
        String str3;
        int i;
        boolean z6;
        int i2;
        boolean z7;
        if (r10Var instanceof zg2) {
            zg2Var = (zg2) r10Var;
            int i3 = zg2Var.m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zg2Var.m = i3 - Integer.MIN_VALUE;
            } else {
                zg2Var = new zg2(this, r10Var);
            }
        }
        zg2 zg2Var2 = zg2Var;
        Object obj = zg2Var2.k;
        Object objF = xz0.f();
        int i4 = zg2Var2.m;
        if (i4 == 0) {
            n32.b(obj);
            boolean zA = vz0.a(map.get("custom_close"), "1");
            int iB = b(map);
            str = (String) map.get("u");
            String str4 = (String) map.get("html");
            str2 = (String) map.get("baseurl");
            ex0 ex0Var = this.b;
            ex0Var.getClass();
            int i5 = (((Boolean) ex0Var.a("gads:lockscreen_custom_webview:enabled", Boolean.TRUE, yr.b)).booleanValue() && vz0.a(map.get("is_allowed_for_lock_screen"), "1")) ? 1 : 0;
            nu3 nu3Var2 = (nu3) this.h.get();
            if (str != null) {
                s93 s93Var = this.n;
                r31Var2 = r31Var;
                zg2Var2.d = r31Var2;
                zg2Var2.e = str;
                zg2Var2.f = str4;
                zg2Var2.g = str2;
                zg2Var2.h = nu3Var2;
                z3 = z;
                zg2Var2.a = z3;
                z4 = z2;
                zg2Var2.b = z4;
                zg2Var2.c = zA;
                zg2Var2.i = iB;
                zg2Var2.j = i5;
                zg2Var2.m = 1;
                s93Var.getClass();
            } else {
                z3 = z;
                z4 = z2;
                r31Var2 = r31Var;
            }
            r31Var3 = r31Var2;
            nu3Var = nu3Var2;
            z5 = z4;
            str3 = str4;
            i = i5;
            z6 = z3;
            i2 = iB;
            z7 = zA;
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = zg2Var2.j;
            int i6 = zg2Var2.i;
            boolean z8 = zg2Var2.c;
            boolean z9 = zg2Var2.b;
            z6 = zg2Var2.a;
            nu3 nu3Var3 = zg2Var2.h;
            str2 = zg2Var2.g;
            String str5 = zg2Var2.f;
            str = zg2Var2.e;
            r31 r31Var4 = zg2Var2.d;
            n32.b(obj);
            z7 = z8;
            nu3Var = nu3Var3;
            r31Var3 = r31Var4;
            z5 = z9;
            str3 = str5;
            i2 = i6;
        }
        boolean z10 = i != 0;
        zg2Var2.d = null;
        zg2Var2.e = null;
        zg2Var2.f = null;
        zg2Var2.g = null;
        zg2Var2.h = null;
        zg2Var2.m = 2;
    }
}
