package com.google.crypto.tink.subtle;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Mac;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.AesCmacParameters;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.mac.HmacParameters;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.Prf;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public class PrfMac implements Mac {
    public static final byte[] e = {0};
    public final Prf a;
    public final int b;
    public final byte[] c;
    public final byte[] d;

    public PrfMac(HmacKey hmacKey) {
        this.a = new PrfHmacJce("HMAC" + hmacKey.b().d(), new SecretKeySpec(hmacKey.f().d(InsecureSecretKeyAccess.a()), "HMAC"));
        this.b = hmacKey.b().c();
        this.c = hmacKey.c().d();
        if (!hmacKey.b().g().equals(HmacParameters.Variant.d)) {
            this.d = new byte[0];
        } else {
            byte[] bArr = e;
            this.d = Arrays.copyOf(bArr, bArr.length);
        }
    }

    public static Mac c(AesCmacKey aesCmacKey) {
        return new PrfMac(aesCmacKey);
    }

    public static Mac d(HmacKey hmacKey) {
        return new PrfMac(hmacKey);
    }

    public static Prf e(AesCmacKey aesCmacKey) {
        return PrfAesCmac.b(AesCmacPrfKey.d(AesCmacPrfParameters.b(aesCmacKey.b().d()), aesCmacKey.f()));
    }

    @Override // com.google.crypto.tink.Mac
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (Bytes.b(b(bArr2), bArr)) {
            return;
        }
        av3.a("invalid MAC");
    }

    @Override // com.google.crypto.tink.Mac
    public byte[] b(byte[] bArr) {
        byte[] bArr2 = this.d;
        int length = bArr2.length;
        byte[] bArr3 = this.c;
        return length > 0 ? Bytes.a(bArr3, this.a.a(Bytes.a(bArr, bArr2), this.b)) : Bytes.a(bArr3, this.a.a(bArr, this.b));
    }

    public PrfMac(AesCmacKey aesCmacKey) {
        this.a = e(aesCmacKey);
        this.b = aesCmacKey.b().c();
        this.c = aesCmacKey.c().d();
        if (aesCmacKey.b().f().equals(AesCmacParameters.Variant.d)) {
            byte[] bArr = e;
            this.d = Arrays.copyOf(bArr, bArr.length);
        } else {
            this.d = new byte[0];
        }
    }

    public PrfMac(Prf prf, int i) throws InvalidAlgorithmParameterException {
        this.a = prf;
        this.b = i;
        this.c = new byte[0];
        this.d = new byte[0];
        if (i >= 10) {
            prf.a(new byte[0], i);
            return;
        }
        throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
    }
}
