package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Ed25519;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PublicKey;
import com.google.crypto.tink.signature.internal.Ed25519VerifyJce;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class Ed25519Verify implements PublicKeyVerify {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public final com.google.crypto.tink.util.Bytes a;
    public final byte[] b;
    public final byte[] c;

    public Ed25519Verify(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (!d.e()) {
            jr3.a(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
            throw null;
        }
        if (bArr.length != 32) {
            u44.a("Given public key's length is not %s.", new Object[]{32});
            throw null;
        }
        this.a = com.google.crypto.tink.util.Bytes.a(bArr);
        this.b = bArr2;
        this.c = bArr3;
        Ed25519.l();
    }

    public static PublicKeyVerify b(Ed25519PublicKey ed25519PublicKey) throws GeneralSecurityException {
        if (d.e()) {
            try {
                return Ed25519VerifyJce.c(ed25519PublicKey);
            } catch (GeneralSecurityException unused) {
                return new Ed25519Verify(ed25519PublicKey.h().d(), ed25519PublicKey.c().d(), ed25519PublicKey.b().c().equals(Ed25519Parameters.Variant.d) ? new byte[]{0} : new byte[0]);
            }
        }
        av3.a("Can not use Ed25519 in FIPS-mode.");
        return null;
    }

    private void c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length != 64) {
            throw new GeneralSecurityException(String.format("The length of the signature is not %s.", 64));
        }
        if (Ed25519.A(bArr2, bArr, this.a.d())) {
            return;
        }
        av3.a("Signature check failed.");
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.b;
        if (bArr3.length == 0 && this.c.length == 0) {
            c(bArr, bArr2);
            return;
        }
        if (!Util.e(bArr3, bArr)) {
            av3.a("Invalid signature (output prefix mismatch)");
            return;
        }
        byte[] bArr4 = this.c;
        if (bArr4.length != 0) {
            bArr2 = Bytes.a(bArr2, bArr4);
        }
        c(Arrays.copyOfRange(bArr, this.b.length, bArr.length), bArr2);
    }
}
