package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.DoNotMock;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@DoNotMock
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class Traverser<N> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.graph.Traverser$1, reason: invalid class name */
    class AnonymousClass1 extends Traverser<Object> {
        public final /* synthetic */ SuccessorsFunction a;

        @Override // com.google.common.graph.Traverser
        public Traversal a() {
            return Traversal.b(this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.graph.Traverser$2, reason: invalid class name */
    class AnonymousClass2 extends Traverser<Object> {
        public final /* synthetic */ SuccessorsFunction a;

        @Override // com.google.common.graph.Traverser
        public Traversal a() {
            return Traversal.c(this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.graph.Traverser$3, reason: invalid class name */
    class AnonymousClass3 implements Iterable<Object> {
        public final /* synthetic */ ImmutableSet a;
        public final /* synthetic */ Traverser b;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return this.b.a().a(this.a.iterator());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.graph.Traverser$4, reason: invalid class name */
    class AnonymousClass4 implements Iterable<Object> {
        public final /* synthetic */ ImmutableSet a;
        public final /* synthetic */ Traverser b;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return this.b.a().e(this.a.iterator());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.graph.Traverser$5, reason: invalid class name */
    class AnonymousClass5 implements Iterable<Object> {
        public final /* synthetic */ ImmutableSet a;
        public final /* synthetic */ Traverser b;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return this.b.a().d(this.a.iterator());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class Traversal<N> {
        public final SuccessorsFunction a;

        public Traversal(SuccessorsFunction successorsFunction) {
            this.a = successorsFunction;
        }

        public static Traversal b(SuccessorsFunction successorsFunction) {
            final HashSet hashSet = new HashSet();
            return new Traversal<Object>(successorsFunction) { // from class: com.google.common.graph.Traverser.Traversal.1
                @Override // com.google.common.graph.Traverser.Traversal
                public Object g(Deque deque) {
                    Iterator it = (Iterator) deque.getFirst();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Objects.requireNonNull(next);
                        if (hashSet.add(next)) {
                            return next;
                        }
                    }
                    deque.removeFirst();
                    return null;
                }
            };
        }

        public static Traversal c(SuccessorsFunction successorsFunction) {
            return new Traversal<Object>(successorsFunction) { // from class: com.google.common.graph.Traverser.Traversal.2
                @Override // com.google.common.graph.Traverser.Traversal
                public Object g(Deque deque) {
                    Iterator it = (Iterator) deque.getFirst();
                    if (it.hasNext()) {
                        return Preconditions.r(it.next());
                    }
                    deque.removeFirst();
                    return null;
                }
            };
        }

        public final Iterator a(Iterator it) {
            return f(it, InsertionOrder.BACK);
        }

        public final Iterator d(Iterator it) {
            final ArrayDeque arrayDeque = new ArrayDeque();
            final ArrayDeque arrayDeque2 = new ArrayDeque();
            arrayDeque2.add(it);
            return new AbstractIterator<N>() { // from class: com.google.common.graph.Traverser.Traversal.4
                @Override // com.google.common.collect.AbstractIterator
                public Object b() {
                    while (true) {
                        Object objG = Traversal.this.g(arrayDeque2);
                        if (objG == null) {
                            return !arrayDeque.isEmpty() ? arrayDeque.pop() : c();
                        }
                        Iterator it2 = Traversal.this.a.a(objG).iterator();
                        if (!it2.hasNext()) {
                            return objG;
                        }
                        arrayDeque2.addFirst(it2);
                        arrayDeque.push(objG);
                    }
                }
            };
        }

        public final Iterator e(Iterator it) {
            return f(it, InsertionOrder.FRONT);
        }

        public final Iterator f(Iterator it, final InsertionOrder insertionOrder) {
            final ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(it);
            return new AbstractIterator<N>() { // from class: com.google.common.graph.Traverser.Traversal.3
                @Override // com.google.common.collect.AbstractIterator
                public Object b() {
                    do {
                        Object objG = Traversal.this.g(arrayDeque);
                        if (objG != null) {
                            Iterator it2 = Traversal.this.a.a(objG).iterator();
                            if (it2.hasNext()) {
                                insertionOrder.e(arrayDeque, it2);
                            }
                            return objG;
                        }
                    } while (!arrayDeque.isEmpty());
                    return c();
                }
            };
        }

        public abstract Object g(Deque deque);
    }

    public abstract Traversal a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum InsertionOrder {
        FRONT { // from class: com.google.common.graph.Traverser.InsertionOrder.1
            @Override // com.google.common.graph.Traverser.InsertionOrder
            public void e(Deque deque, Object obj) {
                deque.addFirst(obj);
            }
        },
        BACK { // from class: com.google.common.graph.Traverser.InsertionOrder.2
            @Override // com.google.common.graph.Traverser.InsertionOrder
            public void e(Deque deque, Object obj) {
                deque.addLast(obj);
            }
        };

        public abstract void e(Deque deque, Object obj);

        /* synthetic */ InsertionOrder(AnonymousClass1 anonymousClass1) {
            this();
        }
    }
}
