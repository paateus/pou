package com.google.crypto.tink.aead;

import com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat;
import com.google.crypto.tink.proto.AesCtrKeyFormat;
import com.google.crypto.tink.proto.AesCtrParams;
import com.google.crypto.tink.proto.AesEaxKeyFormat;
import com.google.crypto.tink.proto.AesEaxParams;
import com.google.crypto.tink.proto.AesGcmKeyFormat;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.HmacKeyFormat;
import com.google.crypto.tink.proto.HmacParams;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AeadKeyTemplates {
    public static final KeyTemplate a = c(16);
    public static final KeyTemplate b = c(32);
    public static final KeyTemplate c = b(16, 16);
    public static final KeyTemplate d = b(32, 16);
    public static final KeyTemplate e;
    public static final KeyTemplate f;
    public static final KeyTemplate g;
    public static final KeyTemplate h;

    static {
        HashType hashType = HashType.SHA256;
        e = a(16, 16, 32, 16, hashType);
        f = a(32, 16, 32, 32, hashType);
        KeyTemplate.Builder builderC = KeyTemplate.b0().C(ChaCha20Poly1305KeyManager.d());
        OutputPrefixType outputPrefixType = OutputPrefixType.TINK;
        g = (KeyTemplate) builderC.B(outputPrefixType).build();
        h = (KeyTemplate) KeyTemplate.b0().C(XChaCha20Poly1305KeyManager.e()).B(outputPrefixType).build();
    }

    private AeadKeyTemplates() {
    }

    public static KeyTemplate a(int i, int i2, int i3, int i4, HashType hashType) {
        AesCtrKeyFormat aesCtrKeyFormat = (AesCtrKeyFormat) AesCtrKeyFormat.Z().C((AesCtrParams) AesCtrParams.X().B(i2).build()).B(i).build();
        return (KeyTemplate) KeyTemplate.b0().D(((AesCtrHmacAeadKeyFormat) AesCtrHmacAeadKeyFormat.Y().B(aesCtrKeyFormat).C((HmacKeyFormat) HmacKeyFormat.a0().C((HmacParams) HmacParams.Z().B(hashType).C(i4).build()).B(i3).build()).build()).toByteString()).C(AesCtrHmacAeadKeyManager.c()).B(OutputPrefixType.TINK).build();
    }

    public static KeyTemplate b(int i, int i2) {
        return (KeyTemplate) KeyTemplate.b0().D(((AesEaxKeyFormat) AesEaxKeyFormat.Y().B(i).C((AesEaxParams) AesEaxParams.X().B(i2).build()).build()).toByteString()).C(AesEaxKeyManager.c()).B(OutputPrefixType.TINK).build();
    }

    public static KeyTemplate c(int i) {
        return (KeyTemplate) KeyTemplate.b0().D(((AesGcmKeyFormat) AesGcmKeyFormat.X().B(i).build()).toByteString()).C(AesGcmKeyManager.d()).B(OutputPrefixType.TINK).build();
    }
}
