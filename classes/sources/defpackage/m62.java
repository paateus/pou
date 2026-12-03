package defpackage;

import android.os.Bundle;
import androidx.lifecycle.d;
import androidx.savedstate.Recreator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m62 {
    public static final a d = new a(null);
    public final n62 a;
    public final androidx.savedstate.a b;
    public boolean c;

    public m62(n62 n62Var) {
        this.a = n62Var;
        this.b = new androidx.savedstate.a();
    }

    public static final m62 a(n62 n62Var) {
        return d.a(n62Var);
    }

    public final androidx.savedstate.a b() {
        return this.b;
    }

    public final void c() {
        d lifecycle = this.a.getLifecycle();
        if (lifecycle.b() != d.b.INITIALIZED) {
            t72.a("Restarter must be created only during owner's initialization stage");
            return;
        }
        lifecycle.a(new Recreator(this.a));
        this.b.d(lifecycle);
        this.c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.c) {
            c();
        }
        d lifecycle = this.a.getLifecycle();
        if (lifecycle.b().e(d.b.STARTED)) {
            i62.a("performRestore cannot be called when owner is ", lifecycle.b());
        } else {
            this.b.e(bundle);
        }
    }

    public final void e(Bundle bundle) {
        bundle.getClass();
        this.b.f(bundle);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final m62 a(n62 n62Var) {
            n62Var.getClass();
            return new m62(n62Var, null);
        }

        public a() {
        }
    }

    public /* synthetic */ m62(n62 n62Var, d50 d50Var) {
        this(n62Var);
    }
}
