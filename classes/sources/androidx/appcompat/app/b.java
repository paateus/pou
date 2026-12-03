package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import defpackage.a43;
import defpackage.ae3;
import defpackage.c02;
import defpackage.c2;
import defpackage.cz1;
import defpackage.e2;
import defpackage.et2;
import defpackage.j33;
import defpackage.lz1;
import defpackage.w33;
import defpackage.x33;
import defpackage.y33;
import defpackage.y40;
import defpackage.z33;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class b extends ActionBar implements ActionBarOverlayLayout.d {
    public static final Interpolator E = new AccelerateInterpolator();
    public static final Interpolator F = new DecelerateInterpolator();
    public boolean A;
    public Context a;
    public Context b;
    public Activity c;
    public ActionBarOverlayLayout d;
    public ActionBarContainer e;
    public y40 f;
    public ActionBarContextView g;
    public View h;
    public ScrollingTabContainerView i;
    public boolean l;
    public d m;
    public e2 n;
    public e2.a o;
    public boolean p;
    public boolean r;
    public boolean u;
    public boolean v;
    public boolean w;
    public x33 y;
    public boolean z;
    public ArrayList j = new ArrayList();
    public int k = -1;
    public ArrayList q = new ArrayList();
    public int s = 0;
    public boolean t = true;
    public boolean x = true;
    public final y33 B = new a();
    public final y33 C = new C0004b();
    public final a43 D = new c();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends z33 {
        public a() {
        }

        @Override // defpackage.y33
        public void b(View view) {
            View view2;
            b bVar = b.this;
            if (bVar.t && (view2 = bVar.h) != null) {
                view2.setTranslationY(0.0f);
                b.this.e.setTranslationY(0.0f);
            }
            b.this.e.setVisibility(8);
            b.this.e.setTransitioning(false);
            b bVar2 = b.this;
            bVar2.y = null;
            bVar2.w();
            ActionBarOverlayLayout actionBarOverlayLayout = b.this.d;
            if (actionBarOverlayLayout != null) {
                j33.N(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: androidx.appcompat.app.b$b, reason: collision with other inner class name */
    public class C0004b extends z33 {
        public C0004b() {
        }

        @Override // defpackage.y33
        public void b(View view) {
            b bVar = b.this;
            bVar.y = null;
            bVar.e.requestLayout();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements a43 {
        public c() {
        }

        @Override // defpackage.a43
        public void a(View view) {
            ((View) b.this.e.getParent()).invalidate();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d extends e2 implements e.a {
        public final Context c;
        public final e d;
        public e2.a e;
        public WeakReference f;

        public d(Context context, e2.a aVar) {
            this.c = context;
            this.e = aVar;
            e eVarT = new e(context).T(1);
            this.d = eVarT;
            eVarT.S(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(e eVar, MenuItem menuItem) {
            e2.a aVar = this.e;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(e eVar) {
            if (this.e == null) {
                return;
            }
            k();
            b.this.g.l();
        }

        @Override // defpackage.e2
        public void c() {
            b bVar = b.this;
            if (bVar.m != this) {
                return;
            }
            if (b.v(bVar.u, bVar.v, false)) {
                this.e.b(this);
            } else {
                b bVar2 = b.this;
                bVar2.n = this;
                bVar2.o = this.e;
            }
            this.e = null;
            b.this.u(false);
            b.this.g.g();
            b bVar3 = b.this;
            bVar3.d.setHideOnContentScrollEnabled(bVar3.A);
            b.this.m = null;
        }

        @Override // defpackage.e2
        public View d() {
            WeakReference weakReference = this.f;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // defpackage.e2
        public Menu e() {
            return this.d;
        }

        @Override // defpackage.e2
        public MenuInflater f() {
            return new et2(this.c);
        }

        @Override // defpackage.e2
        public CharSequence g() {
            return b.this.g.getSubtitle();
        }

        @Override // defpackage.e2
        public CharSequence i() {
            return b.this.g.getTitle();
        }

        @Override // defpackage.e2
        public void k() {
            if (b.this.m != this) {
                return;
            }
            this.d.e0();
            try {
                this.e.d(this, this.d);
            } finally {
                this.d.d0();
            }
        }

        @Override // defpackage.e2
        public boolean l() {
            return b.this.g.j();
        }

        @Override // defpackage.e2
        public void m(View view) {
            b.this.g.setCustomView(view);
            this.f = new WeakReference(view);
        }

        @Override // defpackage.e2
        public void n(int i) {
            o(b.this.a.getResources().getString(i));
        }

        @Override // defpackage.e2
        public void o(CharSequence charSequence) {
            b.this.g.setSubtitle(charSequence);
        }

        @Override // defpackage.e2
        public void q(int i) {
            r(b.this.a.getResources().getString(i));
        }

        @Override // defpackage.e2
        public void r(CharSequence charSequence) {
            b.this.g.setTitle(charSequence);
        }

        @Override // defpackage.e2
        public void s(boolean z) {
            super.s(z);
            b.this.g.setTitleOptional(z);
        }

        public boolean t() {
            this.d.e0();
            try {
                return this.e.c(this, this.d);
            } finally {
                this.d.d0();
            }
        }
    }

    public b(Activity activity, boolean z) {
        this.c = activity;
        View decorView = activity.getWindow().getDecorView();
        C(decorView);
        if (z) {
            return;
        }
        this.h = decorView.findViewById(R.id.content);
    }

    public static boolean v(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    public int A() {
        return this.f.k();
    }

    public final void B() {
        if (this.w) {
            this.w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            L(false);
        }
    }

    public final void C(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(lz1.q);
        this.d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f = z(view.findViewById(lz1.a));
        this.g = (ActionBarContextView) view.findViewById(lz1.f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(lz1.c);
        this.e = actionBarContainer;
        y40 y40Var = this.f;
        if (y40Var == null || this.g == null || actionBarContainer == null) {
            t72.a(getClass().getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        this.a = y40Var.getContext();
        boolean z = (this.f.o() & 4) != 0;
        if (z) {
            this.l = true;
        }
        c2 c2VarB = c2.b(this.a);
        I(c2VarB.a() || z);
        G(c2VarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, c02.a, cz1.c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(c02.k, false)) {
            H(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(c02.i, 0);
        if (dimensionPixelSize != 0) {
            F(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void D(boolean z) {
        E(z ? 4 : 0, 4);
    }

    public void E(int i, int i2) {
        int iO = this.f.o();
        if ((i2 & 4) != 0) {
            this.l = true;
        }
        this.f.i((i & i2) | ((~i2) & iO));
    }

    public void F(float f) {
        j33.W(this.e, f);
    }

    public final void G(boolean z) {
        this.r = z;
        if (z) {
            this.e.setTabContainer(null);
            this.f.g(this.i);
        } else {
            this.f.g(null);
            this.e.setTabContainer(this.i);
        }
        boolean z2 = A() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.i;
        if (scrollingTabContainerView != null) {
            if (z2) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.d;
                if (actionBarOverlayLayout != null) {
                    j33.N(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f.r(!this.r && z2);
        this.d.setHasNonEmbeddedTabs(!this.r && z2);
    }

    public void H(boolean z) {
        if (z && !this.d.u()) {
            t72.a("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        } else {
            this.A = z;
            this.d.setHideOnContentScrollEnabled(z);
        }
    }

    public void I(boolean z) {
        this.f.n(z);
    }

    public final boolean J() {
        return this.e.isLaidOut();
    }

    public final void K() {
        if (this.w) {
            return;
        }
        this.w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        L(false);
    }

    public final void L(boolean z) {
        boolean zV = v(this.u, this.v, this.w);
        boolean z2 = this.x;
        if (zV) {
            if (z2) {
                return;
            }
            this.x = true;
            y(z);
            return;
        }
        if (z2) {
            this.x = false;
            x(z);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.v) {
            this.v = false;
            L(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z) {
        this.t = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.v) {
            return;
        }
        this.v = true;
        L(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        x33 x33Var = this.y;
        if (x33Var != null) {
            x33Var.a();
            this.y = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean g() {
        y40 y40Var = this.f;
        if (y40Var == null || !y40Var.h()) {
            return false;
        }
        this.f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(boolean z) {
        if (z == this.p) {
            return;
        }
        this.p = z;
        if (this.q.size() <= 0) {
            return;
        }
        ae3.a(this.q.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.ActionBar
    public int i() {
        return this.f.o();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context j() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(cz1.g, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void l(Configuration configuration) {
        G(c2.b(this.a).g());
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean n(int i, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i) {
        this.s = i;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void q(boolean z) {
        if (this.l) {
            return;
        }
        D(z);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void r(boolean z) {
        x33 x33Var;
        this.z = z;
        if (z || (x33Var = this.y) == null) {
            return;
        }
        x33Var.a();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s(CharSequence charSequence) {
        this.f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public e2 t(e2.a aVar) {
        d dVar = this.m;
        if (dVar != null) {
            dVar.c();
        }
        this.d.setHideOnContentScrollEnabled(false);
        this.g.k();
        d dVar2 = new d(this.g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.m = dVar2;
        dVar2.k();
        this.g.h(dVar2);
        u(true);
        return dVar2;
    }

    public void u(boolean z) {
        w33 w33VarF;
        w33 w33VarF2;
        if (z) {
            K();
        } else {
            B();
        }
        if (!J()) {
            y40 y40Var = this.f;
            if (z) {
                y40Var.m(4);
                this.g.setVisibility(0);
                return;
            } else {
                y40Var.m(0);
                this.g.setVisibility(8);
                return;
            }
        }
        y40 y40Var2 = this.f;
        if (z) {
            w33VarF = y40Var2.l(4, 100L);
            w33VarF2 = this.g.f(0, 200L);
        } else {
            w33 w33VarL = y40Var2.l(0, 200L);
            w33VarF = this.g.f(8, 100L);
            w33VarF2 = w33VarL;
        }
        x33 x33Var = new x33();
        x33Var.d(w33VarF, w33VarF2);
        x33Var.h();
    }

    public void w() {
        e2.a aVar = this.o;
        if (aVar != null) {
            aVar.b(this.n);
            this.n = null;
            this.o = null;
        }
    }

    public void x(boolean z) {
        View view;
        x33 x33Var = this.y;
        if (x33Var != null) {
            x33Var.a();
        }
        if (this.s != 0 || (!this.z && !z)) {
            this.B.b(null);
            return;
        }
        this.e.setAlpha(1.0f);
        this.e.setTransitioning(true);
        x33 x33Var2 = new x33();
        float f = -this.e.getHeight();
        if (z) {
            this.e.getLocationInWindow(new int[]{0, 0});
            f -= r5[1];
        }
        w33 w33VarL = j33.c(this.e).l(f);
        w33VarL.j(this.D);
        x33Var2.c(w33VarL);
        if (this.t && (view = this.h) != null) {
            x33Var2.c(j33.c(view).l(f));
        }
        x33Var2.f(E);
        x33Var2.e(250L);
        x33Var2.g(this.B);
        this.y = x33Var2;
        x33Var2.h();
    }

    public void y(boolean z) {
        View view;
        View view2;
        x33 x33Var = this.y;
        if (x33Var != null) {
            x33Var.a();
        }
        this.e.setVisibility(0);
        if (this.s == 0 && (this.z || z)) {
            this.e.setTranslationY(0.0f);
            float f = -this.e.getHeight();
            if (z) {
                this.e.getLocationInWindow(new int[]{0, 0});
                f -= r5[1];
            }
            this.e.setTranslationY(f);
            x33 x33Var2 = new x33();
            w33 w33VarL = j33.c(this.e).l(0.0f);
            w33VarL.j(this.D);
            x33Var2.c(w33VarL);
            if (this.t && (view2 = this.h) != null) {
                view2.setTranslationY(f);
                x33Var2.c(j33.c(this.h).l(0.0f));
            }
            x33Var2.f(F);
            x33Var2.e(250L);
            x33Var2.g(this.C);
            this.y = x33Var2;
            x33Var2.h();
        } else {
            this.e.setAlpha(1.0f);
            this.e.setTranslationY(0.0f);
            if (this.t && (view = this.h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            j33.N(actionBarOverlayLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final y40 z(View view) {
        if (view instanceof y40) {
            return (y40) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of ".concat(view != 0 ? view.getClass().getSimpleName() : "null"));
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    public b(Dialog dialog) {
        C(dialog.getWindow().getDecorView());
    }
}
