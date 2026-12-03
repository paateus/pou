package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class dy1 {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static void A(byte[] bArr, int i, int i2, h60 h60Var) {
        int iM = m(i, i2, h60Var.g);
        int i3 = iM / 8;
        bArr[i3] = (byte) ((1 << (iM % 8)) | bArr[i3]);
    }

    public static void B(InputStream inputStream) {
        zb0.h(inputStream);
        int iJ = zb0.j(inputStream);
        if (iJ == 6 || iJ == 7) {
            return;
        }
        while (iJ > 0) {
            zb0.j(inputStream);
            for (int iJ2 = zb0.j(inputStream); iJ2 > 0; iJ2--) {
                zb0.h(inputStream);
            }
            iJ--;
        }
    }

    public static boolean C(OutputStream outputStream, byte[] bArr, h60[] h60VarArr) throws IOException {
        if (Arrays.equals(bArr, ey1.a)) {
            P(outputStream, h60VarArr);
            return true;
        }
        if (Arrays.equals(bArr, ey1.b)) {
            O(outputStream, h60VarArr);
            return true;
        }
        if (Arrays.equals(bArr, ey1.d)) {
            M(outputStream, h60VarArr);
            return true;
        }
        if (Arrays.equals(bArr, ey1.c)) {
            N(outputStream, h60VarArr);
            return true;
        }
        if (!Arrays.equals(bArr, ey1.e)) {
            return false;
        }
        L(outputStream, h60VarArr);
        return true;
    }

    public static void D(OutputStream outputStream, h60 h60Var) throws IOException {
        int[] iArr = h60Var.h;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            zb0.p(outputStream, i3 - i2);
            i++;
            i2 = i3;
        }
    }

    public static za3 E(h60[] h60VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            zb0.p(byteArrayOutputStream, h60VarArr.length);
            int i = 2;
            for (h60 h60Var : h60VarArr) {
                zb0.q(byteArrayOutputStream, h60Var.c);
                zb0.q(byteArrayOutputStream, h60Var.d);
                zb0.q(byteArrayOutputStream, h60Var.g);
                String strJ = j(h60Var.a, h60Var.b, ey1.a);
                int iK = zb0.k(strJ);
                zb0.p(byteArrayOutputStream, iK);
                i = i + 14 + iK;
                zb0.n(byteArrayOutputStream, strJ);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i == byteArray.length) {
                za3 za3Var = new za3(dg0.DEX_FILES, i, byteArray, false);
                byteArrayOutputStream.close();
                return za3Var;
            }
            throw zb0.c("Expected size " + i + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void F(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(a);
        outputStream.write(bArr);
    }

    public static void G(OutputStream outputStream, h60 h60Var) throws IOException {
        K(outputStream, h60Var);
        D(outputStream, h60Var);
        I(outputStream, h60Var);
    }

    public static void H(OutputStream outputStream, h60 h60Var, String str) throws IOException {
        zb0.p(outputStream, zb0.k(str));
        zb0.p(outputStream, h60Var.e);
        zb0.q(outputStream, h60Var.f);
        zb0.q(outputStream, h60Var.c);
        zb0.q(outputStream, h60Var.g);
        zb0.n(outputStream, str);
    }

    public static void I(OutputStream outputStream, h60 h60Var) throws IOException {
        byte[] bArr = new byte[k(h60Var.g)];
        for (Map.Entry entry : h60Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                A(bArr, 2, iIntValue, h60Var);
            }
            if ((iIntValue2 & 4) != 0) {
                A(bArr, 4, iIntValue, h60Var);
            }
        }
        outputStream.write(bArr);
    }

    public static void J(OutputStream outputStream, int i, h60 h60Var) throws IOException {
        byte[] bArr = new byte[l(i, h60Var.g)];
        for (Map.Entry entry : h60Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i2 = 0;
            for (int i3 = 1; i3 <= 4; i3 <<= 1) {
                if (i3 != 1 && (i3 & i) != 0) {
                    if ((i3 & iIntValue2) == i3) {
                        int i4 = (h60Var.g * i2) + iIntValue;
                        int i5 = i4 / 8;
                        bArr[i5] = (byte) ((1 << (i4 % 8)) | bArr[i5]);
                    }
                    i2++;
                }
            }
        }
        outputStream.write(bArr);
    }

    public static void K(OutputStream outputStream, h60 h60Var) throws IOException {
        int i = 0;
        for (Map.Entry entry : h60Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                zb0.p(outputStream, iIntValue - i);
                zb0.p(outputStream, 0);
                i = iIntValue;
            }
        }
    }

    public static void L(OutputStream outputStream, h60[] h60VarArr) throws IOException {
        zb0.p(outputStream, h60VarArr.length);
        for (h60 h60Var : h60VarArr) {
            String strJ = j(h60Var.a, h60Var.b, ey1.e);
            zb0.p(outputStream, zb0.k(strJ));
            zb0.p(outputStream, h60Var.i.size());
            zb0.p(outputStream, h60Var.h.length);
            zb0.q(outputStream, h60Var.c);
            zb0.n(outputStream, strJ);
            Iterator it = h60Var.i.keySet().iterator();
            while (it.hasNext()) {
                zb0.p(outputStream, ((Integer) it.next()).intValue());
            }
            for (int i : h60Var.h) {
                zb0.p(outputStream, i);
            }
        }
    }

    public static void M(OutputStream outputStream, h60[] h60VarArr) throws IOException {
        zb0.r(outputStream, h60VarArr.length);
        for (h60 h60Var : h60VarArr) {
            int size = h60Var.i.size() * 4;
            String strJ = j(h60Var.a, h60Var.b, ey1.d);
            zb0.p(outputStream, zb0.k(strJ));
            zb0.p(outputStream, h60Var.h.length);
            zb0.q(outputStream, size);
            zb0.q(outputStream, h60Var.c);
            zb0.n(outputStream, strJ);
            Iterator it = h60Var.i.keySet().iterator();
            while (it.hasNext()) {
                zb0.p(outputStream, ((Integer) it.next()).intValue());
                zb0.p(outputStream, 0);
            }
            for (int i : h60Var.h) {
                zb0.p(outputStream, i);
            }
        }
    }

    public static void N(OutputStream outputStream, h60[] h60VarArr) throws IOException {
        byte[] bArrB = b(h60VarArr, ey1.c);
        zb0.r(outputStream, h60VarArr.length);
        zb0.m(outputStream, bArrB);
    }

    public static void O(OutputStream outputStream, h60[] h60VarArr) throws IOException {
        byte[] bArrB = b(h60VarArr, ey1.b);
        zb0.r(outputStream, h60VarArr.length);
        zb0.m(outputStream, bArrB);
    }

    public static void P(OutputStream outputStream, h60[] h60VarArr) throws IOException {
        Q(outputStream, h60VarArr);
    }

    public static void Q(OutputStream outputStream, h60[] h60VarArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(E(h60VarArr));
        arrayList.add(c(h60VarArr));
        arrayList.add(d(h60VarArr));
        long length2 = ey1.a.length + a.length + 4 + (arrayList.size() * 16);
        zb0.q(outputStream, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            za3 za3Var = (za3) arrayList.get(i);
            zb0.q(outputStream, za3Var.a.e());
            zb0.q(outputStream, length2);
            boolean z = za3Var.d;
            byte[] bArr = za3Var.c;
            if (z) {
                long length3 = bArr.length;
                byte[] bArrB = zb0.b(bArr);
                arrayList2.add(bArrB);
                zb0.q(outputStream, bArrB.length);
                zb0.q(outputStream, length3);
                length = bArrB.length;
            } else {
                arrayList2.add(bArr);
                zb0.q(outputStream, za3Var.c.length);
                zb0.q(outputStream, 0L);
                length = za3Var.c.length;
            }
            length2 += length;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            outputStream.write((byte[]) arrayList2.get(i2));
        }
    }

    public static int a(h60 h60Var) {
        Iterator it = h60Var.i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    public static byte[] b(h60[] h60VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int iK = 0;
        for (h60 h60Var : h60VarArr) {
            iK += zb0.k(j(h60Var.a, h60Var.b, bArr)) + 16 + (h60Var.e * 2) + h60Var.f + k(h60Var.g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iK);
        if (Arrays.equals(bArr, ey1.c)) {
            int length = h60VarArr.length;
            while (i < length) {
                h60 h60Var2 = h60VarArr[i];
                H(byteArrayOutputStream, h60Var2, j(h60Var2.a, h60Var2.b, bArr));
                G(byteArrayOutputStream, h60Var2);
                i++;
            }
        } else {
            for (h60 h60Var3 : h60VarArr) {
                H(byteArrayOutputStream, h60Var3, j(h60Var3.a, h60Var3.b, bArr));
            }
            int length2 = h60VarArr.length;
            while (i < length2) {
                G(byteArrayOutputStream, h60VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == iK) {
            return byteArrayOutputStream.toByteArray();
        }
        throw zb0.c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iK);
    }

    public static za3 c(h60[] h60VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < h60VarArr.length; i2++) {
            try {
                h60 h60Var = h60VarArr[i2];
                zb0.p(byteArrayOutputStream, i2);
                zb0.p(byteArrayOutputStream, h60Var.e);
                i = i + 4 + (h60Var.e * 2);
                D(byteArrayOutputStream, h60Var);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            za3 za3Var = new za3(dg0.CLASSES, i, byteArray, true);
            byteArrayOutputStream.close();
            return za3Var;
        }
        throw zb0.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static za3 d(h60[] h60VarArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < h60VarArr.length; i2++) {
            try {
                h60 h60Var = h60VarArr[i2];
                int iA = a(h60Var);
                byte[] bArrE = e(iA, h60Var);
                byte[] bArrF = f(h60Var);
                zb0.p(byteArrayOutputStream, i2);
                int length = bArrE.length + 2 + bArrF.length;
                zb0.q(byteArrayOutputStream, length);
                zb0.p(byteArrayOutputStream, iA);
                byteArrayOutputStream.write(bArrE);
                byteArrayOutputStream.write(bArrF);
                i = i + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            za3 za3Var = new za3(dg0.METHODS, i, byteArray, true);
            byteArrayOutputStream.close();
            return za3Var;
        }
        throw zb0.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static byte[] e(int i, h60 h60Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            J(byteArrayOutputStream, i, h60Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static byte[] f(h60 h60Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            K(byteArrayOutputStream, h60Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String g(String str, String str2) {
        return "!".equals(str2) ? str.replace(":", "!") : ":".equals(str2) ? str.replace("!", ":") : str;
    }

    public static String h(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    public static h60 i(h60[] h60VarArr, String str) {
        if (h60VarArr.length <= 0) {
            return null;
        }
        String strH = h(str);
        for (int i = 0; i < h60VarArr.length; i++) {
            if (h60VarArr[i].b.equals(strH)) {
                return h60VarArr[i];
            }
        }
        return null;
    }

    public static String j(String str, String str2, byte[] bArr) {
        String strA = ey1.a(bArr);
        if (str.length() <= 0) {
            return g(str2, strA);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return g(str2, strA);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + ey1.a(bArr) + str2;
    }

    public static int k(int i) {
        return z(i * 2) / 8;
    }

    public static int l(int i, int i2) {
        return z(Integer.bitCount(i & (-2)) * i2) / 8;
    }

    public static int m(int i, int i2, int i3) {
        if (i == 1) {
            throw zb0.c("HOT methods are not stored in the bitmap");
        }
        if (i == 2) {
            return i2;
        }
        if (i == 4) {
            return i2 + i3;
        }
        throw zb0.c("Unexpected flag: " + i);
    }

    public static int[] n(InputStream inputStream, int i) {
        int[] iArr = new int[i];
        int iH = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iH += zb0.h(inputStream);
            iArr[i2] = iH;
        }
        return iArr;
    }

    public static int o(BitSet bitSet, int i, int i2) {
        int i3 = bitSet.get(m(2, i, i2)) ? 2 : 0;
        return bitSet.get(m(4, i, i2)) ? i3 | 4 : i3;
    }

    public static byte[] p(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, zb0.d(inputStream, bArr.length))) {
            return zb0.d(inputStream, ey1.b.length);
        }
        throw zb0.c("Invalid magic");
    }

    public static void q(InputStream inputStream, h60 h60Var) {
        int iAvailable = inputStream.available() - h60Var.f;
        int iH = 0;
        while (inputStream.available() > iAvailable) {
            iH += zb0.h(inputStream);
            h60Var.i.put(Integer.valueOf(iH), 1);
            for (int iH2 = zb0.h(inputStream); iH2 > 0; iH2--) {
                B(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw zb0.c("Read too much data during profile line parse");
        }
    }

    public static h60[] r(InputStream inputStream, byte[] bArr, byte[] bArr2, h60[] h60VarArr) {
        if (Arrays.equals(bArr, ey1.f)) {
            if (Arrays.equals(ey1.a, bArr2)) {
                throw zb0.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return s(inputStream, bArr, h60VarArr);
        }
        if (Arrays.equals(bArr, ey1.g)) {
            return u(inputStream, bArr2, h60VarArr);
        }
        throw zb0.c("Unsupported meta version");
    }

    public static h60[] s(InputStream inputStream, byte[] bArr, h60[] h60VarArr) throws IOException {
        if (!Arrays.equals(bArr, ey1.f)) {
            throw zb0.c("Unsupported meta version");
        }
        int iJ = zb0.j(inputStream);
        byte[] bArrE = zb0.e(inputStream, (int) zb0.i(inputStream), (int) zb0.i(inputStream));
        if (inputStream.read() > 0) {
            throw zb0.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            h60[] h60VarArrT = t(byteArrayInputStream, iJ, h60VarArr);
            byteArrayInputStream.close();
            return h60VarArrT;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static h60[] t(InputStream inputStream, int i, h60[] h60VarArr) {
        if (inputStream.available() == 0) {
            return new h60[0];
        }
        if (i != h60VarArr.length) {
            throw zb0.c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = zb0.h(inputStream);
            iArr[i2] = zb0.h(inputStream);
            strArr[i2] = zb0.f(inputStream, iH);
        }
        for (int i3 = 0; i3 < i; i3++) {
            h60 h60Var = h60VarArr[i3];
            if (!h60Var.b.equals(strArr[i3])) {
                throw zb0.c("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            h60Var.e = i4;
            h60Var.h = n(inputStream, i4);
        }
        return h60VarArr;
    }

    public static h60[] u(InputStream inputStream, byte[] bArr, h60[] h60VarArr) throws IOException {
        int iH = zb0.h(inputStream);
        byte[] bArrE = zb0.e(inputStream, (int) zb0.i(inputStream), (int) zb0.i(inputStream));
        if (inputStream.read() > 0) {
            throw zb0.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            h60[] h60VarArrV = v(byteArrayInputStream, bArr, iH, h60VarArr);
            byteArrayInputStream.close();
            return h60VarArrV;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static h60[] v(InputStream inputStream, byte[] bArr, int i, h60[] h60VarArr) {
        if (inputStream.available() == 0) {
            return new h60[0];
        }
        if (i != h60VarArr.length) {
            throw zb0.c("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            zb0.h(inputStream);
            String strF = zb0.f(inputStream, zb0.h(inputStream));
            long jI = zb0.i(inputStream);
            int iH = zb0.h(inputStream);
            h60 h60VarI = i(h60VarArr, strF);
            if (h60VarI == null) {
                throw zb0.c("Missing profile key: " + strF);
            }
            h60VarI.d = jI;
            int[] iArrN = n(inputStream, iH);
            if (Arrays.equals(bArr, ey1.e)) {
                h60VarI.e = iH;
                h60VarI.h = iArrN;
            }
        }
        return h60VarArr;
    }

    public static void w(InputStream inputStream, h60 h60Var) {
        BitSet bitSetValueOf = BitSet.valueOf(zb0.d(inputStream, zb0.a(h60Var.g * 2)));
        int i = 0;
        while (true) {
            int i2 = h60Var.g;
            if (i >= i2) {
                return;
            }
            int iO = o(bitSetValueOf, i, i2);
            if (iO != 0) {
                Integer num = (Integer) h60Var.i.get(Integer.valueOf(i));
                if (num == null) {
                    num = 0;
                }
                h60Var.i.put(Integer.valueOf(i), Integer.valueOf(iO | num.intValue()));
            }
            i++;
        }
    }

    public static h60[] x(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, ey1.b)) {
            throw zb0.c("Unsupported version");
        }
        int iJ = zb0.j(inputStream);
        byte[] bArrE = zb0.e(inputStream, (int) zb0.i(inputStream), (int) zb0.i(inputStream));
        if (inputStream.read() > 0) {
            throw zb0.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrE);
        try {
            h60[] h60VarArrY = y(byteArrayInputStream, str, iJ);
            byteArrayInputStream.close();
            return h60VarArrY;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static h60[] y(InputStream inputStream, String str, int i) {
        if (inputStream.available() == 0) {
            return new h60[0];
        }
        h60[] h60VarArr = new h60[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iH = zb0.h(inputStream);
            int iH2 = zb0.h(inputStream);
            h60VarArr[i2] = new h60(str, zb0.f(inputStream, iH), zb0.i(inputStream), 0L, iH2, (int) zb0.i(inputStream), (int) zb0.i(inputStream), new int[iH2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            h60 h60Var = h60VarArr[i3];
            q(inputStream, h60Var);
            h60Var.h = n(inputStream, h60Var.e);
            w(inputStream, h60Var);
        }
        return h60VarArr;
    }

    public static int z(int i) {
        return (i + 7) & (-8);
    }
}
