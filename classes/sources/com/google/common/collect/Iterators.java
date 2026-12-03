package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.primitives.Ints;
import defpackage.nl3;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Iterators {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Iterators$10, reason: invalid class name */
    class AnonymousClass10 extends UnmodifiableIterator<Object> {
        public final /* synthetic */ Enumeration a;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasMoreElements();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.a.nextElement();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Iterators$11, reason: invalid class name */
    class AnonymousClass11 implements Enumeration<Object> {
        public final /* synthetic */ Iterator a;

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.a.hasNext();
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return this.a.next();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ArrayItr<T> extends AbstractIndexedListIterator<T> {
        public static final UnmodifiableListIterator e = new ArrayItr(new Object[0], 0, 0, 0);
        public final Object[] c;
        public final int d;

        public ArrayItr(Object[] objArr, int i, int i2, int i3) {
            super(i2, i3);
            this.c = objArr;
            this.d = i;
        }

        @Override // com.google.common.collect.AbstractIndexedListIterator
        public Object a(int i) {
            return this.c[this.d + i];
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ConcatenatedIterator<T> implements Iterator<T> {
        public Iterator a;
        public Iterator b = Iterators.m();
        public Iterator c;
        public Deque d;

        public ConcatenatedIterator(Iterator it) {
            this.c = (Iterator) Preconditions.r(it);
        }

        public final Iterator b() {
            while (true) {
                Iterator it = this.c;
                if (it != null && it.hasNext()) {
                    return this.c;
                }
                Deque deque = this.d;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.c = (Iterator) this.d.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) Preconditions.r(this.b)).hasNext()) {
                Iterator itB = b();
                this.c = itB;
                if (itB == null) {
                    return false;
                }
                Iterator it = (Iterator) itB.next();
                this.b = it;
                if (it instanceof ConcatenatedIterator) {
                    ConcatenatedIterator concatenatedIterator = (ConcatenatedIterator) it;
                    this.b = concatenatedIterator.b;
                    if (this.d == null) {
                        this.d = new ArrayDeque();
                    }
                    this.d.addFirst(this.c);
                    if (concatenatedIterator.d != null) {
                        while (!concatenatedIterator.d.isEmpty()) {
                            this.d.addFirst((Iterator) concatenatedIterator.d.removeLast());
                        }
                    }
                    this.c = concatenatedIterator.c;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                nl3.a();
                return null;
            }
            Iterator it = this.b;
            this.a = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator it = this.a;
            if (it == null) {
                t72.a("no calls to next() since the last call to remove()");
            } else {
                it.remove();
                this.a = null;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum EmptyModifiableIterator implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.e(false);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class MergingIterator<T> extends UnmodifiableIterator<T> {
        public final Queue a;

        public MergingIterator(Iterable iterable, final Comparator comparator) {
            this.a = new PriorityQueue(2, new Comparator() { // from class: com.google.common.collect.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return comparator.compare(((PeekingIterator) obj).peek(), ((PeekingIterator) obj2).peek());
                }
            });
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                Iterator it2 = (Iterator) it.next();
                if (it2.hasNext()) {
                    this.a.add(Iterators.B(it2));
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.a.isEmpty();
        }

        @Override // java.util.Iterator
        public Object next() {
            PeekingIterator peekingIterator = (PeekingIterator) this.a.remove();
            Object next = peekingIterator.next();
            if (peekingIterator.hasNext()) {
                this.a.add(peekingIterator);
            }
            return next;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class PeekingImpl<E> implements PeekingIterator<E> {
        public final Iterator a;
        public boolean b;
        public Object c;

        public PeekingImpl(Iterator it) {
            this.a = (Iterator) Preconditions.r(it);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b || this.a.hasNext();
        }

        @Override // com.google.common.collect.PeekingIterator, java.util.Iterator
        public Object next() {
            if (!this.b) {
                return this.a.next();
            }
            Object objA = NullnessCasts.a(this.c);
            this.b = false;
            this.c = null;
            return objA;
        }

        @Override // com.google.common.collect.PeekingIterator
        public Object peek() {
            if (!this.b) {
                this.c = this.a.next();
                this.b = true;
            }
            return NullnessCasts.a(this.c);
        }

        @Override // java.util.Iterator
        public void remove() {
            Preconditions.y(!this.b, "Can't remove after you've peeked at next");
            this.a.remove();
        }
    }

    private Iterators() {
    }

    public static UnmodifiableIterator A(final Iterator it, final int i, final boolean z) {
        Preconditions.r(it);
        Preconditions.d(i > 0);
        return new UnmodifiableIterator<List<Object>>() { // from class: com.google.common.collect.Iterators.4
            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public List next() {
                if (!hasNext()) {
                    nl3.a();
                    return null;
                }
                Object[] objArr = new Object[i];
                int i2 = 0;
                while (i2 < i && it.hasNext()) {
                    objArr[i2] = it.next();
                    i2++;
                }
                for (int i3 = i2; i3 < i; i3++) {
                    objArr[i3] = null;
                }
                List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(objArr));
                return (z || i2 == i) ? listUnmodifiableList : listUnmodifiableList.subList(0, i2);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }
        };
    }

    public static PeekingIterator B(Iterator it) {
        return it instanceof PeekingImpl ? (PeekingImpl) it : new PeekingImpl(it);
    }

    public static Object C(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    public static boolean D(Iterator it, Collection collection) {
        Preconditions.r(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean E(Iterator it, Predicate predicate) {
        Preconditions.r(predicate);
        boolean z = false;
        while (it.hasNext()) {
            if (predicate.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean F(Iterator it, Collection collection) {
        Preconditions.r(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static UnmodifiableIterator G(final Object obj) {
        return new UnmodifiableIterator<Object>() { // from class: com.google.common.collect.Iterators.9
            public boolean a;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.a;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (this.a) {
                    nl3.a();
                    return null;
                }
                this.a = true;
                return obj;
            }
        };
    }

    public static int H(Iterator it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return Ints.k(j);
    }

    public static String I(Iterator it) {
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public static Iterator J(Iterator it, final Function function) {
        Preconditions.r(function);
        return new TransformedIterator<Object, Object>(it) { // from class: com.google.common.collect.Iterators.6
            @Override // com.google.common.collect.TransformedIterator
            public Object a(Object obj) {
                return function.apply(obj);
            }
        };
    }

    public static UnmodifiableIterator K(final Iterator it) {
        Preconditions.r(it);
        return it instanceof UnmodifiableIterator ? (UnmodifiableIterator) it : new UnmodifiableIterator<Object>() { // from class: com.google.common.collect.Iterators.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                return it.next();
            }
        };
    }

    public static boolean a(Collection collection, Iterator it) {
        Preconditions.r(collection);
        Preconditions.r(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static int b(Iterator it, int i) {
        Preconditions.r(it);
        int i2 = 0;
        Preconditions.e(i >= 0, "numberToAdvance must be nonnegative");
        while (i2 < i && it.hasNext()) {
            it.next();
            i2++;
        }
        return i2;
    }

    public static boolean c(Iterator it, Predicate predicate) {
        return v(it, predicate) != -1;
    }

    public static ListIterator d(Iterator it) {
        return (ListIterator) it;
    }

    public static void e(Iterator it) {
        Preconditions.r(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static Iterator f(Iterator it) {
        return new ConcatenatedIterator(it);
    }

    public static Iterator g(Iterator it, Iterator it2) {
        Preconditions.r(it);
        Preconditions.r(it2);
        return f(h(it, it2));
    }

    public static Iterator h(final Iterator... itArr) {
        return new UnmodifiableIterator<Iterator<?>>() { // from class: com.google.common.collect.Iterators.3
            public int a = 0;

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Iterator next() {
                if (!hasNext()) {
                    nl3.a();
                    return null;
                }
                Iterator it = itArr[this.a];
                Objects.requireNonNull(it);
                Iterator it2 = it;
                Iterator[] itArr2 = itArr;
                int i = this.a;
                itArr2[i] = null;
                this.a = i + 1;
                return it2;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a < itArr.length;
            }
        };
    }

    public static Iterator i(final Iterator it) {
        Preconditions.r(it);
        return new UnmodifiableIterator<Object>() { // from class: com.google.common.collect.Iterators.8
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Object next = it.next();
                it.remove();
                return next;
            }

            public String toString() {
                return "Iterators.consumingIterator(...)";
            }
        };
    }

    public static boolean j(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static Iterator k(final Iterable iterable) {
        Preconditions.r(iterable);
        return new Iterator<Object>() { // from class: com.google.common.collect.Iterators.2
            public Iterator a = Iterators.o();

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext() || iterable.iterator().hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!this.a.hasNext()) {
                    Iterator it = iterable.iterator();
                    this.a = it;
                    if (!it.hasNext()) {
                        nl3.a();
                        return null;
                    }
                }
                return this.a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.remove();
            }
        };
    }

    public static boolean l(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !com.google.common.base.Objects.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static UnmodifiableIterator m() {
        return n();
    }

    public static UnmodifiableListIterator n() {
        return ArrayItr.e;
    }

    public static Iterator o() {
        return EmptyModifiableIterator.INSTANCE;
    }

    public static UnmodifiableIterator p(final Iterator it, final Predicate predicate) {
        Preconditions.r(it);
        Preconditions.r(predicate);
        return new AbstractIterator<Object>() { // from class: com.google.common.collect.Iterators.5
            @Override // com.google.common.collect.AbstractIterator
            public Object b() {
                while (it.hasNext()) {
                    Object next = it.next();
                    if (predicate.apply(next)) {
                        return next;
                    }
                }
                return c();
            }
        };
    }

    public static Object q(Iterator it, Predicate predicate) {
        Preconditions.r(it);
        Preconditions.r(predicate);
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        nl3.a();
        return null;
    }

    public static Object r(Iterator it, Predicate predicate, Object obj) {
        Preconditions.r(it);
        Preconditions.r(predicate);
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        return obj;
    }

    public static UnmodifiableIterator s(Object... objArr) {
        return t(objArr, 0, objArr.length, 0);
    }

    public static UnmodifiableListIterator t(Object[] objArr, int i, int i2, int i3) {
        Preconditions.d(i2 >= 0);
        Preconditions.w(i, i + i2, objArr.length);
        Preconditions.u(i3, i2);
        return i2 == 0 ? n() : new ArrayItr(objArr, i, i2, i3);
    }

    public static Object u(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    public static int v(Iterator it, Predicate predicate) {
        Preconditions.s(predicate, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (predicate.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static Iterator w(final Iterator it, final int i) {
        Preconditions.r(it);
        Preconditions.e(i >= 0, "limit is negative");
        return new Iterator<Object>() { // from class: com.google.common.collect.Iterators.7
            public int a;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a < i && it.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                if (hasNext()) {
                    this.a++;
                    return it.next();
                }
                nl3.a();
                return null;
            }

            @Override // java.util.Iterator
            public void remove() {
                it.remove();
            }
        };
    }

    public static UnmodifiableIterator x(Iterable iterable, Comparator comparator) {
        Preconditions.s(iterable, "iterators");
        Preconditions.s(comparator, "comparator");
        return new MergingIterator(iterable, comparator);
    }

    public static UnmodifiableIterator y(Iterator it, int i) {
        return A(it, i, true);
    }

    public static UnmodifiableIterator z(Iterator it, int i) {
        return A(it, i, false);
    }
}
