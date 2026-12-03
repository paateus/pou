package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.p;
import defpackage.b30;
import defpackage.gd;
import defpackage.n62;
import defpackage.o62;
import defpackage.p33;
import java.io.IOException;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n extends p.d implements p.b {
    public Application b;
    public final p.b c;
    public Bundle d;
    public d e;
    public androidx.savedstate.a f;

    public n(Application application, n62 n62Var, Bundle bundle) {
        n62Var.getClass();
        this.f = n62Var.getSavedStateRegistry();
        this.e = n62Var.getLifecycle();
        this.d = bundle;
        this.b = application;
        this.c = application != null ? p.a.f.a(application) : new p.a();
    }

    @Override // androidx.lifecycle.p.b
    public p33 a(Class cls) {
        cls.getClass();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(canonicalName, cls);
        }
        kn.a("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // androidx.lifecycle.p.b
    public p33 b(Class cls, b30 b30Var) {
        cls.getClass();
        b30Var.getClass();
        String str = (String) b30Var.a(p.c.d);
        if (str == null) {
            t72.a("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (b30Var.a(m.a) == null || b30Var.a(m.b) == null) {
            if (this.e != null) {
                return d(str, cls);
            }
            t72.a("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) b30Var.a(p.a.h);
        boolean zIsAssignableFrom = gd.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? o62.c(cls, o62.b) : o62.c(cls, o62.a);
        return constructorC == null ? this.c.b(cls, b30Var) : (!zIsAssignableFrom || application == null) ? o62.d(cls, constructorC, m.a(b30Var)) : o62.d(cls, constructorC, application, m.a(b30Var));
    }

    @Override // androidx.lifecycle.p.d
    public void c(p33 p33Var) throws NoSuchMethodException, SecurityException {
        p33Var.getClass();
        if (this.e != null) {
            androidx.savedstate.a aVar = this.f;
            aVar.getClass();
            d dVar = this.e;
            dVar.getClass();
            LegacySavedStateHandleController.a(p33Var, aVar, dVar);
        }
    }

    public final p33 d(String str, Class cls) throws NoSuchMethodException, SecurityException, IOException {
        p33 p33VarD;
        Application application;
        str.getClass();
        cls.getClass();
        d dVar = this.e;
        if (dVar == null) {
            nk.a("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = gd.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || this.b == null) ? o62.c(cls, o62.b) : o62.c(cls, o62.a);
        if (constructorC == null) {
            return this.b != null ? this.c.a(cls) : p.c.b.a().a(cls);
        }
        androidx.savedstate.a aVar = this.f;
        aVar.getClass();
        SavedStateHandleController savedStateHandleControllerB = LegacySavedStateHandleController.b(aVar, dVar, str, this.d);
        if (!zIsAssignableFrom || (application = this.b) == null) {
            p33VarD = o62.d(cls, constructorC, savedStateHandleControllerB.h());
        } else {
            application.getClass();
            p33VarD = o62.d(cls, constructorC, application, savedStateHandleControllerB.h());
        }
        p33VarD.e("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerB);
        return p33VarD;
    }
}
