package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.LegacyKmsEnvelopeAeadParameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LegacyKmsEnvelopeAeadKey extends AeadKey {
    public final LegacyKmsEnvelopeAeadParameters a;
    public final Bytes b;
    public final Integer c;

    public LegacyKmsEnvelopeAeadKey(LegacyKmsEnvelopeAeadParameters legacyKmsEnvelopeAeadParameters, Bytes bytes, Integer num) {
        this.a = legacyKmsEnvelopeAeadParameters;
        this.b = bytes;
        this.c = num;
    }

    public static LegacyKmsEnvelopeAeadKey e(LegacyKmsEnvelopeAeadParameters legacyKmsEnvelopeAeadParameters, Integer num) throws GeneralSecurityException {
        Bytes bytesB;
        if (legacyKmsEnvelopeAeadParameters.e() == LegacyKmsEnvelopeAeadParameters.Variant.c) {
            if (num != null) {
                av3.a("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            bytesB = OutputPrefixUtil.a;
        } else {
            if (legacyKmsEnvelopeAeadParameters.e() != LegacyKmsEnvelopeAeadParameters.Variant.b) {
                throw new GeneralSecurityException("Unknown Variant: " + legacyKmsEnvelopeAeadParameters.e());
            }
            if (num == null) {
                av3.a("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            bytesB = OutputPrefixUtil.b(num.intValue());
        }
        return new LegacyKmsEnvelopeAeadKey(legacyKmsEnvelopeAeadParameters, bytesB, num);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.c;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.b;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public LegacyKmsEnvelopeAeadParameters b() {
        return this.a;
    }
}
