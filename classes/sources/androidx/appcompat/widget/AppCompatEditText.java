package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.b;
import defpackage.ai;
import defpackage.bz0;
import defpackage.cz1;
import defpackage.dh;
import defpackage.di;
import defpackage.ev2;
import defpackage.fv2;
import defpackage.gi;
import defpackage.gv2;
import defpackage.j33;
import defpackage.k00;
import defpackage.qm1;
import defpackage.y00;
import defpackage.yh;
import defpackage.za0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class AppCompatEditText extends EditText implements qm1 {
    public final dh a;
    public final b b;
    public final gi c;
    public final fv2 d;
    public final yh e;
    public a f;
    public b.f g;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a {
        public a() {
        }

        public TextClassifier a() {
            return AppCompatEditText.super.getTextClassifier();
        }

        public void b(TextClassifier textClassifier) {
            AppCompatEditText.super.setTextClassifier(textClassifier);
        }
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        gv2.a(this, getContext());
        dh dhVar = new dh(this);
        this.a = dhVar;
        dhVar.e(attributeSet, i);
        b bVar = new b(this);
        this.b = bVar;
        bVar.p(attributeSet, i);
        bVar.c();
        this.c = new gi(this);
        this.d = new fv2();
        yh yhVar = new yh(this);
        this.e = yhVar;
        yhVar.c(attributeSet, i);
        f(yhVar);
    }

    public static /* synthetic */ void b(AppCompatEditText appCompatEditText, Typeface typeface) {
        appCompatEditText.getClass();
        super.setTypeface(typeface);
    }

    private a getSuperCaller() {
        if (this.f == null) {
            this.f = new a();
        }
        return this.f;
    }

    @Override // defpackage.qm1
    public y00 a(y00 y00Var) {
        return this.d.a(this, y00Var);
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

    public void f(yh yhVar) {
        KeyListener keyListener = getKeyListener();
        if (yhVar.b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerA = yhVar.a(keyListener);
            if (keyListenerA == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerA);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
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
        if (this.g == null) {
            this.g = new b.f(this, new k00() { // from class: xh
                @Override // defpackage.k00
                public final void accept(Object obj) {
                    AppCompatEditText.b(this.a, (Typeface) obj);
                }
            });
        }
        return this.g;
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

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        gi giVar;
        return (Build.VERSION.SDK_INT >= 28 || (giVar = this.c) == null) ? getSuperCaller().a() : giVar.a();
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().c() : super.getTypeface();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrU;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.v(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionA = ai.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionA != null && Build.VERSION.SDK_INT <= 30 && (strArrU = j33.u(this)) != null) {
            za0.d(editorInfo, strArrU);
            inputConnectionA = bz0.c(this, inputConnectionA, editorInfo);
        }
        return this.e.d(inputConnectionA, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (di.a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (di.b(this, i)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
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
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        b bVar = this.b;
        if (bVar != null) {
            bVar.t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        b bVar = this.b;
        if (bVar != null) {
            bVar.t();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(ev2.p(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.e(z);
    }

    @Override // android.widget.TextView
    public boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().d(str);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.a(keyListener));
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
    public void setTextClassifier(TextClassifier textClassifier) {
        gi giVar;
        if (Build.VERSION.SDK_INT >= 28 || (giVar = this.c) == null) {
            getSuperCaller().b(textClassifier);
        } else {
            giVar.b(textClassifier);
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

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, cz1.B);
    }

    public AppCompatEditText(Context context) {
        this(context, null);
    }
}
