package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c;
import androidx.lifecycle.d;
import androidx.lifecycle.g;
import androidx.lifecycle.m;
import androidx.lifecycle.p;
import androidx.savedstate.a;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class el0 implements c, n62, t33 {
    public final Fragment a;
    public final s33 b;
    public g c = null;
    public m62 d = null;

    public el0(Fragment fragment, s33 s33Var) {
        this.a = fragment;
        this.b = s33Var;
    }

    public void a(d.a aVar) {
        this.c.i(aVar);
    }

    public void b() {
        if (this.c == null) {
            this.c = new g(this);
            m62 m62VarA = m62.a(this);
            this.d = m62VarA;
            m62VarA.c();
            m.c(this);
        }
    }

    public boolean c() {
        return this.c != null;
    }

    public void d(Bundle bundle) {
        this.d.d(bundle);
    }

    public void e(Bundle bundle) {
        this.d.e(bundle);
    }

    public void f(d.b bVar) {
        this.c.n(bVar);
    }

    @Override // androidx.lifecycle.c
    public b30 getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.a.t1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        ag1 ag1Var = new ag1();
        if (application != null) {
            ag1Var.c(p.a.h, application);
        }
        ag1Var.c(m.a, this);
        ag1Var.c(m.b, this);
        if (this.a.m() != null) {
            ag1Var.c(m.c, this.a.m());
        }
        return ag1Var;
    }

    @Override // defpackage.e91
    public d getLifecycle() {
        b();
        return this.c;
    }

    @Override // defpackage.n62
    public a getSavedStateRegistry() {
        b();
        return this.d.b();
    }

    @Override // defpackage.t33
    public s33 getViewModelStore() {
        b();
        return this.b;
    }
}
