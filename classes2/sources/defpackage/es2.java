package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class es2 extends as2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements p82 {
        public final /* synthetic */ CharSequence a;

        public a(CharSequence charSequence) {
            this.a = charSequence;
        }

        @Override // defpackage.p82
        public Iterator iterator() {
            return new l91(this.a);
        }
    }

    public static final void A0(int i) {
        if (i >= 0) {
            return;
        }
        d23.a("Limit must be non-negative, but was ", i);
    }

    public static final List B0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        charSequence.getClass();
        cArr.getClass();
        if (cArr.length == 1) {
            return D0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable iterableI = x82.i(r0(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(uv.w(iterableI, 10));
        Iterator it = iterableI.iterator();
        while (it.hasNext()) {
            arrayList.add(K0(charSequence, (qz0) it.next()));
        }
        return arrayList;
    }

    public static final List C0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        charSequence.getClass();
        strArr.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return D0(charSequence, str, z, i);
            }
        }
        Iterable iterableI = x82.i(s0(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(uv.w(iterableI, 10));
        Iterator it = iterableI.iterator();
        while (it.hasNext()) {
            arrayList.add(K0(charSequence, (qz0) it.next()));
        }
        return arrayList;
    }

    public static final List D0(CharSequence charSequence, String str, boolean z, int i) {
        A0(i);
        int length = 0;
        int iZ = Z(charSequence, str, 0, z);
        if (iZ == -1 || i == 1) {
            return sv.e(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? h02.e(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iZ).toString());
            length = str.length() + iZ;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iZ = Z(charSequence, str, length, z);
        } while (iZ != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List E0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return B0(charSequence, cArr, z, i);
    }

    public static /* synthetic */ List F0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return C0(charSequence, strArr, z, i);
    }

    public static final boolean G0(CharSequence charSequence, char c, boolean z) {
        charSequence.getClass();
        return charSequence.length() > 0 && ys.d(charSequence.charAt(0), c, z);
    }

    public static final boolean H0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? as2.L((String) charSequence, (String) charSequence2, false, 2, null) : v0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean I0(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return G0(charSequence, c, z);
    }

    public static /* synthetic */ boolean J0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return H0(charSequence, charSequence2, z);
    }

    public static final String K0(CharSequence charSequence, qz0 qz0Var) {
        charSequence.getClass();
        qz0Var.getClass();
        return charSequence.subSequence(qz0Var.d().intValue(), qz0Var.e().intValue() + 1).toString();
    }

    public static final String L0(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iC0 = c0(str, c, 0, false, 6, null);
        return iC0 == -1 ? str2 : str.substring(iC0 + 1, str.length());
    }

    public static String M0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iD0 = d0(str, str2, 0, false, 6, null);
        return iD0 == -1 ? str3 : str.substring(iD0 + str2.length(), str.length());
    }

    public static /* synthetic */ String N0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return L0(str, c, str2);
    }

    public static final boolean O(CharSequence charSequence, char c, boolean z) {
        charSequence.getClass();
        return c0(charSequence, c, 0, z, 2, null) >= 0;
    }

    public static /* synthetic */ String O0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return M0(str, str2, str3);
    }

    public static boolean P(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        return charSequence2 instanceof String ? d0(charSequence, (String) charSequence2, 0, z, 2, null) >= 0 : b0(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0;
    }

    public static String P0(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iI0 = i0(str, c, 0, false, 6, null);
        return iI0 == -1 ? str2 : str.substring(iI0 + 1, str.length());
    }

    public static /* synthetic */ boolean Q(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return O(charSequence, c, z);
    }

    public static final String Q0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iJ0 = j0(str, str2, 0, false, 6, null);
        return iJ0 == -1 ? str3 : str.substring(iJ0 + str2.length(), str.length());
    }

    public static /* synthetic */ boolean R(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return P(charSequence, charSequence2, z);
    }

    public static /* synthetic */ String R0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return P0(str, c, str2);
    }

    public static final boolean S(CharSequence charSequence, char c, boolean z) {
        charSequence.getClass();
        return charSequence.length() > 0 && ys.d(charSequence.charAt(X(charSequence)), c, z);
    }

    public static /* synthetic */ String S0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return Q0(str, str2, str3);
    }

    public static final boolean T(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? as2.y((String) charSequence, (String) charSequence2, false, 2, null) : v0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
    }

    public static final String T0(String str, char c, String str2) {
        str.getClass();
        str2.getClass();
        int iC0 = c0(str, c, 0, false, 6, null);
        return iC0 == -1 ? str2 : str.substring(0, iC0);
    }

    public static /* synthetic */ boolean U(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return S(charSequence, c, z);
    }

    public static final String U0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iD0 = d0(str, str2, 0, false, 6, null);
        return iD0 == -1 ? str3 : str.substring(0, iD0);
    }

    public static /* synthetic */ boolean V(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return T(charSequence, charSequence2, z);
    }

    public static /* synthetic */ String V0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return T0(str, c, str2);
    }

    public static final lo1 W(CharSequence charSequence, Collection collection, int i, boolean z, boolean z2) {
        CharSequence charSequence2;
        Object next;
        boolean z3;
        Object next2;
        if (!z && collection.size() == 1) {
            String str = (String) bw.k0(collection);
            int iD0 = !z2 ? d0(charSequence, str, i, false, 4, null) : j0(charSequence, str, i, false, 4, null);
            if (iD0 < 0) {
                return null;
            }
            return xx2.a(Integer.valueOf(iD0), str);
        }
        CharSequence charSequence3 = charSequence;
        oz0 qz0Var = !z2 ? new qz0(h02.c(i, 0), charSequence3.length()) : h02.l(h02.e(i, X(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iF = qz0Var.f();
            int iG = qz0Var.g();
            int iH = qz0Var.h();
            if ((iH > 0 && iF <= iG) || (iH < 0 && iG <= iF)) {
                int i2 = iF;
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z3 = z;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z3 = z;
                        if (as2.C(str2, 0, (String) charSequence3, i2, str2.length(), z3)) {
                            break;
                        }
                        z = z3;
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (i2 == iG) {
                            break;
                        }
                        i2 += iH;
                        z = z3;
                    } else {
                        return xx2.a(Integer.valueOf(i2), str3);
                    }
                }
            }
        } else {
            boolean z4 = z;
            int iF2 = qz0Var.f();
            int iG2 = qz0Var.g();
            int iH2 = qz0Var.h();
            if ((iH2 > 0 && iF2 <= iG2) || (iH2 < 0 && iG2 <= iF2)) {
                int i3 = iF2;
                while (true) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z5 = z4;
                        charSequence2 = charSequence3;
                        z4 = z5;
                        if (v0(str4, 0, charSequence2, i3, str4.length(), z5)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 == null) {
                        if (i3 == iG2) {
                            break;
                        }
                        i3 += iH2;
                        charSequence3 = charSequence2;
                    } else {
                        return xx2.a(Integer.valueOf(i3), str5);
                    }
                }
            }
        }
        return null;
    }

    public static /* synthetic */ String W0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return U0(str, str2, str3);
    }

    public static final int X(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static final String X0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iJ0 = j0(str, str2, 0, false, 6, null);
        return iJ0 == -1 ? str3 : str.substring(0, iJ0);
    }

    public static final int Y(CharSequence charSequence, char c, int i, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? e0(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ String Y0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return X0(str, str2, str3);
    }

    public static final int Z(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? b0(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    public static Boolean Z0(String str) {
        str.getClass();
        if (vz0.a(str, "true")) {
            return Boolean.TRUE;
        }
        if (vz0.a(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final int a0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        oz0 qz0Var = !z2 ? new qz0(h02.c(i, 0), h02.e(i2, charSequence.length())) : h02.l(h02.e(i, X(charSequence)), h02.c(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iF = qz0Var.f();
            int iG = qz0Var.g();
            int iH = qz0Var.h();
            if ((iH <= 0 || iF > iG) && (iH >= 0 || iG > iF)) {
                return -1;
            }
            int i3 = iF;
            while (true) {
                String str = (String) charSequence2;
                boolean z3 = z;
                if (as2.C(str, 0, (String) charSequence, i3, str.length(), z3)) {
                    return i3;
                }
                if (i3 == iG) {
                    return -1;
                }
                i3 += iH;
                z = z3;
            }
        } else {
            boolean z4 = z;
            int iF2 = qz0Var.f();
            int iG2 = qz0Var.g();
            int iH2 = qz0Var.h();
            if ((iH2 <= 0 || iF2 > iG2) && (iH2 >= 0 || iG2 > iF2)) {
                return -1;
            }
            int i4 = iF2;
            while (true) {
                boolean z5 = z4;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z4 = z5;
                if (v0(charSequence4, 0, charSequence3, i4, charSequence2.length(), z5)) {
                    return i4;
                }
                if (i4 == iG2) {
                    return -1;
                }
                i4 += iH2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    public static CharSequence a1(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = xs.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static /* synthetic */ int b0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return a0(charSequence, charSequence2, i, i2, z, z2);
    }

    public static String b1(String str, char... cArr) {
        str.getClass();
        cArr.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = oj.C(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static /* synthetic */ int c0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return Y(charSequence, c, i, z);
    }

    public static /* synthetic */ int d0(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return Z(charSequence, str, i, z);
    }

    public static final int e0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        cArr.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(oj.a0(cArr), i);
        }
        int iC = h02.c(i, 0);
        int iX = X(charSequence);
        if (iC > iX) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iC);
            for (char c : cArr) {
                if (ys.d(c, cCharAt, z)) {
                    return iC;
                }
            }
            if (iC == iX) {
                return -1;
            }
            iC++;
        }
    }

    public static boolean f0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!xs.c(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final int g0(CharSequence charSequence, char c, int i, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? k0(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static final int h0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? a0(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int i0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = X(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return g0(charSequence, c, i, z);
    }

    public static /* synthetic */ int j0(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = X(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return h0(charSequence, str, i, z);
    }

    public static final int k0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        cArr.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(oj.a0(cArr), i);
        }
        for (int iE = h02.e(i, X(charSequence)); -1 < iE; iE--) {
            char cCharAt = charSequence.charAt(iE);
            for (char c : cArr) {
                if (ys.d(c, cCharAt, z)) {
                    return iE;
                }
            }
        }
        return -1;
    }

    public static p82 l0(CharSequence charSequence) {
        charSequence.getClass();
        return new a(charSequence);
    }

    public static final List m0(CharSequence charSequence) {
        charSequence.getClass();
        return x82.t(l0(charSequence));
    }

    public static final CharSequence n0(CharSequence charSequence, int i, char c) {
        charSequence.getClass();
        if (i < 0) {
            mg3.a("Desired length ", i, " is less than zero.");
            return null;
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        int length = i - charSequence.length();
        int i2 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        sb.append(charSequence);
        return sb;
    }

    public static String o0(String str, int i, char c) {
        str.getClass();
        return n0(str, i, c).toString();
    }

    public static final p82 p0(CharSequence charSequence, final char[] cArr, int i, final boolean z, int i2) {
        A0(i2);
        return new w50(charSequence, i, i2, new bn0() { // from class: cs2
            @Override // defpackage.bn0
            public final Object invoke(Object obj, Object obj2) {
                return es2.t0(cArr, z, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    public static final p82 q0(CharSequence charSequence, String[] strArr, int i, final boolean z, int i2) {
        A0(i2);
        final List listC = mj.c(strArr);
        return new w50(charSequence, i, i2, new bn0() { // from class: ds2
            @Override // defpackage.bn0
            public final Object invoke(Object obj, Object obj2) {
                return es2.u0(listC, z, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    public static /* synthetic */ p82 r0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return p0(charSequence, cArr, i, z, i2);
    }

    public static /* synthetic */ p82 s0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return q0(charSequence, strArr, i, z, i2);
    }

    public static final lo1 t0(char[] cArr, boolean z, CharSequence charSequence, int i) {
        charSequence.getClass();
        int iE0 = e0(charSequence, cArr, i, z);
        if (iE0 < 0) {
            return null;
        }
        return xx2.a(Integer.valueOf(iE0), 1);
    }

    public static final lo1 u0(List list, boolean z, CharSequence charSequence, int i) {
        charSequence.getClass();
        lo1 lo1VarW = W(charSequence, list, i, z, false);
        if (lo1VarW != null) {
            return xx2.a(lo1VarW.c(), Integer.valueOf(((String) lo1VarW.d()).length()));
        }
        return null;
    }

    public static final boolean v0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!ys.d(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String w0(String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return J0(str, charSequence, false, 2, null) ? str.substring(charSequence.length()) : str;
    }

    public static String x0(String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return V(str, charSequence, false, 2, null) ? str.substring(0, str.length() - charSequence.length()) : str;
    }

    public static final CharSequence y0(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < i) {
            bs2.a("End index (", i2, ") is less than start index (", i);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static CharSequence z0(CharSequence charSequence, qz0 qz0Var, CharSequence charSequence2) {
        charSequence.getClass();
        qz0Var.getClass();
        charSequence2.getClass();
        return y0(charSequence, qz0Var.d().intValue(), qz0Var.e().intValue() + 1, charSequence2);
    }
}
