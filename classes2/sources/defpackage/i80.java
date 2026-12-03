package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i80 implements a20 {
    public final /* synthetic */ a20 a;
    public final Throwable b;

    public i80(Throwable th, a20 a20Var) {
        this.a = a20Var;
        this.b = th;
    }

    @Override // defpackage.a20
    public Object fold(Object obj, bn0 bn0Var) {
        return this.a.fold(obj, bn0Var);
    }

    @Override // defpackage.a20
    public a20.b get(a20.c cVar) {
        return this.a.get(cVar);
    }

    @Override // defpackage.a20
    public a20 minusKey(a20.c cVar) {
        return this.a.minusKey(cVar);
    }

    @Override // defpackage.a20
    public a20 plus(a20 a20Var) {
        return this.a.plus(a20Var);
    }
}
