package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class MinMaxPriorityQueue<E> extends AbstractQueue<E> {
    public final Heap a;
    public final Heap b;
    public final int c;
    public Object[] d;
    public int e;
    public int f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder<B> {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class Heap {
        public final Ordering a;
        public Heap b;
        public final /* synthetic */ MinMaxPriorityQueue c;

        public void a(int i, Object obj) {
            int iE = e(i, obj);
            if (iE != i) {
                this = this.b;
                i = iE;
            }
            this.b(i, obj);
        }

        public int b(int i, Object obj) {
            while (i > 2) {
                int iJ = j(i);
                Object objF = this.c.f(iJ);
                if (this.a.compare(objF, obj) <= 0) {
                    break;
                }
                this.c.d[i] = objF;
                i = iJ;
            }
            this.c.d[i] = obj;
            return i;
        }

        public int c(int i, int i2) {
            return this.a.compare(this.c.f(i), this.c.f(i2));
        }

        public int d(int i, Object obj) {
            int iH = h(i);
            if (iH <= 0 || this.a.compare(this.c.f(iH), obj) >= 0) {
                return e(i, obj);
            }
            this.c.d[i] = this.c.f(iH);
            this.c.d[iH] = obj;
            return iH;
        }

        public int e(int i, Object obj) {
            int iM;
            if (i == 0) {
                this.c.d[0] = obj;
                return 0;
            }
            int iL = l(i);
            Object objF = this.c.f(iL);
            if (iL != 0 && (iM = m(l(iL))) != iL && k(iM) >= this.c.e) {
                Object objF2 = this.c.f(iM);
                if (this.a.compare(objF2, objF) < 0) {
                    iL = iM;
                    objF = objF2;
                }
            }
            int iCompare = this.a.compare(objF, obj);
            MinMaxPriorityQueue minMaxPriorityQueue = this.c;
            if (iCompare >= 0) {
                minMaxPriorityQueue.d[i] = obj;
                return i;
            }
            minMaxPriorityQueue.d[i] = objF;
            this.c.d[iL] = obj;
            return iL;
        }

        public int f(int i) {
            while (true) {
                int i2 = i(i);
                if (i2 <= 0) {
                    return i;
                }
                this.c.d[i] = this.c.f(i2);
                i = i2;
            }
        }

        public int g(int i, int i2) {
            if (i >= this.c.e) {
                return -1;
            }
            Preconditions.x(i > 0);
            int iMin = Math.min(i, this.c.e - i2) + i2;
            for (int i3 = i + 1; i3 < iMin; i3++) {
                if (c(i3, i) < 0) {
                    i = i3;
                }
            }
            return i;
        }

        public int h(int i) {
            return g(k(i), 2);
        }

        public int i(int i) {
            int iK = k(i);
            if (iK < 0) {
                return -1;
            }
            return g(k(iK), 4);
        }

        public final int j(int i) {
            return l(l(i));
        }

        public final int k(int i) {
            return (i * 2) + 1;
        }

        public final int l(int i) {
            return (i - 1) / 2;
        }

        public final int m(int i) {
            return (i * 2) + 2;
        }

        public int n(Object obj) {
            int iM;
            int iL = l(this.c.e);
            if (iL != 0 && (iM = m(l(iL))) != iL && k(iM) >= this.c.e) {
                Object objF = this.c.f(iM);
                if (this.a.compare(objF, obj) < 0) {
                    this.c.d[iM] = obj;
                    this.c.d[this.c.e] = objF;
                    return iM;
                }
            }
            return this.c.e;
        }

        public MoveDesc o(int i, int i2, Object obj) {
            int iD = d(i2, obj);
            if (iD == i2) {
                return null;
            }
            MinMaxPriorityQueue minMaxPriorityQueue = this.c;
            Object objF = iD < i ? minMaxPriorityQueue.f(i) : minMaxPriorityQueue.f(l(i));
            if (this.b.b(iD, obj) < i) {
                return new MoveDesc(obj, objF);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class MoveDesc<E> {
        public final Object a;
        public final Object b;

        public MoveDesc(Object obj, Object obj2) {
            this.a = obj;
            this.b = obj2;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class QueueIterator implements Iterator<E> {
        public int a;
        public int b;
        public int c;
        public Queue d;
        public List e;
        public Object f;
        public boolean g;

        public QueueIterator() {
            this.a = -1;
            this.b = -1;
            this.c = MinMaxPriorityQueue.this.f;
        }

        public final void b() {
            if (MinMaxPriorityQueue.this.f == this.c) {
                return;
            }
            gj.a();
        }

        public final boolean c(Iterable iterable, Object obj) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (it.next() == obj) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        public final void d(int i) {
            if (this.b < i) {
                if (this.e != null) {
                    while (i < MinMaxPriorityQueue.this.size() && c(this.e, MinMaxPriorityQueue.this.f(i))) {
                        i++;
                    }
                }
                this.b = i;
            }
        }

        public final boolean e(Object obj) {
            for (int i = 0; i < MinMaxPriorityQueue.this.e; i++) {
                if (MinMaxPriorityQueue.this.d[i] == obj) {
                    MinMaxPriorityQueue.this.r(i);
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Queue queue;
            b();
            d(this.a + 1);
            return this.b < MinMaxPriorityQueue.this.size() || !((queue = this.d) == null || queue.isEmpty());
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            d(this.a + 1);
            if (this.b < MinMaxPriorityQueue.this.size()) {
                int i = this.b;
                this.a = i;
                this.g = true;
                return MinMaxPriorityQueue.this.f(i);
            }
            if (this.d != null) {
                this.a = MinMaxPriorityQueue.this.size();
                Object objPoll = this.d.poll();
                this.f = objPoll;
                if (objPoll != null) {
                    this.g = true;
                    return objPoll;
                }
            }
            throw new NoSuchElementException("iterator moved past last element in queue.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.e(this.g);
            b();
            this.g = false;
            this.c++;
            if (this.a >= MinMaxPriorityQueue.this.size()) {
                Object obj = this.f;
                Objects.requireNonNull(obj);
                Preconditions.x(e(obj));
                this.f = null;
                return;
            }
            MoveDesc moveDescR = MinMaxPriorityQueue.this.r(this.a);
            if (moveDescR != null) {
                if (this.d == null || this.e == null) {
                    this.d = new ArrayDeque();
                    this.e = new ArrayList(3);
                }
                if (!c(this.e, moveDescR.a)) {
                    this.d.add(moveDescR.a);
                }
                if (!c(this.d, moveDescR.b)) {
                    this.e.add(moveDescR.b);
                }
            }
            this.a--;
            this.b--;
        }
    }

    public static int e(int i, int i2) {
        return Math.min(i - 1, i2) + 1;
    }

    public static boolean o(int i) {
        int i2 = ~(~(i + 1));
        Preconditions.y(i2 > 0, "negative index");
        return (1431655765 & i2) > (i2 & (-1431655766));
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(Object obj) {
        offer(obj);
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        Iterator<E> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            offer(it.next());
            z = true;
        }
        return z;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i = 0; i < this.e; i++) {
            this.d[i] = null;
        }
        this.e = 0;
    }

    public final int d() {
        int length = this.d.length;
        return e(length < 64 ? (length + 1) * 2 : IntMath.c(length / 2, 3), this.c);
    }

    public Object f(int i) {
        Object obj = this.d[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    public final MoveDesc g(int i, Object obj) {
        Heap heapK = k(i);
        int iF = heapK.f(i);
        int iB = heapK.b(iF, obj);
        if (iB == iF) {
            return heapK.o(i, iF, obj);
        }
        if (iB < i) {
            return new MoveDesc(obj, f(i));
        }
        return null;
    }

    public final int h() {
        int i = this.e;
        if (i != 1) {
            return (i == 2 || this.b.c(1, 2) <= 0) ? 1 : 2;
        }
        return 0;
    }

    public final void i() {
        if (this.e > this.d.length) {
            Object[] objArr = new Object[d()];
            Object[] objArr2 = this.d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.d = objArr;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new QueueIterator();
    }

    public final Heap k(int i) {
        return o(i) ? this.a : this.b;
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        Preconditions.r(obj);
        this.f++;
        int i = this.e;
        this.e = i + 1;
        i();
        k(i).a(i, obj);
        return this.e <= this.c || pollLast() != obj;
    }

    @Override // java.util.Queue
    public Object peek() {
        if (isEmpty()) {
            return null;
        }
        return f(0);
    }

    @Override // java.util.Queue
    public Object poll() {
        if (isEmpty()) {
            return null;
        }
        return q(0);
    }

    public Object pollLast() {
        if (isEmpty()) {
            return null;
        }
        return q(h());
    }

    public final Object q(int i) {
        Object objF = f(i);
        r(i);
        return objF;
    }

    public MoveDesc r(int i) {
        Preconditions.u(i, this.e);
        this.f++;
        int i2 = this.e - 1;
        this.e = i2;
        if (i2 == i) {
            this.d[i2] = null;
            return null;
        }
        Object objF = f(i2);
        int iN = k(this.e).n(objF);
        if (iN == i) {
            this.d[this.e] = null;
            return null;
        }
        Object objF2 = f(this.e);
        this.d[this.e] = null;
        MoveDesc moveDescG = g(i, objF2);
        return iN < i ? moveDescG == null ? new MoveDesc(objF, objF2) : new MoveDesc(objF, moveDescG.b) : moveDescG;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        int i = this.e;
        Object[] objArr = new Object[i];
        System.arraycopy(this.d, 0, objArr, 0, i);
        return objArr;
    }
}
