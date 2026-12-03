package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.google.common.base.Splitter;
import defpackage.d94;
import defpackage.hg4;
import defpackage.mo3;
import java.lang.ref.WeakReference;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ms implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, defpackage.u24, defpackage.f04 {
    public static final long p;
    public final Context a;
    public final o20 b;
    public final mo3 c;
    public final ao0 d;
    public final d94 e;
    public final ex0 f;
    public final j53 g;
    public final f0 h;
    public View i;
    public boolean j;
    public WeakReference k;
    public int l;
    public long m;
    public Boolean n;
    public is o;

    static {
        a aVar = s80.b;
        p = u80.s(200, defpackage.w80.d);
    }

    public ms(Context context, o20 o20Var, mo3 mo3Var, ao0 ao0Var, d94 d94Var, ex0 ex0Var, j53 j53Var, f0 f0Var, i2 i2Var) {
        context.getClass();
        o20Var.getClass();
        mo3Var.getClass();
        ao0Var.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        j53Var.getClass();
        f0Var.getClass();
        i2Var.getClass();
        this.a = context;
        this.b = o20Var;
        this.c = mo3Var;
        this.d = ao0Var;
        this.e = d94Var;
        this.f = ex0Var;
        this.g = j53Var;
        this.h = f0Var;
        this.j = ao0Var.a(j53Var, i2Var);
        this.k = new WeakReference(null);
        this.l = -1;
        this.m = s80.b.c();
    }

    public final ey3 a(gy3 gy3Var) {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        Resources resources;
        Rect rect = new Rect();
        int[] iArr = new int[2];
        boolean z = true;
        try {
            View view = this.i;
            if (view != null) {
                view.getLocationOnScreen(iArr);
            }
            int i = iArr[0];
            rect.left = i;
            rect.top = iArr[1];
            View view2 = this.i;
            if (view2 != null) {
                rect.right = i + view2.getWidth();
                rect.bottom = rect.top + view2.getHeight();
            }
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.c("Failed to get view location: " + e.getMessage(), null);
        }
        Rect rect2 = new Rect();
        WindowManager windowManagerB = this.d.b(this.a);
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics currentWindowMetrics = windowManagerB.getCurrentWindowMetrics();
            currentWindowMetrics.getClass();
            rect2.right = currentWindowMetrics.getBounds().width();
            rect2.bottom = currentWindowMetrics.getBounds().height();
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManagerB.getDefaultDisplay().getMetrics(displayMetrics);
            rect2.right = displayMetrics.widthPixels;
            rect2.bottom = displayMetrics.heightPixels;
        }
        Rect rect3 = new Rect();
        View view3 = this.i;
        DisplayMetrics displayMetrics2 = (view3 == null || (resources = view3.getResources()) == null) ? null : resources.getDisplayMetrics();
        if (displayMetrics2 == null) {
            displayMetrics2 = new DisplayMetrics();
        }
        rect3.right = displayMetrics2.widthPixels + 1;
        rect3.bottom = displayMetrics2.heightPixels + 1;
        Rect rect4 = new Rect();
        View view4 = this.i;
        boolean globalVisibleRect = view4 != null ? view4.getGlobalVisibleRect(rect4) : false;
        Rect rect5 = new Rect();
        View view5 = this.i;
        boolean localVisibleRect = view5 != null ? view5.getLocalVisibleRect(rect5) : false;
        Rect rect6 = new Rect();
        View view6 = this.i;
        if (view6 != null) {
            view6.getHitRect(rect6);
        }
        View view7 = this.i;
        int windowVisibility = view7 != null ? view7.getWindowVisibility() : 8;
        int i2 = this.l;
        if (i2 == -1) {
            i2 = windowVisibility;
        }
        View view8 = this.i;
        boolean zA = view8 != null ? this.d.a(view8, this.j) : false;
        boolean z2 = this.g == j53.l && !Rect.intersects(rect, rect3);
        if (!this.f.P0() ? !zA || z2 : !zA || ((this.l != -1 && i2 != 0) || z2)) {
            z = false;
        }
        int i3 = this.f.P0() ? i2 : windowVisibility;
        View view9 = this.i;
        Rect rect7 = (view9 == null || (context4 = view9.getContext()) == null) ? new Rect() : hg4.c(context4, rect);
        View view10 = this.i;
        boolean zIsAttachedToWindow = view10 != null ? view10.isAttachedToWindow() : false;
        View view11 = this.i;
        Rect rect8 = (view11 == null || (context3 = view11.getContext()) == null) ? new Rect() : hg4.c(context3, rect2);
        View view12 = this.i;
        Rect rect9 = (view12 == null || (context2 = view12.getContext()) == null) ? new Rect() : hg4.c(context2, rect4);
        View view13 = this.i;
        return new ey3(gy3Var, z, i3, rect7, zIsAttachedToWindow, rect8, rect9, globalVisibleRect, (view13 == null || (context = view13.getContext()) == null) ? new Rect() : hg4.c(context, rect5), localVisibleRect, rect6);
    }

    public final void b(gy3 gy3Var) {
        gy3Var.getClass();
        zn.f((a20) null, new js(this, gy3Var, null), 1, (Object) null);
        gy3 gy3Var2 = gy3.c;
        o20 o20Var = this.b;
        if (gy3Var == gy3Var2) {
            zn.d(o20Var, (a20) null, (s20) null, new ks(this, null), 3, (Object) null);
        } else {
            zn.d(o20Var, (a20) null, (s20) null, new ls(this, null), 3, (Object) null);
        }
    }

    @Override // defpackage.u24
    public final Object d(long j, r10 r10Var) {
        if (this.f.P0()) {
            return j03.a;
        }
        b(gy3.d);
        return j03.a;
    }

    @Override // defpackage.f04
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (this.f.P0()) {
            a(activity, 0);
            b(gy3.d);
        }
    }

    @Override // defpackage.f04
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        if (this.f.P0()) {
            b(gy3.d);
        }
    }

    @Override // defpackage.f04
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        if (this.f.P0()) {
            a(activity, 4);
            b(gy3.d);
        }
    }

    @Override // defpackage.f04
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        if (this.f.P0()) {
            a(activity, 0);
            b(gy3.d);
        }
    }

    @Override // defpackage.f04
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
        if (this.f.P0()) {
            b(gy3.d);
        }
    }

    @Override // defpackage.f04
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        if (this.f.P0()) {
            a(activity, 0);
            b(gy3.d);
        }
    }

    @Override // defpackage.f04
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        if (this.f.P0()) {
            a(activity, 4);
            b(gy3.d);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        b(gy3.a);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        b(gy3.c);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
        this.l = -1;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.k = new WeakReference(viewTreeObserver);
            try {
                viewTreeObserver.addOnGlobalLayoutListener(this);
                viewTreeObserver.addOnScrollChangedListener(this);
            } catch (IllegalStateException unused) {
            }
        }
        if (this.f.P0()) {
            this.h.a((defpackage.f04) this);
        }
        b(gy3.b);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        this.l = -1;
        b(gy3.b);
        b();
    }

    @Override // defpackage.u24
    public final Object b(long j, r10 r10Var) {
        if (this.f.P0()) {
            return j03.a;
        }
        b(gy3.d);
        return j03.a;
    }

    public final void b(View view) {
        this.i = view;
    }

    public final void b() {
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.k.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            try {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
                viewTreeObserver.removeOnScrollChangedListener(this);
            } catch (IllegalStateException unused) {
            }
        }
        this.k = new WeakReference(null);
        if (this.f.P0()) {
            this.h.b(this);
        }
    }

    public final void a(Activity activity, int i) {
        Window window;
        View viewPeekDecorView;
        View view = this.i;
        if (view == null || (window = activity.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null || !vz0.a(view.getRootView(), viewPeekDecorView.getRootView())) {
            return;
        }
        this.l = i;
    }

    public final void a() {
        View view = this.i;
        if (view != null) {
            view.removeOnAttachStateChangeListener(this);
        }
        is isVar = this.o;
        if (isVar != null) {
            this.h.a(isVar);
        }
        this.o = null;
        b();
        this.i = null;
    }

    public final void a(View view) {
        view.getClass();
        view.addOnAttachStateChangeListener(this);
        is isVar = new is(new WeakReference(this), this.h);
        this.o = isVar;
        f0 f0Var = this.h;
        Set setD = uj2.d(isVar);
        f0Var.getClass();
        setD.getClass();
        synchronized (f0Var) {
            f0Var.h.addAll(setD);
        }
        if (view.isAttachedToWindow()) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                this.k = new WeakReference(viewTreeObserver);
                try {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                    viewTreeObserver.addOnScrollChangedListener(this);
                } catch (IllegalStateException unused) {
                }
            }
            if (this.f.P0()) {
                this.h.a((defpackage.f04) this);
                return;
            }
            return;
        }
        b(gy3.b);
    }

    public static final Object a(ms msVar, gy3 gy3Var, r10 r10Var) {
        ey3 ey3VarA = msVar.a(gy3Var);
        a aVar = s80.b;
        msVar.e.getClass();
        long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
        if (gy3Var == gy3.c && vz0.a(fn.a(ey3VarA.b), msVar.n) && s80.o(jT, s80.O(msVar.m, p)) < 0) {
            return j03.a;
        }
        msVar.n = fn.a(ey3VarA.b);
        msVar.m = jT;
        Object objC = msVar.c.c(ey3VarA, r10Var);
        return objC == xz0.f() ? objC : j03.a;
    }
}
