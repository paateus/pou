package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ks2 implements p82, q80 {
    public final p82 a;
    public final int b;
    public final int c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Iterator, p61 {
        public final Iterator a;
        public int b;

        public a() {
            this.a = ks2.this.a.iterator();
        }

        private final void b() {
            while (this.b < ks2.this.b && this.a.hasNext()) {
                this.a.next();
                this.b++;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            b();
            return this.b < ks2.this.c && this.a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            if (this.b < ks2.this.c) {
                this.b++;
                return this.a.next();
            }
            nl3.a();
            return null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ks2(p82 p82Var, int i, int i2) {
        p82Var.getClass();
        this.a = p82Var;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            d23.a("startIndex should be non-negative, but is ", i);
            throw null;
        }
        if (i2 < 0) {
            d23.a("endIndex should be non-negative, but is ", i2);
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        c23.a("endIndex should be not less than startIndex, but was ", i2, " < ", i);
        throw null;
    }

    @Override // defpackage.q80
    public p82 a(int i) {
        if (i >= f()) {
            return this;
        }
        p82 p82Var = this.a;
        int i2 = this.b;
        return new ks2(p82Var, i2, i + i2);
    }

    @Override // defpackage.q80
    public p82 b(int i) {
        return i >= f() ? v82.f() : new ks2(this.a, this.b + i, this.c);
    }

    public final int f() {
        return this.c - this.b;
    }

    @Override // defpackage.p82
    public Iterator iterator() {
        return new a();
    }
}
