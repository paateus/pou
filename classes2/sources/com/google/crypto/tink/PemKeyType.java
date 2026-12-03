package com.google.crypto.tink;

import com.google.crypto.tink.subtle.Base64;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.Enums;
import com.google.protobuf.CodedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PemKeyType {
    public static final PemKeyType e;
    public static final PemKeyType f;
    public static final PemKeyType g;
    public static final PemKeyType h;
    public static final PemKeyType i;
    public static final PemKeyType j;
    public static final PemKeyType k;
    public static final PemKeyType l;
    public static final PemKeyType m;
    public static final PemKeyType n;
    public static final PemKeyType o;
    public static final /* synthetic */ PemKeyType[] p;
    public final String a;
    public final String b;
    public final int c;
    public final Enums.HashType d;

    static {
        Enums.HashType hashType = Enums.HashType.SHA256;
        e = new PemKeyType("RSA_PSS_2048_SHA256", 0, "RSA", "RSASSA-PSS", 2048, hashType);
        f = new PemKeyType("RSA_PSS_3072_SHA256", 1, "RSA", "RSASSA-PSS", 3072, hashType);
        g = new PemKeyType("RSA_PSS_4096_SHA256", 2, "RSA", "RSASSA-PSS", CodedOutputStream.DEFAULT_BUFFER_SIZE, hashType);
        Enums.HashType hashType2 = Enums.HashType.SHA512;
        h = new PemKeyType("RSA_PSS_4096_SHA512", 3, "RSA", "RSASSA-PSS", CodedOutputStream.DEFAULT_BUFFER_SIZE, hashType2);
        i = new PemKeyType("RSA_SIGN_PKCS1_2048_SHA256", 4, "RSA", "RSASSA-PKCS1-v1_5", 2048, hashType);
        j = new PemKeyType("RSA_SIGN_PKCS1_3072_SHA256", 5, "RSA", "RSASSA-PKCS1-v1_5", 3072, hashType);
        k = new PemKeyType("RSA_SIGN_PKCS1_4096_SHA256", 6, "RSA", "RSASSA-PKCS1-v1_5", CodedOutputStream.DEFAULT_BUFFER_SIZE, hashType);
        l = new PemKeyType("RSA_SIGN_PKCS1_4096_SHA512", 7, "RSA", "RSASSA-PKCS1-v1_5", CodedOutputStream.DEFAULT_BUFFER_SIZE, hashType2);
        m = new PemKeyType("ECDSA_P256_SHA256", 8, "EC", "ECDSA", 256, hashType);
        n = new PemKeyType("ECDSA_P384_SHA384", 9, "EC", "ECDSA", 384, Enums.HashType.SHA384);
        o = new PemKeyType("ECDSA_P521_SHA512", 10, "EC", "ECDSA", 521, hashType2);
        p = d();
    }

    public PemKeyType(String str, int i2, String str2, String str3, int i3, Enums.HashType hashType) {
        this.a = str2;
        this.b = str3;
        this.c = i3;
        this.d = hashType;
    }

    public static /* synthetic */ PemKeyType[] d() {
        return new PemKeyType[]{e, f, g, h, i, j, k, l, m, n, o};
    }

    public static PemKeyType valueOf(String str) {
        return (PemKeyType) Enum.valueOf(PemKeyType.class, str);
    }

    public static PemKeyType[] values() {
        return (PemKeyType[]) p.clone();
    }

    public final java.security.Key e(byte[] bArr) {
        return j(((KeyFactory) EngineFactory.h.a(this.a)).generatePrivate(new PKCS8EncodedKeySpec(bArr)));
    }

    public final java.security.Key f(byte[] bArr) {
        return j(((KeyFactory) EngineFactory.h.a(this.a)).generatePublic(new X509EncodedKeySpec(bArr)));
    }

    public java.security.Key i(BufferedReader bufferedReader) throws IOException {
        String strSubstring;
        int iIndexOf;
        byte[] bArrB;
        String line = bufferedReader.readLine();
        while (line != null && !line.startsWith("-----BEGIN ")) {
            line = bufferedReader.readLine();
        }
        if (line == null || (iIndexOf = (strSubstring = line.trim().substring(11)).indexOf("-----")) < 0) {
            return null;
        }
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        String str = "-----END " + strSubstring2 + "-----";
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line2 = bufferedReader.readLine();
            if (line2 != null) {
                if (line2.indexOf(":") <= 0) {
                    if (!line2.contains(str)) {
                        sb.append(line2);
                    }
                }
            }
            try {
                bArrB = Base64.b(sb.toString(), 0);
            } catch (IllegalArgumentException | GeneralSecurityException unused) {
            }
            if (strSubstring2.contains("PUBLIC KEY")) {
                return f(bArrB);
            }
            if (strSubstring2.contains("PRIVATE KEY")) {
                return e(bArrB);
            }
            return null;
        }
    }

    public final java.security.Key j(java.security.Key key) throws GeneralSecurityException {
        if (this.a.equals("RSA")) {
            int iBitLength = ((RSAKey) key).getModulus().bitLength();
            if (iBitLength != this.c) {
                throw new GeneralSecurityException(String.format("invalid RSA key size, want %d got %d", Integer.valueOf(this.c), Integer.valueOf(iBitLength)));
            }
        } else {
            ECParameterSpec params = ((ECKey) key).getParams();
            if (!EllipticCurves.p(params)) {
                throw new GeneralSecurityException("unsupport EC spec: " + params.toString());
            }
            int iE = EllipticCurves.e(params.getCurve());
            if (iE != this.c) {
                throw new GeneralSecurityException(String.format("invalid EC key size, want %d got %d", Integer.valueOf(this.c), Integer.valueOf(iE)));
            }
        }
        return key;
    }
}
