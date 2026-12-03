package com.google.common.base;

import com.google.android.gms.ads.RequestConfiguration;
import java.io.Serializable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class CaseFormat {
    public static final CaseFormat c = new CaseFormat("LOWER_HYPHEN", 0, CharMatcher.k('-'), "-") { // from class: com.google.common.base.CaseFormat.1
        @Override // com.google.common.base.CaseFormat
        public String f(CaseFormat caseFormat, String str) {
            return caseFormat == CaseFormat.d ? str.replace('-', '_') : caseFormat == CaseFormat.g ? Ascii.f(str.replace('-', '_')) : super.f(caseFormat, str);
        }

        @Override // com.google.common.base.CaseFormat
        public String k(String str) {
            return Ascii.d(str);
        }
    };
    public static final CaseFormat d;
    public static final CaseFormat e;
    public static final CaseFormat f;
    public static final CaseFormat g;
    public static final /* synthetic */ CaseFormat[] h;
    public final CharMatcher a;
    public final String b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class StringConverter extends Converter<String, String> implements Serializable {
        private static final long serialVersionUID = 0;
        public final CaseFormat b;
        public final CaseFormat c;

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof StringConverter) {
                StringConverter stringConverter = (StringConverter) obj;
                if (this.b.equals(stringConverter.b) && this.c.equals(stringConverter.c)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.base.Converter
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public String d(String str) {
            return this.c.n(this.b, str);
        }

        public int hashCode() {
            return this.c.hashCode() ^ this.b.hashCode();
        }

        @Override // com.google.common.base.Converter
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public String e(String str) {
            return this.b.n(this.c, str);
        }

        public String toString() {
            return this.b + ".converterTo(" + this.c + ")";
        }
    }

    static {
        String str = "_";
        d = new CaseFormat("LOWER_UNDERSCORE", 1, CharMatcher.k('_'), str) { // from class: com.google.common.base.CaseFormat.2
            @Override // com.google.common.base.CaseFormat
            public String f(CaseFormat caseFormat, String str2) {
                return caseFormat == CaseFormat.c ? str2.replace('_', '-') : caseFormat == CaseFormat.g ? Ascii.f(str2) : super.f(caseFormat, str2);
            }

            @Override // com.google.common.base.CaseFormat
            public String k(String str2) {
                return Ascii.d(str2);
            }
        };
        CharMatcher charMatcherH = CharMatcher.h('A', 'Z');
        String str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        e = new CaseFormat("LOWER_CAMEL", 2, charMatcherH, str2) { // from class: com.google.common.base.CaseFormat.3
            @Override // com.google.common.base.CaseFormat
            public String j(String str3) {
                return Ascii.d(str3);
            }

            @Override // com.google.common.base.CaseFormat
            public String k(String str3) {
                return CaseFormat.i(str3);
            }
        };
        f = new CaseFormat("UPPER_CAMEL", 3, CharMatcher.h('A', 'Z'), str2) { // from class: com.google.common.base.CaseFormat.4
            @Override // com.google.common.base.CaseFormat
            public String k(String str3) {
                return CaseFormat.i(str3);
            }
        };
        g = new CaseFormat("UPPER_UNDERSCORE", 4, CharMatcher.k('_'), str) { // from class: com.google.common.base.CaseFormat.5
            @Override // com.google.common.base.CaseFormat
            public String f(CaseFormat caseFormat, String str3) {
                return caseFormat == CaseFormat.c ? Ascii.d(str3.replace('_', '-')) : caseFormat == CaseFormat.d ? Ascii.d(str3) : super.f(caseFormat, str3);
            }

            @Override // com.google.common.base.CaseFormat
            public String k(String str3) {
                return Ascii.f(str3);
            }
        };
        h = d();
    }

    public CaseFormat(String str, int i, CharMatcher charMatcher, String str2) {
        this.a = charMatcher;
        this.b = str2;
    }

    public static /* synthetic */ CaseFormat[] d() {
        return new CaseFormat[]{c, d, e, f, g};
    }

    public static String i(String str) {
        if (str.isEmpty()) {
            return str;
        }
        return Ascii.e(str.charAt(0)) + Ascii.d(str.substring(1));
    }

    public static CaseFormat valueOf(String str) {
        return (CaseFormat) Enum.valueOf(CaseFormat.class, str);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[]) h.clone();
    }

    public String f(CaseFormat caseFormat, String str) {
        StringBuilder sb = null;
        int length = 0;
        int iJ = -1;
        while (true) {
            iJ = this.a.j(str, iJ + 1);
            if (iJ == -1) {
                break;
            }
            if (length == 0) {
                sb = new StringBuilder(str.length() + (caseFormat.b.length() * 4));
                sb.append(caseFormat.j(str.substring(length, iJ)));
            } else {
                java.util.Objects.requireNonNull(sb);
                sb.append(caseFormat.k(str.substring(length, iJ)));
            }
            sb.append(caseFormat.b);
            length = this.b.length() + iJ;
        }
        if (length == 0) {
            return caseFormat.j(str);
        }
        java.util.Objects.requireNonNull(sb);
        sb.append(caseFormat.k(str.substring(length)));
        return sb.toString();
    }

    public String j(String str) {
        return k(str);
    }

    public abstract String k(String str);

    public final String n(CaseFormat caseFormat, String str) {
        Preconditions.r(caseFormat);
        Preconditions.r(str);
        return caseFormat == this ? str : f(caseFormat, str);
    }
}
