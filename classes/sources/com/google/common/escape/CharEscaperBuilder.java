package com.google.common.escape;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class CharEscaperBuilder {
    public int b = -1;
    public final Map a = new HashMap();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class CharArrayDecorator extends CharEscaper {
        public final char[][] b;
        public final int c;

        @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
        public String a(String str) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                char[][] cArr = this.b;
                if (cCharAt < cArr.length && cArr[cCharAt] != null) {
                    return c(str, i);
                }
            }
            return str;
        }

        @Override // com.google.common.escape.CharEscaper
        public char[] b(char c) {
            if (c < this.c) {
                return this.b[c];
            }
            return null;
        }
    }
}
