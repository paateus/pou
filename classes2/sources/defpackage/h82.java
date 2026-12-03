package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class h82 {
    public static final cn0 a = a.a;
    public static final ot2 b = new ot2("STATE_REG");
    public static final ot2 c = new ot2("STATE_COMPLETED");
    public static final ot2 d = new ot2("STATE_CANCELLED");
    public static final ot2 e = new ot2("NO_RESULT");
    public static final ot2 f = new ot2("PARAM_CLAUSE_0");

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements cn0 {
        public static final a a = new a();

        @Override // defpackage.cn0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    public static final px2 a(int i) {
        if (i == 0) {
            return px2.a;
        }
        if (i == 1) {
            return px2.b;
        }
        if (i == 2) {
            return px2.c;
        }
        if (i == 3) {
            return px2.d;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i).toString());
    }

    public static final ot2 i() {
        return f;
    }

    public static final boolean j(xp xpVar, cn0 cn0Var) {
        Object objQ = xpVar.q(j03.a, null, cn0Var);
        if (objQ == null) {
            return false;
        }
        xpVar.x(objQ);
        return true;
    }
}
