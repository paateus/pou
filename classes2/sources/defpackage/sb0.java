package defpackage;

import defpackage.a20;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class sb0 implements a20, Serializable {
    public static final sb0 a = new sb0();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return a;
    }

    @Override // defpackage.a20
    public Object fold(Object obj, bn0 bn0Var) {
        bn0Var.getClass();
        return obj;
    }

    @Override // defpackage.a20
    public a20.b get(a20.c cVar) {
        cVar.getClass();
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // defpackage.a20
    public a20 minusKey(a20.c cVar) {
        cVar.getClass();
        return this;
    }

    @Override // defpackage.a20
    public a20 plus(a20 a20Var) {
        a20Var.getClass();
        return a20Var;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
