package defpackage;

import android.view.View;

/* loaded from: /content/classes2.dex */
public abstract class j3 {
    public static j3 a(l3 l3Var, n3 n3Var) {
        cp3.a();
        cp3.d(l3Var, "AdSessionConfiguration is null");
        cp3.d(n3Var, "AdSessionContext is null");
        return new yc3(l3Var, n3Var);
    }

    public abstract void b();

    public abstract void c(View view);

    public abstract void d();
}
