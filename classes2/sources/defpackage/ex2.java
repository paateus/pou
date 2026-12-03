package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ex2 implements p82 {
    public final p82 a;
    public final nm0 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Iterator, p61 {
        public final Iterator a;

        public a() {
            this.a = ex2.this.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return ex2.this.b.invoke(this.a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ex2(p82 p82Var, nm0 nm0Var) {
        p82Var.getClass();
        nm0Var.getClass();
        this.a = p82Var;
        this.b = nm0Var;
    }

    @Override // defpackage.p82
    public Iterator iterator() {
        return new a();
    }
}
