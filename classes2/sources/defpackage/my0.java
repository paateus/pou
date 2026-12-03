package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class my0 implements Iterable, p61 {
    public final lm0 a;

    public my0(lm0 lm0Var) {
        lm0Var.getClass();
        this.a = lm0Var;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new ny0((Iterator) this.a.invoke());
    }
}
