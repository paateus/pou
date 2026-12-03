package ads_mobile_sdk;

import android.app.Activity;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.d94;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ln3;
import defpackage.z94;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bv0 extends j12 {
    public final Gson A;
    public final z94 B;
    public final eo2 C;
    public Point D;
    public Point E;
    public long F;
    public long G;
    public final AtomicBoolean H;
    public final JsonObject g;
    public final o20 h;
    public final o20 i;
    public final rb j;
    public final s02 k;
    public final k32 l;
    public final NativeRequest m;
    public final g83 n;
    public final ks3 o;
    public final d94 p;
    public final defpackage.g44 q;
    public final vf2 r;
    public final fm0 s;
    public final n72 t;
    public final t72 u;
    public final j53 v;
    public final i2 w;
    public final ja1 x;
    public final ex0 y;
    public final s93 z;

    public bv0(JsonObject jsonObject, o20 o20Var, o20 o20Var2, rb rbVar, s02 s02Var, k32 k32Var, NativeRequest nativeRequest, g83 g83Var, ks3 ks3Var, d94 d94Var, defpackage.g44 g44Var, vf2 vf2Var, fm0 fm0Var, d63 d63Var, v3 v3Var, n72 n72Var, t72 t72Var, j53 j53Var, i2 i2Var, ja1 ja1Var, ex0 ex0Var, s93 s93Var, Gson gson, z94 z94Var, eo2 eo2Var) {
        jsonObject.getClass();
        o20Var.getClass();
        o20Var2.getClass();
        rbVar.getClass();
        s02Var.getClass();
        k32Var.getClass();
        nativeRequest.getClass();
        g83Var.getClass();
        ks3Var.getClass();
        d94Var.getClass();
        g44Var.getClass();
        vf2Var.getClass();
        fm0Var.getClass();
        d63Var.getClass();
        v3Var.getClass();
        n72Var.getClass();
        t72Var.getClass();
        j53Var.getClass();
        i2Var.getClass();
        ja1Var.getClass();
        ex0Var.getClass();
        s93Var.getClass();
        gson.getClass();
        z94Var.getClass();
        eo2Var.getClass();
        this.g = jsonObject;
        this.h = o20Var;
        this.i = o20Var2;
        this.j = rbVar;
        this.k = s02Var;
        this.l = k32Var;
        this.m = nativeRequest;
        this.n = g83Var;
        this.o = ks3Var;
        this.p = d94Var;
        this.q = g44Var;
        this.r = vf2Var;
        this.s = fm0Var;
        this.t = n72Var;
        this.u = t72Var;
        this.v = j53Var;
        this.w = i2Var;
        this.x = ja1Var;
        this.y = ex0Var;
        this.z = s93Var;
        this.A = gson;
        this.B = z94Var;
        this.C = eo2Var;
        this.D = new Point();
        this.E = new Point();
        new AtomicBoolean(false);
        this.H = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(bv0 bv0Var, defpackage.m14 m14Var, r10 r10Var) {
        zu0 zu0Var;
        FrameLayout frameLayoutD;
        AtomicBoolean atomicBoolean;
        bv0Var.getClass();
        if (r10Var instanceof zu0) {
            zu0Var = (zu0) r10Var;
            int i = zu0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                zu0Var.e = i - Integer.MIN_VALUE;
            } else {
                zu0Var = new zu0(bv0Var, r10Var);
            }
        }
        Object objA = zu0Var.c;
        Object objF = xz0.f();
        int i2 = zu0Var.e;
        Boolean boolA = null;
        if (i2 == 0) {
            n32.b(objA);
            if (bv0Var.v == j53.g) {
                return j03.a;
            }
            ds1 ds1Var = ds1.a;
            JsonObject jsonObjectA = ds1.a(bv0Var.g, "overlay", (JsonObject) null);
            if (jsonObjectA == null || jsonObjectA.isEmpty()) {
                return j03.a;
            }
            r31 r31Var = (r31) bv0Var.d.get();
            if (r31Var != null && (atomicBoolean = r31Var.k) != null) {
                boolA = fn.a(atomicBoolean.get());
            }
            if (r31Var != null && vz0.a(boolA, fn.a(false))) {
                return j03.a;
            }
            if (r31Var != null && vz0.a(boolA, fn.a(true)) && (frameLayoutD = ((p32) m14Var).d()) != null) {
                frameLayoutD.removeView(r31Var);
            }
            n72 n72Var = bv0Var.t;
            zu0Var.a = bv0Var;
            zu0Var.b = m14Var;
            zu0Var.e = 1;
            n72Var.getClass();
            objA = n72.a(n72Var, zu0Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m14Var = zu0Var.b;
            bv0Var = zu0Var.a;
            n32.b(objA);
        }
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            return j03.a;
        }
        ja4Var.getClass();
        r31 r31Var2 = (r31) ((q01) ja4Var).b;
        WeakReference weakReference = new WeakReference(r31Var2);
        bv0Var.getClass();
        bv0Var.d = weakReference;
        FrameLayout frameLayoutD2 = ((p32) m14Var).d();
        if (frameLayoutD2 != null) {
            frameLayoutD2.addView(r31Var2);
        }
        return j03.a;
    }

    @Override // ads_mobile_sdk.j12
    public final void a(View view, int i) {
        boolean z = this.m.e() != null;
        ds1 ds1Var = ds1.a;
        boolean zA = ds1.a(this.g, "allow_sdk_custom_click_gesture", false);
        JsonElement jsonElement = null;
        if (!zA) {
            if (z || !j()) {
                f01.c("Custom click reporting failed. Ad unit id is not in the allow list.", null);
                return;
            } else if (!this.H.get()) {
                f01.c("Custom click reporting failed. enableCustomClickGesture is not set.", null);
                return;
            }
        }
        defpackage.m14 m14Var = (defpackage.m14) this.c.get();
        if (m14Var == null) {
            f01.a("Ad should be associated with an ad view before calling performClickForCustomGesture()", null, null, 6);
            return;
        }
        g83 g83Var = this.n;
        ks3 ks3Var = this.o;
        k32 k32Var = this.l;
        p32 p32Var = (p32) m14Var;
        FrameLayout frameLayoutC = p32Var.c();
        Map mapB = p32Var.b();
        ImageView.ScaleType scaleTypeE = p32Var.e();
        if (scaleTypeE == null) {
            scaleTypeE = ImageView.ScaleType.CENTER_INSIDE;
        }
        g32 g32VarA = ln3.a(g83Var, ks3Var, k32Var, frameLayoutC, mapB, scaleTypeE);
        String strA = a(view, p32Var.b());
        JsonObject jsonObjectA = this.l.a(strA, this.E, this.D);
        if (zA) {
            JsonObject jsonObject = this.g;
            k32 k32Var2 = this.l;
            Point point = this.E;
            Point point2 = this.D;
            k32Var2.getClass();
            try {
                JsonObject jsonObject2 = new JsonObject();
                if (point != null) {
                    jsonObject2.z("x", Integer.valueOf(point.x));
                    jsonObject2.z("y", Integer.valueOf(point.y));
                }
                JsonObject jsonObject3 = new JsonObject();
                if (point2 != null) {
                    jsonObject3.z("x", Integer.valueOf(point2.x));
                    jsonObject3.z("y", Integer.valueOf(point2.y));
                }
                JsonElement jsonObject4 = new JsonObject();
                jsonObject4.x("start_point", jsonObject2);
                jsonObject4.x("end_point", jsonObject3);
                jsonObject4.z("duration_ms", Integer.valueOf(i));
                jsonElement = jsonObject4;
            } catch (Exception e) {
                f01.a("Error occurred while grabbing custom click gesture signals.", e);
            }
            jsonObject.x("custom_click_gesture_signal", jsonElement);
        }
        a(this, p32Var.c(), g32VarA, strA, jsonObjectA, true, 16);
    }

    @Override // ads_mobile_sdk.j12
    public final void c() {
        defpackage.m14 m14Var = (defpackage.m14) this.c.get();
        if (m14Var == null) {
            f01.a("Ad should be associated with an ad view before click happens.", null, null, 6);
            return;
        }
        g83 g83Var = this.n;
        ks3 ks3Var = this.o;
        k32 k32Var = this.l;
        p32 p32Var = (p32) m14Var;
        FrameLayout frameLayoutC = p32Var.c();
        Map mapB = p32Var.b();
        ImageView.ScaleType scaleTypeE = p32Var.e();
        if (scaleTypeE == null) {
            scaleTypeE = ImageView.ScaleType.CENTER_INSIDE;
        }
        g32 g32VarA = ln3.a(g83Var, ks3Var, k32Var, frameLayoutC, mapB, scaleTypeE);
        String strA = a((View) this.f.get(), p32Var.b());
        a(this, p32Var.c(), g32VarA, strA, this.l.a(strA, this.E, this.D), false, 48);
    }

    @Override // ads_mobile_sdk.j12
    public final boolean d() {
        if (e() == 0) {
            return true;
        }
        return this.m.n();
    }

    @Override // ads_mobile_sdk.j12
    public final int e() {
        NativeAd.SwipeGestureDirection swipeGestureDirectionE = this.m.e();
        if (swipeGestureDirectionE != null) {
            return swipeGestureDirectionE.d();
        }
        return 0;
    }

    public final boolean j() {
        ds1 ds1Var = ds1.a;
        return ds1.a(this.g, "allow_custom_click_gesture", false);
    }

    @Override // ads_mobile_sdk.j12
    public final boolean k() {
        return (this.k.p.isEmpty() || this.k.q == null) ? false : true;
    }

    @Override // ads_mobile_sdk.j12
    public final void b(FrameLayout frameLayout, ImageView.ScaleType scaleType, Map map) {
        frameLayout.getClass();
        map.getClass();
        scaleType.getClass();
        g32 g32VarA = ln3.a(this.n, this.o, this.l, frameLayout, map, scaleType);
        String strA = a(frameLayout);
        if (this.w.r0) {
            InitializationConfig initializationConfigA = this.x.a();
            z = !(initializationConfigA != null ? initializationConfigA.f() : false);
        }
        zn.d(this.h, (a20) null, (s20) null, new tu0(this, g32VarA, null, strA, z, null), 3, (Object) null);
    }

    @Override // ads_mobile_sdk.j12
    public final JsonObject b(FrameLayout frameLayout, ImageView.ScaleType scaleType, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        scaleType.getClass();
        JsonObject jsonObject = new JsonObject();
        jsonObject.x("nas", a(frameLayout, scaleType, linkedHashMap));
        if (this.H.get() && j()) {
            jsonObject.y("custom_click_gesture_eligible", Boolean.TRUE);
        }
        return jsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(bv0 bv0Var, defpackage.m14 m14Var, r10 r10Var) {
        yu0 yu0Var;
        WindowManager windowManager;
        bv0Var.getClass();
        if (r10Var instanceof yu0) {
            yu0Var = (yu0) r10Var;
            int i = yu0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                yu0Var.e = i - Integer.MIN_VALUE;
            } else {
                yu0Var = new yu0(bv0Var, r10Var);
            }
        }
        Object objA = yu0Var.c;
        Object objF = xz0.f();
        int i2 = yu0Var.e;
        if (i2 == 0) {
            n32.b(objA);
            if (bv0Var.w.r0) {
                InitializationConfig initializationConfigA = bv0Var.x.a();
                if (!(initializationConfigA != null ? initializationConfigA.f() : false)) {
                    FrameLayout frameLayoutC = ((p32) m14Var).c();
                    Object context = frameLayoutC != null ? frameLayoutC.getContext() : null;
                    Activity activity = context instanceof Activity ? (Activity) context : null;
                    if (activity == null) {
                        return j03.a;
                    }
                    windowManager = (WindowManager) activity.getSystemService(WindowManager.class);
                    t72 t72Var = bv0Var.u;
                    yu0Var.a = bv0Var;
                    yu0Var.b = windowManager;
                    yu0Var.e = 1;
                    t72Var.getClass();
                    objA = t72.a(t72Var, yu0Var);
                    if (objA == objF) {
                        return objF;
                    }
                }
            }
            return j03.a;
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        WindowManager windowManager2 = yu0Var.b;
        bv0 bv0Var2 = yu0Var.a;
        n32.b(objA);
        windowManager = windowManager2;
        bv0Var = bv0Var2;
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            return j03.a;
        }
        ja4Var.getClass();
        r31 r31Var = (r31) ((q01) ja4Var).b;
        k32 k32Var = bv0Var.l;
        k32Var.getClass();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        ex0 ex0Var = k32Var.b;
        layoutParams.flags = ((Number) ex0Var.a("gads:policy_validator_layoutparam:flags", defpackage.hh3.a(ex0Var, "gads:policy_validator_layoutparam:flags", "key", 808), yr.f)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        windowManager.addView(r31Var, layoutParams);
        bv0Var.e = new WeakReference(r31Var);
        return j03.a;
    }

    @Override // ads_mobile_sdk.j12
    public final void a(String str) {
        str.getClass();
        a(this, null, null, str, null, false, 48);
    }

    @Override // ads_mobile_sdk.j12
    public final void a(View view, FrameLayout frameLayout, LinkedHashMap linkedHashMap, ImageView.ScaleType scaleType) {
        view.getClass();
        linkedHashMap.getClass();
        scaleType.getClass();
        zn.d(this.h, (a20) null, (s20) null, new pu0(this, null), 3, (Object) null);
        g32 g32VarA = ln3.a(this.n, this.o, this.l, frameLayout, linkedHashMap, scaleType);
        String strA = a(view, linkedHashMap);
        a(this, frameLayout, g32VarA, strA, this.l.a(strA, this.E, this.D), false, 48);
    }

    public static void a(bv0 bv0Var, FrameLayout frameLayout, g32 g32Var, String str, JsonObject jsonObject, boolean z, int i) {
        if ((i & 32) != 0) {
            z = false;
        }
        zn.d(bv0Var.h, (a20) null, (s20) null, new qu0(bv0Var, g32Var, jsonObject, null, str, frameLayout, z, null), 3, (Object) null);
    }

    @Override // ads_mobile_sdk.j12
    public final void a(FrameLayout frameLayout, ImageView.ScaleType scaleType, Map map) {
        frameLayout.getClass();
        map.getClass();
        scaleType.getClass();
        zn.d(this.h, (a20) null, (s20) null, new ru0(this, null), 3, (Object) null);
        g32 g32VarA = ln3.a(this.n, this.o, this.l, frameLayout, map, scaleType);
        String strA = a(frameLayout);
        if (this.w.r0) {
            InitializationConfig initializationConfigA = this.x.a();
            z = !(initializationConfigA != null ? initializationConfigA.f() : false);
        }
        zn.d(this.h, (a20) null, (s20) null, new su0(this, g32VarA, null, strA, z, null), 3, (Object) null);
    }

    public final String a(FrameLayout frameLayout) {
        g83 g83Var = this.n;
        s11 s11Var = s11.CUI_NAME_VIEW_SIGNALS;
        ks3 ks3Var = this.o;
        List listL = tv.l();
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                String strA = this.j.a(frameLayout);
                fu.a(tu2VarA, (Throwable) null);
                return strA;
            } catch (Throwable th) {
                try {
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
                } finally {
                }
            }
        } else {
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                String strA2 = this.j.a(frameLayout);
                fu.a(rr3VarA, (Throwable) null);
                return strA2;
            } catch (Throwable th2) {
                try {
                    rr3VarA.b(th2);
                    if (!(th2 instanceof la4)) {
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            rr3VarA.a(th2);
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
                } finally {
                }
            }
        }
    }

    public final String a(View view, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (vz0.a(view, (View) ((WeakReference) entry.getValue()).get())) {
                return str;
            }
        }
        q02 q02Var = this.k.b;
        if (q02Var != null && defpackage.s24.a[q02Var.ordinal()] == 1) {
            return "3099";
        }
        return null;
    }

    @Override // ads_mobile_sdk.j12
    public final JsonObject a(FrameLayout frameLayout, ImageView.ScaleType scaleType, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        scaleType.getClass();
        g32 g32VarA = ln3.a(this.n, this.o, this.l, frameLayout, linkedHashMap, scaleType);
        JsonObject jsonObject = new JsonObject();
        jsonObject.x("asset_view_signal", g32VarA.a);
        jsonObject.x("ad_view_signal", g32VarA.b);
        jsonObject.x("scroll_view_signal", g32VarA.c);
        jsonObject.x("lock_screen_signal", g32VarA.d);
        return jsonObject;
    }

    @Override // ads_mobile_sdk.j12
    public final void a() {
    }

    @Override // ads_mobile_sdk.j12
    public final void a(FrameLayout frameLayout, MotionEvent motionEvent) {
        motionEvent.getClass();
        this.l.getClass();
        motionEvent.getClass();
        int[] iArr = new int[2];
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(iArr);
        }
        this.D = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
        this.p.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.G = jCurrentTimeMillis;
        if (motionEvent.getAction() == 0) {
            this.F = jCurrentTimeMillis;
            this.E = this.D;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        Point point = this.D;
        motionEventObtain.setLocation(point.x, point.y);
        rb rbVar = this.j;
        rbVar.getClass();
        rbVar.g().a(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // ads_mobile_sdk.j12
    public final void a(WeakReference weakReference, FrameLayout frameLayout, LinkedHashMap linkedHashMap, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        weakReference.getClass();
        linkedHashMap.getClass();
        onTouchListener.getClass();
        onClickListener.getClass();
        weakReference.getClass();
        this.c = weakReference;
        this.D = new Point();
        this.E = new Point();
        if (frameLayout != null) {
            zn.d(this.i, (a20) null, (s20) null, new av0(this, frameLayout, weakReference, null), 3, (Object) null);
        }
        if (frameLayout != null) {
            frameLayout.setOnTouchListener(onTouchListener);
            frameLayout.setClickable(true);
            frameLayout.setOnClickListener(onClickListener);
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (view != null) {
                view.setOnTouchListener(onTouchListener);
                view.setClickable(true);
                view.setOnClickListener(onClickListener);
            }
        }
    }

    @Override // ads_mobile_sdk.j12
    public final void a(FrameLayout frameLayout, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        this.c = new WeakReference(null);
        this.d = new WeakReference(null);
        this.D = new Point();
        this.E = new Point();
    }
}
