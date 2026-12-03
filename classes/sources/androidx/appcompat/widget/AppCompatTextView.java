package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.b;
import defpackage.ae3;
import defpackage.ai;
import defpackage.dh;
import defpackage.ei;
import defpackage.ev2;
import defpackage.gi;
import defpackage.gv2;
import defpackage.h43;
import defpackage.k00;
import defpackage.ny2;
import defpackage.ou1;
import defpackage.zh;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class AppCompatTextView extends TextView {
    public final dh a;
    public final androidx.appcompat.widget.b b;
    public final gi c;
    public zh d;
    public boolean e;
    public a f;
    public Future g;
    public b.f h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface a {
        void a(int[] iArr, int i);

        int[] b();

        TextClassifier c();

        int d();

        void e(TextClassifier textClassifier);

        void f(int i);

        void g(int i, int i2, int i3, int i4);

        int h();

        int i();

        void j(int i);

        int k();

        void l(int i);

        void m(int i, float f);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c extends b {
        public c() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.b, androidx.appcompat.widget.AppCompatTextView.a
        public void f(int i) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.b, androidx.appcompat.widget.AppCompatTextView.a
        public void j(int i) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d extends c {
        public d() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.b, androidx.appcompat.widget.AppCompatTextView.a
        public void m(int i, float f) {
            AppCompatTextView.super.setLineHeight(i, f);
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = false;
        this.f = null;
        gv2.a(this, getContext());
        dh dhVar = new dh(this);
        this.a = dhVar;
        dhVar.e(attributeSet, i);
        androidx.appcompat.widget.b bVar = new androidx.appcompat.widget.b(this);
        this.b = bVar;
        bVar.p(attributeSet, i);
        bVar.c();
        this.c = new gi(this);
        getEmojiTextViewHelper().c(attributeSet, i);
    }

    public static /* synthetic */ void e(AppCompatTextView appCompatTextView, Typeface typeface) {
        appCompatTextView.getClass();
        super.setTypeface(typeface);
    }

    private zh getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new zh(this);
        }
        return this.d;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        dh dhVar = this.a;
        if (dhVar != null) {
            dhVar.b();
        }
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (h43.c) {
            return getSuperCaller().d();
        }
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            return bVar.h();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (h43.c) {
            return getSuperCaller().i();
        }
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            return bVar.i();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (h43.c) {
            return getSuperCaller().k();
        }
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            return bVar.j();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (h43.c) {
            return getSuperCaller().b();
        }
        androidx.appcompat.widget.b bVar = this.b;
        return bVar != null ? bVar.k() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (h43.c) {
            return getSuperCaller().h() == 1 ? 1 : 0;
        }
        androidx.appcompat.widget.b bVar = this.b;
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
    public int getFirstBaselineToTopHeight() {
        return ev2.a(this);
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().a();
    }

    public b.f getFontVariationSettingsManager() {
        if (this.h == null) {
            this.h = new b.f(this, new k00() { // from class: ii
                @Override // defpackage.k00
                public final void accept(Object obj) {
                    AppCompatTextView.e(this.a, (Typeface) obj);
                }
            });
        }
        return this.h;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return ev2.b(this);
    }

    public a getSuperCaller() {
        if (this.f == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                this.f = new d();
            } else if (i >= 28) {
                this.f = new c();
            } else if (i >= 26) {
                this.f = new b();
            }
        }
        return this.f;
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
    public CharSequence getText() {
        t();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        gi giVar;
        return (Build.VERSION.SDK_INT >= 28 || (giVar = this.c) == null) ? getSuperCaller().c() : giVar.a();
    }

    public ou1.a getTextMetricsParamsCompat() {
        return ev2.e(this);
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().c() : super.getTypeface();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.v(this, inputConnectionOnCreateInputConnection, editorInfo);
        return ai.a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.s(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        t();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        androidx.appcompat.widget.b bVar = this.b;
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
            getSuperCaller().g(i, i2, i3, i4);
            return;
        }
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.x(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (h43.c) {
            getSuperCaller().a(iArr, i);
            return;
        }
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.y(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (h43.c) {
            getSuperCaller().l(i);
            return;
        }
        androidx.appcompat.widget.b bVar = this.b;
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
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? ei.b(context, i) : null, i2 != 0 ? ei.b(context, i2) : null, i3 != 0 ? ei.b(context, i3) : null, i4 != 0 ? ei.b(context, i4) : null);
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? ei.b(context, i) : null, i2 != 0 ? ei.b(context, i2) : null, i3 != 0 ? ei.b(context, i3) : null, i4 != 0 ? ei.b(context, i4) : null);
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.t();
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
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().j(i);
        } else {
            ev2.h(this, i);
        }
    }

    @Override // android.widget.TextView
    public boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().d(str);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i);
        } else {
            ev2.i(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i, float f) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().m(i, f);
        } else {
            ev2.k(this, i, f);
        }
    }

    public void setPrecomputedText(ou1 ou1Var) {
        ev2.l(this, ou1Var);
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
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.u(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        gi giVar;
        if (Build.VERSION.SDK_INT >= 28 || (giVar = this.c) == null) {
            getSuperCaller().e(textClassifier);
        } else {
            giVar.b(textClassifier);
        }
    }

    public void setTextFuture(Future<ou1> future) {
        this.g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(ou1.a aVar) {
        ev2.n(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (h43.c) {
            super.setTextSize(i, f);
            return;
        }
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.E(i, f);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        if (this.e) {
            return;
        }
        if (typeface != null && i > 0) {
            typeface = ny2.a(getContext(), typeface, i);
        }
        this.e = true;
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.e = false;
        }
    }

    public final void t() {
        Future future = this.g;
        if (future != null) {
            try {
                this.g = null;
                ae3.a(future.get());
                ev2.l(this, null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        ev2.j(this, i);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements a {
        public b() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void a(int[] iArr, int i) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int[] b() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public TextClassifier c() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int d() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void e(TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void g(int i, int i2, int i3, int i4) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int h() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int i() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int k() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void l(int i) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void f(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void j(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void m(int i, float f) {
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

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        androidx.appcompat.widget.b bVar = this.b;
        if (bVar != null) {
            bVar.t();
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }
}
