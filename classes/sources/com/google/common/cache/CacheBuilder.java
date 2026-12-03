package com.google.common.cache;

import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.base.Ticker;
import com.google.common.cache.AbstractCache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LocalCache;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class CacheBuilder<K, V> {
    public static final Supplier q = Suppliers.a(new AbstractCache.StatsCounter() { // from class: com.google.common.cache.CacheBuilder.1
        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void a() {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void b(int i) {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void c(int i) {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void d(long j) {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void e(long j) {
        }
    });
    public static final CacheStats r = new CacheStats(0, 0, 0, 0, 0, 0);
    public static final Supplier s = new Supplier() { // from class: xo
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return CacheBuilder.a();
        }
    };
    public static final Ticker t = new Ticker() { // from class: com.google.common.cache.CacheBuilder.2
        @Override // com.google.common.base.Ticker
        public long a() {
            return 0L;
        }
    };
    public static final Logger u = Logger.getLogger(CacheBuilder.class.getName());
    public Weigher f;
    public LocalCache.Strength g;
    public LocalCache.Strength h;
    public Equivalence l;
    public Equivalence m;
    public RemovalListener n;
    public Ticker o;
    public boolean a = true;
    public int b = -1;
    public int c = -1;
    public long d = -1;
    public long e = -1;
    public long i = -1;
    public long j = -1;
    public long k = -1;
    public Supplier p = q;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum OneWeigher implements Weigher<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.Weigher
        public int a(Object obj, Object obj2) {
            return 1;
        }
    }

    private CacheBuilder() {
    }

    public static /* synthetic */ AbstractCache.StatsCounter a() {
        return new AbstractCache.SimpleStatsCounter();
    }

    public static CacheBuilder z() {
        return new CacheBuilder();
    }

    public CacheBuilder A(RemovalListener removalListener) {
        Preconditions.x(this.n == null);
        this.n = (RemovalListener) Preconditions.r(removalListener);
        return this;
    }

    public CacheBuilder B(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.g;
        Preconditions.C(strength2 == null, "Key strength was already set to %s", strength2);
        this.g = (LocalCache.Strength) Preconditions.r(strength);
        return this;
    }

    public CacheBuilder C(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.h;
        Preconditions.C(strength2 == null, "Value strength was already set to %s", strength2);
        this.h = (LocalCache.Strength) Preconditions.r(strength);
        return this;
    }

    public CacheBuilder D(Ticker ticker) {
        Preconditions.x(this.o == null);
        this.o = (Ticker) Preconditions.r(ticker);
        return this;
    }

    public CacheBuilder E(Equivalence equivalence) {
        Equivalence equivalence2 = this.m;
        Preconditions.C(equivalence2 == null, "value equivalence was already set to %s", equivalence2);
        this.m = (Equivalence) Preconditions.r(equivalence);
        return this;
    }

    public CacheBuilder F() {
        return B(LocalCache.Strength.WEAK);
    }

    public CacheBuilder G(Weigher weigher) {
        Preconditions.x(this.f == null);
        if (this.a) {
            long j = this.d;
            Preconditions.B(j == -1, "weigher can not be combined with maximum size (%s provided)", j);
        }
        this.f = (Weigher) Preconditions.r(weigher);
        return this;
    }

    public Cache b() {
        e();
        d();
        return new LocalCache.LocalManualCache(this);
    }

    public LoadingCache c(CacheLoader cacheLoader) {
        e();
        return new LocalCache.LocalLoadingCache(this, cacheLoader);
    }

    public final void d() {
        Preconditions.y(this.k == -1, "refreshAfterWrite requires a LoadingCache");
    }

    public final void e() {
        if (this.f == null) {
            Preconditions.y(this.e == -1, "maximumWeight requires weigher");
            return;
        }
        boolean z = this.a;
        long j = this.e;
        if (z) {
            Preconditions.y(j != -1, "weigher requires maximumWeight");
        } else if (j == -1) {
            u.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    public CacheBuilder f(int i) {
        int i2 = this.c;
        Preconditions.A(i2 == -1, "concurrency level was already set to %s", i2);
        Preconditions.d(i > 0);
        this.c = i;
        return this;
    }

    public CacheBuilder g(long j, TimeUnit timeUnit) {
        long j2 = this.j;
        Preconditions.B(j2 == -1, "expireAfterAccess was already set to %s ns", j2);
        Preconditions.j(j >= 0, "duration cannot be negative: %s %s", j, timeUnit);
        this.j = timeUnit.toNanos(j);
        return this;
    }

    public CacheBuilder h(long j, TimeUnit timeUnit) {
        long j2 = this.i;
        Preconditions.B(j2 == -1, "expireAfterWrite was already set to %s ns", j2);
        Preconditions.j(j >= 0, "duration cannot be negative: %s %s", j, timeUnit);
        this.i = timeUnit.toNanos(j);
        return this;
    }

    public int i() {
        int i = this.c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    public long j() {
        long j = this.j;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    public long k() {
        long j = this.i;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    public int l() {
        int i = this.b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    public Equivalence m() {
        return (Equivalence) MoreObjects.a(this.l, n().e());
    }

    public LocalCache.Strength n() {
        return (LocalCache.Strength) MoreObjects.a(this.g, LocalCache.Strength.STRONG);
    }

    public long o() {
        if (this.i == 0 || this.j == 0) {
            return 0L;
        }
        return this.f == null ? this.d : this.e;
    }

    public long p() {
        long j = this.k;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    public RemovalListener q() {
        return (RemovalListener) MoreObjects.a(this.n, NullListener.INSTANCE);
    }

    public Supplier r() {
        return this.p;
    }

    public Ticker s(boolean z) {
        Ticker ticker = this.o;
        return ticker != null ? ticker : z ? Ticker.b() : t;
    }

    public Equivalence t() {
        return (Equivalence) MoreObjects.a(this.m, u().e());
    }

    public String toString() {
        MoreObjects.ToStringHelper toStringHelperC = MoreObjects.c(this);
        int i = this.b;
        if (i != -1) {
            toStringHelperC.b("initialCapacity", i);
        }
        int i2 = this.c;
        if (i2 != -1) {
            toStringHelperC.b("concurrencyLevel", i2);
        }
        long j = this.d;
        if (j != -1) {
            toStringHelperC.c("maximumSize", j);
        }
        long j2 = this.e;
        if (j2 != -1) {
            toStringHelperC.c("maximumWeight", j2);
        }
        if (this.i != -1) {
            toStringHelperC.d("expireAfterWrite", this.i + "ns");
        }
        if (this.j != -1) {
            toStringHelperC.d("expireAfterAccess", this.j + "ns");
        }
        LocalCache.Strength strength = this.g;
        if (strength != null) {
            toStringHelperC.d("keyStrength", Ascii.d(strength.toString()));
        }
        LocalCache.Strength strength2 = this.h;
        if (strength2 != null) {
            toStringHelperC.d("valueStrength", Ascii.d(strength2.toString()));
        }
        if (this.l != null) {
            toStringHelperC.j("keyEquivalence");
        }
        if (this.m != null) {
            toStringHelperC.j("valueEquivalence");
        }
        if (this.n != null) {
            toStringHelperC.j("removalListener");
        }
        return toStringHelperC.toString();
    }

    public LocalCache.Strength u() {
        return (LocalCache.Strength) MoreObjects.a(this.h, LocalCache.Strength.STRONG);
    }

    public Weigher v() {
        return (Weigher) MoreObjects.a(this.f, OneWeigher.INSTANCE);
    }

    public CacheBuilder w(Equivalence equivalence) {
        Equivalence equivalence2 = this.l;
        Preconditions.C(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.l = (Equivalence) Preconditions.r(equivalence);
        return this;
    }

    public CacheBuilder x(long j) {
        long j2 = this.d;
        Preconditions.B(j2 == -1, "maximum size was already set to %s", j2);
        long j3 = this.e;
        Preconditions.B(j3 == -1, "maximum weight was already set to %s", j3);
        Preconditions.y(this.f == null, "maximum size can not be combined with weigher");
        Preconditions.e(j >= 0, "maximum size must not be negative");
        this.d = j;
        return this;
    }

    public CacheBuilder y(long j) {
        long j2 = this.e;
        Preconditions.B(j2 == -1, "maximum weight was already set to %s", j2);
        long j3 = this.d;
        Preconditions.B(j3 == -1, "maximum size was already set to %s", j3);
        Preconditions.e(j >= 0, "maximum weight must not be negative");
        this.e = j;
        return this;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum NullListener implements RemovalListener<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.RemovalListener
        public void a(RemovalNotification removalNotification) {
        }
    }
}
