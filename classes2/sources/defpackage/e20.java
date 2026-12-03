package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class e20 {
    public static a20 a(e12 e12Var, boolean z, a20 a20Var, a20.b bVar) {
        if (!(bVar instanceof y10)) {
            return a20Var.plus(bVar);
        }
        a20.b bVar2 = ((a20) e12Var.a).get(bVar.getKey());
        if (bVar2 == null) {
            return a20Var.plus(z ? ((y10) bVar).copyForChild() : (y10) bVar);
        }
        e12Var.a = ((a20) e12Var.a).minusKey(bVar.getKey());
        return a20Var.plus(((y10) bVar).mergeForChild(bVar2));
    }

    public static a20 b(a20 a20Var, a20.b bVar) {
        return bVar instanceof y10 ? a20Var.plus(((y10) bVar).copyForChild()) : a20Var.plus(bVar);
    }

    public static boolean c(boolean z, a20.b bVar) {
        return z || (bVar instanceof y10);
    }

    public static final a20 d(a20 a20Var, a20 a20Var2, final boolean z) {
        boolean zF = f(a20Var);
        boolean zF2 = f(a20Var2);
        if (!zF && !zF2) {
            return a20Var.plus(a20Var2);
        }
        final e12 e12Var = new e12();
        e12Var.a = a20Var2;
        sb0 sb0Var = sb0.a;
        a20 a20Var3 = (a20) a20Var.fold(sb0Var, new bn0() { // from class: c20
            @Override // defpackage.bn0
            public final Object invoke(Object obj, Object obj2) {
                return e20.a(e12Var, z, (a20) obj, (a20.b) obj2);
            }
        });
        if (zF2) {
            e12Var.a = ((a20) e12Var.a).fold(sb0Var, new bn0() { // from class: d20
                @Override // defpackage.bn0
                public final Object invoke(Object obj, Object obj2) {
                    return e20.b((a20) obj, (a20.b) obj2);
                }
            });
        }
        return a20Var3.plus((a20) e12Var.a);
    }

    public static final String e(a20 a20Var) {
        return null;
    }

    public static final boolean f(a20 a20Var) {
        return ((Boolean) a20Var.fold(Boolean.FALSE, new bn0() { // from class: b20
            @Override // defpackage.bn0
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(e20.c(((Boolean) obj).booleanValue(), (a20.b) obj2));
            }
        })).booleanValue();
    }

    public static final a20 g(a20 a20Var, a20 a20Var2) {
        return !f(a20Var2) ? a20Var.plus(a20Var2) : d(a20Var, a20Var2, false);
    }

    public static final a20 h(o20 o20Var, a20 a20Var) {
        a20 a20VarD = d(o20Var.getCoroutineContext(), a20Var, true);
        return (a20VarD == c70.a() || a20VarD.get(t10.Qo) != null) ? a20VarD : a20VarD.plus(c70.a());
    }

    public static final f03 i(r20 r20Var) {
        while (!(r20Var instanceof w60) && (r20Var = r20Var.getCallerFrame()) != null) {
            if (r20Var instanceof f03) {
                return (f03) r20Var;
            }
        }
        return null;
    }

    public static final f03 j(r10 r10Var, a20 a20Var, Object obj) {
        if (!(r10Var instanceof r20) || a20Var.get(h03.a) == null) {
            return null;
        }
        f03 f03VarI = i((r20) r10Var);
        if (f03VarI != null) {
            f03VarI.a1(a20Var, obj);
        }
        return f03VarI;
    }
}
