package defpackage;

import android.content.Context;

/* loaded from: /content/classes2.dex */
public class ag3 {
    public boolean a;

    public String a() {
        return "1.5.4-Fyber";
    }

    public void b(Context context) {
        d(context);
        if (e()) {
            return;
        }
        c(true);
        tr3.d().b(context);
        bf3.k().a(context);
        tc3.b(context);
        vh3.d(context);
        cm3.c(context);
        vo3.c().b(context);
        pc3.a().b(context);
        rt3.f().b(context);
    }

    public void c(boolean z) {
        this.a = z;
    }

    public final void d(Context context) {
        zo3.d(context, "Application Context cannot be null");
    }

    public boolean e() {
        return this.a;
    }
}
