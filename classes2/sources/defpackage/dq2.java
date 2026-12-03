package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class dq2 {
    public static final ot2 a = new ot2("NONE");
    public static final ot2 b = new ot2("PENDING");

    public static final mg1 a(Object obj) {
        if (obj == null) {
            obj = ql1.a;
        }
        return new cq2(obj);
    }

    public static final mh0 d(bq2 bq2Var, a20 a20Var, int i, qn qnVar) {
        return (((i < 0 || i >= 2) && i != -2) || qnVar != qn.b) ? hk2.e(bq2Var, a20Var, i, qnVar) : bq2Var;
    }
}
