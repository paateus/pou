package com.google.crypto.tink.subtle;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Ed25519;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PrivateKey;
import com.google.crypto.tink.signature.internal.Ed25519SignJce;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Ed25519Sign implements PublicKeySign {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public final byte[] a;
    public final byte[] b;
    public final byte[] c;
    public final byte[] d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class KeyPair {
        public final byte[] a;
        public final byte[] b;

        public KeyPair(byte[] bArr, byte[] bArr2) {
            this.a = bArr;
            this.b = bArr2;
        }

        public static KeyPair c() {
            return d(Random.a(32));
        }

        public static KeyPair d(byte[] bArr) {
            if (bArr.length == 32) {
                return new KeyPair(Ed25519.v(Ed25519.j(bArr)), bArr);
            }
            u44.a("Given secret seed length is not %s", new Object[]{32});
            return null;
        }

        public byte[] a() {
            byte[] bArr = this.b;
            return Arrays.copyOf(bArr, bArr.length);
        }

        public byte[] b() {
            byte[] bArr = this.a;
            return Arrays.copyOf(bArr, bArr.length);
        }
    }

    public Ed25519Sign(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!e.e()) {
            av3.a("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            u44.a("Given private key's length is not %s", new Object[]{32});
            throw null;
        }
        byte[] bArrJ = Ed25519.j(bArr);
        this.a = bArrJ;
        this.b = Ed25519.v(bArrJ);
        this.c = bArr2;
        this.d = bArr3;
    }

    public static PublicKeySign b(Ed25519PrivateKey ed25519PrivateKey) throws GeneralSecurityException {
        if (e.e()) {
            try {
                return Ed25519SignJce.c(ed25519PrivateKey);
            } catch (GeneralSecurityException unused) {
                return new Ed25519Sign(ed25519PrivateKey.h().d(InsecureSecretKeyAccess.a()), ed25519PrivateKey.c().d(), ed25519PrivateKey.b().c().equals(Ed25519Parameters.Variant.d) ? new byte[]{0} : new byte[0]);
            }
        }
        av3.a("Can not use Ed25519 in FIPS-mode.");
        return null;
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] bArr) {
        byte[] bArr2 = this.d;
        byte[] bArrC = bArr2.length == 0 ? c(bArr) : c(Bytes.a(bArr, bArr2));
        byte[] bArr3 = this.c;
        return bArr3.length == 0 ? bArrC : Bytes.a(bArr3, bArrC);
    }

    public final byte[] c(byte[] bArr) {
        return Ed25519.x(bArr, this.b, this.a);
    }
}
