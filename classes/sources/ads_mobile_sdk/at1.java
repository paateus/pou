package ads_mobile_sdk;

import ads_mobile_sdk.at1;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.google.gson.JsonObject;
import defpackage.hg4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.o54;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class at1 implements o54 {
    public final ex0 a;
    public final j12 b;
    public final defpackage.g44 c;
    public final k32 d;
    public final o20 e;
    public final f82 f;

    public at1(ex0 ex0Var, j12 j12Var, defpackage.g44 g44Var, k32 k32Var, o20 o20Var, f82 f82Var) {
        ex0Var.getClass();
        j12Var.getClass();
        g44Var.getClass();
        k32Var.getClass();
        o20Var.getClass();
        f82Var.getClass();
        this.a = ex0Var;
        this.b = j12Var;
        this.c = g44Var;
        this.d = k32Var;
        this.e = o20Var;
        this.f = f82Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0140, code lost:
    
        if (r0.a(r2, "sendMessageToNativeJs", (r10) r5) == r6) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015a A[Catch: all -> 0x0166, TryCatch #3 {all -> 0x0166, blocks: (B:69:0x0153, B:71:0x015a, B:73:0x015e, B:75:0x0162, B:78:0x0169, B:80:0x016d, B:82:0x0171, B:84:0x0175, B:85:0x0176, B:86:0x017b, B:87:0x017c, B:88:0x0183, B:89:0x0184, B:90:0x018b, B:91:0x018c), top: B:104:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018c A[Catch: all -> 0x0166, TRY_LEAVE, TryCatch #3 {all -> 0x0166, blocks: (B:69:0x0153, B:71:0x015a, B:73:0x015e, B:75:0x0162, B:78:0x0169, B:80:0x016d, B:82:0x0171, B:84:0x0175, B:85:0x0176, B:86:0x017b, B:87:0x017c, B:88:0x0183, B:89:0x0184, B:90:0x018b, B:91:0x018c), top: B:104:0x0153 }] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v12, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) throws NumberFormatException {
        ws1 ws1Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        FrameLayout frameLayoutC;
        rr3 rr3Var3;
        ?? r1;
        at1 at1Var = this;
        Map map2 = map;
        if (r10Var instanceof ws1) {
            ws1Var = (ws1) r10Var;
            int i = ws1Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ws1Var.g = i - Integer.MIN_VALUE;
            } else {
                ws1Var = new ws1(at1Var, r10Var);
            }
        }
        Object objC = ws1Var.e;
        Object objF = xz0.f();
        int i2 = ws1Var.g;
        try {
            if (i2 == 0) {
                n32.b(objC);
                String str = (String) map2.get("overlay_url");
                if (str == null) {
                    return j03.a;
                }
                r31 r31Var2 = (r31) at1Var.b.h().get();
                defpackage.m14 m14Var = (defpackage.m14) at1Var.b.g().get();
                FrameLayout frameLayoutD = m14Var != null ? ((p32) m14Var).d() : null;
                defpackage.m14 m14Var2 = (defpackage.m14) at1Var.b.g().get();
                Context context = (m14Var2 == null || (frameLayoutC = ((p32) m14Var2).c()) == null) ? null : frameLayoutC.getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                WindowManager windowManager = activity != null ? (WindowManager) activity.getSystemService(WindowManager.class) : null;
                if (r31Var2 == null || frameLayoutD == null || windowManager == null) {
                    xs3.a("Handling load violation gmsg while overlay not available", null, 6);
                    return j03.a;
                }
                at1Var.f.b(new WeakReference(r31Var2));
                at1Var.f.a(new WeakReference(windowManager));
                at1Var.a(frameLayoutD, r31Var2, map2, windowManager);
                s11 s11Var = s11.CUI_NAME_NATIVE_POLICY_VALIDATOR_WEBVIEW_LOAD;
                WeakHashMap weakHashMap = hs3.a;
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    ws1Var.a = at1Var;
                    ws1Var.b = map2;
                    ws1Var.c = rr3VarA;
                    ws1Var.d = rr3VarA;
                    ws1Var.g = 1;
                    objC = r31Var2.c(str, ws1Var);
                    if (objC != objF) {
                        rr3Var2 = rr3VarA;
                    }
                    return objF;
                } catch (Throwable th) {
                    th = th;
                    rr3Var = rr3VarA;
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else if (i2 == 1) {
                r1 = ws1Var.d;
                rr3Var2 = ws1Var.c;
                Map map3 = (Map) ws1Var.b;
                at1 at1Var2 = (at1) ws1Var.a;
                try {
                    n32.b(objC);
                    rr3VarA = r1;
                    map2 = map3;
                    at1Var = at1Var2;
                } catch (Throwable th2) {
                    th = th2;
                    rr3Var3 = rr3Var2;
                    rr3VarA = rr3Var3;
                    rr3Var = r1;
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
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
            } else {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r1 = (Closeable) ws1Var.b;
                rr3Var3 = (rr3) ws1Var.a;
                try {
                    n32.b(objC);
                    r1 = r1;
                    j03 j03Var = j03.a;
                    fu.a((Closeable) r1, (Throwable) null);
                    return j03Var;
                } catch (Throwable th3) {
                    th = th3;
                    rr3VarA = rr3Var3;
                    rr3Var = r1;
                    try {
                        rr3VarA.b(th);
                        if (!(th instanceof la4)) {
                        }
                    } finally {
                    }
                }
            }
            ja4 ja4Var = (ja4) objC;
            if (ja4Var instanceof i01) {
                xs3.a("Error loading validator overlay url: " + ja4Var, null, 6);
            } else {
                JsonObject jsonObject = new JsonObject();
                jsonObject.B("messageType", "htmlLoaded");
                jsonObject.B("id", (String) map2.get("id"));
                defpackage.g44 g44Var = at1Var.c;
                ws1Var.a = rr3Var2;
                ws1Var.b = rr3VarA;
                ws1Var.c = null;
                ws1Var.d = null;
                ws1Var.g = 2;
            }
            rr3Var3 = rr3Var2;
            r1 = rr3VarA;
            j03 j03Var2 = j03.a;
            fu.a((Closeable) r1, (Throwable) null);
            return j03Var2;
        } catch (Throwable th4) {
            th = th4;
            rr3Var = rr3VarA;
            rr3VarA = rr3Var2;
            rr3VarA.b(th);
            if (!(th instanceof la4)) {
            }
        }
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_LOAD_NATIVE_AD_POLICY_VIOLATIONS;
    }

    public final void a(final FrameLayout frameLayout, final r31 r31Var, Map map, final WindowManager windowManager) throws NumberFormatException {
        int i;
        int i2;
        Context context = frameLayout.getContext();
        context.getClass();
        String str = (String) map.get("validator_width");
        ex0 ex0Var = this.a;
        Integer numA = defpackage.hh3.a(ex0Var, "gads:policy_validator_overlay_width:dp", "key", 350);
        nr nrVar = yr.f;
        int iIntValue = ((Number) ex0Var.a("gads:policy_validator_overlay_width:dp", numA, nrVar)).intValue();
        if (str != null) {
            try {
                iIntValue = Integer.parseInt(str);
            } catch (NumberFormatException unused) {
            }
        }
        int iA = hg4.a(context, iIntValue);
        String str2 = (String) map.get("validator_height");
        ex0 ex0Var2 = this.a;
        int iIntValue2 = ((Number) ex0Var2.a("gads:policy_validator_overlay_height:dp", defpackage.hh3.a(ex0Var2, "gads:policy_validator_overlay_height:dp", "key", 140), nrVar)).intValue();
        if (str2 != null) {
            try {
                iIntValue2 = Integer.parseInt(str2);
            } catch (NumberFormatException unused2) {
            }
        }
        int iA2 = hg4.a(context, iIntValue2);
        String str3 = (String) map.get("validator_x");
        int i3 = 0;
        if (str3 == null) {
            i = 0;
        } else {
            try {
                i = Integer.parseInt(str3);
            } catch (NumberFormatException unused3) {
            }
        }
        int iA3 = hg4.a(context, i);
        String str4 = (String) map.get("validator_y");
        if (str4 != null) {
            try {
                i3 = Integer.parseInt(str4);
            } catch (NumberFormatException unused4) {
            }
        }
        int iA4 = hg4.a(context, i3);
        zn.d(this.e, (a20) null, (s20) null, new xs1(r31Var, iA, iA2, this, null), 3, (Object) null);
        k32 k32Var = this.d;
        k32Var.getClass();
        final WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        ex0 ex0Var3 = k32Var.b;
        layoutParams.flags = ((Number) ex0Var3.a("gads:policy_validator_layoutparam:flags", defpackage.hh3.a(ex0Var3, "gads:policy_validator_layoutparam:flags", "key", 808), yr.f)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        layoutParams.x = iA3;
        layoutParams.y = iA4;
        layoutParams.width = iA;
        layoutParams.height = iA2;
        zn.d(this.e, (a20) null, (s20) null, new ys1(windowManager, r31Var, layoutParams, null), 3, (Object) null);
        final String str5 = (String) map.get("orientation");
        Rect rect = new Rect();
        if (frameLayout.getGlobalVisibleRect(rect)) {
            if (!vz0.a("1", str5) && !vz0.a("2", str5)) {
                i2 = rect.top;
            } else {
                i2 = rect.bottom;
            }
            final int i4 = i2 - iA4;
            ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: he3
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    at1.a(frameLayout, r31Var, str5, layoutParams, i4, this, windowManager);
                }
            };
            ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
            if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                return;
            }
            viewTreeObserver.addOnScrollChangedListener(onScrollChangedListener);
            f82 f82Var = this.f;
            WeakReference weakReference = new WeakReference(onScrollChangedListener);
            f82Var.getClass();
            f82Var.c = weakReference;
            f82 f82Var2 = this.f;
            WeakReference weakReference2 = new WeakReference(viewTreeObserver);
            f82Var2.getClass();
            f82Var2.b = weakReference2;
        }
    }

    public static final void a(View view, r31 r31Var, String str, WindowManager.LayoutParams layoutParams, int i, at1 at1Var, WindowManager windowManager) {
        view.getClass();
        r31Var.getClass();
        layoutParams.getClass();
        at1Var.getClass();
        windowManager.getClass();
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect) || r31Var.getWindowToken() == null) {
            return;
        }
        if (!vz0.a("1", str) && !vz0.a("2", str)) {
            layoutParams.y = rect.top - i;
        } else {
            layoutParams.y = rect.bottom - i;
        }
        zn.d(at1Var.e, (a20) null, (s20) null, new zs1(windowManager, r31Var, layoutParams, null), 3, (Object) null);
    }
}
