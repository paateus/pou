package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.d;
import androidx.lifecycle.p;
import androidx.savedstate.a;
import defpackage.b30;
import defpackage.j62;
import defpackage.k62;
import defpackage.n62;
import defpackage.t33;
import defpackage.vy0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class m {
    public static final b30.b a = new b();
    public static final b30.b b = new c();
    public static final b30.b c = new a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements b30.b {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements b30.b {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements b30.b {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d extends t71 implements nm0 {
        public static final d i = new d();

        public d() {
            super(1);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k62 invoke(b30 b30Var) {
            b30Var.getClass();
            return new k62();
        }
    }

    public static final l a(b30 b30Var) {
        b30Var.getClass();
        n62 n62Var = (n62) b30Var.a(a);
        if (n62Var == null) {
            kn.a("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        t33 t33Var = (t33) b30Var.a(b);
        if (t33Var == null) {
            kn.a("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) b30Var.a(c);
        String str = (String) b30Var.a(p.c.d);
        if (str != null) {
            return b(n62Var, t33Var, str, bundle);
        }
        kn.a("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        return null;
    }

    public static final l b(n62 n62Var, t33 t33Var, String str, Bundle bundle) {
        j62 j62VarD = d(n62Var);
        k62 k62VarE = e(t33Var);
        l lVar = (l) k62VarE.f().get(str);
        if (lVar != null) {
            return lVar;
        }
        l lVarA = l.f.a(j62VarD.b(str), bundle);
        k62VarE.f().put(str, lVarA);
        return lVarA;
    }

    public static final void c(n62 n62Var) {
        n62Var.getClass();
        d.b bVarB = n62Var.getLifecycle().b();
        if (bVarB != d.b.INITIALIZED && bVarB != d.b.CREATED) {
            kn.a("Failed requirement.");
        } else if (n62Var.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            j62 j62Var = new j62(n62Var.getSavedStateRegistry(), (t33) n62Var);
            n62Var.getSavedStateRegistry().g("androidx.lifecycle.internal.SavedStateHandlesProvider", j62Var);
            n62Var.getLifecycle().a(new SavedStateHandleAttacher(j62Var));
        }
    }

    public static final j62 d(n62 n62Var) {
        n62Var.getClass();
        a.c cVarC = n62Var.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        j62 j62Var = cVarC instanceof j62 ? (j62) cVarC : null;
        if (j62Var != null) {
            return j62Var;
        }
        t72.a("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        return null;
    }

    public static final k62 e(t33 t33Var) {
        t33Var.getClass();
        vy0 vy0Var = new vy0();
        vy0Var.a(g12.b(k62.class), d.i);
        return (k62) new p(t33Var, vy0Var.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", k62.class);
    }
}
