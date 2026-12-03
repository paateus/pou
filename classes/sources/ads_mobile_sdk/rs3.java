package ads_mobile_sdk;

import defpackage.x44;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rs3 implements y10 {
    public static final x44 b = new x44();
    public final fs3 a = new fs3();

    public final y10 copyForChild() {
        return new rs3();
    }

    public final Object fold(Object obj, bn0 bn0Var) {
        return a.a(this, obj, bn0Var);
    }

    public final b get(c cVar) {
        return a.b(this, cVar);
    }

    public final c getKey() {
        return b;
    }

    public final a20 mergeForChild(b bVar) {
        bVar.getClass();
        return new rs3();
    }

    public final a20 minusKey(c cVar) {
        return a.c(this, cVar);
    }

    public final a20 plus(a20 a20Var) {
        return a.d(this, a20Var);
    }

    public final void restoreThreadContext(a20 a20Var, Object obj) {
        es3 es3Var = (es3) obj;
        a20Var.getClass();
        es3Var.getClass();
        this.a.getClass();
        es3Var.getClass();
        gs3 gs3VarB = hs3.b();
        gs3VarB.c = null;
        hs3.a(gs3VarB, es3Var.a);
        gs3VarB.c = es3Var.b;
    }

    public final Object updateThreadContext(a20 a20Var) {
        a20Var.getClass();
        fs3 fs3Var = this.a;
        fs3Var.getClass();
        gs3 gs3VarB = hs3.b();
        es3 es3Var = new es3(hs3.a(gs3VarB, fs3Var.a), gs3VarB.c);
        gs3VarB.c = fs3Var;
        return es3Var;
    }
}
