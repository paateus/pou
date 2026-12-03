package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class u92 {
    public /* synthetic */ u92(d50 d50Var) {
        this();
    }

    public static /* synthetic */ y61 c(u92 u92Var, l61 l61Var, List list, int i, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: getContextual");
            return null;
        }
        if ((i & 2) != 0) {
            list = tv.l();
        }
        return u92Var.b(l61Var, list);
    }

    public abstract void a(w92 w92Var);

    public abstract y61 b(l61 l61Var, List list);

    public abstract b60 d(l61 l61Var, String str);

    public abstract l92 e(l61 l61Var, Object obj);

    public u92() {
    }
}
