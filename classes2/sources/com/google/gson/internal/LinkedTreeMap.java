package com.google.gson.internal;

import defpackage.gj;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator i = new Comparator<Comparable>() { // from class: com.google.gson.internal.LinkedTreeMap.1
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    public final Comparator a;
    public final boolean b;
    public Node c;
    public int d;
    public int e;
    public final Node f;
    public EntrySet g;
    public KeySet h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        public EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.d((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new LinkedTreeMap<K, V>.LinkedTreeMapIterator<Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedTreeMap.EntrySet.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public Map.Entry next() {
                    return b();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Node nodeD;
            if (!(obj instanceof Map.Entry) || (nodeD = LinkedTreeMap.this.d((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.g(nodeD, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.d;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class KeySet extends AbstractSet<K> {
        public KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new LinkedTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.google.gson.internal.LinkedTreeMap.KeySet.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public Object next() {
                    return b().f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.h(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.d;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class LinkedTreeMapIterator<T> implements Iterator<T> {
        public Node a;
        public Node b = null;
        public int c;

        public LinkedTreeMapIterator() {
            this.a = LinkedTreeMap.this.f.d;
            this.c = LinkedTreeMap.this.e;
        }

        public final Node b() {
            Node node = this.a;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (node == linkedTreeMap.f) {
                nl3.a();
                return null;
            }
            if (linkedTreeMap.e != this.c) {
                gj.a();
                return null;
            }
            this.a = node.d;
            this.b = node;
            return node;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.a != LinkedTreeMap.this.f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node node = this.b;
            if (node == null) {
                zr3.a();
                return;
            }
            LinkedTreeMap.this.g(node, true);
            this.b = null;
            this.c = LinkedTreeMap.this.e;
        }
    }

    public LinkedTreeMap(Comparator comparator, boolean z) {
        this.d = 0;
        this.e = 0;
        this.a = comparator == null ? i : comparator;
        this.b = z;
        this.f = new Node(z);
    }

    public static boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    public Node b(Object obj, boolean z) {
        int iCompareTo;
        Node node;
        Comparator comparator = this.a;
        Node node2 = this.c;
        if (node2 != null) {
            Comparable comparable = comparator == i ? (Comparable) obj : null;
            while (true) {
                Object obj2 = node2.f;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return node2;
                }
                Node node3 = iCompareTo < 0 ? node2.b : node2.c;
                if (node3 == null) {
                    break;
                }
                node2 = node3;
            }
        } else {
            iCompareTo = 0;
        }
        Node node4 = node2;
        if (!z) {
            return null;
        }
        Node node5 = this.f;
        if (node4 != null) {
            node = new Node(this.b, node4, obj, node5, node5.e);
            if (iCompareTo < 0) {
                node4.b = node;
            } else {
                node4.c = node;
            }
            f(node4, true);
        } else {
            if (comparator == i && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            node = new Node(this.b, node4, obj, node5, node5.e);
            this.c = node;
        }
        this.d++;
        this.e++;
        return node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.c = null;
        this.d = 0;
        this.e++;
        Node node = this.f;
        node.e = node;
        node.d = node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return e(obj) != null;
    }

    public Node d(Map.Entry entry) {
        Node nodeE = e(entry.getKey());
        if (nodeE == null || !a(nodeE.h, entry.getValue())) {
            return null;
        }
        return nodeE;
    }

    public Node e(Object obj) {
        if (obj != null) {
            try {
                return b(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        EntrySet entrySet = this.g;
        if (entrySet != null) {
            return entrySet;
        }
        EntrySet entrySet2 = new EntrySet();
        this.g = entrySet2;
        return entrySet2;
    }

    public final void f(Node node, boolean z) {
        while (node != null) {
            Node node2 = node.b;
            Node node3 = node.c;
            int i2 = node2 != null ? node2.i : 0;
            int i3 = node3 != null ? node3.i : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                Node node4 = node3.b;
                Node node5 = node3.c;
                int i5 = (node4 != null ? node4.i : 0) - (node5 != null ? node5.i : 0);
                if (i5 == -1 || (i5 == 0 && !z)) {
                    j(node);
                } else {
                    k(node3);
                    j(node);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                Node node6 = node2.b;
                Node node7 = node2.c;
                int i6 = (node6 != null ? node6.i : 0) - (node7 != null ? node7.i : 0);
                if (i6 == 1 || (i6 == 0 && !z)) {
                    k(node);
                } else {
                    j(node2);
                    k(node);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                node.i = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                node.i = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            node = node.a;
        }
    }

    public void g(Node node, boolean z) {
        int i2;
        if (z) {
            Node node2 = node.e;
            node2.d = node.d;
            node.d.e = node2;
        }
        Node node3 = node.b;
        Node node4 = node.c;
        Node node5 = node.a;
        int i3 = 0;
        if (node3 == null || node4 == null) {
            if (node3 != null) {
                i(node, node3);
                node.b = null;
            } else if (node4 != null) {
                i(node, node4);
                node.c = null;
            } else {
                i(node, null);
            }
            f(node5, false);
            this.d--;
            this.e++;
            return;
        }
        Node nodeB = node3.i > node4.i ? node3.b() : node4.a();
        g(nodeB, false);
        Node node6 = node.b;
        if (node6 != null) {
            i2 = node6.i;
            nodeB.b = node6;
            node6.a = nodeB;
            node.b = null;
        } else {
            i2 = 0;
        }
        Node node7 = node.c;
        if (node7 != null) {
            i3 = node7.i;
            nodeB.c = node7;
            node7.a = nodeB;
            node.c = null;
        }
        nodeB.i = Math.max(i2, i3) + 1;
        i(node, nodeB);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Node nodeE = e(obj);
        if (nodeE != null) {
            return nodeE.h;
        }
        return null;
    }

    public Node h(Object obj) {
        Node nodeE = e(obj);
        if (nodeE != null) {
            g(nodeE, true);
        }
        return nodeE;
    }

    public final void i(Node node, Node node2) {
        Node node3 = node.a;
        node.a = null;
        if (node2 != null) {
            node2.a = node3;
        }
        if (node3 == null) {
            this.c = node2;
        } else if (node3.b == node) {
            node3.b = node2;
        } else {
            node3.c = node2;
        }
    }

    public final void j(Node node) {
        Node node2 = node.b;
        Node node3 = node.c;
        Node node4 = node3.b;
        Node node5 = node3.c;
        node.c = node4;
        if (node4 != null) {
            node4.a = node;
        }
        i(node, node3);
        node3.b = node;
        node.a = node3;
        int iMax = Math.max(node2 != null ? node2.i : 0, node4 != null ? node4.i : 0) + 1;
        node.i = iMax;
        node3.i = Math.max(iMax, node5 != null ? node5.i : 0) + 1;
    }

    public final void k(Node node) {
        Node node2 = node.b;
        Node node3 = node.c;
        Node node4 = node2.b;
        Node node5 = node2.c;
        node.b = node5;
        if (node5 != null) {
            node5.a = node;
        }
        i(node, node2);
        node2.c = node;
        node.a = node2;
        int iMax = Math.max(node3 != null ? node3.i : 0, node5 != null ? node5.i : 0) + 1;
        node.i = iMax;
        node2.i = Math.max(iMax, node4 != null ? node4.i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        KeySet keySet = this.h;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet();
        this.h = keySet2;
        return keySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            vo.a("key == null");
            return null;
        }
        if (obj2 == null && !this.b) {
            vo.a("value == null");
            return null;
        }
        Node nodeB = b(obj, true);
        Object obj3 = nodeB.h;
        nodeB.h = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Node nodeH = h(obj);
        if (nodeH != null) {
            return nodeH.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.d;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Node<K, V> implements Map.Entry<K, V> {
        public Node a;
        public Node b;
        public Node c;
        public Node d;
        public Node e;
        public final Object f;
        public final boolean g;
        public Object h;
        public int i;

        public Node(boolean z, Node node, Object obj, Node node2, Node node3) {
            this.a = node;
            this.f = obj;
            this.g = z;
            this.i = 1;
            this.d = node2;
            this.e = node3;
            node3.d = this;
            node2.e = this;
        }

        public Node a() {
            Node<K, V> node = this.b;
            while (true) {
                Node<K, V> node2 = node;
                Node<K, V> node3 = this;
                this = node2;
                if (this == null) {
                    return node3;
                }
                node = this.b;
            }
        }

        public Node b() {
            Node<K, V> node = this.c;
            while (true) {
                Node<K, V> node2 = node;
                Node<K, V> node3 = this;
                this = node2;
                if (this == null) {
                    return node3;
                }
                node = this.c;
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.h;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.h;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj == null && !this.g) {
                vo.a("value == null");
                return null;
            }
            Object obj2 = this.h;
            this.h = obj;
            return obj2;
        }

        public String toString() {
            return this.f + "=" + this.h;
        }

        public Node(boolean z) {
            this.f = null;
            this.g = z;
            this.e = this;
            this.d = this;
        }
    }

    public LinkedTreeMap(boolean z) {
        this(i, z);
    }

    public LinkedTreeMap() {
        this(i, true);
    }
}
