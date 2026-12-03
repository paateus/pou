package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class hx3 {
    private static final c a;
    static final boolean b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public static char h(int i) {
            return (char) ((i >>> 10) + 55232);
        }

        public static void i(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws np1 {
            if (!m(b2)) {
                if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !m(b3) && !m(b4)) {
                    int iR = ((b & 7) << 18) | (r(b2) << 12) | (r(b3) << 6) | r(b4);
                    cArr[i] = h(iR);
                    cArr[i + 1] = n(iR);
                    return;
                }
            }
            throw np1.d();
        }

        public static void j(byte b, byte b2, byte b3, char[] cArr, int i) throws np1 {
            if (m(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || m(b3)))) {
                throw np1.d();
            }
            cArr[i] = (char) (((b & 15) << 12) | (r(b2) << 6) | r(b3));
        }

        public static void k(byte b, byte b2, char[] cArr, int i) throws np1 {
            if (b < -62 || m(b2)) {
                throw np1.d();
            }
            cArr[i] = (char) (((b & 31) << 6) | r(b2));
        }

        public static void l(byte b, char[] cArr, int i) {
            cArr[i] = (char) b;
        }

        public static boolean m(byte b) {
            return b > -65;
        }

        public static char n(int i) {
            return (char) ((i & 1023) + 56320);
        }

        public static boolean o(byte b) {
            return b >= 0;
        }

        public static boolean p(byte b) {
            return b < -16;
        }

        public static boolean q(byte b) {
            return b < -32;
        }

        public static int r(byte b) {
            return b & 63;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class c {
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
        
            if (r2 < r5) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
        
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
        
            defpackage.lr3.a(r2 + 4294967296L);
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        
            return 0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int a(String str) {
            int length = str.length();
            int i = 0;
            while (i < length && str.charAt(i) < '\u0080') {
                i++;
            }
            int iA = length;
            while (true) {
                if (i >= length) {
                    break;
                }
                char cCharAt = str.charAt(i);
                if (cCharAt >= '\u0800') {
                    try {
                        iA += hx3.a(str, i);
                        break;
                    } catch (f unused) {
                        return str.getBytes(StandardCharsets.UTF_8).length;
                    }
                }
                iA += ('\u007f' - cCharAt) >>> 31;
                i++;
            }
        }

        public abstract int a(String str, byte[] bArr, int i, int i2);

        public abstract String a(byte[] bArr, int i, int i2);

        public abstract boolean a();

        public int b(String str, byte[] bArr, int i, int i2) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            if (bytes.length - i > i2) {
                throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
            }
            System.arraycopy(bytes, 0, bArr, i, bytes.length);
            return i + bytes.length;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class e extends d {
        private static final Method a = b();

        private static Method b() {
            try {
                return String.class.getMethod("encodedLength", Charset.class);
            } catch (ReflectiveOperationException unused) {
                return null;
            }
        }

        public static boolean c() {
            return a != null;
        }

        @Override // ads_mobile_sdk.hx3.c
        public int a(String str) {
            try {
                return ((Integer) a.invoke(str, StandardCharsets.UTF_8)).intValue();
            } catch (ReflectiveOperationException e) {
                defpackage.jr3.a(e);
                return 0;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class f extends Exception {
        public f(int i, int i2) {
            super("Unpaired surrogate at index " + i + " of " + i2);
        }
    }

    static {
        c cVarA = a();
        a = cVarA;
        b = cVarA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int a(String str, int i) throws f {
        int length = str.length();
        int i2 = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '\u0800') {
                i2 += ('\u007f' - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if ('\ud800' <= cCharAt && cCharAt <= '\udfff') {
                    if (Character.codePointAt(str, i) < 65536) {
                        throw new f(i, length);
                    }
                    i++;
                }
            }
            i++;
        }
        return i2;
    }

    private static boolean c(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return true;
        }
        return d(bArr, i, i2);
    }

    private static boolean d(byte[] bArr, int i, int i2) {
        while (i < i2) {
            int i3 = i + 1;
            byte b2 = bArr[i];
            if (b2 < 0) {
                if (b2 < -32) {
                    if (i3 < i2 && b2 >= -62) {
                        i += 2;
                        if (bArr[i3] > -65) {
                        }
                    }
                    return false;
                }
                if (b2 < -16) {
                    if (i3 >= i2 - 1) {
                        return false;
                    }
                    int i4 = i + 2;
                    byte b3 = bArr[i3];
                    if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                        i += 3;
                        if (bArr[i4] > -65) {
                        }
                    }
                    return false;
                }
                if (i3 >= i2 - 2) {
                    return false;
                }
                int i5 = i + 2;
                byte b4 = bArr[i3];
                if (b4 <= -65) {
                    if ((((b4 + 112) + (b2 << 28)) >> 30) == 0) {
                        int i6 = i + 3;
                        if (bArr[i5] <= -65) {
                            i += 4;
                            if (bArr[i6] > -65) {
                            }
                        }
                    }
                }
                return false;
            }
            i = i3;
        }
        return true;
    }

    public static boolean b(byte[] bArr, int i, int i2) {
        return c(bArr, i, i2);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d extends c {
        @Override // ads_mobile_sdk.hx3.c
        public String a(byte[] bArr, int i, int i2) throws np1 {
            Charset charset = StandardCharsets.UTF_8;
            String str = new String(bArr, i, i2, charset);
            if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                throw np1.d();
            }
            return str;
        }

        @Override // ads_mobile_sdk.hx3.c
        public int a(String str, byte[] bArr, int i, int i2) {
            return b(str, bArr, i, i2);
        }

        @Override // ads_mobile_sdk.hx3.c
        public boolean a() {
            return true;
        }
    }

    public static String a(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        return a.a(bArr, i, i2);
    }

    public static boolean a(byte[] bArr) {
        return c(bArr, 0, bArr.length);
    }

    private static c a() {
        if (gi.b()) {
            return new b();
        }
        try {
            if (System.getenv("PROTOBUF_FORCE_MOBILE_UTF8_PROCESSOR_FOR_TESTING") != null) {
                return new b();
            }
        } catch (SecurityException unused) {
        }
        if (e.c()) {
            return new e();
        }
        return new d();
    }

    public static int a(String str) {
        return a.a(str);
    }

    public static int a(String str, byte[] bArr, int i, int i2) {
        return a.a(str, bArr, i, i2);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends c {
        @Override // ads_mobile_sdk.hx3.c
        public int a(String str, byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            char cCharAt;
            int length = str.length();
            int i5 = i + i2;
            int i6 = 0;
            while (i6 < length && (i4 = i6 + i) < i5 && (cCharAt = str.charAt(i6)) < '\u0080') {
                bArr[i4] = (byte) cCharAt;
                i6++;
            }
            if (i6 == length) {
                return i + length;
            }
            int i7 = i + i6;
            while (i6 < length) {
                char cCharAt2 = str.charAt(i6);
                if (cCharAt2 < '\u0080' && i7 < i5) {
                    bArr[i7] = (byte) cCharAt2;
                    i7++;
                } else if (cCharAt2 < '\u0800' && i7 <= i5 - 2) {
                    int i8 = i7 + 1;
                    bArr[i7] = (byte) ((cCharAt2 >>> 6) | 960);
                    i7 += 2;
                    bArr[i8] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= '\ud800' && '\udfff' >= cCharAt2) || i7 > i5 - 3) {
                        if (i7 > i5 - 4) {
                            if ('\ud800' > cCharAt2 || cCharAt2 > '\udfff' || ((i3 = i6 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i3)))) {
                                throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                            }
                            return b(str, bArr, i, i2);
                        }
                        i6++;
                        if (i6 != str.length()) {
                            char cCharAt3 = str.charAt(i6);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i7] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i9 = i7 + 3;
                                bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i7 += 4;
                                bArr[i9] = (byte) ((codePoint & 63) | 128);
                            }
                        }
                        return b(str, bArr, i, i2);
                    }
                    bArr[i7] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i10 = i7 + 2;
                    bArr[i7 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i7 += 3;
                    bArr[i10] = (byte) ((cCharAt2 & '?') | 128);
                }
                i6++;
            }
            return i7;
        }

        @Override // ads_mobile_sdk.hx3.c
        public String a(byte[] bArr, int i, int i2) throws np1 {
            if ((i | i2 | ((bArr.length - i) - i2)) >= 0) {
                int i3 = i + i2;
                char[] cArr = new char[i2];
                int i4 = 0;
                while (i < i3) {
                    byte b = bArr[i];
                    if (!a.o(b)) {
                        break;
                    }
                    i++;
                    a.l(b, cArr, i4);
                    i4++;
                }
                int i5 = i4;
                while (i < i3) {
                    int i6 = i + 1;
                    byte b2 = bArr[i];
                    if (a.o(b2)) {
                        a.l(b2, cArr, i5);
                        i5++;
                        i = i6;
                        while (i < i3) {
                            byte b3 = bArr[i];
                            if (!a.o(b3)) {
                                break;
                            }
                            i++;
                            a.l(b3, cArr, i5);
                            i5++;
                        }
                    } else if (a.q(b2)) {
                        if (i6 < i3) {
                            i += 2;
                            a.k(b2, bArr[i6], cArr, i5);
                            i5++;
                        } else {
                            throw np1.d();
                        }
                    } else if (a.p(b2)) {
                        if (i6 < i3 - 1) {
                            int i7 = i + 2;
                            i += 3;
                            a.j(b2, bArr[i6], bArr[i7], cArr, i5);
                            i5++;
                        } else {
                            throw np1.d();
                        }
                    } else if (i6 < i3 - 2) {
                        byte b4 = bArr[i6];
                        int i8 = i + 3;
                        byte b5 = bArr[i + 2];
                        i += 4;
                        a.i(b2, b4, b5, bArr[i8], cArr, i5);
                        i5 += 2;
                    } else {
                        throw np1.d();
                    }
                }
                return new String(cArr, 0, i5);
            }
            defpackage.kr3.a("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)});
            return null;
        }

        @Override // ads_mobile_sdk.hx3.c
        public boolean a() {
            return false;
        }
    }
}
