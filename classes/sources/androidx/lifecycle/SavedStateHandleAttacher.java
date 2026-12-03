package androidx.lifecycle;

import androidx.lifecycle.d;
import defpackage.e91;
import defpackage.i62;
import defpackage.j62;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class SavedStateHandleAttacher implements f {
    public final j62 a;

    public SavedStateHandleAttacher(j62 j62Var) {
        j62Var.getClass();
        this.a = j62Var;
    }

    @Override // androidx.lifecycle.f
    public void onStateChanged(e91 e91Var, d.a aVar) {
        e91Var.getClass();
        aVar.getClass();
        if (aVar != d.a.ON_CREATE) {
            i62.a("Next event must be ON_CREATE, it was ", aVar);
        } else {
            e91Var.getLifecycle().d(this);
            this.a.d();
        }
    }
}
