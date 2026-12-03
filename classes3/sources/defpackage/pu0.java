package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class pu0 implements Iterable, p61 {
    public static final b b = new b(null);
    public final String[] a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public final List a = new ArrayList(20);

        public final a a(String str, String str2) {
            str.getClass();
            str2.getClass();
            b bVar = pu0.b;
            bVar.d(str);
            bVar.e(str2, str);
            c(str, str2);
            return this;
        }

        public final a b(String str) {
            str.getClass();
            int iC0 = es2.c0(str, ':', 1, false, 4, (Object) null);
            if (iC0 != -1) {
                c(str.substring(0, iC0), str.substring(iC0 + 1));
                return this;
            }
            if (str.charAt(0) == ':') {
                c("", str.substring(1));
                return this;
            }
            c("", str);
            return this;
        }

        public final a c(String str, String str2) {
            str.getClass();
            str2.getClass();
            f().add(str);
            f().add(es2.a1(str2).toString());
            return this;
        }

        public final pu0 d() {
            Object[] array = this.a.toArray(new String[0]);
            d50 d50Var = null;
            if (array != null) {
                return new pu0((String[]) array, d50Var);
            }
            vo.a("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return null;
        }

        public final String e(String str) {
            str.getClass();
            int size = this.a.size() - 2;
            int iC = gy1.c(size, 0, -2);
            if (iC > size) {
                return null;
            }
            while (true) {
                int i = size - 2;
                if (as2.z(str, (String) this.a.get(size), true)) {
                    return (String) this.a.get(size + 1);
                }
                if (size == iC) {
                    return null;
                }
                size = i;
            }
        }

        public final List f() {
            return this.a;
        }

        public final a g(String str) {
            str.getClass();
            int i = 0;
            while (i < f().size()) {
                if (as2.z(str, (String) f().get(i), true)) {
                    f().remove(i);
                    f().remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        public final a h(String str, String str2) {
            str.getClass();
            str2.getClass();
            b bVar = pu0.b;
            bVar.d(str);
            bVar.e(str2, str);
            g(str);
            c(str, str2);
            return this;
        }
    }

    public pu0(String[] strArr) {
        this.a = strArr;
    }

    public final String a(String str) {
        str.getClass();
        return b.f(this.a, str);
    }

    public final String d(int i) {
        return this.a[i * 2];
    }

    public final a e() {
        a aVar = new a();
        yv.C(aVar.f(), this.a);
        return aVar;
    }

    public boolean equals(Object obj) {
        return (obj instanceof pu0) && Arrays.equals(this.a, ((pu0) obj).a);
    }

    public final Map f() {
        TreeMap treeMap = new TreeMap(as2.B(jr2.a));
        int size = size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String strD = d(i);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strD.toLowerCase(locale);
            lowerCase.getClass();
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(g(i));
            i = i2;
        }
        return treeMap;
    }

    public final String g(int i) {
        return this.a[(i * 2) + 1];
    }

    public final List h(String str) {
        str.getClass();
        int size = size();
        ArrayList arrayList = null;
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (as2.z(str, d(i), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(g(i));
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

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        int size = size();
        lo1[] lo1VarArr = new lo1[size];
        for (int i = 0; i < size; i++) {
            lo1VarArr[i] = xx2.a(d(i), g(i));
        }
        return cj.a(lo1VarArr);
    }

    public final int size() {
        return this.a.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String strD = d(i);
            String strG = g(i);
            sb.append(strD);
            sb.append(": ");
            if (l23.H(strD)) {
                strG = "\u2588\u2588";
            }
            sb.append(strG);
            sb.append("\n");
            i = i2;
        }
        return sb.toString();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final void d(String str) {
            if (str.length() <= 0) {
                kn.a("name is empty");
                return;
            }
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if ('!' > cCharAt || cCharAt >= '\u007f') {
                    i23.a(l23.t("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                    return;
                }
                i = i2;
            }
        }

        public final void e(String str, String str2) {
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= '\u007f')) {
                    i23.a(vz0.h(l23.t("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i), str2), l23.H(str2) ? "" : vz0.h(": ", str)));
                    return;
                }
                i = i2;
            }
        }

        public final String f(String[] strArr, String str) {
            int length = strArr.length - 2;
            int iC = gy1.c(length, 0, -2);
            if (iC > length) {
                return null;
            }
            while (true) {
                int i = length - 2;
                if (as2.z(str, strArr[length], true)) {
                    return strArr[length + 1];
                }
                if (length == iC) {
                    return null;
                }
                length = i;
            }
        }

        public final pu0 g(String... strArr) {
            strArr.getClass();
            d50 d50Var = null;
            if (strArr.length % 2 != 0) {
                kn.a("Expected alternating header names and values");
                return null;
            }
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                int i3 = i2 + 1;
                String str = strArr2[i2];
                if (str == null) {
                    kn.a("Headers cannot be null");
                    return null;
                }
                strArr2[i2] = es2.a1(str).toString();
                i2 = i3;
            }
            int iC = gy1.c(0, strArr2.length - 1, 2);
            if (iC >= 0) {
                while (true) {
                    int i4 = i + 2;
                    String str2 = strArr2[i];
                    String str3 = strArr2[i + 1];
                    d(str2);
                    e(str3, str2);
                    if (i == iC) {
                        break;
                    }
                    i = i4;
                }
            }
            return new pu0(strArr2, d50Var);
        }

        public b() {
        }
    }

    public /* synthetic */ pu0(String[] strArr, d50 d50Var) {
        this(strArr);
    }
}
