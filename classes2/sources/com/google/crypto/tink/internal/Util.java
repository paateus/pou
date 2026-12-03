package com.google.crypto.tink.internal;

import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Util {
    public static final Charset a = Charset.forName("UTF-8");

    private Util() {
    }

    public static final byte a(char c) throws GeneralSecurityException {
        if (c >= '!' && c <= '~') {
            return (byte) c;
        }
        throw new GeneralSecurityException("Not a printable ASCII character: " + c);
    }

    public static final Bytes b(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            bArr[i] = a(str.charAt(i));
        }
        return Bytes.a(bArr);
    }

    public static Integer c() {
        if (d()) {
            return BuildDispatchedCode.a();
        }
        return null;
    }

    public static boolean d() {
        return Objects.equals(System.getProperty("java.vendor"), "The Android Project");
    }

    public static boolean e(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr2[i] != bArr[i]) {
                return false;
            }
        }
        return true;
    }

    public static int f() {
        int i = 0;
        while (i == 0) {
            byte[] bArrD = Random.d(4);
            i = (bArrD[3] & 255) | ((bArrD[0] & 255) << 24) | ((bArrD[1] & 255) << 16) | ((bArrD[2] & 255) << 8);
        }
        return i;
    }

    public static SecretBytes g(InputStream inputStream, int i, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException, IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            try {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 == -1) {
                    throw new GeneralSecurityException("Not enough pseudorandomness provided");
                }
                i2 += i3;
            } catch (IOException unused) {
                av3.a("Reading pseudorandomness failed");
                return null;
            }
        }
        return SecretBytes.a(bArr, secretKeyAccess);
    }

    public static final byte h(char c) {
        if (c >= '!' && c <= '~') {
            return (byte) c;
        }
        throw new TinkBugException("Not a printable ASCII character: " + c);
    }

    public static final Bytes i(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            bArr[i] = h(str.charAt(i));
        }
        return Bytes.a(bArr);
    }
}
