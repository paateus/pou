package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class l10 {
    public static final l61 a(y82 y82Var) {
        y82Var.getClass();
        if (y82Var instanceof n10) {
            return ((n10) y82Var).b;
        }
        if (y82Var instanceof z82) {
            return a(((z82) y82Var).j());
        }
        return null;
    }

    public static final y82 b(u92 u92Var, y82 y82Var) {
        y61 y61VarC;
        u92Var.getClass();
        y82Var.getClass();
        l61 l61VarA = a(y82Var);
        if (l61VarA == null || (y61VarC = u92.c(u92Var, l61VarA, null, 2, null)) == null) {
            return null;
        }
        return y61VarC.getDescriptor();
    }

    public static final y82 c(y82 y82Var, l61 l61Var) {
        y82Var.getClass();
        l61Var.getClass();
        return new n10(y82Var, l61Var);
    }
}
