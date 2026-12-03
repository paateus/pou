package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.XChaCha20Poly1305Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.mw0;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class XChaCha20Poly1305Key extends AeadKey {
    public final XChaCha20Poly1305Parameters a;
    public final SecretBytes b;
    public final Bytes c;
    public final Integer d;

    public XChaCha20Poly1305Key(XChaCha20Poly1305Parameters xChaCha20Poly1305Parameters, SecretBytes secretBytes, Bytes bytes, Integer num) {
        this.a = xChaCha20Poly1305Parameters;
        this.b = secretBytes;
        this.c = bytes;
        this.d = num;
    }

    public static XChaCha20Poly1305Key e(XChaCha20Poly1305Parameters.Variant variant, SecretBytes secretBytes, Integer num) throws GeneralSecurityException {
        XChaCha20Poly1305Parameters.Variant variant2 = XChaCha20Poly1305Parameters.Variant.d;
        if (variant != variant2 && num == null) {
            mw0.a("For given Variant ", variant, " the value of idRequirement must be non-null");
            return null;
        }
        if (variant == variant2 && num != null) {
            av3.a("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (secretBytes.c() == 32) {
            XChaCha20Poly1305Parameters xChaCha20Poly1305ParametersC = XChaCha20Poly1305Parameters.c(variant);
            return new XChaCha20Poly1305Key(xChaCha20Poly1305ParametersC, secretBytes, g(xChaCha20Poly1305ParametersC, num), num);
        }
        throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + secretBytes.c());
    }

    public static Bytes g(XChaCha20Poly1305Parameters xChaCha20Poly1305Parameters, Integer num) {
        if (xChaCha20Poly1305Parameters.d() == XChaCha20Poly1305Parameters.Variant.d) {
            return OutputPrefixUtil.a;
        }
        if (xChaCha20Poly1305Parameters.d() == XChaCha20Poly1305Parameters.Variant.c) {
            return OutputPrefixUtil.a(num.intValue());
        }
        if (xChaCha20Poly1305Parameters.d() == XChaCha20Poly1305Parameters.Variant.b) {
            return OutputPrefixUtil.b(num.intValue());
        }
        i42.a("Unknown Variant: ", xChaCha20Poly1305Parameters.d());
        return null;
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.d;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.c;
    }

    public SecretBytes f() {
        return this.b;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public XChaCha20Poly1305Parameters b() {
        return this.a;
    }
}
