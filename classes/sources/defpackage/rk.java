package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class rk {
    public final Context a;
    public gm2 b;
    public gm2 c;

    public rk(Context context) {
        this.a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof ft2)) {
            return menuItem;
        }
        ft2 ft2Var = (ft2) menuItem;
        if (this.b == null) {
            this.b = new gm2();
        }
        MenuItem menuItem2 = (MenuItem) this.b.get(ft2Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        xd1 xd1Var = new xd1(this.a, ft2Var);
        this.b.put(ft2Var, xd1Var);
        return xd1Var;
    }

    public final void e() {
        gm2 gm2Var = this.b;
        if (gm2Var != null) {
            gm2Var.clear();
        }
        gm2 gm2Var2 = this.c;
        if (gm2Var2 != null) {
            gm2Var2.clear();
        }
    }

    public final void f(int i) {
        if (this.b == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.b.size()) {
            if (((ft2) this.b.g(i2)).getGroupId() == i) {
                this.b.h(i2);
                i2--;
            }
            i2++;
        }
    }

    public final void g(int i) {
        if (this.b == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            if (((ft2) this.b.g(i2)).getItemId() == i) {
                this.b.h(i2);
                return;
            }
        }
    }

    public final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }
}
