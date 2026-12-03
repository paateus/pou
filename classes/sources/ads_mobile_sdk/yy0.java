package ads_mobile_sdk;

import ads_mobile_sdk.yy0;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.textclassifier.TextClassifier;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.R;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.common.base.Splitter;
import com.google.gson.JsonObject;
import defpackage.e83;
import defpackage.ix3;
import defpackage.me3;
import defpackage.ng1;
import defpackage.z94;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class yy0 extends defpackage.hm1 implements defpackage.vp3, me3 {
    public static final /* synthetic */ v61[] E = {sv3.a(yy0.class, "hasContentViewBeenSet", "getHasContentViewBeenSet()Z", 0)};
    public final ng1 A;
    public boolean B;
    public b21 C;
    public boolean D;
    public final Context a;
    public final o20 b;
    public final a20 c;
    public final o20 d;
    public final ex0 e;
    public final z94 f;
    public final String g;
    public final o21 h;
    public final ix3 i;
    public final Optional j;
    public b21 k;
    public final tn3 l;
    public final AtomicBoolean m;
    public final AtomicBoolean n;
    public ky o;
    public ComponentActivity p;
    public RelativeLayout q;
    public View r;
    public dy s;
    public Toolbar t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final yy y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy0(Context context, o20 o20Var, a20 a20Var, o20 o20Var2, a20 a20Var2, ex0 ex0Var, z94 z94Var, String str, o21 o21Var, ix3 ix3Var, Optional optional) {
        super(true);
        context.getClass();
        o20Var.getClass();
        a20Var.getClass();
        o20Var2.getClass();
        a20Var2.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        str.getClass();
        o21Var.getClass();
        ix3Var.getClass();
        optional.getClass();
        this.a = context;
        this.b = o20Var;
        this.c = a20Var;
        this.d = o20Var2;
        this.e = ex0Var;
        this.f = z94Var;
        this.g = str;
        this.h = o21Var;
        this.i = ix3Var;
        this.j = optional;
        this.l = new tn3(Boolean.FALSE);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.y = yy.d;
        this.A = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x014a, code lost:
    
        if (zn.g(r0, r6, r2) != r3) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[PHI: r0 r4
      0x0052: PHI (r0v7 ng1) = (r0v6 ng1), (r0v26 ng1) binds: [B:60:0x0108, B:22:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r4v7 ads_mobile_sdk.yy0) = (r4v6 ads_mobile_sdk.yy0), (r4v9 ads_mobile_sdk.yy0) binds: [B:60:0x0108, B:22:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0135 A[Catch: all -> 0x0132, TRY_LEAVE, TryCatch #1 {all -> 0x0132, blocks: (B:62:0x010b, B:64:0x010f, B:66:0x0113, B:69:0x0135), top: B:80:0x010b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(yy0 yy0Var, r10 r10Var) {
        ey0 ey0Var;
        RelativeLayout relativeLayout;
        dy dyVar;
        ex0 ex0Var;
        RelativeLayout relativeLayout2;
        yy0 yy0Var2;
        ng1 ng1Var;
        ng1 ng1Var2;
        ng1 ng1Var3;
        yy0 yy0Var3 = yy0Var;
        if (r10Var instanceof ey0) {
            ey0Var = (ey0) r10Var;
            int i = ey0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ey0Var.e = i - Integer.MIN_VALUE;
            } else {
                ey0Var = new ey0(yy0Var3, r10Var);
            }
        }
        Object obj = ey0Var.c;
        Object objF = xz0.f();
        int i2 = ey0Var.e;
        if (i2 == 0) {
            n32.b(obj);
            if (yy0Var3.n.getAndSet(true)) {
                return fn.a(false);
            }
            b21 b21Var = yy0Var3.k;
            if (b21Var != null) {
                a.a(b21Var, (CancellationException) null, 1, (Object) null);
            }
            ((mo) yy0Var3.i).a.set(true);
            ComponentActivity componentActivity = yy0Var3.p;
            if (componentActivity != null) {
                a20 a20Var = yy0Var3.c;
                fy0 fy0Var = new fy0(componentActivity, null);
                ey0Var.a = yy0Var3;
                ey0Var.e = 1;
                if (zn.g(a20Var, fy0Var, ey0Var) != objF) {
                }
                return objF;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    yy0Var3 = (yy0) ey0Var.a;
                    n32.b(obj);
                    relativeLayout = yy0Var3.q;
                    if (relativeLayout != null) {
                        relativeLayout.removeView(yy0Var3.g());
                    }
                    dyVar = yy0Var3.s;
                    if (dyVar != null && (relativeLayout2 = yy0Var3.q) != null) {
                        relativeLayout2.removeView(dyVar);
                    }
                    yy0Var3.s = null;
                    ex0Var = yy0Var3.e;
                    ex0Var.getClass();
                    if (((Boolean) ex0Var.a("gad:interstitial_notify_publisher_without_delay", Boolean.FALSE, yr.b)).booleanValue()) {
                        ey0Var.a = yy0Var3;
                        ey0Var.e = 3;
                        if (yy0Var3.d(ey0Var) != objF) {
                        }
                        return objF;
                    }
                    yy0Var2 = yy0Var3;
                    ng1Var = yy0Var2.A;
                    ey0Var.a = yy0Var2;
                    ey0Var.b = ng1Var;
                    ey0Var.e = 4;
                    if (ng1Var.c(null, ey0Var) != objF) {
                    }
                    return objF;
                }
                if (i2 == 3) {
                    yy0Var3 = (yy0) ey0Var.a;
                    n32.b(obj);
                    yy0Var2 = yy0Var3;
                    ng1Var = yy0Var2.A;
                    ey0Var.a = yy0Var2;
                    ey0Var.b = ng1Var;
                    ey0Var.e = 4;
                    if (ng1Var.c(null, ey0Var) != objF) {
                        ng1Var2 = ng1Var;
                        if (yy0Var2.B) {
                            a20 coroutineContext = yy0Var2.d.getCoroutineContext();
                            hy0 hy0Var = new hy0(yy0Var2, null);
                            ey0Var.a = ng1Var2;
                            ey0Var.b = null;
                            ey0Var.e = 5;
                        }
                        j03 j03Var = j03.a;
                        ng1Var3.b(null);
                        return fn.a(true);
                    }
                    return objF;
                }
                if (i2 != 4) {
                    if (i2 != 5) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1Var3 = (ng1) ey0Var.a;
                    try {
                        n32.b(obj);
                        j03 j03Var2 = j03.a;
                        ng1Var3.b(null);
                        return fn.a(true);
                    } catch (Throwable th) {
                        th = th;
                        ng1Var3.b(null);
                        throw th;
                    }
                }
                ng1Var = ey0Var.b;
                yy0Var2 = (yy0) ey0Var.a;
                n32.b(obj);
                ng1Var2 = ng1Var;
                try {
                    if (yy0Var2.B || yy0Var2.D) {
                        a20 coroutineContext2 = yy0Var2.d.getCoroutineContext();
                        hy0 hy0Var2 = new hy0(yy0Var2, null);
                        ey0Var.a = ng1Var2;
                        ey0Var.b = null;
                        ey0Var.e = 5;
                    } else {
                        o20 o20Var = yy0Var2.d;
                        gy0 gy0Var = new gy0(yy0Var2, null);
                        sb0 sb0Var = sb0.a;
                        o20Var.getClass();
                        sb0Var.getClass();
                        yy0Var2.C = zn.d(o20Var, sb0Var, (s20) null, new ws3(gy0Var, null), 2, (Object) null);
                    }
                    ng1Var3 = ng1Var2;
                    j03 j03Var22 = j03.a;
                    ng1Var3.b(null);
                    return fn.a(true);
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var3 = ng1Var2;
                    ng1Var3.b(null);
                    throw th;
                }
            }
            yy0Var3 = (yy0) ey0Var.a;
            n32.b(obj);
        }
        yy0Var3.p = null;
        ey0Var.a = yy0Var3;
        ey0Var.e = 2;
        Object objA = yy0Var3.a(yy0Var3.j(), (r10) ey0Var);
        if (objA != xz0.f()) {
            objA = j03.a;
        }
        if (objA != objF) {
            relativeLayout = yy0Var3.q;
            if (relativeLayout != null) {
            }
            dyVar = yy0Var3.s;
            if (dyVar != null) {
                relativeLayout2.removeView(dyVar);
            }
            yy0Var3.s = null;
            ex0Var = yy0Var3.e;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gad:interstitial_notify_publisher_without_delay", Boolean.FALSE, yr.b)).booleanValue()) {
            }
            yy0Var2 = yy0Var3;
            ng1Var = yy0Var2.A;
            ey0Var.a = yy0Var2;
            ey0Var.b = ng1Var;
            ey0Var.e = 4;
            if (ng1Var.c(null, ey0Var) != objF) {
            }
        }
        return objF;
    }

    public static final void d(nm0 nm0Var, Object obj) {
        nm0Var.getClass();
        nm0Var.invoke(obj);
    }

    public static final void f(nm0 nm0Var, Object obj) {
        nm0Var.getClass();
        nm0Var.invoke(obj);
    }

    public static final void h(nm0 nm0Var, Object obj) {
        nm0Var.getClass();
        nm0Var.invoke(obj);
    }

    public abstract void a(int i);

    public final RelativeLayout b(ComponentActivity componentActivity) {
        Window window;
        p();
        if (i()) {
            j().setLayerType(1, null);
        } else {
            Window window2 = componentActivity.getWindow();
            if (window2 != null) {
                window2.setFlags(16777216, 16777216);
            }
        }
        RelativeLayout relativeLayout = new RelativeLayout(componentActivity);
        relativeLayout.setId(View.generateViewId());
        relativeLayout.setBackgroundColor(this.w ? 0 : -16777216);
        this.q = relativeLayout;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            ex0 ex0Var = this.e;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:enable_blur_transparent_background", Boolean.TRUE, yr.b)).booleanValue() && (window = componentActivity.getWindow()) != null) {
                window.setBackgroundBlurRadius(this.z);
            }
        }
        if (this.x) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(j(), false);
            ex0 ex0Var2 = this.e;
            ex0Var2.getClass();
            Boolean bool = Boolean.FALSE;
            ir irVar = yr.b;
            if (((Boolean) ex0Var2.a("gads:custom_webview_disable_text_classifier:enabled", bool, irVar)).booleanValue() && i >= 27) {
                j().setTextClassifier(TextClassifier.NO_OP);
            }
            ex0 ex0Var3 = this.e;
            ex0Var3.getClass();
            if (((Boolean) ex0Var3.a("gads:custom_webview_disable_downloads:enabled", bool, irVar)).booleanValue()) {
                j().setDownloadListener(new DownloadListener() { // from class: af4
                    @Override // android.webkit.DownloadListener
                    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                        yy0.a(str, str2, str3, str4, j);
                    }
                });
            }
            if (i >= 28) {
                componentActivity.setShowWhenLocked(true);
            } else {
                componentActivity.getWindow().addFlags(524288);
            }
            this.t = a(relativeLayout);
        } else {
            relativeLayout.addView(g(), -1, -1);
            ex0 ex0Var4 = this.e;
            int iIntValue = ((Number) ex0Var4.a("gad:interstitial:close_button_padding_dip", defpackage.hh3.a(ex0Var4, "gad:interstitial:close_button_padding_dip", "key", 20), yr.f)).intValue();
            ex0 ex0Var5 = this.e;
            ex0Var5.getClass();
            boolean zBooleanValue = ((Boolean) ex0Var5.a("gads:force_top_right_close_button:enabled", Boolean.TRUE, yr.b)).booleanValue();
            ey eyVar = new ey(zBooleanValue ? iIntValue : 0, zBooleanValue ? 0 : iIntValue, iIntValue);
            ex0 ex0Var6 = this.e;
            ex0Var6.getClass();
            dy dyVar = new dy(componentActivity, (String) ex0Var6.a("gads:close_button_asset_name", "white", yr.o), eyVar);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(10);
            if (zBooleanValue) {
                layoutParams.addRule(11);
            } else {
                layoutParams.addRule(9);
            }
            this.s = dyVar;
            dyVar.a = new cy0(this);
            if ((!this.u || h()) && !f()) {
                dy dyVar2 = this.s;
                if (dyVar2 != null) {
                    dyVar2.setVisibility(0);
                }
                this.u = false;
            } else {
                dy dyVar3 = this.s;
                if (dyVar3 != null) {
                    dyVar3.setVisibility(8);
                }
                this.u = true;
            }
            RelativeLayout relativeLayout2 = this.q;
            if (relativeLayout2 != null) {
                relativeLayout2.addView(dyVar, layoutParams);
            }
            a(dyVar);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(10);
        layoutParams2.addRule(9);
        componentActivity.setContentView(relativeLayout, layoutParams2);
        if (k() == yy.d) {
            zn.f((a20) null, new dy0(this, null), 1, (Object) null);
        }
        return relativeLayout;
    }

    public abstract Object b(r10 r10Var);

    @Override // defpackage.vp3
    public final void c() {
        Optional optional = this.j;
        final ry0 ry0Var = ry0.a;
        optional.ifPresent(new Consumer() { // from class: gf4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                yy0.d(ry0Var, obj);
            }
        });
    }

    @Override // defpackage.vp3
    public final void e() {
        this.l.setValue(this, E[0], Boolean.TRUE);
    }

    public final View g() {
        View view = this.r;
        if (view != null) {
            return view;
        }
        vz0.l("contentView");
        return null;
    }

    @Override // defpackage.hm1
    public final void handleOnBackPressed() {
        OnBackPressedDispatcher onBackPressedDispatcher;
        if (j().canGoBack()) {
            j().goBack();
            return;
        }
        if (!((mo) this.i).a.get() && !j().k.get()) {
            o20 o20Var = this.b;
            jy0 jy0Var = new jy0(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(jy0Var, null), 2, (Object) null);
            return;
        }
        this.o = ky.a;
        setEnabled(false);
        ComponentActivity componentActivity = this.p;
        if (componentActivity == null || (onBackPressedDispatcher = componentActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.l();
    }

    public boolean i() {
        return false;
    }

    public abstract r31 j();

    public yy k() {
        return this.y;
    }

    public abstract int l();

    public final void m() {
        o20 o20Var = this.d;
        my0 my0Var = new my0(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        this.k = zn.d(o20Var, sb0Var, (s20) null, new ws3(my0Var, null), 2, (Object) null);
    }

    public final void n() {
        this.v = true;
    }

    public final void o() {
        ComponentActivity componentActivity = this.p;
        if (componentActivity == null || !componentActivity.isFinishing() || this.n.get()) {
            return;
        }
        o20 o20Var = this.b;
        wy0 wy0Var = new wy0(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(wy0Var, null), 2, (Object) null);
    }

    @Override // defpackage.vp3
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
    }

    @Override // defpackage.vp3
    public final void onDestroy() {
        o();
        Optional optional = this.j;
        final py0 py0Var = py0.a;
        optional.ifPresent(new Consumer() { // from class: ff4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                yy0.b(py0Var, obj);
            }
        });
    }

    @Override // defpackage.vp3
    public final void onPause() {
        o();
        Optional optional = this.j;
        final qy0 qy0Var = qy0.a;
        optional.ifPresent(new Consumer() { // from class: cf4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                yy0.c(qy0Var, obj);
            }
        });
    }

    @Override // defpackage.vp3
    public final void onResume() {
        ComponentActivity componentActivity;
        Window window;
        ComponentActivity componentActivity2 = this.p;
        if (componentActivity2 != null && !componentActivity2.isInMultiWindowMode() && (componentActivity = this.p) != null && (window = componentActivity.getWindow()) != null) {
            defpackage.b93 b93VarA = defpackage.z73.a(window, window.getDecorView());
            b93VarA.getClass();
            if (this.v) {
                b93VarA.b(2);
            }
            b93VarA.a(this.v ? e83.l.e() : e83.l.d());
        }
        if (!j().k.get()) {
            j().onResume();
        }
        Optional optional = this.j;
        final sy0 sy0Var = sy0.a;
        optional.ifPresent(new Consumer() { // from class: ye4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                yy0.e(sy0Var, obj);
            }
        });
    }

    public void onStop() {
        if (!j().k.get()) {
            j().onPause();
        }
        o();
        Optional optional = this.j;
        final uy0 uy0Var = uy0.a;
        optional.ifPresent(new Consumer() { // from class: ze4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                yy0.g(uy0Var, obj);
            }
        });
    }

    public final void p() {
        try {
            ComponentActivity componentActivity = this.p;
            if (componentActivity == null) {
                return;
            }
            componentActivity.setRequestedOrientation(l());
        } catch (IllegalStateException e) {
            Splitter splitter = f01.a;
            f01.c("Unable to update orientation: " + e, null);
        }
    }

    public j03 d(r10 r10Var) {
        return j03.a;
    }

    public boolean f() {
        return false;
    }

    public boolean h() {
        return false;
    }

    public static final void g(nm0 nm0Var, Object obj) {
        nm0Var.getClass();
        nm0Var.invoke(obj);
    }

    public static final void c(nm0 nm0Var, Object obj) {
        nm0Var.getClass();
        nm0Var.invoke(obj);
    }

    public static final void e(nm0 nm0Var, Object obj) {
        nm0Var.getClass();
        nm0Var.invoke(obj);
    }

    public Object c(r10 r10Var) {
        return a(this, r10Var);
    }

    public Object e(r10 r10Var) {
        return j03.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ yy0(Context context, o20 o20Var, a20 a20Var, o20 o20Var2, a20 a20Var2, ex0 ex0Var, z94 z94Var, String str, o21 o21Var, ix3 ix3Var) {
        Optional optionalEmpty = Optional.empty();
        optionalEmpty.getClass();
        this(context, o20Var, a20Var, o20Var2, a20Var2, ex0Var, z94Var, str, o21Var, ix3Var, optionalEmpty);
    }

    public static final void a(String str, String str2, String str3, String str4, long j) {
    }

    public void a(ky kyVar) {
        kyVar.getClass();
        this.o = kyVar;
        ComponentActivity componentActivity = this.p;
        if (componentActivity != null) {
            componentActivity.finish();
        }
    }

    public Toolbar a(RelativeLayout relativeLayout) {
        relativeLayout.getClass();
        return a(relativeLayout, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
    }

    public final Toolbar a(RelativeLayout relativeLayout, String str) {
        relativeLayout.getClass();
        Toolbar toolbar = new Toolbar(this.p);
        toolbar.setId(View.generateViewId());
        g().setId(View.generateViewId());
        toolbar.setBackgroundColor(-12303292);
        toolbar.setTitleMarginStart(0);
        toolbar.setSubtitle(str);
        toolbar.setVisibility(0);
        toolbar.setContentDescription("gma_custom_webview_toolbar");
        try {
            toolbar.setNavigationIcon(this.a.getResources().getDrawable(R.drawable.c, null));
        } catch (Resources.NotFoundException e) {
            f01.a("Error obtaining close icon.", e, null, 4);
        } catch (NullPointerException e2) {
            f01.a("Error obtaining close icon.", e2, null, 4);
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: bf4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yy0.a(this.a, view);
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        relativeLayout.addView(toolbar, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(3, toolbar.getId());
        layoutParams2.addRule(12);
        relativeLayout.addView(g(), layoutParams2);
        return toolbar;
    }

    public static final void a(yy0 yy0Var, View view) {
        yy0Var.getClass();
        yy0Var.a(ky.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4 A[PHI: r11 r12
      0x00c4: PHI (r11v4 ads_mobile_sdk.r31) = (r11v3 ads_mobile_sdk.r31), (r11v11 ads_mobile_sdk.r31) binds: [B:39:0x00c1, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x00c4: PHI (r12v4 ads_mobile_sdk.yy0) = (r12v3 ads_mobile_sdk.yy0), (r12v10 ads_mobile_sdk.yy0) binds: [B:39:0x00c1, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, r10 r10Var) {
        iy0 iy0Var;
        int iOrdinal;
        String strValueOf;
        yy0 yy0Var;
        r31 r31Var2;
        mb0 mb0Var;
        Object objA;
        if (r10Var instanceof iy0) {
            iy0Var = (iy0) r10Var;
            int i = iy0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                iy0Var.f = i - Integer.MIN_VALUE;
            } else {
                iy0Var = new iy0(this, r10Var);
            }
        }
        Object obj = iy0Var.d;
        Object objF = xz0.f();
        int i2 = iy0Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ky kyVar = this.o;
            if (kyVar != null) {
                iOrdinal = kyVar.ordinal();
            } else {
                ky kyVar2 = ky.a;
                iOrdinal = 3;
            }
            strValueOf = String.valueOf(iOrdinal);
            JsonObject jsonObject = new JsonObject();
            jsonObject.B("closetype", strValueOf);
            jsonObject.B("version", this.g);
            iy0Var.a = this;
            iy0Var.b = r31Var;
            iy0Var.c = strValueOf;
            iy0Var.f = 1;
            if (r31Var.a(jsonObject, "onhide", iy0Var) != objF) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        n32.b(obj);
                        return obj;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r31Var2 = iy0Var.b;
                yy0Var = iy0Var.a;
                n32.b(obj);
                if (yy0Var.o != ky.a) {
                    iy0Var.a = null;
                    iy0Var.b = null;
                    iy0Var.f = 4;
                    Object objD = r31Var2.d("aebb2", iy0Var);
                    return objD == objF ? objF : objD;
                }
                return j03.a;
            }
            String str = iy0Var.c;
            r31 r31Var3 = iy0Var.b;
            yy0 yy0Var2 = iy0Var.a;
            n32.b(obj);
            strValueOf = str;
            r31Var2 = r31Var3;
            yy0Var = yy0Var2;
            iy0Var.a = yy0Var;
            iy0Var.b = r31Var2;
            iy0Var.c = null;
            iy0Var.f = 3;
            mb0Var = r31Var2.d;
            if (mb0Var == null) {
                objA = mb0Var.a("close_type", strValueOf, true, (r10) iy0Var);
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
            } else {
                objA = null;
            }
            if (objA != objF) {
                if (yy0Var.o != ky.a) {
                }
            }
        }
        String str2 = iy0Var.c;
        r31Var = iy0Var.b;
        yy0 yy0Var3 = iy0Var.a;
        n32.b(obj);
        strValueOf = str2;
        this = yy0Var3;
        iy0Var.a = this;
        iy0Var.b = r31Var;
        iy0Var.c = strValueOf;
        iy0Var.f = 2;
        if (r31Var.d("aeh2", iy0Var) != objF) {
            r31 r31Var4 = r31Var;
            yy0Var = this;
            r31Var2 = r31Var4;
            iy0Var.a = yy0Var;
            iy0Var.b = r31Var2;
            iy0Var.c = null;
            iy0Var.f = 3;
            mb0Var = r31Var2.d;
            if (mb0Var == null) {
            }
            if (objA != objF) {
            }
        }
    }

    public final boolean a(Context context) {
        context.getClass();
        try {
            j().p = this;
            context.getClass();
            context.startActivity(this.h.a(context, this));
            m();
            return true;
        } catch (ActivityNotFoundException e) {
            xs3.a(this.d, new ky0(this, null));
            xs3.a("Exception starting Activity", e, 4);
            ((as3) this.f).a("AdActivityLauncher.show", (Throwable) e);
            return false;
        } catch (SecurityException e2) {
            xs3.a(this.d, new ly0(this, null));
            xs3.a("Exception starting Activity", e2, 4);
            ((as3) this.f).a("AdActivityLauncher.show", (Throwable) e2);
            return false;
        }
    }

    public void a(dy dyVar) {
        dyVar.getClass();
    }

    public static final void b(nm0 nm0Var, Object obj) {
        nm0Var.getClass();
        nm0Var.invoke(obj);
    }

    @Override // defpackage.vp3
    public final void a(ComponentActivity componentActivity) {
        componentActivity.getClass();
        this.p = componentActivity;
        if (this.n.get()) {
            componentActivity.finish();
            return;
        }
        if (!this.m.getAndSet(true)) {
            b21 b21Var = this.k;
            if (b21Var != null) {
                a.a(b21Var, (CancellationException) null, 1, (Object) null);
            }
            componentActivity.getOnBackPressedDispatcher().h(componentActivity, this);
            RelativeLayout relativeLayoutB = b(componentActivity);
            o20 o20Var = this.d;
            ny0 ny0Var = new ny0(this, relativeLayoutB, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(ny0Var, null), 2, (Object) null);
        }
        Optional optional = this.j;
        final oy0 oy0Var = oy0.a;
        optional.ifPresent(new Consumer() { // from class: df4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                yy0.a(oy0Var, obj);
            }
        });
    }

    @Override // defpackage.vp3
    public final void b() {
        Optional optional = this.j;
        final vy0 vy0Var = vy0.a;
        optional.ifPresent(new Consumer() { // from class: ef4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                yy0.h(vy0Var, obj);
            }
        });
    }

    public static final void a(nm0 nm0Var, Object obj) {
        nm0Var.getClass();
        nm0Var.invoke(obj);
    }

    @Override // defpackage.vp3
    public final void a() {
        if (!j().k.get()) {
            j().onResume();
        }
        Optional optional = this.j;
        final ty0 ty0Var = ty0.a;
        optional.ifPresent(new Consumer() { // from class: hf4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                yy0.f(ty0Var, obj);
            }
        });
    }

    public final void a(View view) {
        view.getClass();
        this.r = view;
    }

    public final void a(int i, boolean z) {
        ComponentActivity componentActivity;
        Window window;
        RelativeLayout relativeLayout = this.q;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(z ? 0 : -16777216);
        }
        this.w = z;
        this.z = i;
        if (Build.VERSION.SDK_INT >= 31) {
            ex0 ex0Var = this.e;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:enable_blur_transparent_background", Boolean.TRUE, yr.b)).booleanValue() || (componentActivity = this.p) == null || (window = componentActivity.getWindow()) == null) {
                return;
            }
            window.setBackgroundBlurRadius(i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        if (r6.b((r10) r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002d, B:35:0x0079, B:37:0x007d, B:38:0x0080, B:40:0x0084), top: B:45:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, r10 r10Var) throws Throwable {
        xy0 xy0Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        yy0 yy0Var;
        b21 b21Var;
        if (r10Var instanceof xy0) {
            xy0Var = (xy0) r10Var;
            int i = xy0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                xy0Var.f = i - Integer.MIN_VALUE;
            } else {
                xy0Var = new xy0(this, r10Var);
            }
        }
        Object obj = xy0Var.d;
        Object objF = xz0.f();
        int i2 = xy0Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.A;
                xy0Var.a = this;
                xy0Var.b = ng1Var;
                xy0Var.c = z;
                xy0Var.f = 1;
                if (ng1Var.c(null, xy0Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = xy0Var.b;
                yy0Var = xy0Var.a;
                try {
                    n32.b(obj);
                    b21Var = yy0Var.C;
                    if (b21Var != null) {
                        a.a(b21Var, (CancellationException) null, 1, (Object) null);
                    }
                    yy0Var.C = null;
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            z = xy0Var.c;
            ng1 ng1Var3 = xy0Var.b;
            yy0 yy0Var2 = xy0Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = yy0Var2;
            if (!this.D) {
                this.B = z;
                if (!z) {
                    this.D = true;
                    if (this.C != null) {
                        xy0Var.a = this;
                        xy0Var.b = ng1Var;
                        xy0Var.f = 2;
                    }
                    yy0Var = this;
                    ng1Var2 = ng1Var;
                    b21Var = yy0Var.C;
                    if (b21Var != null) {
                    }
                    yy0Var.C = null;
                    j03 j03Var2 = j03.a;
                    ng1Var2.b(null);
                    return j03Var2;
                }
            }
            ng1Var2 = ng1Var;
            j03 j03Var22 = j03.a;
            ng1Var2.b(null);
            return j03Var22;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    public Object a(FullScreenContentError fullScreenContentError, r10 r10Var) {
        return j03.a;
    }

    public Object a(View view, r10 r10Var) {
        return j03.a;
    }
}
