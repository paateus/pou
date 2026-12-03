package defpackage;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class j12 {
    public static final wc1 e(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new ad1(matcher, charSequence);
        }
        return null;
    }

    public static final wc1 f(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new ad1(matcher, charSequence);
        }
        return null;
    }

    public static final qz0 g(MatchResult matchResult) {
        return h02.n(matchResult.start(), matchResult.end());
    }

    public static final qz0 h(MatchResult matchResult, int i) {
        return h02.n(matchResult.start(i), matchResult.end(i));
    }
}
