package defpackage;

import defpackage.b30;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ag1 extends b30 {
    public ag1(b30 b30Var) {
        b30Var.getClass();
        b().putAll(b30Var.b());
    }

    @Override // defpackage.b30
    public Object a(b30.b bVar) {
        bVar.getClass();
        return b().get(bVar);
    }

    public final void c(b30.b bVar, Object obj) {
        bVar.getClass();
        b().put(bVar, obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ag1() {
        b30 b30Var = null;
        this(b30Var, 1, b30Var);
    }

    public /* synthetic */ ag1(b30 b30Var, int i, d50 d50Var) {
        this((i & 1) != 0 ? b30.a.b : b30Var);
    }
}
