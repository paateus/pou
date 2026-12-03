package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.LegacyKmsAeadParameters;
import com.google.crypto.tink.util.Bytes;
import defpackage.av3;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LegacyKmsAeadKey extends AeadKey {
    public final LegacyKmsAeadParameters a;
    public final Bytes b;
    public final Integer c;

    public LegacyKmsAeadKey(LegacyKmsAeadParameters legacyKmsAeadParameters, Bytes bytes, Integer num) {
        this.a = legacyKmsAeadParameters;
        this.b = bytes;
        this.c = num;
    }

    public static LegacyKmsAeadKey e(LegacyKmsAeadParameters legacyKmsAeadParameters, Integer num) throws GeneralSecurityException {
        Bytes bytesA;
        if (legacyKmsAeadParameters.d() == LegacyKmsAeadParameters.Variant.b) {
            if (num == null) {
                av3.a("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            bytesA = Bytes.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (legacyKmsAeadParameters.d() != LegacyKmsAeadParameters.Variant.c) {
                throw new GeneralSecurityException("Unknown Variant: " + legacyKmsAeadParameters.d());
            }
            if (num != null) {
                av3.a("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            bytesA = Bytes.a(new byte[0]);
        }
        return new LegacyKmsAeadKey(legacyKmsAeadParameters, bytesA, num);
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
    public LegacyKmsAeadParameters b() {
        return this.a;
    }
}
