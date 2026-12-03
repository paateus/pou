package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class pb1 {
    public static final le1 a(Throwable th, String str) throws Throwable {
        if (th != null) {
            throw th;
        }
        d();
        throw new l71();
    }

    public static /* synthetic */ le1 b(Throwable th, String str, int i, Object obj) throws Throwable {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        a(th, str);
        return null;
    }

    public static final boolean c(mb1 mb1Var) {
        mb1Var.u();
        return false;
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final mb1 e(nb1 nb1Var, List list) throws Throwable {
        try {
            return nb1Var.b(list);
        } catch (Throwable th) {
            a(th, nb1Var.a());
            return null;
        }
    }
}
