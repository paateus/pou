package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class kk0 {
    public final lk0 a;

    public kk0(lk0 lk0Var) {
        this.a = lk0Var;
    }

    public static kk0 b(lk0 lk0Var) {
        return new kk0((lk0) ru1.g(lk0Var, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        lk0 lk0Var = this.a;
        lk0Var.e.n(lk0Var, lk0Var, fragment);
    }

    public void c() {
        this.a.e.y();
    }

    public boolean d(MenuItem menuItem) {
        return this.a.e.B(menuItem);
    }

    public void e() {
        this.a.e.C();
    }

    public void f() {
        this.a.e.E();
    }

    public void g() {
        this.a.e.N();
    }

    public void h() {
        this.a.e.R();
    }

    public void i() {
        this.a.e.S();
    }

    public void j() {
        this.a.e.U();
    }

    public boolean k() {
        return this.a.e.b0(true);
    }

    public FragmentManager l() {
        return this.a.e;
    }

    public void m() {
        this.a.e.S0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.a.e.w0().onCreateView(view, str, context, attributeSet);
    }
}
