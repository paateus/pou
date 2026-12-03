package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface t10 extends a20.b {
    public static final b Qo = b.a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static a20.b a(t10 t10Var, a20.c cVar) {
            cVar.getClass();
            if (!(cVar instanceof i)) {
                if (t10.Qo != cVar) {
                    return null;
                }
                t10Var.getClass();
                return t10Var;
            }
            i iVar = (i) cVar;
            if (iVar.a(t10Var.getKey())) {
                a20.b bVarB = iVar.b(t10Var);
                if (bVarB instanceof a20.b) {
                    return bVarB;
                }
            }
            return null;
        }

        public static a20 b(t10 t10Var, a20.c cVar) {
            cVar.getClass();
            if (!(cVar instanceof i)) {
                return t10.Qo == cVar ? sb0.a : t10Var;
            }
            i iVar = (i) cVar;
            return (!iVar.a(t10Var.getKey()) || iVar.b(t10Var) == null) ? t10Var : sb0.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements a20.c {
        public static final /* synthetic */ b a = new b();
    }

    r10 M(r10 r10Var);

    void c0(r10 r10Var);
}
