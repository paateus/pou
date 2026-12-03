package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.Toolbar;
import defpackage.c02;
import defpackage.cz1;
import defpackage.d2;
import defpackage.ei;
import defpackage.iw2;
import defpackage.j33;
import defpackage.kz1;
import defpackage.lz1;
import defpackage.w33;
import defpackage.y40;
import defpackage.yz1;
import defpackage.z33;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class c implements y40 {
    public Toolbar a;
    public int b;
    public View c;
    public View d;
    public Drawable e;
    public Drawable f;
    public Drawable g;
    public boolean h;
    public CharSequence i;
    public CharSequence j;
    public CharSequence k;
    public Window.Callback l;
    public boolean m;
    public androidx.appcompat.widget.a n;
    public int o;
    public int p;
    public Drawable q;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements View.OnClickListener {
        public final d2 a;

        public a() {
            this.a = new d2(c.this.a.getContext(), 0, R.id.home, 0, 0, c.this.i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c cVar = c.this;
            Window.Callback callback = cVar.l;
            if (callback == null || !cVar.m) {
                return;
            }
            callback.onMenuItemSelected(0, this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends z33 {
        public boolean a = false;
        public final /* synthetic */ int b;

        public b(int i) {
            this.b = i;
        }

        @Override // defpackage.z33, defpackage.y33
        public void a(View view) {
            this.a = true;
        }

        @Override // defpackage.y33
        public void b(View view) {
            if (this.a) {
                return;
            }
            c.this.a.setVisibility(this.b);
        }

        @Override // defpackage.z33, defpackage.y33
        public void c(View view) {
            c.this.a.setVisibility(0);
        }
    }

    public c(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.o = 0;
        this.p = 0;
        this.a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.g = toolbar.getNavigationIcon();
        iw2 iw2VarU = iw2.u(toolbar.getContext(), null, c02.a, cz1.c, 0);
        this.q = iw2VarU.f(c02.l);
        if (z) {
            CharSequence charSequenceO = iw2VarU.o(c02.r);
            if (!TextUtils.isEmpty(charSequenceO)) {
                A(charSequenceO);
            }
            CharSequence charSequenceO2 = iw2VarU.o(c02.p);
            if (!TextUtils.isEmpty(charSequenceO2)) {
                z(charSequenceO2);
            }
            Drawable drawableF = iw2VarU.f(c02.n);
            if (drawableF != null) {
                v(drawableF);
            }
            Drawable drawableF2 = iw2VarU.f(c02.m);
            if (drawableF2 != null) {
                setIcon(drawableF2);
            }
            if (this.g == null && (drawable = this.q) != null) {
                y(drawable);
            }
            i(iw2VarU.j(c02.h, 0));
            int iM = iw2VarU.m(c02.g, 0);
            if (iM != 0) {
                t(LayoutInflater.from(this.a.getContext()).inflate(iM, (ViewGroup) this.a, false));
                i(this.b | 16);
            }
            int iL = iw2VarU.l(c02.j, 0);
            if (iL > 0) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = iL;
                this.a.setLayoutParams(layoutParams);
            }
            int iD = iw2VarU.d(c02.f, -1);
            int iD2 = iw2VarU.d(c02.e, -1);
            if (iD >= 0 || iD2 >= 0) {
                this.a.setContentInsetsRelative(Math.max(iD, 0), Math.max(iD2, 0));
            }
            int iM2 = iw2VarU.m(c02.s, 0);
            if (iM2 != 0) {
                Toolbar toolbar2 = this.a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), iM2);
            }
            int iM3 = iw2VarU.m(c02.q, 0);
            if (iM3 != 0) {
                Toolbar toolbar3 = this.a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), iM3);
            }
            int iM4 = iw2VarU.m(c02.o, 0);
            if (iM4 != 0) {
                this.a.setPopupTheme(iM4);
            }
        } else {
            this.b = s();
        }
        iw2VarU.w();
        u(i);
        this.k = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new a());
    }

    public void A(CharSequence charSequence) {
        this.h = true;
        B(charSequence);
    }

    public final void B(CharSequence charSequence) {
        this.i = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setTitle(charSequence);
            if (this.h) {
                j33.S(this.a.getRootView(), charSequence);
            }
        }
    }

    public final void C() {
        if ((this.b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.k);
            Toolbar toolbar = this.a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.p);
            } else {
                toolbar.setNavigationContentDescription(this.k);
            }
        }
    }

    public final void D() {
        int i = this.b & 4;
        Toolbar toolbar = this.a;
        if (i == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        Drawable drawable = this.g;
        if (drawable == null) {
            drawable = this.q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    public final void E() {
        Drawable drawable;
        int i = this.b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f) == null) {
            drawable = this.e;
        }
        this.a.setLogo(drawable);
    }

    @Override // defpackage.y40
    public boolean a() {
        return this.a.B();
    }

    @Override // defpackage.y40
    public boolean b() {
        return this.a.d();
    }

    @Override // defpackage.y40
    public boolean c() {
        return this.a.A();
    }

    @Override // defpackage.y40
    public void collapseActionView() {
        this.a.e();
    }

    @Override // defpackage.y40
    public boolean d() {
        return this.a.w();
    }

    @Override // defpackage.y40
    public boolean e() {
        return this.a.L();
    }

    @Override // defpackage.y40
    public void f() {
        this.a.f();
    }

    @Override // defpackage.y40
    public void g(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.a;
            if (parent == toolbar) {
                toolbar.removeView(this.c);
            }
        }
        this.c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.o != 2) {
            return;
        }
        this.a.addView(scrollingTabContainerView, 0);
        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        layoutParams.a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // defpackage.y40
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // defpackage.y40
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // defpackage.y40
    public boolean h() {
        return this.a.v();
    }

    @Override // defpackage.y40
    public void i(int i) {
        View view;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    C();
                }
                D();
            }
            if ((i2 & 3) != 0) {
                E();
            }
            if ((i2 & 8) != 0) {
                int i3 = i & 8;
                Toolbar toolbar = this.a;
                if (i3 != 0) {
                    toolbar.setTitle(this.i);
                    this.a.setSubtitle(this.j);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    this.a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.d) == null) {
                return;
            }
            int i4 = i & 16;
            Toolbar toolbar2 = this.a;
            if (i4 != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    @Override // defpackage.y40
    public void j(int i) {
        v(i != 0 ? ei.b(getContext(), i) : null);
    }

    @Override // defpackage.y40
    public int k() {
        return this.o;
    }

    @Override // defpackage.y40
    public w33 l(int i, long j) {
        return j33.c(this.a).b(i == 0 ? 1.0f : 0.0f).e(j).g(new b(i));
    }

    @Override // defpackage.y40
    public void m(int i) {
        this.a.setVisibility(i);
    }

    @Override // defpackage.y40
    public int o() {
        return this.b;
    }

    @Override // defpackage.y40
    public void p() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // defpackage.y40
    public void q() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // defpackage.y40
    public void r(boolean z) {
        this.a.setCollapsible(z);
    }

    public final int s() {
        if (this.a.getNavigationIcon() == null) {
            return 11;
        }
        this.q = this.a.getNavigationIcon();
        return 15;
    }

    @Override // defpackage.y40
    public void setIcon(int i) {
        setIcon(i != 0 ? ei.b(getContext(), i) : null);
    }

    @Override // defpackage.y40
    public void setMenu(Menu menu, i.a aVar) {
        if (this.n == null) {
            androidx.appcompat.widget.a aVar2 = new androidx.appcompat.widget.a(this.a.getContext());
            this.n = aVar2;
            aVar2.q(lz1.g);
        }
        this.n.g(aVar);
        this.a.setMenu((e) menu, this.n);
    }

    @Override // defpackage.y40
    public void setMenuPrepared() {
        this.m = true;
    }

    @Override // defpackage.y40
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // defpackage.y40
    public void setWindowTitle(CharSequence charSequence) {
        if (this.h) {
            return;
        }
        B(charSequence);
    }

    public void t(View view) {
        View view2 = this.d;
        if (view2 != null && (this.b & 16) != 0) {
            this.a.removeView(view2);
        }
        this.d = view;
        if (view == null || (this.b & 16) == 0) {
            return;
        }
        this.a.addView(view);
    }

    public void u(int i) {
        if (i == this.p) {
            return;
        }
        this.p = i;
        if (TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
            w(this.p);
        }
    }

    public void v(Drawable drawable) {
        this.f = drawable;
        E();
    }

    public void w(int i) {
        x(i == 0 ? null : getContext().getString(i));
    }

    public void x(CharSequence charSequence) {
        this.k = charSequence;
        C();
    }

    public void y(Drawable drawable) {
        this.g = drawable;
        D();
    }

    public void z(CharSequence charSequence) {
        this.j = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setSubtitle(charSequence);
        }
    }

    @Override // defpackage.y40
    public void setIcon(Drawable drawable) {
        this.e = drawable;
        E();
    }

    @Override // defpackage.y40
    public void n(boolean z) {
    }

    public c(Toolbar toolbar, boolean z) {
        this(toolbar, z, yz1.a, kz1.n);
    }
}
