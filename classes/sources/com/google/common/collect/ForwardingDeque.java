package com.google.common.collect;

import java.util.Deque;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingDeque<E> extends ForwardingQueue<E> implements Deque<E> {
    @Override // com.google.common.collect.ForwardingQueue
    /* renamed from: R0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract Deque O0();

    @Override // java.util.Deque
    public void addFirst(Object obj) {
        P0().addFirst(obj);
    }

    @Override // java.util.Deque
    public void addLast(Object obj) {
        P0().addLast(obj);
    }

    @Override // java.util.Deque
    public Iterator descendingIterator() {
        return P0().descendingIterator();
    }

    @Override // java.util.Deque
    public Object getFirst() {
        return P0().getFirst();
    }

    @Override // java.util.Deque
    public Object getLast() {
        return P0().getLast();
    }

    @Override // java.util.Deque
    public boolean offerFirst(Object obj) {
        return P0().offerFirst(obj);
    }

    @Override // java.util.Deque
    public boolean offerLast(Object obj) {
        return P0().offerLast(obj);
    }

    @Override // java.util.Deque
    public Object peekFirst() {
        return P0().peekFirst();
    }

    @Override // java.util.Deque
    public Object peekLast() {
        return P0().peekLast();
    }

    @Override // java.util.Deque
    public Object pollFirst() {
        return P0().pollFirst();
    }

    @Override // java.util.Deque
    public Object pollLast() {
        return P0().pollLast();
    }

    @Override // java.util.Deque
    public Object pop() {
        return P0().pop();
    }

    @Override // java.util.Deque
    public void push(Object obj) {
        P0().push(obj);
    }

    @Override // java.util.Deque
    public Object removeFirst() {
        return P0().removeFirst();
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object obj) {
        return P0().removeFirstOccurrence(obj);
    }

    @Override // java.util.Deque
    public Object removeLast() {
        return P0().removeLast();
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object obj) {
        return P0().removeLastOccurrence(obj);
    }
}
