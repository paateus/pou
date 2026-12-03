package defpackage;

import defpackage.a20;
import defpackage.t10;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface a20 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static a20 a(a20 a20Var, b bVar) {
            a20Var.getClass();
            bVar.getClass();
            a20 a20VarMinusKey = a20Var.minusKey(bVar.getKey());
            sb0 sb0Var = sb0.a;
            if (a20VarMinusKey == sb0Var) {
                return bVar;
            }
            t10.b bVar2 = t10.Qo;
            t10 t10Var = (t10) a20VarMinusKey.get(bVar2);
            if (t10Var == null) {
                return new qw(a20VarMinusKey, bVar);
            }
            a20 a20VarMinusKey2 = a20VarMinusKey.minusKey(bVar2);
            return a20VarMinusKey2 == sb0Var ? new qw(bVar, t10Var) : new qw(new qw(a20VarMinusKey2, bVar), t10Var);
        }

        public static a20 b(a20 a20Var, a20 a20Var2) {
            a20Var2.getClass();
            return a20Var2 == sb0.a ? a20Var : (a20) a20Var2.fold(a20Var, new bn0() { // from class: z10
                @Override // defpackage.bn0
                public final Object invoke(Object obj, Object obj2) {
                    return a20.a.a((a20) obj, (a20.b) obj2);
                }
            });
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface b extends a20 {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a {
            public static Object a(b bVar, Object obj, bn0 bn0Var) {
                bn0Var.getClass();
                return bn0Var.invoke(obj, bVar);
            }

            public static b b(b bVar, c cVar) {
                cVar.getClass();
                if (vz0.a(bVar.getKey(), cVar)) {
                    return bVar;
                }
                return null;
            }

            public static a20 c(b bVar, c cVar) {
                cVar.getClass();
                return vz0.a(bVar.getKey(), cVar) ? sb0.a : bVar;
            }

            public static a20 d(b bVar, a20 a20Var) {
                a20Var.getClass();
                return a.b(bVar, a20Var);
            }
        }

        @Override // defpackage.a20
        b get(c cVar);

        c getKey();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface c {
    }

    Object fold(Object obj, bn0 bn0Var);

    b get(c cVar);

    a20 minusKey(c cVar);

    a20 plus(a20 a20Var);
}
