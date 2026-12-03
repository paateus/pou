package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ku2 implements p82, q80 {
    public final p82 a;
    public final int b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Iterator, p61 {
        public int a;
        public final Iterator b;

        public a(ku2 ku2Var) {
            this.a = ku2Var.b;
            this.b = ku2Var.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0 && this.b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            int i = this.a;
            if (i != 0) {
                this.a = i - 1;
                return this.b.next();
            }
            nl3.a();
            return null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ku2(p82 p82Var, int i) {
        p82Var.getClass();
        this.a = p82Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        so.a("count must be non-negative, but was ", i, 46);
        throw null;
    }

    @Override // defpackage.q80
    public p82 a(int i) {
        return i >= this.b ? this : new ku2(this.a, i);
    }

    @Override // defpackage.q80
    public p82 b(int i) {
        int i2 = this.b;
        return i >= i2 ? v82.f() : new ks2(this.a, i, i2);
    }

    @Override // defpackage.p82
    public Iterator iterator() {
        return new a(this);
    }
}
