package com.google.common.collect;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Booleans;
import defpackage.cl3;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class Cut<C extends Comparable> implements Comparable<Cut<C>>, Serializable {
    private static final long serialVersionUID = 0;
    public final Comparable a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Cut$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BoundType.values().length];
            a = iArr;
            try {
                iArr[BoundType.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BoundType.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AboveAll extends Cut<Comparable<?>> {
        public static final AboveAll b = new AboveAll();
        private static final long serialVersionUID = 0;

        private AboveAll() {
            super(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        }

        private Object readResolve() {
            return b;
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public int compareTo(Cut cut) {
            return cut == this ? 0 : 1;
        }

        @Override // com.google.common.collect.Cut
        public void n(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        public void o(StringBuilder sb) {
            sb.append("+\u221e)");
        }

        @Override // com.google.common.collect.Cut
        public Comparable p() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.Cut
        public Comparable q(DiscreteDomain discreteDomain) {
            return discreteDomain.b();
        }

        @Override // com.google.common.collect.Cut
        public boolean r(Comparable comparable) {
            return false;
        }

        @Override // com.google.common.collect.Cut
        public Comparable s(DiscreteDomain discreteDomain) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        public BoundType t() {
            throw new AssertionError("this statement should be unreachable");
        }

        public String toString() {
            return "+\u221e";
        }

        @Override // com.google.common.collect.Cut
        public BoundType v() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        public Cut w(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        public Cut x(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new IllegalStateException();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AboveValue<C extends Comparable> extends Cut<C> {
        private static final long serialVersionUID = 0;

        public AboveValue(Comparable comparable) {
            super((Comparable) Preconditions.r(comparable));
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((Cut) obj);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return ~this.a.hashCode();
        }

        @Override // com.google.common.collect.Cut
        public Cut j(DiscreteDomain discreteDomain) {
            Comparable comparableS = s(discreteDomain);
            return comparableS != null ? Cut.i(comparableS) : Cut.d();
        }

        @Override // com.google.common.collect.Cut
        public void n(StringBuilder sb) {
            sb.append('(');
            sb.append(this.a);
        }

        @Override // com.google.common.collect.Cut
        public void o(StringBuilder sb) {
            sb.append(this.a);
            sb.append(']');
        }

        @Override // com.google.common.collect.Cut
        public Comparable q(DiscreteDomain discreteDomain) {
            return this.a;
        }

        @Override // com.google.common.collect.Cut
        public boolean r(Comparable comparable) {
            return Range.f(this.a, comparable) < 0;
        }

        @Override // com.google.common.collect.Cut
        public Comparable s(DiscreteDomain discreteDomain) {
            return discreteDomain.d(this.a);
        }

        @Override // com.google.common.collect.Cut
        public BoundType t() {
            return BoundType.OPEN;
        }

        public String toString() {
            return "/" + this.a + "\\";
        }

        @Override // com.google.common.collect.Cut
        public BoundType v() {
            return BoundType.CLOSED;
        }

        @Override // com.google.common.collect.Cut
        public Cut w(BoundType boundType, DiscreteDomain discreteDomain) {
            int i = AnonymousClass1.a[boundType.ordinal()];
            if (i == 1) {
                Comparable comparableD = discreteDomain.d(this.a);
                return comparableD == null ? Cut.f() : Cut.i(comparableD);
            }
            if (i == 2) {
                return this;
            }
            cl3.a();
            return null;
        }

        @Override // com.google.common.collect.Cut
        public Cut x(BoundType boundType, DiscreteDomain discreteDomain) {
            int i = AnonymousClass1.a[boundType.ordinal()];
            if (i == 1) {
                return this;
            }
            if (i == 2) {
                Comparable comparableD = discreteDomain.d(this.a);
                return comparableD == null ? Cut.d() : Cut.i(comparableD);
            }
            cl3.a();
            return null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class BelowAll extends Cut<Comparable<?>> {
        public static final BelowAll b = new BelowAll();
        private static final long serialVersionUID = 0;

        private BelowAll() {
            super(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        }

        private Object readResolve() {
            return b;
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.Cut
        public Cut j(DiscreteDomain discreteDomain) {
            try {
                return Cut.i(discreteDomain.c());
            } catch (NoSuchElementException unused) {
                return this;
            }
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        /* renamed from: k */
        public int compareTo(Cut cut) {
            return cut == this ? 0 : -1;
        }

        @Override // com.google.common.collect.Cut
        public void n(StringBuilder sb) {
            sb.append("(-\u221e");
        }

        @Override // com.google.common.collect.Cut
        public void o(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        public Comparable p() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.Cut
        public Comparable q(DiscreteDomain discreteDomain) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        public boolean r(Comparable comparable) {
            return true;
        }

        @Override // com.google.common.collect.Cut
        public Comparable s(DiscreteDomain discreteDomain) {
            return discreteDomain.c();
        }

        @Override // com.google.common.collect.Cut
        public BoundType t() {
            throw new IllegalStateException();
        }

        public String toString() {
            return "-\u221e";
        }

        @Override // com.google.common.collect.Cut
        public BoundType v() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        public Cut w(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        public Cut x(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new AssertionError("this statement should be unreachable");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class BelowValue<C extends Comparable> extends Cut<C> {
        private static final long serialVersionUID = 0;

        public BelowValue(Comparable comparable) {
            super((Comparable) Preconditions.r(comparable));
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((Cut) obj);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return this.a.hashCode();
        }

        @Override // com.google.common.collect.Cut
        public void n(StringBuilder sb) {
            sb.append('[');
            sb.append(this.a);
        }

        @Override // com.google.common.collect.Cut
        public void o(StringBuilder sb) {
            sb.append(this.a);
            sb.append(')');
        }

        @Override // com.google.common.collect.Cut
        public Comparable q(DiscreteDomain discreteDomain) {
            return discreteDomain.f(this.a);
        }

        @Override // com.google.common.collect.Cut
        public boolean r(Comparable comparable) {
            return Range.f(this.a, comparable) <= 0;
        }

        @Override // com.google.common.collect.Cut
        public Comparable s(DiscreteDomain discreteDomain) {
            return this.a;
        }

        @Override // com.google.common.collect.Cut
        public BoundType t() {
            return BoundType.CLOSED;
        }

        public String toString() {
            return "\\" + this.a + "/";
        }

        @Override // com.google.common.collect.Cut
        public BoundType v() {
            return BoundType.OPEN;
        }

        @Override // com.google.common.collect.Cut
        public Cut w(BoundType boundType, DiscreteDomain discreteDomain) {
            int i = AnonymousClass1.a[boundType.ordinal()];
            if (i == 1) {
                return this;
            }
            if (i == 2) {
                Comparable comparableF = discreteDomain.f(this.a);
                return comparableF == null ? Cut.f() : new AboveValue(comparableF);
            }
            cl3.a();
            return null;
        }

        @Override // com.google.common.collect.Cut
        public Cut x(BoundType boundType, DiscreteDomain discreteDomain) {
            int i = AnonymousClass1.a[boundType.ordinal()];
            if (i == 1) {
                Comparable comparableF = discreteDomain.f(this.a);
                return comparableF == null ? Cut.d() : new AboveValue(comparableF);
            }
            if (i == 2) {
                return this;
            }
            cl3.a();
            return null;
        }
    }

    public Cut(Comparable comparable) {
        this.a = comparable;
    }

    public static Cut d() {
        return AboveAll.b;
    }

    public static Cut e(Comparable comparable) {
        return new AboveValue(comparable);
    }

    public static Cut f() {
        return BelowAll.b;
    }

    public static Cut i(Comparable comparable) {
        return new BelowValue(comparable);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Cut) {
            try {
                if (compareTo((Cut) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();

    @Override // java.lang.Comparable
    /* renamed from: k */
    public int compareTo(Cut cut) {
        if (cut == f()) {
            return 1;
        }
        if (cut == d()) {
            return -1;
        }
        int iF = Range.f(this.a, cut.a);
        return iF != 0 ? iF : Booleans.c(this instanceof AboveValue, cut instanceof AboveValue);
    }

    public abstract void n(StringBuilder sb);

    public abstract void o(StringBuilder sb);

    public Comparable p() {
        return this.a;
    }

    public abstract Comparable q(DiscreteDomain discreteDomain);

    public abstract boolean r(Comparable comparable);

    public abstract Comparable s(DiscreteDomain discreteDomain);

    public abstract BoundType t();

    public abstract BoundType v();

    public abstract Cut w(BoundType boundType, DiscreteDomain discreteDomain);

    public abstract Cut x(BoundType boundType, DiscreteDomain discreteDomain);

    public Cut j(DiscreteDomain discreteDomain) {
        return this;
    }
}
