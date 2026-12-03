package com.google.common.net;

import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class InternetDomainName {
    public static final CharMatcher b = CharMatcher.d(".\u3002\uff0e\uff61");
    public static final Splitter c = Splitter.g('.');
    public static final Joiner d = Joiner.h('.');
    public static final CharMatcher e;
    public static final CharMatcher f;
    public static final CharMatcher g;
    public static final CharMatcher h;
    public final String a;

    static {
        CharMatcher charMatcherD = CharMatcher.d("-_");
        e = charMatcherD;
        CharMatcher charMatcherH = CharMatcher.h('0', '9');
        f = charMatcherH;
        CharMatcher charMatcherU = CharMatcher.h('a', 'z').u(CharMatcher.h('A', 'Z'));
        g = charMatcherU;
        h = charMatcherH.u(charMatcherU).u(charMatcherD);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InternetDomainName) {
            return this.a.equals(((InternetDomainName) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }
}
