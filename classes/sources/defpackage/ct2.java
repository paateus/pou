package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import defpackage.e2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ct2 extends ActionMode {
    public final Context a;
    public final e2 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a implements e2.a {
        public final ActionMode.Callback a;
        public final Context b;
        public final ArrayList c = new ArrayList();
        public final gm2 d = new gm2();

        public a(Context context, ActionMode.Callback callback) {
            this.b = context;
            this.a = callback;
        }

        @Override // e2.a
        public boolean a(e2 e2Var, MenuItem menuItem) {
            return this.a.onActionItemClicked(e(e2Var), new xd1(this.b, (ft2) menuItem));
        }

        @Override // e2.a
        public void b(e2 e2Var) {
            this.a.onDestroyActionMode(e(e2Var));
        }

        @Override // e2.a
        public boolean c(e2 e2Var, Menu menu) {
            return this.a.onCreateActionMode(e(e2Var), f(menu));
        }

        @Override // e2.a
        public boolean d(e2 e2Var, Menu menu) {
            return this.a.onPrepareActionMode(e(e2Var), f(menu));
        }

        public ActionMode e(e2 e2Var) {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                ct2 ct2Var = (ct2) this.c.get(i);
                if (ct2Var != null && ct2Var.b == e2Var) {
                    return ct2Var;
                }
            }
            ct2 ct2Var2 = new ct2(this.b, e2Var);
            this.c.add(ct2Var2);
            return ct2Var2;
        }

        public final Menu f(Menu menu) {
            Menu menu2 = (Menu) this.d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            ae1 ae1Var = new ae1(this.b, (dt2) menu);
            this.d.put(menu, ae1Var);
            return ae1Var;
        }
    }

    public ct2(Context context, e2 e2Var) {
        this.a = context;
        this.b = e2Var;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new ae1(this.a, (dt2) this.b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.b.s(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.b.n(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.b.q(i);
    }
}
