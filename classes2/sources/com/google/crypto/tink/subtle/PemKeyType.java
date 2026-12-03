package com.google.crypto.tink.subtle;

import com.google.crypto.tink.subtle.Enums;
import com.google.protobuf.CodedOutputStream;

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
@Deprecated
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
}
