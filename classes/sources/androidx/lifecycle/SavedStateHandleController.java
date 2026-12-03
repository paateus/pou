package androidx.lifecycle;

import androidx.lifecycle.d;
import defpackage.e91;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class SavedStateHandleController implements f {
    public final String a;
    public final l b;
    public boolean c;

    public SavedStateHandleController(String str, l lVar) {
        str.getClass();
        lVar.getClass();
        this.a = str;
        this.b = lVar;
    }

    public final void g(androidx.savedstate.a aVar, d dVar) {
        aVar.getClass();
        dVar.getClass();
        if (this.c) {
            t72.a("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        dVar.a(this);
        aVar.g(this.a, this.b.c());
    }

    public final l h() {
        return this.b;
    }

    public final boolean i() {
        return this.c;
    }

    @Override // androidx.lifecycle.f
    public void onStateChanged(e91 e91Var, d.a aVar) {
        e91Var.getClass();
        aVar.getClass();
        if (aVar == d.a.ON_DESTROY) {
            this.c = false;
            e91Var.getLifecycle().d(this);
        }
    }
}
