package com.google.thirdparty.publicsuffix;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Queues;
import java.util.Deque;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class TrieParser {
    public static final Joiner a = Joiner.i("");

    public static int a(Deque deque, CharSequence charSequence, int i, ImmutableMap.Builder builder) {
        int length = charSequence.length();
        char cCharAt = 0;
        int i2 = i;
        while (i2 < length && (cCharAt = charSequence.charAt(i2)) != '&' && cCharAt != '?' && cCharAt != '!' && cCharAt != ':' && cCharAt != ',') {
            i2++;
        }
        deque.push(d(charSequence.subSequence(i, i2)));
        if (cCharAt == '!' || cCharAt == '?' || cCharAt == ':' || cCharAt == ',') {
            String strE = a.e(deque);
            if (strE.length() > 0) {
                builder.g(strE, PublicSuffixType.e(cCharAt));
            }
        }
        int iA = i2 + 1;
        if (cCharAt != '?' && cCharAt != ',') {
            while (iA < length) {
                iA += a(deque, charSequence, iA, builder);
                if (charSequence.charAt(iA) == '?' || charSequence.charAt(iA) == ',') {
                    iA++;
                    break;
                }
            }
        }
        deque.pop();
        return iA - i;
    }

    public static ImmutableMap b(String str) {
        ImmutableMap.Builder builderA = ImmutableMap.a();
        int length = str.length();
        int iA = 0;
        while (iA < length) {
            iA += a(Queues.a(), str, iA, builderA);
        }
        return builderA.d();
    }

    public static ImmutableMap c(CharSequence... charSequenceArr) {
        return b(a.g(charSequenceArr));
    }

    public static CharSequence d(CharSequence charSequence) {
        return new StringBuilder(charSequence).reverse();
    }
}
