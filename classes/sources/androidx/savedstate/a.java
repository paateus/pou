package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import androidx.savedstate.Recreator;
import androidx.savedstate.a;
import defpackage.d62;
import defpackage.e91;
import defpackage.n62;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a {
    public static final b g = new b(null);
    public boolean b;
    public Bundle c;
    public boolean d;
    public Recreator.b e;
    public final d62 a = new d62();
    public boolean f = true;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    public interface InterfaceC0029a {
        void a(n62 n62Var);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface c {
        Bundle a();
    }

    public static void a(a aVar, e91 e91Var, d.a aVar2) {
        aVar.getClass();
        e91Var.getClass();
        aVar2.getClass();
        if (aVar2 == d.a.ON_START) {
            aVar.f = true;
        } else if (aVar2 == d.a.ON_STOP) {
            aVar.f = false;
        }
    }

    public final Bundle b(String str) {
        str.getClass();
        if (!this.d) {
            t72.a("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
            return null;
        }
        Bundle bundle = this.c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.c = null;
        return bundle2;
    }

    public final c c(String str) {
        str.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getClass();
            String str2 = (String) entry.getKey();
            c cVar = (c) entry.getValue();
            if (vz0.a(str2, str)) {
                return cVar;
            }
        }
        return null;
    }

    public final void d(d dVar) {
        dVar.getClass();
        if (this.b) {
            t72.a("SavedStateRegistry was already attached.");
        } else {
            dVar.a(new f() { // from class: l62
                @Override // androidx.lifecycle.f
                public final void onStateChanged(e91 e91Var, d.a aVar) {
                    a.a(this.a, e91Var, aVar);
                }
            });
            this.b = true;
        }
    }

    public final void e(Bundle bundle) {
        if (!this.b) {
            t72.a("You must call performAttach() before calling performRestore(Bundle).");
        } else if (this.d) {
            t72.a("SavedStateRegistry was already restored.");
        } else {
            this.c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            this.d = true;
        }
    }

    public final void f(Bundle bundle) {
        bundle.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        d62.d dVarE = this.a.e();
        dVarE.getClass();
        while (dVarE.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarE.next();
            bundle2.putBundle((String) entry.getKey(), ((c) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void g(String str, c cVar) {
        str.getClass();
        cVar.getClass();
        if (((c) this.a.h(str, cVar)) == null) {
            return;
        }
        kn.a("SavedStateProvider with the given key is already registered");
    }

    public final void h(Class cls) throws NoSuchMethodException, SecurityException {
        cls.getClass();
        if (!this.f) {
            t72.a("Can not perform this action after onSaveInstanceState");
            return;
        }
        Recreator.b bVar = this.e;
        if (bVar == null) {
            bVar = new Recreator.b(this);
        }
        this.e = bVar;
        try {
            cls.getDeclaredConstructor(null);
            Recreator.b bVar2 = this.e;
            if (bVar2 != null) {
                bVar2.b(cls.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public b() {
        }
    }
}
