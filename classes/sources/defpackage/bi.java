package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class bi {
    public final ImageView a;
    public hw2 b;
    public hw2 c;
    public hw2 d;
    public int e = 0;

    public bi(ImageView imageView) {
        this.a = imageView;
    }

    public final boolean a(Drawable drawable) {
        if (this.d == null) {
            this.d = new hw2();
        }
        hw2 hw2Var = this.d;
        hw2Var.a();
        ColorStateList colorStateListA = ay0.a(this.a);
        if (colorStateListA != null) {
            hw2Var.d = true;
            hw2Var.a = colorStateListA;
        }
        PorterDuff.Mode modeB = ay0.b(this.a);
        if (modeB != null) {
            hw2Var.c = true;
            hw2Var.b = modeB;
        }
        if (!hw2Var.d && !hw2Var.c) {
            return false;
        }
        wh.i(drawable, hw2Var, this.a.getDrawableState());
        return true;
    }

    public void b() {
        if (this.a.getDrawable() != null) {
            this.a.getDrawable().setLevel(this.e);
        }
    }

    public void c() {
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            k80.a(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            hw2 hw2Var = this.c;
            if (hw2Var != null) {
                wh.i(drawable, hw2Var, this.a.getDrawableState());
                return;
            }
            hw2 hw2Var2 = this.b;
            if (hw2Var2 != null) {
                wh.i(drawable, hw2Var2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList d() {
        hw2 hw2Var = this.c;
        if (hw2Var != null) {
            return hw2Var.a;
        }
        return null;
    }

    public PorterDuff.Mode e() {
        hw2 hw2Var = this.c;
        if (hw2Var != null) {
            return hw2Var.b;
        }
        return null;
    }

    public boolean f() {
        return !(this.a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i) {
        int iM;
        iw2 iw2VarU = iw2.u(this.a.getContext(), attributeSet, c02.R, i, 0);
        ImageView imageView = this.a;
        j33.O(imageView, imageView.getContext(), c02.R, attributeSet, iw2VarU.q(), i, 0);
        try {
            Drawable drawable = this.a.getDrawable();
            if (drawable == null && (iM = iw2VarU.m(c02.S, -1)) != -1 && (drawable = ei.b(this.a.getContext(), iM)) != null) {
                this.a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                k80.a(drawable);
            }
            if (iw2VarU.r(c02.T)) {
                ay0.c(this.a, iw2VarU.c(c02.T));
            }
            if (iw2VarU.r(c02.U)) {
                ay0.d(this.a, k80.d(iw2VarU.j(c02.U, -1), null));
            }
            iw2VarU.w();
        } catch (Throwable th) {
            iw2VarU.w();
            throw th;
        }
    }

    public void h(Drawable drawable) {
        this.e = drawable.getLevel();
    }

    public void i(int i) {
        ImageView imageView = this.a;
        if (i != 0) {
            Drawable drawableB = ei.b(imageView.getContext(), i);
            if (drawableB != null) {
                k80.a(drawableB);
            }
            this.a.setImageDrawable(drawableB);
        } else {
            imageView.setImageDrawable(null);
        }
        c();
    }

    public void j(ColorStateList colorStateList) {
        if (this.c == null) {
            this.c = new hw2();
        }
        hw2 hw2Var = this.c;
        hw2Var.a = colorStateList;
        hw2Var.d = true;
        c();
    }

    public void k(PorterDuff.Mode mode) {
        if (this.c == null) {
            this.c = new hw2();
        }
        hw2 hw2Var = this.c;
        hw2Var.b = mode;
        hw2Var.c = true;
        c();
    }

    public final boolean l() {
        return this.b != null;
    }
}
