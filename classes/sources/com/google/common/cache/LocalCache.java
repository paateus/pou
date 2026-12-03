package com.google.common.cache;

import com.google.common.base.Equivalence;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.google.common.cache.AbstractCache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LocalCache;
import com.google.common.collect.AbstractSequentialIterator;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.Uninterruptibles;
import defpackage.cl3;
import defpackage.nl3;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    public static final Logger w = Logger.getLogger(LocalCache.class.getName());
    public static final ValueReference x = new ValueReference<Object, Object>() { // from class: com.google.common.cache.LocalCache.1
        @Override // com.google.common.cache.LocalCache.ValueReference
        public ReferenceEntry a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int c() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean d() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object e() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public void b(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ValueReference f(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }
    };
    public static final Queue y = new AbstractQueue<Object>() { // from class: com.google.common.cache.LocalCache.2
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return ImmutableSet.C().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    };
    public final int a;
    public final int b;
    public final Segment[] c;
    public final int d;
    public final Equivalence e;
    public final Equivalence f;
    public final Strength g;
    public final Strength h;
    public final long i;
    public final Weigher j;
    public final long k;
    public final long l;
    public final long m;
    public final Queue n;
    public final RemovalListener o;
    public final Ticker p;
    public final EntryFactory q;
    public final AbstractCache.StatsCounter r;
    public final CacheLoader s;
    public Set t;
    public Collection u;
    public Set v;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class AbstractReferenceEntry<K, V> implements ReferenceEntry<K, V> {
        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry d() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ValueReference e() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int f() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry i() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void j(ValueReference valueReference) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long k() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void n(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry o() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long p() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void q(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry r() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void s(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void t(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void v(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void w(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry x() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AccessQueue<K, V> extends AbstractQueue<ReferenceEntry<K, V>> {
        public final ReferenceEntry a = new AbstractReferenceEntry<K, V>(this) { // from class: com.google.common.cache.LocalCache.AccessQueue.1
            public ReferenceEntry a = this;
            public ReferenceEntry b = this;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public ReferenceEntry i() {
                return this.b;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public long p() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public ReferenceEntry r() {
                return this.a;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void s(ReferenceEntry referenceEntry) {
                this.a = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void w(ReferenceEntry referenceEntry) {
                this.b = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void n(long j) {
            }
        };

        @Override // java.util.Queue
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(ReferenceEntry referenceEntry) {
            LocalCache.b(referenceEntry.i(), referenceEntry.r());
            LocalCache.b(this.a.i(), referenceEntry);
            LocalCache.b(referenceEntry, this.a);
            return true;
        }

        @Override // java.util.Queue
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ReferenceEntry peek() {
            ReferenceEntry referenceEntryR = this.a.r();
            if (referenceEntryR == this.a) {
                return null;
            }
            return referenceEntryR;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            ReferenceEntry referenceEntryR = this.a.r();
            while (true) {
                ReferenceEntry referenceEntry = this.a;
                if (referenceEntryR == referenceEntry) {
                    referenceEntry.s(referenceEntry);
                    ReferenceEntry referenceEntry2 = this.a;
                    referenceEntry2.w(referenceEntry2);
                    return;
                } else {
                    ReferenceEntry referenceEntryR2 = referenceEntryR.r();
                    LocalCache.s(referenceEntryR);
                    referenceEntryR = referenceEntryR2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((ReferenceEntry) obj).r() != NullEntry.INSTANCE;
        }

        @Override // java.util.Queue
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public ReferenceEntry poll() {
            ReferenceEntry referenceEntryR = this.a.r();
            if (referenceEntryR == this.a) {
                return null;
            }
            remove(referenceEntryR);
            return referenceEntryR;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.a.r() == this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new AbstractSequentialIterator<ReferenceEntry<K, V>>(peek()) { // from class: com.google.common.cache.LocalCache.AccessQueue.2
                @Override // com.google.common.collect.AbstractSequentialIterator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public ReferenceEntry a(ReferenceEntry referenceEntry) {
                    ReferenceEntry referenceEntryR = referenceEntry.r();
                    if (referenceEntryR == AccessQueue.this.a) {
                        return null;
                    }
                    return referenceEntryR;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            ReferenceEntry referenceEntry = (ReferenceEntry) obj;
            ReferenceEntry referenceEntryI = referenceEntry.i();
            ReferenceEntry referenceEntryR = referenceEntry.r();
            LocalCache.b(referenceEntryI, referenceEntryR);
            LocalCache.s(referenceEntry);
            return referenceEntryR != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (ReferenceEntry referenceEntryR = this.a.r(); referenceEntryR != this.a; referenceEntryR = referenceEntryR.r()) {
                i++;
            }
            return i;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
      (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x005a: FILLED_NEW_ARRAY 
      (r0v0 com.google.common.cache.LocalCache$EntryFactory)
      (r1v1 com.google.common.cache.LocalCache$EntryFactory)
      (r3v1 com.google.common.cache.LocalCache$EntryFactory)
      (r5v1 com.google.common.cache.LocalCache$EntryFactory)
      (r7v1 com.google.common.cache.LocalCache$EntryFactory)
      (r9v1 com.google.common.cache.LocalCache$EntryFactory)
      (r11v1 com.google.common.cache.LocalCache$EntryFactory)
      (r13v1 com.google.common.cache.LocalCache$EntryFactory)
     A[WRAPPED] (LINE:91) elemType: com.google.common.cache.LocalCache$EntryFactory
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                return new StrongEntry(obj, i, referenceEntry);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                e(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                return new StrongAccessEntry(obj, i, referenceEntry);
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                i(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                return new StrongWriteEntry(obj, i, referenceEntry);
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                e(referenceEntry, referenceEntryF);
                i(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                return new StrongAccessWriteEntry(obj, i, referenceEntry);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                return new WeakEntry(segment.h, obj, i, referenceEntry);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                e(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                return new WeakAccessEntry(segment.h, obj, i, referenceEntry);
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                i(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                return new WeakWriteEntry(segment.h, obj, i, referenceEntry);
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                e(referenceEntry, referenceEntryF);
                i(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i, ReferenceEntry referenceEntry) {
                return new WeakAccessWriteEntry(segment.h, obj, i, referenceEntry);
            }
        };

        public static final EntryFactory[] i = {new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i2, ReferenceEntry referenceEntry) {
                return new StrongEntry(obj, i2, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                e(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i2, ReferenceEntry referenceEntry) {
                return new StrongAccessEntry(obj, i2, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                i(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i2, ReferenceEntry referenceEntry) {
                return new StrongWriteEntry(obj, i2, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                e(referenceEntry, referenceEntryF);
                i(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i2, ReferenceEntry referenceEntry) {
                return new StrongAccessWriteEntry(obj, i2, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i2, ReferenceEntry referenceEntry) {
                return new WeakEntry(segment.h, obj, i2, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                e(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i2, ReferenceEntry referenceEntry) {
                return new WeakAccessEntry(segment.h, obj, i2, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                i(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i2, ReferenceEntry referenceEntry) {
                return new WeakWriteEntry(segment.h, obj, i2, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
                ReferenceEntry referenceEntryF = super.f(segment, referenceEntry, referenceEntry2, obj);
                e(referenceEntry, referenceEntryF);
                i(referenceEntry, referenceEntryF);
                return referenceEntryF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public ReferenceEntry k(Segment segment, Object obj, int i2, ReferenceEntry referenceEntry) {
                return new WeakAccessWriteEntry(segment.h, obj, i2, referenceEntry);
            }
        }};

        static {
        }

        public EntryFactory() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static EntryFactory j(Strength strength, boolean z, boolean z2) {
            return i[(strength == Strength.WEAK ? (char) 4 : (char) 0) | (z ? 1 : 0) | (z2 ? 2 : 0)];
        }

        public static EntryFactory valueOf(String str) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, str);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) j.clone();
        }

        public void e(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            referenceEntry2.n(referenceEntry.p());
            LocalCache.b(referenceEntry.i(), referenceEntry2);
            LocalCache.b(referenceEntry2, referenceEntry.r());
            LocalCache.s(referenceEntry);
        }

        public ReferenceEntry f(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj) {
            return k(segment, obj, referenceEntry.f(), referenceEntry2);
        }

        public void i(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            referenceEntry2.q(referenceEntry.k());
            LocalCache.d(referenceEntry.x(), referenceEntry2);
            LocalCache.d(referenceEntry2, referenceEntry.o());
            LocalCache.t(referenceEntry);
        }

        public abstract ReferenceEntry k(Segment segment, Object obj, int i2, ReferenceEntry referenceEntry);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class EntryIterator extends LocalCache<K, V>.HashIterator<Map.Entry<K, V>> {
        public EntryIterator(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            return d();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class EntrySet extends LocalCache<K, V>.AbstractCacheSet<Map.Entry<K, V>> {
        public EntrySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = LocalCache.this.get(key)) != null && LocalCache.this.f.d(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new EntryIterator(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && LocalCache.this.remove(key, entry.getValue());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class HashIterator<T> implements Iterator<T> {
        public int a;
        public int b = -1;
        public Segment c;
        public AtomicReferenceArray d;
        public ReferenceEntry e;
        public WriteThroughEntry f;
        public WriteThroughEntry g;

        public HashIterator() {
            this.a = LocalCache.this.c.length - 1;
            b();
        }

        public final void b() {
            this.f = null;
            if (e() || f()) {
                return;
            }
            while (true) {
                int i = this.a;
                if (i < 0) {
                    return;
                }
                Segment[] segmentArr = LocalCache.this.c;
                this.a = i - 1;
                Segment segment = segmentArr[i];
                this.c = segment;
                if (segment.b != 0) {
                    this.d = this.c.f;
                    this.b = r0.length() - 1;
                    if (f()) {
                        return;
                    }
                }
            }
        }

        public boolean c(ReferenceEntry referenceEntry) {
            try {
                long jA = LocalCache.this.p.a();
                Object key = referenceEntry.getKey();
                Object objL = LocalCache.this.l(referenceEntry, jA);
                if (objL == null) {
                    this.c.G();
                    return false;
                }
                this.f = new WriteThroughEntry(key, objL);
                this.c.G();
                return true;
            } catch (Throwable th) {
                this.c.G();
                throw th;
            }
        }

        public WriteThroughEntry d() {
            WriteThroughEntry writeThroughEntry = this.f;
            if (writeThroughEntry == null) {
                nl3.a();
                return null;
            }
            this.g = writeThroughEntry;
            b();
            return this.g;
        }

        public boolean e() {
            ReferenceEntry referenceEntry = this.e;
            if (referenceEntry == null) {
                return false;
            }
            while (true) {
                this.e = referenceEntry.d();
                ReferenceEntry referenceEntry2 = this.e;
                if (referenceEntry2 == null) {
                    return false;
                }
                if (c(referenceEntry2)) {
                    return true;
                }
                referenceEntry = this.e;
            }
        }

        public boolean f() {
            while (true) {
                int i = this.b;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.d;
                this.b = i - 1;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(i);
                this.e = referenceEntry;
                if (referenceEntry != null && (c(referenceEntry) || e())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            Preconditions.x(this.g != null);
            LocalCache.this.remove(this.g.getKey());
            this.g = null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class KeyIterator extends LocalCache<K, V>.HashIterator<K> {
        public KeyIterator(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return d().getKey();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class KeySet extends LocalCache<K, V>.AbstractCacheSet<K> {
        public KeySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LocalCache.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new KeyIterator(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LocalCache.this.remove(obj) != null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements LoadingCache<K, V>, Serializable {
        private static final long serialVersionUID = 1;
        public transient LoadingCache n;

        public LoadingSerializationProxy(LocalCache localCache) {
            super(localCache);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.n = Q0().c(this.l);
        }

        private Object readResolve() {
            return this.n;
        }

        @Override // com.google.common.cache.LoadingCache, com.google.common.base.Function
        public Object apply(Object obj) {
            return this.n.apply(obj);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements LoadingCache<K, V> {
        private static final long serialVersionUID = 1;

        public LocalLoadingCache(CacheBuilder cacheBuilder, CacheLoader cacheLoader) {
            super();
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use LoadingSerializationProxy");
        }

        public Object a(Object obj) {
            try {
                return get(obj);
            } catch (ExecutionException e) {
                throw new UncheckedExecutionException(e.getCause());
            }
        }

        @Override // com.google.common.cache.LoadingCache, com.google.common.base.Function
        public final Object apply(Object obj) {
            return a(obj);
        }

        @Override // com.google.common.cache.LoadingCache
        public Object get(Object obj) {
            return this.a.m(obj);
        }

        @Override // com.google.common.cache.LocalCache.LocalManualCache
        public Object writeReplace() {
            return new LoadingSerializationProxy(this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Segment<K, V> extends ReentrantLock {
        public final LocalCache a;
        public volatile int b;
        public long c;
        public int d;
        public int e;
        public volatile AtomicReferenceArray f;
        public final long g;
        public final ReferenceQueue h;
        public final ReferenceQueue i;
        public final Queue j;
        public final AtomicInteger k = new AtomicInteger();
        public final Queue l;
        public final Queue m;
        public final AbstractCache.StatsCounter n;

        public Segment(LocalCache localCache, int i, long j, AbstractCache.StatsCounter statsCounter) {
            this.a = localCache;
            this.g = j;
            this.n = (AbstractCache.StatsCounter) Preconditions.r(statsCounter);
            z(F(i));
            this.h = localCache.H() ? new ReferenceQueue() : null;
            this.i = localCache.I() ? new ReferenceQueue() : null;
            this.j = localCache.G() ? new ConcurrentLinkedQueue() : LocalCache.g();
            this.l = localCache.K() ? new WriteQueue() : LocalCache.g();
            this.m = localCache.G() ? new AccessQueue() : LocalCache.g();
        }

        public static /* synthetic */ void a(Segment segment, Object obj, int i, LoadingValueReference loadingValueReference, ListenableFuture listenableFuture) {
            segment.getClass();
            try {
                segment.s(obj, i, loadingValueReference, listenableFuture);
            } catch (Throwable th) {
                LocalCache.w.log(Level.WARNING, "Exception thrown during refresh", th);
                loadingValueReference.m(th);
            }
        }

        /* JADX WARN: Finally extract failed */
        public LoadingValueReference A(Object obj, int i, boolean z) {
            lock();
            try {
                long jA = this.a.p.a();
                I(jA);
                AtomicReferenceArray atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryD = referenceEntry; referenceEntryD != null; referenceEntryD = referenceEntryD.d()) {
                    Object key = referenceEntryD.getKey();
                    if (referenceEntryD.f() == i && key != null && this.a.e.d(obj, key)) {
                        ValueReference valueReferenceE = referenceEntryD.e();
                        if (!valueReferenceE.d() && (!z || jA - referenceEntryD.k() >= this.a.m)) {
                            this.d++;
                            LoadingValueReference loadingValueReference = new LoadingValueReference(valueReferenceE);
                            referenceEntryD.j(loadingValueReference);
                            unlock();
                            H();
                            return loadingValueReference;
                        }
                        unlock();
                        H();
                        return null;
                    }
                }
                this.d++;
                LoadingValueReference loadingValueReference2 = new LoadingValueReference();
                ReferenceEntry referenceEntryE = E(obj, i, referenceEntry);
                referenceEntryE.j(loadingValueReference2);
                atomicReferenceArray.set(length, referenceEntryE);
                unlock();
                H();
                return loadingValueReference2;
            } catch (Throwable th) {
                unlock();
                H();
                throw th;
            }
        }

        public ListenableFuture B(final Object obj, final int i, final LoadingValueReference loadingValueReference, CacheLoader cacheLoader) {
            final ListenableFuture listenableFutureK = loadingValueReference.k(obj, cacheLoader);
            listenableFutureK.W(new Runnable() { // from class: com.google.common.cache.c
                @Override // java.lang.Runnable
                public final void run() {
                    LocalCache.Segment.a(this.a, obj, i, loadingValueReference, listenableFutureK);
                }
            }, MoreExecutors.a());
            return listenableFutureK;
        }

        public Object C(Object obj, int i, LoadingValueReference loadingValueReference, CacheLoader cacheLoader) {
            return s(obj, i, loadingValueReference, loadingValueReference.k(obj, cacheLoader));
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a0, code lost:
        
            if (r2 == false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
        
            r13 = new com.google.common.cache.LocalCache.LoadingValueReference();
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
        
            if (r12 != null) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a9, code lost:
        
            r12 = E(r16, r3, r11);
            r12.j(r13);
            r9.set(r10, r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
        
            r12.j(r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
        
            unlock();
            H();
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00bd, code lost:
        
            if (r2 == false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00bf, code lost:
        
            monitor-enter(r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00c2, code lost:
        
            r0 = C(r16, r3, r13, r18);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00c6, code lost:
        
            monitor-exit(r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d0, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d1, code lost:
        
            r15.n.c(1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00d6, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
        
            return h0(r12, r16, r14);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object D(Object obj, int i, CacheLoader cacheLoader) {
            boolean z;
            ValueReference valueReferenceE;
            int i2 = i;
            lock();
            try {
                long jA = this.a.p.a();
                I(jA);
                int i3 = this.b - 1;
                AtomicReferenceArray atomicReferenceArray = this.f;
                int length = i2 & (atomicReferenceArray.length() - 1);
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                ReferenceEntry referenceEntryE = referenceEntry;
                while (true) {
                    LoadingValueReference loadingValueReference = null;
                    if (referenceEntryE == null) {
                        z = true;
                        valueReferenceE = null;
                        break;
                    }
                    long j = jA;
                    Object key = referenceEntryE.getKey();
                    if (referenceEntryE.f() == i2 && key != null && this.a.e.d(obj, key)) {
                        valueReferenceE = referenceEntryE.e();
                        if (valueReferenceE.d()) {
                            z = false;
                        } else {
                            Object obj2 = valueReferenceE.get();
                            if (obj2 == null) {
                                m(key, i2, obj2, valueReferenceE.c(), RemovalCause.COLLECTED);
                                i2 = i;
                            } else {
                                if (!this.a.o(referenceEntryE, j)) {
                                    M(referenceEntryE, j);
                                    this.n.b(1);
                                    unlock();
                                    H();
                                    return obj2;
                                }
                                i2 = i;
                                m(key, i2, obj2, valueReferenceE.c(), RemovalCause.EXPIRED);
                            }
                            this.l.remove(referenceEntryE);
                            this.m.remove(referenceEntryE);
                            this.b = i3;
                            z = true;
                        }
                    } else {
                        referenceEntryE = referenceEntryE.d();
                        jA = j;
                    }
                }
            } catch (Throwable th) {
                unlock();
                H();
                throw th;
            }
        }

        public ReferenceEntry E(Object obj, int i, ReferenceEntry referenceEntry) {
            return this.a.q.k(this, Preconditions.r(obj), i, referenceEntry);
        }

        public AtomicReferenceArray F(int i) {
            return new AtomicReferenceArray(i);
        }

        public void G() {
            if ((this.k.incrementAndGet() & 63) == 0) {
                b();
            }
        }

        public void H() {
            b0();
        }

        public void I(long j) {
            a0(j);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
        
            unlock();
            H();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object J(Object obj, int i, Object obj2, boolean z) {
            ReferenceEntry referenceEntry;
            int i2;
            lock();
            try {
                long jA = this.a.p.a();
                I(jA);
                if (this.b + 1 > this.e) {
                    o();
                }
                AtomicReferenceArray atomicReferenceArray = this.f;
                int length = i & (atomicReferenceArray.length() - 1);
                ReferenceEntry referenceEntry2 = (ReferenceEntry) atomicReferenceArray.get(length);
                ReferenceEntry referenceEntryD = referenceEntry2;
                while (true) {
                    if (referenceEntryD == null) {
                        this.d++;
                        ReferenceEntry referenceEntryE = E(obj, i, referenceEntry2);
                        d0(referenceEntryE, obj, obj2, jA);
                        atomicReferenceArray.set(length, referenceEntryE);
                        this.b++;
                        n(referenceEntryE);
                        break;
                    }
                    Object key = referenceEntryD.getKey();
                    if (referenceEntryD.f() == i && key != null && this.a.e.d(obj, key)) {
                        ValueReference valueReferenceE = referenceEntryD.e();
                        Object obj3 = valueReferenceE.get();
                        if (obj3 != null) {
                            long j = jA;
                            ReferenceEntry referenceEntry3 = referenceEntryD;
                            if (z) {
                                M(referenceEntry3, j);
                                unlock();
                                H();
                                return obj3;
                            }
                            this.d++;
                            m(obj, i, obj3, valueReferenceE.c(), RemovalCause.REPLACED);
                            d0(referenceEntry3, obj, obj2, j);
                            n(referenceEntry3);
                            unlock();
                            H();
                            return obj3;
                        }
                        this.d++;
                        if (valueReferenceE.isActive()) {
                            m(obj, i, obj3, valueReferenceE.c(), RemovalCause.COLLECTED);
                            ReferenceEntry referenceEntry4 = referenceEntryD;
                            d0(referenceEntry4, obj, obj2, jA);
                            i2 = this.b;
                            referenceEntry = referenceEntry4;
                        } else {
                            ReferenceEntry referenceEntry5 = referenceEntryD;
                            d0(referenceEntry5, obj, obj2, jA);
                            referenceEntry = referenceEntry5;
                            i2 = this.b + 1;
                        }
                        this.b = i2;
                        n(referenceEntry);
                    } else {
                        long j2 = jA;
                        referenceEntryD = referenceEntryD.d();
                        jA = j2;
                    }
                }
            } catch (Throwable th) {
                unlock();
                H();
                throw th;
            }
        }

        public boolean K(ReferenceEntry referenceEntry, int i) throws Throwable {
            Segment<K, V> segment;
            AtomicReferenceArray atomicReferenceArray;
            int length;
            ReferenceEntry referenceEntry2;
            ReferenceEntry referenceEntryD;
            lock();
            try {
                atomicReferenceArray = this.f;
                length = (atomicReferenceArray.length() - 1) & i;
                referenceEntry2 = (ReferenceEntry) atomicReferenceArray.get(length);
                referenceEntryD = referenceEntry2;
            } catch (Throwable th) {
                th = th;
                segment = this;
            }
            while (referenceEntryD != null) {
                if (referenceEntryD == referenceEntry) {
                    this.d++;
                    segment = this;
                    ReferenceEntry referenceEntryX = segment.X(referenceEntry2, referenceEntryD, referenceEntryD.getKey(), i, referenceEntryD.e().get(), referenceEntryD.e(), RemovalCause.COLLECTED);
                    int i2 = segment.b - 1;
                    atomicReferenceArray.set(length, referenceEntryX);
                    segment.b = i2;
                    segment.unlock();
                    segment.H();
                    return true;
                }
                segment = this;
                int i3 = i;
                try {
                    referenceEntryD = referenceEntryD.d();
                    this = segment;
                    i = i3;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                segment.unlock();
                segment.H();
                throw th3;
            }
            Segment<K, V> segment2 = this;
            segment2.unlock();
            segment2.H();
            return false;
        }

        public boolean L(Object obj, int i, ValueReference valueReference) throws Throwable {
            Segment<K, V> segment;
            AtomicReferenceArray atomicReferenceArray;
            int length;
            ReferenceEntry referenceEntry;
            ReferenceEntry referenceEntryD;
            lock();
            try {
                atomicReferenceArray = this.f;
                length = (atomicReferenceArray.length() - 1) & i;
                referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                referenceEntryD = referenceEntry;
            } catch (Throwable th) {
                th = th;
                segment = this;
            }
            while (referenceEntryD != null) {
                Object key = referenceEntryD.getKey();
                if (referenceEntryD.f() == i && key != null && this.a.e.d(obj, key)) {
                    if (referenceEntryD.e() != valueReference) {
                        Segment<K, V> segment2 = this;
                        segment2.unlock();
                        if (!segment2.isHeldByCurrentThread()) {
                            segment2.H();
                        }
                        return false;
                    }
                    this.d++;
                    segment = this;
                    ReferenceEntry referenceEntryX = segment.X(referenceEntry, referenceEntryD, key, i, valueReference.get(), valueReference, RemovalCause.COLLECTED);
                    int i2 = segment.b - 1;
                    atomicReferenceArray.set(length, referenceEntryX);
                    segment.b = i2;
                    segment.unlock();
                    if (!segment.isHeldByCurrentThread()) {
                        segment.H();
                    }
                    return true;
                }
                segment = this;
                int i3 = i;
                ValueReference valueReference2 = valueReference;
                try {
                    referenceEntryD = referenceEntryD.d();
                    this = segment;
                    i = i3;
                    valueReference = valueReference2;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                segment.unlock();
                if (segment.isHeldByCurrentThread()) {
                    throw th3;
                }
                segment.H();
                throw th3;
            }
            Segment<K, V> segment3 = this;
            segment3.unlock();
            if (!segment3.isHeldByCurrentThread()) {
                segment3.H();
            }
            return false;
        }

        public void M(ReferenceEntry referenceEntry, long j) {
            if (this.a.x()) {
                referenceEntry.n(j);
            }
            this.m.add(referenceEntry);
        }

        public void N(ReferenceEntry referenceEntry, long j) {
            if (this.a.x()) {
                referenceEntry.n(j);
            }
            this.j.add(referenceEntry);
        }

        public void P(ReferenceEntry referenceEntry, int i, long j) {
            j();
            this.c += i;
            if (this.a.x()) {
                referenceEntry.n(j);
            }
            if (this.a.z()) {
                referenceEntry.q(j);
            }
            this.m.add(referenceEntry);
            this.l.add(referenceEntry);
        }

        public Object Q(Object obj, int i, CacheLoader cacheLoader, boolean z) {
            LoadingValueReference loadingValueReferenceA = A(obj, i, z);
            if (loadingValueReferenceA == null) {
                return null;
            }
            ListenableFuture listenableFutureB = B(obj, i, loadingValueReferenceA, cacheLoader);
            if (listenableFutureB.isDone()) {
                try {
                    return Uninterruptibles.a(listenableFutureB);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r9 = r5.e();
            r8 = r9.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r8 == null) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            r12 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            r10 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r12 = r0;
            r3 = r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
        
            if (r9.isActive() == false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            r12 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            r11.d++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
        
            r3 = r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
        
            r11 = r3.X(r4, r5, r6, r13, r8, r9, r10);
            r12 = r3.b - 1;
            r0.set(r1, r11);
            r3.b = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
        
            r3.unlock();
            r3.H();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
        
            return r8;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object R(Object obj, int i) throws Throwable {
            Segment<K, V> segment;
            ReferenceEntry referenceEntryD;
            lock();
            try {
                I(this.a.p.a());
                AtomicReferenceArray atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                referenceEntryD = referenceEntry;
            } catch (Throwable th) {
                th = th;
                segment = this;
            }
            while (true) {
                if (referenceEntryD == null) {
                    break;
                }
                Object key = referenceEntryD.getKey();
                if (referenceEntryD.f() == i && key != null && this.a.e.d(obj, key)) {
                    break;
                }
                segment = this;
                int i2 = i;
                try {
                    referenceEntryD = referenceEntryD.d();
                    this = segment;
                    i = i2;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                segment.unlock();
                segment.H();
                throw th3;
            }
            Segment<K, V> segment2 = this;
            segment2.unlock();
            segment2.H();
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r10 = r6.e();
            r9 = r10.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
        
            if (r12.a.f.d(r15, r9) == false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        
            r13 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
        
            r11 = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
        
            r13 = r0;
            r4 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        
            if (r9 != null) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
        
            if (r10.isActive() == false) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        
            r13 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            r12.d++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
        
            r4 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
        
            r12 = r4.X(r5, r6, r7, r14, r9, r10, r11);
            r13 = r4.b - 1;
            r0.set(r1, r12);
            r4.b = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
        
            if (r11 != com.google.common.cache.RemovalCause.EXPLICIT) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
        
            r4.unlock();
            r4.H();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
        
            return r2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean S(Object obj, int i, Object obj2) throws Throwable {
            Segment<K, V> segment;
            ReferenceEntry referenceEntryD;
            lock();
            try {
                I(this.a.p.a());
                AtomicReferenceArray atomicReferenceArray = this.f;
                boolean z = true;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                referenceEntryD = referenceEntry;
            } catch (Throwable th) {
                th = th;
                segment = this;
            }
            while (true) {
                if (referenceEntryD == null) {
                    break;
                }
                Object key = referenceEntryD.getKey();
                if (referenceEntryD.f() == i && key != null && this.a.e.d(obj, key)) {
                    break;
                }
                segment = this;
                int i2 = i;
                try {
                    referenceEntryD = referenceEntryD.d();
                    this = segment;
                    i = i2;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                segment.unlock();
                segment.H();
                throw th3;
            }
            Segment<K, V> segment2 = this;
            segment2.unlock();
            segment2.H();
            return false;
        }

        public void T(ReferenceEntry referenceEntry) {
            m(referenceEntry.getKey(), referenceEntry.f(), referenceEntry.e().get(), referenceEntry.e().c(), RemovalCause.COLLECTED);
            this.l.remove(referenceEntry);
            this.m.remove(referenceEntry);
        }

        public boolean U(ReferenceEntry referenceEntry, int i, RemovalCause removalCause) {
            AtomicReferenceArray atomicReferenceArray = this.f;
            int length = (atomicReferenceArray.length() - 1) & i;
            ReferenceEntry referenceEntry2 = (ReferenceEntry) atomicReferenceArray.get(length);
            for (ReferenceEntry referenceEntryD = referenceEntry2; referenceEntryD != null; referenceEntryD = referenceEntryD.d()) {
                if (referenceEntryD == referenceEntry) {
                    this.d++;
                    ReferenceEntry referenceEntryX = X(referenceEntry2, referenceEntryD, referenceEntryD.getKey(), i, referenceEntryD.e().get(), referenceEntryD.e(), removalCause);
                    int i2 = this.b - 1;
                    atomicReferenceArray.set(length, referenceEntryX);
                    this.b = i2;
                    return true;
                }
            }
            return false;
        }

        public ReferenceEntry V(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            int i = this.b;
            ReferenceEntry referenceEntryD = referenceEntry2.d();
            while (referenceEntry != referenceEntry2) {
                ReferenceEntry referenceEntryH = h(referenceEntry, referenceEntryD);
                if (referenceEntryH != null) {
                    referenceEntryD = referenceEntryH;
                } else {
                    T(referenceEntry);
                    i--;
                }
                referenceEntry = referenceEntry.d();
            }
            this.b = i;
            return referenceEntryD;
        }

        public boolean W(Object obj, int i, LoadingValueReference loadingValueReference) {
            lock();
            try {
                AtomicReferenceArray atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                ReferenceEntry referenceEntryD = referenceEntry;
                while (true) {
                    if (referenceEntryD == null) {
                        break;
                    }
                    Object key = referenceEntryD.getKey();
                    if (referenceEntryD.f() != i || key == null || !this.a.e.d(obj, key)) {
                        referenceEntryD = referenceEntryD.d();
                    } else if (referenceEntryD.e() == loadingValueReference) {
                        if (loadingValueReference.isActive()) {
                            referenceEntryD.j(loadingValueReference.j());
                        } else {
                            atomicReferenceArray.set(length, V(referenceEntry, referenceEntryD));
                        }
                        unlock();
                        H();
                        return true;
                    }
                }
                unlock();
                H();
                return false;
            } catch (Throwable th) {
                unlock();
                H();
                throw th;
            }
        }

        public ReferenceEntry X(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj, int i, Object obj2, ValueReference valueReference, RemovalCause removalCause) {
            m(obj, i, obj2, valueReference.c(), removalCause);
            this.l.remove(referenceEntry2);
            this.m.remove(referenceEntry2);
            if (!valueReference.d()) {
                return V(referenceEntry, referenceEntry2);
            }
            valueReference.b(null);
            return referenceEntry;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object Y(Object obj, int i, Object obj2) {
            lock();
            try {
                long jA = this.a.p.a();
                I(jA);
                AtomicReferenceArray atomicReferenceArray = this.f;
                int length = i & (atomicReferenceArray.length() - 1);
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                ReferenceEntry referenceEntryD = referenceEntry;
                while (true) {
                    if (referenceEntryD == null) {
                        break;
                    }
                    Object key = referenceEntryD.getKey();
                    if (referenceEntryD.f() == i && key != null && this.a.e.d(obj, key)) {
                        long j = jA;
                        ValueReference valueReferenceE = referenceEntryD.e();
                        Object obj3 = valueReferenceE.get();
                        if (obj3 != null) {
                            ReferenceEntry referenceEntry2 = referenceEntryD;
                            this.d++;
                            m(obj, i, obj3, valueReferenceE.c(), RemovalCause.REPLACED);
                            d0(referenceEntry2, obj, obj2, j);
                            n(referenceEntry2);
                            unlock();
                            H();
                            return obj3;
                        }
                        if (valueReferenceE.isActive()) {
                            this.d++;
                            ReferenceEntry referenceEntryX = X(referenceEntry, referenceEntryD, key, i, obj3, valueReferenceE, RemovalCause.COLLECTED);
                            int i2 = this.b - 1;
                            atomicReferenceArray.set(length, referenceEntryX);
                            this.b = i2;
                        }
                    } else {
                        ReferenceEntry referenceEntry3 = referenceEntry;
                        long j2 = jA;
                        referenceEntryD = referenceEntryD.d();
                        referenceEntry = referenceEntry3;
                        jA = j2;
                    }
                }
            } finally {
                unlock();
                H();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean Z(Object obj, int i, Object obj2, Object obj3) {
            int i2 = i;
            lock();
            try {
                long jA = this.a.p.a();
                I(jA);
                AtomicReferenceArray atomicReferenceArray = this.f;
                int length = i2 & (atomicReferenceArray.length() - 1);
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                ReferenceEntry referenceEntryD = referenceEntry;
                while (true) {
                    if (referenceEntryD == null) {
                        break;
                    }
                    ReferenceEntry referenceEntry2 = referenceEntryD;
                    Object key = referenceEntry2.getKey();
                    if (referenceEntry2.f() == i2 && key != null && this.a.e.d(obj, key)) {
                        long j = jA;
                        ValueReference valueReferenceE = referenceEntry2.e();
                        Object obj4 = valueReferenceE.get();
                        if (obj4 == null) {
                            if (valueReferenceE.isActive()) {
                                this.d++;
                                ReferenceEntry referenceEntryX = X(referenceEntry, referenceEntry2, key, i2, obj4, valueReferenceE, RemovalCause.COLLECTED);
                                int i3 = this.b - 1;
                                atomicReferenceArray.set(length, referenceEntryX);
                                this.b = i3;
                            }
                        } else {
                            if (this.a.f.d(obj2, obj4)) {
                                this.d++;
                                m(obj, i, obj4, valueReferenceE.c(), RemovalCause.REPLACED);
                                d0(referenceEntry2, obj, obj3, j);
                                n(referenceEntry2);
                                return true;
                            }
                            M(referenceEntry2, j);
                        }
                    } else {
                        ReferenceEntry referenceEntry3 = referenceEntry;
                        long j2 = jA;
                        referenceEntryD = referenceEntry2.d();
                        referenceEntry = referenceEntry3;
                        i2 = i;
                        jA = j2;
                    }
                }
            } finally {
                unlock();
                H();
            }
        }

        public void a0(long j) {
            if (tryLock()) {
                try {
                    k();
                    p(j);
                    this.k.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public void b() {
            a0(this.a.p.a());
            b0();
        }

        public void b0() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.a.u();
        }

        public void c() throws Throwable {
            Segment<K, V> segment;
            if (this.b == 0) {
                return;
            }
            lock();
            try {
                I(this.a.p.a());
                AtomicReferenceArray atomicReferenceArray = this.f;
                for (int i = 0; i < atomicReferenceArray.length(); i++) {
                    ReferenceEntry referenceEntryD = (ReferenceEntry) atomicReferenceArray.get(i);
                    while (referenceEntryD != null) {
                        if (referenceEntryD.e().isActive()) {
                            Object key = referenceEntryD.getKey();
                            Object obj = referenceEntryD.e().get();
                            segment = this;
                            try {
                                segment.m(key, referenceEntryD.f(), obj, referenceEntryD.e().c(), (key == null || obj == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT);
                            } catch (Throwable th) {
                                th = th;
                                segment.unlock();
                                segment.H();
                                throw th;
                            }
                        } else {
                            segment = this;
                        }
                        referenceEntryD = referenceEntryD.d();
                        this = segment;
                    }
                }
                segment = this;
                for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                    atomicReferenceArray.set(i2, null);
                }
                segment.e();
                segment.l.clear();
                segment.m.clear();
                segment.k.set(0);
                segment.d++;
                segment.b = 0;
                segment.unlock();
                segment.H();
            } catch (Throwable th2) {
                th = th2;
                segment = this;
            }
        }

        public Object c0(ReferenceEntry referenceEntry, Object obj, int i, Object obj2, long j, CacheLoader cacheLoader) {
            Object objQ;
            return (!this.a.A() || j - referenceEntry.k() <= this.a.m || referenceEntry.e().d() || (objQ = Q(obj, i, cacheLoader, true)) == null) ? obj2 : objQ;
        }

        public void d() {
            while (this.h.poll() != null) {
            }
        }

        public void d0(ReferenceEntry referenceEntry, Object obj, Object obj2, long j) {
            ValueReference valueReferenceE = referenceEntry.e();
            int iA = this.a.j.a(obj, obj2);
            Preconditions.y(iA >= 0, "Weights must be non-negative");
            referenceEntry.j(this.a.h.f(this, referenceEntry, obj2, iA));
            P(referenceEntry, iA, j);
            valueReferenceE.b(obj2);
        }

        public void e() {
            if (this.a.H()) {
                d();
            }
            if (this.a.I()) {
                f();
            }
        }

        public boolean e0(Object obj, int i, LoadingValueReference loadingValueReference, Object obj2) {
            lock();
            try {
                long jA = this.a.p.a();
                I(jA);
                int i2 = this.b + 1;
                if (i2 > this.e) {
                    o();
                    i2 = this.b + 1;
                }
                AtomicReferenceArray atomicReferenceArray = this.f;
                int length = i & (atomicReferenceArray.length() - 1);
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                ReferenceEntry referenceEntryD = referenceEntry;
                while (true) {
                    if (referenceEntryD == null) {
                        this.d++;
                        ReferenceEntry referenceEntryE = E(obj, i, referenceEntry);
                        d0(referenceEntryE, obj, obj2, jA);
                        atomicReferenceArray.set(length, referenceEntryE);
                        this.b = i2;
                        n(referenceEntryE);
                        break;
                    }
                    Object key = referenceEntryD.getKey();
                    if (referenceEntryD.f() == i && key != null && this.a.e.d(obj, key)) {
                        ValueReference valueReferenceE = referenceEntryD.e();
                        Object obj3 = valueReferenceE.get();
                        if (loadingValueReference != valueReferenceE && (obj3 != null || valueReferenceE == LocalCache.x)) {
                            m(obj, i, obj2, 0, RemovalCause.REPLACED);
                            unlock();
                            H();
                            return false;
                        }
                        this.d++;
                        if (loadingValueReference.isActive()) {
                            m(obj, i, obj3, loadingValueReference.c(), obj3 == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                            i2--;
                        }
                        ReferenceEntry referenceEntry2 = referenceEntryD;
                        d0(referenceEntry2, obj, obj2, jA);
                        this.b = i2;
                        n(referenceEntry2);
                    } else {
                        referenceEntryD = referenceEntryD.d();
                    }
                }
                unlock();
                H();
                return true;
            } catch (Throwable th) {
                unlock();
                H();
                throw th;
            }
        }

        public void f() {
            while (this.i.poll() != null) {
            }
        }

        public void f0() {
            if (tryLock()) {
                try {
                    k();
                } finally {
                    unlock();
                }
            }
        }

        public boolean g(Object obj, int i) {
            try {
                if (this.b == 0) {
                    return false;
                }
                ReferenceEntry referenceEntryW = w(obj, i, this.a.p.a());
                if (referenceEntryW == null) {
                    return false;
                }
                return referenceEntryW.e().get() != null;
            } finally {
                G();
            }
        }

        public void g0(long j) {
            if (tryLock()) {
                try {
                    p(j);
                } finally {
                    unlock();
                }
            }
        }

        public ReferenceEntry h(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            Object key = referenceEntry.getKey();
            if (key == null) {
                return null;
            }
            ValueReference valueReferenceE = referenceEntry.e();
            Object obj = valueReferenceE.get();
            if (obj == null && valueReferenceE.isActive()) {
                return null;
            }
            ReferenceEntry referenceEntryF = this.a.q.f(this, referenceEntry, referenceEntry2, key);
            referenceEntryF.j(valueReferenceE.f(this.i, obj, referenceEntryF));
            return referenceEntryF;
        }

        public Object h0(ReferenceEntry referenceEntry, Object obj, ValueReference valueReference) {
            if (!valueReference.d()) {
                cl3.a();
                return null;
            }
            Preconditions.C(!Thread.holdsLock(referenceEntry), "Recursive load of: %s", obj);
            try {
                Object objE = valueReference.e();
                if (objE != null) {
                    N(referenceEntry, this.a.p.a());
                    return objE;
                }
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + obj + ".");
            } finally {
                this.n.c(1);
            }
        }

        public void i() throws Throwable {
            int i = 0;
            do {
                Object objPoll = this.h.poll();
                if (objPoll == null) {
                    return;
                }
                this.a.v((ReferenceEntry) objPoll);
                i++;
            } while (i != 16);
        }

        public void j() {
            while (true) {
                ReferenceEntry referenceEntry = (ReferenceEntry) this.j.poll();
                if (referenceEntry == null) {
                    return;
                }
                if (this.m.contains(referenceEntry)) {
                    this.m.add(referenceEntry);
                }
            }
        }

        public void k() throws Throwable {
            if (this.a.H()) {
                i();
            }
            if (this.a.I()) {
                l();
            }
        }

        public void l() throws Throwable {
            int i = 0;
            do {
                Object objPoll = this.i.poll();
                if (objPoll == null) {
                    return;
                }
                this.a.w((ValueReference) objPoll);
                i++;
            } while (i != 16);
        }

        public void m(Object obj, int i, Object obj2, int i2, RemovalCause removalCause) {
            this.c -= i2;
            if (removalCause.e()) {
                this.n.a();
            }
            if (this.a.n != LocalCache.y) {
                this.a.n.offer(RemovalNotification.a(obj, obj2, removalCause));
            }
        }

        public void n(ReferenceEntry referenceEntry) {
            if (this.a.h()) {
                j();
                if (referenceEntry.e().c() > this.g && !U(referenceEntry, referenceEntry.f(), RemovalCause.SIZE)) {
                    cl3.a();
                    return;
                }
                while (this.c > this.g) {
                    ReferenceEntry referenceEntryY = y();
                    if (!U(referenceEntryY, referenceEntryY.f(), RemovalCause.SIZE)) {
                        cl3.a();
                        return;
                    }
                }
            }
        }

        public void o() {
            AtomicReferenceArray atomicReferenceArray = this.f;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.b;
            AtomicReferenceArray atomicReferenceArrayF = F(length << 1);
            this.e = (atomicReferenceArrayF.length() * 3) / 4;
            int length2 = atomicReferenceArrayF.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                ReferenceEntry referenceEntryD = (ReferenceEntry) atomicReferenceArray.get(i2);
                if (referenceEntryD != null) {
                    ReferenceEntry referenceEntryD2 = referenceEntryD.d();
                    int iF = referenceEntryD.f() & length2;
                    if (referenceEntryD2 == null) {
                        atomicReferenceArrayF.set(iF, referenceEntryD);
                    } else {
                        ReferenceEntry referenceEntry = referenceEntryD;
                        while (referenceEntryD2 != null) {
                            int iF2 = referenceEntryD2.f() & length2;
                            if (iF2 != iF) {
                                referenceEntry = referenceEntryD2;
                                iF = iF2;
                            }
                            referenceEntryD2 = referenceEntryD2.d();
                        }
                        atomicReferenceArrayF.set(iF, referenceEntry);
                        while (referenceEntryD != referenceEntry) {
                            int iF3 = referenceEntryD.f() & length2;
                            ReferenceEntry referenceEntryH = h(referenceEntryD, (ReferenceEntry) atomicReferenceArrayF.get(iF3));
                            if (referenceEntryH != null) {
                                atomicReferenceArrayF.set(iF3, referenceEntryH);
                            } else {
                                T(referenceEntryD);
                                i--;
                            }
                            referenceEntryD = referenceEntryD.d();
                        }
                    }
                }
            }
            this.f = atomicReferenceArrayF;
            this.b = i;
        }

        public void p(long j) {
            ReferenceEntry referenceEntry;
            ReferenceEntry referenceEntry2;
            j();
            do {
                referenceEntry = (ReferenceEntry) this.l.peek();
                if (referenceEntry == null || !this.a.o(referenceEntry, j)) {
                    do {
                        referenceEntry2 = (ReferenceEntry) this.m.peek();
                        if (referenceEntry2 == null || !this.a.o(referenceEntry2, j)) {
                            return;
                        }
                    } while (U(referenceEntry2, referenceEntry2.f(), RemovalCause.EXPIRED));
                    cl3.a();
                    return;
                }
            } while (U(referenceEntry, referenceEntry.f(), RemovalCause.EXPIRED));
            cl3.a();
        }

        public Object q(Object obj, int i) throws Throwable {
            Segment<K, V> segment;
            try {
                if (this.b != 0) {
                    long jA = this.a.p.a();
                    ReferenceEntry referenceEntryW = w(obj, i, jA);
                    if (referenceEntryW == null) {
                        G();
                        return null;
                    }
                    Object obj2 = referenceEntryW.e().get();
                    try {
                        if (obj2 != null) {
                            N(referenceEntryW, jA);
                            Object objC0 = c0(referenceEntryW, referenceEntryW.getKey(), i, obj2, jA, this.a.s);
                            G();
                            return objC0;
                        }
                        segment = this;
                        segment.f0();
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        G();
                        throw th2;
                    }
                } else {
                    segment = this;
                }
                segment.G();
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public Object r(Object obj, int i, CacheLoader cacheLoader) throws Throwable {
            Segment<K, V> segment;
            Object obj2;
            int i2;
            CacheLoader cacheLoader2;
            ReferenceEntry referenceEntryT;
            Preconditions.r(obj);
            Preconditions.r(cacheLoader);
            try {
                try {
                    try {
                        if (this.b == 0 || (referenceEntryT = t(obj, i)) == null) {
                            segment = this;
                            obj2 = obj;
                            i2 = i;
                            cacheLoader2 = cacheLoader;
                        } else {
                            long jA = this.a.p.a();
                            Object objX = x(referenceEntryT, jA);
                            if (objX != null) {
                                N(referenceEntryT, jA);
                                this.n.b(1);
                                Object objC0 = c0(referenceEntryT, obj, i, objX, jA, cacheLoader);
                                G();
                                return objC0;
                            }
                            segment = this;
                            obj2 = obj;
                            i2 = i;
                            cacheLoader2 = cacheLoader;
                            ValueReference valueReferenceE = referenceEntryT.e();
                            if (valueReferenceE.d()) {
                                Object objH0 = segment.h0(referenceEntryT, obj2, valueReferenceE);
                                segment.G();
                                return objH0;
                            }
                        }
                        Object objD = segment.D(obj2, i2, cacheLoader2);
                        segment.G();
                        return objD;
                    } catch (ExecutionException e) {
                        e = e;
                        ExecutionException executionException = e;
                        Throwable cause = executionException.getCause();
                        if (cause instanceof Error) {
                            throw new ExecutionError((Error) cause);
                        }
                        if (cause instanceof RuntimeException) {
                            throw new UncheckedExecutionException(cause);
                        }
                        throw executionException;
                    }
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    G();
                    throw th2;
                }
            } catch (ExecutionException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
                Throwable th22 = th;
                G();
                throw th22;
            }
        }

        public Object s(Object obj, int i, LoadingValueReference loadingValueReference, ListenableFuture listenableFuture) throws Throwable {
            Object objA;
            try {
                objA = Uninterruptibles.a(listenableFuture);
                try {
                    if (objA != null) {
                        this.n.e(loadingValueReference.h());
                        e0(obj, i, loadingValueReference, objA);
                        return objA;
                    }
                    throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + obj + ".");
                } catch (Throwable th) {
                    th = th;
                    if (objA == null) {
                        this.n.d(loadingValueReference.h());
                        W(obj, i, loadingValueReference);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                objA = null;
            }
        }

        public ReferenceEntry t(Object obj, int i) {
            for (ReferenceEntry referenceEntryV = v(i); referenceEntryV != null; referenceEntryV = referenceEntryV.d()) {
                if (referenceEntryV.f() == i) {
                    Object key = referenceEntryV.getKey();
                    if (key == null) {
                        f0();
                    } else if (this.a.e.d(obj, key)) {
                        return referenceEntryV;
                    }
                }
            }
            return null;
        }

        public ReferenceEntry v(int i) {
            return (ReferenceEntry) this.f.get(i & (r1.length() - 1));
        }

        public ReferenceEntry w(Object obj, int i, long j) {
            ReferenceEntry referenceEntryT = t(obj, i);
            if (referenceEntryT == null) {
                return null;
            }
            if (!this.a.o(referenceEntryT, j)) {
                return referenceEntryT;
            }
            g0(j);
            return null;
        }

        public Object x(ReferenceEntry referenceEntry, long j) {
            if (referenceEntry.getKey() == null) {
                f0();
                return null;
            }
            Object obj = referenceEntry.e().get();
            if (obj == null) {
                f0();
                return null;
            }
            if (!this.a.o(referenceEntry, j)) {
                return obj;
            }
            g0(j);
            return null;
        }

        public ReferenceEntry y() {
            for (ReferenceEntry referenceEntry : this.m) {
                if (referenceEntry.e().c() > 0) {
                    return referenceEntry;
                }
            }
            cl3.a();
            return null;
        }

        public void z(AtomicReferenceArray atomicReferenceArray) {
            this.e = (atomicReferenceArray.length() * 3) / 4;
            if (!this.a.f()) {
                int i = this.e;
                if (i == this.g) {
                    this.e = i + 1;
                }
            }
            this.f = atomicReferenceArray;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence e() {
                return Equivalence.c();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public ValueReference f(Segment segment, ReferenceEntry referenceEntry, Object obj, int i) {
                return i == 1 ? new StrongValueReference(obj) : new WeightedStrongValueReference(obj, i);
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence e() {
                return Equivalence.f();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public ValueReference f(Segment segment, ReferenceEntry referenceEntry, Object obj, int i) {
                return i == 1 ? new SoftValueReference(segment.i, obj, referenceEntry) : new WeightedSoftValueReference(segment.i, obj, referenceEntry, i);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence e() {
                return Equivalence.f();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public ValueReference f(Segment segment, ReferenceEntry referenceEntry, Object obj, int i) {
                return i == 1 ? new WeakValueReference(segment.i, obj, referenceEntry) : new WeightedWeakValueReference(segment.i, obj, referenceEntry, i);
            }
        };

        public abstract Equivalence e();

        public abstract ValueReference f(Segment segment, ReferenceEntry referenceEntry, Object obj, int i);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class StrongAccessEntry<K, V> extends StrongEntry<K, V> {
        public volatile long e;
        public ReferenceEntry f;
        public ReferenceEntry g;

        public StrongAccessEntry(Object obj, int i, ReferenceEntry referenceEntry) {
            super(obj, i, referenceEntry);
            this.e = Long.MAX_VALUE;
            this.f = LocalCache.r();
            this.g = LocalCache.r();
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry i() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void n(long j) {
            this.e = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long p() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry r() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void s(ReferenceEntry referenceEntry) {
            this.f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void w(ReferenceEntry referenceEntry) {
            this.g = referenceEntry;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class StrongAccessWriteEntry<K, V> extends StrongEntry<K, V> {
        public volatile long e;
        public ReferenceEntry f;
        public ReferenceEntry g;
        public volatile long h;
        public ReferenceEntry i;
        public ReferenceEntry j;

        public StrongAccessWriteEntry(Object obj, int i, ReferenceEntry referenceEntry) {
            super(obj, i, referenceEntry);
            this.e = Long.MAX_VALUE;
            this.f = LocalCache.r();
            this.g = LocalCache.r();
            this.h = Long.MAX_VALUE;
            this.i = LocalCache.r();
            this.j = LocalCache.r();
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry i() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long k() {
            return this.h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void n(long j) {
            this.e = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry o() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long p() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void q(long j) {
            this.h = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry r() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void s(ReferenceEntry referenceEntry) {
            this.f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void t(ReferenceEntry referenceEntry) {
            this.i = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void v(ReferenceEntry referenceEntry) {
            this.j = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void w(ReferenceEntry referenceEntry) {
            this.g = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry x() {
            return this.j;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class StrongEntry<K, V> extends AbstractReferenceEntry<K, V> {
        public final Object a;
        public final int b;
        public final ReferenceEntry c;
        public volatile ValueReference d = LocalCache.E();

        public StrongEntry(Object obj, int i, ReferenceEntry referenceEntry) {
            this.a = obj;
            this.b = i;
            this.c = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry d() {
            return this.c;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ValueReference e() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public int f() {
            return this.b;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public Object getKey() {
            return this.a;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void j(ValueReference valueReference) {
            this.d = valueReference;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class StrongWriteEntry<K, V> extends StrongEntry<K, V> {
        public volatile long e;
        public ReferenceEntry f;
        public ReferenceEntry g;

        public StrongWriteEntry(Object obj, int i, ReferenceEntry referenceEntry) {
            super(obj, i, referenceEntry);
            this.e = Long.MAX_VALUE;
            this.f = LocalCache.r();
            this.g = LocalCache.r();
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long k() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry o() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void q(long j) {
            this.e = j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void t(ReferenceEntry referenceEntry) {
            this.f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void v(ReferenceEntry referenceEntry) {
            this.g = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry x() {
            return this.g;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class ValueIterator extends LocalCache<K, V>.HashIterator<V> {
        public ValueIterator(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return d().getValue();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface ValueReference<K, V> {
        ReferenceEntry a();

        void b(Object obj);

        int c();

        boolean d();

        Object e();

        ValueReference f(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry);

        Object get();

        boolean isActive();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class WeakAccessEntry<K, V> extends WeakEntry<K, V> {
        public volatile long d;
        public ReferenceEntry e;
        public ReferenceEntry f;

        public WeakAccessEntry(ReferenceQueue referenceQueue, Object obj, int i, ReferenceEntry referenceEntry) {
            super(referenceQueue, obj, i, referenceEntry);
            this.d = Long.MAX_VALUE;
            this.e = LocalCache.r();
            this.f = LocalCache.r();
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry i() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void n(long j) {
            this.d = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long p() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry r() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void s(ReferenceEntry referenceEntry) {
            this.e = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void w(ReferenceEntry referenceEntry) {
            this.f = referenceEntry;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class WeakAccessWriteEntry<K, V> extends WeakEntry<K, V> {
        public volatile long d;
        public ReferenceEntry e;
        public ReferenceEntry f;
        public volatile long g;
        public ReferenceEntry h;
        public ReferenceEntry i;

        public WeakAccessWriteEntry(ReferenceQueue referenceQueue, Object obj, int i, ReferenceEntry referenceEntry) {
            super(referenceQueue, obj, i, referenceEntry);
            this.d = Long.MAX_VALUE;
            this.e = LocalCache.r();
            this.f = LocalCache.r();
            this.g = Long.MAX_VALUE;
            this.h = LocalCache.r();
            this.i = LocalCache.r();
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry i() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long k() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void n(long j) {
            this.d = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry o() {
            return this.h;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long p() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void q(long j) {
            this.g = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry r() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void s(ReferenceEntry referenceEntry) {
            this.e = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void t(ReferenceEntry referenceEntry) {
            this.h = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void v(ReferenceEntry referenceEntry) {
            this.i = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void w(ReferenceEntry referenceEntry) {
            this.f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry x() {
            return this.i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class WeakEntry<K, V> extends WeakReference<K> implements ReferenceEntry<K, V> {
        public final int a;
        public final ReferenceEntry b;
        public volatile ValueReference c;

        public WeakEntry(ReferenceQueue referenceQueue, Object obj, int i, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.c = LocalCache.E();
            this.a = i;
            this.b = referenceEntry;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry d() {
            return this.b;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ValueReference e() {
            return this.c;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int f() {
            return this.a;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            return get();
        }

        public ReferenceEntry i() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void j(ValueReference valueReference) {
            this.c = valueReference;
        }

        public long k() {
            throw new UnsupportedOperationException();
        }

        public void n(long j) {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry o() {
            throw new UnsupportedOperationException();
        }

        public long p() {
            throw new UnsupportedOperationException();
        }

        public void q(long j) {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry r() {
            throw new UnsupportedOperationException();
        }

        public void s(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public void t(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public void v(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public void w(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry x() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class WeakWriteEntry<K, V> extends WeakEntry<K, V> {
        public volatile long d;
        public ReferenceEntry e;
        public ReferenceEntry f;

        public WeakWriteEntry(ReferenceQueue referenceQueue, Object obj, int i, ReferenceEntry referenceEntry) {
            super(referenceQueue, obj, i, referenceEntry);
            this.d = Long.MAX_VALUE;
            this.e = LocalCache.r();
            this.f = LocalCache.r();
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long k() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry o() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void q(long j) {
            this.d = j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void t(ReferenceEntry referenceEntry) {
            this.e = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void v(ReferenceEntry referenceEntry) {
            this.f = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public ReferenceEntry x() {
            return this.f;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class WeightedSoftValueReference<K, V> extends SoftValueReference<K, V> {
        public final int b;

        public WeightedSoftValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry, int i) {
            super(referenceQueue, obj, referenceEntry);
            this.b = i;
        }

        @Override // com.google.common.cache.LocalCache.SoftValueReference, com.google.common.cache.LocalCache.ValueReference
        public int c() {
            return this.b;
        }

        @Override // com.google.common.cache.LocalCache.SoftValueReference, com.google.common.cache.LocalCache.ValueReference
        public ValueReference f(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new WeightedSoftValueReference(referenceQueue, obj, referenceEntry, this.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class WeightedStrongValueReference<K, V> extends StrongValueReference<K, V> {
        public final int b;

        public WeightedStrongValueReference(Object obj, int i) {
            super(obj);
            this.b = i;
        }

        @Override // com.google.common.cache.LocalCache.StrongValueReference, com.google.common.cache.LocalCache.ValueReference
        public int c() {
            return this.b;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class WeightedWeakValueReference<K, V> extends WeakValueReference<K, V> {
        public final int b;

        public WeightedWeakValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry, int i) {
            super(referenceQueue, obj, referenceEntry);
            this.b = i;
        }

        @Override // com.google.common.cache.LocalCache.WeakValueReference, com.google.common.cache.LocalCache.ValueReference
        public int c() {
            return this.b;
        }

        @Override // com.google.common.cache.LocalCache.WeakValueReference, com.google.common.cache.LocalCache.ValueReference
        public ValueReference f(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new WeightedWeakValueReference(referenceQueue, obj, referenceEntry, this.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class WriteQueue<K, V> extends AbstractQueue<ReferenceEntry<K, V>> {
        public final ReferenceEntry a = new AbstractReferenceEntry<K, V>(this) { // from class: com.google.common.cache.LocalCache.WriteQueue.1
            public ReferenceEntry a = this;
            public ReferenceEntry b = this;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public long k() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public ReferenceEntry o() {
                return this.a;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void t(ReferenceEntry referenceEntry) {
                this.a = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void v(ReferenceEntry referenceEntry) {
                this.b = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public ReferenceEntry x() {
                return this.b;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void q(long j) {
            }
        };

        @Override // java.util.Queue
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(ReferenceEntry referenceEntry) {
            LocalCache.d(referenceEntry.x(), referenceEntry.o());
            LocalCache.d(this.a.x(), referenceEntry);
            LocalCache.d(referenceEntry, this.a);
            return true;
        }

        @Override // java.util.Queue
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ReferenceEntry peek() {
            ReferenceEntry referenceEntryO = this.a.o();
            if (referenceEntryO == this.a) {
                return null;
            }
            return referenceEntryO;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            ReferenceEntry referenceEntryO = this.a.o();
            while (true) {
                ReferenceEntry referenceEntry = this.a;
                if (referenceEntryO == referenceEntry) {
                    referenceEntry.t(referenceEntry);
                    ReferenceEntry referenceEntry2 = this.a;
                    referenceEntry2.v(referenceEntry2);
                    return;
                } else {
                    ReferenceEntry referenceEntryO2 = referenceEntryO.o();
                    LocalCache.t(referenceEntryO);
                    referenceEntryO = referenceEntryO2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((ReferenceEntry) obj).o() != NullEntry.INSTANCE;
        }

        @Override // java.util.Queue
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public ReferenceEntry poll() {
            ReferenceEntry referenceEntryO = this.a.o();
            if (referenceEntryO == this.a) {
                return null;
            }
            remove(referenceEntryO);
            return referenceEntryO;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.a.o() == this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new AbstractSequentialIterator<ReferenceEntry<K, V>>(peek()) { // from class: com.google.common.cache.LocalCache.WriteQueue.2
                @Override // com.google.common.collect.AbstractSequentialIterator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public ReferenceEntry a(ReferenceEntry referenceEntry) {
                    ReferenceEntry referenceEntryO = referenceEntry.o();
                    if (referenceEntryO == WriteQueue.this.a) {
                        return null;
                    }
                    return referenceEntryO;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            ReferenceEntry referenceEntry = (ReferenceEntry) obj;
            ReferenceEntry referenceEntryX = referenceEntry.x();
            ReferenceEntry referenceEntryO = referenceEntry.o();
            LocalCache.d(referenceEntryX, referenceEntryO);
            LocalCache.t(referenceEntry);
            return referenceEntryO != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (ReferenceEntry referenceEntryO = this.a.o(); referenceEntryO != this.a; referenceEntryO = referenceEntryO.o()) {
                i++;
            }
            return i;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class WriteThroughEntry implements Map.Entry<K, V> {
        public final Object a;
        public Object b;

        public WriteThroughEntry(Object obj, Object obj2) {
            this.a = obj;
            this.b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.a.equals(entry.getKey()) && this.b.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.b.hashCode() ^ this.a.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object objPut = LocalCache.this.put(this.a, obj);
            this.b = obj;
            return objPut;
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    public LocalCache(CacheBuilder cacheBuilder, CacheLoader cacheLoader) {
        this.d = Math.min(cacheBuilder.i(), 65536);
        Strength strengthN = cacheBuilder.n();
        this.g = strengthN;
        this.h = cacheBuilder.u();
        this.e = cacheBuilder.m();
        this.f = cacheBuilder.t();
        long jO = cacheBuilder.o();
        this.i = jO;
        this.j = cacheBuilder.v();
        this.k = cacheBuilder.j();
        this.l = cacheBuilder.k();
        this.m = cacheBuilder.p();
        RemovalListener removalListenerQ = cacheBuilder.q();
        this.o = removalListenerQ;
        this.n = removalListenerQ == CacheBuilder.NullListener.INSTANCE ? g() : new ConcurrentLinkedQueue();
        this.p = cacheBuilder.s(y());
        this.q = EntryFactory.j(strengthN, F(), J());
        this.r = (AbstractCache.StatsCounter) cacheBuilder.r().get();
        this.s = cacheLoader;
        int iMin = Math.min(cacheBuilder.l(), 1073741824);
        if (h() && !f()) {
            iMin = (int) Math.min(iMin, jO);
        }
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        int i4 = 1;
        while (i4 < this.d && (!h() || i4 * 20 <= this.i)) {
            i3++;
            i4 <<= 1;
        }
        this.b = 32 - i3;
        this.a = i4 - 1;
        this.c = q(i4);
        int i5 = iMin / i4;
        while (i2 < (i5 * i4 < iMin ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        if (h()) {
            long j = this.i;
            long j2 = i4;
            long j3 = (j / j2) + 1;
            long j4 = j % j2;
            while (true) {
                Segment[] segmentArr = this.c;
                if (i >= segmentArr.length) {
                    return;
                }
                if (i == j4) {
                    j3--;
                }
                segmentArr[i] = e(i2, j3, (AbstractCache.StatsCounter) cacheBuilder.r().get());
                i++;
            }
        } else {
            while (true) {
                Segment[] segmentArr2 = this.c;
                if (i >= segmentArr2.length) {
                    return;
                }
                segmentArr2[i] = e(i2, -1L, (AbstractCache.StatsCounter) cacheBuilder.r().get());
                i++;
            }
        }
    }

    public static int B(int i) {
        int i2 = i + ((i << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return i6 ^ (i6 >>> 16);
    }

    public static ArrayList D(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterators.a(arrayList, collection.iterator());
        return arrayList;
    }

    public static ValueReference E() {
        return x;
    }

    public static void b(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
        referenceEntry.s(referenceEntry2);
        referenceEntry2.w(referenceEntry);
    }

    public static void d(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
        referenceEntry.t(referenceEntry2);
        referenceEntry2.v(referenceEntry);
    }

    public static Queue g() {
        return y;
    }

    public static ReferenceEntry r() {
        return NullEntry.INSTANCE;
    }

    public static void s(ReferenceEntry referenceEntry) {
        ReferenceEntry referenceEntryR = r();
        referenceEntry.s(referenceEntryR);
        referenceEntry.w(referenceEntryR);
    }

    public static void t(ReferenceEntry referenceEntry) {
        ReferenceEntry referenceEntryR = r();
        referenceEntry.t(referenceEntryR);
        referenceEntry.v(referenceEntryR);
    }

    public boolean A() {
        return this.m > 0;
    }

    public Segment C(int i) {
        return this.c[this.a & (i >>> this.b)];
    }

    public boolean F() {
        return G() || x();
    }

    public boolean G() {
        return i() || h();
    }

    public boolean H() {
        return this.g != Strength.STRONG;
    }

    public boolean I() {
        return this.h != Strength.STRONG;
    }

    public boolean J() {
        return K() || z();
    }

    public boolean K() {
        return j();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() throws Throwable {
        for (Segment segment : this.c) {
            segment.c();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iN = n(obj);
        return C(iN).g(obj, iN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.concurrent.atomic.AtomicReferenceArray] */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z = false;
        if (obj == null) {
            return false;
        }
        long jA = this.p.a();
        Segment[] segmentArr = this.c;
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = segmentArr.length;
            long j2 = 0;
            for (?? r12 = z; r12 < length; r12++) {
                Segment segment = segmentArr[r12];
                int i2 = segment.b;
                ?? r14 = segment.f;
                boolean z2 = z;
                for (?? r15 = z2; r15 < r14.length(); r15++) {
                    ReferenceEntry referenceEntryD = (ReferenceEntry) r14.get(r15);
                    while (referenceEntryD != null) {
                        Segment[] segmentArr2 = segmentArr;
                        Object objX = segment.x(referenceEntryD, jA);
                        ReferenceEntry referenceEntry = referenceEntryD;
                        if (objX != null && this.f.d(obj, objX)) {
                            return true;
                        }
                        referenceEntryD = referenceEntry.d();
                        segmentArr = segmentArr2;
                    }
                }
                j2 += segment.d;
                z = z2;
            }
            boolean z3 = z;
            Segment[] segmentArr3 = segmentArr;
            if (j2 == j) {
                return z3;
            }
            i++;
            j = j2;
            z = z3;
            segmentArr = segmentArr3;
        }
        return z;
    }

    public Segment e(int i, long j, AbstractCache.StatsCounter statsCounter) {
        return new Segment(this, i, j, statsCounter);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.v;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.v = entrySet;
        return entrySet;
    }

    public boolean f() {
        return this.j != CacheBuilder.OneWeigher.INSTANCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iN = n(obj);
        return C(iN).q(obj, iN);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    public boolean h() {
        return this.i >= 0;
    }

    public boolean i() {
        return this.k > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment[] segmentArr = this.c;
        long j = 0;
        for (Segment segment : segmentArr) {
            if (segment.b != 0) {
                return false;
            }
            j += r7.d;
        }
        if (j == 0) {
            return true;
        }
        for (Segment segment2 : segmentArr) {
            if (segment2.b != 0) {
                return false;
            }
            j -= r8.d;
        }
        return j == 0;
    }

    public boolean j() {
        return this.l > 0;
    }

    public Object k(Object obj, CacheLoader cacheLoader) {
        int iN = n(Preconditions.r(obj));
        return C(iN).r(obj, iN, cacheLoader);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.t;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.t = keySet;
        return keySet;
    }

    public Object l(ReferenceEntry referenceEntry, long j) {
        Object obj;
        if (referenceEntry.getKey() == null || (obj = referenceEntry.e().get()) == null || o(referenceEntry, j)) {
            return null;
        }
        return obj;
    }

    public Object m(Object obj) {
        return k(obj, this.s);
    }

    public int n(Object obj) {
        return B(this.e.e(obj));
    }

    public boolean o(ReferenceEntry referenceEntry, long j) {
        Preconditions.r(referenceEntry);
        if (!i() || j - referenceEntry.p() < this.k) {
            return j() && j - referenceEntry.k() >= this.l;
        }
        return true;
    }

    public long p() {
        long jMax = 0;
        for (int i = 0; i < this.c.length; i++) {
            jMax += Math.max(0, r7[i].b);
        }
        return jMax;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        Preconditions.r(obj);
        Preconditions.r(obj2);
        int iN = n(obj);
        return C(iN).J(obj, iN, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object obj, Object obj2) {
        Preconditions.r(obj);
        Preconditions.r(obj2);
        int iN = n(obj);
        return C(iN).J(obj, iN, obj2, true);
    }

    public final Segment[] q(int i) {
        return new Segment[i];
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iN = n(obj);
        return C(iN).S(obj, iN, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, Object obj2, Object obj3) {
        Preconditions.r(obj);
        Preconditions.r(obj3);
        if (obj2 == null) {
            return false;
        }
        int iN = n(obj);
        return C(iN).Z(obj, iN, obj2, obj3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return Ints.k(p());
    }

    public void u() {
        while (true) {
            RemovalNotification removalNotification = (RemovalNotification) this.n.poll();
            if (removalNotification == null) {
                return;
            }
            try {
                this.o.a(removalNotification);
            } catch (Throwable th) {
                w.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    public void v(ReferenceEntry referenceEntry) throws Throwable {
        int iF = referenceEntry.f();
        C(iF).K(referenceEntry, iF);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.u;
        if (collection != null) {
            return collection;
        }
        Values values = new Values();
        this.u = values;
        return values;
    }

    public void w(ValueReference valueReference) throws Throwable {
        ReferenceEntry referenceEntryA = valueReference.a();
        int iF = referenceEntryA.f();
        C(iF).L(referenceEntryA.getKey(), iF, valueReference);
    }

    public boolean x() {
        return i();
    }

    public boolean y() {
        return z() || x();
    }

    public boolean z() {
        return j() || A();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class AbstractCacheSet<T> extends AbstractSet<T> {
        public AbstractCacheSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() throws Throwable {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return LocalCache.D(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return LocalCache.D(this).toArray(objArr);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class Values extends AbstractCollection<V> {
        public Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() throws Throwable {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return LocalCache.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new ValueIterator(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LocalCache.D(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return LocalCache.D(this).toArray(objArr);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class LocalManualCache<K, V> implements Cache<K, V>, Serializable {
        private static final long serialVersionUID = 1;
        public final LocalCache a;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: com.google.common.cache.LocalCache$LocalManualCache$1, reason: invalid class name */
        class AnonymousClass1 extends CacheLoader<Object, Object> {
            public final /* synthetic */ Callable a;

            @Override // com.google.common.cache.CacheLoader
            public Object a(Object obj) {
                return this.a.call();
            }
        }

        public LocalManualCache(CacheBuilder cacheBuilder) {
            this(new LocalCache(cacheBuilder, null));
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use ManualSerializationProxy");
        }

        public Object writeReplace() {
            return new ManualSerializationProxy(this.a);
        }

        public LocalManualCache(LocalCache localCache) {
            this.a = localCache;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum NullEntry implements ReferenceEntry<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry d() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ValueReference e() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int f() {
            return 0;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long k() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long p() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry i() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry o() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry r() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public ReferenceEntry x() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void j(ValueReference valueReference) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void n(long j) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void q(long j) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void s(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void t(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void v(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void w(ReferenceEntry referenceEntry) {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class LoadingValueReference<K, V> implements ValueReference<K, V> {
        public volatile ValueReference a;
        public final SettableFuture b;
        public final Stopwatch c;

        public LoadingValueReference(ValueReference valueReference) {
            this.b = SettableFuture.F();
            this.c = Stopwatch.d();
            this.a = valueReference;
        }

        public static /* synthetic */ Object g(LoadingValueReference loadingValueReference, Object obj) {
            loadingValueReference.l(obj);
            return obj;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ReferenceEntry a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public void b(Object obj) {
            if (obj != null) {
                l(obj);
            } else {
                this.a = LocalCache.E();
            }
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int c() {
            return this.a.c();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean d() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object e() {
            return Uninterruptibles.a(this.b);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object get() {
            return this.a.get();
        }

        public long h() {
            return this.c.e(TimeUnit.NANOSECONDS);
        }

        public final ListenableFuture i(Throwable th) {
            return Futures.h(th);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return this.a.isActive();
        }

        public ValueReference j() {
            return this.a;
        }

        public ListenableFuture k(Object obj, CacheLoader cacheLoader) {
            try {
                this.c.h();
                Object obj2 = this.a.get();
                if (obj2 == null) {
                    Object objA = cacheLoader.a(obj);
                    return l(objA) ? this.b : Futures.i(objA);
                }
                ListenableFuture listenableFutureB = cacheLoader.b(obj, obj2);
                return listenableFutureB == null ? Futures.i((Object) null) : Futures.n(listenableFutureB, new Function() { // from class: com.google.common.cache.b
                    @Override // com.google.common.base.Function
                    public final Object apply(Object obj3) {
                        return LocalCache.LoadingValueReference.g(this.a, obj3);
                    }
                }, MoreExecutors.a());
            } catch (Throwable th) {
                SettableFuture settableFutureI = m(th) ? this.b : i(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return settableFutureI;
            }
        }

        public boolean l(Object obj) {
            return this.b.B(obj);
        }

        public boolean m(Throwable th) {
            return this.b.C(th);
        }

        public LoadingValueReference() {
            this(LocalCache.E());
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ValueReference f(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SoftValueReference<K, V> extends SoftReference<V> implements ValueReference<K, V> {
        public final ReferenceEntry a;

        public SoftValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.a = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ReferenceEntry a() {
            return this.a;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int c() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean d() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object e() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ValueReference f(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new SoftValueReference(referenceQueue, obj, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public void b(Object obj) {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class StrongValueReference<K, V> implements ValueReference<K, V> {
        public final Object a;

        public StrongValueReference(Object obj) {
            this.a = obj;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ReferenceEntry a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int c() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean d() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object e() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object get() {
            return this.a;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public void b(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ValueReference f(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class WeakValueReference<K, V> extends WeakReference<V> implements ValueReference<K, V> {
        public final ReferenceEntry a;

        public WeakValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.a = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ReferenceEntry a() {
            return this.a;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int c() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean d() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object e() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public ValueReference f(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new WeakValueReference(referenceQueue, obj, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public void b(Object obj) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iN = n(obj);
        return C(iN).R(obj, iN);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object obj, Object obj2) {
        Preconditions.r(obj);
        Preconditions.r(obj2);
        int iN = n(obj);
        return C(iN).Y(obj, iN, obj2);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ManualSerializationProxy<K, V> extends ForwardingCache<K, V> implements Serializable {
        private static final long serialVersionUID = 1;
        public final Strength a;
        public final Strength b;
        public final Equivalence c;
        public final Equivalence d;
        public final long e;
        public final long f;
        public final long g;
        public final Weigher h;
        public final int i;
        public final RemovalListener j;
        public final Ticker k;
        public final CacheLoader l;
        public transient Cache m;

        public ManualSerializationProxy(Strength strength, Strength strength2, Equivalence equivalence, Equivalence equivalence2, long j, long j2, long j3, Weigher weigher, int i, RemovalListener removalListener, Ticker ticker, CacheLoader cacheLoader) {
            this.a = strength;
            this.b = strength2;
            this.c = equivalence;
            this.d = equivalence2;
            this.e = j;
            this.f = j2;
            this.g = j3;
            this.h = weigher;
            this.i = i;
            this.j = removalListener;
            this.k = (ticker == Ticker.b() || ticker == CacheBuilder.t) ? null : ticker;
            this.l = cacheLoader;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.m = Q0().b();
        }

        private Object readResolve() {
            return this.m;
        }

        @Override // com.google.common.cache.ForwardingCache, com.google.common.collect.ForwardingObject
        /* renamed from: P0 */
        public Cache O0() {
            return this.m;
        }

        public CacheBuilder Q0() {
            CacheBuilder cacheBuilderA = CacheBuilder.z().B(this.a).C(this.b).w(this.c).E(this.d).f(this.i).A(this.j);
            cacheBuilderA.a = false;
            long j = this.e;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (j > 0) {
                cacheBuilderA.h(j, timeUnit);
            }
            long j2 = this.f;
            if (j2 > 0) {
                cacheBuilderA.g(j2, timeUnit);
            }
            Weigher weigher = this.h;
            if (weigher != CacheBuilder.OneWeigher.INSTANCE) {
                cacheBuilderA.G(weigher);
                long j3 = this.g;
                if (j3 != -1) {
                    cacheBuilderA.y(j3);
                }
            } else {
                long j4 = this.g;
                if (j4 != -1) {
                    cacheBuilderA.x(j4);
                }
            }
            Ticker ticker = this.k;
            if (ticker != null) {
                cacheBuilderA.D(ticker);
            }
            return cacheBuilderA;
        }

        public ManualSerializationProxy(LocalCache localCache) {
            this(localCache.g, localCache.h, localCache.e, localCache.f, localCache.l, localCache.k, localCache.i, localCache.j, localCache.d, localCache.o, localCache.p, localCache.s);
        }
    }
}
