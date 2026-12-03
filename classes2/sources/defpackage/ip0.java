package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ip0 implements p82 {
    public final lm0 a;
    public final nm0 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Iterator, p61 {
        public Object a;
        public int b = -2;

        public a() {
        }

        private final void b() {
            Object objInvoke;
            int i = this.b;
            ip0 ip0Var = ip0.this;
            if (i == -2) {
                objInvoke = ip0Var.a.invoke();
            } else {
                nm0 nm0Var = ip0Var.b;
                Object obj = this.a;
                obj.getClass();
                objInvoke = nm0Var.invoke(obj);
            }
            this.a = objInvoke;
            this.b = objInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < 0) {
                b();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.b < 0) {
                b();
            }
            if (this.b == 0) {
                nl3.a();
                return null;
            }
            Object obj = this.a;
            obj.getClass();
            this.b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ip0(lm0 lm0Var, nm0 nm0Var) {
        lm0Var.getClass();
        nm0Var.getClass();
        this.a = lm0Var;
        this.b = nm0Var;
    }

    @Override // defpackage.p82
    public Iterator iterator() {
        return new a();
    }
}
