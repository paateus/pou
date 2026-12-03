package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class jz implements p82 {
    public final AtomicReference a;

    public jz(p82 p82Var) {
        p82Var.getClass();
        this.a = new AtomicReference(p82Var);
    }

    @Override // defpackage.p82
    public Iterator iterator() {
        p82 p82Var = (p82) this.a.getAndSet(null);
        if (p82Var != null) {
            return p82Var.iterator();
        }
        t72.a("This sequence can be consumed only once.");
        return null;
    }
}
