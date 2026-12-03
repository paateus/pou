package com.google.protobuf;

import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class Utf8 {
    public static final Processor a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class DecodeUtil {
        private DecodeUtil() {
        }

        public static void h(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (m(b2) || (((b << 28) + (b2 + 112)) >> 30) != 0 || m(b3) || m(b4)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            int iR = ((b & 7) << 18) | (r(b2) << 12) | (r(b3) << 6) | r(b4);
            cArr[i] = l(iR);
            cArr[i + 1] = q(iR);
        }

        public static void i(byte b, char[] cArr, int i) {
            cArr[i] = (char) b;
        }

        public static void j(byte b, byte b2, byte b3, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (m(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || m(b3)))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i] = (char) (((b & 15) << 12) | (r(b2) << 6) | r(b3));
        }

        public static void k(byte b, byte b2, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (b < -62 || m(b2)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i] = (char) (((b & 31) << 6) | r(b2));
        }

        public static char l(int i) {
            return (char) ((i >>> 10) + 55232);
        }

        public static boolean m(byte b) {
            return b > -65;
        }

        public static boolean n(byte b) {
            return b >= 0;
        }

        public static boolean o(byte b) {
            return b < -16;
        }

        public static boolean p(byte b) {
            return b < -32;
        }

        public static char q(int i) {
            return (char) ((i & 1023) + 56320);
        }

        public static int r(byte b) {
            return b & 63;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class Processor {
        public static int m(ByteBuffer byteBuffer, int i, int i2) {
            int iM = i + Utf8.m(byteBuffer, i, i2);
            while (iM < i2) {
                int i3 = iM + 1;
                byte b = byteBuffer.get(iM);
                if (b >= 0) {
                    iM = i3;
                } else if (b < -32) {
                    if (i3 >= i2) {
                        return b;
                    }
                    if (b < -62 || byteBuffer.get(i3) > -65) {
                        return -1;
                    }
                    iM += 2;
                } else {
                    if (b >= -16) {
                        if (i3 >= i2 - 2) {
                            return Utf8.q(byteBuffer, b, i3, i2 - i3);
                        }
                        int i4 = iM + 2;
                        byte b2 = byteBuffer.get(i3);
                        if (b2 <= -65 && (((b << 28) + (b2 + 112)) >> 30) == 0) {
                            int i5 = iM + 3;
                            if (byteBuffer.get(i4) <= -65) {
                                iM += 4;
                                if (byteBuffer.get(i5) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i3 >= i2 - 1) {
                        return Utf8.q(byteBuffer, b, i3, i2 - i3);
                    }
                    int i6 = iM + 2;
                    byte b3 = byteBuffer.get(i3);
                    if (b3 > -65 || ((b == -32 && b3 < -96) || ((b == -19 && b3 >= -96) || byteBuffer.get(i6) > -65))) {
                        return -1;
                    }
                    iM += 3;
                }
            }
            return 0;
        }

        public final String a(ByteBuffer byteBuffer, int i, int i2) {
            if (byteBuffer.hasArray()) {
                return b(byteBuffer.array(), byteBuffer.arrayOffset() + i, i2);
            }
            return byteBuffer.isDirect() ? d(byteBuffer, i, i2) : c(byteBuffer, i, i2);
        }

        public abstract String b(byte[] bArr, int i, int i2);

        public final String c(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                kr3.a("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)});
                return null;
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = byteBuffer.get(i);
                if (!DecodeUtil.n(b)) {
                    break;
                }
                i++;
                DecodeUtil.i(b, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = byteBuffer.get(i);
                if (DecodeUtil.n(b2)) {
                    int i7 = i5 + 1;
                    DecodeUtil.i(b2, cArr, i5);
                    int i8 = i6;
                    while (i8 < i3) {
                        byte b3 = byteBuffer.get(i8);
                        if (!DecodeUtil.n(b3)) {
                            break;
                        }
                        i8++;
                        DecodeUtil.i(b3, cArr, i7);
                        i7++;
                    }
                    i5 = i7;
                    i = i8;
                } else if (DecodeUtil.p(b2)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i += 2;
                    DecodeUtil.k(b2, byteBuffer.get(i6), cArr, i5);
                    i5++;
                } else if (DecodeUtil.o(b2)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i9 = i + 2;
                    i += 3;
                    DecodeUtil.j(b2, byteBuffer.get(i6), byteBuffer.get(i9), cArr, i5);
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b4 = byteBuffer.get(i6);
                    int i10 = i + 3;
                    byte b5 = byteBuffer.get(i + 2);
                    i += 4;
                    DecodeUtil.h(b2, b4, b5, byteBuffer.get(i10), cArr, i5);
                    i5 += 2;
                }
            }
            return new String(cArr, 0, i5);
        }

        public abstract String d(ByteBuffer byteBuffer, int i, int i2);

        public abstract int e(CharSequence charSequence, byte[] bArr, int i, int i2);

        public final void f(CharSequence charSequence, ByteBuffer byteBuffer) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                Java8Compatibility.d(byteBuffer, Utf8.i(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
            } else if (byteBuffer.isDirect()) {
                h(charSequence, byteBuffer);
            } else {
                g(charSequence, byteBuffer);
            }
        }

        public final void g(CharSequence charSequence, ByteBuffer byteBuffer) {
            int i;
            int length = charSequence.length();
            int iPosition = byteBuffer.position();
            int i2 = 0;
            while (i2 < length) {
                try {
                    char cCharAt = charSequence.charAt(i2);
                    if (cCharAt >= '\u0080') {
                        break;
                    }
                    byteBuffer.put(iPosition + i2, (byte) cCharAt);
                    i2++;
                } catch (IndexOutOfBoundsException unused) {
                    e23.a(charSequence.charAt(i2), byteBuffer.position() + Math.max(i2, (iPosition - byteBuffer.position()) + 1));
                    return;
                }
            }
            if (i2 == length) {
                Java8Compatibility.d(byteBuffer, iPosition + i2);
                return;
            }
            iPosition += i2;
            while (i2 < length) {
                char cCharAt2 = charSequence.charAt(i2);
                if (cCharAt2 < '\u0080') {
                    byteBuffer.put(iPosition, (byte) cCharAt2);
                } else if (cCharAt2 < '\u0800') {
                    int i3 = iPosition + 1;
                    try {
                        byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | 192));
                        byteBuffer.put(i3, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                        iPosition = i3;
                    } catch (IndexOutOfBoundsException unused2) {
                        iPosition = i3;
                        e23.a(charSequence.charAt(i2), byteBuffer.position() + Math.max(i2, (iPosition - byteBuffer.position()) + 1));
                        return;
                    }
                } else {
                    if (cCharAt2 >= '\ud800' && '\udfff' >= cCharAt2) {
                        int i4 = i2 + 1;
                        if (i4 != length) {
                            try {
                                char cCharAt3 = charSequence.charAt(i4);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i5 = iPosition + 1;
                                    try {
                                        byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | 240));
                                        i = iPosition + 2;
                                    } catch (IndexOutOfBoundsException unused3) {
                                        iPosition = i5;
                                        i2 = i4;
                                        e23.a(charSequence.charAt(i2), byteBuffer.position() + Math.max(i2, (iPosition - byteBuffer.position()) + 1));
                                        return;
                                    }
                                    try {
                                        byteBuffer.put(i5, (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                        iPosition += 3;
                                        byteBuffer.put(i, (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                        byteBuffer.put(iPosition, (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                        i2 = i4;
                                    } catch (IndexOutOfBoundsException unused4) {
                                        i2 = i4;
                                        iPosition = i;
                                        e23.a(charSequence.charAt(i2), byteBuffer.position() + Math.max(i2, (iPosition - byteBuffer.position()) + 1));
                                        return;
                                    }
                                } else {
                                    i2 = i4;
                                }
                            } catch (IndexOutOfBoundsException unused5) {
                            }
                        }
                        throw new UnpairedSurrogateException(i2, length);
                    }
                    int i6 = iPosition + 1;
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE));
                    iPosition += 2;
                    byteBuffer.put(i6, (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                }
                i2++;
                iPosition++;
            }
            Java8Compatibility.d(byteBuffer, iPosition);
        }

        public abstract void h(CharSequence charSequence, ByteBuffer byteBuffer);

        public final boolean i(ByteBuffer byteBuffer, int i, int i2) {
            return k(0, byteBuffer, i, i2) == 0;
        }

        public final boolean j(byte[] bArr, int i, int i2) {
            return l(0, bArr, i, i2) == 0;
        }

        public final int k(int i, ByteBuffer byteBuffer, int i2, int i3) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? o(i, byteBuffer, i2, i3) : n(i, byteBuffer, i2, i3);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return l(i, byteBuffer.array(), i2 + iArrayOffset, iArrayOffset + i3);
        }

        public abstract int l(int i, byte[] bArr, int i2, int i3);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r7.get(r8) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r7.get(r8) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r7.get(r6) > (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int n(int i, ByteBuffer byteBuffer, int i2, int i3) {
            byte b;
            int i4;
            int i5;
            if (i != 0) {
                if (i2 >= i3) {
                    return i;
                }
                byte b2 = (byte) i;
                if (b2 < -32) {
                    if (b2 >= -62) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                if (b2 < -16) {
                    byte b3 = (byte) (~(i >> 8));
                    if (b3 == 0) {
                        int i6 = i2 + 1;
                        byte b4 = byteBuffer.get(i2);
                        if (i6 >= i3) {
                            return Utf8.o(b2, b4);
                        }
                        i2 = i6;
                        b3 = b4;
                    }
                    if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                byte b5 = (byte) (~(i >> 8));
                if (b5 == 0) {
                    i4 = i2 + 1;
                    b5 = byteBuffer.get(i2);
                    if (i4 >= i3) {
                        return Utf8.o(b2, b5);
                    }
                    b = 0;
                } else {
                    b = (byte) (i >> 16);
                    i4 = i2;
                }
                if (b == 0) {
                    int i7 = i4 + 1;
                    byte b6 = byteBuffer.get(i4);
                    if (i7 >= i3) {
                        return Utf8.p(b2, b5, b6);
                    }
                    b = b6;
                    i4 = i7;
                }
                if (b5 <= -65 && (((b2 << 28) + (b5 + 112)) >> 30) == 0 && b <= -65) {
                    i2 = i4 + 1;
                }
                return -1;
                i2 = i5;
            }
            return m(byteBuffer, i2, i3);
        }

        public abstract int o(int i, ByteBuffer byteBuffer, int i2, int i3);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SafeProcessor extends Processor {
        public static int p(byte[] bArr, int i, int i2) {
            while (i < i2 && bArr[i] >= 0) {
                i++;
            }
            if (i >= i2) {
                return 0;
            }
            return q(bArr, i, i2);
        }

        public static int q(byte[] bArr, int i, int i2) {
            while (i < i2) {
                int i3 = i + 1;
                byte b = bArr[i];
                if (b < 0) {
                    if (b < -32) {
                        if (i3 >= i2) {
                            return b;
                        }
                        if (b >= -62) {
                            i += 2;
                            if (bArr[i3] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b >= -16) {
                        if (i3 >= i2 - 2) {
                            return Utf8.r(bArr, i3, i2);
                        }
                        int i4 = i + 2;
                        byte b2 = bArr[i3];
                        if (b2 <= -65 && (((b << 28) + (b2 + 112)) >> 30) == 0) {
                            int i5 = i + 3;
                            if (bArr[i4] <= -65) {
                                i += 4;
                                if (bArr[i5] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i3 >= i2 - 1) {
                        return Utf8.r(bArr, i3, i2);
                    }
                    int i6 = i + 2;
                    byte b3 = bArr[i3];
                    if (b3 <= -65 && ((b != -32 || b3 >= -96) && (b != -19 || b3 < -96))) {
                        i += 3;
                        if (bArr[i6] > -65) {
                        }
                    }
                    return -1;
                }
                i = i3;
            }
            return 0;
        }

        @Override // com.google.protobuf.Utf8.Processor
        public String b(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                kr3.a("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)});
                return null;
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = bArr[i];
                if (!DecodeUtil.n(b)) {
                    break;
                }
                i++;
                DecodeUtil.i(b, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = bArr[i];
                if (DecodeUtil.n(b2)) {
                    int i7 = i5 + 1;
                    DecodeUtil.i(b2, cArr, i5);
                    int i8 = i6;
                    while (i8 < i3) {
                        byte b3 = bArr[i8];
                        if (!DecodeUtil.n(b3)) {
                            break;
                        }
                        i8++;
                        DecodeUtil.i(b3, cArr, i7);
                        i7++;
                    }
                    i5 = i7;
                    i = i8;
                } else if (DecodeUtil.p(b2)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i += 2;
                    DecodeUtil.k(b2, bArr[i6], cArr, i5);
                    i5++;
                } else if (DecodeUtil.o(b2)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i9 = i + 2;
                    i += 3;
                    DecodeUtil.j(b2, bArr[i6], bArr[i9], cArr, i5);
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b4 = bArr[i6];
                    int i10 = i + 3;
                    byte b5 = bArr[i + 2];
                    i += 4;
                    DecodeUtil.h(b2, b4, b5, bArr[i10], cArr, i5);
                    i5 += 2;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // com.google.protobuf.Utf8.Processor
        public String d(ByteBuffer byteBuffer, int i, int i2) {
            return c(byteBuffer, i, i2);
        }

        @Override // com.google.protobuf.Utf8.Processor
        public int e(CharSequence charSequence, byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            char cCharAt;
            int length = charSequence.length();
            int i5 = i2 + i;
            int i6 = 0;
            while (i6 < length && (i4 = i6 + i) < i5 && (cCharAt = charSequence.charAt(i6)) < '\u0080') {
                bArr[i4] = (byte) cCharAt;
                i6++;
            }
            if (i6 == length) {
                return i + length;
            }
            int i7 = i + i6;
            while (i6 < length) {
                char cCharAt2 = charSequence.charAt(i6);
                if (cCharAt2 < '\u0080' && i7 < i5) {
                    bArr[i7] = (byte) cCharAt2;
                    i7++;
                } else if (cCharAt2 < '\u0800' && i7 <= i5 - 2) {
                    int i8 = i7 + 1;
                    bArr[i7] = (byte) ((cCharAt2 >>> 6) | 960);
                    i7 += 2;
                    bArr[i8] = (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                } else {
                    if ((cCharAt2 >= '\ud800' && '\udfff' >= cCharAt2) || i7 > i5 - 3) {
                        if (i7 > i5 - 4) {
                            if ('\ud800' <= cCharAt2 && cCharAt2 <= '\udfff' && ((i3 = i6 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                                throw new UnpairedSurrogateException(i6, length);
                            }
                            jd3.a(cCharAt2, i7);
                            return 0;
                        }
                        int i9 = i6 + 1;
                        if (i9 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i9);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i7] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                                int i10 = i7 + 3;
                                bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                                i7 += 4;
                                bArr[i10] = (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                                i6 = i9;
                            } else {
                                i6 = i9;
                            }
                        }
                        throw new UnpairedSurrogateException(i6 - 1, length);
                    }
                    bArr[i7] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i11 = i7 + 2;
                    bArr[i7 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                    i7 += 3;
                    bArr[i11] = (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                }
                i6++;
            }
            return i7;
        }

        @Override // com.google.protobuf.Utf8.Processor
        public void h(CharSequence charSequence, ByteBuffer byteBuffer) {
            g(charSequence, byteBuffer);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r7[r8] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r7[r8] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r7[r6] > (-65)) goto L53;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int l(int i, byte[] bArr, int i2, int i3) {
            byte b;
            int i4;
            int i5;
            if (i != 0) {
                if (i2 >= i3) {
                    return i;
                }
                byte b2 = (byte) i;
                if (b2 < -32) {
                    if (b2 >= -62) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                if (b2 < -16) {
                    byte b3 = (byte) (~(i >> 8));
                    if (b3 == 0) {
                        int i6 = i2 + 1;
                        byte b4 = bArr[i2];
                        if (i6 >= i3) {
                            return Utf8.o(b2, b4);
                        }
                        i2 = i6;
                        b3 = b4;
                    }
                    if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                byte b5 = (byte) (~(i >> 8));
                if (b5 == 0) {
                    i4 = i2 + 1;
                    b5 = bArr[i2];
                    if (i4 >= i3) {
                        return Utf8.o(b2, b5);
                    }
                    b = 0;
                } else {
                    b = (byte) (i >> 16);
                    i4 = i2;
                }
                if (b == 0) {
                    int i7 = i4 + 1;
                    byte b6 = bArr[i4];
                    if (i7 >= i3) {
                        return Utf8.p(b2, b5, b6);
                    }
                    b = b6;
                    i4 = i7;
                }
                if (b5 <= -65 && (((b2 << 28) + (b5 + 112)) >> 30) == 0 && b <= -65) {
                    i2 = i4 + 1;
                }
                return -1;
                i2 = i5;
            }
            return p(bArr, i2, i3);
        }

        @Override // com.google.protobuf.Utf8.Processor
        public int o(int i, ByteBuffer byteBuffer, int i2, int i3) {
            return n(i, byteBuffer, i2, i3);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class UnpairedSurrogateException extends IllegalArgumentException {
        public UnpairedSurrogateException(int i, int i2) {
            super("Unpaired surrogate at index " + i + " of " + i2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UnsafeProcessor extends Processor {
        public static boolean p() {
            return UnsafeUtil.J() && UnsafeUtil.K();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int q(long j, int i) {
            int iS = s(j, i);
            long j2 = j + iS;
            int i2 = i - iS;
            while (true) {
                byte bX = 0;
                while (true) {
                    if (i2 <= 0) {
                        break;
                    }
                    long j3 = j2 + 1;
                    bX = UnsafeUtil.x(j2);
                    if (bX < 0) {
                        j2 = j3;
                        break;
                    }
                    i2--;
                    j2 = j3;
                }
                if (i2 != 0) {
                    int i3 = i2 - 1;
                    if (bX >= -32) {
                        if (bX >= -16) {
                            if (i3 >= 3) {
                                i2 -= 4;
                                long j4 = 1 + j2;
                                byte bX2 = UnsafeUtil.x(j2);
                                if (bX2 <= -65 && (((bX << 28) + (bX2 + 112)) >> 30) == 0) {
                                    long j5 = 2 + j2;
                                    if (UnsafeUtil.x(j4) > -65) {
                                        break;
                                    }
                                    j2 += 3;
                                    if (UnsafeUtil.x(j5) > -65) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                return u(j2, bX, i3);
                            }
                        } else {
                            if (i3 < 2) {
                                return u(j2, bX, i3);
                            }
                            i2 -= 3;
                            long j6 = 1 + j2;
                            byte bX3 = UnsafeUtil.x(j2);
                            if (bX3 > -65 || ((bX == -32 && bX3 < -96) || (bX == -19 && bX3 >= -96))) {
                                break;
                            }
                            j2 += 2;
                            if (UnsafeUtil.x(j6) > -65) {
                                break;
                            }
                        }
                    } else if (i3 != 0) {
                        i2 -= 2;
                        if (bX < -62) {
                            break;
                        }
                        long j7 = 1 + j2;
                        if (UnsafeUtil.x(j2) > -65) {
                            break;
                        }
                        j2 = j7;
                    } else {
                        return bX;
                    }
                } else {
                    return 0;
                }
            }
            return -1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int r(byte[] bArr, long j, int i) {
            int iT = t(bArr, j, i);
            int i2 = i - iT;
            long j2 = j + iT;
            while (true) {
                byte bY = 0;
                while (true) {
                    if (i2 <= 0) {
                        break;
                    }
                    long j3 = j2 + 1;
                    bY = UnsafeUtil.y(bArr, j2);
                    if (bY < 0) {
                        j2 = j3;
                        break;
                    }
                    i2--;
                    j2 = j3;
                }
                if (i2 != 0) {
                    int i3 = i2 - 1;
                    if (bY >= -32) {
                        if (bY >= -16) {
                            if (i3 >= 3) {
                                i2 -= 4;
                                long j4 = 1 + j2;
                                byte bY2 = UnsafeUtil.y(bArr, j2);
                                if (bY2 <= -65 && (((bY << 28) + (bY2 + 112)) >> 30) == 0) {
                                    long j5 = 2 + j2;
                                    if (UnsafeUtil.y(bArr, j4) > -65) {
                                        break;
                                    }
                                    j2 += 3;
                                    if (UnsafeUtil.y(bArr, j5) > -65) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                return v(bArr, bY, j2, i3);
                            }
                        } else {
                            if (i3 < 2) {
                                return v(bArr, bY, j2, i3);
                            }
                            i2 -= 3;
                            long j6 = 1 + j2;
                            byte bY3 = UnsafeUtil.y(bArr, j2);
                            if (bY3 > -65 || ((bY == -32 && bY3 < -96) || (bY == -19 && bY3 >= -96))) {
                                break;
                            }
                            j2 += 2;
                            if (UnsafeUtil.y(bArr, j6) > -65) {
                                break;
                            }
                        }
                    } else if (i3 != 0) {
                        i2 -= 2;
                        if (bY < -62) {
                            break;
                        }
                        long j7 = 1 + j2;
                        if (UnsafeUtil.y(bArr, j2) > -65) {
                            break;
                        }
                        j2 = j7;
                    } else {
                        return bY;
                    }
                } else {
                    return 0;
                }
            }
            return -1;
        }

        public static int s(long j, int i) {
            if (i < 16) {
                return 0;
            }
            int i2 = (int) ((-j) & 7);
            int i3 = i2;
            while (i3 > 0) {
                long j2 = 1 + j;
                if (UnsafeUtil.x(j) < 0) {
                    return i2 - i3;
                }
                i3--;
                j = j2;
            }
            int i4 = i - i2;
            while (i4 >= 8 && (UnsafeUtil.E(j) & (-9187201950435737472L)) == 0) {
                j += 8;
                i4 -= 8;
            }
            return i - i4;
        }

        public static int t(byte[] bArr, long j, int i) {
            int i2 = 0;
            if (i < 16) {
                return 0;
            }
            int i3 = 8 - (((int) j) & 7);
            while (i2 < i3) {
                long j2 = 1 + j;
                if (UnsafeUtil.y(bArr, j) < 0) {
                    return i2;
                }
                i2++;
                j = j2;
            }
            while (true) {
                int i4 = i2 + 8;
                if (i4 > i || (UnsafeUtil.F(bArr, UnsafeUtil.h + j) & (-9187201950435737472L)) != 0) {
                    break;
                }
                j += 8;
                i2 = i4;
            }
            while (i2 < i) {
                long j3 = j + 1;
                if (UnsafeUtil.y(bArr, j) < 0) {
                    return i2;
                }
                i2++;
                j = j3;
            }
            return i;
        }

        public static int u(long j, int i, int i2) {
            if (i2 == 0) {
                return Utf8.n(i);
            }
            if (i2 == 1) {
                return Utf8.o(i, UnsafeUtil.x(j));
            }
            if (i2 == 2) {
                return Utf8.p(i, UnsafeUtil.x(j), UnsafeUtil.x(j + 1));
            }
            cl3.a();
            return 0;
        }

        public static int v(byte[] bArr, int i, long j, int i2) {
            if (i2 == 0) {
                return Utf8.n(i);
            }
            if (i2 == 1) {
                return Utf8.o(i, UnsafeUtil.y(bArr, j));
            }
            if (i2 == 2) {
                return Utf8.p(i, UnsafeUtil.y(bArr, j), UnsafeUtil.y(bArr, j + 1));
            }
            cl3.a();
            return 0;
        }

        @Override // com.google.protobuf.Utf8.Processor
        public String b(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            Charset charset = Internal.UTF_8;
            String str = new String(bArr, i, i2, charset);
            if (str.contains("\ufffd") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            return str;
        }

        @Override // com.google.protobuf.Utf8.Processor
        public String d(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                kr3.a("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)});
                return null;
            }
            long jK = UnsafeUtil.k(byteBuffer) + i;
            long j = i2 + jK;
            char[] cArr = new char[i2];
            int i3 = 0;
            while (jK < j) {
                byte bX = UnsafeUtil.x(jK);
                if (!DecodeUtil.n(bX)) {
                    break;
                }
                jK++;
                DecodeUtil.i(bX, cArr, i3);
                i3++;
            }
            int i4 = i3;
            while (jK < j) {
                long j2 = jK + 1;
                byte bX2 = UnsafeUtil.x(jK);
                if (DecodeUtil.n(bX2)) {
                    int i5 = i4 + 1;
                    DecodeUtil.i(bX2, cArr, i4);
                    long j3 = j2;
                    while (j3 < j) {
                        byte bX3 = UnsafeUtil.x(j3);
                        if (!DecodeUtil.n(bX3)) {
                            break;
                        }
                        j3++;
                        DecodeUtil.i(bX3, cArr, i5);
                        i5++;
                    }
                    i4 = i5;
                    jK = j3;
                } else if (DecodeUtil.p(bX2)) {
                    if (j2 >= j) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    jK += 2;
                    DecodeUtil.k(bX2, UnsafeUtil.x(j2), cArr, i4);
                    i4++;
                } else if (DecodeUtil.o(bX2)) {
                    if (j2 >= j - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    long j4 = 2 + jK;
                    jK += 3;
                    DecodeUtil.j(bX2, UnsafeUtil.x(j2), UnsafeUtil.x(j4), cArr, i4);
                    i4++;
                } else {
                    if (j2 >= j - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte bX4 = UnsafeUtil.x(j2);
                    long j5 = jK + 3;
                    byte bX5 = UnsafeUtil.x(2 + jK);
                    jK += 4;
                    DecodeUtil.h(bX2, bX4, bX5, UnsafeUtil.x(j5), cArr, i4);
                    i4 += 2;
                }
            }
            return new String(cArr, 0, i4);
        }

        @Override // com.google.protobuf.Utf8.Processor
        public int e(CharSequence charSequence, byte[] bArr, int i, int i2) {
            long j;
            long j2;
            int i3;
            char cCharAt;
            long j3 = i;
            long j4 = i2 + j3;
            int length = charSequence.length();
            if (length > i2 || bArr.length - i2 < i) {
                e23.a(charSequence.charAt(length - 1), i + i2);
                return 0;
            }
            int i4 = 0;
            while (true) {
                j = 1;
                if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= '\u0080') {
                    break;
                }
                UnsafeUtil.R(bArr, j3, (byte) cCharAt);
                i4++;
                j3 = 1 + j3;
            }
            if (i4 == length) {
                return (int) j3;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 < '\u0080' && j3 < j4) {
                    UnsafeUtil.R(bArr, j3, (byte) cCharAt2);
                    j2 = j;
                    j3 += j;
                } else if (cCharAt2 >= '\u0800' || j3 > j4 - 2) {
                    j2 = j;
                    if ((cCharAt2 >= '\ud800' && '\udfff' >= cCharAt2) || j3 > j4 - 3) {
                        if (j3 > j4 - 4) {
                            if ('\ud800' <= cCharAt2 && cCharAt2 <= '\udfff' && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                                throw new UnpairedSurrogateException(i4, length);
                            }
                            ki3.a(cCharAt2, j3);
                            return 0;
                        }
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            char cCharAt3 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                UnsafeUtil.R(bArr, j3, (byte) ((codePoint >>> 18) | 240));
                                UnsafeUtil.R(bArr, j3 + j2, (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                long j5 = j3 + 3;
                                UnsafeUtil.R(bArr, 2 + j3, (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                j3 += 4;
                                UnsafeUtil.R(bArr, j5, (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new UnpairedSurrogateException(i4 - 1, length);
                    }
                    UnsafeUtil.R(bArr, j3, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j6 = 2 + j3;
                    UnsafeUtil.R(bArr, j3 + j2, (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    j3 += 3;
                    UnsafeUtil.R(bArr, j6, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                } else {
                    j2 = j;
                    long j7 = j3 + j2;
                    UnsafeUtil.R(bArr, j3, (byte) ((cCharAt2 >>> 6) | 960));
                    j3 += 2;
                    UnsafeUtil.R(bArr, j7, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                }
                i4++;
                j = j2;
            }
            return (int) j3;
        }

        @Override // com.google.protobuf.Utf8.Processor
        public void h(CharSequence charSequence, ByteBuffer byteBuffer) {
            long j;
            long j2;
            long j3;
            int i;
            char cCharAt;
            long jK = UnsafeUtil.k(byteBuffer);
            long jPosition = byteBuffer.position() + jK;
            long jLimit = byteBuffer.limit() + jK;
            int length = charSequence.length();
            if (length > jLimit - jPosition) {
                e23.a(charSequence.charAt(length - 1), byteBuffer.limit());
                return;
            }
            int i2 = 0;
            while (true) {
                j = 1;
                if (i2 >= length || (cCharAt = charSequence.charAt(i2)) >= '\u0080') {
                    break;
                }
                UnsafeUtil.Q(jPosition, (byte) cCharAt);
                i2++;
                jPosition = 1 + jPosition;
            }
            if (i2 == length) {
                Java8Compatibility.d(byteBuffer, (int) (jPosition - jK));
                return;
            }
            while (i2 < length) {
                char cCharAt2 = charSequence.charAt(i2);
                if (cCharAt2 < '\u0080' && jPosition < jLimit) {
                    UnsafeUtil.Q(jPosition, (byte) cCharAt2);
                    j3 = jK;
                    j2 = j;
                    jPosition += j;
                } else if (cCharAt2 >= '\u0800' || jPosition > jLimit - 2) {
                    j2 = j;
                    if ((cCharAt2 >= '\ud800' && '\udfff' >= cCharAt2) || jPosition > jLimit - 3) {
                        j3 = jK;
                        if (jPosition > jLimit - 4) {
                            if ('\ud800' <= cCharAt2 && cCharAt2 <= '\udfff' && ((i = i2 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i)))) {
                                throw new UnpairedSurrogateException(i2, length);
                            }
                            ki3.a(cCharAt2, jPosition);
                            return;
                        }
                        int i3 = i2 + 1;
                        if (i3 != length) {
                            char cCharAt3 = charSequence.charAt(i3);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                UnsafeUtil.Q(jPosition, (byte) ((codePoint >>> 18) | 240));
                                UnsafeUtil.Q(jPosition + j2, (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                long j4 = jPosition + 3;
                                UnsafeUtil.Q(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                jPosition += 4;
                                UnsafeUtil.Q(j4, (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                i2 = i3;
                            } else {
                                i2 = i3;
                            }
                        }
                        throw new UnpairedSurrogateException(i2 - 1, length);
                    }
                    UnsafeUtil.Q(jPosition, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j5 = jPosition + 2;
                    j3 = jK;
                    UnsafeUtil.Q(jPosition + j2, (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    jPosition += 3;
                    UnsafeUtil.Q(j5, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                } else {
                    j2 = j;
                    long j6 = jPosition + j2;
                    UnsafeUtil.Q(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                    jPosition += 2;
                    UnsafeUtil.Q(j6, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    j3 = jK;
                }
                i2++;
                j = j2;
                jK = j3;
            }
            Java8Compatibility.d(byteBuffer, (int) (jPosition - jK));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0059, code lost:
        
            if (com.google.protobuf.UnsafeUtil.y(r12, r1) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.protobuf.UnsafeUtil.y(r12, r1) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int l(int i, byte[] bArr, int i2, int i3) {
            long j;
            byte bY = 0;
            if ((i2 | i3 | (bArr.length - i3)) < 0) {
                kr3.a("Array length=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)});
                return 0;
            }
            long j2 = i2;
            long j3 = i3;
            if (i != 0) {
                if (j2 >= j3) {
                    return i;
                }
                byte b = (byte) i;
                if (b < -32) {
                    if (b >= -62) {
                        long j4 = 1 + j2;
                        if (UnsafeUtil.y(bArr, j2) <= -65) {
                            j2 = j4;
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    byte bY2 = (byte) (~(i >> 8));
                    if (bY2 == 0) {
                        long j5 = j2 + 1;
                        bY2 = UnsafeUtil.y(bArr, j2);
                        if (j5 >= j3) {
                            return Utf8.o(b, bY2);
                        }
                        j2 = j5;
                    }
                    if (bY2 <= -65 && ((b != -32 || bY2 >= -96) && (b != -19 || bY2 < -96))) {
                        j = j2 + 1;
                    }
                    return -1;
                }
                byte bY3 = (byte) (~(i >> 8));
                if (bY3 == 0) {
                    long j6 = j2 + 1;
                    bY3 = UnsafeUtil.y(bArr, j2);
                    if (j6 >= j3) {
                        return Utf8.o(b, bY3);
                    }
                    j2 = j6;
                } else {
                    bY = (byte) (i >> 16);
                }
                if (bY == 0) {
                    long j7 = j2 + 1;
                    bY = UnsafeUtil.y(bArr, j2);
                    if (j7 >= j3) {
                        return Utf8.p(b, bY3, bY);
                    }
                    j2 = j7;
                }
                if (bY3 <= -65 && (((b << 28) + (bY3 + 112)) >> 30) == 0 && bY <= -65) {
                    j = j2 + 1;
                }
                return -1;
                j2 = j;
            }
            return r(bArr, j2, (int) (j3 - j2));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
        
            if (com.google.protobuf.UnsafeUtil.x(r1) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00a8, code lost:
        
            if (com.google.protobuf.UnsafeUtil.x(r1) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int o(int i, ByteBuffer byteBuffer, int i2, int i3) {
            long j;
            byte bX = 0;
            if ((i2 | i3 | (byteBuffer.limit() - i3)) < 0) {
                kr3.a("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)});
                return 0;
            }
            long jK = UnsafeUtil.k(byteBuffer) + i2;
            long j2 = (i3 - i2) + jK;
            if (i != 0) {
                if (jK >= j2) {
                    return i;
                }
                byte b = (byte) i;
                if (b < -32) {
                    if (b >= -62) {
                        long j3 = 1 + jK;
                        if (UnsafeUtil.x(jK) <= -65) {
                            jK = j3;
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    byte bX2 = (byte) (~(i >> 8));
                    if (bX2 == 0) {
                        long j4 = jK + 1;
                        bX2 = UnsafeUtil.x(jK);
                        if (j4 >= j2) {
                            return Utf8.o(b, bX2);
                        }
                        jK = j4;
                    }
                    if (bX2 <= -65 && ((b != -32 || bX2 >= -96) && (b != -19 || bX2 < -96))) {
                        j = jK + 1;
                    }
                    return -1;
                }
                byte bX3 = (byte) (~(i >> 8));
                if (bX3 == 0) {
                    long j5 = jK + 1;
                    bX3 = UnsafeUtil.x(jK);
                    if (j5 >= j2) {
                        return Utf8.o(b, bX3);
                    }
                    jK = j5;
                } else {
                    bX = (byte) (i >> 16);
                }
                if (bX == 0) {
                    long j6 = jK + 1;
                    bX = UnsafeUtil.x(jK);
                    if (j6 >= j2) {
                        return Utf8.p(b, bX3, bX);
                    }
                    jK = j6;
                }
                if (bX3 <= -65 && (((b << 28) + (bX3 + 112)) >> 30) == 0 && bX <= -65) {
                    j = jK + 1;
                }
                return -1;
                jK = j;
            }
            return q(jK, (int) (j2 - jK));
        }
    }

    static {
        a = (!UnsafeProcessor.p() || Android.c()) ? new SafeProcessor() : new UnsafeProcessor();
    }

    private Utf8() {
    }

    public static String g(ByteBuffer byteBuffer, int i, int i2) {
        return a.a(byteBuffer, i, i2);
    }

    public static String h(byte[] bArr, int i, int i2) {
        return a.b(bArr, i, i2);
    }

    public static int i(CharSequence charSequence, byte[] bArr, int i, int i2) {
        return a.e(charSequence, bArr, i, i2);
    }

    public static void j(CharSequence charSequence, ByteBuffer byteBuffer) {
        a.f(charSequence, byteBuffer);
    }

    public static int k(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) < '\u0080') {
            i++;
        }
        int iL = length;
        while (true) {
            if (i < length) {
                char cCharAt = charSequence.charAt(i);
                if (cCharAt >= '\u0800') {
                    iL += l(charSequence, i);
                    break;
                }
                iL += ('\u007f' - cCharAt) >>> 31;
                i++;
            } else {
                break;
            }
        }
        if (iL >= length) {
            return iL;
        }
        lr3.a(iL + 4294967296L);
        return 0;
    }

    public static int l(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt < '\u0800') {
                i2 += ('\u007f' - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if ('\ud800' <= cCharAt && cCharAt <= '\udfff') {
                    if (Character.codePointAt(charSequence, i) < 65536) {
                        throw new UnpairedSurrogateException(i, length);
                    }
                    i++;
                }
            }
            i++;
        }
        return i2;
    }

    public static int m(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i2 - 7;
        int i4 = i;
        while (i4 < i3 && (byteBuffer.getLong(i4) & (-9187201950435737472L)) == 0) {
            i4 += 8;
        }
        return i4 - i;
    }

    public static int n(int i) {
        if (i > -12) {
            return -1;
        }
        return i;
    }

    public static int o(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static int p(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    public static int q(ByteBuffer byteBuffer, int i, int i2, int i3) {
        if (i3 == 0) {
            return n(i);
        }
        if (i3 == 1) {
            return o(i, byteBuffer.get(i2));
        }
        if (i3 == 2) {
            return p(i, byteBuffer.get(i2), byteBuffer.get(i2 + 1));
        }
        cl3.a();
        return 0;
    }

    public static int r(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            return n(b);
        }
        if (i3 == 1) {
            return o(b, bArr[i]);
        }
        if (i3 == 2) {
            return p(b, bArr[i], bArr[i + 1]);
        }
        cl3.a();
        return 0;
    }

    public static boolean s(ByteBuffer byteBuffer) {
        return a.i(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    public static boolean t(byte[] bArr) {
        return a.j(bArr, 0, bArr.length);
    }

    public static boolean u(byte[] bArr, int i, int i2) {
        return a.j(bArr, i, i2);
    }

    public static int v(int i, ByteBuffer byteBuffer, int i2, int i3) {
        return a.k(i, byteBuffer, i2, i3);
    }

    public static int w(int i, byte[] bArr, int i2, int i3) {
        return a.l(i, bArr, i2, i3);
    }
}
