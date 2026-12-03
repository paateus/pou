package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class qg0 implements p82 {
    public final p82 a;
    public final boolean b;
    public final nm0 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Iterator, p61 {
        public final Iterator a;
        public int b = -1;
        public Object c;

        public a() {
            this.a = qg0.this.a.iterator();
        }

        public final void b() {
            while (this.a.hasNext()) {
                Object next = this.a.next();
                if (((Boolean) qg0.this.c.invoke(next)).booleanValue() == qg0.this.b) {
                    this.c = next;
                    this.b = 1;
                    return;
                }
            }
            this.b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b == -1) {
                b();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.b == -1) {
                b();
            }
            if (this.b == 0) {
                nl3.a();
                return null;
            }
            Object obj = this.c;
            this.c = null;
            this.b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public qg0(p82 p82Var, boolean z, nm0 nm0Var) {
        p82Var.getClass();
        nm0Var.getClass();
        this.a = p82Var;
        this.b = z;
        this.c = nm0Var;
    }

    @Override // defpackage.p82
    public Iterator iterator() {
        return new a();
    }
}
