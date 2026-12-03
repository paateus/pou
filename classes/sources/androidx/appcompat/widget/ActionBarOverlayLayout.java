package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.i;
import defpackage.cz1;
import defpackage.e83;
import defpackage.hz0;
import defpackage.j33;
import defpackage.lz1;
import defpackage.vj1;
import defpackage.wj1;
import defpackage.x40;
import defpackage.xj1;
import defpackage.y40;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements x40, vj1, wj1 {
    public static final int[] F = {cz1.b, R.attr.windowContentOverlay};
    public static final e83 G = new e83.a().c(hz0.b(0, 1, 0, 1)).a();
    public static final Rect H = new Rect();
    public final AnimatorListenerAdapter A;
    public final Runnable B;
    public final Runnable C;
    public final xj1 D;
    public final e E;
    public int a;
    public int b;
    public ContentFrameLayout c;
    public ActionBarContainer d;
    public y40 e;
    public Drawable f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public final Rect m;
    public final Rect n;
    public final Rect o;
    public final Rect p;
    public final Rect q;
    public boolean r;
    public boolean s;
    public e83 t;
    public e83 u;
    public e83 v;
    public e83 w;
    public d x;
    public OverScroller y;
    public ViewPropertyAnimator z;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.z = null;
            actionBarOverlayLayout.j = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.z = null;
            actionBarOverlayLayout.j = false;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.s();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.z = actionBarOverlayLayout.d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.A);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.s();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.z = actionBarOverlayLayout.d.animate().translationY(-ActionBarOverlayLayout.this.d.getHeight()).setListener(ActionBarOverlayLayout.this.A);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface d {
        void a();

        void b();

        void c(boolean z);

        void d();

        void e();

        void onWindowVisibilityChanged(int i);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class e extends View {
        public e(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.m = new Rect();
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Rect();
        this.q = new Rect();
        this.r = true;
        this.s = false;
        e83 e83Var = e83.b;
        this.t = e83Var;
        this.u = e83Var;
        this.v = e83Var;
        this.w = e83Var;
        this.A = new a();
        this.B = new b();
        this.C = new c();
        t(context);
        this.D = new xj1(this);
        e eVar = new e(context);
        this.E = eVar;
        addView(eVar);
    }

    public final boolean A(float f) {
        this.y.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.y.getFinalY() > this.d.getHeight();
    }

    @Override // defpackage.x40
    public boolean a() {
        x();
        return this.e.a();
    }

    @Override // defpackage.x40
    public boolean b() {
        x();
        return this.e.b();
    }

    @Override // defpackage.x40
    public boolean c() {
        x();
        return this.e.c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // defpackage.x40
    public boolean d() {
        x();
        return this.e.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f != null) {
            int bottom = this.d.getVisibility() == 0 ? (int) (this.d.getBottom() + this.d.getTranslationY() + 0.5f) : 0;
            this.f.setBounds(0, bottom, getWidth(), this.f.getIntrinsicHeight() + bottom);
            this.f.draw(canvas);
        }
    }

    @Override // defpackage.x40
    public boolean e() {
        x();
        return this.e.e();
    }

    @Override // defpackage.x40
    public void f(int i) {
        x();
        if (i == 2) {
            this.e.p();
        } else if (i == 5) {
            this.e.q();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // defpackage.x40
    public void g() {
        x();
        this.e.f();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.D.a();
    }

    public CharSequence getTitle() {
        x();
        return this.e.getTitle();
    }

    @Override // defpackage.wj1
    public void h(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        i(view, i, i2, i3, i4, i5);
    }

    @Override // defpackage.vj1
    public void i(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // defpackage.vj1
    public boolean j(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // defpackage.vj1
    public void k(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.vj1
    public void l(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.vj1
    public void m(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    public final void n() {
        s();
        this.C.run();
    }

    public final boolean o() {
        j33.d(this.E, G, this.q);
        return !this.q.equals(H);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        boolean z;
        ActionBarOverlayLayout actionBarOverlayLayout;
        x();
        int windowSystemUiVisibility = getWindowSystemUiVisibility();
        boolean z2 = true;
        boolean z3 = (windowSystemUiVisibility & 256) != 0;
        boolean z4 = (windowSystemUiVisibility & 1536) != 0;
        boolean zO = o();
        this.r = zO;
        boolean z5 = !zO || (z3 && z4);
        this.s = z5;
        d dVar = this.x;
        if (dVar != null) {
            dVar.c((z3 || z5) ? false : true);
        }
        e83 e83VarW = e83.w(windowInsets, this);
        hz0 hz0VarL = e83VarW.l();
        this.p.set(hz0VarL.a, hz0VarL.b, hz0VarL.c, hz0VarL.d);
        if (this.s) {
            hz0 hz0VarF = e83VarW.f(e83.l.c());
            this.d.setPadding(hz0VarL.a - hz0VarF.a, hz0VarL.b, hz0VarL.c - hz0VarF.c, 0);
            actionBarOverlayLayout = this;
            z = actionBarOverlayLayout.z(this.d, hz0VarF.a, 0, hz0VarF.c, 0);
        } else {
            this.d.setPadding(0, 0, 0, 0);
            z = z(this.d, hz0VarL.a, hz0VarL.b, hz0VarL.c, 0);
            actionBarOverlayLayout = this;
        }
        j33.d(actionBarOverlayLayout, e83VarW, actionBarOverlayLayout.m);
        Rect rect = actionBarOverlayLayout.m;
        e83 e83VarM = e83VarW.m(rect.left, rect.top, rect.right, rect.bottom);
        actionBarOverlayLayout.t = e83VarM;
        if (!actionBarOverlayLayout.u.equals(e83VarM)) {
            actionBarOverlayLayout.u = actionBarOverlayLayout.t;
            z = true;
        }
        if (actionBarOverlayLayout.n.equals(actionBarOverlayLayout.m)) {
            z2 = z;
        } else {
            actionBarOverlayLayout.n.set(actionBarOverlayLayout.m);
        }
        if (z2) {
            actionBarOverlayLayout.requestLayout();
        }
        return e83VarW.a().c().b().u();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        t(getContext());
        j33.N(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredHeight;
        x();
        measureChildWithMargins(this.d, i, 0, i2, 0);
        LayoutParams layoutParams = (LayoutParams) this.d.getLayoutParams();
        int iMax = Math.max(0, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int iMax2 = Math.max(0, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        boolean z = (j33.z(this) & 256) != 0;
        if (z) {
            measuredHeight = this.a;
            if (this.s) {
                measuredHeight += this.p.top;
            }
            if (this.h && this.d.getTabContainer() != null) {
                measuredHeight += this.a;
            }
        } else {
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        this.o.set(this.m);
        e83 e83Var = this.t;
        this.v = e83Var;
        if (this.g || z || !this.r) {
            this.v = new e83.a(this.v).c(this.s ? hz0.b(e83Var.i(), Math.max(this.v.k(), measuredHeight), this.v.j(), Math.max(this.v.h(), 0)) : hz0.b(e83Var.i(), this.v.k() + measuredHeight, this.v.j(), this.v.h())).a();
        } else {
            boolean z2 = this.s;
            Rect rect = this.o;
            if (z2) {
                rect.top = Math.max(rect.top, measuredHeight);
                Rect rect2 = this.o;
                rect2.bottom = Math.max(rect2.bottom, 0);
            } else {
                rect.top += measuredHeight;
                rect.bottom = rect.bottom;
            }
            this.v = this.v.m(0, measuredHeight, 0, 0);
        }
        ContentFrameLayout contentFrameLayout = this.c;
        Rect rect3 = this.o;
        z(contentFrameLayout, rect3.left, rect3.top, rect3.right, rect3.bottom);
        if (!this.w.equals(this.v)) {
            e83 e83Var2 = this.v;
            this.w = e83Var2;
            j33.e(this.c, e83Var2);
        }
        measureChildWithMargins(this.c, i, 0, i2, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int iMax4 = Math.max(iMax2, this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.i || !z) {
            return false;
        }
        if (A(f2)) {
            n();
        } else {
            y();
        }
        this.j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.k + i2;
        this.k = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.D.b(view, view2, i);
        this.k = getActionBarHideOffset();
        s();
        d dVar = this.x;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.i && !this.j) {
            if (this.k <= this.d.getHeight()) {
                w();
            } else {
                v();
            }
        }
        d dVar = this.x;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        x();
        int i2 = this.l ^ i;
        this.l = i;
        boolean z = false;
        boolean z2 = (i & 4) == 0;
        boolean z3 = (i & 256) != 0;
        d dVar = this.x;
        if (dVar != null) {
            if (!z3 && !this.s) {
                z = true;
            }
            dVar.c(z);
            if (z2 || !z3) {
                this.x.a();
            } else {
                this.x.d();
            }
        }
        if ((i2 & 256) == 0 || this.x == null) {
            return;
        }
        j33.N(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.b = i;
        d dVar = this.x;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i);
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final y40 r(View view) {
        if (view instanceof y40) {
            return (y40) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        t72.a("Can't make a decor toolbar out of ".concat(view.getClass().getSimpleName()));
        return null;
    }

    public void s() {
        removeCallbacks(this.B);
        removeCallbacks(this.C);
        ViewPropertyAnimator viewPropertyAnimator = this.z;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public void setActionBarHideOffset(int i) {
        s();
        this.d.setTranslationY(-Math.max(0, Math.min(i, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.x = dVar;
        if (getWindowToken() != null) {
            this.x.onWindowVisibilityChanged(this.b);
            int i = this.l;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                j33.N(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.h = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.i) {
            this.i = z;
            if (z) {
                return;
            }
            s();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        x();
        this.e.setIcon(i);
    }

    public void setLogo(int i) {
        x();
        this.e.j(i);
    }

    @Override // defpackage.x40
    public void setMenu(Menu menu, i.a aVar) {
        x();
        this.e.setMenu(menu, aVar);
    }

    @Override // defpackage.x40
    public void setMenuPrepared() {
        x();
        this.e.setMenuPrepared();
    }

    public void setOverlayMode(boolean z) {
        this.g = z;
    }

    @Override // defpackage.x40
    public void setWindowCallback(Window.Callback callback) {
        x();
        this.e.setWindowCallback(callback);
    }

    @Override // defpackage.x40
    public void setWindowTitle(CharSequence charSequence) {
        x();
        this.e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(F);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.y = new OverScroller(context);
    }

    public boolean u() {
        return this.g;
    }

    public final void v() {
        s();
        postDelayed(this.C, 600L);
    }

    public final void w() {
        s();
        postDelayed(this.B, 600L);
    }

    public void x() {
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(lz1.b);
            this.d = (ActionBarContainer) findViewById(lz1.c);
            this.e = r(findViewById(lz1.a));
        }
    }

    public final void y() {
        s();
        this.B.run();
    }

    public final boolean z(View view, int i, int i2, int i3, int i4) {
        boolean z;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin != i) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
            z = true;
        } else {
            z = false;
        }
        if (((ViewGroup.MarginLayoutParams) layoutParams).topMargin != i2) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i2;
            z = true;
        }
        if (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin != i3) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i3;
            z = true;
        }
        if (((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin == i4) {
            return z;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i4;
        return true;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public void setIcon(Drawable drawable) {
        x();
        this.e.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }
}
