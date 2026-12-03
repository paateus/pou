package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import defpackage.cz1;
import defpackage.dh;
import defpackage.ei;
import defpackage.gv2;
import defpackage.hh;
import defpackage.zh;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class AppCompatRadioButton extends RadioButton {
    public final hh a;
    public final dh b;
    public final b c;
    public zh d;

    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        gv2.a(this, getContext());
        hh hhVar = new hh(this);
        this.a = hhVar;
        hhVar.d(attributeSet, i);
        dh dhVar = new dh(this);
        this.b = dhVar;
        dhVar.e(attributeSet, i);
        b bVar = new b(this);
        this.c = bVar;
        bVar.p(attributeSet, i);
        getEmojiTextViewHelper().c(attributeSet, i);
    }

    private zh getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new zh(this);
        }
        return this.d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        dh dhVar = this.b;
        if (dhVar != null) {
            dhVar.b();
        }
        b bVar = this.c;
        if (bVar != null) {
            bVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        dh dhVar = this.b;
        if (dhVar != null) {
            return dhVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        dh dhVar = this.b;
        if (dhVar != null) {
            return dhVar.d();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        hh hhVar = this.a;
        if (hhVar != null) {
            return hhVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        hh hhVar = this.a;
        if (hhVar != null) {
            return hhVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.m();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.n();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        dh dhVar = this.b;
        if (dhVar != null) {
            dhVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        dh dhVar = this.b;
        if (dhVar != null) {
            dhVar.g(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(ei.b(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        b bVar = this.c;
        if (bVar != null) {
            bVar.t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        b bVar = this.c;
        if (bVar != null) {
            bVar.t();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().e(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        dh dhVar = this.b;
        if (dhVar != null) {
            dhVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        dh dhVar = this.b;
        if (dhVar != null) {
            dhVar.j(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        hh hhVar = this.a;
        if (hhVar != null) {
            hhVar.f(colorStateList);
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        hh hhVar = this.a;
        if (hhVar != null) {
            hhVar.g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.c.A(colorStateList);
        this.c.c();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.c.B(mode);
        this.c.c();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        hh hhVar = this.a;
        if (hhVar != null) {
            hhVar.e();
        }
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, cz1.G);
    }

    public AppCompatRadioButton(Context context) {
        this(context, null);
    }
}
