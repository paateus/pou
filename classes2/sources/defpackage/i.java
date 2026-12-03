package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class i implements a20.c {
    public final nm0 a;
    public final a20.c b;

    public i(a20.c cVar, nm0 nm0Var) {
        cVar.getClass();
        nm0Var.getClass();
        this.a = nm0Var;
        this.b = cVar instanceof i ? ((i) cVar).b : cVar;
    }

    public final boolean a(a20.c cVar) {
        cVar.getClass();
        return cVar == this || this.b == cVar;
    }

    public final a20.b b(a20.b bVar) {
        bVar.getClass();
        return (a20.b) this.a.invoke(bVar);
    }
}
