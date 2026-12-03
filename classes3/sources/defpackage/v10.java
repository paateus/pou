package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class v10 {
    public static final a j = new a(null);
    public static final Pattern k = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern m = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public v10(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v10)) {
            return false;
        }
        v10 v10Var = (v10) obj;
        return vz0.a(v10Var.a, this.a) && vz0.a(v10Var.b, this.b) && v10Var.c == this.c && vz0.a(v10Var.d, this.d) && vz0.a(v10Var.e, this.e) && v10Var.f == this.f && v10Var.g == this.g && v10Var.h == this.h && v10Var.i == this.i;
    }

    public final long f() {
        return this.c;
    }

    public final boolean g() {
        return this.i;
    }

    public final boolean h() {
        return this.g;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + Long.hashCode(this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + Boolean.hashCode(this.f)) * 31) + Boolean.hashCode(this.g)) * 31) + Boolean.hashCode(this.h)) * 31) + Boolean.hashCode(this.i);
    }

    public final String i() {
        return this.a;
    }

    public final String j() {
        return this.e;
    }

    public final boolean k() {
        return this.h;
    }

    public final boolean l() {
        return this.f;
    }

    public final String m(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(i());
        sb.append('=');
        sb.append(n());
        if (k()) {
            if (f() == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(q40.b(new Date(f())));
            }
        }
        if (!g()) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(e());
        }
        sb.append("; path=");
        sb.append(j());
        if (l()) {
            sb.append("; secure");
        }
        if (h()) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public final String n() {
        return this.b;
    }

    public String toString() {
        return m(false);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final int a(String str, int i, int i2, boolean z) {
            while (i < i2) {
                int i3 = i + 1;
                char cCharAt = str.charAt(i);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= '\u007f' || (cCharAt <= '9' && '0' <= cCharAt) || ((cCharAt <= 'z' && 'a' <= cCharAt) || ((cCharAt <= 'Z' && 'A' <= cCharAt) || cCharAt == ':'))) == (!z)) {
                    return i;
                }
                i = i3;
            }
            return i2;
        }

        public final boolean b(String str, String str2) {
            if (vz0.a(str, str2)) {
                return true;
            }
            return as2.y(str, str2, false, 2, (Object) null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !l23.i(str);
        }

        public final v10 c(ex0 ex0Var, String str) {
            ex0Var.getClass();
            str.getClass();
            return d(System.currentTimeMillis(), ex0Var, str);
        }

        public final v10 d(long j, ex0 ex0Var, String str) throws NumberFormatException {
            long j2;
            ex0Var.getClass();
            str.getClass();
            int iR = l23.r(str, ';', 0, 0, 6, null);
            int iR2 = l23.r(str, '=', 0, iR, 2, null);
            v10 v10Var = null;
            if (iR2 == iR) {
                return null;
            }
            String strY = l23.Y(str, 0, iR2, 1, null);
            if (strY.length() == 0 || l23.y(strY) != -1) {
                return null;
            }
            String strX = l23.X(str, iR2 + 1, iR);
            if (l23.y(strX) != -1) {
                return null;
            }
            int i = iR + 1;
            int length = str.length();
            String strSubstring = null;
            String strF = null;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = true;
            long jH = -1;
            long jG = 253402300799999L;
            while (i < length) {
                int iP = l23.p(str, ';', i, length);
                int iP2 = l23.p(str, '=', i, iP);
                String strX2 = l23.X(str, i, iP2);
                String strX3 = iP2 < iP ? l23.X(str, iP2 + 1, iP) : "";
                v10 v10Var2 = v10Var;
                if (as2.z(strX2, "expires", true)) {
                    try {
                        jG = g(strX3, 0, strX3.length());
                        z2 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (as2.z(strX2, "max-age", true)) {
                    jH = h(strX3);
                    z2 = true;
                } else if (as2.z(strX2, "domain", true)) {
                    strF = f(strX3);
                    z4 = false;
                } else if (as2.z(strX2, "path", true)) {
                    strSubstring = strX3;
                } else if (as2.z(strX2, "secure", true)) {
                    z3 = true;
                } else if (as2.z(strX2, "httponly", true)) {
                    z = true;
                }
                i = iP + 1;
                v10Var = v10Var2;
            }
            v10 v10Var3 = v10Var;
            if (jH == Long.MIN_VALUE) {
                j2 = Long.MIN_VALUE;
            } else if (jH != -1) {
                long j3 = j + (jH <= 9223372036854775L ? jH * 1000 : Long.MAX_VALUE);
                j2 = (j3 < j || j3 > 253402300799999L) ? 253402300799999L : j3;
            } else {
                j2 = jG;
            }
            String strH = ex0Var.h();
            if (strF == null) {
                strF = strH;
            } else if (!b(strH, strF)) {
                return v10Var3;
            }
            if (strH.length() != strF.length() && PublicSuffixDatabase.e.c().c(strF) == null) {
                return v10Var3;
            }
            if (strSubstring == null || !as2.L(strSubstring, "/", false, 2, v10Var3)) {
                String strD = ex0Var.d();
                int iI0 = es2.i0(strD, '/', 0, false, 6, (Object) null);
                strSubstring = iI0 != 0 ? strD.substring(0, iI0) : "/";
            }
            return new v10(strY, strX, j2, strF, strSubstring, z3, z, z2, z4, null);
        }

        public final List e(ex0 ex0Var, pu0 pu0Var) {
            ex0Var.getClass();
            pu0Var.getClass();
            List listH = pu0Var.h("Set-Cookie");
            int size = listH.size();
            ArrayList arrayList = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                v10 v10VarC = c(ex0Var, (String) listH.get(i));
                if (v10VarC != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(v10VarC);
                }
                i = i2;
            }
            if (arrayList == null) {
                return tv.l();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
            return listUnmodifiableList;
        }

        public final String f(String str) {
            if (as2.y(str, ".", false, 2, (Object) null)) {
                kn.a("Failed requirement.");
                return null;
            }
            String strE = aw0.e(es2.w0(str, "."));
            if (strE != null) {
                return strE;
            }
            s72.a();
            return null;
        }

        public final long g(String str, int i, int i2) throws NumberFormatException {
            int iA = a(str, i, i2, false);
            Matcher matcher = v10.n.matcher(str);
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int iD0 = -1;
            int i6 = -1;
            int i7 = -1;
            while (iA < i2) {
                int iA2 = a(str, iA + 1, i2, true);
                matcher.region(iA, iA2);
                if (i4 == -1 && matcher.usePattern(v10.n).matches()) {
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    i4 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    strGroup2.getClass();
                    i6 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    strGroup3.getClass();
                    i7 = Integer.parseInt(strGroup3);
                } else if (i5 == -1 && matcher.usePattern(v10.m).matches()) {
                    String strGroup4 = matcher.group(1);
                    strGroup4.getClass();
                    i5 = Integer.parseInt(strGroup4);
                } else if (iD0 == -1 && matcher.usePattern(v10.l).matches()) {
                    String strGroup5 = matcher.group(1);
                    strGroup5.getClass();
                    Locale locale = Locale.US;
                    locale.getClass();
                    String lowerCase = strGroup5.toLowerCase(locale);
                    lowerCase.getClass();
                    String strPattern = v10.l.pattern();
                    strPattern.getClass();
                    iD0 = es2.d0(strPattern, lowerCase, 0, false, 6, (Object) null) / 4;
                } else if (i3 == -1 && matcher.usePattern(v10.k).matches()) {
                    String strGroup6 = matcher.group(1);
                    strGroup6.getClass();
                    i3 = Integer.parseInt(strGroup6);
                }
                iA = a(str, iA2 + 1, i2, false);
            }
            if (70 <= i3 && i3 < 100) {
                i3 += 1900;
            }
            if (i3 >= 0 && i3 < 70) {
                i3 += 2000;
            }
            if (i3 < 1601) {
                kn.a("Failed requirement.");
                return 0L;
            }
            if (iD0 == -1) {
                kn.a("Failed requirement.");
                return 0L;
            }
            if (1 > i5 || i5 >= 32) {
                kn.a("Failed requirement.");
                return 0L;
            }
            if (i4 < 0 || i4 >= 24) {
                kn.a("Failed requirement.");
                return 0L;
            }
            if (i6 < 0 || i6 >= 60) {
                kn.a("Failed requirement.");
                return 0L;
            }
            if (i7 < 0 || i7 >= 60) {
                kn.a("Failed requirement.");
                return 0L;
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(l23.f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i3);
            gregorianCalendar.set(2, iD0 - 1);
            gregorianCalendar.set(5, i5);
            gregorianCalendar.set(11, i4);
            gregorianCalendar.set(12, i6);
            gregorianCalendar.set(13, i7);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        public final long h(String str) throws NumberFormatException {
            try {
                long j = Long.parseLong(str);
                if (j <= 0) {
                    return Long.MIN_VALUE;
                }
                return j;
            } catch (NumberFormatException e) {
                if (new i12("-?\\d+").e(str)) {
                    return as2.L(str, "-", false, 2, (Object) null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e;
            }
        }

        public a() {
        }
    }

    public /* synthetic */ v10(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, d50 d50Var) {
        this(str, str2, j2, str3, str4, z, z2, z3, z4);
    }
}
