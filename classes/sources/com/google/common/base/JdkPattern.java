package com.google.common.base;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class JdkPattern extends CommonPattern implements Serializable {
    private static final long serialVersionUID = 0;
    public final Pattern a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class JdkMatcher extends CommonMatcher {
        public final Matcher a;

        public JdkMatcher(Matcher matcher) {
            this.a = (Matcher) Preconditions.r(matcher);
        }

        @Override // com.google.common.base.CommonMatcher
        public int a() {
            return this.a.end();
        }

        @Override // com.google.common.base.CommonMatcher
        public boolean b() {
            return this.a.find();
        }

        @Override // com.google.common.base.CommonMatcher
        public boolean c(int i) {
            return this.a.find(i);
        }

        @Override // com.google.common.base.CommonMatcher
        public boolean d() {
            return this.a.matches();
        }

        @Override // com.google.common.base.CommonMatcher
        public int e() {
            return this.a.start();
        }
    }

    public JdkPattern(Pattern pattern) {
        this.a = (Pattern) Preconditions.r(pattern);
    }

    @Override // com.google.common.base.CommonPattern
    public int a() {
        return this.a.flags();
    }

    @Override // com.google.common.base.CommonPattern
    public CommonMatcher b(CharSequence charSequence) {
        return new JdkMatcher(this.a.matcher(charSequence));
    }

    @Override // com.google.common.base.CommonPattern
    public String c() {
        return this.a.pattern();
    }

    public String toString() {
        return this.a.toString();
    }
}
