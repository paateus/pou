package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.XAesGcmParameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class XAesGcmKey extends AeadKey {
    public final XAesGcmParameters a;
    public final SecretBytes b;
    public final Bytes c;
    public final Integer d;

    public XAesGcmKey(XAesGcmParameters xAesGcmParameters, SecretBytes secretBytes, Bytes bytes, Integer num) {
        this.a = xAesGcmParameters;
        this.b = secretBytes;
        this.c = bytes;
        this.d = num;
    }

    public static XAesGcmKey e(XAesGcmParameters xAesGcmParameters, SecretBytes secretBytes, Integer num) throws GeneralSecurityException {
        XAesGcmParameters.Variant variantD = xAesGcmParameters.d();
        XAesGcmParameters.Variant variant = XAesGcmParameters.Variant.c;
        if (variantD != variant && num == null) {
            throw new GeneralSecurityException("For given Variant " + xAesGcmParameters.d() + " the value of idRequirement must be non-null");
        }
        if (xAesGcmParameters.d() == variant && num != null) {
            av3.a("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (secretBytes.c() == 32) {
            return new XAesGcmKey(xAesGcmParameters, secretBytes, g(xAesGcmParameters, num), num);
        }
        throw new GeneralSecurityException("XAesGcmKey key must be constructed with key of length 32 bytes, not " + secretBytes.c());
    }

    public static Bytes g(XAesGcmParameters xAesGcmParameters, Integer num) {
        if (xAesGcmParameters.d() == XAesGcmParameters.Variant.c) {
            return OutputPrefixUtil.a;
        }
        if (xAesGcmParameters.d() == XAesGcmParameters.Variant.b) {
            return OutputPrefixUtil.b(num.intValue());
        }
        i42.a("Unknown Variant: ", xAesGcmParameters.d());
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
    public XAesGcmParameters b() {
        return this.a;
    }
}
