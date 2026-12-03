package defpackage;

import android.os.Bundle;
import androidx.lifecycle.l;
import androidx.lifecycle.m;
import androidx.savedstate.a;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j62 implements a.c {
    public final androidx.savedstate.a a;
    public boolean b;
    public Bundle c;
    public final g81 d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements lm0 {
        public final /* synthetic */ t33 i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t33 t33Var) {
            super(0);
            this.i = t33Var;
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final k62 invoke() {
            return m.e(this.i);
        }
    }

    public j62(androidx.savedstate.a aVar, t33 t33Var) {
        aVar.getClass();
        t33Var.getClass();
        this.a = aVar;
        this.d = i81.a(new a(t33Var));
    }

    @Override // androidx.savedstate.a.c
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : c().f().entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((l) entry.getValue()).c().a();
            if (!vz0.a(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.b = false;
        return bundle;
    }

    public final Bundle b(String str) {
        str.getClass();
        d();
        Bundle bundle = this.c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.c = null;
        }
        return bundle2;
    }

    public final k62 c() {
        return (k62) this.d.getValue();
    }

    public final void d() {
        if (this.b) {
            return;
        }
        Bundle bundleB = this.a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleB != null) {
            bundle.putAll(bundleB);
        }
        this.c = bundle;
        this.b = true;
        c();
    }
}
