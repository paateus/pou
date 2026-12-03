package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class uo implements Serializable, Comparable {
    public static final a d = new a(null);
    public static final uo e = new uo(new byte[0]);
    private static final long serialVersionUID = 1;
    public final byte[] a;
    public transient int b;
    public transient String c;

    public uo(byte[] bArr) {
        bArr.getClass();
        this.a = bArr;
    }

    public static final uo f(String str) {
        return d.b(str);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException, SecurityException, IllegalArgumentException {
        uo uoVarH = d.h(objectInputStream, objectInputStream.readInt());
        Field declaredField = uo.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        declaredField.set(this, uoVarH.a);
    }

    public static final uo v(byte... bArr) {
        return d.e(bArr);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.a.length);
        objectOutputStream.write(this.a);
    }

    public final uo A() {
        return i("SHA-256");
    }

    public final int B() {
        return o();
    }

    public final boolean C(uo uoVar) {
        uoVar.getClass();
        return w(0, uoVar, 0, uoVar.B());
    }

    public uo D() {
        for (int i = 0; i < k().length; i++) {
            byte b = k()[i];
            if (b >= 65 && b <= 90) {
                byte[] bArrK = k();
                byte[] bArrCopyOf = Arrays.copyOf(bArrK, bArrK.length);
                bArrCopyOf[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + 32);
                    }
                }
                return new uo(bArrCopyOf);
            }
        }
        return this;
    }

    public String E() {
        String strP = p();
        if (strP != null) {
            return strP;
        }
        String strB = ac3.b(r());
        z(strB);
        return strB;
    }

    public void F(pn pnVar, int i, int i2) {
        pnVar.getClass();
        zb3.d(this, pnVar, i, i2);
    }

    public String d() {
        return wb3.c(k(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(uo uoVar) {
        uoVar.getClass();
        int iB = B();
        int iB2 = uoVar.B();
        int iMin = Math.min(iB, iB2);
        for (int i = 0; i < iMin; i++) {
            int iJ = j(i) & 255;
            int iJ2 = uoVar.j(i) & 255;
            if (iJ != iJ2) {
                return iJ < iJ2 ? -1 : 1;
            }
        }
        if (iB == iB2) {
            return 0;
        }
        return iB < iB2 ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uo) {
            uo uoVar = (uo) obj;
            if (uoVar.B() == k().length && uoVar.x(0, k(), 0, k().length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iN = n();
        if (iN != 0) {
            return iN;
        }
        int iHashCode = Arrays.hashCode(k());
        y(iHashCode);
        return iHashCode;
    }

    public uo i(String str) throws NoSuchAlgorithmException {
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.a, 0, B());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new uo(bArrDigest);
    }

    public final byte j(int i) {
        return s(i);
    }

    public final byte[] k() {
        return this.a;
    }

    public final int n() {
        return this.b;
    }

    public int o() {
        return k().length;
    }

    public final String p() {
        return this.c;
    }

    public String q() {
        char[] cArr = new char[k().length * 2];
        int i = 0;
        for (byte b : k()) {
            int i2 = i + 1;
            cArr[i] = zb3.f()[(b >> 4) & 15];
            i += 2;
            cArr[i2] = zb3.f()[b & 15];
        }
        return as2.u(cArr);
    }

    public byte[] r() {
        return k();
    }

    public byte s(int i) {
        return k()[i];
    }

    public final uo t() {
        return i("MD5");
    }

    public String toString() {
        if (k().length == 0) {
            return "[size=0]";
        }
        int iC = zb3.c(k(), 64);
        if (iC != -1) {
            String strE = E();
            String strH = as2.H(as2.H(as2.H(strE.substring(0, iC), "\\", "\\\\", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null), "\r", "\\r", false, 4, (Object) null);
            if (iC >= strE.length()) {
                return "[text=" + strH + ']';
            }
            return "[size=" + k().length + " text=" + strH + "\u2026]";
        }
        if (k().length <= 64) {
            return "[hex=" + q() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(k().length);
        sb.append(" hex=");
        uo uoVar = this;
        int iD = dc3.d(uoVar, 64);
        if (iD > uoVar.k().length) {
            so.a("endIndex > length(", uoVar.k().length, 41);
            return null;
        }
        if (iD < 0) {
            kn.a("endIndex < beginIndex");
            return null;
        }
        if (iD != uoVar.k().length) {
            uoVar = new uo(mj.l(uoVar.k(), 0, iD));
        }
        sb.append(uoVar.q());
        sb.append("\u2026]");
        return sb.toString();
    }

    public boolean w(int i, uo uoVar, int i2, int i3) {
        uoVar.getClass();
        return uoVar.x(i2, k(), i, i3);
    }

    public boolean x(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        return i >= 0 && i <= k().length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && dc3.a(k(), i, bArr, i2, i3);
    }

    public final void y(int i) {
        this.b = i;
    }

    public final void z(String str) {
        this.c = str;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public static /* synthetic */ uo g(a aVar, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = dc3.c();
            }
            return aVar.f(bArr, i, i2);
        }

        public final uo a(String str) {
            str.getClass();
            byte[] bArrA = wb3.a(str);
            if (bArrA != null) {
                return new uo(bArrA);
            }
            return null;
        }

        public final uo b(String str) {
            str.getClass();
            if (str.length() % 2 != 0) {
                i23.a("Unexpected hex string: ".concat(str));
                return null;
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((zb3.e(str.charAt(i2)) << 4) + zb3.e(str.charAt(i2 + 1)));
            }
            return new uo(bArr);
        }

        public final uo c(String str, Charset charset) {
            str.getClass();
            charset.getClass();
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            return new uo(bytes);
        }

        public final uo d(String str) {
            str.getClass();
            uo uoVar = new uo(ac3.a(str));
            uoVar.z(str);
            return uoVar;
        }

        public final uo e(byte... bArr) {
            bArr.getClass();
            return new uo(Arrays.copyOf(bArr, bArr.length));
        }

        public final uo f(byte[] bArr, int i, int i2) {
            bArr.getClass();
            int iE = dc3.e(bArr, i2);
            dc3.b(bArr.length, i, iE);
            return new uo(mj.l(bArr, i, iE + i));
        }

        public final uo h(InputStream inputStream, int i) throws IOException {
            inputStream.getClass();
            if (i < 0) {
                d23.a("byteCount < 0: ", i);
                return null;
            }
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 == -1) {
                    throw new EOFException();
                }
                i2 += i3;
            }
            return new uo(bArr);
        }

        public a() {
        }
    }
}
