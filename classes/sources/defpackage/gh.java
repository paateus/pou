package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class gh {
    public final CheckedTextView a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public gh(CheckedTextView checkedTextView) {
        this.a = checkedTextView;
    }

    public void a() {
        Drawable drawableA = at.a(this.a);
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
                this.a.setCheckMarkDrawable(drawableMutate);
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
        iw2 iw2VarU = iw2.u(this.a.getContext(), attributeSet, c02.R0, i, 0);
        CheckedTextView checkedTextView = this.a;
        j33.O(checkedTextView, checkedTextView.getContext(), c02.R0, attributeSet, iw2VarU.q(), i, 0);
        try {
            if (iw2VarU.r(c02.T0) && (iM2 = iw2VarU.m(c02.T0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.a;
                    checkedTextView2.setCheckMarkDrawable(ei.b(checkedTextView2.getContext(), iM2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (iw2VarU.r(c02.S0) && (iM = iw2VarU.m(c02.S0, 0)) != 0) {
                CheckedTextView checkedTextView3 = this.a;
                checkedTextView3.setCheckMarkDrawable(ei.b(checkedTextView3.getContext(), iM));
            }
            if (iw2VarU.r(c02.U0)) {
                at.b(this.a, iw2VarU.c(c02.U0));
            }
            if (iw2VarU.r(c02.V0)) {
                at.c(this.a, k80.d(iw2VarU.j(c02.V0, -1), null));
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
