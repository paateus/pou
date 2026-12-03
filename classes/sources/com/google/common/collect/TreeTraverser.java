package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
@Deprecated
/* loaded from: /content/classes.dex */
public abstract class TreeTraverser<T> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.TreeTraverser$1, reason: invalid class name */
    class AnonymousClass1 extends TreeTraverser<Object> {
        public final /* synthetic */ Function a;

        @Override // com.google.common.collect.TreeTraverser
        public Iterable a(Object obj) {
            return (Iterable) this.a.apply(obj);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.TreeTraverser$2, reason: invalid class name */
    class AnonymousClass2 extends FluentIterable<Object> {
        public final /* synthetic */ Object b;
        public final /* synthetic */ TreeTraverser c;

        @Override // java.lang.Iterable
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            return this.c.c(this.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.TreeTraverser$3, reason: invalid class name */
    class AnonymousClass3 extends FluentIterable<Object> {
        public final /* synthetic */ Object b;
        public final /* synthetic */ TreeTraverser c;

        @Override // java.lang.Iterable
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            return this.c.b(this.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.TreeTraverser$4, reason: invalid class name */
    class AnonymousClass4 extends FluentIterable<Object> {
        public final /* synthetic */ Object b;
        public final /* synthetic */ TreeTraverser c;

        @Override // java.lang.Iterable
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            return new BreadthFirstIterator(this.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class BreadthFirstIterator extends UnmodifiableIterator<T> implements PeekingIterator<T> {
        public final Queue a;

        public BreadthFirstIterator(Object obj) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.a = arrayDeque;
            arrayDeque.add(obj);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.a.isEmpty();
        }

        @Override // java.util.Iterator, com.google.common.collect.PeekingIterator
        public Object next() {
            Object objRemove = this.a.remove();
            Iterables.a(this.a, TreeTraverser.this.a(objRemove));
            return objRemove;
        }

        @Override // com.google.common.collect.PeekingIterator
        public Object peek() {
            return this.a.element();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class PostOrderIterator extends AbstractIterator<T> {
        public final ArrayDeque c;

        public PostOrderIterator(Object obj) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.c = arrayDeque;
            arrayDeque.addLast(e(obj));
        }

        @Override // com.google.common.collect.AbstractIterator
        public Object b() {
            while (!this.c.isEmpty()) {
                PostOrderNode postOrderNode = (PostOrderNode) this.c.getLast();
                if (!postOrderNode.b.hasNext()) {
                    this.c.removeLast();
                    return postOrderNode.a;
                }
                this.c.addLast(e(postOrderNode.b.next()));
            }
            return c();
        }

        public final PostOrderNode e(Object obj) {
            return new PostOrderNode(obj, TreeTraverser.this.a(obj).iterator());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class PostOrderNode<T> {
        public final Object a;
        public final Iterator b;

        public PostOrderNode(Object obj, Iterator it) {
            this.a = Preconditions.r(obj);
            this.b = (Iterator) Preconditions.r(it);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class PreOrderIterator extends UnmodifiableIterator<T> {
        public final Deque a;

        public PreOrderIterator(Object obj) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.a = arrayDeque;
            arrayDeque.addLast(Iterators.G(Preconditions.r(obj)));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.a.isEmpty();
        }

        @Override // java.util.Iterator
        public Object next() {
            Iterator it = (Iterator) this.a.getLast();
            Object objR = Preconditions.r(it.next());
            if (!it.hasNext()) {
                this.a.removeLast();
            }
            Iterator<T> it2 = TreeTraverser.this.a(objR).iterator();
            if (it2.hasNext()) {
                this.a.addLast(it2);
            }
            return objR;
        }
    }

    public abstract Iterable a(Object obj);

    public UnmodifiableIterator b(Object obj) {
        return new PostOrderIterator(obj);
    }

    public UnmodifiableIterator c(Object obj) {
        return new PreOrderIterator(obj);
    }
}
