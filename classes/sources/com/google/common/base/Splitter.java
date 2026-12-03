package com.google.common.base;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Splitter {
    public final CharMatcher a;
    public final boolean b;
    public final Strategy c;
    public final int d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class MapSplitter {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class SplittingIterator extends AbstractIterator<String> {
        public final CharSequence c;
        public final CharMatcher d;
        public final boolean e;
        public int f = 0;
        public int g;

        public SplittingIterator(Splitter splitter, CharSequence charSequence) {
            this.d = splitter.a;
            this.e = splitter.b;
            this.g = splitter.d;
            this.c = charSequence;
        }

        @Override // com.google.common.base.AbstractIterator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b() {
            int iG;
            int i = this.f;
            while (true) {
                int i2 = this.f;
                if (i2 == -1) {
                    return (String) c();
                }
                iG = g(i2);
                if (iG == -1) {
                    iG = this.c.length();
                    this.f = -1;
                } else {
                    this.f = f(iG);
                }
                int i3 = this.f;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.f = i4;
                    if (i4 > this.c.length()) {
                        this.f = -1;
                    }
                } else {
                    while (i < iG && this.d.o(this.c.charAt(i))) {
                        i++;
                    }
                    while (iG > i && this.d.o(this.c.charAt(iG - 1))) {
                        iG--;
                    }
                    if (!this.e || i != iG) {
                        break;
                    }
                    i = this.f;
                }
            }
            int i5 = this.g;
            if (i5 == 1) {
                iG = this.c.length();
                this.f = -1;
                while (iG > i && this.d.o(this.c.charAt(iG - 1))) {
                    iG--;
                }
            } else {
                this.g = i5 - 1;
            }
            return this.c.subSequence(i, iG).toString();
        }

        public abstract int f(int i);

        public abstract int g(int i);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface Strategy {
        Iterator a(Splitter splitter, CharSequence charSequence);
    }

    public Splitter(Strategy strategy) {
        this(strategy, false, CharMatcher.s(), Integer.MAX_VALUE);
    }

    public static Splitter e(final int i) {
        Preconditions.e(i > 0, "The length may not be less than 1");
        return new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.4
            @Override // com.google.common.base.Splitter.Strategy
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SplittingIterator a(Splitter splitter, CharSequence charSequence) {
                return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.4.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int g(int i2) {
                        int i3 = i2 + i;
                        if (i3 < this.c.length()) {
                            return i3;
                        }
                        return -1;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int f(int i2) {
                        return i2;
                    }
                };
            }
        });
    }

    public static Splitter g(char c) {
        return h(CharMatcher.k(c));
    }

    public static Splitter h(final CharMatcher charMatcher) {
        Preconditions.r(charMatcher);
        return new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.1
            @Override // com.google.common.base.Splitter.Strategy
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SplittingIterator a(Splitter splitter, CharSequence charSequence) {
                return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.1.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int f(int i) {
                        return i + 1;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int g(int i) {
                        return charMatcher.j(this.c, i);
                    }
                };
            }
        });
    }

    public static Splitter i(final CommonPattern commonPattern) {
        Preconditions.k(!commonPattern.b(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED).d(), "The pattern may not match the empty string: %s", commonPattern);
        return new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.3
            @Override // com.google.common.base.Splitter.Strategy
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SplittingIterator a(Splitter splitter, CharSequence charSequence) {
                final CommonMatcher commonMatcherB = commonPattern.b(charSequence);
                return new SplittingIterator(this, splitter, charSequence) { // from class: com.google.common.base.Splitter.3.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int f(int i) {
                        return commonMatcherB.a();
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int g(int i) {
                        if (commonMatcherB.c(i)) {
                            return commonMatcherB.e();
                        }
                        return -1;
                    }
                };
            }
        });
    }

    public static Splitter j(final String str) {
        Preconditions.e(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? g(str.charAt(0)) : new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.2
            @Override // com.google.common.base.Splitter.Strategy
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SplittingIterator a(Splitter splitter, CharSequence charSequence) {
                return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.2.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int f(int i) {
                        return i + str.length();
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
                    
                        r6 = r6 + 1;
                     */
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public int g(int i) {
                        int length = str.length();
                        int length2 = this.c.length() - length;
                        while (i <= length2) {
                            for (int i2 = 0; i2 < length; i2++) {
                                if (this.c.charAt(i2 + i) != str.charAt(i2)) {
                                    break;
                                }
                            }
                            return i;
                        }
                        return -1;
                    }
                };
            }
        });
    }

    public static Splitter k(String str) {
        return i(Platform.a(str));
    }

    public Splitter f() {
        return new Splitter(this.c, true, this.a, this.d);
    }

    public Iterable l(final CharSequence charSequence) {
        Preconditions.r(charSequence);
        return new Iterable<String>() { // from class: com.google.common.base.Splitter.5
            @Override // java.lang.Iterable
            public Iterator<String> iterator() {
                return Splitter.this.m(charSequence);
            }

            public String toString() {
                Joiner joinerI = Joiner.i(", ");
                StringBuilder sb = new StringBuilder();
                sb.append('[');
                StringBuilder sbC = joinerI.c(sb, this);
                sbC.append(']');
                return sbC.toString();
            }
        };
    }

    public final Iterator m(CharSequence charSequence) {
        return this.c.a(this, charSequence);
    }

    public Splitter n() {
        return o(CharMatcher.w());
    }

    public Splitter o(CharMatcher charMatcher) {
        Preconditions.r(charMatcher);
        return new Splitter(this.c, this.b, charMatcher, this.d);
    }

    public Splitter(Strategy strategy, boolean z, CharMatcher charMatcher, int i) {
        this.c = strategy;
        this.b = z;
        this.a = charMatcher;
        this.d = i;
    }
}
