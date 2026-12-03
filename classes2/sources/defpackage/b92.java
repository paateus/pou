package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class b92 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Iterator, p61 {
        public int a;
        public final /* synthetic */ y82 b;

        public a(y82 y82Var) {
            this.b = y82Var;
            this.a = y82Var.e();
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public y82 next() {
            y82 y82Var = this.b;
            int iE = y82Var.e();
            int i = this.a;
            this.a = i - 1;
            return y82Var.h(iE - i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements Iterator, p61 {
        public int a;
        public final /* synthetic */ y82 b;

        public b(y82 y82Var) {
            this.b = y82Var;
            this.a = y82Var.e();
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            y82 y82Var = this.b;
            int iE = y82Var.e();
            int i = this.a;
            this.a = i - 1;
            return y82Var.f(iE - i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements Iterable, p61 {
        public final /* synthetic */ y82 a;

        public c(y82 y82Var) {
            this.a = y82Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d implements Iterable, p61 {
        public final /* synthetic */ y82 a;

        public d(y82 y82Var) {
            this.a = y82Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new b(this.a);
        }
    }

    public static final Iterable a(y82 y82Var) {
        y82Var.getClass();
        return new c(y82Var);
    }

    public static final Iterable b(y82 y82Var) {
        y82Var.getClass();
        return new d(y82Var);
    }
}
