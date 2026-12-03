package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.b;
import defpackage.cz1;
import defpackage.dh;
import defpackage.ev2;
import defpackage.gv2;
import defpackage.h43;
import defpackage.k00;
import defpackage.zh;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class AppCompatButton extends Button {
    public final dh a;
    public final b b;
    public zh c;
    public b.f d;

    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        gv2.a(this, getContext());
        dh dhVar = new dh(this);
        this.a = dhVar;
        dhVar.e(attributeSet, i);
        b bVar = new b(this);
        this.b = bVar;
        bVar.p(attributeSet, i);
        bVar.c();
        getEmojiTextViewHelper().c(attributeSet, i);
    }

    public static /* synthetic */ void a(AppCompatButton appCompatButton, Typeface typeface) {
        appCompatButton.getClass();
        super.setTypeface(typeface);
    }

    private zh getEmojiTextViewHelper() {
        if (this.c == null) {
            this.c = new zh(this);
        }
        return this.c;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.b();
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (h43.c) {
            return super.getAutoSizeMaxTextSize();
        }
        b bVar = this.b;
        if (bVar != null) {
            return bVar.h();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (h43.c) {
            return super.getAutoSizeMinTextSize();
        }
        b bVar = this.b;
        if (bVar != null) {
            return bVar.i();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (h43.c) {
            return super.getAutoSizeStepGranularity();
        }
        b bVar = this.b;
        if (bVar != null) {
            return bVar.j();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (h43.c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        b bVar = this.b;
        return bVar != null ? bVar.k() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (h43.c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        b bVar = this.b;
        if (bVar != null) {
            return bVar.l();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return ev2.o(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().a();
    }

    public b.f getFontVariationSettingsManager() {
        if (this.d == null) {
            this.d = new b.f(this, new k00() { // from class: eh
                @Override // defpackage.k00
                public final void accept(Object obj) {
                    AppCompatButton.a(this.a, (Typeface) obj);
                }
            });
        }
        return this.d;
    }

    public ColorStateList getSupportBackgroundTintList() {
        dh dhVar = this.a;
        if (dhVar != null) {
            return dhVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        dh dhVar = this.a;
        if (dhVar != null) {
            return dhVar.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.m();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.n();
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().c() : super.getTypeface();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b bVar = this.b;
        if (bVar != null) {
            bVar.s(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        b bVar = this.b;
        if (bVar == null || h43.c || !bVar.o()) {
            return;
        }
        this.b.f();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (h43.c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.x(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (h43.c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.y(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (h43.c) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.z(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(ev2.p(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().e(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().d(str);
    }

    public void setSupportAllCaps(boolean z) {
        b bVar = this.b;
        if (bVar != null) {
            bVar.w(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.b.A(colorStateList);
        this.b.c();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.b.B(mode);
        this.b.c();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        b bVar = this.b;
        if (bVar != null) {
            bVar.u(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (h43.c) {
            super.setTextSize(i, f);
            return;
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.E(i, f);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        if (Build.VERSION.SDK_INT >= 26) {
            getFontVariationSettingsManager().e(typeface);
        } else {
            super.setTypeface(typeface);
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, cz1.q);
    }

    public AppCompatButton(Context context) {
        this(context, null);
    }
}
