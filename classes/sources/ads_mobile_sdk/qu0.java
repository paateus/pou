package ads_mobile_sdk;

import android.os.Build;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.nativead.OnCustomClickListener;
import com.google.gson.JsonObject;
import defpackage.ja4;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qu0 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ bv0 d;
    public final /* synthetic */ g32 e;
    public final /* synthetic */ JsonObject f;
    public final /* synthetic */ JsonObject g;
    public final /* synthetic */ String h;
    public final /* synthetic */ View i;
    public final /* synthetic */ boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu0(bv0 bv0Var, g32 g32Var, JsonObject jsonObject, JsonObject jsonObject2, String str, View view, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.d = bv0Var;
        this.e = g32Var;
        this.f = jsonObject;
        this.g = jsonObject2;
        this.h = str;
        this.i = view;
        this.j = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new qu0(this.d, this.e, this.f, this.g, this.h, this.i, this.j, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025e A[Catch: all -> 0x026a, TryCatch #2 {all -> 0x026a, blocks: (B:103:0x0257, B:105:0x025e, B:107:0x0262, B:109:0x0266, B:112:0x026d, B:114:0x0271, B:116:0x0275, B:118:0x0279, B:119:0x027a, B:120:0x027f, B:121:0x0280, B:122:0x0287, B:123:0x0288, B:124:0x028f, B:125:0x0290), top: B:205:0x0257 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0290 A[Catch: all -> 0x026a, TRY_LEAVE, TryCatch #2 {all -> 0x026a, blocks: (B:103:0x0257, B:105:0x025e, B:107:0x0262, B:109:0x0266, B:112:0x026d, B:114:0x0271, B:116:0x0275, B:118:0x0279, B:119:0x027a, B:120:0x027f, B:121:0x0280, B:122:0x0287, B:123:0x0288, B:124:0x028f, B:125:0x0290), top: B:205:0x0257 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c3 A[Catch: all -> 0x001d, TryCatch #14 {all -> 0x001d, blocks: (B:7:0x0016, B:135:0x02bd, B:137:0x02c3, B:138:0x02c8), top: B:227:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02db A[Catch: all -> 0x02e7, TryCatch #0 {all -> 0x02e7, blocks: (B:145:0x02d4, B:147:0x02db, B:149:0x02df, B:151:0x02e3, B:154:0x02ea, B:156:0x02ee, B:158:0x02f2, B:160:0x02f6, B:161:0x02f7, B:162:0x02fc, B:163:0x02fd, B:164:0x0304, B:165:0x0305, B:166:0x030c, B:167:0x030d), top: B:203:0x02d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x030d A[Catch: all -> 0x02e7, TRY_LEAVE, TryCatch #0 {all -> 0x02e7, blocks: (B:145:0x02d4, B:147:0x02db, B:149:0x02df, B:151:0x02e3, B:154:0x02ea, B:156:0x02ee, B:158:0x02f2, B:160:0x02f6, B:161:0x02f7, B:162:0x02fc, B:163:0x02fd, B:164:0x0304, B:165:0x0305, B:166:0x030c, B:167:0x030d), top: B:203:0x02d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0247 A[Catch: all -> 0x0031, TryCatch #6 {all -> 0x0031, blocks: (B:14:0x002a, B:95:0x0241, B:97:0x0247, B:98:0x024c), top: B:211:0x002a }] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v38, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        OnCustomClickListener onCustomClickListener;
        String strA;
        rr3 rr3VarA;
        rr3 rr3Var;
        Object objA;
        rr3 rr3Var2;
        tu2 tu2VarA;
        rr3 rr3Var3;
        Object objA2;
        ?? r2;
        ja4 ja4Var;
        ja4 ja4Var2;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            ex0 ex0Var = this.d.y;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:native_click_protection:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                this.d.z.g.set(true);
            }
            JsonObject jsonObject = new JsonObject();
            bv0 bv0Var = this.d;
            g32 g32Var = this.e;
            JsonObject jsonObject2 = this.f;
            JsonObject jsonObject3 = this.g;
            jsonObject.x("ad", bv0Var.g);
            if (g32Var != null) {
                jsonObject.x("asset_view_signal", g32Var.a);
                jsonObject.x("ad_view_signal", g32Var.b);
                jsonObject.x("scroll_view_signal", g32Var.c);
                jsonObject.x("lock_screen_signal", g32Var.d);
            }
            if (jsonObject2 != null) {
                jsonObject.x("click_signal", jsonObject2);
            }
            fm0 fm0Var = bv0Var.s;
            synchronized (fm0Var) {
                onCustomClickListener = fm0Var.n;
            }
            jsonObject.y("has_custom_click_handler", fn.a(onCustomClickListener != null));
            if (jsonObject3 != null) {
                jsonObject.x("provided_signals", jsonObject3);
            }
            JsonObject jsonObject4 = new JsonObject();
            String str = this.h;
            bv0 bv0Var2 = this.d;
            View view = this.i;
            boolean z = this.j;
            jsonObject4.B("asset_id", str);
            jsonObject4.z("template", fn.c(bv0Var2.k.a));
            jsonObject4.y("view_aware_api_used", fn.a(false));
            jsonObject4.y("custom_mute_requested", fn.a(bv0Var2.m.k()));
            jsonObject4.y("custom_mute_enabled", fn.a(bv0Var2.k()));
            jsonObject4.y("has_custom_click_handler", fn.a(bv0Var2.s.g() != null));
            ds1 ds1Var = ds1.a;
            String strA2 = ds1.a(ds1.a(bv0Var2.g, "tracking_urls_and_actions", new JsonObject()), "click_string", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            g83 g83Var = bv0Var2.n;
            s11 s11Var = s11.CUI_NAME_CLICK_SIGNALS;
            ks3 ks3Var = bv0Var2.o;
            List listL = tv.l();
            if (hs3.b().a == null) {
                tu2 tu2VarA2 = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    strA = bv0Var2.j.a(view, strA2);
                    fu.a(tu2VarA2, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        tu2VarA2.b(th);
                        if (th instanceof la4) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            tu2VarA2.a(th);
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
            } else {
                rr3 rr3VarA2 = hs3.a(s11Var, tv.l(), true);
                try {
                    strA = bv0Var2.j.a(view, strA2);
                    fu.a(rr3VarA2, (Throwable) null);
                } catch (Throwable th2) {
                    try {
                        rr3VarA2.b(th2);
                        if (th2 instanceof la4) {
                            throw th2;
                        }
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            rr3VarA2.a(th2);
                        }
                        if (th2 instanceof dw2) {
                            throw new i21((dw2) th2);
                        }
                        if (th2 instanceof CancellationException) {
                            throw new wz0(th2);
                        }
                        if (th2 instanceof w01) {
                            throw th2;
                        }
                        throw new b01(th2);
                    } finally {
                    }
                }
            }
            if (strA != null) {
                jsonObject4.B("click_signals", strA);
            }
            jsonObject4.y("open_chrome_custom_tab", fn.a(true));
            if (Build.VERSION.SDK_INT >= 30) {
                jsonObject4.y("try_fallback_for_deep_link", fn.a(true));
                jsonObject4.y("in_app_link_handling_for_android_11_enabled", fn.a(true));
            }
            if (bv0Var2.H.get() && bv0Var2.j()) {
                jsonObject4.y("custom_click_gesture_eligible", fn.a(true));
            }
            if (z) {
                jsonObject4.y("is_custom_click_gesture", fn.a(true));
            }
            jsonObject.x("click", jsonObject4);
            JsonObject jsonObject5 = new JsonObject();
            bv0 bv0Var3 = this.d;
            bv0Var3.p.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            jsonObject5.z("time_from_last_touch_down", fn.d(jCurrentTimeMillis - bv0Var3.F));
            jsonObject5.z("time_from_last_touch", fn.d(jCurrentTimeMillis - bv0Var3.G));
            jsonObject.x("touch_signal", jsonObject5);
            bv0 bv0Var4 = this.d;
            g83 g83Var2 = bv0Var4.n;
            s11 s11Var2 = s11.CUI_NAME_NATIVE_AD_HANDLE_CLICK;
            ks3 ks3Var2 = bv0Var4.o;
            List listL2 = tv.l();
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var2, s11Var2, listL2, ks3Var2);
                try {
                    defpackage.g44 g44Var = bv0Var4.q;
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                    this.c = 1;
                    g44Var.getClass();
                    String string = jsonObject.toString();
                    string.getClass();
                    objA2 = g44Var.a("google.afma.nativeAds.handleClick", string, (r10) this);
                    if (objA2 != objF) {
                        rr3Var3 = tu2VarA;
                        r2 = rr3Var3;
                        ja4Var = (ja4) objA2;
                        if (ja4Var instanceof i01) {
                        }
                        j03 j03Var = j03.a;
                        fu.a(rr3Var3, (Throwable) null);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    rr3Var3 = tu2VarA;
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else {
                rr3VarA = hs3.a(s11Var2, tv.l(), true);
                try {
                    defpackage.g44 g44Var2 = bv0Var4.q;
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                    this.c = 2;
                    g44Var2.getClass();
                    String string2 = jsonObject.toString();
                    string2.getClass();
                    objA = g44Var2.a("google.afma.nativeAds.handleClick", string2, (r10) this);
                    if (objA != objF) {
                        rr3Var = rr3VarA;
                        rr3Var2 = rr3Var;
                        ja4Var2 = (ja4) objA;
                        if (ja4Var2 instanceof i01) {
                        }
                        j03 j03Var2 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    rr3Var = rr3VarA;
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
            }
            return objF;
        }
        if (i == 1) {
            rr3Var3 = this.b;
            r2 = this.a;
            try {
                n32.b(obj);
                objA2 = obj;
                r2 = r2;
                ja4Var = (ja4) objA2;
                if (ja4Var instanceof i01) {
                    xs3.a((i01) ja4Var, false);
                }
                j03 j03Var3 = j03.a;
                fu.a(rr3Var3, (Throwable) null);
            } catch (Throwable th5) {
                th = th5;
                tu2VarA = r2;
                try {
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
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
                } finally {
                }
            }
        } else {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = this.b;
            rr3Var2 = this.a;
            try {
                n32.b(obj);
                objA = obj;
                ja4Var2 = (ja4) objA;
                if (ja4Var2 instanceof i01) {
                    xs3.a((i01) ja4Var2, false);
                }
                j03 j03Var22 = j03.a;
                fu.a(rr3Var, (Throwable) null);
            } catch (Throwable th6) {
                th = th6;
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
        return j03.a;
    }
}
