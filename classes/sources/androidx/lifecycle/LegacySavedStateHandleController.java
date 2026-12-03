package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.lifecycle.d;
import androidx.savedstate.a;
import defpackage.e91;
import defpackage.n62;
import defpackage.p33;
import defpackage.s33;
import defpackage.t33;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class LegacySavedStateHandleController {
    public static final LegacySavedStateHandleController a = new LegacySavedStateHandleController();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements a.InterfaceC0029a {
        @Override // androidx.savedstate.a.InterfaceC0029a
        public void a(n62 n62Var) throws NoSuchMethodException, SecurityException {
            n62Var.getClass();
            if (!(n62Var instanceof t33)) {
                t72.a("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                return;
            }
            s33 viewModelStore = ((t33) n62Var).getViewModelStore();
            androidx.savedstate.a savedStateRegistry = n62Var.getSavedStateRegistry();
            Iterator it = viewModelStore.c().iterator();
            while (it.hasNext()) {
                p33 p33VarB = viewModelStore.b((String) it.next());
                p33VarB.getClass();
                LegacySavedStateHandleController.a(p33VarB, savedStateRegistry, n62Var.getLifecycle());
            }
            if (viewModelStore.c().isEmpty()) {
                return;
            }
            savedStateRegistry.h(a.class);
        }
    }

    public static final void a(p33 p33Var, androidx.savedstate.a aVar, d dVar) throws NoSuchMethodException, SecurityException {
        p33Var.getClass();
        aVar.getClass();
        dVar.getClass();
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) p33Var.c("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.i()) {
            return;
        }
        savedStateHandleController.g(aVar, dVar);
        a.c(aVar, dVar);
    }

    public static final SavedStateHandleController b(androidx.savedstate.a aVar, d dVar, String str, Bundle bundle) throws NoSuchMethodException, SecurityException {
        aVar.getClass();
        dVar.getClass();
        str.getClass();
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, l.f.a(aVar.b(str), bundle));
        savedStateHandleController.g(aVar, dVar);
        a.c(aVar, dVar);
        return savedStateHandleController;
    }

    public final void c(final androidx.savedstate.a aVar, final d dVar) throws NoSuchMethodException, SecurityException {
        d.b bVarB = dVar.b();
        if (bVarB == d.b.INITIALIZED || bVarB.e(d.b.STARTED)) {
            aVar.h(a.class);
        } else {
            dVar.a(new f() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.f
                public void onStateChanged(e91 e91Var, d.a aVar2) throws NoSuchMethodException, SecurityException {
                    e91Var.getClass();
                    aVar2.getClass();
                    if (aVar2 == d.a.ON_START) {
                        dVar.d(this);
                        aVar.h(LegacySavedStateHandleController.a.class);
                    }
                }
            });
        }
    }
}
