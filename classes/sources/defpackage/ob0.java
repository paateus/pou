package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ob0 implements TextWatcher {
    public final EditText a;
    public final boolean b;
    public c.f c;
    public int d = Integer.MAX_VALUE;
    public int e = 0;
    public boolean f = true;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a extends c.f {
        public final Reference a;

        public a(EditText editText) {
            this.a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.c.f
        public void b() {
            super.b();
            ob0.b((EditText) this.a.get(), 1);
        }
    }

    public ob0(EditText editText, boolean z) {
        this.a = editText;
        this.b = z;
    }

    public static void b(EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            c.c().p(editableText);
            kb0.b(editableText, selectionStart, selectionEnd);
        }
    }

    public final c.f a() {
        if (this.c == null) {
            this.c = new a(this.a);
        }
        return this.c;
    }

    public void c(boolean z) {
        if (this.f != z) {
            if (this.c != null) {
                c.c().u(this.c);
            }
            this.f = z;
            if (z) {
                b(this.a, c.c().e());
            }
        }
    }

    public final boolean d() {
        if (this.f) {
            return (this.b || c.i()) ? false : true;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.a.isInEditMode() || d() || i2 > i3 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iE = c.c().e();
        if (iE != 0) {
            if (iE == 1) {
                c.c().s((Spannable) charSequence, i, i + i3, this.d, this.e);
                return;
            } else if (iE != 3) {
                return;
            }
        }
        c.c().t(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
