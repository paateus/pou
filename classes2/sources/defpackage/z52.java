package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class z52 {
    public static int a(w52 w52Var, int i, a20.b bVar) {
        a20.c key = bVar.getKey();
        a20.b bVar2 = w52Var.u.get(key);
        if (key != b21.So) {
            if (bVar != bVar2) {
                return Integer.MIN_VALUE;
            }
            return i + 1;
        }
        b21 b21Var = (b21) bVar2;
        b21 b21VarC = c((b21) bVar, b21Var);
        if (b21VarC == b21Var) {
            return b21Var == null ? i : i + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + b21VarC + ", expected child of " + b21Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    public static final void b(final w52 w52Var, a20 a20Var) {
        if (((Number) a20Var.fold(0, new bn0() { // from class: y52
            @Override // defpackage.bn0
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(z52.a(w52Var, ((Integer) obj).intValue(), (a20.b) obj2));
            }
        })).intValue() == w52Var.v) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + w52Var.u + ",\n\t\tbut emission happened in " + a20Var + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final b21 c(b21 b21Var, b21 b21Var2) {
        while (b21Var != null) {
            if (b21Var == b21Var2 || !(b21Var instanceof a72)) {
                return b21Var;
            }
            b21Var = ((a72) b21Var).g0();
        }
        return null;
    }
}
