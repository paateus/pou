package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class hh {
    public final CompoundButton a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public hh(CompoundButton compoundButton) {
        this.a = compoundButton;
    }

    public void a() {
        Drawable drawableA = zx.a(this.a);
        if (drawableA != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = j80.j(drawableA).mutate();
                if (this.d) {
                    j80.g(drawableMutate, this.b);
                }
                if (this.e) {
                    j80.h(drawableMutate, this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.a.getDrawableState());
                }
                this.a.setButtonDrawable(drawableMutate);
            }
        }
    }

    public ColorStateList b() {
        return this.b;
    }

    public PorterDuff.Mode c() {
        return this.c;
    }

    public void d(AttributeSet attributeSet, int i) {
        int iM;
        int iM2;
        iw2 iw2VarU = iw2.u(this.a.getContext(), attributeSet, c02.W0, i, 0);
        CompoundButton compoundButton = this.a;
        j33.O(compoundButton, compoundButton.getContext(), c02.W0, attributeSet, iw2VarU.q(), i, 0);
        try {
            if (iw2VarU.r(c02.Y0) && (iM2 = iw2VarU.m(c02.Y0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.a;
                    compoundButton2.setButtonDrawable(ei.b(compoundButton2.getContext(), iM2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (iw2VarU.r(c02.X0) && (iM = iw2VarU.m(c02.X0, 0)) != 0) {
                CompoundButton compoundButton3 = this.a;
                compoundButton3.setButtonDrawable(ei.b(compoundButton3.getContext(), iM));
            }
            if (iw2VarU.r(c02.Z0)) {
                zx.b(this.a, iw2VarU.c(c02.Z0));
            }
            if (iw2VarU.r(c02.a1)) {
                zx.c(this.a, k80.d(iw2VarU.j(c02.a1, -1), null));
            }
            iw2VarU.w();
        } catch (Throwable th) {
            iw2VarU.w();
            throw th;
        }
    }

    public void e() {
        if (this.f) {
            this.f = false;
        } else {
            this.f = true;
            a();
        }
    }

    public void f(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.d = true;
        a();
    }

    public void g(PorterDuff.Mode mode) {
        this.c = mode;
        this.e = true;
        a();
    }
}
