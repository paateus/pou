package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import defpackage.d71;
import defpackage.e2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class vh extends qx implements fh {
    public jh d;
    public final d71.a e;

    public vh(Context context, int i) {
        super(context, h(context, i));
        this.e = new d71.a() { // from class: uh
            @Override // d71.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.a.i(keyEvent);
            }
        };
        jh jhVarG = g();
        jhVarG.K(h(context, i));
        jhVarG.w(null);
    }

    public static int h(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(cz1.z, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.qx, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        g().e(view, layoutParams);
    }

    @Override // defpackage.fh
    public e2 b(e2.a aVar) {
        return null;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        g().x();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return d71.e(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public View findViewById(int i) {
        return g().j(i);
    }

    public jh g() {
        if (this.d == null) {
            this.d = jh.i(this, this);
        }
        return this.d;
    }

    public boolean i(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        g().t();
    }

    public boolean j(int i) {
        return g().F(i);
    }

    @Override // defpackage.qx, android.app.Dialog
    public void onCreate(Bundle bundle) {
        g().s();
        super.onCreate(bundle);
        g().w(bundle);
    }

    @Override // defpackage.qx, android.app.Dialog
    public void onStop() {
        super.onStop();
        g().C();
    }

    @Override // defpackage.qx, android.app.Dialog
    public void setContentView(int i) {
        f();
        g().G(i);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        g().L(getContext().getString(i));
    }

    @Override // defpackage.qx, android.app.Dialog
    public void setContentView(View view) {
        f();
        g().H(view);
    }

    @Override // defpackage.qx, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        g().I(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        g().L(charSequence);
    }

    @Override // defpackage.fh
    public void c(e2 e2Var) {
    }

    @Override // defpackage.fh
    public void d(e2 e2Var) {
    }
}
