package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import com.google.common.primitives.Ints;
import defpackage.cl3;
import defpackage.nl3;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class TreeMultiset<E> extends AbstractSortedMultiset<E> implements Serializable {
    private static final long serialVersionUID = 1;
    public final transient Reference e;
    public final transient GeneralRange f;
    public final transient AvlNode g;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.TreeMultiset$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BoundType.values().length];
            a = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int e(AvlNode avlNode) {
                return avlNode.b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long f(AvlNode avlNode) {
                if (avlNode == null) {
                    return 0L;
                }
                return avlNode.d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int e(AvlNode avlNode) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long f(AvlNode avlNode) {
                if (avlNode == null) {
                    return 0L;
                }
                return avlNode.c;
            }
        };

        public abstract int e(AvlNode avlNode);

        public abstract long f(AvlNode avlNode);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Reference<T> {
        public Object a;

        private Reference() {
        }

        public void a(Object obj, Object obj2) {
            if (this.a == obj) {
                this.a = obj2;
            } else {
                gj.a();
            }
        }

        public void b() {
            this.a = null;
        }

        public Object c() {
            return this.a;
        }
    }

    public TreeMultiset(Reference reference, GeneralRange generalRange, AvlNode avlNode) {
        super(generalRange.b());
        this.e = reference;
        this.f = generalRange;
        this.g = avlNode;
    }

    public static int C(AvlNode avlNode) {
        if (avlNode == null) {
            return 0;
        }
        return avlNode.c;
    }

    public static void F(AvlNode avlNode, AvlNode avlNode2) {
        avlNode.i = avlNode2;
        avlNode2.h = avlNode;
    }

    public static void H(AvlNode avlNode, AvlNode avlNode2, AvlNode avlNode3) {
        F(avlNode, avlNode2);
        F(avlNode2, avlNode3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        Serialization.a(AbstractSortedMultiset.class, "comparator").b(this, comparator);
        Serialization.a(TreeMultiset.class, "range").b(this, GeneralRange.a(comparator));
        Serialization.a(TreeMultiset.class, "rootReference").b(this, new Reference());
        AvlNode avlNode = new AvlNode();
        Serialization.a(TreeMultiset.class, "header").b(this, avlNode);
        F(avlNode, avlNode);
        Serialization.f(this, objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(n().comparator());
        Serialization.k(this, objectOutputStream);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int A(Object obj, int i) {
        CollectPreconditions.b(i, "occurrences");
        if (i == 0) {
            return j0(obj);
        }
        Preconditions.d(this.f.c(obj));
        AvlNode avlNode = (AvlNode) this.e.c();
        if (avlNode != null) {
            int[] iArr = new int[1];
            this.e.a(avlNode, avlNode.o(comparator(), obj, i, iArr));
            return iArr[0];
        }
        comparator().compare(obj, obj);
        AvlNode avlNode2 = new AvlNode(obj, i);
        AvlNode avlNode3 = this.g;
        H(avlNode3, avlNode2, avlNode3);
        this.e.a(avlNode, avlNode2);
        return 0;
    }

    public final long B(Aggregate aggregate) {
        AvlNode avlNode = (AvlNode) this.e.c();
        long jF = aggregate.f(avlNode);
        if (this.f.i()) {
            jF -= z(aggregate, avlNode);
        }
        return this.f.j() ? jF - y(aggregate, avlNode) : jF;
    }

    public final AvlNode D() {
        AvlNode avlNodeL;
        AvlNode avlNode = (AvlNode) this.e.c();
        if (avlNode == null) {
            return null;
        }
        if (this.f.i()) {
            Object objA = NullnessCasts.a(this.f.f());
            avlNodeL = avlNode.s(comparator(), objA);
            if (avlNodeL == null) {
                return null;
            }
            if (this.f.e() == BoundType.OPEN && comparator().compare(objA, avlNodeL.x()) == 0) {
                avlNodeL = avlNodeL.L();
            }
        } else {
            avlNodeL = this.g.L();
        }
        if (avlNodeL == this.g || !this.f.c(avlNodeL.x())) {
            return null;
        }
        return avlNodeL;
    }

    public final AvlNode E() {
        AvlNode avlNodeZ;
        AvlNode avlNode = (AvlNode) this.e.c();
        if (avlNode == null) {
            return null;
        }
        if (this.f.j()) {
            Object objA = NullnessCasts.a(this.f.h());
            avlNodeZ = avlNode.v(comparator(), objA);
            if (avlNodeZ == null) {
                return null;
            }
            if (this.f.g() == BoundType.OPEN && comparator().compare(objA, avlNodeZ.x()) == 0) {
                avlNodeZ = avlNodeZ.z();
            }
        } else {
            avlNodeZ = this.g.z();
        }
        if (avlNodeZ == this.g || !this.f.c(avlNodeZ.x())) {
            return null;
        }
        return avlNodeZ;
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ SortedMultiset G() {
        return super.G();
    }

    public final Multiset.Entry I(final AvlNode avlNode) {
        return new Multisets.AbstractEntry<E>() { // from class: com.google.common.collect.TreeMultiset.1
            @Override // com.google.common.collect.Multiset.Entry
            public Object a() {
                return avlNode.x();
            }

            @Override // com.google.common.collect.Multiset.Entry
            public int getCount() {
                int iW = avlNode.w();
                return iW == 0 ? TreeMultiset.this.j0(a()) : iW;
            }
        };
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ SortedMultiset I0(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return super.I0(obj, boundType, obj2, boundType2);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int M(Object obj, int i) {
        CollectPreconditions.b(i, "count");
        if (!this.f.c(obj)) {
            Preconditions.d(i == 0);
            return 0;
        }
        AvlNode avlNode = (AvlNode) this.e.c();
        if (avlNode == null) {
            if (i > 0) {
                A(obj, i);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.e.a(avlNode, avlNode.K(comparator(), obj, i, iArr));
        return iArr[0];
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public boolean Q(Object obj, int i, int i2) {
        CollectPreconditions.b(i2, "newCount");
        CollectPreconditions.b(i, "oldCount");
        Preconditions.d(this.f.c(obj));
        AvlNode avlNode = (AvlNode) this.e.c();
        if (avlNode != null) {
            int[] iArr = new int[1];
            this.e.a(avlNode, avlNode.J(comparator(), obj, i, i2, iArr));
            return iArr[0] == i;
        }
        if (i != 0) {
            return false;
        }
        if (i2 > 0) {
            A(obj, i2);
        }
        return true;
    }

    @Override // com.google.common.collect.SortedMultiset
    public SortedMultiset c0(Object obj, BoundType boundType) {
        return new TreeMultiset(this.e, this.f.k(GeneralRange.n(comparator(), obj, boundType)), this.g);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.f.i() || this.f.j()) {
            Iterators.e(g());
            return;
        }
        AvlNode avlNodeL = this.g.L();
        while (true) {
            AvlNode avlNode = this.g;
            if (avlNodeL == avlNode) {
                F(avlNode, avlNode);
                this.e.b();
                return;
            }
            AvlNode avlNodeL2 = avlNodeL.L();
            avlNodeL.b = 0;
            avlNodeL.f = null;
            avlNodeL.g = null;
            avlNodeL.h = null;
            avlNodeL.i = null;
            avlNodeL = avlNodeL2;
        }
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractMultiset
    public int e() {
        return Ints.k(B(Aggregate.DISTINCT));
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractMultiset
    public Iterator f() {
        return Multisets.e(g());
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ Multiset.Entry firstEntry() {
        return super.firstEntry();
    }

    @Override // com.google.common.collect.AbstractMultiset
    public Iterator g() {
        return new Iterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.TreeMultiset.2
            public AvlNode a;
            public Multiset.Entry b;

            {
                this.a = TreeMultiset.this.D();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Multiset.Entry next() {
                if (!hasNext()) {
                    nl3.a();
                    return null;
                }
                TreeMultiset treeMultiset = TreeMultiset.this;
                AvlNode avlNode = this.a;
                Objects.requireNonNull(avlNode);
                Multiset.Entry entryI = treeMultiset.I(avlNode);
                this.b = entryI;
                if (this.a.L() == TreeMultiset.this.g) {
                    this.a = null;
                    return entryI;
                }
                this.a = this.a.L();
                return entryI;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.a == null) {
                    return false;
                }
                if (!TreeMultiset.this.f.l(this.a.x())) {
                    return true;
                }
                this.a = null;
                return false;
            }

            @Override // java.util.Iterator
            public void remove() {
                Preconditions.y(this.b != null, "no calls to next() since the last call to remove()");
                TreeMultiset.this.M(this.b.a(), 0);
                this.b = null;
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public Iterator iterator() {
        return Multisets.j(this);
    }

    @Override // com.google.common.collect.Multiset
    public int j0(Object obj) {
        try {
            AvlNode avlNode = (AvlNode) this.e.c();
            if (this.f.c(obj) && avlNode != null) {
                return avlNode.t(comparator(), obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.AbstractSortedMultiset
    public Iterator k() {
        return new Iterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.TreeMultiset.3
            public AvlNode a;
            public Multiset.Entry b = null;

            {
                this.a = TreeMultiset.this.E();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Multiset.Entry next() {
                if (!hasNext()) {
                    nl3.a();
                    return null;
                }
                Objects.requireNonNull(this.a);
                Multiset.Entry entryI = TreeMultiset.this.I(this.a);
                this.b = entryI;
                if (this.a.z() == TreeMultiset.this.g) {
                    this.a = null;
                    return entryI;
                }
                this.a = this.a.z();
                return entryI;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.a == null) {
                    return false;
                }
                if (!TreeMultiset.this.f.m(this.a.x())) {
                    return true;
                }
                this.a = null;
                return false;
            }

            @Override // java.util.Iterator
            public void remove() {
                Preconditions.y(this.b != null, "no calls to next() since the last call to remove()");
                TreeMultiset.this.M(this.b.a(), 0);
                this.b = null;
            }
        };
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ Multiset.Entry lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ NavigableSet n() {
        return super.n();
    }

    @Override // com.google.common.collect.SortedMultiset
    public SortedMultiset p0(Object obj, BoundType boundType) {
        return new TreeMultiset(this.e, this.f.k(GeneralRange.d(comparator(), obj, boundType)), this.g);
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ Multiset.Entry pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ Multiset.Entry pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return Ints.k(B(Aggregate.SIZE));
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int t(Object obj, int i) {
        CollectPreconditions.b(i, "occurrences");
        if (i == 0) {
            return j0(obj);
        }
        AvlNode avlNode = (AvlNode) this.e.c();
        int[] iArr = new int[1];
        try {
            if (this.f.c(obj) && avlNode != null) {
                this.e.a(avlNode, avlNode.E(comparator(), obj, i, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    public final long y(Aggregate aggregate, AvlNode avlNode) {
        long jF;
        long jY;
        if (avlNode == null) {
            return 0L;
        }
        int iCompare = comparator().compare(NullnessCasts.a(this.f.h()), avlNode.x());
        if (iCompare > 0) {
            return y(aggregate, avlNode.g);
        }
        if (iCompare == 0) {
            int i = AnonymousClass4.a[this.f.g().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return aggregate.f(avlNode.g);
                }
                cl3.a();
                return 0L;
            }
            jF = aggregate.e(avlNode);
            jY = aggregate.f(avlNode.g);
        } else {
            jF = aggregate.f(avlNode.g) + aggregate.e(avlNode);
            jY = y(aggregate, avlNode.f);
        }
        return jF + jY;
    }

    public final long z(Aggregate aggregate, AvlNode avlNode) {
        long jF;
        long jZ;
        if (avlNode == null) {
            return 0L;
        }
        int iCompare = comparator().compare(NullnessCasts.a(this.f.f()), avlNode.x());
        if (iCompare < 0) {
            return z(aggregate, avlNode.f);
        }
        if (iCompare == 0) {
            int i = AnonymousClass4.a[this.f.e().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return aggregate.f(avlNode.f);
                }
                cl3.a();
                return 0L;
            }
            jF = aggregate.e(avlNode);
            jZ = aggregate.f(avlNode.f);
        } else {
            jF = aggregate.f(avlNode.f) + aggregate.e(avlNode);
            jZ = z(aggregate, avlNode.g);
        }
        return jF + jZ;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AvlNode<E> {
        public final Object a;
        public int b;
        public int c;
        public long d;
        public int e;
        public AvlNode f;
        public AvlNode g;
        public AvlNode h;
        public AvlNode i;

        public AvlNode(Object obj, int i) {
            Preconditions.d(i > 0);
            this.a = obj;
            this.b = i;
            this.d = i;
            this.c = 1;
            this.e = 1;
            this.f = null;
            this.g = null;
        }

        public static long M(AvlNode avlNode) {
            if (avlNode == null) {
                return 0L;
            }
            return avlNode.d;
        }

        public static int y(AvlNode avlNode) {
            if (avlNode == null) {
                return 0;
            }
            return avlNode.e;
        }

        public final AvlNode A() {
            int iR = r();
            if (iR == -2) {
                Objects.requireNonNull(this.g);
                if (this.g.r() > 0) {
                    this.g = this.g.I();
                }
                return H();
            }
            if (iR != 2) {
                C();
                return this;
            }
            Objects.requireNonNull(this.f);
            if (this.f.r() < 0) {
                this.f = this.f.H();
            }
            return I();
        }

        public final void B() {
            D();
            C();
        }

        public final void C() {
            this.e = Math.max(y(this.f), y(this.g)) + 1;
        }

        public final void D() {
            this.c = TreeMultiset.C(this.f) + 1 + TreeMultiset.C(this.g);
            this.d = this.b + M(this.f) + M(this.g);
        }

        public AvlNode E(Comparator comparator, Object obj, int i, int[] iArr) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f = avlNode.E(comparator, obj, i, iArr);
                int i2 = iArr[0];
                if (i2 > 0) {
                    if (i >= i2) {
                        this.c--;
                        this.d -= i2;
                    } else {
                        this.d -= i;
                    }
                }
                return i2 == 0 ? this : A();
            }
            if (iCompare <= 0) {
                int i3 = this.b;
                iArr[0] = i3;
                if (i >= i3) {
                    return u();
                }
                this.b = i3 - i;
                this.d -= i;
                return this;
            }
            AvlNode avlNode2 = this.g;
            if (avlNode2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.g = avlNode2.E(comparator, obj, i, iArr);
            int i4 = iArr[0];
            if (i4 > 0) {
                if (i >= i4) {
                    this.c--;
                    this.d -= i4;
                } else {
                    this.d -= i;
                }
            }
            return A();
        }

        public final AvlNode F(AvlNode avlNode) {
            AvlNode avlNode2 = this.g;
            if (avlNode2 == null) {
                return this.f;
            }
            this.g = avlNode2.F(avlNode);
            this.c--;
            this.d -= avlNode.b;
            return A();
        }

        public final AvlNode G(AvlNode avlNode) {
            AvlNode avlNode2 = this.f;
            if (avlNode2 == null) {
                return this.g;
            }
            this.f = avlNode2.G(avlNode);
            this.c--;
            this.d -= avlNode.b;
            return A();
        }

        public final AvlNode H() {
            Preconditions.x(this.g != null);
            AvlNode avlNode = this.g;
            this.g = avlNode.f;
            avlNode.f = this;
            avlNode.d = this.d;
            avlNode.c = this.c;
            B();
            avlNode.C();
            return avlNode;
        }

        public final AvlNode I() {
            Preconditions.x(this.f != null);
            AvlNode avlNode = this.f;
            this.f = avlNode.g;
            avlNode.g = this;
            avlNode.d = this.d;
            avlNode.c = this.c;
            B();
            avlNode.C();
            return avlNode;
        }

        public AvlNode J(Comparator comparator, Object obj, int i, int i2, int[] iArr) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f;
                if (avlNode != null) {
                    this.f = avlNode.J(comparator, obj, i, i2, iArr);
                    int i3 = iArr[0];
                    if (i3 == i) {
                        if (i2 == 0 && i3 != 0) {
                            this.c--;
                        } else if (i2 > 0 && i3 == 0) {
                            this.c++;
                        }
                        this.d += i2 - i3;
                    }
                    return A();
                }
                iArr[0] = 0;
                if (i == 0 && i2 > 0) {
                    return p(obj, i2);
                }
            } else if (iCompare > 0) {
                AvlNode avlNode2 = this.g;
                if (avlNode2 != null) {
                    this.g = avlNode2.J(comparator, obj, i, i2, iArr);
                    int i4 = iArr[0];
                    if (i4 == i) {
                        if (i2 == 0 && i4 != 0) {
                            this.c--;
                        } else if (i2 > 0 && i4 == 0) {
                            this.c++;
                        }
                        this.d += i2 - i4;
                    }
                    return A();
                }
                iArr[0] = 0;
                if (i == 0 && i2 > 0) {
                    return q(obj, i2);
                }
            } else {
                int i5 = this.b;
                iArr[0] = i5;
                if (i == i5) {
                    if (i2 == 0) {
                        return u();
                    }
                    this.d += i2 - i5;
                    this.b = i2;
                }
            }
            return this;
        }

        public AvlNode K(Comparator comparator, Object obj, int i, int[] iArr) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return i > 0 ? p(obj, i) : this;
                }
                this.f = avlNode.K(comparator, obj, i, iArr);
                if (i == 0 && iArr[0] != 0) {
                    this.c--;
                } else if (i > 0 && iArr[0] == 0) {
                    this.c++;
                }
                this.d += i - iArr[0];
                return A();
            }
            if (iCompare <= 0) {
                iArr[0] = this.b;
                if (i == 0) {
                    return u();
                }
                this.d += i - r3;
                this.b = i;
                return this;
            }
            AvlNode avlNode2 = this.g;
            if (avlNode2 == null) {
                iArr[0] = 0;
                return i > 0 ? q(obj, i) : this;
            }
            this.g = avlNode2.K(comparator, obj, i, iArr);
            if (i == 0 && iArr[0] != 0) {
                this.c--;
            } else if (i > 0 && iArr[0] == 0) {
                this.c++;
            }
            this.d += i - iArr[0];
            return A();
        }

        public final AvlNode L() {
            AvlNode avlNode = this.i;
            Objects.requireNonNull(avlNode);
            return avlNode;
        }

        public AvlNode o(Comparator comparator, Object obj, int i, int[] iArr) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return p(obj, i);
                }
                int i2 = avlNode.e;
                AvlNode avlNodeO = avlNode.o(comparator, obj, i, iArr);
                this.f = avlNodeO;
                if (iArr[0] == 0) {
                    this.c++;
                }
                this.d += i;
                if (avlNodeO.e != i2) {
                    return A();
                }
            } else {
                if (iCompare <= 0) {
                    int i3 = this.b;
                    iArr[0] = i3;
                    long j = i;
                    Preconditions.d(((long) i3) + j <= 2147483647L);
                    this.b += i;
                    this.d += j;
                    return this;
                }
                AvlNode avlNode2 = this.g;
                if (avlNode2 == null) {
                    iArr[0] = 0;
                    return q(obj, i);
                }
                int i4 = avlNode2.e;
                AvlNode avlNodeO2 = avlNode2.o(comparator, obj, i, iArr);
                this.g = avlNodeO2;
                if (iArr[0] == 0) {
                    this.c++;
                }
                this.d += i;
                if (avlNodeO2.e != i4) {
                    return A();
                }
            }
            return this;
        }

        public final AvlNode p(Object obj, int i) {
            this.f = new AvlNode(obj, i);
            TreeMultiset.H(z(), this.f, this);
            this.e = Math.max(2, this.e);
            this.c++;
            this.d += i;
            return this;
        }

        public final AvlNode q(Object obj, int i) {
            AvlNode avlNode = new AvlNode(obj, i);
            this.g = avlNode;
            TreeMultiset.H(this, avlNode, L());
            this.e = Math.max(2, this.e);
            this.c++;
            this.d += i;
            return this;
        }

        public final int r() {
            return y(this.f) - y(this.g);
        }

        public final AvlNode s(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f;
                if (avlNode != null) {
                    return (AvlNode) MoreObjects.a(avlNode.s(comparator, obj), this);
                }
            } else if (iCompare != 0) {
                AvlNode avlNode2 = this.g;
                if (avlNode2 == null) {
                    return null;
                }
                return avlNode2.s(comparator, obj);
            }
            return this;
        }

        public int t(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f;
                if (avlNode == null) {
                    return 0;
                }
                return avlNode.t(comparator, obj);
            }
            if (iCompare <= 0) {
                return this.b;
            }
            AvlNode avlNode2 = this.g;
            if (avlNode2 == null) {
                return 0;
            }
            return avlNode2.t(comparator, obj);
        }

        public String toString() {
            return Multisets.h(x(), w()).toString();
        }

        public final AvlNode u() {
            int i = this.b;
            this.b = 0;
            TreeMultiset.F(z(), L());
            AvlNode avlNode = this.f;
            AvlNode avlNode2 = this.g;
            if (avlNode == null) {
                return avlNode2;
            }
            if (avlNode2 == null) {
                return avlNode;
            }
            if (avlNode.e >= avlNode2.e) {
                AvlNode avlNodeZ = z();
                avlNodeZ.f = this.f.F(avlNodeZ);
                avlNodeZ.g = this.g;
                avlNodeZ.c = this.c - 1;
                avlNodeZ.d = this.d - i;
                return avlNodeZ.A();
            }
            AvlNode avlNodeL = L();
            avlNodeL.g = this.g.G(avlNodeL);
            avlNodeL.f = this.f;
            avlNodeL.c = this.c - 1;
            avlNodeL.d = this.d - i;
            return avlNodeL.A();
        }

        public final AvlNode v(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare > 0) {
                AvlNode avlNode = this.g;
                if (avlNode != null) {
                    return (AvlNode) MoreObjects.a(avlNode.v(comparator, obj), this);
                }
            } else if (iCompare != 0) {
                AvlNode avlNode2 = this.f;
                if (avlNode2 == null) {
                    return null;
                }
                return avlNode2.v(comparator, obj);
            }
            return this;
        }

        public int w() {
            return this.b;
        }

        public Object x() {
            return NullnessCasts.a(this.a);
        }

        public final AvlNode z() {
            AvlNode avlNode = this.h;
            Objects.requireNonNull(avlNode);
            return avlNode;
        }

        public AvlNode() {
            this.a = null;
            this.b = 1;
        }
    }
}
