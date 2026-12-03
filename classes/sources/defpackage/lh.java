package defpackage;

import ads_mobile_sdk.fh;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.lifecycle.d;
import com.unity3d.services.core.device.MimeTypes;
import defpackage.ct2;
import defpackage.d32;
import defpackage.d71;
import defpackage.e2;
import defpackage.e83;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class lh extends jh implements e.a, LayoutInflater.Factory2 {
    public static final gm2 h0 = new gm2();
    public static final int[] i0 = {R.attr.windowBackground};
    public static final boolean j0 = !"robolectric".equals(Build.FINGERPRINT);
    public boolean A;
    public ViewGroup B;
    public TextView C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public p[] L;
    public p M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public Configuration R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public m W;
    public m X;
    public boolean Y;
    public int Z;
    public final Runnable a0;
    public boolean b0;
    public Rect c0;
    public Rect d0;
    public mi e0;
    public OnBackInvokedDispatcher f0;
    public OnBackInvokedCallback g0;
    public final Object j;
    public final Context k;
    public Window l;
    public k m;
    public final fh n;
    public ActionBar o;
    public MenuInflater p;
    public CharSequence q;
    public x40 r;
    public f s;
    public q t;
    public e2 u;
    public ActionBarContextView v;
    public PopupWindow w;
    public Runnable x;
    public w33 y;
    public boolean z;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            lh lhVar = lh.this;
            if ((lhVar.Z & 1) != 0) {
                lhVar.f0(0);
            }
            lh lhVar2 = lh.this;
            if ((lhVar2.Z & 4096) != 0) {
                lhVar2.f0(108);
            }
            lh lhVar3 = lh.this;
            lhVar3.Y = false;
            lhVar3.Z = 0;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements gm1 {
        public b() {
        }

        @Override // defpackage.gm1
        public e83 a(View view, e83 e83Var) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            int iK = e83Var.k();
            int iY0 = lh.this.Y0(e83Var, null);
            if (iK != iY0) {
                e83Var = e83Var.p(e83Var.i(), iY0, e83Var.j(), e83Var.h());
            }
            return j33.H(view, e83Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements Runnable {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a extends z33 {
            public a() {
            }

            @Override // defpackage.y33
            public void b(View view) {
                lh.this.v.setAlpha(1.0f);
                lh.this.y.g(null);
                lh.this.y = null;
            }

            @Override // defpackage.z33, defpackage.y33
            public void c(View view) {
                lh.this.v.setVisibility(0);
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            lh lhVar = lh.this;
            lhVar.w.showAtLocation(lhVar.v, 55, 0, 0);
            lh.this.g0();
            boolean zS0 = lh.this.S0();
            lh lhVar2 = lh.this;
            if (!zS0) {
                lhVar2.v.setAlpha(1.0f);
                lh.this.v.setVisibility(0);
            } else {
                lhVar2.v.setAlpha(0.0f);
                lh lhVar3 = lh.this;
                lhVar3.y = j33.c(lhVar3.v).b(1.0f);
                lh.this.y.g(new a());
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e extends z33 {
        public e() {
        }

        @Override // defpackage.y33
        public void b(View view) {
            lh.this.v.setAlpha(1.0f);
            lh.this.y.g(null);
            lh.this.y = null;
        }

        @Override // defpackage.z33, defpackage.y33
        public void c(View view) {
            lh.this.v.setVisibility(0);
            if (lh.this.v.getParent() instanceof View) {
                j33.N((View) lh.this.v.getParent());
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class f implements i.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z) {
            lh.this.W(eVar);
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackS0 = lh.this.s0();
            if (callbackS0 == null) {
                return true;
            }
            callbackS0.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g implements e2.a {
        public e2.a a;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a extends z33 {
            public a() {
            }

            @Override // defpackage.y33
            public void b(View view) {
                lh.this.v.setVisibility(8);
                lh lhVar = lh.this;
                PopupWindow popupWindow = lhVar.w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (lhVar.v.getParent() instanceof View) {
                    j33.N((View) lh.this.v.getParent());
                }
                lh.this.v.k();
                lh.this.y.g(null);
                lh lhVar2 = lh.this;
                lhVar2.y = null;
                j33.N(lhVar2.B);
            }
        }

        public g(e2.a aVar) {
            this.a = aVar;
        }

        @Override // e2.a
        public boolean a(e2 e2Var, MenuItem menuItem) {
            return this.a.a(e2Var, menuItem);
        }

        @Override // e2.a
        public void b(e2 e2Var) {
            this.a.b(e2Var);
            lh lhVar = lh.this;
            if (lhVar.w != null) {
                lhVar.l.getDecorView().removeCallbacks(lh.this.x);
            }
            lh lhVar2 = lh.this;
            if (lhVar2.v != null) {
                lhVar2.g0();
                lh lhVar3 = lh.this;
                lhVar3.y = j33.c(lhVar3.v).b(0.0f);
                lh.this.y.g(new a());
            }
            lh lhVar4 = lh.this;
            fh fhVar = lhVar4.n;
            if (fhVar != null) {
                fhVar.c(lhVar4.u);
            }
            lh lhVar5 = lh.this;
            lhVar5.u = null;
            j33.N(lhVar5.B);
            lh.this.b1();
        }

        @Override // e2.a
        public boolean c(e2 e2Var, Menu menu) {
            return this.a.c(e2Var, menu);
        }

        @Override // e2.a
        public boolean d(e2 e2Var, Menu menu) {
            j33.N(lh.this.B);
            return this.a.d(e2Var, menu);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class h {
        public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        public static ma1 b(Configuration configuration) {
            return ma1.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(ma1 ma1Var) {
            LocaleList.setDefault(LocaleList.forLanguageTags(ma1Var.g()));
        }

        public static void d(Configuration configuration, ma1 ma1Var) {
            configuration.setLocales(LocaleList.forLanguageTags(ma1Var.g()));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class i {
        public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class j {
        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        public static OnBackInvokedCallback b(Object obj, final lh lhVar) {
            Objects.requireNonNull(lhVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: th
                public final void onBackInvoked() {
                    lhVar.B0();
                }
            };
            ph.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        public static void c(Object obj, Object obj2) {
            ph.a(obj).unregisterOnBackInvokedCallback(oh.a(obj2));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class l extends m {
        public final PowerManager c;

        public l(Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // lh.m
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // lh.m
        public int c() {
            return this.c.isPowerSaveMode() ? 2 : 1;
        }

        @Override // lh.m
        public void d() {
            lh.this.Q();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class m {
        public BroadcastReceiver a;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                m.this.d();
            }
        }

        public m() {
        }

        public void a() {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                try {
                    lh.this.k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.a == null) {
                this.a = new a();
            }
            lh.this.k.registerReceiver(this.a, intentFilterB);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class n extends m {
        public final zx2 c;

        public n(zx2 zx2Var) {
            super();
            this.c = zx2Var;
        }

        @Override // lh.m
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // lh.m
        public int c() {
            return this.c.d() ? 2 : 1;
        }

        @Override // lh.m
        public void d() {
            lh.this.Q();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class o extends ContentFrameLayout {
        public o(Context context) {
            super(context);
        }

        public final boolean a(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return lh.this.e0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            lh.this.Y(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(ei.b(getContext(), i));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class p {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public ViewGroup g;
        public View h;
        public View i;
        public androidx.appcompat.view.menu.e j;
        public androidx.appcompat.view.menu.c k;
        public Context l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public boolean q = false;
        public boolean r;
        public Bundle s;

        public p(int i) {
            this.a = i;
        }

        public androidx.appcompat.view.menu.j a(i.a aVar) {
            if (this.j == null) {
                return null;
            }
            if (this.k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.l, uz1.l);
                this.k = cVar;
                cVar.g(aVar);
                this.j.b(this.k);
            }
            return this.k.h(this.g);
        }

        public boolean b() {
            if (this.h == null) {
                return false;
            }
            return this.i != null || this.k.a().getCount() > 0;
        }

        public void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.P(this.k);
            }
            this.j = eVar;
            if (eVar == null || (cVar = this.k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        public void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(cz1.a, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                themeNewTheme.applyStyle(i, true);
            }
            themeNewTheme.resolveAttribute(cz1.F, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                themeNewTheme.applyStyle(i2, true);
            } else {
                themeNewTheme.applyStyle(zz1.b, true);
            }
            p10 p10Var = new p10(context, 0);
            p10Var.getTheme().setTo(themeNewTheme);
            this.l = p10Var;
            TypedArray typedArrayObtainStyledAttributes = p10Var.obtainStyledAttributes(c02.A0);
            this.b = typedArrayObtainStyledAttributes.getResourceId(c02.D0, 0);
            this.f = typedArrayObtainStyledAttributes.getResourceId(c02.C0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class q implements i.a {
        public q() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z) {
            androidx.appcompat.view.menu.e eVarD = eVar.D();
            boolean z2 = eVarD != eVar;
            lh lhVar = lh.this;
            if (z2) {
                eVar = eVarD;
            }
            p pVarJ0 = lhVar.j0(eVar);
            if (pVarJ0 != null) {
                lh lhVar2 = lh.this;
                if (!z2) {
                    lhVar2.Z(pVarJ0, z);
                } else {
                    lhVar2.V(pVarJ0.a, pVarJ0, eVarD);
                    lh.this.Z(pVarJ0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackS0;
            if (eVar != eVar.D()) {
                return true;
            }
            lh lhVar = lh.this;
            if (!lhVar.F || (callbackS0 = lhVar.s0()) == null || lh.this.Q) {
                return true;
            }
            callbackS0.onMenuOpened(108, eVar);
            return true;
        }
    }

    public lh(Context context, Window window, fh fhVar, Object obj) {
        AppCompatActivity appCompatActivityX0;
        this.y = null;
        this.z = true;
        this.S = -100;
        this.a0 = new a();
        this.k = context;
        this.n = fhVar;
        this.j = obj;
        if (this.S == -100 && (obj instanceof Dialog) && (appCompatActivityX0 = X0()) != null) {
            this.S = appCompatActivityX0.v().n();
        }
        if (this.S == -100) {
            gm2 gm2Var = h0;
            Integer num = (Integer) gm2Var.get(obj.getClass().getName());
            if (num != null) {
                this.S = num.intValue();
                gm2Var.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            S(window);
        }
        wh.h();
    }

    public static Configuration k0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f2 = configuration.fontScale;
            float f3 = configuration2.fontScale;
            if (f2 != f3) {
                configuration3.fontScale = f3;
            }
            int i2 = configuration.mcc;
            int i3 = configuration2.mcc;
            if (i2 != i3) {
                configuration3.mcc = i3;
            }
            int i4 = configuration.mnc;
            int i5 = configuration2.mnc;
            if (i4 != i5) {
                configuration3.mnc = i5;
            }
            h.a(configuration, configuration2, configuration3);
            int i6 = configuration.touchscreen;
            int i7 = configuration2.touchscreen;
            if (i6 != i7) {
                configuration3.touchscreen = i7;
            }
            int i8 = configuration.keyboard;
            int i9 = configuration2.keyboard;
            if (i8 != i9) {
                configuration3.keyboard = i9;
            }
            int i10 = configuration.keyboardHidden;
            int i11 = configuration2.keyboardHidden;
            if (i10 != i11) {
                configuration3.keyboardHidden = i11;
            }
            int i12 = configuration.navigation;
            int i13 = configuration2.navigation;
            if (i12 != i13) {
                configuration3.navigation = i13;
            }
            int i14 = configuration.navigationHidden;
            int i15 = configuration2.navigationHidden;
            if (i14 != i15) {
                configuration3.navigationHidden = i15;
            }
            int i16 = configuration.orientation;
            int i17 = configuration2.orientation;
            if (i16 != i17) {
                configuration3.orientation = i17;
            }
            int i18 = configuration.screenLayout & 15;
            int i19 = configuration2.screenLayout;
            if (i18 != (i19 & 15)) {
                configuration3.screenLayout |= i19 & 15;
            }
            int i20 = configuration.screenLayout & 192;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & 192)) {
                configuration3.screenLayout |= i21 & 192;
            }
            int i22 = configuration.screenLayout & 48;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 48)) {
                configuration3.screenLayout |= i23 & 48;
            }
            int i24 = configuration.screenLayout & 768;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & 768)) {
                configuration3.screenLayout |= i25 & 768;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                i.a(configuration, configuration2, configuration3);
            }
            int i26 = configuration.uiMode & 15;
            int i27 = configuration2.uiMode;
            if (i26 != (i27 & 15)) {
                configuration3.uiMode |= i27 & 15;
            }
            int i28 = configuration.uiMode & 48;
            int i29 = configuration2.uiMode;
            if (i28 != (i29 & 48)) {
                configuration3.uiMode |= i29 & 48;
            }
            int i30 = configuration.screenWidthDp;
            int i31 = configuration2.screenWidthDp;
            if (i30 != i31) {
                configuration3.screenWidthDp = i31;
            }
            int i32 = configuration.screenHeightDp;
            int i33 = configuration2.screenHeightDp;
            if (i32 != i33) {
                configuration3.screenHeightDp = i33;
            }
            int i34 = configuration.smallestScreenWidthDp;
            int i35 = configuration2.smallestScreenWidthDp;
            if (i34 != i35) {
                configuration3.smallestScreenWidthDp = i35;
            }
            int i36 = configuration.densityDpi;
            int i37 = configuration2.densityDpi;
            if (i36 != i37) {
                configuration3.densityDpi = i37;
            }
        }
        return configuration3;
    }

    public static hz0 x0(hz0 hz0Var, int i2, int i3, int i4, int i5) {
        return hz0.b(Math.max(0, hz0Var.a - i2), Math.max(0, hz0Var.b - i3), Math.max(0, hz0Var.c - i4), Math.max(0, hz0Var.d - i5));
    }

    public int A0(Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return o0(context).c();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    return n0(context).c();
                }
                t72.a("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                return 0;
            }
        }
        return i2;
    }

    @Override // defpackage.jh
    public void B() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        P(true, false);
    }

    public boolean B0() {
        boolean z = this.N;
        this.N = false;
        p pVarQ0 = q0(0, false);
        if (pVarQ0 != null && pVarQ0.o) {
            if (!z) {
                Z(pVarQ0, true);
            }
            return true;
        }
        e2 e2Var = this.u;
        if (e2Var != null) {
            e2Var.c();
            return true;
        }
        ActionBar actionBarR = r();
        return actionBarR != null && actionBarR.g();
    }

    @Override // defpackage.jh
    public void C() {
        ActionBar actionBarR = r();
        if (actionBarR != null) {
            actionBarR.r(false);
        }
    }

    public boolean C0(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            this.N = (keyEvent.getFlags() & 128) != 0;
        } else if (i2 == 82) {
            D0(0, keyEvent);
            return true;
        }
        return false;
    }

    public final boolean D0(int i2, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        p pVarQ0 = q0(i2, true);
        if (pVarQ0.o) {
            return false;
        }
        return N0(pVarQ0, keyEvent);
    }

    public boolean E0(int i2, KeyEvent keyEvent) {
        ActionBar actionBarR = r();
        if (actionBarR != null && actionBarR.n(i2, keyEvent)) {
            return true;
        }
        p pVar = this.M;
        if (pVar != null && M0(pVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            p pVar2 = this.M;
            if (pVar2 != null) {
                pVar2.n = true;
            }
            return true;
        }
        if (this.M == null) {
            p pVarQ0 = q0(0, true);
            N0(pVarQ0, keyEvent);
            boolean zM0 = M0(pVarQ0, keyEvent.getKeyCode(), keyEvent, 1);
            pVarQ0.m = false;
            if (zM0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.jh
    public boolean F(int i2) {
        int iP0 = P0(i2);
        if (this.J && iP0 == 108) {
            return false;
        }
        if (this.F && iP0 == 1) {
            this.F = false;
        }
        if (iP0 == 1) {
            W0();
            this.J = true;
            return true;
        }
        if (iP0 == 2) {
            W0();
            this.D = true;
            return true;
        }
        if (iP0 == 5) {
            W0();
            this.E = true;
            return true;
        }
        if (iP0 == 10) {
            W0();
            this.H = true;
            return true;
        }
        if (iP0 == 108) {
            W0();
            this.F = true;
            return true;
        }
        if (iP0 != 109) {
            return this.l.requestFeature(iP0);
        }
        W0();
        this.G = true;
        return true;
    }

    public boolean F0(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            if (i2 == 82) {
                G0(0, keyEvent);
                return true;
            }
        } else if (B0()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.jh
    public void G(int i2) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.k).inflate(i2, viewGroup);
        this.m.c(this.l.getCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G0(int i2, KeyEvent keyEvent) {
        boolean zN0;
        x40 x40Var;
        if (this.u != null) {
            return false;
        }
        boolean zD = true;
        p pVarQ0 = q0(i2, true);
        if (i2 != 0 || (x40Var = this.r) == null || !x40Var.b() || ViewConfiguration.get(this.k).hasPermanentMenuKey()) {
            boolean z = pVarQ0.o;
            if (z || pVarQ0.n) {
                Z(pVarQ0, true);
                zD = z;
            } else if (pVarQ0.m) {
                if (pVarQ0.r) {
                    pVarQ0.m = false;
                    zN0 = N0(pVarQ0, keyEvent);
                } else {
                    zN0 = true;
                }
                if (zN0) {
                    K0(pVarQ0, keyEvent);
                }
            } else {
                zD = false;
            }
        } else if (this.r.a()) {
            zD = this.r.d();
        } else if (!this.Q && N0(pVarQ0, keyEvent)) {
            zD = this.r.e();
        }
        if (zD) {
            AudioManager audioManager = (AudioManager) this.k.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return zD;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return zD;
    }

    @Override // defpackage.jh
    public void H(View view) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.m.c(this.l.getCallback());
    }

    public void H0(int i2) {
        ActionBar actionBarR;
        if (i2 != 108 || (actionBarR = r()) == null) {
            return;
        }
        actionBarR.h(true);
    }

    @Override // defpackage.jh
    public void I(View view, ViewGroup.LayoutParams layoutParams) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.m.c(this.l.getCallback());
    }

    public void I0(int i2) {
        if (i2 == 108) {
            ActionBar actionBarR = r();
            if (actionBarR != null) {
                actionBarR.h(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            p pVarQ0 = q0(i2, true);
            if (pVarQ0.o) {
                Z(pVarQ0, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // defpackage.jh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.J(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.g0) != null) {
            j.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.g0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.j;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f0 = onBackInvokedDispatcher;
            } else {
                this.f0 = j.a((Activity) this.j);
            }
        }
        b1();
    }

    @Override // defpackage.jh
    public void K(int i2) {
        this.T = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(p pVar, KeyEvent keyEvent) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        if (pVar.o || this.Q) {
            return;
        }
        if (pVar.a == 0 && (this.k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackS0 = s0();
        if (callbackS0 != null && !callbackS0.onMenuOpened(pVar.a, pVar.j)) {
            Z(pVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager == null || !N0(pVar, keyEvent)) {
            return;
        }
        ViewGroup viewGroup = pVar.g;
        if (viewGroup != null && !pVar.q) {
            View view = pVar.i;
            if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                i2 = -1;
            }
            pVar.n = false;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i2, -2, pVar.d, pVar.e, 1002, 8519680, -3);
            layoutParams2.gravity = pVar.c;
            layoutParams2.windowAnimations = pVar.f;
            windowManager.addView(pVar.g, layoutParams2);
            pVar.o = true;
            if (pVar.a != 0) {
                b1();
                return;
            }
            return;
        }
        if (viewGroup == null) {
            if (!v0(pVar) || pVar.g == null) {
                return;
            }
        } else if (pVar.q && viewGroup.getChildCount() > 0) {
            pVar.g.removeAllViews();
        }
        if (!u0(pVar) || !pVar.b()) {
            pVar.q = true;
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = pVar.h.getLayoutParams();
        if (layoutParams3 == null) {
            layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
        }
        pVar.g.setBackgroundResource(pVar.b);
        ViewParent parent = pVar.h.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(pVar.h);
        }
        pVar.g.addView(pVar.h, layoutParams3);
        if (!pVar.h.hasFocus()) {
            pVar.h.requestFocus();
        }
        i2 = -2;
        pVar.n = false;
        WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i2, -2, pVar.d, pVar.e, 1002, 8519680, -3);
        layoutParams22.gravity = pVar.c;
        layoutParams22.windowAnimations = pVar.f;
        windowManager.addView(pVar.g, layoutParams22);
        pVar.o = true;
        if (pVar.a != 0) {
        }
    }

    @Override // defpackage.jh
    public final void L(CharSequence charSequence) {
        this.q = charSequence;
        x40 x40Var = this.r;
        if (x40Var != null) {
            x40Var.setWindowTitle(charSequence);
            return;
        }
        if (L0() != null) {
            L0().s(charSequence);
            return;
        }
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final ActionBar L0() {
        return this.o;
    }

    public final boolean M0(p pVar, int i2, KeyEvent keyEvent, int i3) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((pVar.m || N0(pVar, keyEvent)) && (eVar = pVar.j) != null) {
            zPerformShortcut = eVar.performShortcut(i2, keyEvent, i3);
        }
        if (zPerformShortcut && (i3 & 1) == 0 && this.r == null) {
            Z(pVar, true);
        }
        return zPerformShortcut;
    }

    public final boolean N0(p pVar, KeyEvent keyEvent) {
        x40 x40Var;
        x40 x40Var2;
        x40 x40Var3;
        if (this.Q) {
            return false;
        }
        if (pVar.m) {
            return true;
        }
        p pVar2 = this.M;
        if (pVar2 != null && pVar2 != pVar) {
            Z(pVar2, false);
        }
        Window.Callback callbackS0 = s0();
        if (callbackS0 != null) {
            pVar.i = callbackS0.onCreatePanelView(pVar.a);
        }
        int i2 = pVar.a;
        boolean z = i2 == 0 || i2 == 108;
        if (z && (x40Var3 = this.r) != null) {
            x40Var3.setMenuPrepared();
        }
        if (pVar.i == null) {
            if (z) {
                L0();
            }
            androidx.appcompat.view.menu.e eVar = pVar.j;
            if (eVar == null || pVar.r) {
                if (eVar == null && (!w0(pVar) || pVar.j == null)) {
                    return false;
                }
                if (z && this.r != null) {
                    if (this.s == null) {
                        this.s = new f();
                    }
                    this.r.setMenu(pVar.j, this.s);
                }
                pVar.j.e0();
                if (!callbackS0.onCreatePanelMenu(pVar.a, pVar.j)) {
                    pVar.c(null);
                    if (z && (x40Var = this.r) != null) {
                        x40Var.setMenu(null, this.s);
                    }
                    return false;
                }
                pVar.r = false;
            }
            pVar.j.e0();
            Bundle bundle = pVar.s;
            if (bundle != null) {
                pVar.j.Q(bundle);
                pVar.s = null;
            }
            if (!callbackS0.onPreparePanel(0, pVar.i, pVar.j)) {
                if (z && (x40Var2 = this.r) != null) {
                    x40Var2.setMenu(null, this.s);
                }
                pVar.j.d0();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            pVar.p = z2;
            pVar.j.setQwertyMode(z2);
            pVar.j.d0();
        }
        pVar.m = true;
        pVar.n = false;
        this.M = pVar;
        return true;
    }

    public final boolean O(boolean z) {
        return P(z, true);
    }

    public final void O0(boolean z) {
        x40 x40Var = this.r;
        if (x40Var == null || !x40Var.b() || (ViewConfiguration.get(this.k).hasPermanentMenuKey() && !this.r.c())) {
            p pVarQ0 = q0(0, true);
            pVarQ0.q = true;
            Z(pVarQ0, false);
            K0(pVarQ0, null);
            return;
        }
        Window.Callback callbackS0 = s0();
        if (this.r.a() && z) {
            this.r.d();
            if (this.Q) {
                return;
            }
            callbackS0.onPanelClosed(108, q0(0, true).j);
            return;
        }
        if (callbackS0 == null || this.Q) {
            return;
        }
        if (this.Y && (this.Z & 1) != 0) {
            this.l.getDecorView().removeCallbacks(this.a0);
            this.a0.run();
        }
        p pVarQ02 = q0(0, true);
        androidx.appcompat.view.menu.e eVar = pVarQ02.j;
        if (eVar == null || pVarQ02.r || !callbackS0.onPreparePanel(0, pVarQ02.i, eVar)) {
            return;
        }
        callbackS0.onMenuOpened(108, pVarQ02.j);
        this.r.e();
    }

    public final boolean P(boolean z, boolean z2) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        if (this.Q) {
            return false;
        }
        int iU = U();
        int iA0 = A0(this.k, iU);
        ma1 ma1VarT = Build.VERSION.SDK_INT < 33 ? T(this.k) : null;
        if (!z2 && ma1VarT != null) {
            ma1VarT = p0(this.k.getResources().getConfiguration());
        }
        boolean zA1 = a1(iA0, ma1VarT, z);
        if (iU == 0) {
            o0(this.k).e();
        } else {
            m mVar = this.W;
            if (mVar != null) {
                mVar.a();
            }
        }
        if (iU == 3) {
            n0(this.k).e();
            return zA1;
        }
        m mVar2 = this.X;
        if (mVar2 != null) {
            mVar2.a();
        }
        return zA1;
    }

    public final int P0(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i2 != 9) {
            return i2;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return fh.j1;
    }

    public boolean Q() {
        return O(true);
    }

    public void Q0(Configuration configuration, ma1 ma1Var) {
        h.d(configuration, ma1Var);
    }

    public final void R() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.B.findViewById(R.id.content);
        View decorView = this.l.getDecorView();
        contentFrameLayout.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(c02.A0);
        typedArrayObtainStyledAttributes.getValue(c02.M0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(c02.N0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(c02.K0)) {
            typedArrayObtainStyledAttributes.getValue(c02.K0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(c02.L0)) {
            typedArrayObtainStyledAttributes.getValue(c02.L0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(c02.I0)) {
            typedArrayObtainStyledAttributes.getValue(c02.I0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(c02.J0)) {
            typedArrayObtainStyledAttributes.getValue(c02.J0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    public void R0(ma1 ma1Var) {
        h.c(ma1Var);
    }

    public final void S(Window window) {
        if (this.l != null) {
            t72.a("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof k) {
            t72.a("AppCompat has already installed itself into the Window");
            return;
        }
        k kVar = new k(callback);
        this.m = kVar;
        window.setCallback(kVar);
        iw2 iw2VarT = iw2.t(this.k, null, i0);
        Drawable drawableG = iw2VarT.g(0);
        if (drawableG != null) {
            window.setBackgroundDrawable(drawableG);
        }
        iw2VarT.w();
        this.l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f0 != null) {
            return;
        }
        J(null);
    }

    public final boolean S0() {
        ViewGroup viewGroup;
        return this.A && (viewGroup = this.B) != null && viewGroup.isLaidOut();
    }

    public ma1 T(Context context) {
        ma1 ma1VarQ;
        if (Build.VERSION.SDK_INT >= 33 || (ma1VarQ = jh.q()) == null) {
            return null;
        }
        ma1 ma1VarP0 = p0(context.getApplicationContext().getResources().getConfiguration());
        ma1 ma1VarB = pa1.b(ma1VarQ, ma1VarP0);
        return ma1VarB.e() ? ma1VarP0 : ma1VarB;
    }

    public boolean T0() {
        if (this.f0 == null) {
            return false;
        }
        p pVarQ0 = q0(0, false);
        return (pVarQ0 != null && pVarQ0.o) || this.u != null;
    }

    public final int U() {
        int i2 = this.S;
        return i2 != -100 ? i2 : jh.m();
    }

    public e2 U0(e2.a aVar) {
        fh fhVar;
        if (aVar == null) {
            kn.a("ActionMode callback can not be null.");
            return null;
        }
        e2 e2Var = this.u;
        if (e2Var != null) {
            e2Var.c();
        }
        g gVar = new g(aVar);
        ActionBar actionBarR = r();
        if (actionBarR != null) {
            e2 e2VarT = actionBarR.t(gVar);
            this.u = e2VarT;
            if (e2VarT != null && (fhVar = this.n) != null) {
                fhVar.d(e2VarT);
            }
        }
        if (this.u == null) {
            this.u = V0(gVar);
        }
        b1();
        return this.u;
    }

    public void V(int i2, p pVar, Menu menu) {
        if (menu == null) {
            if (pVar == null && i2 >= 0) {
                p[] pVarArr = this.L;
                if (i2 < pVarArr.length) {
                    pVar = pVarArr[i2];
                }
            }
            if (pVar != null) {
                menu = pVar.j;
            }
        }
        if ((pVar == null || pVar.o) && !this.Q) {
            this.m.d(this.l.getCallback(), i2, menu);
        }
    }

    public e2 V0(e2.a aVar) {
        e2 e2VarB;
        fh fhVar;
        g0();
        e2 e2Var = this.u;
        if (e2Var != null) {
            e2Var.c();
        }
        if (!(aVar instanceof g)) {
            aVar = new g(aVar);
        }
        fh fhVar2 = this.n;
        if (fhVar2 == null || this.Q) {
            e2VarB = null;
        } else {
            try {
                e2VarB = fhVar2.b(aVar);
            } catch (AbstractMethodError unused) {
            }
        }
        if (e2VarB != null) {
            this.u = e2VarB;
        } else {
            if (this.v == null) {
                if (this.I) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.k.getTheme();
                    theme.resolveAttribute(cz1.f, typedValue, true);
                    int i2 = typedValue.resourceId;
                    Context p10Var = this.k;
                    if (i2 != 0) {
                        Resources.Theme themeNewTheme = p10Var.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        p10Var = new p10(this.k, 0);
                        p10Var.getTheme().setTo(themeNewTheme);
                    }
                    this.v = new ActionBarContextView(p10Var);
                    PopupWindow popupWindow = new PopupWindow(p10Var, (AttributeSet) null, cz1.i);
                    this.w = popupWindow;
                    jt1.b(popupWindow, 2);
                    this.w.setContentView(this.v);
                    this.w.setWidth(-1);
                    p10Var.getTheme().resolveAttribute(cz1.b, typedValue, true);
                    this.v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, p10Var.getResources().getDisplayMetrics()));
                    this.w.setHeight(-2);
                    this.x = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.B.findViewById(lz1.h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(l0()));
                        this.v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.v != null) {
                g0();
                this.v.k();
                pp2 pp2Var = new pp2(this.v.getContext(), this.v, aVar, this.w == null);
                if (aVar.c(pp2Var, pp2Var.e())) {
                    pp2Var.k();
                    this.v.h(pp2Var);
                    this.u = pp2Var;
                    boolean zS0 = S0();
                    ActionBarContextView actionBarContextView = this.v;
                    if (zS0) {
                        actionBarContextView.setAlpha(0.0f);
                        w33 w33VarB = j33.c(this.v).b(1.0f);
                        this.y = w33VarB;
                        w33VarB.g(new e());
                    } else {
                        actionBarContextView.setAlpha(1.0f);
                        this.v.setVisibility(0);
                        if (this.v.getParent() instanceof View) {
                            j33.N((View) this.v.getParent());
                        }
                    }
                    if (this.w != null) {
                        this.l.getDecorView().post(this.x);
                    }
                } else {
                    this.u = null;
                }
            }
        }
        e2 e2Var2 = this.u;
        if (e2Var2 != null && (fhVar = this.n) != null) {
            fhVar.d(e2Var2);
        }
        b1();
        return this.u;
    }

    public void W(androidx.appcompat.view.menu.e eVar) {
        if (this.K) {
            return;
        }
        this.K = true;
        this.r.g();
        Window.Callback callbackS0 = s0();
        if (callbackS0 != null && !this.Q) {
            callbackS0.onPanelClosed(108, eVar);
        }
        this.K = false;
    }

    public final void W0() {
        if (this.A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void X() {
        m mVar = this.W;
        if (mVar != null) {
            mVar.a();
        }
        m mVar2 = this.X;
        if (mVar2 != null) {
            mVar2.a();
        }
    }

    public final AppCompatActivity X0() {
        for (Context baseContext = this.k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    public void Y(int i2) {
        Z(q0(i2, true), true);
    }

    public final int Y0(e83 e83Var, Rect rect) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        hz0 hz0VarF;
        boolean z;
        boolean z2 = false;
        int iK = e83Var != null ? e83Var.k() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.v;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.v.getLayoutParams();
            if (this.v.isShown()) {
                if (this.c0 == null) {
                    this.c0 = new Rect();
                    this.d0 = new Rect();
                }
                Rect rect2 = this.c0;
                Rect rect3 = this.d0;
                if (e83Var == null) {
                    rect2.set(rect);
                    hz0VarF = hz0.e;
                } else {
                    rect2.set(e83Var.i(), e83Var.k(), e83Var.j(), e83Var.h());
                    hz0VarF = e83Var.f(e83.l.c());
                }
                h43.a(this.B, rect2, rect3);
                hz0 hz0VarX0 = x0(hz0VarF, rect3.left, rect3.top, rect3.right, rect3.bottom);
                int i2 = marginLayoutParams.leftMargin;
                int i3 = hz0VarX0.a;
                if (i2 == i3 && marginLayoutParams.rightMargin == hz0VarX0.c) {
                    z = false;
                } else {
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = hz0VarX0.c;
                    z = true;
                }
                this.v.setPaddingForInsets(rect2.left - i3, rect2.top, rect2.right - hz0VarX0.c, 0);
                if (!this.H && rect2.top > 0) {
                    iK = 0;
                }
                z2 = z;
            }
            if (z2) {
                this.v.setLayoutParams(marginLayoutParams);
            }
        }
        return iK;
    }

    public void Z(p pVar, boolean z) {
        ViewGroup viewGroup;
        x40 x40Var;
        if (z && pVar.a == 0 && (x40Var = this.r) != null && x40Var.a()) {
            W(pVar.j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager != null && pVar.o && (viewGroup = pVar.g) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                V(pVar.a, pVar, null);
            }
        }
        pVar.m = false;
        pVar.n = false;
        pVar.o = false;
        pVar.h = null;
        pVar.q = true;
        if (this.M == pVar) {
            this.M = null;
        }
        if (pVar.a == 0) {
            b1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0(Configuration configuration) {
        Activity activity = (Activity) this.j;
        if (activity instanceof e91) {
            if (((e91) activity).getLifecycle().b().e(d.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
                this.l.getDecorView().dispatchConfigurationChanged(configuration);
                return;
            }
            return;
        }
        if (!this.P || this.Q) {
            return;
        }
        activity.onConfigurationChanged(configuration);
        this.l.getDecorView().dispatchConfigurationChanged(configuration);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        p pVarJ0;
        Window.Callback callbackS0 = s0();
        if (callbackS0 == null || this.Q || (pVarJ0 = j0(eVar.D())) == null) {
            return false;
        }
        return callbackS0.onMenuItemSelected(pVarJ0.a, menuItem);
    }

    public final Configuration a0(Context context, int i2, ma1 ma1Var, Configuration configuration, boolean z) {
        int i3 = i2 != 1 ? i2 != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (ma1Var != null) {
            Q0(configuration2, ma1Var);
        }
        return configuration2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a1(int i2, ma1 ma1Var, boolean z) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        boolean z2;
        Configuration configurationA0 = a0(this.k, i2, ma1Var, null, false);
        int iM0 = m0(this.k);
        Configuration configuration = this.R;
        if (configuration == null) {
            configuration = this.k.getResources().getConfiguration();
        }
        int i3 = configuration.uiMode & 48;
        int i4 = configurationA0.uiMode & 48;
        ma1 ma1VarP0 = p0(configuration);
        ma1 ma1VarP02 = ma1Var == null ? null : p0(configurationA0);
        int i5 = i3 != i4 ? 512 : 0;
        if (ma1VarP02 != null && !ma1VarP0.equals(ma1VarP02)) {
            i5 |= 8196;
        }
        boolean z3 = true;
        if (((~iM0) & i5) != 0 && z && this.O && (j0 || this.P)) {
            Object obj = this.j;
            if ((obj instanceof Activity) && !((Activity) obj).isChild()) {
                if (Build.VERSION.SDK_INT >= 31 && (i5 & 8192) != 0) {
                    ((Activity) this.j).getWindow().getDecorView().setLayoutDirection(configurationA0.getLayoutDirection());
                }
                u2.p((Activity) this.j);
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (z2 || i5 == 0) {
            z3 = z2;
        } else {
            c1(i4, ma1VarP02, (i5 & iM0) == i5, null);
        }
        if (z3) {
            Object obj2 = this.j;
            if (obj2 instanceof AppCompatActivity) {
                if ((i5 & 512) != 0) {
                    ((AppCompatActivity) obj2).A(i2);
                }
                if ((i5 & 4) != 0) {
                    ((AppCompatActivity) this.j).z(ma1Var);
                }
            }
        }
        if (ma1VarP02 != null) {
            R0(p0(this.k.getResources().getConfiguration()));
        }
        return z3;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        O0(true);
    }

    public final ViewGroup b0() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(c02.A0);
        if (!typedArrayObtainStyledAttributes.hasValue(c02.F0)) {
            typedArrayObtainStyledAttributes.recycle();
            t72.a("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return null;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(c02.O0, false)) {
            F(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(c02.F0, false)) {
            F(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(c02.G0, false)) {
            F(fh.j1);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(c02.H0, false)) {
            F(10);
        }
        this.I = typedArrayObtainStyledAttributes.getBoolean(c02.B0, false);
        typedArrayObtainStyledAttributes.recycle();
        i0();
        this.l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.k);
        if (this.J) {
            viewGroup = this.H ? (ViewGroup) layoutInflaterFrom.inflate(uz1.q, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(uz1.p, (ViewGroup) null);
        } else if (this.I) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(uz1.h, (ViewGroup) null);
            this.G = false;
            this.F = false;
        } else if (this.F) {
            TypedValue typedValue = new TypedValue();
            this.k.getTheme().resolveAttribute(cz1.f, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new p10(this.k, typedValue.resourceId) : this.k).inflate(uz1.r, (ViewGroup) null);
            x40 x40Var = (x40) viewGroup.findViewById(lz1.q);
            this.r = x40Var;
            x40Var.setWindowCallback(s0());
            if (this.G) {
                this.r.f(fh.j1);
            }
            if (this.D) {
                this.r.f(2);
            }
            if (this.E) {
                this.r.f(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.F + ", windowActionBarOverlay: " + this.G + ", android:windowIsFloating: " + this.I + ", windowActionModeOverlay: " + this.H + ", windowNoTitle: " + this.J + " }");
        }
        j33.Z(viewGroup, new b());
        if (this.r == null) {
            this.C = (TextView) viewGroup.findViewById(lz1.S);
        }
        h43.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(lz1.b);
        ViewGroup viewGroup2 = (ViewGroup) this.l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    public void b1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zT0 = T0();
            if (zT0 && this.g0 == null) {
                this.g0 = j.b(this.f0, this);
            } else {
                if (zT0 || (onBackInvokedCallback = this.g0) == null) {
                    return;
                }
                j.c(this.f0, onBackInvokedCallback);
                this.g0 = null;
            }
        }
    }

    public View c0(View view, String str, Context context, AttributeSet attributeSet) {
        if (this.e0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(c02.A0);
            String string = typedArrayObtainStyledAttributes.getString(c02.E0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.e0 = new mi();
            } else {
                try {
                    this.e0 = (mi) this.k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.e0 = new mi();
                }
            }
        }
        return this.e0.r(view, str, context, attributeSet, false, false, true, false);
    }

    public final void c1(int i2, ma1 ma1Var, boolean z, Configuration configuration) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Resources resources = this.k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i2 | (resources.getConfiguration().uiMode & (-49));
        if (ma1Var != null) {
            Q0(configuration2, ma1Var);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            g32.a(resources);
        }
        int i3 = this.T;
        if (i3 != 0) {
            this.k.setTheme(i3);
            this.k.getTheme().applyStyle(this.T, true);
        }
        if (z && (this.j instanceof Activity)) {
            Z0(configuration2);
        }
    }

    public void d0() {
        androidx.appcompat.view.menu.e eVar;
        x40 x40Var = this.r;
        if (x40Var != null) {
            x40Var.g();
        }
        if (this.w != null) {
            this.l.getDecorView().removeCallbacks(this.x);
            if (this.w.isShowing()) {
                try {
                    this.w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.w = null;
        }
        g0();
        p pVarQ0 = q0(0, false);
        if (pVarQ0 == null || (eVar = pVarQ0.j) == null) {
            return;
        }
        eVar.close();
    }

    @Override // defpackage.jh
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        h0();
        ((ViewGroup) this.B.findViewById(R.id.content)).addView(view, layoutParams);
        this.m.c(this.l.getCallback());
    }

    public boolean e0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.j;
        if (((obj instanceof d71.a) || (obj instanceof vh)) && (decorView = this.l.getDecorView()) != null && d71.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.m.b(this.l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? C0(keyCode, keyEvent) : F0(keyCode, keyEvent);
    }

    public void f0(int i2) {
        p pVarQ0;
        p pVarQ02 = q0(i2, true);
        if (pVarQ02.j != null) {
            Bundle bundle = new Bundle();
            pVarQ02.j.R(bundle);
            if (bundle.size() > 0) {
                pVarQ02.s = bundle;
            }
            pVarQ02.j.e0();
            pVarQ02.j.clear();
        }
        pVarQ02.r = true;
        pVarQ02.q = true;
        if ((i2 != 108 && i2 != 0) || this.r == null || (pVarQ0 = q0(0, false)) == null) {
            return;
        }
        pVarQ0.m = false;
        N0(pVarQ0, null);
    }

    @Override // defpackage.jh
    public Context g(Context context) {
        lh lhVar;
        Context context2;
        this.O = true;
        int iA0 = A0(context, U());
        if (jh.u(context)) {
            jh.N(context);
        }
        ma1 ma1VarT = T(context);
        if (context instanceof ContextThemeWrapper) {
            lhVar = this;
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(lhVar.a0(context2, iA0, ma1VarT, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            lhVar = this;
            context2 = context;
        }
        if (context2 instanceof p10) {
            try {
                ((p10) context2).a(lhVar.a0(context2, iA0, ma1VarT, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!j0) {
            return super.g(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationA0 = lhVar.a0(context2, iA0, ma1VarT, !configuration2.equals(configuration3) ? k0(configuration2, configuration3) : null, true);
        p10 p10Var = new p10(context2, zz1.c);
        p10Var.a(configurationA0);
        try {
            if (context2.getTheme() != null) {
                d32.e.a(p10Var.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(p10Var);
    }

    public void g0() {
        w33 w33Var = this.y;
        if (w33Var != null) {
            w33Var.c();
        }
    }

    public final void h0() {
        if (this.A) {
            return;
        }
        this.B = b0();
        CharSequence charSequenceR0 = r0();
        if (!TextUtils.isEmpty(charSequenceR0)) {
            x40 x40Var = this.r;
            if (x40Var != null) {
                x40Var.setWindowTitle(charSequenceR0);
            } else if (L0() != null) {
                L0().s(charSequenceR0);
            } else {
                TextView textView = this.C;
                if (textView != null) {
                    textView.setText(charSequenceR0);
                }
            }
        }
        R();
        J0(this.B);
        this.A = true;
        p pVarQ0 = q0(0, false);
        if (this.Q) {
            return;
        }
        if (pVarQ0 == null || pVarQ0.j == null) {
            y0(108);
        }
    }

    public final void i0() {
        if (this.l == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                S(((Activity) obj).getWindow());
            }
        }
        if (this.l != null) {
            return;
        }
        t72.a("We have not been given a Window");
    }

    @Override // defpackage.jh
    public View j(int i2) {
        h0();
        return this.l.findViewById(i2);
    }

    public p j0(Menu menu) {
        p[] pVarArr = this.L;
        int length = pVarArr != null ? pVarArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            p pVar = pVarArr[i2];
            if (pVar != null && pVar.j == menu) {
                return pVar;
            }
        }
        return null;
    }

    @Override // defpackage.jh
    public Context l() {
        return this.k;
    }

    public final Context l0() {
        ActionBar actionBarR = r();
        Context contextJ = actionBarR != null ? actionBarR.j() : null;
        return contextJ == null ? this.k : contextJ;
    }

    public final int m0(Context context) throws PackageManager.NameNotFoundException {
        if (!this.V && (this.j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.j.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.U = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                this.U = 0;
            }
        }
        this.V = true;
        return this.U;
    }

    @Override // defpackage.jh
    public int n() {
        return this.S;
    }

    public final m n0(Context context) {
        if (this.X == null) {
            this.X = new l(context);
        }
        return this.X;
    }

    public final m o0(Context context) {
        if (this.W == null) {
            this.W = new n(zx2.a(context));
        }
        return this.W;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // defpackage.jh
    public MenuInflater p() {
        if (this.p == null) {
            t0();
            ActionBar actionBar = this.o;
            this.p = new et2(actionBar != null ? actionBar.j() : this.k);
        }
        return this.p;
    }

    public ma1 p0(Configuration configuration) {
        return h.b(configuration);
    }

    public p q0(int i2, boolean z) {
        p[] pVarArr = this.L;
        if (pVarArr == null || pVarArr.length <= i2) {
            p[] pVarArr2 = new p[i2 + 1];
            if (pVarArr != null) {
                System.arraycopy(pVarArr, 0, pVarArr2, 0, pVarArr.length);
            }
            this.L = pVarArr2;
            pVarArr = pVarArr2;
        }
        p pVar = pVarArr[i2];
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(i2);
        pVarArr[i2] = pVar2;
        return pVar2;
    }

    @Override // defpackage.jh
    public ActionBar r() {
        t0();
        return this.o;
    }

    public final CharSequence r0() {
        Object obj = this.j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.q;
    }

    @Override // defpackage.jh
    public void s() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.k);
        if (layoutInflaterFrom.getFactory() == null) {
            f81.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof lh) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public final Window.Callback s0() {
        return this.l.getCallback();
    }

    @Override // defpackage.jh
    public void t() {
        if (L0() == null || r().k()) {
            return;
        }
        y0(0);
    }

    public final void t0() {
        h0();
        if (this.F && this.o == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                this.o = new androidx.appcompat.app.b((Activity) this.j, this.G);
            } else if (obj instanceof Dialog) {
                this.o = new androidx.appcompat.app.b((Dialog) this.j);
            }
            ActionBar actionBar = this.o;
            if (actionBar != null) {
                actionBar.q(this.b0);
            }
        }
    }

    public final boolean u0(p pVar) {
        View view = pVar.i;
        if (view != null) {
            pVar.h = view;
            return true;
        }
        if (pVar.j == null) {
            return false;
        }
        if (this.t == null) {
            this.t = new q();
        }
        View view2 = (View) pVar.a(this.t);
        pVar.h = view2;
        return view2 != null;
    }

    @Override // defpackage.jh
    public void v(Configuration configuration) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        ActionBar actionBarR;
        if (this.F && this.A && (actionBarR = r()) != null) {
            actionBarR.l(configuration);
        }
        wh.b().g(this.k);
        this.R = new Configuration(this.k.getResources().getConfiguration());
        P(false, false);
    }

    public final boolean v0(p pVar) {
        pVar.d(l0());
        pVar.g = new o(pVar.l);
        pVar.c = 81;
        return true;
    }

    @Override // defpackage.jh
    public void w(Bundle bundle) {
        String strC;
        this.O = true;
        O(false);
        i0();
        Object obj = this.j;
        if (obj instanceof Activity) {
            try {
                strC = bj1.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                ActionBar actionBarL0 = L0();
                if (actionBarL0 == null) {
                    this.b0 = true;
                } else {
                    actionBarL0.q(true);
                }
            }
            jh.d(this);
        }
        this.R = new Configuration(this.k.getResources().getConfiguration());
        this.P = true;
    }

    public final boolean w0(p pVar) {
        Resources.Theme themeNewTheme;
        Context context = this.k;
        int i2 = pVar.a;
        if ((i2 == 0 || i2 == 108) && this.r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(cz1.f, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(cz1.g, typedValue, true);
            } else {
                theme.resolveAttribute(cz1.g, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                p10 p10Var = new p10(context, 0);
                p10Var.getTheme().setTo(themeNewTheme);
                context = p10Var;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.S(this);
        pVar.c(eVar);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    @Override // defpackage.jh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void x() {
        if (this.j instanceof Activity) {
            jh.D(this);
        }
        if (this.Y) {
            this.l.getDecorView().removeCallbacks(this.a0);
        }
        this.Q = true;
        if (this.S != -100) {
            Object obj = this.j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                h0.put(this.j.getClass().getName(), Integer.valueOf(this.S));
            } else {
                h0.remove(this.j.getClass().getName());
            }
        }
        ActionBar actionBar = this.o;
        if (actionBar != null) {
            actionBar.m();
        }
        X();
    }

    @Override // defpackage.jh
    public void y(Bundle bundle) {
        h0();
    }

    public final void y0(int i2) {
        this.Z = (1 << i2) | this.Z;
        if (this.Y) {
            return;
        }
        j33.L(this.l.getDecorView(), this.a0);
        this.Y = true;
    }

    @Override // defpackage.jh
    public void z() {
        ActionBar actionBarR = r();
        if (actionBarR != null) {
            actionBarR.r(true);
        }
    }

    public boolean z0() {
        return this.z;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return c0(view, str, context, attributeSet);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements ContentFrameLayout.a {
        public c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            lh.this.d0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class k extends y73 {
        public boolean b;
        public boolean c;
        public boolean d;

        public k(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.c = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.c = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.b = true;
                callback.onContentChanged();
            } finally {
                this.b = false;
            }
        }

        public void d(Window.Callback callback, int i, Menu menu) {
            try {
                this.d = true;
                callback.onPanelClosed(i, menu);
            } finally {
                this.d = false;
            }
        }

        @Override // defpackage.y73, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.c ? a().dispatchKeyEvent(keyEvent) : lh.this.e0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // defpackage.y73, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || lh.this.E0(keyEvent.getKeyCode(), keyEvent);
        }

        public final ActionMode e(ActionMode.Callback callback) {
            ct2.a aVar = new ct2.a(lh.this.k, callback);
            e2 e2VarU0 = lh.this.U0(aVar);
            if (e2VarU0 != null) {
                return aVar.e(e2VarU0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.b) {
                a().onContentChanged();
            }
        }

        @Override // defpackage.y73, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // defpackage.y73, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return super.onCreatePanelView(i);
        }

        @Override // defpackage.y73, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            lh.this.H0(i);
            return true;
        }

        @Override // defpackage.y73, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            if (this.d) {
                a().onPanelClosed(i, menu);
            } else {
                super.onPanelClosed(i, menu);
                lh.this.I0(i);
            }
        }

        @Override // defpackage.y73, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.b0(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
            if (eVar != null) {
                eVar.b0(false);
            }
            return zOnPreparePanel;
        }

        @Override // defpackage.y73, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
            androidx.appcompat.view.menu.e eVar;
            p pVarQ0 = lh.this.q0(0, true);
            if (pVarQ0 == null || (eVar = pVarQ0.j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i);
            }
        }

        @Override // defpackage.y73, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            return (lh.this.z0() && i == 0) ? e(callback) : super.onWindowStartingActionMode(callback, i);
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }
    }

    @Override // defpackage.jh
    public void A(Bundle bundle) {
    }

    public void J0(ViewGroup viewGroup) {
    }

    public lh(Dialog dialog, fh fhVar) {
        this(dialog.getContext(), dialog.getWindow(), fhVar, dialog);
    }

    public lh(Activity activity, fh fhVar) {
        this(activity, null, fhVar, activity);
    }
}
