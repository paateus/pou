package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class h implements a20.b {
    private final a20.c key;

    public h(a20.c cVar) {
        cVar.getClass();
        this.key = cVar;
    }

    @Override // defpackage.a20
    public <R> R fold(R r, bn0 bn0Var) {
        return (R) a20.b.a.a(this, r, bn0Var);
    }

    @Override // a20.b, defpackage.a20
    public <E extends a20.b> E get(a20.c cVar) {
        return (E) a20.b.a.b(this, cVar);
    }

    @Override // a20.b
    public a20.c getKey() {
        return this.key;
    }

    @Override // defpackage.a20
    public a20 minusKey(a20.c cVar) {
        return a20.b.a.c(this, cVar);
    }

    @Override // defpackage.a20
    public a20 plus(a20 a20Var) {
        return a20.b.a.d(this, a20Var);
    }
}
