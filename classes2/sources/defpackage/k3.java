package defpackage;

import android.view.View;

/* loaded from: /content/classes2.dex */
public abstract class k3 {
    public static k3 b(m3 m3Var, o3 o3Var) {
        zo3.a();
        zo3.d(m3Var, "AdSessionConfiguration is null");
        zo3.d(o3Var, "AdSessionContext is null");
        return new nc3(m3Var, o3Var);
    }

    public abstract void a(View view, vl0 vl0Var, String str);

    public abstract void c();

    public abstract void d(View view);

    public abstract void e(View view);

    public abstract void f();
}
