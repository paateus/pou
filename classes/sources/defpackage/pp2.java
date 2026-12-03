package defpackage;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import defpackage.e2;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class pp2 extends e2 implements e.a {
    public Context c;
    public ActionBarContextView d;
    public e2.a e;
    public WeakReference f;
    public boolean g;
    public boolean h;
    public e i;

    public pp2(Context context, ActionBarContextView actionBarContextView, e2.a aVar, boolean z) {
        this.c = context;
        this.d = actionBarContextView;
        this.e = aVar;
        e eVarT = new e(actionBarContextView.getContext()).T(1);
        this.i = eVarT;
        eVarT.S(this);
        this.h = z;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(e eVar, MenuItem menuItem) {
        return this.e.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(e eVar) {
        k();
        this.d.l();
    }

    @Override // defpackage.e2
    public void c() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.e.b(this);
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
        return this.i;
    }

    @Override // defpackage.e2
    public MenuInflater f() {
        return new et2(this.d.getContext());
    }

    @Override // defpackage.e2
    public CharSequence g() {
        return this.d.getSubtitle();
    }

    @Override // defpackage.e2
    public CharSequence i() {
        return this.d.getTitle();
    }

    @Override // defpackage.e2
    public void k() {
        this.e.d(this, this.i);
    }

    @Override // defpackage.e2
    public boolean l() {
        return this.d.j();
    }

    @Override // defpackage.e2
    public void m(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.e2
    public void n(int i) {
        o(this.c.getString(i));
    }

    @Override // defpackage.e2
    public void o(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // defpackage.e2
    public void q(int i) {
        r(this.c.getString(i));
    }

    @Override // defpackage.e2
    public void r(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // defpackage.e2
    public void s(boolean z) {
        super.s(z);
        this.d.setTitleOptional(z);
    }
}
