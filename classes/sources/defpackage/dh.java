package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class dh {
    public final View a;
    public hw2 d;
    public hw2 e;
    public hw2 f;
    public int c = -1;
    public final wh b = wh.b();

    public dh(View view) {
        this.a = view;
    }

    public final boolean a(Drawable drawable) {
        if (this.f == null) {
            this.f = new hw2();
        }
        hw2 hw2Var = this.f;
        hw2Var.a();
        ColorStateList colorStateListM = j33.m(this.a);
        if (colorStateListM != null) {
            hw2Var.d = true;
            hw2Var.a = colorStateListM;
        }
        PorterDuff.Mode modeN = j33.n(this.a);
        if (modeN != null) {
            hw2Var.c = true;
            hw2Var.b = modeN;
        }
        if (!hw2Var.d && !hw2Var.c) {
            return false;
        }
        wh.i(drawable, hw2Var, this.a.getDrawableState());
        return true;
    }

    public void b() {
        Drawable background = this.a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            hw2 hw2Var = this.e;
            if (hw2Var != null) {
                wh.i(background, hw2Var, this.a.getDrawableState());
                return;
            }
            hw2 hw2Var2 = this.d;
            if (hw2Var2 != null) {
                wh.i(background, hw2Var2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList c() {
        hw2 hw2Var = this.e;
        if (hw2Var != null) {
            return hw2Var.a;
        }
        return null;
    }

    public PorterDuff.Mode d() {
        hw2 hw2Var = this.e;
        if (hw2Var != null) {
            return hw2Var.b;
        }
        return null;
    }

    public void e(AttributeSet attributeSet, int i) {
        iw2 iw2VarU = iw2.u(this.a.getContext(), attributeSet, c02.M3, i, 0);
        View view = this.a;
        j33.O(view, view.getContext(), c02.M3, attributeSet, iw2VarU.q(), i, 0);
        try {
            if (iw2VarU.r(c02.N3)) {
                this.c = iw2VarU.m(c02.N3, -1);
                ColorStateList colorStateListF = this.b.f(this.a.getContext(), this.c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (iw2VarU.r(c02.O3)) {
                j33.U(this.a, iw2VarU.c(c02.O3));
            }
            if (iw2VarU.r(c02.P3)) {
                j33.V(this.a, k80.d(iw2VarU.j(c02.P3, -1), null));
            }
            iw2VarU.w();
        } catch (Throwable th) {
            iw2VarU.w();
            throw th;
        }
    }

    public void f(Drawable drawable) {
        this.c = -1;
        h(null);
        b();
    }

    public void g(int i) {
        this.c = i;
        wh whVar = this.b;
        h(whVar != null ? whVar.f(this.a.getContext(), i) : null);
        b();
    }

    public void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new hw2();
            }
            hw2 hw2Var = this.d;
            hw2Var.a = colorStateList;
            hw2Var.d = true;
        } else {
            this.d = null;
        }
        b();
    }

    public void i(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new hw2();
        }
        hw2 hw2Var = this.e;
        hw2Var.a = colorStateList;
        hw2Var.d = true;
        b();
    }

    public void j(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new hw2();
        }
        hw2 hw2Var = this.e;
        hw2Var.b = mode;
        hw2Var.c = true;
        b();
    }

    public final boolean k() {
        return this.d != null;
    }
}
