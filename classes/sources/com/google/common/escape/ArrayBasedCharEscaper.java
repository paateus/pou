package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ArrayBasedCharEscaper extends CharEscaper {
    public final char[][] b;
    public final int c;
    public final char d;
    public final char e;

    public ArrayBasedCharEscaper(ArrayBasedEscaperMap arrayBasedEscaperMap, char c, char c2) {
        Preconditions.r(arrayBasedEscaperMap);
        char[][] cArrC = arrayBasedEscaperMap.c();
        this.b = cArrC;
        this.c = cArrC.length;
        if (c2 < c) {
            c2 = 0;
            c = '\uffff';
        }
        this.d = c;
        this.e = c2;
    }

    @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
    public final String a(String str) {
        Preconditions.r(str);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < this.c && this.b[cCharAt] != null) || cCharAt > this.e || cCharAt < this.d) {
                return c(str, i);
            }
        }
        return str;
    }

    @Override // com.google.common.escape.CharEscaper
    public final char[] b(char c) {
        char[] cArr;
        if (c < this.c && (cArr = this.b[c]) != null) {
            return cArr;
        }
        if (c < this.d || c > this.e) {
            return e(c);
        }
        return null;
    }

    public abstract char[] e(char c);

    public ArrayBasedCharEscaper(Map map, char c, char c2) {
        this(ArrayBasedEscaperMap.a(map), c, c2);
    }
}
