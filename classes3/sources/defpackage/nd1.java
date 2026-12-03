package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class nd1 {
    public static final a e = new a(null);
    public static final Pattern f = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final Pattern g = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    public final String a;
    public final String b;
    public final String c;
    public final String[] d;

    public nd1(String str, String str2, String str3, String[] strArr) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = strArr;
    }

    public static /* synthetic */ Charset d(nd1 nd1Var, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return nd1Var.c(charset);
    }

    public static final nd1 f(String str) {
        return e.b(str);
    }

    public final Charset c(Charset charset) {
        String strE = e("charset");
        if (strE == null) {
            return charset;
        }
        try {
            return Charset.forName(strE);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public final String e(String str) {
        str.getClass();
        int i = 0;
        int iC = gy1.c(0, this.d.length - 1, 2);
        if (iC < 0) {
            return null;
        }
        while (true) {
            int i2 = i + 2;
            if (as2.z(this.d[i], str, true)) {
                return this.d[i + 1];
            }
            if (i == iC) {
                return null;
            }
            i = i2;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof nd1) && vz0.a(((nd1) obj).a, this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final nd1 a(String str) {
            str.getClass();
            Matcher matcher = nd1.f.matcher(str);
            if (!matcher.lookingAt()) {
                dx0.a("No subtype found for: \"", str);
                return null;
            }
            String strGroup = matcher.group(1);
            strGroup.getClass();
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strGroup.toLowerCase(locale);
            lowerCase.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            locale.getClass();
            String lowerCase2 = strGroup2.toLowerCase(locale);
            lowerCase2.getClass();
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = nd1.g.matcher(str);
            int iEnd = matcher.end();
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + '\"').toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (as2.L(strGroup4, "'", false, 2, (Object) null) && as2.y(strGroup4, "'", false, 2, (Object) null) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return new nd1(str, lowerCase, lowerCase2, (String[]) array, null);
            }
            vo.a("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return null;
        }

        public final nd1 b(String str) {
            str.getClass();
            try {
                return a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public a() {
        }
    }

    public /* synthetic */ nd1(String str, String str2, String str3, String[] strArr, d50 d50Var) {
        this(str, str2, str3, strArr);
    }
}
