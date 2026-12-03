package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class p80 implements p82, q80 {
    public final p82 a;
    public final int b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Iterator, p61 {
        public final Iterator a;
        public int b;

        public a(p80 p80Var) {
            this.a = p80Var.a.iterator();
            this.b = p80Var.b;
        }

        public final void b() {
            while (this.b > 0 && this.a.hasNext()) {
                this.a.next();
                this.b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            b();
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            return this.a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public p80(p82 p82Var, int i) {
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
        int i2 = this.b;
        int i3 = i2 + i;
        return i3 < 0 ? new ku2(this, i) : new ks2(this.a, i2, i3);
    }

    @Override // defpackage.q80
    public p82 b(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new p80(this, i) : new p80(this.a, i2);
    }

    @Override // defpackage.p82
    public Iterator iterator() {
        return new a(this);
    }
}
