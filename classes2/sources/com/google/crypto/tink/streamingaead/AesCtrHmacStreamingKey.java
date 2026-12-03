package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCtrHmacStreamingKey extends StreamingAeadKey {
    public final AesCtrHmacStreamingParameters a;
    public final SecretBytes b;

    public AesCtrHmacStreamingKey(AesCtrHmacStreamingParameters aesCtrHmacStreamingParameters, SecretBytes secretBytes) {
        this.a = aesCtrHmacStreamingParameters;
        this.b = secretBytes;
    }

    public static AesCtrHmacStreamingKey d(AesCtrHmacStreamingParameters aesCtrHmacStreamingParameters, SecretBytes secretBytes) throws GeneralSecurityException {
        if (aesCtrHmacStreamingParameters.h() == secretBytes.c()) {
            return new AesCtrHmacStreamingKey(aesCtrHmacStreamingParameters, secretBytes);
        }
        av3.a("Key size mismatch");
        return null;
    }

    public SecretBytes e() {
        return this.b;
    }

    @Override // com.google.crypto.tink.streamingaead.StreamingAeadKey
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public AesCtrHmacStreamingParameters b() {
        return this.a;
    }
}
