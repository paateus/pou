package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class Converter<A, B> implements Function<A, B> {
    public final boolean a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.base.Converter$1, reason: invalid class name */
    class AnonymousClass1 implements Iterable<Object> {
        public final /* synthetic */ Iterable a;
        public final /* synthetic */ Converter b;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return new Iterator<Object>() { // from class: com.google.common.base.Converter.1.1
                public final Iterator a;

                {
                    this.a = AnonymousClass1.this.a.iterator();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.a.hasNext();
                }

                @Override // java.util.Iterator
                public Object next() {
                    return AnonymousClass1.this.b.a(this.a.next());
                }

                @Override // java.util.Iterator
                public void remove() {
                    this.a.remove();
                }
            };
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ConverterComposition<A, B, C> extends Converter<A, C> implements Serializable {
        private static final long serialVersionUID = 0;
        public final Converter b;
        public final Converter c;

        @Override // com.google.common.base.Converter
        public Object b(Object obj) {
            return this.b.b(this.c.b(obj));
        }

        @Override // com.google.common.base.Converter
        public Object c(Object obj) {
            return this.c.c(this.b.c(obj));
        }

        @Override // com.google.common.base.Converter
        public Object d(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        public Object e(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof ConverterComposition) {
                ConverterComposition converterComposition = (ConverterComposition) obj;
                if (this.b.equals(converterComposition.b) && this.c.equals(converterComposition.c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return this.b + ".andThen(" + this.c + ")";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class FunctionBasedConverter<A, B> extends Converter<A, B> implements Serializable {
        public final Function b;
        public final Function c;

        @Override // com.google.common.base.Converter
        public Object d(Object obj) {
            return this.c.apply(obj);
        }

        @Override // com.google.common.base.Converter
        public Object e(Object obj) {
            return this.b.apply(obj);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof FunctionBasedConverter) {
                FunctionBasedConverter functionBasedConverter = (FunctionBasedConverter) obj;
                if (this.b.equals(functionBasedConverter.b) && this.c.equals(functionBasedConverter.c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.b + ", " + this.c + ")";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ReverseConverter<A, B> extends Converter<B, A> implements Serializable {
        private static final long serialVersionUID = 0;
        public final Converter b;

        @Override // com.google.common.base.Converter
        public Object b(Object obj) {
            return this.b.c(obj);
        }

        @Override // com.google.common.base.Converter
        public Object c(Object obj) {
            return this.b.b(obj);
        }

        @Override // com.google.common.base.Converter
        public Object d(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        public Object e(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof ReverseConverter) {
                return this.b.equals(((ReverseConverter) obj).b);
            }
            return false;
        }

        public int hashCode() {
            return ~this.b.hashCode();
        }

        public String toString() {
            return this.b + ".reverse()";
        }
    }

    public Converter(boolean z) {
        this.a = z;
    }

    public final Object a(Object obj) {
        return c(obj);
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        return a(obj);
    }

    public Object b(Object obj) {
        if (!this.a) {
            return f(obj);
        }
        if (obj == null) {
            return null;
        }
        return Preconditions.r(d(obj));
    }

    public Object c(Object obj) {
        if (!this.a) {
            return g(obj);
        }
        if (obj == null) {
            return null;
        }
        return Preconditions.r(e(obj));
    }

    public abstract Object d(Object obj);

    public abstract Object e(Object obj);

    @Override // com.google.common.base.Function
    public boolean equals(Object obj) {
        return this == obj;
    }

    public final Object f(Object obj) {
        return d(NullnessCasts.a(obj));
    }

    public final Object g(Object obj) {
        return e(NullnessCasts.a(obj));
    }

    public Converter() {
        this(true);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class IdentityConverter<T> extends Converter<T, T> implements Serializable {
        public static final IdentityConverter b = new IdentityConverter();
        private static final long serialVersionUID = 0;

        private IdentityConverter() {
        }

        private Object readResolve() {
            return b;
        }

        public String toString() {
            return "Converter.identity()";
        }

        @Override // com.google.common.base.Converter
        public Object d(Object obj) {
            return obj;
        }

        @Override // com.google.common.base.Converter
        public Object e(Object obj) {
            return obj;
        }
    }
}
