package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.DoNotMock;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public class ImmutableRangeMap<K extends Comparable<?>, V> implements RangeMap<K, V>, Serializable {
    public static final ImmutableRangeMap c = new ImmutableRangeMap(ImmutableList.B(), ImmutableList.B());
    private static final long serialVersionUID = 0;
    public final transient ImmutableList a;
    public final transient ImmutableList b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.ImmutableRangeMap$1, reason: invalid class name */
    class AnonymousClass1 extends ImmutableList<Range<Comparable<?>>> {
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ Range e;
        public final /* synthetic */ ImmutableRangeMap f;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        /* renamed from: K, reason: merged with bridge method [inline-methods] */
        public Range get(int i) {
            Preconditions.p(i, this.c);
            return (i == 0 || i == this.c + (-1)) ? ((Range) this.f.a.get(i + this.d)).n(this.e) : (Range) this.f.a.get(i + this.d);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean h() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.ImmutableRangeMap$2, reason: invalid class name */
    class AnonymousClass2 extends ImmutableRangeMap<Comparable<?>, Object> {
        @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.RangeMap
        public /* bridge */ /* synthetic */ Map a() {
            return super.a();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @DoNotMock
    public static final class Builder<K extends Comparable<?>, V> {
        public final List a = Lists.h();

        public ImmutableRangeMap a() {
            Collections.sort(this.a, Range.w().h());
            ImmutableList.Builder builder = new ImmutableList.Builder(this.a.size());
            ImmutableList.Builder builder2 = new ImmutableList.Builder(this.a.size());
            for (int i = 0; i < this.a.size(); i++) {
                Range range = (Range) ((Map.Entry) this.a.get(i)).getKey();
                if (i > 0) {
                    Range range2 = (Range) ((Map.Entry) this.a.get(i - 1)).getKey();
                    if (range.o(range2) && !range.n(range2).p()) {
                        u41.a("Overlapping ranges: range ", range2, " overlaps with entry ", range);
                        return null;
                    }
                }
                builder.a(range);
                builder2.a(((Map.Entry) this.a.get(i)).getValue());
            }
            return new ImmutableRangeMap(builder.k(), builder2.k());
        }

        public Builder b(Range range, Object obj) {
            Preconditions.r(range);
            Preconditions.r(obj);
            Preconditions.k(!range.p(), "Range must not be empty, but was %s", range);
            this.a.add(Maps.t(range, obj));
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SerializedForm<K extends Comparable<?>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final ImmutableMap a;

        public SerializedForm(ImmutableMap immutableMap) {
            this.a = immutableMap;
        }

        public Object a() {
            Builder builder = new Builder();
            UnmodifiableIterator it = this.a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                builder.b((Range) entry.getKey(), entry.getValue());
            }
            return builder.a();
        }

        public Object readResolve() {
            return this.a.isEmpty() ? ImmutableRangeMap.d() : a();
        }
    }

    public ImmutableRangeMap(ImmutableList immutableList, ImmutableList immutableList2) {
        this.a = immutableList;
        this.b = immutableList2;
    }

    public static ImmutableRangeMap d() {
        return c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.RangeMap
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ImmutableMap a() {
        return this.a.isEmpty() ? ImmutableMap.n() : new ImmutableSortedMap(new RegularImmutableSortedSet(this.a, Range.w()), this.b);
    }

    public boolean equals(Object obj) {
        if (obj instanceof RangeMap) {
            return a().equals(((RangeMap) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return a().toString();
    }

    public Object writeReplace() {
        return new SerializedForm(a());
    }
}
