package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class oj extends mj {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Iterable, p61 {
        public final /* synthetic */ Object[] a;

        public a(Object[] objArr) {
            this.a = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return cj.a(this.a);
        }
    }

    public static Iterable A(Object[] objArr) {
        objArr.getClass();
        return objArr.length == 0 ? tv.l() : new a(objArr);
    }

    public static boolean B(byte[] bArr, byte b) {
        bArr.getClass();
        return O(bArr, b) >= 0;
    }

    public static boolean C(char[] cArr, char c) {
        cArr.getClass();
        return P(cArr, c) >= 0;
    }

    public static boolean D(int[] iArr, int i) {
        iArr.getClass();
        return Q(iArr, i) >= 0;
    }

    public static boolean E(long[] jArr, long j) {
        jArr.getClass();
        return R(jArr, j) >= 0;
    }

    public static boolean F(Object[] objArr, Object obj) {
        objArr.getClass();
        return S(objArr, obj) >= 0;
    }

    public static boolean G(short[] sArr, short s) {
        sArr.getClass();
        return T(sArr, s) >= 0;
    }

    public static List H(Object[] objArr) {
        objArr.getClass();
        return (List) I(objArr, new ArrayList());
    }

    public static final Collection I(Object[] objArr, Collection collection) {
        objArr.getClass();
        collection.getClass();
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static Object J(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object K(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static int L(long[] jArr) {
        jArr.getClass();
        return jArr.length - 1;
    }

    public static int M(Object[] objArr) {
        objArr.getClass();
        return objArr.length - 1;
    }

    public static Object N(Object[] objArr, int i) {
        objArr.getClass();
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    public static final int O(byte[] bArr, byte b) {
        bArr.getClass();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (b == bArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final int P(char[] cArr, char c) {
        cArr.getClass();
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            if (c == cArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final int Q(int[] iArr, int i) {
        iArr.getClass();
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int R(long[] jArr, long j) {
        jArr.getClass();
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (j == jArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static int S(Object[] objArr, Object obj) {
        objArr.getClass();
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (vz0.a(obj, objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final int T(short[] sArr, short s) {
        sArr.getClass();
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (s == sArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final Appendable U(byte[] bArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nm0 nm0Var) throws IOException {
        bArr.getClass();
        appendable.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        appendable.append(charSequence2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (nm0Var != null) {
                appendable.append((CharSequence) nm0Var.invoke(Byte.valueOf(b)));
            } else {
                appendable.append(String.valueOf((int) b));
            }
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final Appendable V(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nm0 nm0Var) throws IOException {
        objArr.getClass();
        appendable.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            qr2.a(appendable, obj, nm0Var);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String W(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nm0 nm0Var) {
        bArr.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        return ((StringBuilder) U(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, nm0Var)).toString();
    }

    public static final String X(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nm0 nm0Var) {
        objArr.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        return ((StringBuilder) V(objArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, nm0Var)).toString();
    }

    public static /* synthetic */ String Y(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nm0 nm0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            nm0Var = null;
        }
        CharSequence charSequence5 = charSequence4;
        nm0 nm0Var2 = nm0Var;
        return W(bArr, charSequence, charSequence2, charSequence3, i, charSequence5, nm0Var2);
    }

    public static /* synthetic */ String Z(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nm0 nm0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            nm0Var = null;
        }
        CharSequence charSequence5 = charSequence4;
        nm0 nm0Var2 = nm0Var;
        return X(objArr, charSequence, charSequence2, charSequence3, i, charSequence5, nm0Var2);
    }

    public static char a0(char[] cArr) {
        cArr.getClass();
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        kn.a("Array has more than one element.");
        return (char) 0;
    }

    public static Object b0(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static List c0(byte[] bArr) {
        bArr.getClass();
        Byte[] bArrS = mj.s(bArr);
        mj.q(bArrS);
        return mj.c(bArrS);
    }

    public static List d0(char[] cArr) {
        cArr.getClass();
        Character[] chArrT = mj.t(cArr);
        mj.q(chArrT);
        return mj.c(chArrT);
    }

    public static List e0(double[] dArr) {
        dArr.getClass();
        Double[] dArrU = mj.u(dArr);
        mj.q(dArrU);
        return mj.c(dArrU);
    }

    public static List f0(float[] fArr) {
        fArr.getClass();
        Float[] fArrV = mj.v(fArr);
        mj.q(fArrV);
        return mj.c(fArrV);
    }

    public static List g0(int[] iArr) {
        iArr.getClass();
        Integer[] numArrW = mj.w(iArr);
        mj.q(numArrW);
        return mj.c(numArrW);
    }

    public static List h0(long[] jArr) {
        jArr.getClass();
        Long[] lArrX = mj.x(jArr);
        mj.q(lArrX);
        return mj.c(lArrX);
    }

    public static List i0(short[] sArr) {
        sArr.getClass();
        Short[] shArrY = mj.y(sArr);
        mj.q(shArrY);
        return mj.c(shArrY);
    }

    public static final Collection j0(Object[] objArr, Collection collection) {
        objArr.getClass();
        collection.getClass();
        for (Object obj : objArr) {
            collection.add(obj);
        }
        return collection;
    }

    public static List k0(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        return length != 0 ? length != 1 ? m0(objArr) : sv.e(objArr[0]) : tv.l();
    }

    public static List l0(boolean[] zArr) {
        zArr.getClass();
        int length = zArr.length;
        return length != 0 ? length != 1 ? n0(zArr) : sv.e(Boolean.valueOf(zArr[0])) : tv.l();
    }

    public static List m0(Object[] objArr) {
        objArr.getClass();
        return new ArrayList(tv.i(objArr, false, 1, null));
    }

    public static final List n0(boolean[] zArr) {
        zArr.getClass();
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    public static final Set o0(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        return length != 0 ? length != 1 ? (Set) j0(objArr, new LinkedHashSet(cc1.e(objArr.length))) : uj2.d(objArr[0]) : vj2.e();
    }

    public static Iterable p0(final Object[] objArr) {
        objArr.getClass();
        return new my0(new lm0() { // from class: nj
            @Override // defpackage.lm0
            public final Object invoke() {
                return oj.q0(objArr);
            }
        });
    }

    public static final Iterator q0(Object[] objArr) {
        return cj.a(objArr);
    }
}
