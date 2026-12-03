package ads_mobile_sdk;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.google.common.base.Splitter;
import com.google.gson.JsonObject;
import defpackage.hg4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.me3;
import defpackage.u04;
import defpackage.vm3;
import defpackage.z84;
import defpackage.z94;
import java.io.Closeable;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r31 extends WebView {
    public final ConcurrentLinkedQueue A;
    public final a20 a;
    public final o20 b;
    public final o20 c;
    public final mb0 d;
    public final z94 e;
    public final rb f;
    public final defpackage.zl3 g;
    public final w61 h;
    public final ex0 i;
    public final qn j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public final AtomicBoolean m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public me3 p;
    public volatile defpackage.xo3 q;
    public q41 r;
    public v14 s;
    public int t;
    public z84 u;
    public final ir3 v;
    public ir3 w;
    public final DisplayMetrics x;
    public u04 y;
    public g41 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r31(a20 a20Var, o20 o20Var, o20 o20Var2, mb0 mb0Var, z94 z94Var, rb rbVar, Context context, String str, v14 v14Var, defpackage.zl3 zl3Var, w61 w61Var, ex0 ex0Var, qn qnVar) {
        super(context);
        a20Var.getClass();
        o20Var.getClass();
        o20Var2.getClass();
        z94Var.getClass();
        rbVar.getClass();
        context.getClass();
        str.getClass();
        v14Var.getClass();
        zl3Var.getClass();
        w61Var.getClass();
        ex0Var.getClass();
        qnVar.getClass();
        this.a = a20Var;
        this.b = o20Var;
        this.c = o20Var2;
        this.d = mb0Var;
        this.e = z94Var;
        this.f = rbVar;
        this.g = zl3Var;
        this.h = w61Var;
        this.i = ex0Var;
        this.j = qnVar;
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.s = v14Var;
        this.t = -1;
        this.v = (ir3) zn.f((a20) null, new q31(this, null), 1, (Object) null);
        this.x = hg4.d(context);
        this.A = new ConcurrentLinkedQueue();
        zn.f((a20) null, new v21(this, null), 1, (Object) null);
        WebSettings settings = getSettings();
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccess(false);
        settings.setMixedContentMode(2);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setTextZoom(100);
        settings.setSupportMultipleWindows(true);
        settings.setSupportZoom(true);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setUserAgentString(str);
        if (ex0Var.u()) {
            clearCache(true);
        }
        setWillNotDraw(false);
        setLayerType(0, null);
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        setBackgroundColor(0);
        if (ex0Var.F()) {
            setSoundEffectsEnabled(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x015d, code lost:
    
        if (r1 == r8) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01df, code lost:
    
        if (zn.g(r4, r5, r7) == r8) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0144 A[Catch: Exception -> 0x0163, all -> 0x0165, PHI: r0 r1 r2 r3
      0x0144: PHI (r0v33 java.lang.Object) = (r0v27 java.lang.Object), (r0v1 java.lang.Object) binds: [B:60:0x0140, B:27:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r1v23 ??) = (r1v43 ??), (r1v35 ??) binds: [B:60:0x0140, B:27:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r2v22 ??) = (r2v43 ??), (r2v30 ??) binds: [B:60:0x0140, B:27:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r3v15 ads_mobile_sdk.rr3) = (r3v33 ads_mobile_sdk.rr3), (r3v22 ads_mobile_sdk.rr3) binds: [B:60:0x0140, B:27:0x0077] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x0165, blocks: (B:62:0x0144, B:83:0x0178, B:59:0x0132), top: B:133:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014a A[Catch: all -> 0x01e2, TRY_LEAVE, TryCatch #1 {all -> 0x01e2, blocks: (B:19:0x0049, B:103:0x01e7, B:23:0x0063, B:90:0x01b6, B:92:0x01ba, B:63:0x0146, B:65:0x014a, B:95:0x01c5, B:97:0x01c9, B:84:0x0198, B:86:0x019c), top: B:133:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019c A[Catch: all -> 0x01e2, TryCatch #1 {all -> 0x01e2, blocks: (B:19:0x0049, B:103:0x01e7, B:23:0x0063, B:90:0x01b6, B:92:0x01ba, B:63:0x0146, B:65:0x014a, B:95:0x01c5, B:97:0x01c9, B:84:0x0198, B:86:0x019c), top: B:133:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ba A[Catch: all -> 0x01e2, TRY_LEAVE, TryCatch #1 {all -> 0x01e2, blocks: (B:19:0x0049, B:103:0x01e7, B:23:0x0063, B:90:0x01b6, B:92:0x01ba, B:63:0x0146, B:65:0x014a, B:95:0x01c5, B:97:0x01c9, B:84:0x0198, B:86:0x019c), top: B:133:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c9 A[Catch: all -> 0x01e2, TryCatch #1 {all -> 0x01e2, blocks: (B:19:0x0049, B:103:0x01e7, B:23:0x0063, B:90:0x01b6, B:92:0x01ba, B:63:0x0146, B:65:0x014a, B:95:0x01c5, B:97:0x01c9, B:84:0x0198, B:86:0x019c), top: B:133:0x002d }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [ads_mobile_sdk.r31, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12, types: [ads_mobile_sdk.r31] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18, types: [ads_mobile_sdk.r31] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [ads_mobile_sdk.r31] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v29, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, String str3, String str4, boolean z, r10 r10Var) throws Throwable {
        g31 g31Var;
        rr3 rr3Var;
        rr3 rr3Var2;
        rr3 rr3Var3;
        rr3 rr3Var4;
        a20 a20Var;
        f31 f31Var;
        o50 o50Var;
        ja4 ja4Var;
        rr3 rr3Var5;
        rr3 rr3Var6;
        ?? r1 = this;
        if (r10Var instanceof g31) {
            g31Var = (g31) r10Var;
            ?? r3 = g31Var.g;
            if ((r3 & Integer.MIN_VALUE) != 0) {
                ?? r32 = r3 - Integer.MIN_VALUE;
                g31Var.g = r32;
                rr3Var = r32;
            } else {
                g31Var = new g31(r1, r10Var);
                rr3Var = r3;
            }
        }
        g31 g31Var2 = g31Var;
        Object objG = g31Var2.e;
        Object objF = xz0.f();
        ?? r2 = g31Var2.g;
        kk1 kk1Var = null;
        boolean z2 = false;
        try {
            try {
                if (r2 == 0) {
                    n32.b(objG);
                    String strA = z ? w61.a(str, sv.e(r1.h.a())) : str;
                    s11 s11Var = s11.CUI_NAME_WEBVIEW_LOAD;
                    WeakHashMap weakHashMap = hs3.a;
                    rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        if (r1.k.get()) {
                            ja4Var = u01.c;
                            rr3Var5 = rr3VarA;
                            if (ja4Var instanceof i01) {
                            }
                            fu.a(rr3Var5, (Throwable) null);
                            return ja4Var;
                        }
                        o50 o50VarC = cx.c((b21) null, 1, (Object) null);
                        g41 g41VarB = r1.b();
                        g41VarB.getClass();
                        o50VarC.getClass();
                        tn3 tn3Var = g41VarB.i;
                        v61[] v61VarArr = g41.w;
                        ax axVar = (ax) tn3Var.getValue(g41VarB, v61VarArr[0]);
                        if (axVar != null) {
                            a.a(axVar, (CancellationException) null, 1, (Object) null);
                        }
                        g41VarB.i.setValue(g41VarB, v61VarArr[0], o50VarC);
                        try {
                            a20Var = r1.a;
                            o50Var = o50VarC;
                            rr3Var4 = rr3VarA;
                            try {
                                f31Var = new f31(r1, null, str2, strA, str3, str4);
                                g31Var2.a = r1;
                                g31Var2.b = rr3Var4;
                                g31Var2.c = rr3Var4;
                                g31Var2.d = o50Var;
                                g31Var2.g = 1;
                            } catch (Exception e) {
                                e = e;
                                r2 = rr3Var4;
                                rr3Var = r2;
                                zn.d(r1.b, (a20) null, (s20) null, new h31(r1, null), 3, (Object) null);
                                j01 j01Var = new j01(e, kk1Var, z2 ? 1 : 0, 6);
                                if (r1.d != null) {
                                }
                                ja4Var = j01Var;
                                rr3Var5 = r2;
                                if (ja4Var instanceof i01) {
                                }
                                fu.a(rr3Var5, (Throwable) null);
                                return ja4Var;
                            } catch (Throwable th) {
                                th = th;
                                r2 = rr3Var4;
                                rr3Var = r2;
                                if (r1.d != null) {
                                    rk1 rk1Var = rk1.b;
                                    i31 i31Var = new i31(r1, null);
                                    g31Var2.a = rr3Var;
                                    g31Var2.b = r2;
                                    g31Var2.c = th;
                                    g31Var2.d = null;
                                    g31Var2.g = 5;
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            rr3Var4 = rr3VarA;
                        } catch (Throwable th2) {
                            th = th2;
                            rr3Var4 = rr3VarA;
                        }
                        if (zn.g(a20Var, f31Var, g31Var2) != objF) {
                            rr3 rr3Var7 = rr3Var4;
                            rr3Var = rr3Var7;
                            r1 = r1;
                            r2 = rr3Var7;
                            g31Var2.a = r1;
                            g31Var2.b = rr3Var;
                            g31Var2.c = r2;
                            g31Var2.d = null;
                            g31Var2.g = 2;
                            objG = o50Var.G(g31Var2);
                            r1 = r1;
                            r2 = r2;
                            rr3Var = rr3Var;
                            if (objG == objF) {
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        rr3Var2 = rr3VarA;
                        rr3Var3 = rr3Var2;
                        try {
                            rr3Var3.b(th);
                            if (th instanceof la4) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                rr3Var3.a(th);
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
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                fu.a(rr3Var2, th4);
                                throw th5;
                            }
                        }
                    }
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            if (r2 == 3) {
                                ja4Var = (ja4) g31Var2.c;
                                ?? r22 = g31Var2.b;
                                rr3Var6 = r22;
                            } else {
                                if (r2 != 4) {
                                    if (r2 != 5) {
                                        t72.a("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    Throwable th6 = (Throwable) g31Var2.c;
                                    Closeable closeable = g31Var2.b;
                                    n32.b(objG);
                                    throw th6;
                                }
                                ja4Var = (ja4) g31Var2.c;
                                ?? r23 = g31Var2.b;
                                rr3Var6 = r23;
                            }
                            n32.b(objG);
                            rr3Var5 = rr3Var6;
                            if (ja4Var instanceof i01) {
                                xs3.a((i01) ja4Var, false);
                            }
                            fu.a(rr3Var5, (Throwable) null);
                            return ja4Var;
                        }
                        Closeable closeable2 = (Closeable) g31Var2.c;
                        rr3 rr3Var8 = (rr3) g31Var2.b;
                        r31 r31Var = (r31) g31Var2.a;
                        try {
                            n32.b(objG);
                            r2 = closeable2;
                            r1 = r31Var;
                            rr3Var = rr3Var8;
                            ja4 ja4Var2 = (ja4) objG;
                            if (r1.d != null) {
                                rk1 rk1Var2 = rk1.b;
                                i31 i31Var2 = new i31(r1, null);
                                g31Var2.a = rr3Var;
                                g31Var2.b = r2;
                                g31Var2.c = ja4Var2;
                                g31Var2.g = 3;
                                Object objG2 = zn.g(rk1Var2, i31Var2, g31Var2);
                                r1 = objG2;
                                r2 = r2;
                                rr3Var = rr3Var;
                            }
                            ja4Var = ja4Var2;
                            rr3Var5 = r2;
                        } catch (Exception e3) {
                            e = e3;
                            r2 = closeable2;
                            r1 = r31Var;
                            rr3Var = rr3Var8;
                            zn.d(r1.b, (a20) null, (s20) null, new h31(r1, null), 3, (Object) null);
                            j01 j01Var2 = new j01(e, kk1Var, z2 ? 1 : 0, 6);
                            if (r1.d != null) {
                            }
                            ja4Var = j01Var2;
                            rr3Var5 = r2;
                            if (ja4Var instanceof i01) {
                            }
                            fu.a(rr3Var5, (Throwable) null);
                            return ja4Var;
                        } catch (Throwable th7) {
                            th = th7;
                            r2 = closeable2;
                            r1 = r31Var;
                            rr3Var = rr3Var8;
                            if (r1.d != null) {
                            }
                            throw th;
                        }
                        if (ja4Var instanceof i01) {
                        }
                        fu.a(rr3Var5, (Throwable) null);
                        return ja4Var;
                    }
                    o50 o50Var2 = g31Var2.d;
                    r2 = (Closeable) g31Var2.c;
                    rr3Var = (rr3) g31Var2.b;
                    r31 r31Var2 = (r31) g31Var2.a;
                    try {
                        n32.b(objG);
                        o50Var = o50Var2;
                        r1 = r31Var2;
                        r2 = r2;
                        rr3Var = rr3Var;
                        try {
                            g31Var2.a = r1;
                            g31Var2.b = rr3Var;
                            g31Var2.c = r2;
                            g31Var2.d = null;
                            g31Var2.g = 2;
                            objG = o50Var.G(g31Var2);
                            r1 = r1;
                            r2 = r2;
                            rr3Var = rr3Var;
                        } catch (Exception e4) {
                            e = e4;
                            zn.d(r1.b, (a20) null, (s20) null, new h31(r1, null), 3, (Object) null);
                            j01 j01Var22 = new j01(e, kk1Var, z2 ? 1 : 0, 6);
                            if (r1.d != null) {
                                rk1 rk1Var3 = rk1.b;
                                i31 i31Var3 = new i31(r1, null);
                                g31Var2.a = rr3Var;
                                g31Var2.b = r2;
                                g31Var2.c = j01Var22;
                                g31Var2.d = null;
                                r1 = 4;
                                g31Var2.g = 4;
                                if (zn.g(rk1Var3, i31Var3, g31Var2) == objF) {
                                    r2 = r2;
                                    rr3Var = rr3Var;
                                    return objF;
                                }
                            }
                            ja4Var = j01Var22;
                            rr3Var5 = r2;
                            if (ja4Var instanceof i01) {
                            }
                            fu.a(rr3Var5, (Throwable) null);
                            return ja4Var;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        r1 = r31Var2;
                        zn.d(r1.b, (a20) null, (s20) null, new h31(r1, null), 3, (Object) null);
                        j01 j01Var222 = new j01(e, kk1Var, z2 ? 1 : 0, 6);
                        if (r1.d != null) {
                        }
                        ja4Var = j01Var222;
                        rr3Var5 = r2;
                        if (ja4Var instanceof i01) {
                        }
                        fu.a(rr3Var5, (Throwable) null);
                        return ja4Var;
                    } catch (Throwable th8) {
                        th = th8;
                        r1 = r31Var2;
                        if (r1.d != null) {
                        }
                        throw th;
                    }
                    if (objG == objF) {
                        ja4 ja4Var22 = (ja4) objG;
                        if (r1.d != null) {
                        }
                        ja4Var = ja4Var22;
                        rr3Var5 = r2;
                        if (ja4Var instanceof i01) {
                        }
                        fu.a(rr3Var5, (Throwable) null);
                        return ja4Var;
                    }
                    r1 = r1;
                    r2 = r2;
                    rr3Var = rr3Var;
                }
            } catch (Throwable th9) {
                th = th9;
                rr3Var2 = r2;
                rr3Var3 = rr3Var;
            }
        } catch (Throwable th10) {
            th = th10;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, String str2, UUID uuid, r10 r10Var) {
        z21 z21Var;
        if (r10Var instanceof z21) {
            z21Var = (z21) r10Var;
            int i = z21Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                z21Var.d = i - Integer.MIN_VALUE;
            } else {
                z21Var = new z21(this, r10Var);
            }
        }
        Object objA = z21Var.b;
        Object objF = xz0.f();
        int i2 = z21Var.d;
        if (i2 == 0) {
            n32.b(objA);
            z21Var.a = str;
            z21Var.d = 1;
            objA = a(str, str2, uuid, z21Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = z21Var.a;
            n32.b(objA);
        }
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            return (i01) ja4Var;
        }
        ja4Var.getClass();
        JsonObject jsonObject = (JsonObject) ((q01) ja4Var).a();
        if (jsonObject != null) {
            return new q01(jsonObject);
        }
        return new m01("Null response from " + str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01bf, code lost:
    
        if (zn.g(r6, r7, r2) == r3) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0140, code lost:
    
        if (zn.g(r5, r6, r2) == r3) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0190, code lost:
    
        if (zn.g(r0, r5, r2) == r3) goto L135;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012d A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #2 {all -> 0x0144, blocks: (B:59:0x0129, B:61:0x012d, B:97:0x01a6, B:99:0x01aa, B:85:0x0177, B:87:0x017b), top: B:136:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017b A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #2 {all -> 0x0144, blocks: (B:59:0x0129, B:61:0x012d, B:97:0x01a6, B:99:0x01aa, B:85:0x0177, B:87:0x017b), top: B:136:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019c A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #6 {all -> 0x004c, blocks: (B:18:0x0047, B:103:0x01c5, B:24:0x0064, B:92:0x0197, B:94:0x019c), top: B:136:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01aa A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #2 {all -> 0x0144, blocks: (B:59:0x0129, B:61:0x012d, B:97:0x01a6, B:99:0x01aa, B:85:0x0177, B:87:0x017b), top: B:136:0x002b }] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r4v6, types: [ads_mobile_sdk.rr3, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, r10 r10Var) throws Throwable {
        k31 k31Var;
        o50 o50VarC;
        Closeable closeable;
        rr3 rr3Var;
        Object obj;
        Closeable closeable2;
        Closeable closeable3;
        Object obj2;
        Closeable closeable4;
        Object obj3;
        Object obj4;
        r31 r31Var = this;
        if (r10Var instanceof k31) {
            k31Var = (k31) r10Var;
            int i = k31Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                k31Var.g = i - Integer.MIN_VALUE;
            } else {
                k31Var = new k31(r31Var, r10Var);
            }
        }
        Object objG = k31Var.e;
        Object objF = xz0.f();
        ?? A = k31Var.g;
        ?? r8 = 2;
        kk1 kk1Var = null;
        boolean z = false;
        try {
            try {
                if (A == 0) {
                    n32.b(objG);
                    s11 s11Var = s11.CUI_NAME_WEBVIEW_LOAD;
                    WeakHashMap weakHashMap = hs3.a;
                    A = hs3.a(s11Var, tv.l(), true);
                    try {
                        if (!r31Var.k.get()) {
                            o50VarC = cx.c((b21) null, 1, (Object) null);
                            g41 g41VarB = r31Var.b();
                            g41VarB.getClass();
                            o50VarC.getClass();
                            tn3 tn3Var = g41VarB.i;
                            v61[] v61VarArr = g41.w;
                            ax axVar = (ax) tn3Var.getValue(g41VarB, v61VarArr[0]);
                            if (axVar != null) {
                                a.a(axVar, (CancellationException) null, 1, (Object) null);
                            }
                            g41VarB.i.setValue(g41VarB, v61VarArr[0], o50VarC);
                            try {
                                a20 a20Var = r31Var.a;
                                j31 j31Var = new j31(r31Var, str, null);
                                k31Var.a = r31Var;
                                k31Var.b = A;
                                k31Var.c = A;
                                k31Var.d = o50VarC;
                                k31Var.g = 1;
                                if (zn.g(a20Var, j31Var, k31Var) != objF) {
                                    rr3Var = A;
                                    closeable3 = A;
                                    k31Var.a = r31Var;
                                    k31Var.b = rr3Var;
                                    k31Var.c = closeable3;
                                    k31Var.d = null;
                                    k31Var.g = 2;
                                    objG = o50VarC.G(k31Var);
                                    if (objG != objF) {
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                closeable = A;
                                zn.d(r31Var.b, (a20) null, (s20) null, new h31(r31Var, null), 3, (Object) null);
                                Object j01Var = new j01(e, kk1Var, z ? 1 : 0, 6);
                                if (r31Var.d != null) {
                                }
                                obj2 = j01Var;
                                closeable4 = closeable;
                                closeable2 = closeable4;
                                obj3 = obj2;
                                obj = obj3;
                                if (obj instanceof i01) {
                                }
                                fu.a(closeable2, (Throwable) null);
                                return obj;
                            } catch (Throwable th) {
                                th = th;
                                closeable = A;
                                if (r31Var.d != null) {
                                }
                                throw th;
                            }
                            return objF;
                        }
                        obj = u01.c;
                        closeable2 = A;
                    } catch (Throwable th2) {
                        th = th2;
                        r8 = A;
                        try {
                            A.b(th);
                            if (th instanceof la4) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                A.a(th);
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
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                fu.a((Closeable) r8, th3);
                                throw th4;
                            }
                        }
                    }
                } else {
                    if (A == 1) {
                        o50 o50Var = k31Var.d;
                        Closeable closeable5 = (Closeable) k31Var.c;
                        rr3Var = (rr3) k31Var.b;
                        r31 r31Var2 = (r31) k31Var.a;
                        try {
                            n32.b(objG);
                            o50VarC = o50Var;
                            r31Var = r31Var2;
                            closeable3 = closeable5;
                        } catch (Exception e2) {
                            e = e2;
                            closeable = closeable5;
                            A = rr3Var;
                            r31Var = r31Var2;
                            zn.d(r31Var.b, (a20) null, (s20) null, new h31(r31Var, null), 3, (Object) null);
                            Object j01Var2 = new j01(e, kk1Var, z ? 1 : 0, 6);
                            if (r31Var.d != null) {
                            }
                            obj2 = j01Var2;
                            closeable4 = closeable;
                            closeable2 = closeable4;
                            obj3 = obj2;
                            obj = obj3;
                            if (obj instanceof i01) {
                            }
                            fu.a(closeable2, (Throwable) null);
                            return obj;
                        } catch (Throwable th5) {
                            th = th5;
                            closeable = closeable5;
                            A = rr3Var;
                            r31Var = r31Var2;
                            if (r31Var.d != null) {
                            }
                            throw th;
                        }
                        try {
                            k31Var.a = r31Var;
                            k31Var.b = rr3Var;
                            k31Var.c = closeable3;
                            k31Var.d = null;
                            k31Var.g = 2;
                            objG = o50VarC.G(k31Var);
                        } catch (Exception e3) {
                            e = e3;
                            closeable = closeable3;
                            A = rr3Var;
                            zn.d(r31Var.b, (a20) null, (s20) null, new h31(r31Var, null), 3, (Object) null);
                            Object j01Var22 = new j01(e, kk1Var, z ? 1 : 0, 6);
                            if (r31Var.d != null) {
                            }
                            obj2 = j01Var22;
                            closeable4 = closeable;
                            closeable2 = closeable4;
                            obj3 = obj2;
                            obj = obj3;
                            if (obj instanceof i01) {
                            }
                            fu.a(closeable2, (Throwable) null);
                            return obj;
                        } catch (Throwable th6) {
                            th = th6;
                            closeable = closeable3;
                            A = rr3Var;
                            if (r31Var.d != null) {
                            }
                            throw th;
                        }
                        if (objG != objF) {
                            closeable = closeable3;
                            A = rr3Var;
                            Object obj5 = (ja4) objG;
                            if (r31Var.d != null) {
                            }
                            obj2 = obj5;
                            closeable4 = closeable;
                            closeable2 = closeable4;
                            obj3 = obj2;
                            obj = obj3;
                        }
                        return objF;
                    }
                    if (A != 2) {
                        if (A == 3) {
                            Object obj6 = (ja4) k31Var.c;
                            closeable2 = k31Var.b;
                            obj4 = obj6;
                        } else {
                            if (A != 4) {
                                if (A != 5) {
                                    t72.a("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                Throwable th7 = (Throwable) k31Var.c;
                                Closeable closeable6 = k31Var.b;
                                n32.b(objG);
                                throw th7;
                            }
                            Object obj7 = (ja4) k31Var.c;
                            closeable2 = k31Var.b;
                            obj4 = obj7;
                        }
                        n32.b(objG);
                        obj3 = obj4;
                        obj = obj3;
                    } else {
                        Closeable closeable7 = (Closeable) k31Var.c;
                        A = (rr3) k31Var.b;
                        r31 r31Var3 = (r31) k31Var.a;
                        try {
                            n32.b(objG);
                            closeable = closeable7;
                            r31Var = r31Var3;
                            A = A;
                            try {
                                try {
                                    Object obj52 = (ja4) objG;
                                    if (r31Var.d != null) {
                                        rk1 rk1Var = rk1.b;
                                        i31 i31Var = new i31(r31Var, null);
                                        k31Var.a = A;
                                        k31Var.b = closeable;
                                        k31Var.c = obj52;
                                        k31Var.g = 3;
                                        A = A;
                                        r8 = closeable;
                                    }
                                    obj2 = obj52;
                                    closeable4 = closeable;
                                } catch (Exception e4) {
                                    e = e4;
                                    zn.d(r31Var.b, (a20) null, (s20) null, new h31(r31Var, null), 3, (Object) null);
                                    Object j01Var222 = new j01(e, kk1Var, z ? 1 : 0, 6);
                                    if (r31Var.d != null) {
                                        rk1 rk1Var2 = rk1.b;
                                        i31 i31Var2 = new i31(r31Var, null);
                                        k31Var.a = A;
                                        k31Var.b = closeable;
                                        k31Var.c = j01Var222;
                                        k31Var.d = null;
                                        k31Var.g = 4;
                                        A = A;
                                        r8 = closeable;
                                    }
                                    obj2 = j01Var222;
                                    closeable4 = closeable;
                                    closeable2 = closeable4;
                                    obj3 = obj2;
                                    obj = obj3;
                                    if (obj instanceof i01) {
                                    }
                                    fu.a(closeable2, (Throwable) null);
                                    return obj;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                if (r31Var.d != null) {
                                    rk1 rk1Var3 = rk1.b;
                                    i31 i31Var3 = new i31(r31Var, null);
                                    k31Var.a = A;
                                    k31Var.b = closeable;
                                    k31Var.c = th;
                                    k31Var.d = null;
                                    k31Var.g = 5;
                                    A = A;
                                    r8 = closeable;
                                }
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            closeable = closeable7;
                            r31Var = r31Var3;
                            zn.d(r31Var.b, (a20) null, (s20) null, new h31(r31Var, null), 3, (Object) null);
                            Object j01Var2222 = new j01(e, kk1Var, z ? 1 : 0, 6);
                            if (r31Var.d != null) {
                            }
                            obj2 = j01Var2222;
                            closeable4 = closeable;
                            closeable2 = closeable4;
                            obj3 = obj2;
                            obj = obj3;
                            if (obj instanceof i01) {
                            }
                            fu.a(closeable2, (Throwable) null);
                            return obj;
                        } catch (Throwable th9) {
                            th = th9;
                            closeable = closeable7;
                            r31Var = r31Var3;
                            if (r31Var.d != null) {
                            }
                            throw th;
                        }
                        closeable2 = closeable4;
                        obj3 = obj2;
                        obj = obj3;
                    }
                }
                if (obj instanceof i01) {
                    xs3.a((i01) obj, false);
                }
                fu.a(closeable2, (Throwable) null);
                return obj;
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Throwable th11) {
            th = th11;
            A = k31Var;
            r8 = objF;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, r10 r10Var) {
        p31 p31Var;
        mb0 mb0Var;
        if (r10Var instanceof p31) {
            p31Var = (p31) r10Var;
            int i = p31Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                p31Var.c = i - Integer.MIN_VALUE;
            } else {
                p31Var = new p31(this, r10Var);
            }
        }
        p31 p31Var2 = p31Var;
        Object obj = p31Var2.a;
        Object objF = xz0.f();
        int i2 = p31Var2.c;
        if (i2 == 0) {
            n32.b(obj);
            ir3 ir3Var = this.v;
            if (ir3Var == null || (mb0Var = this.d) == null) {
                return null;
            }
            p31Var2.c = 1;
            String str2 = ir3Var.a;
            a aVar = s80.b;
            mb0Var.c.getClass();
            Object objA = mb0Var.a(str, str2, u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), (r10) p31Var2);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        if (!this.m.getAndSet(true)) {
            rs1 rs1Var = (rs1) this.j.a;
            rs1Var.c = rs1Var.b.decrementAndGet();
        }
        this.k.set(true);
        mb0 mb0Var = this.d;
        if (mb0Var != null) {
            o20 o20Var = mb0Var.a;
            hb0 hb0Var = new hb0(mb0Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(hb0Var, null), 2, (Object) null);
        }
        super.destroy();
    }

    public final v14 e() {
        v14 v14Var;
        synchronized (this) {
            v14Var = this.s;
        }
        return v14Var;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        u14 u14Var;
        if (this.k.get()) {
            setMeasuredDimension(0, 0);
            return;
        }
        v14 v14VarE = e();
        if (isInEditMode() || v14VarE.a() || this.o.get() || (u14Var = v14VarE.a) == u14.d) {
            super.onMeasure(i, i2);
            return;
        }
        if (u14Var == u14.e) {
            q41 q41VarD = d();
            float fA = q41VarD != null ? q41VarD.a() : 0.0f;
            if (fA <= 0.0f) {
                super.onMeasure(i, i2);
                return;
            }
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            int i3 = (int) (size2 * fA);
            int i4 = (int) (size / fA);
            if (size2 == 0 && i4 != 0) {
                i3 = size;
                size2 = i4;
            } else if (size != 0 || i3 == 0) {
                i3 = size;
                size = i3;
                i4 = size2;
                size2 = i4;
            } else {
                i4 = size2;
                size = i3;
            }
            setMeasuredDimension(Math.min(size, i3), Math.min(size2, i4));
            return;
        }
        if (v14VarE.d) {
            xs3.a(this.c, new l31(this, null));
            int iA = a();
            setMeasuredDimension(View.MeasureSpec.getSize(i), iA == -1 ? View.MeasureSpec.getSize(i2) : (int) (iA * this.x.density));
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size3 = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size4 = View.MeasureSpec.getSize(i2);
        int i5 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size3 : Integer.MAX_VALUE;
        int i6 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size4 : Integer.MAX_VALUE;
        int i7 = v14VarE.b;
        if (i7 > i5 || v14VarE.c > i6) {
            float f = this.x.density;
            int i8 = (int) (size3 / f);
            int i9 = (int) (size4 / f);
            String str = "Not enough space to show the full ad. Need " + ((int) (i7 / f)) + "x" + ((int) (v14VarE.c / f)) + " dp, but only have " + i8 + "x" + i9 + " dp.";
            f01.c(str, null);
            if (!this.n.getAndSet(true)) {
                xs3.a(this.c, new m31(this, str, null));
            }
        }
        if (getVisibility() != 8) {
            setVisibility(0);
        }
        setMeasuredDimension(v14VarE.b, v14VarE.c);
    }

    @Override // android.webkit.WebView
    public final void onPause() {
        super.onPause();
        this.g.getClass();
        try {
            if (WebViewFeature.a(WebViewFeature.MUTE_AUDIO)) {
                WebViewCompat.setAudioMuted(this, true);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.webkit.WebView
    public final void onResume() {
        super.onResume();
        this.g.getClass();
        try {
            if (WebViewFeature.a(WebViewFeature.MUTE_AUDIO)) {
                WebViewCompat.setAudioMuted(this, false);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j03 j03Var;
        motionEvent.getClass();
        z84 z84Var = this.u;
        if (z84Var != null) {
            z84Var.a(motionEvent);
            j03Var = j03.a;
        } else {
            j03Var = null;
        }
        if (j03Var == null) {
            rb rbVar = this.f;
            rbVar.getClass();
            motionEvent.getClass();
            rbVar.g().a(motionEvent);
        }
        if (this.k.get()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final q41 d() {
        q41 q41Var;
        synchronized (this) {
            q41Var = this.r;
        }
        return q41Var;
    }

    public final g41 b() {
        g41 g41Var = this.z;
        if (g41Var != null) {
            return g41Var;
        }
        vz0.l("gmaWebViewClient");
        return null;
    }

    public final Object b(JsonObject jsonObject, String str, r10 r10Var) {
        Object objB = b(str + "(" + jsonObject + ");", r10Var);
        return objB == xz0.f() ? objB : j03.a;
    }

    public final Object b(String str, r10 r10Var) {
        if (this.k.get()) {
            return j03.a;
        }
        if (Looper.getMainLooper().isCurrentThread()) {
            evaluateJavascript(str, null);
            return j03.a;
        }
        Object objG = zn.g(this.a, new e31(this, str, null), r10Var);
        return objG == xz0.f() ? objG : j03.a;
    }

    public final u04 c() {
        u04 u04Var = this.y;
        if (u04Var != null) {
            return u04Var;
        }
        vz0.l("jsContext");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        a31 a31Var;
        if (r10Var instanceof a31) {
            a31Var = (a31) r10Var;
            int i = a31Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                a31Var.d = i - Integer.MIN_VALUE;
            } else {
                a31Var = new a31(this, r10Var);
            }
        }
        Object obj = a31Var.b;
        Object objF = xz0.f();
        int i2 = a31Var.d;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (this.k.getAndSet(true)) {
                    return j03.a;
                }
                if (!this.m.getAndSet(true)) {
                    rs1 rs1Var = (rs1) this.j.a;
                    rs1Var.c = rs1Var.b.decrementAndGet();
                }
                a20 a20Var = this.a;
                b31 b31Var = new b31(this, null);
                a31Var.a = this;
                a31Var.d = 1;
                Object objG = zn.g(a20Var, b31Var, a31Var);
                this = objG;
                if (objG == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r31 r31Var = a31Var.a;
                n32.b(obj);
                this = r31Var;
            }
        } catch (Throwable th) {
            ((as3) this.e).a("GmaWebView.destroySafe", th);
        }
        return j03.a;
    }

    public final Object a(JsonObject jsonObject, String str, r10 r10Var) {
        String str2 = "(window.AFMA_ReceiveMessage || function() {})('" + str + "', " + jsonObject + ");";
        Splitter splitter = f01.a;
        f01.b("Dispatching AFMA event: ".concat(str2), null);
        Object objB = b(str2, r10Var);
        return objB == xz0.f() ? objB : j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c1, code lost:
    
        if (r6 != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa A[PHI: r10
      0x00aa: PHI (r10v4 'this' ads_mobile_sdk.r31) = (r10v3 'this' ads_mobile_sdk.r31), (r10v10 'this' ads_mobile_sdk.r31) binds: [B:29:0x00a7, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, r10 r10Var) {
        d31 d31Var;
        mb0 mb0Var;
        if (r10Var instanceof d31) {
            d31Var = (d31) r10Var;
            int i = d31Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                d31Var.e = i - Integer.MIN_VALUE;
            } else {
                d31Var = new d31(this, r10Var);
            }
        }
        Object obj = d31Var.c;
        Object objF = xz0.f();
        int i2 = d31Var.e;
        Object objA = null;
        if (i2 == 0) {
            n32.b(obj);
            if (!this.l.compareAndSet(false, true)) {
                return j03.a;
            }
            ex0 ex0Var = this.i;
            ex0Var.getClass();
            long jW = ((s80) ex0Var.a("gads:delay_on_show_when_visible_millis", s80.k(s80.b.c()), yr.j)).W();
            d31Var.a = this;
            d31Var.b = str;
            d31Var.e = 1;
            if (t50.b(jW, d31Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            str = d31Var.b;
            this = d31Var.a;
            n32.b(obj);
        } else {
            if (i2 == 2) {
                this = d31Var.a;
                n32.b(obj);
                d31Var.a = this;
                d31Var.e = 3;
                if (this.d("aes2", d31Var) != objF) {
                    d31Var.a = null;
                    d31Var.e = 4;
                    mb0Var = this.d;
                    if (mb0Var != null) {
                        objA = (ir3) objA;
                    }
                }
                return objF;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = d31Var.a;
            n32.b(obj);
            d31Var.a = null;
            d31Var.e = 4;
            mb0Var = this.d;
            if (mb0Var != null && (objA = mb0.a(mb0Var, "native:view_show", (r10) d31Var)) != xz0.f()) {
                objA = (ir3) objA;
            }
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.B("version", str);
        d31Var.a = this;
        d31Var.b = null;
        d31Var.e = 2;
        if (this.a(jsonObject, "onshow", d31Var) != objF) {
            d31Var.a = this;
            d31Var.e = 3;
            if (this.d("aes2", d31Var) != objF) {
            }
        }
        return objF;
    }

    public final int a() {
        int i;
        synchronized (this) {
            i = this.t;
        }
        return i;
    }

    public final Object a(String str, cg1 cg1Var) {
        Object objB = b("window.inspectorInfo(" + str + ");", cg1Var);
        return objB == xz0.f() ? objB : j03.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, UUID uuid, r10 r10Var) {
        w21 w21Var;
        UUID uuid2;
        String str3;
        String str4;
        r31 r31Var;
        ax axVar;
        r31 r31Var2;
        r31 r31Var3;
        if (r10Var instanceof w21) {
            w21Var = (w21) r10Var;
            int i = w21Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                w21Var.h = i - Integer.MIN_VALUE;
            } else {
                w21Var = new w21(this, r10Var);
            }
        }
        Object objG = w21Var.f;
        Object objF = xz0.f();
        int i2 = w21Var.h;
        kk1 kk1Var = null;
        Object[] objArr = 0;
        if (i2 == 0) {
            n32.b(objG);
            if (this.k.get()) {
                return u01.c;
            }
            ax axVarC = cx.c((b21) null, 1, (Object) null);
            u04 u04VarC = c();
            String string = uuid.toString();
            string.getClass();
            w21Var.a = this;
            w21Var.b = str;
            w21Var.c = str2;
            uuid2 = uuid;
            w21Var.d = uuid2;
            w21Var.e = axVarC;
            w21Var.h = 1;
            Object objA = u04VarC.a(string, axVarC, w21Var);
            if (objA != objF) {
                str3 = str2;
                str4 = str;
                r31Var = this;
                axVar = axVarC;
                objG = objA;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r31Var2 = w21Var.a;
                try {
                    n32.b(objG);
                    return new q01(objG);
                } catch (Exception e) {
                    e = e;
                    r31Var3 = r31Var2;
                    if (!(e instanceof CancellationException)) {
                    }
                    return new j01(e, kk1Var, objArr == true ? 1 : 0, 6);
                }
            }
            axVar = (ax) w21Var.b;
            r31Var3 = w21Var.a;
            try {
                n32.b(objG);
                w21Var.a = r31Var3;
                w21Var.b = null;
                w21Var.h = 3;
                objG = axVar.G(w21Var);
                if (objG != objF) {
                    r31Var2 = r31Var3;
                    return new q01(objG);
                }
                return objF;
            } catch (Exception e2) {
                e = e2;
                if (!(e instanceof CancellationException)) {
                }
                return new j01(e, kk1Var, objArr == true ? 1 : 0, 6);
            }
        }
        axVar = w21Var.e;
        UUID uuid3 = w21Var.d;
        String str5 = w21Var.c;
        String str6 = (String) w21Var.b;
        r31Var = w21Var.a;
        n32.b(objG);
        uuid2 = uuid3;
        str3 = str5;
        str4 = str6;
        if (!((Boolean) objG).booleanValue()) {
            return new m01("Unable to register result listener. Did you forget to register the result GMSG handler?", kk1.a);
        }
        vm3 vm3Var = r31Var.i.s;
        vm3Var.getClass();
        String str7 = ((Boolean) vm3Var.a("gads:use_javascript_interface_for_result:enabled", Boolean.TRUE, yr.b)).booleanValue() ? "1" : "0";
        try {
            a20 a20Var = r31Var.a;
            x21 x21Var = new x21(r31Var, str4, uuid2, str3, str7, null);
            w21Var.a = r31Var;
            w21Var.b = axVar;
            w21Var.c = null;
            w21Var.d = null;
            w21Var.e = null;
            w21Var.h = 2;
            if (zn.g(a20Var, x21Var, w21Var) != objF) {
                r31Var3 = r31Var;
                w21Var.a = r31Var3;
                w21Var.b = null;
                w21Var.h = 3;
                objG = axVar.G(w21Var);
                if (objG != objF) {
                }
            }
            return objF;
        } catch (Exception e3) {
            e = e3;
            r31Var2 = r31Var;
            r31Var3 = r31Var2;
            if (!(e instanceof CancellationException)) {
                zn.d(r31Var3.b, (a20) null, (s20) null, new y21(r31Var3, null), 3, (Object) null);
            }
            return new j01(e, kk1Var, objArr == true ? 1 : 0, 6);
        }
    }

    public static /* synthetic */ Object a(r31 r31Var, String str, String str2, boolean z, r10 r10Var, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return r31Var.a(str, str2, "text/html", "UTF-8", z, r10Var);
    }

    public final void a(int i, boolean z) {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        xs3.a(this.b, new n31(this, null));
        xs3.a(this.c, new o31(this, null));
        String str = "WebView render process gone. Crashed? " + z + " Priority? " + i;
        ((as3) this.e).a(str, (Throwable) new Exception(str));
    }

    public final void a(int i) {
        synchronized (this) {
            this.t = i;
            j03 j03Var = j03.a;
        }
    }

    public final void a(v14 v14Var) {
        v14Var.getClass();
        synchronized (this) {
            this.s = v14Var;
            j03 j03Var = j03.a;
        }
        requestLayout();
    }
}
