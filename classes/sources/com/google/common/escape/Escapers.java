package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Escapers {
    public static final Escaper a = new CharEscaper() { // from class: com.google.common.escape.Escapers.1
        @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
        public String a(String str) {
            return (String) Preconditions.r(str);
        }

        @Override // com.google.common.escape.CharEscaper
        public char[] b(char c) {
            return null;
        }
    };

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.escape.Escapers$2, reason: invalid class name */
    class AnonymousClass2 extends UnicodeEscaper {
        public final /* synthetic */ CharEscaper b;

        @Override // com.google.common.escape.UnicodeEscaper
        public char[] c(int i) {
            if (i < 65536) {
                return this.b.b((char) i);
            }
            char[] cArr = new char[2];
            Character.toChars(i, cArr, 0);
            char[] cArrB = this.b.b(cArr[0]);
            char[] cArrB2 = this.b.b(cArr[1]);
            if (cArrB == null && cArrB2 == null) {
                return null;
            }
            int length = cArrB != null ? cArrB.length : 1;
            char[] cArr2 = new char[(cArrB2 != null ? cArrB2.length : 1) + length];
            if (cArrB != null) {
                for (int i2 = 0; i2 < cArrB.length; i2++) {
                    cArr2[i2] = cArrB[i2];
                }
            } else {
                cArr2[0] = cArr[0];
            }
            if (cArrB2 == null) {
                cArr2[length] = cArr[1];
                return cArr2;
            }
            for (int i3 = 0; i3 < cArrB2.length; i3++) {
                cArr2[length + i3] = cArrB2[i3];
            }
            return cArr2;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public final Map a;
        public char b;
        public char c;
        public String d;

        private Builder() {
            this.a = new HashMap();
            this.b = (char) 0;
            this.c = '\uffff';
            this.d = null;
        }

        public Builder b(char c, String str) {
            Preconditions.r(str);
            this.a.put(Character.valueOf(c), str);
            return this;
        }

        public Escaper c() {
            return new ArrayBasedCharEscaper(this.a, this.b, this.c) { // from class: com.google.common.escape.Escapers.Builder.1
                public final char[] f;

                {
                    this.f = Builder.this.d != null ? Builder.this.d.toCharArray() : null;
                }

                @Override // com.google.common.escape.ArrayBasedCharEscaper
                public char[] e(char c) {
                    return this.f;
                }
            };
        }

        public Builder d(char c, char c2) {
            this.b = c;
            this.c = c2;
            return this;
        }

        public Builder e(String str) {
            this.d = str;
            return this;
        }
    }

    private Escapers() {
    }

    public static Builder a() {
        return new Builder();
    }
}
