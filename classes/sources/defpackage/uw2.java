package defpackage;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class uw2 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static uw2 k;
    public static uw2 l;
    public final View a;
    public final CharSequence b;
    public final int c;
    public final Runnable d = new Runnable() { // from class: sw2
        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            this.a.h(false);
        }
    };
    public final Runnable e = new Runnable() { // from class: tw2
        @Override // java.lang.Runnable
        public final void run() {
            this.a.d();
        }
    };
    public int f;
    public int g;
    public vw2 h;
    public boolean i;
    public boolean j;

    public uw2(View view, CharSequence charSequence) {
        this.a = view;
        this.b = charSequence;
        this.c = m33.e(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void f(uw2 uw2Var) {
        uw2 uw2Var2 = k;
        if (uw2Var2 != null) {
            uw2Var2.b();
        }
        k = uw2Var;
        if (uw2Var != null) {
            uw2Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        uw2 uw2Var = k;
        if (uw2Var != null && uw2Var.a == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new uw2(view, charSequence);
            return;
        }
        uw2 uw2Var2 = l;
        if (uw2Var2 != null && uw2Var2.a == view) {
            uw2Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public final void b() {
        this.a.removeCallbacks(this.d);
    }

    public final void c() {
        this.j = true;
    }

    public void d() {
        if (l == this) {
            l = null;
            vw2 vw2Var = this.h;
            if (vw2Var != null) {
                vw2Var.c();
                this.h = null;
                c();
                this.a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (k == this) {
            f(null);
        }
        this.a.removeCallbacks(this.e);
    }

    public final void e() {
        this.a.postDelayed(this.d, ViewConfiguration.getLongPressTimeout());
    }

    public void h(boolean z) throws Resources.NotFoundException {
        long longPressTimeout;
        long j;
        long j2;
        if (this.a.isAttachedToWindow()) {
            f(null);
            uw2 uw2Var = l;
            if (uw2Var != null) {
                uw2Var.d();
            }
            l = this;
            this.i = z;
            vw2 vw2Var = new vw2(this.a.getContext());
            this.h = vw2Var;
            vw2Var.e(this.a, this.f, this.g, this.i, this.b);
            this.a.addOnAttachStateChangeListener(this);
            if (this.i) {
                j2 = 2500;
            } else {
                if ((j33.z(this.a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            this.a.removeCallbacks(this.e);
            this.a.postDelayed(this.e, j2);
        }
    }

    public final boolean i(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!this.j && Math.abs(x - this.f) <= this.c && Math.abs(y - this.g) <= this.c) {
            return false;
        }
        this.f = x;
        this.g = y;
        this.j = false;
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.h != null && this.i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.a.isEnabled() && this.h == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        this.f = view.getWidth() / 2;
        this.g = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
