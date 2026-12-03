package com.google.crypto.tink.internal;

import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.Hex;
import java.security.InvalidKeyException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Curve25519 {
    public static final byte[][] a = {new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, 65, -72, -82, 22, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, 22, 95, 73, -72, 0}, new byte[]{95, -100, -107, -68, -93, 80, -116, 36, -79, -48, -79, 85, -100, -125, -17, 91, 4, 68, 92, -60, 88, 28, -114, -122, -40, 34, 78, -35, -48, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};

    private Curve25519() {
    }

    public static void a(long[] jArr, long[] jArr2, int i) {
        int i2 = -i;
        for (int i3 = 0; i3 < 10; i3++) {
            long j = jArr[i3];
            jArr[i3] = ((int) j) ^ ((((int) j) ^ ((int) jArr2[i3])) & i2);
        }
    }

    public static void b(long[] jArr, byte[] bArr, byte[] bArr2) {
        long[] jArrC = Field25519.c(f(bArr2));
        long[] jArr2 = new long[19];
        long[] jArr3 = new long[19];
        jArr3[0] = 1;
        long[] jArr4 = new long[19];
        jArr4[0] = 1;
        long[] jArr5 = new long[19];
        long[] jArr6 = new long[19];
        long[] jArr7 = new long[19];
        jArr7[0] = 1;
        long[] jArr8 = new long[19];
        long[] jArr9 = new long[19];
        jArr9[0] = 1;
        System.arraycopy(jArrC, 0, jArr2, 0, 10);
        int i = 0;
        while (i < 32) {
            int i2 = bArr[31 - i] & 255;
            long[] jArr10 = jArr6;
            long[] jArr11 = jArr7;
            long[] jArr12 = jArr2;
            long[] jArr13 = jArr3;
            long[] jArr14 = jArr8;
            long[] jArr15 = jArr9;
            int i3 = 0;
            while (i3 < 8) {
                int i4 = (i2 >> (7 - i3)) & 1;
                e(jArr4, jArr12, i4);
                e(jArr5, jArr13, i4);
                d(jArr14, jArr15, jArr10, jArr11, jArr4, jArr5, jArr12, jArr13, jArrC);
                e(jArr14, jArr10, i4);
                e(jArr15, jArr11, i4);
                i3++;
                long[] jArr16 = jArr4;
                jArr4 = jArr14;
                jArr14 = jArr16;
                long[] jArr17 = jArr5;
                jArr5 = jArr15;
                jArr15 = jArr17;
                long[] jArr18 = jArr12;
                jArr12 = jArr10;
                jArr10 = jArr18;
                long[] jArr19 = jArr13;
                jArr13 = jArr11;
                jArr11 = jArr19;
            }
            i++;
            jArr8 = jArr14;
            jArr9 = jArr15;
            jArr2 = jArr12;
            jArr3 = jArr13;
            jArr6 = jArr10;
            jArr7 = jArr11;
        }
        long[] jArr20 = new long[10];
        Field25519.e(jArr20, jArr5);
        Field25519.f(jArr, jArr4, jArr20);
        if (c(jArrC, jArr, jArr2, jArr3)) {
            return;
        }
        i42.a("Arithmetic error in curve multiplication with the public key: ", Hex.b(bArr2));
    }

    public static boolean c(long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4) {
        long[] jArr5 = new long[10];
        long[] jArr6 = new long[10];
        long[] jArr7 = new long[11];
        long[] jArr8 = new long[11];
        long[] jArr9 = new long[11];
        Field25519.f(jArr5, jArr, jArr2);
        Field25519.q(jArr6, jArr, jArr2);
        long[] jArr10 = new long[10];
        jArr10[0] = 486662;
        Field25519.q(jArr8, jArr6, jArr10);
        Field25519.f(jArr8, jArr8, jArr4);
        Field25519.p(jArr8, jArr3);
        Field25519.f(jArr8, jArr8, jArr5);
        Field25519.f(jArr8, jArr8, jArr3);
        Field25519.k(jArr7, jArr8, 4L);
        Field25519.i(jArr7);
        Field25519.f(jArr8, jArr5, jArr4);
        Field25519.o(jArr8, jArr8, jArr4);
        Field25519.f(jArr9, jArr6, jArr3);
        Field25519.q(jArr8, jArr8, jArr9);
        Field25519.l(jArr8, jArr8);
        return Bytes.b(Field25519.a(jArr7), Field25519.a(jArr8));
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4, long[] jArr5, long[] jArr6, long[] jArr7, long[] jArr8, long[] jArr9) {
        long[] jArrCopyOf = Arrays.copyOf(jArr5, 10);
        long[] jArr10 = new long[19];
        long[] jArr11 = new long[19];
        long[] jArr12 = new long[19];
        long[] jArr13 = new long[19];
        long[] jArr14 = new long[19];
        long[] jArr15 = new long[19];
        long[] jArr16 = new long[19];
        Field25519.p(jArr5, jArr6);
        Field25519.n(jArr6, jArrCopyOf);
        long[] jArrCopyOf2 = Arrays.copyOf(jArr7, 10);
        Field25519.p(jArr7, jArr8);
        Field25519.n(jArr8, jArrCopyOf2);
        Field25519.g(jArr13, jArr7, jArr6);
        Field25519.g(jArr14, jArr5, jArr8);
        Field25519.j(jArr13);
        Field25519.i(jArr13);
        Field25519.j(jArr14);
        Field25519.i(jArr14);
        System.arraycopy(jArr13, 0, jArrCopyOf2, 0, 10);
        Field25519.p(jArr13, jArr14);
        Field25519.n(jArr14, jArrCopyOf2);
        Field25519.l(jArr16, jArr13);
        Field25519.l(jArr15, jArr14);
        Field25519.g(jArr14, jArr15, jArr9);
        Field25519.j(jArr14);
        Field25519.i(jArr14);
        System.arraycopy(jArr16, 0, jArr3, 0, 10);
        System.arraycopy(jArr14, 0, jArr4, 0, 10);
        Field25519.l(jArr11, jArr5);
        Field25519.l(jArr12, jArr6);
        Field25519.g(jArr, jArr11, jArr12);
        Field25519.j(jArr);
        Field25519.i(jArr);
        Field25519.n(jArr12, jArr11);
        Arrays.fill(jArr10, 10, 18, 0L);
        Field25519.k(jArr10, jArr12, 121665L);
        Field25519.i(jArr10);
        Field25519.p(jArr10, jArr11);
        Field25519.g(jArr2, jArr12, jArr10);
        Field25519.j(jArr2);
        Field25519.i(jArr2);
    }

    public static void e(long[] jArr, long[] jArr2, int i) {
        int i2 = -i;
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = (((int) jArr[i3]) ^ ((int) jArr2[i3])) & i2;
            jArr[i3] = ((int) r1) ^ i4;
            jArr2[i3] = ((int) jArr2[i3]) ^ i4;
        }
    }

    public static byte[] f(byte[] bArr) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("Public key length is not 32-byte");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        bArrCopyOf[31] = (byte) (bArrCopyOf[31] & 127);
        int i = 0;
        while (true) {
            byte[][] bArr2 = a;
            if (i >= bArr2.length) {
                return bArrCopyOf;
            }
            if (Bytes.b(bArr2[i], bArrCopyOf)) {
                throw new InvalidKeyException("Banned public key: " + Hex.b(bArr2[i]));
            }
            i++;
        }
    }
}
