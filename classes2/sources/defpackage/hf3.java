package defpackage;

import android.content.Context;

/* loaded from: /content/classes2.dex */
public class hf3 {
    public boolean a;

    public String a() {
        return "1.4.9-Unity3d";
    }

    public void b(Context context) {
        d(context);
        if (e()) {
            return;
        }
        c(true);
        yp3.d().b(context);
        kf3.k().a(context);
        ed3.b(context);
        bi3.d(context);
        bm3.c(context);
        on3.c().b(context);
        ad3.a().b(context);
    }

    public void c(boolean z) {
        this.a = z;
    }

    public final void d(Context context) {
        cp3.d(context, "Application Context cannot be null");
    }

    public boolean e() {
        return this.a;
    }
}
